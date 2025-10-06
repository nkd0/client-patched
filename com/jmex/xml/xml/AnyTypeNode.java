package com.jmex.xml.xml;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.types.SchemaType;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class AnyTypeNode extends Node {
  public AnyTypeNode(AnyTypeNode paramAnyTypeNode) {
    super(paramAnyTypeNode);
  }
  
  public AnyTypeNode(Node paramNode) {
    super(paramNode);
  }
  
  public AnyTypeNode(Document paramDocument) {
    super(paramDocument);
  }
  
  public AnyTypeNode(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public SchemaString getValue() {
    return new SchemaString(getDomNodeValue(dereference(this.domNode)));
  }
  
  public void setValue(SchemaType paramSchemaType) {
    setDomNodeValue(this.domNode, paramSchemaType.toString());
  }
  
  public void assign(SchemaType paramSchemaType) {
    setValue(paramSchemaType);
  }
  
  public Node getFirstChildElement(String paramString1, String paramString2) {
    return getDomFirstChild(1, paramString1, paramString2);
  }
  
  public Node getNextChildElement(String paramString1, String paramString2, Node paramNode) {
    return getDomNextChild(1, paramString1, paramString2, paramNode);
  }
  
  public void appendChildElement(String paramString1, String paramString2, Node paramNode) throws Exception {
    if (paramNode.getDomNode().getNodeType() != 1)
      throw new XmlException("appendChildElement: Node is not an element"); 
    this.domNode.appendChild(paramNode.getDomNode());
  }
  
  public Node createNewChildElement(String paramString1, String paramString2) {
    Element element = this.domNode.getOwnerDocument().createElementNS(paramString1, paramString2);
    this.domNode.appendChild(element);
    return element;
  }
  
  public Node appendChildElement(String paramString1, String paramString2, String paramString3) {
    return appendDomChild(1, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {}
  
  public void addTextNode(String paramString) throws Exception {
    appendDomChild(2, null, null, paramString.toString());
  }
  
  public void addComment(String paramString) throws Exception {
    appendDomChild(4, null, null, paramString.toString());
  }
  
  public void addCDataNode(String paramString) throws Exception {
    appendDomChild(3, null, null, paramString.toString());
  }
  
  public void addProcessingInstruction(String paramString1, String paramString2) throws Exception {
    appendDomChild(5, null, paramString1.toString(), paramString2.toString());
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\xml\AnyTypeNode.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */