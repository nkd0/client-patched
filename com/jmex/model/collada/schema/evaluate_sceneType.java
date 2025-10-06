package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class evaluate_sceneType extends Node {
  public evaluate_sceneType(evaluate_sceneType paramevaluate_sceneType) {
    super(paramevaluate_sceneType);
  }
  
  public evaluate_sceneType(Node paramNode) {
    super(paramNode);
  }
  
  public evaluate_sceneType(Document paramDocument) {
    super(paramDocument);
  }
  
  public evaluate_sceneType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "render"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "render", node)) {
      internalAdjustPrefix(node, true);
      (new renderType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "evaluate_scene");
  }
  
  public static int getnameMinCount() {
    return 0;
  }
  
  public static int getnameMaxCount() {
    return 1;
  }
  
  public int getnameCount() {
    return getDomChildCount(0, null, "name");
  }
  
  public boolean hasname() {
    return hasDomChild(0, null, "name");
  }
  
  public SchemaNCName newname() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getnameAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "name", paramInt)));
  }
  
  public Node getStartingnameCursor() throws Exception {
    return getDomFirstChild(0, null, "name");
  }
  
  public Node getAdvancednameCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "name", paramNode);
  }
  
  public SchemaNCName getnameValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getname() throws Exception {
    return getnameAt(0);
  }
  
  public void removenameAt(int paramInt) {
    removeDomChildAt(0, null, "name", paramInt);
  }
  
  public void removename() {
    removenameAt(0);
  }
  
  public Node addname(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "name", paramSchemaNCName.toString());
  }
  
  public Node addname(String paramString) throws Exception {
    return addname(new SchemaNCName(paramString));
  }
  
  public void insertnameAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "name", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertnameAt(String paramString, int paramInt) throws Exception {
    insertnameAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacenameAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "name", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacenameAt(String paramString, int paramInt) throws Exception {
    replacenameAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getrenderMinCount() {
    return 1;
  }
  
  public static int getrenderMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getrenderCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "render");
  }
  
  public boolean hasrender() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "render");
  }
  
  public renderType newrender() {
    return new renderType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "render"));
  }
  
  public renderType getrenderAt(int paramInt) throws Exception {
    return new renderType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "render", paramInt));
  }
  
  public Node getStartingrenderCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "render");
  }
  
  public Node getAdvancedrenderCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "render", paramNode);
  }
  
  public renderType getrenderValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new renderType(paramNode);
  }
  
  public renderType getrender() throws Exception {
    return getrenderAt(0);
  }
  
  public void removerenderAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "render", paramInt);
  }
  
  public void removerender() {
    while (hasrender())
      removerenderAt(0); 
  }
  
  public Node addrender(renderType paramrenderType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "render", paramrenderType);
  }
  
  public void insertrenderAt(renderType paramrenderType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "render", paramInt, paramrenderType);
  }
  
  public void replacerenderAt(renderType paramrenderType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "render", paramInt, paramrenderType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\evaluate_sceneType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */