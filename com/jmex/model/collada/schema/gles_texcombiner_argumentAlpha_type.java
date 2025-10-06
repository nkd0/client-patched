package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class gles_texcombiner_argumentAlpha_type extends Node {
  public gles_texcombiner_argumentAlpha_type(gles_texcombiner_argumentAlpha_type paramgles_texcombiner_argumentAlpha_type) {
    super(paramgles_texcombiner_argumentAlpha_type);
  }
  
  public gles_texcombiner_argumentAlpha_type(Node paramNode) {
    super(paramNode);
  }
  
  public gles_texcombiner_argumentAlpha_type(Document paramDocument) {
    super(paramDocument);
  }
  
  public gles_texcombiner_argumentAlpha_type(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "source"); node != null; node = getDomNextChild(0, null, "source", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "operand"); node != null; node = getDomNextChild(0, null, "operand", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "unit"); node != null; node = getDomNextChild(0, null, "unit", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "gles_texcombiner_argumentAlpha_type");
  }
  
  public static int getsourceMinCount() {
    return 0;
  }
  
  public static int getsourceMaxCount() {
    return 1;
  }
  
  public int getsourceCount() {
    return getDomChildCount(0, null, "source");
  }
  
  public boolean hassource() {
    return hasDomChild(0, null, "source");
  }
  
  public gles_texcombiner_source_enums newsource() {
    return new gles_texcombiner_source_enums();
  }
  
  public gles_texcombiner_source_enums getsourceAt(int paramInt) throws Exception {
    return new gles_texcombiner_source_enums(getDomNodeValue(getDomChildAt(0, null, "source", paramInt)));
  }
  
  public Node getStartingsourceCursor() throws Exception {
    return getDomFirstChild(0, null, "source");
  }
  
  public Node getAdvancedsourceCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "source", paramNode);
  }
  
  public gles_texcombiner_source_enums getsourceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texcombiner_source_enums(getDomNodeValue(paramNode));
  }
  
  public gles_texcombiner_source_enums getsource() throws Exception {
    return getsourceAt(0);
  }
  
  public void removesourceAt(int paramInt) {
    removeDomChildAt(0, null, "source", paramInt);
  }
  
  public void removesource() {
    removesourceAt(0);
  }
  
  public Node addsource(gles_texcombiner_source_enums paramgles_texcombiner_source_enums) {
    return paramgles_texcombiner_source_enums.isNull() ? null : appendDomChild(0, null, "source", paramgles_texcombiner_source_enums.toString());
  }
  
  public Node addsource(String paramString) throws Exception {
    return addsource(new gles_texcombiner_source_enums(paramString));
  }
  
  public void insertsourceAt(gles_texcombiner_source_enums paramgles_texcombiner_source_enums, int paramInt) {
    insertDomChildAt(0, null, "source", paramInt, paramgles_texcombiner_source_enums.toString());
  }
  
  public void insertsourceAt(String paramString, int paramInt) throws Exception {
    insertsourceAt(new gles_texcombiner_source_enums(paramString), paramInt);
  }
  
  public void replacesourceAt(gles_texcombiner_source_enums paramgles_texcombiner_source_enums, int paramInt) {
    replaceDomChildAt(0, null, "source", paramInt, paramgles_texcombiner_source_enums.toString());
  }
  
  public void replacesourceAt(String paramString, int paramInt) throws Exception {
    replacesourceAt(new gles_texcombiner_source_enums(paramString), paramInt);
  }
  
  public static int getoperandMinCount() {
    return 0;
  }
  
  public static int getoperandMaxCount() {
    return 1;
  }
  
  public int getoperandCount() {
    return getDomChildCount(0, null, "operand");
  }
  
  public boolean hasoperand() {
    return hasDomChild(0, null, "operand");
  }
  
  public gles_texcombiner_operandAlpha_enums newoperand() {
    return new gles_texcombiner_operandAlpha_enums();
  }
  
  public gles_texcombiner_operandAlpha_enums getoperandAt(int paramInt) throws Exception {
    return new gles_texcombiner_operandAlpha_enums(getDomNodeValue(getDomChildAt(0, null, "operand", paramInt)));
  }
  
  public Node getStartingoperandCursor() throws Exception {
    return getDomFirstChild(0, null, "operand");
  }
  
  public Node getAdvancedoperandCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "operand", paramNode);
  }
  
  public gles_texcombiner_operandAlpha_enums getoperandValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texcombiner_operandAlpha_enums(getDomNodeValue(paramNode));
  }
  
  public gles_texcombiner_operandAlpha_enums getoperand() throws Exception {
    return getoperandAt(0);
  }
  
  public void removeoperandAt(int paramInt) {
    removeDomChildAt(0, null, "operand", paramInt);
  }
  
  public void removeoperand() {
    removeoperandAt(0);
  }
  
  public Node addoperand(gles_texcombiner_operandAlpha_enums paramgles_texcombiner_operandAlpha_enums) {
    return paramgles_texcombiner_operandAlpha_enums.isNull() ? null : appendDomChild(0, null, "operand", paramgles_texcombiner_operandAlpha_enums.toString());
  }
  
  public Node addoperand(String paramString) throws Exception {
    return addoperand(new gles_texcombiner_operandAlpha_enums(paramString));
  }
  
  public void insertoperandAt(gles_texcombiner_operandAlpha_enums paramgles_texcombiner_operandAlpha_enums, int paramInt) {
    insertDomChildAt(0, null, "operand", paramInt, paramgles_texcombiner_operandAlpha_enums.toString());
  }
  
  public void insertoperandAt(String paramString, int paramInt) throws Exception {
    insertoperandAt(new gles_texcombiner_operandAlpha_enums(paramString), paramInt);
  }
  
  public void replaceoperandAt(gles_texcombiner_operandAlpha_enums paramgles_texcombiner_operandAlpha_enums, int paramInt) {
    replaceDomChildAt(0, null, "operand", paramInt, paramgles_texcombiner_operandAlpha_enums.toString());
  }
  
  public void replaceoperandAt(String paramString, int paramInt) throws Exception {
    replaceoperandAt(new gles_texcombiner_operandAlpha_enums(paramString), paramInt);
  }
  
  public static int getunitMinCount() {
    return 0;
  }
  
  public static int getunitMaxCount() {
    return 1;
  }
  
  public int getunitCount() {
    return getDomChildCount(0, null, "unit");
  }
  
  public boolean hasunit() {
    return hasDomChild(0, null, "unit");
  }
  
  public SchemaNCName newunit() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getunitAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "unit", paramInt)));
  }
  
  public Node getStartingunitCursor() throws Exception {
    return getDomFirstChild(0, null, "unit");
  }
  
  public Node getAdvancedunitCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "unit", paramNode);
  }
  
  public SchemaNCName getunitValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getunit() throws Exception {
    return getunitAt(0);
  }
  
  public void removeunitAt(int paramInt) {
    removeDomChildAt(0, null, "unit", paramInt);
  }
  
  public void removeunit() {
    removeunitAt(0);
  }
  
  public Node addunit(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "unit", paramSchemaNCName.toString());
  }
  
  public Node addunit(String paramString) throws Exception {
    return addunit(new SchemaNCName(paramString));
  }
  
  public void insertunitAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "unit", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertunitAt(String paramString, int paramInt) throws Exception {
    insertunitAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replaceunitAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "unit", paramInt, paramSchemaNCName.toString());
  }
  
  public void replaceunitAt(String paramString, int paramInt) throws Exception {
    replaceunitAt(new SchemaNCName(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_texcombiner_argumentAlpha_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */