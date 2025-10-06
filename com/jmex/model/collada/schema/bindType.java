package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaToken;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class bindType extends Node {
  public bindType(bindType parambindType) {
    super(parambindType);
  }
  
  public bindType(Node paramNode) {
    super(paramNode);
  }
  
  public bindType(Document paramDocument) {
    super(paramDocument);
  }
  
  public bindType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "semantic"); node != null; node = getDomNextChild(0, null, "semantic", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "target"); node != null; node = getDomNextChild(0, null, "target", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "bind");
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
  
  public static int gettargetMinCount() {
    return 1;
  }
  
  public static int gettargetMaxCount() {
    return 1;
  }
  
  public int gettargetCount() {
    return getDomChildCount(0, null, "target");
  }
  
  public boolean hastarget() {
    return hasDomChild(0, null, "target");
  }
  
  public SchemaToken newtarget() {
    return new SchemaToken();
  }
  
  public SchemaToken gettargetAt(int paramInt) throws Exception {
    return new SchemaToken(getDomNodeValue(getDomChildAt(0, null, "target", paramInt)));
  }
  
  public Node getStartingtargetCursor() throws Exception {
    return getDomFirstChild(0, null, "target");
  }
  
  public Node getAdvancedtargetCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "target", paramNode);
  }
  
  public SchemaToken gettargetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaToken(getDomNodeValue(paramNode));
  }
  
  public SchemaToken gettarget() throws Exception {
    return gettargetAt(0);
  }
  
  public void removetargetAt(int paramInt) {
    removeDomChildAt(0, null, "target", paramInt);
  }
  
  public void removetarget() {
    removetargetAt(0);
  }
  
  public Node addtarget(SchemaToken paramSchemaToken) {
    return paramSchemaToken.isNull() ? null : appendDomChild(0, null, "target", paramSchemaToken.toString());
  }
  
  public Node addtarget(String paramString) throws Exception {
    return addtarget(new SchemaToken(paramString));
  }
  
  public void inserttargetAt(SchemaToken paramSchemaToken, int paramInt) {
    insertDomChildAt(0, null, "target", paramInt, paramSchemaToken.toString());
  }
  
  public void inserttargetAt(String paramString, int paramInt) throws Exception {
    inserttargetAt(new SchemaToken(paramString), paramInt);
  }
  
  public void replacetargetAt(SchemaToken paramSchemaToken, int paramInt) {
    replaceDomChildAt(0, null, "target", paramInt, paramSchemaToken.toString());
  }
  
  public void replacetargetAt(String paramString, int paramInt) throws Exception {
    replacetargetAt(new SchemaToken(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\bindType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */