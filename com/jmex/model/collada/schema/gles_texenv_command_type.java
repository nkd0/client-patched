package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class gles_texenv_command_type extends Node {
  public gles_texenv_command_type(gles_texenv_command_type paramgles_texenv_command_type) {
    super(paramgles_texenv_command_type);
  }
  
  public gles_texenv_command_type(Node paramNode) {
    super(paramNode);
  }
  
  public gles_texenv_command_type(Document paramDocument) {
    super(paramDocument);
  }
  
  public gles_texenv_command_type(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "operator"); node != null; node = getDomNextChild(0, null, "operator", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "unit"); node != null; node = getDomNextChild(0, null, "unit", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", node)) {
      internalAdjustPrefix(node, true);
      (new gles_texture_constant_type(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "gles_texenv_command_type");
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
  
  public gles_texenv_mode_enums newoperator() {
    return new gles_texenv_mode_enums();
  }
  
  public gles_texenv_mode_enums getoperatorAt(int paramInt) throws Exception {
    return new gles_texenv_mode_enums(getDomNodeValue(getDomChildAt(0, null, "operator", paramInt)));
  }
  
  public Node getStartingoperatorCursor() throws Exception {
    return getDomFirstChild(0, null, "operator");
  }
  
  public Node getAdvancedoperatorCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "operator", paramNode);
  }
  
  public gles_texenv_mode_enums getoperatorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texenv_mode_enums(getDomNodeValue(paramNode));
  }
  
  public gles_texenv_mode_enums getoperator() throws Exception {
    return getoperatorAt(0);
  }
  
  public void removeoperatorAt(int paramInt) {
    removeDomChildAt(0, null, "operator", paramInt);
  }
  
  public void removeoperator() {
    removeoperatorAt(0);
  }
  
  public Node addoperator(gles_texenv_mode_enums paramgles_texenv_mode_enums) {
    return paramgles_texenv_mode_enums.isNull() ? null : appendDomChild(0, null, "operator", paramgles_texenv_mode_enums.toString());
  }
  
  public Node addoperator(String paramString) throws Exception {
    return addoperator(new gles_texenv_mode_enums(paramString));
  }
  
  public void insertoperatorAt(gles_texenv_mode_enums paramgles_texenv_mode_enums, int paramInt) {
    insertDomChildAt(0, null, "operator", paramInt, paramgles_texenv_mode_enums.toString());
  }
  
  public void insertoperatorAt(String paramString, int paramInt) throws Exception {
    insertoperatorAt(new gles_texenv_mode_enums(paramString), paramInt);
  }
  
  public void replaceoperatorAt(gles_texenv_mode_enums paramgles_texenv_mode_enums, int paramInt) {
    replaceDomChildAt(0, null, "operator", paramInt, paramgles_texenv_mode_enums.toString());
  }
  
  public void replaceoperatorAt(String paramString, int paramInt) throws Exception {
    replaceoperatorAt(new gles_texenv_mode_enums(paramString), paramInt);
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
  
  public static int getconstantMinCount() {
    return 0;
  }
  
  public static int getconstantMaxCount() {
    return 1;
  }
  
  public int getconstantCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "constant");
  }
  
  public boolean hasconstant() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant");
  }
  
  public gles_texture_constant_type newconstant() {
    return new gles_texture_constant_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "constant"));
  }
  
  public gles_texture_constant_type getconstantAt(int paramInt) throws Exception {
    return new gles_texture_constant_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt));
  }
  
  public Node getStartingconstantCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant");
  }
  
  public Node getAdvancedconstantCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", paramNode);
  }
  
  public gles_texture_constant_type getconstantValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texture_constant_type(paramNode);
  }
  
  public gles_texture_constant_type getconstant() throws Exception {
    return getconstantAt(0);
  }
  
  public void removeconstantAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt);
  }
  
  public void removeconstant() {
    removeconstantAt(0);
  }
  
  public Node addconstant(gles_texture_constant_type paramgles_texture_constant_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "constant", paramgles_texture_constant_type);
  }
  
  public void insertconstantAt(gles_texture_constant_type paramgles_texture_constant_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt, paramgles_texture_constant_type);
  }
  
  public void replaceconstantAt(gles_texture_constant_type paramgles_texture_constant_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt, paramgles_texture_constant_type);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_texenv_command_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */