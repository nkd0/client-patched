package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class light_model_color_controlType extends Node {
  public light_model_color_controlType(light_model_color_controlType paramlight_model_color_controlType) {
    super(paramlight_model_color_controlType);
  }
  
  public light_model_color_controlType(Node paramNode) {
    super(paramNode);
  }
  
  public light_model_color_controlType(Document paramDocument) {
    super(paramDocument);
  }
  
  public light_model_color_controlType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "value"); node != null; node = getDomNextChild(0, null, "value", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "param"); node != null; node = getDomNextChild(0, null, "param", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "light_model_color_control");
  }
  
  public static int getvalue2MinCount() {
    return 0;
  }
  
  public static int getvalue2MaxCount() {
    return 1;
  }
  
  public int getvalue2Count() {
    return getDomChildCount(0, null, "value");
  }
  
  public boolean hasvalue2() {
    return hasDomChild(0, null, "value");
  }
  
  public gl_light_model_color_control_type newvalue2() {
    return new gl_light_model_color_control_type();
  }
  
  public gl_light_model_color_control_type getvalue2At(int paramInt) throws Exception {
    return new gl_light_model_color_control_type(getDomNodeValue(getDomChildAt(0, null, "value", paramInt)));
  }
  
  public Node getStartingvalue2Cursor() throws Exception {
    return getDomFirstChild(0, null, "value");
  }
  
  public Node getAdvancedvalue2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "value", paramNode);
  }
  
  public gl_light_model_color_control_type getvalue2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gl_light_model_color_control_type(getDomNodeValue(paramNode));
  }
  
  public gl_light_model_color_control_type getvalue2() throws Exception {
    return getvalue2At(0);
  }
  
  public void removevalue2At(int paramInt) {
    removeDomChildAt(0, null, "value", paramInt);
  }
  
  public void removevalue2() {
    removevalue2At(0);
  }
  
  public Node addvalue2(gl_light_model_color_control_type paramgl_light_model_color_control_type) {
    return paramgl_light_model_color_control_type.isNull() ? null : appendDomChild(0, null, "value", paramgl_light_model_color_control_type.toString());
  }
  
  public Node addvalue2(String paramString) throws Exception {
    return addvalue2(new gl_light_model_color_control_type(paramString));
  }
  
  public void insertvalue2At(gl_light_model_color_control_type paramgl_light_model_color_control_type, int paramInt) {
    insertDomChildAt(0, null, "value", paramInt, paramgl_light_model_color_control_type.toString());
  }
  
  public void insertvalue2At(String paramString, int paramInt) throws Exception {
    insertvalue2At(new gl_light_model_color_control_type(paramString), paramInt);
  }
  
  public void replacevalue2At(gl_light_model_color_control_type paramgl_light_model_color_control_type, int paramInt) {
    replaceDomChildAt(0, null, "value", paramInt, paramgl_light_model_color_control_type.toString());
  }
  
  public void replacevalue2At(String paramString, int paramInt) throws Exception {
    replacevalue2At(new gl_light_model_color_control_type(paramString), paramInt);
  }
  
  public static int getparamMinCount() {
    return 0;
  }
  
  public static int getparamMaxCount() {
    return 1;
  }
  
  public int getparamCount() {
    return getDomChildCount(0, null, "param");
  }
  
  public boolean hasparam() {
    return hasDomChild(0, null, "param");
  }
  
  public SchemaNCName newparam() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getparamAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "param", paramInt)));
  }
  
  public Node getStartingparamCursor() throws Exception {
    return getDomFirstChild(0, null, "param");
  }
  
  public Node getAdvancedparamCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "param", paramNode);
  }
  
  public SchemaNCName getparamValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getparam() throws Exception {
    return getparamAt(0);
  }
  
  public void removeparamAt(int paramInt) {
    removeDomChildAt(0, null, "param", paramInt);
  }
  
  public void removeparam() {
    removeparamAt(0);
  }
  
  public Node addparam(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "param", paramSchemaNCName.toString());
  }
  
  public Node addparam(String paramString) throws Exception {
    return addparam(new SchemaNCName(paramString));
  }
  
  public void insertparamAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "param", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertparamAt(String paramString, int paramInt) throws Exception {
    insertparamAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replaceparamAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "param", paramInt, paramSchemaNCName.toString());
  }
  
  public void replaceparamAt(String paramString, int paramInt) throws Exception {
    replaceparamAt(new SchemaNCName(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\light_model_color_controlType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */