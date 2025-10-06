package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.types.SchemaToken;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class imageType extends Node {
  public imageType(imageType paramimageType) {
    super(paramimageType);
  }
  
  public imageType(Node paramNode) {
    super(paramNode);
  }
  
  public imageType(Document paramDocument) {
    super(paramDocument);
  }
  
  public imageType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "format"); node != null; node = getDomNextChild(0, null, "format", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "height"); node != null; node = getDomNextChild(0, null, "height", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "width"); node != null; node = getDomNextChild(0, null, "width", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "depth"); node != null; node = getDomNextChild(0, null, "depth", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", node)) {
      internalAdjustPrefix(node, true);
      (new assetType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "data"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "data", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "image");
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
  
  public static int getformatMinCount() {
    return 0;
  }
  
  public static int getformatMaxCount() {
    return 1;
  }
  
  public int getformatCount() {
    return getDomChildCount(0, null, "format");
  }
  
  public boolean hasformat() {
    return hasDomChild(0, null, "format");
  }
  
  public SchemaToken newformat() {
    return new SchemaToken();
  }
  
  public SchemaToken getformatAt(int paramInt) throws Exception {
    return new SchemaToken(getDomNodeValue(getDomChildAt(0, null, "format", paramInt)));
  }
  
  public Node getStartingformatCursor() throws Exception {
    return getDomFirstChild(0, null, "format");
  }
  
  public Node getAdvancedformatCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "format", paramNode);
  }
  
  public SchemaToken getformatValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaToken(getDomNodeValue(paramNode));
  }
  
  public SchemaToken getformat() throws Exception {
    return getformatAt(0);
  }
  
  public void removeformatAt(int paramInt) {
    removeDomChildAt(0, null, "format", paramInt);
  }
  
  public void removeformat() {
    removeformatAt(0);
  }
  
  public Node addformat(SchemaToken paramSchemaToken) {
    return paramSchemaToken.isNull() ? null : appendDomChild(0, null, "format", paramSchemaToken.toString());
  }
  
  public Node addformat(String paramString) throws Exception {
    return addformat(new SchemaToken(paramString));
  }
  
  public void insertformatAt(SchemaToken paramSchemaToken, int paramInt) {
    insertDomChildAt(0, null, "format", paramInt, paramSchemaToken.toString());
  }
  
  public void insertformatAt(String paramString, int paramInt) throws Exception {
    insertformatAt(new SchemaToken(paramString), paramInt);
  }
  
  public void replaceformatAt(SchemaToken paramSchemaToken, int paramInt) {
    replaceDomChildAt(0, null, "format", paramInt, paramSchemaToken.toString());
  }
  
  public void replaceformatAt(String paramString, int paramInt) throws Exception {
    replaceformatAt(new SchemaToken(paramString), paramInt);
  }
  
  public static int getheightMinCount() {
    return 0;
  }
  
  public static int getheightMaxCount() {
    return 1;
  }
  
  public int getheightCount() {
    return getDomChildCount(0, null, "height");
  }
  
  public boolean hasheight() {
    return hasDomChild(0, null, "height");
  }
  
  public uint newheight() {
    return new uint();
  }
  
  public uint getheightAt(int paramInt) throws Exception {
    return new uint(getDomNodeValue(getDomChildAt(0, null, "height", paramInt)));
  }
  
  public Node getStartingheightCursor() throws Exception {
    return getDomFirstChild(0, null, "height");
  }
  
  public Node getAdvancedheightCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "height", paramNode);
  }
  
  public uint getheightValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new uint(getDomNodeValue(paramNode));
  }
  
  public uint getheight() throws Exception {
    return getheightAt(0);
  }
  
  public void removeheightAt(int paramInt) {
    removeDomChildAt(0, null, "height", paramInt);
  }
  
  public void removeheight() {
    removeheightAt(0);
  }
  
  public Node addheight(uint paramuint) {
    return paramuint.isNull() ? null : appendDomChild(0, null, "height", paramuint.toString());
  }
  
  public Node addheight(String paramString) throws Exception {
    return addheight(new uint(paramString));
  }
  
  public void insertheightAt(uint paramuint, int paramInt) {
    insertDomChildAt(0, null, "height", paramInt, paramuint.toString());
  }
  
  public void insertheightAt(String paramString, int paramInt) throws Exception {
    insertheightAt(new uint(paramString), paramInt);
  }
  
  public void replaceheightAt(uint paramuint, int paramInt) {
    replaceDomChildAt(0, null, "height", paramInt, paramuint.toString());
  }
  
  public void replaceheightAt(String paramString, int paramInt) throws Exception {
    replaceheightAt(new uint(paramString), paramInt);
  }
  
  public static int getwidthMinCount() {
    return 0;
  }
  
  public static int getwidthMaxCount() {
    return 1;
  }
  
  public int getwidthCount() {
    return getDomChildCount(0, null, "width");
  }
  
  public boolean haswidth() {
    return hasDomChild(0, null, "width");
  }
  
  public uint newwidth() {
    return new uint();
  }
  
  public uint getwidthAt(int paramInt) throws Exception {
    return new uint(getDomNodeValue(getDomChildAt(0, null, "width", paramInt)));
  }
  
  public Node getStartingwidthCursor() throws Exception {
    return getDomFirstChild(0, null, "width");
  }
  
  public Node getAdvancedwidthCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "width", paramNode);
  }
  
  public uint getwidthValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new uint(getDomNodeValue(paramNode));
  }
  
  public uint getwidth() throws Exception {
    return getwidthAt(0);
  }
  
  public void removewidthAt(int paramInt) {
    removeDomChildAt(0, null, "width", paramInt);
  }
  
  public void removewidth() {
    removewidthAt(0);
  }
  
  public Node addwidth(uint paramuint) {
    return paramuint.isNull() ? null : appendDomChild(0, null, "width", paramuint.toString());
  }
  
  public Node addwidth(String paramString) throws Exception {
    return addwidth(new uint(paramString));
  }
  
  public void insertwidthAt(uint paramuint, int paramInt) {
    insertDomChildAt(0, null, "width", paramInt, paramuint.toString());
  }
  
  public void insertwidthAt(String paramString, int paramInt) throws Exception {
    insertwidthAt(new uint(paramString), paramInt);
  }
  
  public void replacewidthAt(uint paramuint, int paramInt) {
    replaceDomChildAt(0, null, "width", paramInt, paramuint.toString());
  }
  
  public void replacewidthAt(String paramString, int paramInt) throws Exception {
    replacewidthAt(new uint(paramString), paramInt);
  }
  
  public static int getdepthMinCount() {
    return 0;
  }
  
  public static int getdepthMaxCount() {
    return 1;
  }
  
  public int getdepthCount() {
    return getDomChildCount(0, null, "depth");
  }
  
  public boolean hasdepth() {
    return hasDomChild(0, null, "depth");
  }
  
  public uint newdepth() {
    return new uint();
  }
  
  public uint getdepthAt(int paramInt) throws Exception {
    return new uint(getDomNodeValue(getDomChildAt(0, null, "depth", paramInt)));
  }
  
  public Node getStartingdepthCursor() throws Exception {
    return getDomFirstChild(0, null, "depth");
  }
  
  public Node getAdvanceddepthCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "depth", paramNode);
  }
  
  public uint getdepthValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new uint(getDomNodeValue(paramNode));
  }
  
  public uint getdepth() throws Exception {
    return getdepthAt(0);
  }
  
  public void removedepthAt(int paramInt) {
    removeDomChildAt(0, null, "depth", paramInt);
  }
  
  public void removedepth() {
    removedepthAt(0);
  }
  
  public Node adddepth(uint paramuint) {
    return paramuint.isNull() ? null : appendDomChild(0, null, "depth", paramuint.toString());
  }
  
  public Node adddepth(String paramString) throws Exception {
    return adddepth(new uint(paramString));
  }
  
  public void insertdepthAt(uint paramuint, int paramInt) {
    insertDomChildAt(0, null, "depth", paramInt, paramuint.toString());
  }
  
  public void insertdepthAt(String paramString, int paramInt) throws Exception {
    insertdepthAt(new uint(paramString), paramInt);
  }
  
  public void replacedepthAt(uint paramuint, int paramInt) {
    replaceDomChildAt(0, null, "depth", paramInt, paramuint.toString());
  }
  
  public void replacedepthAt(String paramString, int paramInt) throws Exception {
    replacedepthAt(new uint(paramString), paramInt);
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
  
  public static int getdataMinCount() {
    return 1;
  }
  
  public static int getdataMaxCount() {
    return 1;
  }
  
  public int getdataCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "data");
  }
  
  public boolean hasdata() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "data");
  }
  
  public ListOfHexBinary newdata() {
    return new ListOfHexBinary();
  }
  
  public ListOfHexBinary getdataAt(int paramInt) throws Exception {
    return new ListOfHexBinary(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "data", paramInt)));
  }
  
  public Node getStartingdataCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "data");
  }
  
  public Node getAdvanceddataCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "data", paramNode);
  }
  
  public ListOfHexBinary getdataValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new ListOfHexBinary(getDomNodeValue(paramNode));
  }
  
  public ListOfHexBinary getdata() throws Exception {
    return getdataAt(0);
  }
  
  public void removedataAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "data", paramInt);
  }
  
  public void removedata() {
    removedataAt(0);
  }
  
  public Node adddata(ListOfHexBinary paramListOfHexBinary) {
    return paramListOfHexBinary.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "data", paramListOfHexBinary.toString());
  }
  
  public Node adddata(String paramString) throws Exception {
    return adddata(new ListOfHexBinary(paramString));
  }
  
  public void insertdataAt(ListOfHexBinary paramListOfHexBinary, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "data", paramInt, paramListOfHexBinary.toString());
  }
  
  public void insertdataAt(String paramString, int paramInt) throws Exception {
    insertdataAt(new ListOfHexBinary(paramString), paramInt);
  }
  
  public void replacedataAt(ListOfHexBinary paramListOfHexBinary, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "data", paramInt, paramListOfHexBinary.toString());
  }
  
  public void replacedataAt(String paramString, int paramInt) throws Exception {
    replacedataAt(new ListOfHexBinary(paramString), paramInt);
  }
  
  public static int getinit_fromMinCount() {
    return 1;
  }
  
  public static int getinit_fromMaxCount() {
    return 1;
  }
  
  public int getinit_fromCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from");
  }
  
  public boolean hasinit_from() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from");
  }
  
  public SchemaString newinit_from() {
    return new SchemaString();
  }
  
  public SchemaString getinit_fromAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", paramInt)));
  }
  
  public Node getStartinginit_fromCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from");
  }
  
  public Node getAdvancedinit_fromCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", paramNode);
  }
  
  public SchemaString getinit_fromValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getinit_from() throws Exception {
    return getinit_fromAt(0);
  }
  
  public void removeinit_fromAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", paramInt);
  }
  
  public void removeinit_from() {
    removeinit_fromAt(0);
  }
  
  public Node addinit_from(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", paramSchemaString.toString());
  }
  
  public Node addinit_from(String paramString) throws Exception {
    return addinit_from(new SchemaString(paramString));
  }
  
  public void insertinit_fromAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", paramInt, paramSchemaString.toString());
  }
  
  public void insertinit_fromAt(String paramString, int paramInt) throws Exception {
    insertinit_fromAt(new SchemaString(paramString), paramInt);
  }
  
  public void replaceinit_fromAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", paramInt, paramSchemaString.toString());
  }
  
  public void replaceinit_fromAt(String paramString, int paramInt) throws Exception {
    replaceinit_fromAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getextraMinCount() {
    return 0;
  }
  
  public static int getextraMaxCount() {
    return Integer.MAX_VALUE;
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
    while (hasextra())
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\imageType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */