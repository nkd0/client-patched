package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaFloat;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class gles_texcombiner_commandAlpha_type extends Node {
  public gles_texcombiner_commandAlpha_type(gles_texcombiner_commandAlpha_type paramgles_texcombiner_commandAlpha_type) {
    super(paramgles_texcombiner_commandAlpha_type);
  }
  
  public gles_texcombiner_commandAlpha_type(Node paramNode) {
    super(paramNode);
  }
  
  public gles_texcombiner_commandAlpha_type(Document paramDocument) {
    super(paramDocument);
  }
  
  public gles_texcombiner_commandAlpha_type(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "operator"); node != null; node = getDomNextChild(0, null, "operator", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "scale"); node != null; node = getDomNextChild(0, null, "scale", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "argument"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "argument", node)) {
      internalAdjustPrefix(node, true);
      (new gles_texcombiner_argumentAlpha_type(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "gles_texcombiner_commandAlpha_type");
  }
  
  public static int getoperatorMinCount() {
    return 0;
  }
  
  public static int getoperatorMaxCount() {
    return 1;
  }
  
  public int getoperatorCount() {
    return getDomChildCount(0, null, "operator");
  }
  
  public boolean hasoperator() {
    return hasDomChild(0, null, "operator");
  }
  
  public gles_texcombiner_operatorAlpha_enums newoperator() {
    return new gles_texcombiner_operatorAlpha_enums();
  }
  
  public gles_texcombiner_operatorAlpha_enums getoperatorAt(int paramInt) throws Exception {
    return new gles_texcombiner_operatorAlpha_enums(getDomNodeValue(getDomChildAt(0, null, "operator", paramInt)));
  }
  
  public Node getStartingoperatorCursor() throws Exception {
    return getDomFirstChild(0, null, "operator");
  }
  
  public Node getAdvancedoperatorCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "operator", paramNode);
  }
  
  public gles_texcombiner_operatorAlpha_enums getoperatorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texcombiner_operatorAlpha_enums(getDomNodeValue(paramNode));
  }
  
  public gles_texcombiner_operatorAlpha_enums getoperator() throws Exception {
    return getoperatorAt(0);
  }
  
  public void removeoperatorAt(int paramInt) {
    removeDomChildAt(0, null, "operator", paramInt);
  }
  
  public void removeoperator() {
    removeoperatorAt(0);
  }
  
  public Node addoperator(gles_texcombiner_operatorAlpha_enums paramgles_texcombiner_operatorAlpha_enums) {
    return paramgles_texcombiner_operatorAlpha_enums.isNull() ? null : appendDomChild(0, null, "operator", paramgles_texcombiner_operatorAlpha_enums.toString());
  }
  
  public Node addoperator(String paramString) throws Exception {
    return addoperator(new gles_texcombiner_operatorAlpha_enums(paramString));
  }
  
  public void insertoperatorAt(gles_texcombiner_operatorAlpha_enums paramgles_texcombiner_operatorAlpha_enums, int paramInt) {
    insertDomChildAt(0, null, "operator", paramInt, paramgles_texcombiner_operatorAlpha_enums.toString());
  }
  
  public void insertoperatorAt(String paramString, int paramInt) throws Exception {
    insertoperatorAt(new gles_texcombiner_operatorAlpha_enums(paramString), paramInt);
  }
  
  public void replaceoperatorAt(gles_texcombiner_operatorAlpha_enums paramgles_texcombiner_operatorAlpha_enums, int paramInt) {
    replaceDomChildAt(0, null, "operator", paramInt, paramgles_texcombiner_operatorAlpha_enums.toString());
  }
  
  public void replaceoperatorAt(String paramString, int paramInt) throws Exception {
    replaceoperatorAt(new gles_texcombiner_operatorAlpha_enums(paramString), paramInt);
  }
  
  public static int getscaleMinCount() {
    return 0;
  }
  
  public static int getscaleMaxCount() {
    return 1;
  }
  
  public int getscaleCount() {
    return getDomChildCount(0, null, "scale");
  }
  
  public boolean hasscale() {
    return hasDomChild(0, null, "scale");
  }
  
  public SchemaFloat newscale() {
    return new SchemaFloat();
  }
  
  public SchemaFloat getscaleAt(int paramInt) throws Exception {
    return new SchemaFloat(getDomNodeValue(getDomChildAt(0, null, "scale", paramInt)));
  }
  
  public Node getStartingscaleCursor() throws Exception {
    return getDomFirstChild(0, null, "scale");
  }
  
  public Node getAdvancedscaleCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "scale", paramNode);
  }
  
  public SchemaFloat getscaleValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaFloat(getDomNodeValue(paramNode));
  }
  
  public SchemaFloat getscale() throws Exception {
    return getscaleAt(0);
  }
  
  public void removescaleAt(int paramInt) {
    removeDomChildAt(0, null, "scale", paramInt);
  }
  
  public void removescale() {
    removescaleAt(0);
  }
  
  public Node addscale(SchemaFloat paramSchemaFloat) {
    return paramSchemaFloat.isNull() ? null : appendDomChild(0, null, "scale", paramSchemaFloat.toString());
  }
  
  public Node addscale(String paramString) throws Exception {
    return addscale(new SchemaFloat(paramString));
  }
  
  public void insertscaleAt(SchemaFloat paramSchemaFloat, int paramInt) {
    insertDomChildAt(0, null, "scale", paramInt, paramSchemaFloat.toString());
  }
  
  public void insertscaleAt(String paramString, int paramInt) throws Exception {
    insertscaleAt(new SchemaFloat(paramString), paramInt);
  }
  
  public void replacescaleAt(SchemaFloat paramSchemaFloat, int paramInt) {
    replaceDomChildAt(0, null, "scale", paramInt, paramSchemaFloat.toString());
  }
  
  public void replacescaleAt(String paramString, int paramInt) throws Exception {
    replacescaleAt(new SchemaFloat(paramString), paramInt);
  }
  
  public static int getargumentMinCount() {
    return 1;
  }
  
  public static int getargumentMaxCount() {
    return 3;
  }
  
  public int getargumentCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "argument");
  }
  
  public boolean hasargument() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "argument");
  }
  
  public gles_texcombiner_argumentAlpha_type newargument() {
    return new gles_texcombiner_argumentAlpha_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "argument"));
  }
  
  public gles_texcombiner_argumentAlpha_type getargumentAt(int paramInt) throws Exception {
    return new gles_texcombiner_argumentAlpha_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "argument", paramInt));
  }
  
  public Node getStartingargumentCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "argument");
  }
  
  public Node getAdvancedargumentCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "argument", paramNode);
  }
  
  public gles_texcombiner_argumentAlpha_type getargumentValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texcombiner_argumentAlpha_type(paramNode);
  }
  
  public gles_texcombiner_argumentAlpha_type getargument() throws Exception {
    return getargumentAt(0);
  }
  
  public void removeargumentAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "argument", paramInt);
  }
  
  public void removeargument() {
    while (hasargument())
      removeargumentAt(0); 
  }
  
  public Node addargument(gles_texcombiner_argumentAlpha_type paramgles_texcombiner_argumentAlpha_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "argument", paramgles_texcombiner_argumentAlpha_type);
  }
  
  public void insertargumentAt(gles_texcombiner_argumentAlpha_type paramgles_texcombiner_argumentAlpha_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "argument", paramInt, paramgles_texcombiner_argumentAlpha_type);
  }
  
  public void replaceargumentAt(gles_texcombiner_argumentAlpha_type paramgles_texcombiner_argumentAlpha_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "argument", paramInt, paramgles_texcombiner_argumentAlpha_type);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_texcombiner_commandAlpha_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */