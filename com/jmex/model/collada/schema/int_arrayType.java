package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaInteger;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaType;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class int_arrayType extends Node {
  public int_arrayType(int_arrayType paramint_arrayType) {
    super(paramint_arrayType);
  }
  
  public int_arrayType(Node paramNode) {
    super(paramNode);
  }
  
  public int_arrayType(Document paramDocument) {
    super(paramDocument);
  }
  
  public int_arrayType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public ListOfInts getValue() {
    return new ListOfInts(getDomNodeValue(this.domNode));
  }
  
  public void setValue(SchemaType paramSchemaType) {
    setDomNodeValue(this.domNode, paramSchemaType.toString());
  }
  
  public void assign(SchemaType paramSchemaType) {
    setValue(paramSchemaType);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "count"); node != null; node = getDomNextChild(0, null, "count", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "minInclusive"); node != null; node = getDomNextChild(0, null, "minInclusive", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "maxInclusive"); node != null; node = getDomNextChild(0, null, "maxInclusive", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "int_array");
  }
  
  public static int getidMinCount() {
    return 0;
  }
  
  public static int getidMaxCount() {
    return 1;
  }
  
  public int getidCount() {
    return getDomChildCount(0, null, "id");
  }
  
  public boolean hasid() {
    return hasDomChild(0, null, "id");
  }
  
  public SchemaID newid() {
    return new SchemaID();
  }
  
  public SchemaID getidAt(int paramInt) throws Exception {
    return new SchemaID(getDomNodeValue(getDomChildAt(0, null, "id", paramInt)));
  }
  
  public Node getStartingidCursor() throws Exception {
    return getDomFirstChild(0, null, "id");
  }
  
  public Node getAdvancedidCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "id", paramNode);
  }
  
  public SchemaID getidValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaID(getDomNodeValue(paramNode));
  }
  
  public SchemaID getid() throws Exception {
    return getidAt(0);
  }
  
  public void removeidAt(int paramInt) {
    removeDomChildAt(0, null, "id", paramInt);
  }
  
  public void removeid() {
    removeidAt(0);
  }
  
  public Node addid(SchemaID paramSchemaID) {
    return paramSchemaID.isNull() ? null : appendDomChild(0, null, "id", paramSchemaID.toString());
  }
  
  public Node addid(String paramString) throws Exception {
    return addid(new SchemaID(paramString));
  }
  
  public void insertidAt(SchemaID paramSchemaID, int paramInt) {
    insertDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void insertidAt(String paramString, int paramInt) throws Exception {
    insertidAt(new SchemaID(paramString), paramInt);
  }
  
  public void replaceidAt(SchemaID paramSchemaID, int paramInt) {
    replaceDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void replaceidAt(String paramString, int paramInt) throws Exception {
    replaceidAt(new SchemaID(paramString), paramInt);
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
  
  public static int getcountMinCount() {
    return 1;
  }
  
  public static int getcountMaxCount() {
    return 1;
  }
  
  public int getcountCount() {
    return getDomChildCount(0, null, "count");
  }
  
  public boolean hascount() {
    return hasDomChild(0, null, "count");
  }
  
  public uint newcount() {
    return new uint();
  }
  
  public uint getcountAt(int paramInt) throws Exception {
    return new uint(getDomNodeValue(getDomChildAt(0, null, "count", paramInt)));
  }
  
  public Node getStartingcountCursor() throws Exception {
    return getDomFirstChild(0, null, "count");
  }
  
  public Node getAdvancedcountCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "count", paramNode);
  }
  
  public uint getcountValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new uint(getDomNodeValue(paramNode));
  }
  
  public uint getcount() throws Exception {
    return getcountAt(0);
  }
  
  public void removecountAt(int paramInt) {
    removeDomChildAt(0, null, "count", paramInt);
  }
  
  public void removecount() {
    removecountAt(0);
  }
  
  public Node addcount(uint paramuint) {
    return paramuint.isNull() ? null : appendDomChild(0, null, "count", paramuint.toString());
  }
  
  public Node addcount(String paramString) throws Exception {
    return addcount(new uint(paramString));
  }
  
  public void insertcountAt(uint paramuint, int paramInt) {
    insertDomChildAt(0, null, "count", paramInt, paramuint.toString());
  }
  
  public void insertcountAt(String paramString, int paramInt) throws Exception {
    insertcountAt(new uint(paramString), paramInt);
  }
  
  public void replacecountAt(uint paramuint, int paramInt) {
    replaceDomChildAt(0, null, "count", paramInt, paramuint.toString());
  }
  
  public void replacecountAt(String paramString, int paramInt) throws Exception {
    replacecountAt(new uint(paramString), paramInt);
  }
  
  public static int getminInclusiveMinCount() {
    return 0;
  }
  
  public static int getminInclusiveMaxCount() {
    return 1;
  }
  
  public int getminInclusiveCount() {
    return getDomChildCount(0, null, "minInclusive");
  }
  
  public boolean hasminInclusive() {
    return hasDomChild(0, null, "minInclusive");
  }
  
  public SchemaInteger newminInclusive() {
    return new SchemaInteger();
  }
  
  public SchemaInteger getminInclusiveAt(int paramInt) throws Exception {
    return new SchemaInteger(getDomNodeValue(getDomChildAt(0, null, "minInclusive", paramInt)));
  }
  
  public Node getStartingminInclusiveCursor() throws Exception {
    return getDomFirstChild(0, null, "minInclusive");
  }
  
  public Node getAdvancedminInclusiveCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "minInclusive", paramNode);
  }
  
  public SchemaInteger getminInclusiveValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaInteger(getDomNodeValue(paramNode));
  }
  
  public SchemaInteger getminInclusive() throws Exception {
    return getminInclusiveAt(0);
  }
  
  public void removeminInclusiveAt(int paramInt) {
    removeDomChildAt(0, null, "minInclusive", paramInt);
  }
  
  public void removeminInclusive() {
    removeminInclusiveAt(0);
  }
  
  public Node addminInclusive(SchemaInteger paramSchemaInteger) {
    return paramSchemaInteger.isNull() ? null : appendDomChild(0, null, "minInclusive", paramSchemaInteger.toString());
  }
  
  public Node addminInclusive(String paramString) throws Exception {
    return addminInclusive(new SchemaInteger(paramString));
  }
  
  public void insertminInclusiveAt(SchemaInteger paramSchemaInteger, int paramInt) {
    insertDomChildAt(0, null, "minInclusive", paramInt, paramSchemaInteger.toString());
  }
  
  public void insertminInclusiveAt(String paramString, int paramInt) throws Exception {
    insertminInclusiveAt(new SchemaInteger(paramString), paramInt);
  }
  
  public void replaceminInclusiveAt(SchemaInteger paramSchemaInteger, int paramInt) {
    replaceDomChildAt(0, null, "minInclusive", paramInt, paramSchemaInteger.toString());
  }
  
  public void replaceminInclusiveAt(String paramString, int paramInt) throws Exception {
    replaceminInclusiveAt(new SchemaInteger(paramString), paramInt);
  }
  
  public static int getmaxInclusiveMinCount() {
    return 0;
  }
  
  public static int getmaxInclusiveMaxCount() {
    return 1;
  }
  
  public int getmaxInclusiveCount() {
    return getDomChildCount(0, null, "maxInclusive");
  }
  
  public boolean hasmaxInclusive() {
    return hasDomChild(0, null, "maxInclusive");
  }
  
  public SchemaInteger newmaxInclusive() {
    return new SchemaInteger();
  }
  
  public SchemaInteger getmaxInclusiveAt(int paramInt) throws Exception {
    return new SchemaInteger(getDomNodeValue(getDomChildAt(0, null, "maxInclusive", paramInt)));
  }
  
  public Node getStartingmaxInclusiveCursor() throws Exception {
    return getDomFirstChild(0, null, "maxInclusive");
  }
  
  public Node getAdvancedmaxInclusiveCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "maxInclusive", paramNode);
  }
  
  public SchemaInteger getmaxInclusiveValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaInteger(getDomNodeValue(paramNode));
  }
  
  public SchemaInteger getmaxInclusive() throws Exception {
    return getmaxInclusiveAt(0);
  }
  
  public void removemaxInclusiveAt(int paramInt) {
    removeDomChildAt(0, null, "maxInclusive", paramInt);
  }
  
  public void removemaxInclusive() {
    removemaxInclusiveAt(0);
  }
  
  public Node addmaxInclusive(SchemaInteger paramSchemaInteger) {
    return paramSchemaInteger.isNull() ? null : appendDomChild(0, null, "maxInclusive", paramSchemaInteger.toString());
  }
  
  public Node addmaxInclusive(String paramString) throws Exception {
    return addmaxInclusive(new SchemaInteger(paramString));
  }
  
  public void insertmaxInclusiveAt(SchemaInteger paramSchemaInteger, int paramInt) {
    insertDomChildAt(0, null, "maxInclusive", paramInt, paramSchemaInteger.toString());
  }
  
  public void insertmaxInclusiveAt(String paramString, int paramInt) throws Exception {
    insertmaxInclusiveAt(new SchemaInteger(paramString), paramInt);
  }
  
  public void replacemaxInclusiveAt(SchemaInteger paramSchemaInteger, int paramInt) {
    replaceDomChildAt(0, null, "maxInclusive", paramInt, paramSchemaInteger.toString());
  }
  
  public void replacemaxInclusiveAt(String paramString, int paramInt) throws Exception {
    replacemaxInclusiveAt(new SchemaInteger(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\int_arrayType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */