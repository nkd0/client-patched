package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class texture_pipelineType extends Node {
  public texture_pipelineType(texture_pipelineType paramtexture_pipelineType) {
    super(paramtexture_pipelineType);
  }
  
  public texture_pipelineType(Node paramNode) {
    super(paramNode);
  }
  
  public texture_pipelineType(Document paramDocument) {
    super(paramDocument);
  }
  
  public texture_pipelineType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "param"); node != null; node = getDomNextChild(0, null, "param", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value", node)) {
      internalAdjustPrefix(node, true);
      (new gles_texture_pipeline(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "texture_pipeline");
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
  
  public static int getvalue2MinCount() {
    return 0;
  }
  
  public static int getvalue2MaxCount() {
    return 1;
  }
  
  public int getvalue2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "value");
  }
  
  public boolean hasvalue2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value");
  }
  
  public gles_texture_pipeline newvalue2() {
    return new gles_texture_pipeline(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "value"));
  }
  
  public gles_texture_pipeline getvalue2At(int paramInt) throws Exception {
    return new gles_texture_pipeline(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "value", paramInt));
  }
  
  public Node getStartingvalue2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value");
  }
  
  public Node getAdvancedvalue2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value", paramNode);
  }
  
  public gles_texture_pipeline getvalue2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texture_pipeline(paramNode);
  }
  
  public gles_texture_pipeline getvalue2() throws Exception {
    return getvalue2At(0);
  }
  
  public void removevalue2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "value", paramInt);
  }
  
  public void removevalue2() {
    removevalue2At(0);
  }
  
  public Node addvalue2(gles_texture_pipeline paramgles_texture_pipeline) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "value", paramgles_texture_pipeline);
  }
  
  public void insertvalue2At(gles_texture_pipeline paramgles_texture_pipeline, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "value", paramInt, paramgles_texture_pipeline);
  }
  
  public void replacevalue2At(gles_texture_pipeline paramgles_texture_pipeline, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "value", paramInt, paramgles_texture_pipeline);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\texture_pipelineType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */