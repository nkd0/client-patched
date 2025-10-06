package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class gles_texture_pipeline extends Node {
  public gles_texture_pipeline(gles_texture_pipeline paramgles_texture_pipeline) {
    super(paramgles_texture_pipeline);
  }
  
  public gles_texture_pipeline(Node paramNode) {
    super(paramNode);
  }
  
  public gles_texture_pipeline(Document paramDocument) {
    super(paramDocument);
  }
  
  public gles_texture_pipeline(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texcombiner"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texcombiner", node)) {
      internalAdjustPrefix(node, true);
      (new gles_texcombiner_command_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texenv"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texenv", node)) {
      internalAdjustPrefix(node, true);
      (new gles_texenv_command_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "gles_texture_pipeline");
  }
  
  public static int getsidMinCount() {
    return 0;
  }
  
  public static int getsidMaxCount() {
    return 1;
  }
  
  public int getsidCount() {
    return getDomChildCount(0, null, "sid");
  }
  
  public boolean hassid() {
    return hasDomChild(0, null, "sid");
  }
  
  public SchemaNCName newsid() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getsidAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "sid", paramInt)));
  }
  
  public Node getStartingsidCursor() throws Exception {
    return getDomFirstChild(0, null, "sid");
  }
  
  public Node getAdvancedsidCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "sid", paramNode);
  }
  
  public SchemaNCName getsidValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getsid() throws Exception {
    return getsidAt(0);
  }
  
  public void removesidAt(int paramInt) {
    removeDomChildAt(0, null, "sid", paramInt);
  }
  
  public void removesid() {
    removesidAt(0);
  }
  
  public Node addsid(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "sid", paramSchemaNCName.toString());
  }
  
  public Node addsid(String paramString) throws Exception {
    return addsid(new SchemaNCName(paramString));
  }
  
  public void insertsidAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "sid", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertsidAt(String paramString, int paramInt) throws Exception {
    insertsidAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacesidAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "sid", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacesidAt(String paramString, int paramInt) throws Exception {
    replacesidAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int gettexcombinerMinCount() {
    return 1;
  }
  
  public static int gettexcombinerMaxCount() {
    return 1;
  }
  
  public int gettexcombinerCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texcombiner");
  }
  
  public boolean hastexcombiner() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texcombiner");
  }
  
  public gles_texcombiner_command_type newtexcombiner() {
    return new gles_texcombiner_command_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texcombiner"));
  }
  
  public gles_texcombiner_command_type gettexcombinerAt(int paramInt) throws Exception {
    return new gles_texcombiner_command_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texcombiner", paramInt));
  }
  
  public Node getStartingtexcombinerCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texcombiner");
  }
  
  public Node getAdvancedtexcombinerCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texcombiner", paramNode);
  }
  
  public gles_texcombiner_command_type gettexcombinerValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texcombiner_command_type(paramNode);
  }
  
  public gles_texcombiner_command_type gettexcombiner() throws Exception {
    return gettexcombinerAt(0);
  }
  
  public void removetexcombinerAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texcombiner", paramInt);
  }
  
  public void removetexcombiner() {
    removetexcombinerAt(0);
  }
  
  public Node addtexcombiner(gles_texcombiner_command_type paramgles_texcombiner_command_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texcombiner", paramgles_texcombiner_command_type);
  }
  
  public void inserttexcombinerAt(gles_texcombiner_command_type paramgles_texcombiner_command_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texcombiner", paramInt, paramgles_texcombiner_command_type);
  }
  
  public void replacetexcombinerAt(gles_texcombiner_command_type paramgles_texcombiner_command_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texcombiner", paramInt, paramgles_texcombiner_command_type);
  }
  
  public static int gettexenvMinCount() {
    return 1;
  }
  
  public static int gettexenvMaxCount() {
    return 1;
  }
  
  public int gettexenvCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texenv");
  }
  
  public boolean hastexenv() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texenv");
  }
  
  public gles_texenv_command_type newtexenv() {
    return new gles_texenv_command_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texenv"));
  }
  
  public gles_texenv_command_type gettexenvAt(int paramInt) throws Exception {
    return new gles_texenv_command_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texenv", paramInt));
  }
  
  public Node getStartingtexenvCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texenv");
  }
  
  public Node getAdvancedtexenvCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texenv", paramNode);
  }
  
  public gles_texenv_command_type gettexenvValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texenv_command_type(paramNode);
  }
  
  public gles_texenv_command_type gettexenv() throws Exception {
    return gettexenvAt(0);
  }
  
  public void removetexenvAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texenv", paramInt);
  }
  
  public void removetexenv() {
    removetexenvAt(0);
  }
  
  public Node addtexenv(gles_texenv_command_type paramgles_texenv_command_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texenv", paramgles_texenv_command_type);
  }
  
  public void inserttexenvAt(gles_texenv_command_type paramgles_texenv_command_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texenv", paramInt, paramgles_texenv_command_type);
  }
  
  public void replacetexenvAt(gles_texenv_command_type paramgles_texenv_command_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texenv", paramInt, paramgles_texenv_command_type);
  }
  
  public static int getextraMinCount() {
    return 1;
  }
  
  public static int getextraMaxCount() {
    return 1;
  }
  
  public int getextraCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "extra");
  }
  
  public boolean hasextra() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra");
  }
  
  public extraType newextra() {
    return new extraType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "extra"));
  }
  
  public extraType getextraAt(int paramInt) throws Exception {
    return new extraType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt));
  }
  
  public Node getStartingextraCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra");
  }
  
  public Node getAdvancedextraCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", paramNode);
  }
  
  public extraType getextraValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new extraType(paramNode);
  }
  
  public extraType getextra() throws Exception {
    return getextraAt(0);
  }
  
  public void removeextraAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt);
  }
  
  public void removeextra() {
    removeextraAt(0);
  }
  
  public Node addextra(extraType paramextraType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "extra", paramextraType);
  }
  
  public void insertextraAt(extraType paramextraType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt, paramextraType);
  }
  
  public void replaceextraAt(extraType paramextraType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt, paramextraType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_texture_pipeline.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */