package validation;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.File;

public class XMLValidation {
    public static void main(String[] args) {

        String xmlPath = "src/main/resources/universite.xml";
        String xsdPath = "src/main/resources/universite.xsd";

        try {

            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);


            Schema schema = factory.newSchema(new File(xsdPath));


            Validator validator = schema.newValidator();


            validator.validate(new StreamSource(new File(xmlPath)));

            System.out.println("Le fichier XML est valide selon le XSD !");
        } catch (Exception e) {
            System.out.println("Le fichier XML n'est pas valide : " + e.getMessage());
        }
    }
}
