package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.types.SchemaType;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class paramType3 extends Node {
  public paramType3(paramType3 paramparamType3) {
    super(paramparamType3);
  }
  
  public paramType3(Node paramNode) {
    super(paramNode);
  }
  
  public paramType3(Document paramDocument) {
    super(paramDocument);
  }
  
  public paramType3(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public SchemaString getValue() {
    return new SchemaString(getDomNodeValue(this.domNode));
  }
  
  public void setValue(SchemaType paramSchemaType) {
    setDomNodeValue(this.domNode, paramSchemaType.toString());
  }
  
  public void assign(SchemaType paramSchemaType) {
    setValue(paramSchemaType);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "semantic"); node != null; node = getDomNextChild(0, null, "semantic", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "type"); node != null; node = getDomNextChild(0, null, "type", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "param");
  }
  
  public static int getnameMinCount() {
    return 0;
  }
  
  public static int getnameMaxCount() {
    return 1;
  }
  
  public int getnameCount() {
    return getDomChildCount(0, null, "name");
  }
  
  public boolean hasname() {
    return hasDomChild(0, null, "name");
  }
  
  public SchemaNCName newname() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getnameAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "name", paramInt)));
  }
  
  public Node getStartingnameCursor() throws Exception {
    return getDomFirstChild(0, null, "name");
  }
  
  public Node getAdvancednameCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "name", paramNode);
  }
  
  public SchemaNCName getnameValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getname() throws Exception {
    return getnameAt(0);
  }
  
  public void removenameAt(int paramInt) {
    removeDomChildAt(0, null, "name", paramInt);
  }
  
  public void removename() {
    removenameAt(0);
  }
  
  public Node addname(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "name", paramSchemaNCName.toString());
  }
  
  public Node addname(String paramString) throws Exception {
    return addname(new SchemaNCName(paramString));
  }
  
  public void insertnameAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "name", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertnameAt(String paramString, int paramInt) throws Exception {
    insertnameAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacenameAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "name", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacenameAt(String paramString, int paramInt) throws Exception {
    replacenameAt(new SchemaNCName(paramString), paramInt);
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
  
  public static int getsemanticMinCount() {
    return 0;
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
  
  public SchemaNMToken newsemantic() {
    return new SchemaNMToken();
  }
  
  public SchemaNMToken getsemanticAt(int paramInt) throws Exception {
    return new SchemaNMToken(getDomNodeValue(getDomChildAt(0, null, "semantic", paramInt)));
  }
  
  public Node getStartingsemanticCursor() throws Exception {
    return getDomFirstChild(0, null, "semantic");
  }
  
  public Node getAdvancedsemanticCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "semantic", paramNode);
  }
  
  public SchemaNMToken getsemanticValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNMToken(getDomNodeValue(paramNode));
  }
  
  public SchemaNMToken getsemantic() throws Exception {
    return getsemanticAt(0);
  }
  
  public void removesemanticAt(int paramInt) {
    removeDomChildAt(0, null, "semantic", paramInt);
  }
  
  public void removesemantic() {
    removesemanticAt(0);
  }
  
  public Node addsemantic(SchemaNMToken paramSchemaNMToken) {
    return paramSchemaNMToken.isNull() ? null : appendDomChild(0, null, "semantic", paramSchemaNMToken.toString());
  }
  
  public Node addsemantic(String paramString) throws Exception {
    return addsemantic(new SchemaNMToken(paramString));
  }
  
  public void insertsemanticAt(SchemaNMToken paramSchemaNMToken, int paramInt) {
    insertDomChildAt(0, null, "semantic", paramInt, paramSchemaNMToken.toString());
  }
  
  public void insertsemanticAt(String paramString, int paramInt) throws Exception {
    insertsemanticAt(new SchemaNMToken(paramString), paramInt);
  }
  
  public void replacesemanticAt(SchemaNMToken paramSchemaNMToken, int paramInt) {
    replaceDomChildAt(0, null, "semantic", paramInt, paramSchemaNMToken.toString());
  }
  
  public void replacesemanticAt(String paramString, int paramInt) throws Exception {
    replacesemanticAt(new SchemaNMToken(paramString), paramInt);
  }
  
  public static int gettypeMinCount() {
    return 1;
  }
  
  public static int gettypeMaxCount() {
    return 1;
  }
  
  public int gettypeCount() {
    return getDomChildCount(0, null, "type");
  }
  
  public boolean hastype() {
    return hasDomChild(0, null, "type");
  }
  
  public SchemaNMToken newtype() {
    return new SchemaNMToken();
  }
  
  public SchemaNMToken gettypeAt(int paramInt) throws Exception {
    return new SchemaNMToken(getDomNodeValue(getDomChildAt(0, null, "type", paramInt)));
  }
  
  public Node getStartingtypeCursor() throws Exception {
    return getDomFirstChild(0, null, "type");
  }
  
  public Node getAdvancedtypeCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "type", paramNode);
  }
  
  public SchemaNMToken gettypeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNMToken(getDomNodeValue(paramNode));
  }
  
  public SchemaNMToken gettype() throws Exception {
    return gettypeAt(0);
  }
  
  public void removetypeAt(int paramInt) {
    removeDomChildAt(0, null, "type", paramInt);
  }
  
  public void removetype() {
    removetypeAt(0);
  }
  
  public Node addtype(SchemaNMToken paramSchemaNMToken) {
    return paramSchemaNMToken.isNull() ? null : appendDomChild(0, null, "type", paramSchemaNMToken.toString());
  }
  
  public Node addtype(String paramString) throws Exception {
    return addtype(new SchemaNMToken(paramString));
  }
  
  public void inserttypeAt(SchemaNMToken paramSchemaNMToken, int paramInt) {
    insertDomChildAt(0, null, "type", paramInt, paramSchemaNMToken.toString());
  }
  
  public void inserttypeAt(String paramString, int paramInt) throws Exception {
    inserttypeAt(new SchemaNMToken(paramString), paramInt);
  }
  
  public void replacetypeAt(SchemaNMToken paramSchemaNMToken, int paramInt) {
    replaceDomChildAt(0, null, "type", paramInt, paramSchemaNMToken.toString());
  }
  
  public void replacetypeAt(String paramString, int paramInt) throws Exception {
    replacetypeAt(new SchemaNMToken(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\paramType3.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */