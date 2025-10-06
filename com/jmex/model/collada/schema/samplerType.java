package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class samplerType extends Node {
  public samplerType(samplerType paramsamplerType) {
    super(paramsamplerType);
  }
  
  public samplerType(Node paramNode) {
    super(paramNode);
  }
  
  public samplerType(Document paramDocument) {
    super(paramDocument);
  }
  
  public samplerType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input", node)) {
      internalAdjustPrefix(node, true);
      (new InputLocal(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "sampler");
  }
  
  public static int getidMinCount() {
    return 0;
  }
  
  public static int getidMaxCount() {
    return 1;
  }
  
  public int getidCount() {
    return getDomChildCount(0, null, "id");
  }
  
  public boolean hasid() {
    return hasDomChild(0, null, "id");
  }
  
  public SchemaID newid() {
    return new SchemaID();
  }
  
  public SchemaID getidAt(int paramInt) throws Exception {
    return new SchemaID(getDomNodeValue(getDomChildAt(0, null, "id", paramInt)));
  }
  
  public Node getStartingidCursor() throws Exception {
    return getDomFirstChild(0, null, "id");
  }
  
  public Node getAdvancedidCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "id", paramNode);
  }
  
  public SchemaID getidValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaID(getDomNodeValue(paramNode));
  }
  
  public SchemaID getid() throws Exception {
    return getidAt(0);
  }
  
  public void removeidAt(int paramInt) {
    removeDomChildAt(0, null, "id", paramInt);
  }
  
  public void removeid() {
    removeidAt(0);
  }
  
  public Node addid(SchemaID paramSchemaID) {
    return paramSchemaID.isNull() ? null : appendDomChild(0, null, "id", paramSchemaID.toString());
  }
  
  public Node addid(String paramString) throws Exception {
    return addid(new SchemaID(paramString));
  }
  
  public void insertidAt(SchemaID paramSchemaID, int paramInt) {
    insertDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void insertidAt(String paramString, int paramInt) throws Exception {
    insertidAt(new SchemaID(paramString), paramInt);
  }
  
  public void replaceidAt(SchemaID paramSchemaID, int paramInt) {
    replaceDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void replaceidAt(String paramString, int paramInt) throws Exception {
    replaceidAt(new SchemaID(paramString), paramInt);
  }
  
  public static int getinputMinCount() {
    return 1;
  }
  
  public static int getinputMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinputCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "input");
  }
  
  public boolean hasinput() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input");
  }
  
  public InputLocal newinput() {
    return new InputLocal(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "input"));
  }
  
  public InputLocal getinputAt(int paramInt) throws Exception {
    return new InputLocal(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "input", paramInt));
  }
  
  public Node getStartinginputCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input");
  }
  
  public Node getAdvancedinputCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input", paramNode);
  }
  
  public InputLocal getinputValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InputLocal(paramNode);
  }
  
  public InputLocal getinput() throws Exception {
    return getinputAt(0);
  }
  
  public void removeinputAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "input", paramInt);
  }
  
  public void removeinput() {
    while (hasinput())
      removeinputAt(0); 
  }
  
  public Node addinput(InputLocal paramInputLocal) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "input", paramInputLocal);
  }
  
  public void insertinputAt(InputLocal paramInputLocal, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "input", paramInt, paramInputLocal);
  }
  
  public void replaceinputAt(InputLocal paramInputLocal, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "input", paramInt, paramInputLocal);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\samplerType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */