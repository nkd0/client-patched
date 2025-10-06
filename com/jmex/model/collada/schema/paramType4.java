package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class paramType4 extends Node {
  public paramType4(paramType4 paramparamType4) {
    super(paramparamType4);
  }
  
  public paramType4(Node paramNode) {
    super(paramNode);
  }
  
  public paramType4(Document paramDocument) {
    super(paramDocument);
  }
  
  public paramType4(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(0, null, "ref"); node != null; node = getDomNextChild(0, null, "ref", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "param");
  }
  
  public static int getrefMinCount() {
    return 1;
  }
  
  public static int getrefMaxCount() {
    return 1;
  }
  
  public int getrefCount() {
    return getDomChildCount(0, null, "ref");
  }
  
  public boolean hasref() {
    return hasDomChild(0, null, "ref");
  }
  
  public SchemaNCName newref() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getrefAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "ref", paramInt)));
  }
  
  public Node getStartingrefCursor() throws Exception {
    return getDomFirstChild(0, null, "ref");
  }
  
  public Node getAdvancedrefCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "ref", paramNode);
  }
  
  public SchemaNCName getrefValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getref() throws Exception {
    return getrefAt(0);
  }
  
  public void removerefAt(int paramInt) {
    removeDomChildAt(0, null, "ref", paramInt);
  }
  
  public void removeref() {
    removerefAt(0);
  }
  
  public Node addref(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "ref", paramSchemaNCName.toString());
  }
  
  public Node addref(String paramString) throws Exception {
    return addref(new SchemaNCName(paramString));
  }
  
  public void insertrefAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "ref", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertrefAt(String paramString, int paramInt) throws Exception {
    insertrefAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacerefAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "ref", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacerefAt(String paramString, int paramInt) throws Exception {
    replacerefAt(new SchemaNCName(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\paramType4.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */