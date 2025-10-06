package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class profile_CGType extends Node {
  public profile_CGType(profile_CGType paramprofile_CGType) {
    super(paramprofile_CGType);
  }
  
  public profile_CGType(Node paramNode) {
    super(paramNode);
  }
  
  public profile_CGType(Document paramDocument) {
    super(paramDocument);
  }
  
  public profile_CGType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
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
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "code"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "code", node)) {
      internalAdjustPrefix(node, true);
      (new fx_code_profile(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "include"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "include", node)) {
      internalAdjustPrefix(node, true);
      (new fx_include_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "image"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "image", node)) {
      internalAdjustPrefix(node, true);
      (new imageType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", node)) {
      internalAdjustPrefix(node, true);
      (new cg_newparam(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", node)) {
      internalAdjustPrefix(node, true);
      (new techniqueType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "profile_CG");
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
  
  public static int getcodeMinCount() {
    return 1;
  }
  
  public static int getcodeMaxCount() {
    return 1;
  }
  
  public int getcodeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "code");
  }
  
  public boolean hascode() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "code");
  }
  
  public fx_code_profile newcode() {
    return new fx_code_profile(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "code"));
  }
  
  public fx_code_profile getcodeAt(int paramInt) throws Exception {
    return new fx_code_profile(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "code", paramInt));
  }
  
  public Node getStartingcodeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "code");
  }
  
  public Node getAdvancedcodeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "code", paramNode);
  }
  
  public fx_code_profile getcodeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_code_profile(paramNode);
  }
  
  public fx_code_profile getcode() throws Exception {
    return getcodeAt(0);
  }
  
  public void removecodeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "code", paramInt);
  }
  
  public void removecode() {
    removecodeAt(0);
  }
  
  public Node addcode(fx_code_profile paramfx_code_profile) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "code", paramfx_code_profile);
  }
  
  public void insertcodeAt(fx_code_profile paramfx_code_profile, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "code", paramInt, paramfx_code_profile);
  }
  
  public void replacecodeAt(fx_code_profile paramfx_code_profile, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "code", paramInt, paramfx_code_profile);
  }
  
  public static int getincludeMinCount() {
    return 1;
  }
  
  public static int getincludeMaxCount() {
    return 1;
  }
  
  public int getincludeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "include");
  }
  
  public boolean hasinclude() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "include");
  }
  
  public fx_include_common newinclude() {
    return new fx_include_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "include"));
  }
  
  public fx_include_common getincludeAt(int paramInt) throws Exception {
    return new fx_include_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "include", paramInt));
  }
  
  public Node getStartingincludeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "include");
  }
  
  public Node getAdvancedincludeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "include", paramNode);
  }
  
  public fx_include_common getincludeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_include_common(paramNode);
  }
  
  public fx_include_common getinclude() throws Exception {
    return getincludeAt(0);
  }
  
  public void removeincludeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "include", paramInt);
  }
  
  public void removeinclude() {
    removeincludeAt(0);
  }
  
  public Node addinclude(fx_include_common paramfx_include_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "include", paramfx_include_common);
  }
  
  public void insertincludeAt(fx_include_common paramfx_include_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "include", paramInt, paramfx_include_common);
  }
  
  public void replaceincludeAt(fx_include_common paramfx_include_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "include", paramInt, paramfx_include_common);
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
  
  public cg_newparam newnewparam() {
    return new cg_newparam(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "newparam"));
  }
  
  public cg_newparam getnewparamAt(int paramInt) throws Exception {
    return new cg_newparam(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt));
  }
  
  public Node getStartingnewparamCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam");
  }
  
  public Node getAdvancednewparamCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramNode);
  }
  
  public cg_newparam getnewparamValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new cg_newparam(paramNode);
  }
  
  public cg_newparam getnewparam() throws Exception {
    return getnewparamAt(0);
  }
  
  public void removenewparamAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt);
  }
  
  public void removenewparam() {
    removenewparamAt(0);
  }
  
  public Node addnewparam(cg_newparam paramcg_newparam) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramcg_newparam);
  }
  
  public void insertnewparamAt(cg_newparam paramcg_newparam, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt, paramcg_newparam);
  }
  
  public void replacenewparamAt(cg_newparam paramcg_newparam, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt, paramcg_newparam);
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
  
  public techniqueType newtechnique() {
    return new techniqueType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique"));
  }
  
  public techniqueType gettechniqueAt(int paramInt) throws Exception {
    return new techniqueType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt));
  }
  
  public Node getStartingtechniqueCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public Node getAdvancedtechniqueCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramNode);
  }
  
  public techniqueType gettechniqueValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new techniqueType(paramNode);
  }
  
  public techniqueType gettechnique() throws Exception {
    return gettechniqueAt(0);
  }
  
  public void removetechniqueAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt);
  }
  
  public void removetechnique() {
    while (hastechnique())
      removetechniqueAt(0); 
  }
  
  public Node addtechnique(techniqueType paramtechniqueType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique", paramtechniqueType);
  }
  
  public void inserttechniqueAt(techniqueType paramtechniqueType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType);
  }
  
  public void replacetechniqueAt(techniqueType paramtechniqueType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\profile_CGType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */