package ru.bstu.it232.shakarneh.lab5;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.*;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>Реализация {@link DataHandler} для работы с XML-файлом.</p>
 *
 * <p>Чтение XML выполняется технологией SAX,
 * запись — технологией DOM.</p>
 *
 * @author Shakarneh
 * @version 2.0
 * @see DataHandler
 * @see DatabaseHandler
 */
public class XmlHandler implements DataHandler {

    private static final Logger LOGGER = LogManager.getLogger(XmlHandler.class);

    /**
     * {@inheritDoc}
     */
    @Override
    public void create(Medicine medicine) {
        List<Medicine> list = show();

        int maxId = 0;
        for (Medicine m : list) {
            if (m.getId() > maxId) maxId = m.getId();
        }
        medicine.setId(maxId + 1);

        list.add(medicine);
        writeAll(list);

        LOGGER.info("Medicine added to XML: {}", medicine.getName());
        System.out.println("Лекарство успешно добавлено в XML.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void delete(int id) {
        List<Medicine> list = show();
        boolean removed = list.removeIf(m -> m.getId() == id);

        if (removed) {
            writeAll(list);
            LOGGER.info("Medicine deleted from XML. ID: {}", id);
            System.out.println("Лекарство удалено из XML.");
        } else {
            System.out.println("Лекарство с ID " + id + " не найдено в XML.");
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void edit(Medicine medicine) {
        List<Medicine> list = show();
        boolean found = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == medicine.getId()) {
                list.set(i, medicine);
                found = true;
                break;
            }
        }

        if (found) {
            writeAll(list);
            LOGGER.info("Medicine updated in XML. ID: {}", medicine.getId());
            System.out.println("Лекарство обновлено в XML.");
        } else {
            System.out.println("Лекарство с ID " + medicine.getId() + " не найдено.");
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Medicine> show() {
        List<Medicine> list = new ArrayList<>();
        File xmlFile = new File(AppConfig.getXmlPath());

        if (!xmlFile.exists()) {
            LOGGER.warn("XML file not found: {}", AppConfig.getXmlPath());
            return list;
        }

        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();

            DefaultHandler handler = new DefaultHandler() {
                Medicine current = null;
                String tag = "";

                @Override
                public void startElement(String uri, String localName,
                                         String qName, Attributes attributes) {
                    tag = qName;
                    if (qName.equalsIgnoreCase("medicine")) {
                        current = new Medicine();
                        current.setId(Integer.parseInt(attributes.getValue("id")));
                    }
                }

                @Override
                public void characters(char[] ch, int start, int length) {
                    if (current == null) return;
                    String value = new String(ch, start, length).trim();
                    if (value.isEmpty()) return;

                    switch (tag) {
                        case "n": current.setName(value); break;
                        case "type": current.setType(value); break;
                        case "price": current.setPrice(Double.parseDouble(value)); break;
                        case "composition": current.setComposition(value); break;
                        case "contraindications": current.setContraindications(value); break;
                        default: break;
                    }
                }

                @Override
                public void endElement(String uri, String localName, String qName) {
                    if (qName.equalsIgnoreCase("medicine") && current != null) {
                        list.add(current);
                        current = null;
                    }
                    tag = "";
                }
            };

            saxParser.parse(xmlFile, handler);
            LOGGER.info("Read {} medicines from XML.", list.size());

        } catch (Exception e) {
            LOGGER.error("Error reading XML.", e);
            System.out.println(AppConfig.getMsgXmlError());
        }

        return list;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Medicine show(int id) {
        List<Medicine> list = show();
        for (Medicine m : list) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Medicine> search(String name, String type, boolean findMin, boolean findMax) {
        List<Medicine> all = show();
        List<Medicine> result = new ArrayList<>();

        for (Medicine m : all) {
            boolean nameMatch = name == null || name.isEmpty()
                    || m.getName().toLowerCase().contains(name.toLowerCase());
            boolean typeMatch = type == null || type.isEmpty()
                    || m.getType().toLowerCase().contains(type.toLowerCase());

            if (nameMatch && typeMatch) {
                result.add(m);
            }
        }

        if (findMin && !result.isEmpty()) {
            Medicine min = result.get(0);
            for (Medicine m : result) {
                if (m.getPrice() < min.getPrice()) min = m;
            }
            result.clear();
            result.add(min);
        } else if (findMax && !result.isEmpty()) {
            Medicine max = result.get(0);
            for (Medicine m : result) {
                if (m.getPrice() > max.getPrice()) max = m;
            }
            result.clear();
            result.add(max);
        }

        LOGGER.info("XML search returned {} results.", result.size());
        return result;
    }

    /**
     * {@inheritDoc}
     * <p>Конвертирует все записи из XML в целевое хранилище.</p>
     */
    @Override
    public void convert(DataHandler target) {
        List<Medicine> list = show();
        for (Medicine m : list) {
            target.create(m);
        }
        LOGGER.info("Converted {} medicines from XML to target.", list.size());
        System.out.println("Конвертация завершена. Записей: " + list.size());
    }

    /**
     * <p>Записывает список лекарств в XML-файл (DOM).</p>
     *
     * @param medicines список лекарств для записи
     */
    public void writeAll(List<Medicine> medicines) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            Comment comment = doc.createComment("Список лекарственных средств");
            doc.appendChild(comment);

            Element root = doc.createElement("medicines");
            doc.appendChild(root);

            for (Medicine m : medicines) {
                Element med = doc.createElement("medicine");
                med.setAttribute("id", String.valueOf(m.getId()));

                appendElement(doc, med, "n", m.getName());
                appendElement(doc, med, "type", m.getType());
                appendElement(doc, med, "price", String.valueOf(m.getPrice()));
                appendElement(doc, med, "composition", m.getComposition());
                appendElement(doc, med, "contraindications", m.getContraindications());

                root.appendChild(med);
            }

            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");

            transformer.transform(new DOMSource(doc),
                    new StreamResult(new File(AppConfig.getXmlPath())));

            LOGGER.info("Written {} medicines to XML.", medicines.size());

        } catch (Exception e) {
            LOGGER.error("Error writing XML.", e);
            System.out.println(AppConfig.getMsgXmlError());
        }
    }

    private void appendElement(Document doc, Element parent, String name, String value) {
        Element element = doc.createElement(name);
        element.appendChild(doc.createTextNode(value));
        parent.appendChild(element);
    }
}