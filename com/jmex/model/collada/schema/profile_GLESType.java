package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class profile_GLESType extends Node {
  public profile_GLESType(profile_GLESType paramprofile_GLESType) {
    super(paramprofile_GLESType);
  }
  
  public profile_GLESType(Node paramNode) {
    super(paramNode);
  }
  
  public profile_GLESType(Document paramDocument) {
    super(paramDocument);
  }
  
  public profile_GLESType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "platform"); node != null; node = getDomNextChild(0, null, "platform", node))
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
      (new gles_newparam(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", node)) {
      internalAdjustPrefix(node, true);
      (new techniqueType3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "profile_GLES");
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
  
  public gles_newparam newnewparam() {
    return new gles_newparam(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "newparam"));
  }
  
  public gles_newparam getnewparamAt(int paramInt) throws Exception {
    return new gles_newparam(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt));
  }
  
  public Node getStartingnewparamCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam");
  }
  
  public Node getAdvancednewparamCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramNode);
  }
  
  public gles_newparam getnewparamValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_newparam(paramNode);
  }
  
  public gles_newparam getnewparam() throws Exception {
    return getnewparamAt(0);
  }
  
  public void removenewparamAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt);
  }
  
  public void removenewparam() {
    removenewparamAt(0);
  }
  
  public Node addnewparam(gles_newparam paramgles_newparam) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramgles_newparam);
  }
  
  public void insertnewparamAt(gles_newparam paramgles_newparam, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt, paramgles_newparam);
  }
  
  public void replacenewparamAt(gles_newparam paramgles_newparam, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt, paramgles_newparam);
  }
  
  public static int gettechniqueMinCount() {
    return 1;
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
  
  public techniqueType3 newtechnique() {
    return new techniqueType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique"));
  }
  
  public techniqueType3 gettechniqueAt(int paramInt) throws Exception {
    return new techniqueType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt));
  }
  
  public Node getStartingtechniqueCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public Node getAdvancedtechniqueCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramNode);
  }
  
  public techniqueType3 gettechniqueValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new techniqueType3(paramNode);
  }
  
  public techniqueType3 gettechnique() throws Exception {
    return gettechniqueAt(0);
  }
  
  public void removetechniqueAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt);
  }
  
  public void removetechnique() {
    while (hastechnique())
      removetechniqueAt(0); 
  }
  
  public Node addtechnique(techniqueType3 paramtechniqueType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique", paramtechniqueType3);
  }
  
  public void inserttechniqueAt(techniqueType3 paramtechniqueType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType3);
  }
  
  public void replacetechniqueAt(techniqueType3 paramtechniqueType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType3);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\profile_GLESType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */