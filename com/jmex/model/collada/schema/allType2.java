package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaIDRef;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class allType2 extends Node {
  private static final long serialVersionUID = -8554469965670227567L;
  
  public allType2(allType2 paramallType2) {
    super(paramallType2);
  }
  
  public allType2(Node paramNode) {
    super(paramNode);
  }
  
  public allType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public allType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(0, null, "ref"); node != null; node = getDomNextChild(0, null, "ref", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "all");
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
  
  public SchemaIDRef newref() {
    return new SchemaIDRef();
  }
  
  public SchemaIDRef getrefAt(int paramInt) throws Exception {
    return new SchemaIDRef(getDomNodeValue(getDomChildAt(0, null, "ref", paramInt)));
  }
  
  public Node getStartingrefCursor() throws Exception {
    return getDomFirstChild(0, null, "ref");
  }
  
  public Node getAdvancedrefCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "ref", paramNode);
  }
  
  public SchemaIDRef getrefValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaIDRef(getDomNodeValue(paramNode));
  }
  
  public SchemaIDRef getref() throws Exception {
    return getrefAt(0);
  }
  
  public void removerefAt(int paramInt) {
    removeDomChildAt(0, null, "ref", paramInt);
  }
  
  public void removeref() {
    removerefAt(0);
  }
  
  public Node addref(SchemaIDRef paramSchemaIDRef) {
    return paramSchemaIDRef.isNull() ? null : appendDomChild(0, null, "ref", paramSchemaIDRef.toString());
  }
  
  public Node addref(String paramString) throws Exception {
    return addref(new SchemaIDRef(paramString));
  }
  
  public void insertrefAt(SchemaIDRef paramSchemaIDRef, int paramInt) {
    insertDomChildAt(0, null, "ref", paramInt, paramSchemaIDRef.toString());
  }
  
  public void insertrefAt(String paramString, int paramInt) throws Exception {
    insertrefAt(new SchemaIDRef(paramString), paramInt);
  }
  
  public void replacerefAt(SchemaIDRef paramSchemaIDRef, int paramInt) {
    replaceDomChildAt(0, null, "ref", paramInt, paramSchemaIDRef.toString());
  }
  
  public void replacerefAt(String paramString, int paramInt) throws Exception {
    replacerefAt(new SchemaIDRef(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\allType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */