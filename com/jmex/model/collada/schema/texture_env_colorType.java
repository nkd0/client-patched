package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class texture_env_colorType extends Node {
  public texture_env_colorType(texture_env_colorType paramtexture_env_colorType) {
    super(paramtexture_env_colorType);
  }
  
  public texture_env_colorType(Node paramNode) {
    super(paramNode);
  }
  
  public texture_env_colorType(Document paramDocument) {
    super(paramDocument);
  }
  
  public texture_env_colorType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "value"); node != null; node = getDomNextChild(0, null, "value", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "param"); node != null; node = getDomNextChild(0, null, "param", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "index"); node != null; node = getDomNextChild(0, null, "index", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "texture_env_color");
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
  
  public float4 newvalue2() {
    return new float4();
  }
  
  public float4 getvalue2At(int paramInt) throws Exception {
    return new float4(getDomNodeValue(getDomChildAt(0, null, "value", paramInt)));
  }
  
  public Node getStartingvalue2Cursor() throws Exception {
    return getDomFirstChild(0, null, "value");
  }
  
  public Node getAdvancedvalue2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "value", paramNode);
  }
  
  public float4 getvalue2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4(getDomNodeValue(paramNode));
  }
  
  public float4 getvalue2() throws Exception {
    return getvalue2At(0);
  }
  
  public void removevalue2At(int paramInt) {
    removeDomChildAt(0, null, "value", paramInt);
  }
  
  public void removevalue2() {
    removevalue2At(0);
  }
  
  public Node addvalue2(float4 paramfloat4) {
    return paramfloat4.isNull() ? null : appendDomChild(0, null, "value", paramfloat4.toString());
  }
  
  public Node addvalue2(String paramString) throws Exception {
    return addvalue2(new float4(paramString));
  }
  
  public void insertvalue2At(float4 paramfloat4, int paramInt) {
    insertDomChildAt(0, null, "value", paramInt, paramfloat4.toString());
  }
  
  public void insertvalue2At(String paramString, int paramInt) throws Exception {
    insertvalue2At(new float4(paramString), paramInt);
  }
  
  public void replacevalue2At(float4 paramfloat4, int paramInt) {
    replaceDomChildAt(0, null, "value", paramInt, paramfloat4.toString());
  }
  
  public void replacevalue2At(String paramString, int paramInt) throws Exception {
    replacevalue2At(new float4(paramString), paramInt);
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
  
  public static int getindexMinCount() {
    return 0;
  }
  
  public static int getindexMaxCount() {
    return 1;
  }
  
  public int getindexCount() {
    return getDomChildCount(0, null, "index");
  }
  
  public boolean hasindex() {
    return hasDomChild(0, null, "index");
  }
  
  public GL_MAX_TEXTURE_IMAGE_UNITS_index newindex() {
    return new GL_MAX_TEXTURE_IMAGE_UNITS_index();
  }
  
  public GL_MAX_TEXTURE_IMAGE_UNITS_index getindexAt(int paramInt) throws Exception {
    return new GL_MAX_TEXTURE_IMAGE_UNITS_index(getDomNodeValue(getDomChildAt(0, null, "index", paramInt)));
  }
  
  public Node getStartingindexCursor() throws Exception {
    return getDomFirstChild(0, null, "index");
  }
  
  public Node getAdvancedindexCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "index", paramNode);
  }
  
  public GL_MAX_TEXTURE_IMAGE_UNITS_index getindexValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new GL_MAX_TEXTURE_IMAGE_UNITS_index(getDomNodeValue(paramNode));
  }
  
  public GL_MAX_TEXTURE_IMAGE_UNITS_index getindex() throws Exception {
    return getindexAt(0);
  }
  
  public void removeindexAt(int paramInt) {
    removeDomChildAt(0, null, "index", paramInt);
  }
  
  public void removeindex() {
    removeindexAt(0);
  }
  
  public Node addindex(GL_MAX_TEXTURE_IMAGE_UNITS_index paramGL_MAX_TEXTURE_IMAGE_UNITS_index) {
    return paramGL_MAX_TEXTURE_IMAGE_UNITS_index.isNull() ? null : appendDomChild(0, null, "index", paramGL_MAX_TEXTURE_IMAGE_UNITS_index.toString());
  }
  
  public Node addindex(String paramString) throws Exception {
    return addindex(new GL_MAX_TEXTURE_IMAGE_UNITS_index(paramString));
  }
  
  public void insertindexAt(GL_MAX_TEXTURE_IMAGE_UNITS_index paramGL_MAX_TEXTURE_IMAGE_UNITS_index, int paramInt) {
    insertDomChildAt(0, null, "index", paramInt, paramGL_MAX_TEXTURE_IMAGE_UNITS_index.toString());
  }
  
  public void insertindexAt(String paramString, int paramInt) throws Exception {
    insertindexAt(new GL_MAX_TEXTURE_IMAGE_UNITS_index(paramString), paramInt);
  }
  
  public void replaceindexAt(GL_MAX_TEXTURE_IMAGE_UNITS_index paramGL_MAX_TEXTURE_IMAGE_UNITS_index, int paramInt) {
    replaceDomChildAt(0, null, "index", paramInt, paramGL_MAX_TEXTURE_IMAGE_UNITS_index.toString());
  }
  
  public void replaceindexAt(String paramString, int paramInt) throws Exception {
    replaceindexAt(new GL_MAX_TEXTURE_IMAGE_UNITS_index(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\texture_env_colorType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */