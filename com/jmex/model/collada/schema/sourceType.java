package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class sourceType extends Node {
  public sourceType(sourceType paramsourceType) {
    super(paramsourceType);
  }
  
  public sourceType(Node paramNode) {
    super(paramNode);
  }
  
  public sourceType(Document paramDocument) {
    super(paramDocument);
  }
  
  public sourceType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", node)) {
      internalAdjustPrefix(node, true);
      (new assetType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "IDREF_array"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "IDREF_array", node)) {
      internalAdjustPrefix(node, true);
      (new IDREF_arrayType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "Name_array"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "Name_array", node)) {
      internalAdjustPrefix(node, true);
      (new Name_arrayType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool_array"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool_array", node)) {
      internalAdjustPrefix(node, true);
      (new bool_arrayType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float_array"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float_array", node)) {
      internalAdjustPrefix(node, true);
      (new float_arrayType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int_array"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int_array", node)) {
      internalAdjustPrefix(node, true);
      (new int_arrayType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", node)) {
      internalAdjustPrefix(node, true);
      (new technique_commonType9(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", node)) {
      internalAdjustPrefix(node, true);
      (new techniqueType5(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "source");
  }
  
  public static int getidMinCount() {
    return 1;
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
  
  public static int getassetMinCount() {
    return 0;
  }
  
  public static int getassetMaxCount() {
    return 1;
  }
  
  public int getassetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public boolean hasasset() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public assetType newasset() {
    return new assetType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "asset"));
  }
  
  public assetType getassetAt(int paramInt) throws Exception {
    return new assetType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt));
  }
  
  public Node getStartingassetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public Node getAdvancedassetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramNode);
  }
  
  public assetType getassetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new assetType(paramNode);
  }
  
  public assetType getasset() throws Exception {
    return getassetAt(0);
  }
  
  public void removeassetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt);
  }
  
  public void removeasset() {
    removeassetAt(0);
  }
  
  public Node addasset(assetType paramassetType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "asset", paramassetType);
  }
  
  public void insertassetAt(assetType paramassetType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt, paramassetType);
  }
  
  public void replaceassetAt(assetType paramassetType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt, paramassetType);
  }
  
  public static int getIDREF_arrayMinCount() {
    return 1;
  }
  
  public static int getIDREF_arrayMaxCount() {
    return 1;
  }
  
  public int getIDREF_arrayCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "IDREF_array");
  }
  
  public boolean hasIDREF_array() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "IDREF_array");
  }
  
  public IDREF_arrayType newIDREF_array() {
    return new IDREF_arrayType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "IDREF_array"));
  }
  
  public IDREF_arrayType getIDREF_arrayAt(int paramInt) throws Exception {
    return new IDREF_arrayType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "IDREF_array", paramInt));
  }
  
  public Node getStartingIDREF_arrayCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "IDREF_array");
  }
  
  public Node getAdvancedIDREF_arrayCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "IDREF_array", paramNode);
  }
  
  public IDREF_arrayType getIDREF_arrayValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new IDREF_arrayType(paramNode);
  }
  
  public IDREF_arrayType getIDREF_array() throws Exception {
    return getIDREF_arrayAt(0);
  }
  
  public void removeIDREF_arrayAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "IDREF_array", paramInt);
  }
  
  public void removeIDREF_array() {
    removeIDREF_arrayAt(0);
  }
  
  public Node addIDREF_array(IDREF_arrayType paramIDREF_arrayType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "IDREF_array", paramIDREF_arrayType);
  }
  
  public void insertIDREF_arrayAt(IDREF_arrayType paramIDREF_arrayType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "IDREF_array", paramInt, paramIDREF_arrayType);
  }
  
  public void replaceIDREF_arrayAt(IDREF_arrayType paramIDREF_arrayType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "IDREF_array", paramInt, paramIDREF_arrayType);
  }
  
  public static int getName_arrayMinCount() {
    return 1;
  }
  
  public static int getName_arrayMaxCount() {
    return 1;
  }
  
  public int getName_arrayCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "Name_array");
  }
  
  public boolean hasName_array() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "Name_array");
  }
  
  public Name_arrayType newName_array() {
    return new Name_arrayType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "Name_array"));
  }
  
  public Name_arrayType getName_arrayAt(int paramInt) throws Exception {
    return new Name_arrayType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "Name_array", paramInt));
  }
  
  public Node getStartingName_arrayCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "Name_array");
  }
  
  public Node getAdvancedName_arrayCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "Name_array", paramNode);
  }
  
  public Name_arrayType getName_arrayValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new Name_arrayType(paramNode);
  }
  
  public Name_arrayType getName_array() throws Exception {
    return getName_arrayAt(0);
  }
  
  public void removeName_arrayAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "Name_array", paramInt);
  }
  
  public void removeName_array() {
    removeName_arrayAt(0);
  }
  
  public Node addName_array(Name_arrayType paramName_arrayType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "Name_array", paramName_arrayType);
  }
  
  public void insertName_arrayAt(Name_arrayType paramName_arrayType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "Name_array", paramInt, paramName_arrayType);
  }
  
  public void replaceName_arrayAt(Name_arrayType paramName_arrayType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "Name_array", paramInt, paramName_arrayType);
  }
  
  public static int getbool_arrayMinCount() {
    return 1;
  }
  
  public static int getbool_arrayMaxCount() {
    return 1;
  }
  
  public int getbool_arrayCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bool_array");
  }
  
  public boolean hasbool_array() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool_array");
  }
  
  public bool_arrayType newbool_array() {
    return new bool_arrayType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "bool_array"));
  }
  
  public bool_arrayType getbool_arrayAt(int paramInt) throws Exception {
    return new bool_arrayType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool_array", paramInt));
  }
  
  public Node getStartingbool_arrayCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool_array");
  }
  
  public Node getAdvancedbool_arrayCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool_array", paramNode);
  }
  
  public bool_arrayType getbool_arrayValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bool_arrayType(paramNode);
  }
  
  public bool_arrayType getbool_array() throws Exception {
    return getbool_arrayAt(0);
  }
  
  public void removebool_arrayAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool_array", paramInt);
  }
  
  public void removebool_array() {
    removebool_arrayAt(0);
  }
  
  public Node addbool_array(bool_arrayType parambool_arrayType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "bool_array", parambool_arrayType);
  }
  
  public void insertbool_arrayAt(bool_arrayType parambool_arrayType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "bool_array", paramInt, parambool_arrayType);
  }
  
  public void replacebool_arrayAt(bool_arrayType parambool_arrayType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "bool_array", paramInt, parambool_arrayType);
  }
  
  public static int getfloat_arrayMinCount() {
    return 1;
  }
  
  public static int getfloat_arrayMaxCount() {
    return 1;
  }
  
  public int getfloat_arrayCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float_array");
  }
  
  public boolean hasfloat_array() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float_array");
  }
  
  public float_arrayType newfloat_array() {
    return new float_arrayType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "float_array"));
  }
  
  public float_arrayType getfloat_arrayAt(int paramInt) throws Exception {
    return new float_arrayType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float_array", paramInt));
  }
  
  public Node getStartingfloat_arrayCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float_array");
  }
  
  public Node getAdvancedfloat_arrayCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float_array", paramNode);
  }
  
  public float_arrayType getfloat_arrayValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float_arrayType(paramNode);
  }
  
  public float_arrayType getfloat_array() throws Exception {
    return getfloat_arrayAt(0);
  }
  
  public void removefloat_arrayAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float_array", paramInt);
  }
  
  public void removefloat_array() {
    removefloat_arrayAt(0);
  }
  
  public Node addfloat_array(float_arrayType paramfloat_arrayType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "float_array", paramfloat_arrayType);
  }
  
  public void insertfloat_arrayAt(float_arrayType paramfloat_arrayType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "float_array", paramInt, paramfloat_arrayType);
  }
  
  public void replacefloat_arrayAt(float_arrayType paramfloat_arrayType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "float_array", paramInt, paramfloat_arrayType);
  }
  
  public static int getint_arrayMinCount() {
    return 1;
  }
  
  public static int getint_arrayMaxCount() {
    return 1;
  }
  
  public int getint_arrayCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "int_array");
  }
  
  public boolean hasint_array() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int_array");
  }
  
  public int_arrayType newint_array() {
    return new int_arrayType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "int_array"));
  }
  
  public int_arrayType getint_arrayAt(int paramInt) throws Exception {
    return new int_arrayType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int_array", paramInt));
  }
  
  public Node getStartingint_arrayCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int_array");
  }
  
  public Node getAdvancedint_arrayCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int_array", paramNode);
  }
  
  public int_arrayType getint_arrayValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new int_arrayType(paramNode);
  }
  
  public int_arrayType getint_array() throws Exception {
    return getint_arrayAt(0);
  }
  
  public void removeint_arrayAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int_array", paramInt);
  }
  
  public void removeint_array() {
    removeint_arrayAt(0);
  }
  
  public Node addint_array(int_arrayType paramint_arrayType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "int_array", paramint_arrayType);
  }
  
  public void insertint_arrayAt(int_arrayType paramint_arrayType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "int_array", paramInt, paramint_arrayType);
  }
  
  public void replaceint_arrayAt(int_arrayType paramint_arrayType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "int_array", paramInt, paramint_arrayType);
  }
  
  public static int gettechnique_commonMinCount() {
    return 0;
  }
  
  public static int gettechnique_commonMaxCount() {
    return 1;
  }
  
  public int gettechnique_commonCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public boolean hastechnique_common() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public technique_commonType9 newtechnique_common() {
    return new technique_commonType9(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique_common"));
  }
  
  public technique_commonType9 gettechnique_commonAt(int paramInt) throws Exception {
    return new technique_commonType9(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt));
  }
  
  public Node getStartingtechnique_commonCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public Node getAdvancedtechnique_commonCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramNode);
  }
  
  public technique_commonType9 gettechnique_commonValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new technique_commonType9(paramNode);
  }
  
  public technique_commonType9 gettechnique_common() throws Exception {
    return gettechnique_commonAt(0);
  }
  
  public void removetechnique_commonAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt);
  }
  
  public void removetechnique_common() {
    removetechnique_commonAt(0);
  }
  
  public Node addtechnique_common(technique_commonType9 paramtechnique_commonType9) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramtechnique_commonType9);
  }
  
  public void inserttechnique_commonAt(technique_commonType9 paramtechnique_commonType9, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt, paramtechnique_commonType9);
  }
  
  public void replacetechnique_commonAt(technique_commonType9 paramtechnique_commonType9, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt, paramtechnique_commonType9);
  }
  
  public static int gettechniqueMinCount() {
    return 0;
  }
  
  public static int gettechniqueMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int gettechniqueCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public boolean hastechnique() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public techniqueType5 newtechnique() {
    return new techniqueType5(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique"));
  }
  
  public techniqueType5 gettechniqueAt(int paramInt) throws Exception {
    return new techniqueType5(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt));
  }
  
  public Node getStartingtechniqueCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public Node getAdvancedtechniqueCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramNode);
  }
  
  public techniqueType5 gettechniqueValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new techniqueType5(paramNode);
  }
  
  public techniqueType5 gettechnique() throws Exception {
    return gettechniqueAt(0);
  }
  
  public void removetechniqueAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt);
  }
  
  public void removetechnique() {
    while (hastechnique())
      removetechniqueAt(0); 
  }
  
  public Node addtechnique(techniqueType5 paramtechniqueType5) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique", paramtechniqueType5);
  }
  
  public void inserttechniqueAt(techniqueType5 paramtechniqueType5, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType5);
  }
  
  public void replacetechniqueAt(techniqueType5 paramtechniqueType5, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType5);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\sourceType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */