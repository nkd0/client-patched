package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class techniqueType2 extends Node {
  public techniqueType2(techniqueType2 paramtechniqueType2) {
    super(paramtechniqueType2);
  }
  
  public techniqueType2(Node paramNode) {
    super(paramNode);
  }
  
  public techniqueType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public techniqueType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", node)) {
      internalAdjustPrefix(node, true);
      (new assetType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "image"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "image", node)) {
      internalAdjustPrefix(node, true);
      (new imageType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", node)) {
      internalAdjustPrefix(node, true);
      (new common_newparam_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", node)) {
      internalAdjustPrefix(node, true);
      (new constantType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lambert"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lambert", node)) {
      internalAdjustPrefix(node, true);
      (new lambertType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "phong"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "phong", node)) {
      internalAdjustPrefix(node, true);
      (new phongType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blinn"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blinn", node)) {
      internalAdjustPrefix(node, true);
      (new blinnType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique");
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
  
  public static int getsidMinCount() {
    return 1;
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
  
  public static int getimageMinCount() {
    return 1;
  }
  
  public static int getimageMaxCount() {
    return 1;
  }
  
  public int getimageCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "image");
  }
  
  public boolean hasimage() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "image");
  }
  
  public imageType newimage() {
    return new imageType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "image"));
  }
  
  public imageType getimageAt(int paramInt) throws Exception {
    return new imageType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "image", paramInt));
  }
  
  public Node getStartingimageCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "image");
  }
  
  public Node getAdvancedimageCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "image", paramNode);
  }
  
  public imageType getimageValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new imageType(paramNode);
  }
  
  public imageType getimage() throws Exception {
    return getimageAt(0);
  }
  
  public void removeimageAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "image", paramInt);
  }
  
  public void removeimage() {
    removeimageAt(0);
  }
  
  public Node addimage(imageType paramimageType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "image", paramimageType);
  }
  
  public void insertimageAt(imageType paramimageType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "image", paramInt, paramimageType);
  }
  
  public void replaceimageAt(imageType paramimageType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "image", paramInt, paramimageType);
  }
  
  public static int getnewparamMinCount() {
    return 1;
  }
  
  public static int getnewparamMaxCount() {
    return 1;
  }
  
  public int getnewparamCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam");
  }
  
  public boolean hasnewparam() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam");
  }
  
  public common_newparam_type newnewparam() {
    return new common_newparam_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "newparam"));
  }
  
  public common_newparam_type getnewparamAt(int paramInt) throws Exception {
    return new common_newparam_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt));
  }
  
  public Node getStartingnewparamCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam");
  }
  
  public Node getAdvancednewparamCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramNode);
  }
  
  public common_newparam_type getnewparamValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_newparam_type(paramNode);
  }
  
  public common_newparam_type getnewparam() throws Exception {
    return getnewparamAt(0);
  }
  
  public void removenewparamAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt);
  }
  
  public void removenewparam() {
    removenewparamAt(0);
  }
  
  public Node addnewparam(common_newparam_type paramcommon_newparam_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramcommon_newparam_type);
  }
  
  public void insertnewparamAt(common_newparam_type paramcommon_newparam_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt, paramcommon_newparam_type);
  }
  
  public void replacenewparamAt(common_newparam_type paramcommon_newparam_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt, paramcommon_newparam_type);
  }
  
  public static int getconstantMinCount() {
    return 1;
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
  
  public constantType newconstant() {
    return new constantType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "constant"));
  }
  
  public constantType getconstantAt(int paramInt) throws Exception {
    return new constantType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt));
  }
  
  public Node getStartingconstantCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant");
  }
  
  public Node getAdvancedconstantCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", paramNode);
  }
  
  public constantType getconstantValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new constantType(paramNode);
  }
  
  public constantType getconstant() throws Exception {
    return getconstantAt(0);
  }
  
  public void removeconstantAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt);
  }
  
  public void removeconstant() {
    removeconstantAt(0);
  }
  
  public Node addconstant(constantType paramconstantType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "constant", paramconstantType);
  }
  
  public void insertconstantAt(constantType paramconstantType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt, paramconstantType);
  }
  
  public void replaceconstantAt(constantType paramconstantType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt, paramconstantType);
  }
  
  public static int getlambertMinCount() {
    return 1;
  }
  
  public static int getlambertMaxCount() {
    return 1;
  }
  
  public int getlambertCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "lambert");
  }
  
  public boolean haslambert() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lambert");
  }
  
  public lambertType newlambert() {
    return new lambertType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "lambert"));
  }
  
  public lambertType getlambertAt(int paramInt) throws Exception {
    return new lambertType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "lambert", paramInt));
  }
  
  public Node getStartinglambertCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lambert");
  }
  
  public Node getAdvancedlambertCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lambert", paramNode);
  }
  
  public lambertType getlambertValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new lambertType(paramNode);
  }
  
  public lambertType getlambert() throws Exception {
    return getlambertAt(0);
  }
  
  public void removelambertAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "lambert", paramInt);
  }
  
  public void removelambert() {
    removelambertAt(0);
  }
  
  public Node addlambert(lambertType paramlambertType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "lambert", paramlambertType);
  }
  
  public void insertlambertAt(lambertType paramlambertType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "lambert", paramInt, paramlambertType);
  }
  
  public void replacelambertAt(lambertType paramlambertType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "lambert", paramInt, paramlambertType);
  }
  
  public static int getphongMinCount() {
    return 1;
  }
  
  public static int getphongMaxCount() {
    return 1;
  }
  
  public int getphongCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "phong");
  }
  
  public boolean hasphong() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "phong");
  }
  
  public phongType newphong() {
    return new phongType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "phong"));
  }
  
  public phongType getphongAt(int paramInt) throws Exception {
    return new phongType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "phong", paramInt));
  }
  
  public Node getStartingphongCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "phong");
  }
  
  public Node getAdvancedphongCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "phong", paramNode);
  }
  
  public phongType getphongValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new phongType(paramNode);
  }
  
  public phongType getphong() throws Exception {
    return getphongAt(0);
  }
  
  public void removephongAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "phong", paramInt);
  }
  
  public void removephong() {
    removephongAt(0);
  }
  
  public Node addphong(phongType paramphongType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "phong", paramphongType);
  }
  
  public void insertphongAt(phongType paramphongType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "phong", paramInt, paramphongType);
  }
  
  public void replacephongAt(phongType paramphongType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "phong", paramInt, paramphongType);
  }
  
  public static int getblinnMinCount() {
    return 1;
  }
  
  public static int getblinnMaxCount() {
    return 1;
  }
  
  public int getblinnCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "blinn");
  }
  
  public boolean hasblinn() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blinn");
  }
  
  public blinnType newblinn() {
    return new blinnType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "blinn"));
  }
  
  public blinnType getblinnAt(int paramInt) throws Exception {
    return new blinnType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blinn", paramInt));
  }
  
  public Node getStartingblinnCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blinn");
  }
  
  public Node getAdvancedblinnCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blinn", paramNode);
  }
  
  public blinnType getblinnValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new blinnType(paramNode);
  }
  
  public blinnType getblinn() throws Exception {
    return getblinnAt(0);
  }
  
  public void removeblinnAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blinn", paramInt);
  }
  
  public void removeblinn() {
    removeblinnAt(0);
  }
  
  public Node addblinn(blinnType paramblinnType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "blinn", paramblinnType);
  }
  
  public void insertblinnAt(blinnType paramblinnType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blinn", paramInt, paramblinnType);
  }
  
  public void replaceblinnAt(blinnType paramblinnType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blinn", paramInt, paramblinnType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\techniqueType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */