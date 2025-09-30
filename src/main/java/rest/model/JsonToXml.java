package rest.model;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;

public class JsonToXml {
    private final XmlMapper xmlMapper = new XmlMapper();

    public String convertJsonToXml(Object obj) throws Exception {
        return xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
    }
}

