package validation;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathFactory;
import java.io.File;

public class XPathExample {
    public static void main(String[] args) {
        try {

            File xmlFile = new File("src/main/resources/universite.xml");
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();


            XPath xPath = XPathFactory.newInstance().newXPath();


            System.out.println("Titres des cours :");
            XPathExpression exprCours = xPath.compile("//cours/titre");
            NodeList coursList = (NodeList) exprCours.evaluate(doc, XPathConstants.NODESET);
            for (int i = 0; i < coursList.getLength(); i++) {
                System.out.println("- " + coursList.item(i).getTextContent());
            }


            System.out.println("\nÉtudiants du département Informatique :");
            XPathExpression exprEtudiants = xPath.compile("//departement[@nom='Informatique']/cours/etudiant");
            NodeList etudiantsList = (NodeList) exprEtudiants.evaluate(doc, XPathConstants.NODESET);
            for (int i = 0; i < etudiantsList.getLength(); i++) {
                String nom = xPath.compile("nom").evaluate(etudiantsList.item(i));
                String prenom = xPath.compile("prenom").evaluate(etudiantsList.item(i));
                System.out.println("- " + prenom + " " + nom);
            }


            System.out.println("\nEnseignants et leurs spécialités :");
            XPathExpression exprEnseignants = xPath.compile("//enseignant");
            NodeList enseignantList = (NodeList) exprEnseignants.evaluate(doc, XPathConstants.NODESET);
            for (int i = 0; i < enseignantList.getLength(); i++) {
                String nom = xPath.compile("nom").evaluate(enseignantList.item(i));
                String prenom = xPath.compile("prenom").evaluate(enseignantList.item(i));
                String spec = xPath.compile("specialite").evaluate(enseignantList.item(i));
                System.out.println("- " + prenom + " " + nom + " (" + spec + ")");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

