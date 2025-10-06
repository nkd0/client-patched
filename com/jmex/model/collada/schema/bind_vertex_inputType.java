package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class bind_vertex_inputType extends Node {
  public bind_vertex_inputType(bind_vertex_inputType parambind_vertex_inputType) {
    super(parambind_vertex_inputType);
  }
  
  public bind_vertex_inputType(Node paramNode) {
    super(paramNode);
  }
  
  public bind_vertex_inputType(Document paramDocument) {
    super(paramDocument);
  }
  
  public bind_vertex_inputType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "semantic"); node != null; node = getDomNextChild(0, null, "semantic", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "input_semantic"); node != null; node = getDomNextChild(0, null, "input_semantic", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "input_set"); node != null; node = getDomNextChild(0, null, "input_set", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "bind_vertex_input");
  }
  
  public static int getsemanticMinCount() {
    return 1;
  }
  
  public static int getsemanticMaxCount() {
    return 1;
  }
  
  public int getsemanticCount() {
    return getDomChildCount(0, null, "semantic");
  }
  
  public boolean hassemantic() {
    return hasDomChild(0, null, "semantic");
  }
  
  public SchemaNCName newsemantic() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getsemanticAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "semantic", paramInt)));
  }
  
  public Node getStartingsemanticCursor() throws Exception {
    return getDomFirstChild(0, null, "semantic");
  }
  
  public Node getAdvancedsemanticCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "semantic", paramNode);
  }
  
  public SchemaNCName getsemanticValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getsemantic() throws Exception {
    return getsemanticAt(0);
  }
  
  public void removesemanticAt(int paramInt) {
    removeDomChildAt(0, null, "semantic", paramInt);
  }
  
  public void removesemantic() {
    removesemanticAt(0);
  }
  
  public Node addsemantic(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "semantic", paramSchemaNCName.toString());
  }
  
  public Node addsemantic(String paramString) throws Exception {
    return addsemantic(new SchemaNCName(paramString));
  }
  
  public void insertsemanticAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "semantic", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertsemanticAt(String paramString, int paramInt) throws Exception {
    insertsemanticAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacesemanticAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "semantic", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacesemanticAt(String paramString, int paramInt) throws Exception {
    replacesemanticAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getinput_semanticMinCount() {
    return 1;
  }
  
  public static int getinput_semanticMaxCount() {
    return 1;
  }
  
  public int getinput_semanticCount() {
    return getDomChildCount(0, null, "input_semantic");
  }
  
  public boolean hasinput_semantic() {
    return hasDomChild(0, null, "input_semantic");
  }
  
  public SchemaNCName newinput_semantic() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getinput_semanticAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "input_semantic", paramInt)));
  }
  
  public Node getStartinginput_semanticCursor() throws Exception {
    return getDomFirstChild(0, null, "input_semantic");
  }
  
  public Node getAdvancedinput_semanticCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "input_semantic", paramNode);
  }
  
  public SchemaNCName getinput_semanticValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getinput_semantic() throws Exception {
    return getinput_semanticAt(0);
  }
  
  public void removeinput_semanticAt(int paramInt) {
    removeDomChildAt(0, null, "input_semantic", paramInt);
  }
  
  public void removeinput_semantic() {
    removeinput_semanticAt(0);
  }
  
  public Node addinput_semantic(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "input_semantic", paramSchemaNCName.toString());
  }
  
  public Node addinput_semantic(String paramString) throws Exception {
    return addinput_semantic(new SchemaNCName(paramString));
  }
  
  public void insertinput_semanticAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "input_semantic", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertinput_semanticAt(String paramString, int paramInt) throws Exception {
    insertinput_semanticAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replaceinput_semanticAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "input_semantic", paramInt, paramSchemaNCName.toString());
  }
  
  public void replaceinput_semanticAt(String paramString, int paramInt) throws Exception {
    replaceinput_semanticAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getinput_setMinCount() {
    return 0;
  }
  
  public static int getinput_setMaxCount() {
    return 1;
  }
  
  public int getinput_setCount() {
    return getDomChildCount(0, null, "input_set");
  }
  
  public boolean hasinput_set() {
    return hasDomChild(0, null, "input_set");
  }
  
  public uint newinput_set() {
    return new uint();
  }
  
  public uint getinput_setAt(int paramInt) throws Exception {
    return new uint(getDomNodeValue(getDomChildAt(0, null, "input_set", paramInt)));
  }
  
  public Node getStartinginput_setCursor() throws Exception {
    return getDomFirstChild(0, null, "input_set");
  }
  
  public Node getAdvancedinput_setCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "input_set", paramNode);
  }
  
  public uint getinput_setValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new uint(getDomNodeValue(paramNode));
  }
  
  public uint getinput_set() throws Exception {
    return getinput_setAt(0);
  }
  
  public void removeinput_setAt(int paramInt) {
    removeDomChildAt(0, null, "input_set", paramInt);
  }
  
  public void removeinput_set() {
    removeinput_setAt(0);
  }
  
  public Node addinput_set(uint paramuint) {
    return paramuint.isNull() ? null : appendDomChild(0, null, "input_set", paramuint.toString());
  }
  
  public Node addinput_set(String paramString) throws Exception {
    return addinput_set(new uint(paramString));
  }
  
  public void insertinput_setAt(uint paramuint, int paramInt) {
    insertDomChildAt(0, null, "input_set", paramInt, paramuint.toString());
  }
  
  public void insertinput_setAt(String paramString, int paramInt) throws Exception {
    insertinput_setAt(new uint(paramString), paramInt);
  }
  
  public void replaceinput_setAt(uint paramuint, int paramInt) {
    replaceDomChildAt(0, null, "input_set", paramInt, paramuint.toString());
  }
  
  public void replaceinput_setAt(String paramString, int paramInt) throws Exception {
    replaceinput_setAt(new uint(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\bind_vertex_inputType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */