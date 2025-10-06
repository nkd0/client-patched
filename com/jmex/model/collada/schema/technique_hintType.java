package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class technique_hintType extends Node {
  public technique_hintType(technique_hintType paramtechnique_hintType) {
    super(paramtechnique_hintType);
  }
  
  public technique_hintType(Node paramNode) {
    super(paramNode);
  }
  
  public technique_hintType(Document paramDocument) {
    super(paramDocument);
  }
  
  public technique_hintType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "platform"); node != null; node = getDomNextChild(0, null, "platform", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "profile"); node != null; node = getDomNextChild(0, null, "profile", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "ref"); node != null; node = getDomNextChild(0, null, "ref", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique_hint");
  }
  
  public static int getplatformMinCount() {
    return 0;
  }
  
  public static int getplatformMaxCount() {
    return 1;
  }
  
  public int getplatformCount() {
    return getDomChildCount(0, null, "platform");
  }
  
  public boolean hasplatform() {
    return hasDomChild(0, null, "platform");
  }
  
  public SchemaNCName newplatform() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getplatformAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "platform", paramInt)));
  }
  
  public Node getStartingplatformCursor() throws Exception {
    return getDomFirstChild(0, null, "platform");
  }
  
  public Node getAdvancedplatformCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "platform", paramNode);
  }
  
  public SchemaNCName getplatformValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getplatform() throws Exception {
    return getplatformAt(0);
  }
  
  public void removeplatformAt(int paramInt) {
    removeDomChildAt(0, null, "platform", paramInt);
  }
  
  public void removeplatform() {
    removeplatformAt(0);
  }
  
  public Node addplatform(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "platform", paramSchemaNCName.toString());
  }
  
  public Node addplatform(String paramString) throws Exception {
    return addplatform(new SchemaNCName(paramString));
  }
  
  public void insertplatformAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "platform", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertplatformAt(String paramString, int paramInt) throws Exception {
    insertplatformAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replaceplatformAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "platform", paramInt, paramSchemaNCName.toString());
  }
  
  public void replaceplatformAt(String paramString, int paramInt) throws Exception {
    replaceplatformAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getprofileMinCount() {
    return 0;
  }
  
  public static int getprofileMaxCount() {
    return 1;
  }
  
  public int getprofileCount() {
    return getDomChildCount(0, null, "profile");
  }
  
  public boolean hasprofile() {
    return hasDomChild(0, null, "profile");
  }
  
  public SchemaNCName newprofile() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getprofileAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "profile", paramInt)));
  }
  
  public Node getStartingprofileCursor() throws Exception {
    return getDomFirstChild(0, null, "profile");
  }
  
  public Node getAdvancedprofileCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "profile", paramNode);
  }
  
  public SchemaNCName getprofileValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getprofile() throws Exception {
    return getprofileAt(0);
  }
  
  public void removeprofileAt(int paramInt) {
    removeDomChildAt(0, null, "profile", paramInt);
  }
  
  public void removeprofile() {
    removeprofileAt(0);
  }
  
  public Node addprofile(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "profile", paramSchemaNCName.toString());
  }
  
  public Node addprofile(String paramString) throws Exception {
    return addprofile(new SchemaNCName(paramString));
  }
  
  public void insertprofileAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "profile", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertprofileAt(String paramString, int paramInt) throws Exception {
    insertprofileAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replaceprofileAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "profile", paramInt, paramSchemaNCName.toString());
  }
  
  public void replaceprofileAt(String paramString, int paramInt) throws Exception {
    replaceprofileAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getrefMinCount() {
    return 1;
  }
  
  public static int getrefMaxCount() {
    return 1;
  }
  
  public int getrefCount() {
    return getDomChildCount(0, null, "ref");
  }
  
  public boolean hasref() {
    return hasDomChild(0, null, "ref");
  }
  
  public SchemaNCName newref() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getrefAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "ref", paramInt)));
  }
  
  public Node getStartingrefCursor() throws Exception {
    return getDomFirstChild(0, null, "ref");
  }
  
  public Node getAdvancedrefCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "ref", paramNode);
  }
  
  public SchemaNCName getrefValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getref() throws Exception {
    return getrefAt(0);
  }
  
  public void removerefAt(int paramInt) {
    removeDomChildAt(0, null, "ref", paramInt);
  }
  
  public void removeref() {
    removerefAt(0);
  }
  
  public Node addref(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "ref", paramSchemaNCName.toString());
  }
  
  public Node addref(String paramString) throws Exception {
    return addref(new SchemaNCName(paramString));
  }
  
  public void insertrefAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "ref", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertrefAt(String paramString, int paramInt) throws Exception {
    insertrefAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacerefAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "ref", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacerefAt(String paramString, int paramInt) throws Exception {
    replacerefAt(new SchemaNCName(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\technique_hintType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */