package com.jmex.xml.xml;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.StringWriter;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

public abstract class Document implements Serializable {
  protected static DocumentBuilderFactory factory = null;
  
  protected static DocumentBuilder builder = null;
  
  protected static boolean validation = false;
  
  protected org.w3c.dom.Document domDocument;
  
  protected String encoding = "UTF-8";
  
  protected String schemaLocation = null;
  
  protected String dtdLocation = null;
  
  public boolean prettyPrint = true;
  
  public static void enableValidation(boolean paramBoolean) {
    validation = paramBoolean;
  }
  
  protected static synchronized DocumentBuilder getDomBuilder() {
    try {
      if (builder == null) {
        if (factory == null) {
          factory = DocumentBuilderFactory.newInstance();
          factory.setIgnoringElementContentWhitespace(true);
          factory.setNamespaceAware(true);
          if (validation) {
            factory.setAttribute("http://java.sun.com/xml/jaxp/properties/schemaLanguage", "http://www.w3.org/2001/XMLSchema");
            factory.setValidating(true);
          } 
        } 
        builder = factory.newDocumentBuilder();
        builder.setErrorHandler(new ErrorHandler() {
              public void warning(SAXParseException param1SAXParseException) {}
              
              public void error(SAXParseException param1SAXParseException) throws XmlException {
                throw new XmlException(param1SAXParseException);
              }
              
              public void fatalError(SAXParseException param1SAXParseException) throws XmlException {
                throw new XmlException(param1SAXParseException);
              }
            });
      } 
      return builder;
    } catch (ParserConfigurationException parserConfigurationException) {
      throw new XmlException(parserConfigurationException);
    } 
  }
  
  public synchronized org.w3c.dom.Document getDomDocument() {
    if (this.domDocument == null)
      this.domDocument = getDomBuilder().newDocument(); 
    return this.domDocument;
  }
  
  public Element createRootElement(String paramString1, String paramString2) {
    Element element = null;
    if (this.dtdLocation != null && this.dtdLocation.length() != 0) {
      DocumentType documentType = getDomBuilder().getDOMImplementation().createDocumentType(paramString2, null, this.dtdLocation);
      this.domDocument = getDomBuilder().getDOMImplementation().createDocument(paramString1, paramString2, documentType);
      element = this.domDocument.getDocumentElement();
    } else {
      element = getDomDocument().createElementNS(paramString1, paramString2);
      this.domDocument.appendChild(element);
      element.setAttribute("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance");
      if (this.schemaLocation != null && this.schemaLocation.length() != 0)
        if (paramString1 == null || paramString1.equals("")) {
          element.setAttribute("xsi:noNamespaceSchemaLocation", this.schemaLocation);
        } else {
          element.setAttribute("xsi:schemaLocation", paramString1 + " " + this.schemaLocation);
        }  
    } 
    return element;
  }
  
  public void setEncoding(String paramString) {
    this.encoding = paramString;
  }
  
  public void setSchemaLocation(String paramString) {
    this.schemaLocation = paramString;
  }
  
  public void setDTDLocation(String paramString) {
    this.dtdLocation = paramString;
  }
  
  public Node load(String paramString) {
    try {
      return getDomBuilder().parse(new File(paramString)).getDocumentElement();
    } catch (SAXException sAXException) {
      throw new XmlException(sAXException);
    } catch (IOException iOException) {
      throw new XmlException(iOException);
    } 
  }
  
  public Node load(InputStream paramInputStream) {
    try {
      return getDomBuilder().parse(paramInputStream).getDocumentElement();
    } catch (SAXException sAXException) {
      throw new XmlException(sAXException);
    } catch (IOException iOException) {
      throw new XmlException(iOException);
    } 
  }
  
  public Node loadFromString(String paramString) {
    try {
      return getDomBuilder().parse(new ByteArrayInputStream(paramString.getBytes())).getDocumentElement();
    } catch (SAXException sAXException) {
      throw new XmlException(sAXException);
    } catch (IOException iOException) {
      throw new XmlException(iOException);
    } 
  }
  
  public void save(String paramString, Node paramNode) {
    Node.internalAdjustPrefix(paramNode.domNode, true);
    paramNode.adjustPrefix();
    if (this.prettyPrint)
      indentNode(paramNode.domNode, 0); 
    internalSave(new StreamResult(new File(paramString)), paramNode.domNode.getOwnerDocument(), this.encoding);
    System.gc();
  }
  
  public void save(OutputStream paramOutputStream, Node paramNode) {
    Node.internalAdjustPrefix(paramNode.domNode, true);
    paramNode.adjustPrefix();
    if (this.prettyPrint)
      indentNode(paramNode.domNode, 0); 
    internalSave(new StreamResult(paramOutputStream), paramNode.domNode.getOwnerDocument(), this.encoding);
    try {
      paramOutputStream.close();
    } catch (Exception exception) {
      throw new XmlException(exception);
    } 
  }
  
  public String saveToString(Node paramNode) {
    Node.internalAdjustPrefix(paramNode.domNode, true);
    paramNode.adjustPrefix();
    if (this.prettyPrint)
      indentNode(paramNode.domNode, 0); 
    StringWriter stringWriter = new StringWriter();
    internalSave(new StreamResult(stringWriter), paramNode.domNode.getOwnerDocument(), this.encoding);
    return stringWriter.toString();
  }
  
  protected static void internalSave(Result paramResult, org.w3c.dom.Document paramDocument, String paramString) {
    try {
      DOMSource dOMSource = new DOMSource(paramDocument);
      Transformer transformer = TransformerFactory.newInstance().newTransformer();
      if (paramString != null)
        transformer.setOutputProperty("encoding", paramString); 
      if (paramDocument.getDoctype() != null) {
        if (paramDocument.getDoctype().getPublicId() != null)
          transformer.setOutputProperty("doctype-public", paramDocument.getDoctype().getPublicId()); 
        if (paramDocument.getDoctype().getSystemId() != null)
          transformer.setOutputProperty("doctype-system", paramDocument.getDoctype().getSystemId()); 
      } 
      transformer.setOutputProperty("indent", "yes");
      transformer.transform(dOMSource, paramResult);
    } catch (TransformerConfigurationException transformerConfigurationException) {
      throw new XmlException(transformerConfigurationException);
    } catch (TransformerException transformerException) {
      throw new XmlException(transformerException);
    } 
  }
  
  public Node transform(Node paramNode, String paramString) {
    try {
      TransformerFactory transformerFactory = TransformerFactory.newInstance();
      Transformer transformer = transformerFactory.newTransformer(new StreamSource(paramString));
      DOMResult dOMResult = new DOMResult();
      transformer.transform(new DOMSource(paramNode.domNode), dOMResult);
      return dOMResult.getNode();
    } catch (TransformerException transformerException) {
      throw new XmlException(transformerException);
    } 
  }
  
  public abstract void declareNamespaces(Node paramNode);
  
  protected void declareNamespace(Node paramNode, String paramString1, String paramString2) {
    paramNode.declareNamespace(paramString1, paramString2);
  }
  
  private void indentNode(Node paramNode, int paramInt) {
    if (paramNode == null)
      return; 
    if (paramInt > 0 && (paramNode.getNodeType() == 1 || paramNode.getNodeType() == 8) && (paramNode.getPreviousSibling() == null || (paramNode.getPreviousSibling().getNodeType() != 4 && paramNode.getPreviousSibling().getNodeType() != 3))) {
      String str = "\n";
      for (byte b = 0; b < paramInt; b++)
        str = str + "\t"; 
      paramNode.getParentNode().insertBefore(paramNode.getOwnerDocument().createTextNode(str), paramNode);
      if (paramNode.getNextSibling() == null) {
        str = str.substring(0, paramInt);
        paramNode.getParentNode().appendChild(paramNode.getOwnerDocument().createTextNode(str));
      } 
    } 
    for (Node node = paramNode.getFirstChild(); node != null; node = node.getNextSibling())
      indentNode(node, paramInt + 1); 
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\xml\Document.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */