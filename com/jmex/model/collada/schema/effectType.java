package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class effectType extends Node {
  public effectType(effectType parameffectType) {
    super(parameffectType);
  }
  
  public effectType(Node paramNode) {
    super(paramNode);
  }
  
  public effectType(Document paramDocument) {
    super(paramDocument);
  }
  
  public effectType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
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
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", node)) {
      internalAdjustPrefix(node, true);
      (new fx_annotate_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "image"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "image", node)) {
      internalAdjustPrefix(node, true);
      (new imageType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", node)) {
      internalAdjustPrefix(node, true);
      (new fx_newparam_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLES"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLES", node)) {
      internalAdjustPrefix(node, true);
      (new profile_GLESType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON", node)) {
      internalAdjustPrefix(node, true);
      (new profile_COMMONType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_CG"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_CG", node)) {
      internalAdjustPrefix(node, true);
      (new profile_CGType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL", node)) {
      internalAdjustPrefix(node, true);
      (new profile_GLSLType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "effect");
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
  
  public static int getannotateMinCount() {
    return 0;
  }
  
  public static int getannotateMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getannotateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate");
  }
  
  public boolean hasannotate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate");
  }
  
  public fx_annotate_common newannotate() {
    return new fx_annotate_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "annotate"));
  }
  
  public fx_annotate_common getannotateAt(int paramInt) throws Exception {
    return new fx_annotate_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt));
  }
  
  public Node getStartingannotateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate");
  }
  
  public Node getAdvancedannotateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", paramNode);
  }
  
  public fx_annotate_common getannotateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_annotate_common(paramNode);
  }
  
  public fx_annotate_common getannotate() throws Exception {
    return getannotateAt(0);
  }
  
  public void removeannotateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt);
  }
  
  public void removeannotate() {
    while (hasannotate())
      removeannotateAt(0); 
  }
  
  public Node addannotate(fx_annotate_common paramfx_annotate_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "annotate", paramfx_annotate_common);
  }
  
  public void insertannotateAt(fx_annotate_common paramfx_annotate_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt, paramfx_annotate_common);
  }
  
  public void replaceannotateAt(fx_annotate_common paramfx_annotate_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt, paramfx_annotate_common);
  }
  
  public static int getimageMinCount() {
    return 0;
  }
  
  public static int getimageMaxCount() {
    return Integer.MAX_VALUE;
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
    while (hasimage())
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
    return 0;
  }
  
  public static int getnewparamMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getnewparamCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam");
  }
  
  public boolean hasnewparam() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam");
  }
  
  public fx_newparam_common newnewparam() {
    return new fx_newparam_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "newparam"));
  }
  
  public fx_newparam_common getnewparamAt(int paramInt) throws Exception {
    return new fx_newparam_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt));
  }
  
  public Node getStartingnewparamCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam");
  }
  
  public Node getAdvancednewparamCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramNode);
  }
  
  public fx_newparam_common getnewparamValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_newparam_common(paramNode);
  }
  
  public fx_newparam_common getnewparam() throws Exception {
    return getnewparamAt(0);
  }
  
  public void removenewparamAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt);
  }
  
  public void removenewparam() {
    while (hasnewparam())
      removenewparamAt(0); 
  }
  
  public Node addnewparam(fx_newparam_common paramfx_newparam_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramfx_newparam_common);
  }
  
  public void insertnewparamAt(fx_newparam_common paramfx_newparam_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt, paramfx_newparam_common);
  }
  
  public void replacenewparamAt(fx_newparam_common paramfx_newparam_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "newparam", paramInt, paramfx_newparam_common);
  }
  
  public static int getprofile_GLESMinCount() {
    return 1;
  }
  
  public static int getprofile_GLESMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getprofile_GLESCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLES");
  }
  
  public boolean hasprofile_GLES() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLES");
  }
  
  public profile_GLESType newprofile_GLES() {
    return new profile_GLESType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "profile_GLES"));
  }
  
  public profile_GLESType getprofile_GLESAt(int paramInt) throws Exception {
    return new profile_GLESType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLES", paramInt));
  }
  
  public Node getStartingprofile_GLESCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLES");
  }
  
  public Node getAdvancedprofile_GLESCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLES", paramNode);
  }
  
  public profile_GLESType getprofile_GLESValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new profile_GLESType(paramNode);
  }
  
  public profile_GLESType getprofile_GLES() throws Exception {
    return getprofile_GLESAt(0);
  }
  
  public void removeprofile_GLESAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLES", paramInt);
  }
  
  public void removeprofile_GLES() {
    while (hasprofile_GLES())
      removeprofile_GLESAt(0); 
  }
  
  public Node addprofile_GLES(profile_GLESType paramprofile_GLESType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "profile_GLES", paramprofile_GLESType);
  }
  
  public void insertprofile_GLESAt(profile_GLESType paramprofile_GLESType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "profile_GLES", paramInt, paramprofile_GLESType);
  }
  
  public void replaceprofile_GLESAt(profile_GLESType paramprofile_GLESType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "profile_GLES", paramInt, paramprofile_GLESType);
  }
  
  public static int getprofile_COMMONMinCount() {
    return 1;
  }
  
  public static int getprofile_COMMONMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getprofile_COMMONCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON");
  }
  
  public boolean hasprofile_COMMON() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON");
  }
  
  public profile_COMMONType newprofile_COMMON() {
    return new profile_COMMONType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON"));
  }
  
  public profile_COMMONType getprofile_COMMONAt(int paramInt) throws Exception {
    return new profile_COMMONType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON", paramInt));
  }
  
  public Node getStartingprofile_COMMONCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON");
  }
  
  public Node getAdvancedprofile_COMMONCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON", paramNode);
  }
  
  public profile_COMMONType getprofile_COMMONValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new profile_COMMONType(paramNode);
  }
  
  public profile_COMMONType getprofile_COMMON() throws Exception {
    return getprofile_COMMONAt(0);
  }
  
  public void removeprofile_COMMONAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON", paramInt);
  }
  
  public void removeprofile_COMMON() {
    while (hasprofile_COMMON())
      removeprofile_COMMONAt(0); 
  }
  
  public Node addprofile_COMMON(profile_COMMONType paramprofile_COMMONType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON", paramprofile_COMMONType);
  }
  
  public void insertprofile_COMMONAt(profile_COMMONType paramprofile_COMMONType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON", paramInt, paramprofile_COMMONType);
  }
  
  public void replaceprofile_COMMONAt(profile_COMMONType paramprofile_COMMONType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "profile_COMMON", paramInt, paramprofile_COMMONType);
  }
  
  public static int getprofile_CGMinCount() {
    return 1;
  }
  
  public static int getprofile_CGMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getprofile_CGCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_CG");
  }
  
  public boolean hasprofile_CG() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_CG");
  }
  
  public profile_CGType newprofile_CG() {
    return new profile_CGType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "profile_CG"));
  }
  
  public profile_CGType getprofile_CGAt(int paramInt) throws Exception {
    return new profile_CGType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_CG", paramInt));
  }
  
  public Node getStartingprofile_CGCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_CG");
  }
  
  public Node getAdvancedprofile_CGCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_CG", paramNode);
  }
  
  public profile_CGType getprofile_CGValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new profile_CGType(paramNode);
  }
  
  public profile_CGType getprofile_CG() throws Exception {
    return getprofile_CGAt(0);
  }
  
  public void removeprofile_CGAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_CG", paramInt);
  }
  
  public void removeprofile_CG() {
    while (hasprofile_CG())
      removeprofile_CGAt(0); 
  }
  
  public Node addprofile_CG(profile_CGType paramprofile_CGType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "profile_CG", paramprofile_CGType);
  }
  
  public void insertprofile_CGAt(profile_CGType paramprofile_CGType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "profile_CG", paramInt, paramprofile_CGType);
  }
  
  public void replaceprofile_CGAt(profile_CGType paramprofile_CGType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "profile_CG", paramInt, paramprofile_CGType);
  }
  
  public static int getprofile_GLSLMinCount() {
    return 1;
  }
  
  public static int getprofile_GLSLMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getprofile_GLSLCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL");
  }
  
  public boolean hasprofile_GLSL() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL");
  }
  
  public profile_GLSLType newprofile_GLSL() {
    return new profile_GLSLType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL"));
  }
  
  public profile_GLSLType getprofile_GLSLAt(int paramInt) throws Exception {
    return new profile_GLSLType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL", paramInt));
  }
  
  public Node getStartingprofile_GLSLCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL");
  }
  
  public Node getAdvancedprofile_GLSLCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL", paramNode);
  }
  
  public profile_GLSLType getprofile_GLSLValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new profile_GLSLType(paramNode);
  }
  
  public profile_GLSLType getprofile_GLSL() throws Exception {
    return getprofile_GLSLAt(0);
  }
  
  public void removeprofile_GLSLAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL", paramInt);
  }
  
  public void removeprofile_GLSL() {
    while (hasprofile_GLSL())
      removeprofile_GLSLAt(0); 
  }
  
  public Node addprofile_GLSL(profile_GLSLType paramprofile_GLSLType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL", paramprofile_GLSLType);
  }
  
  public void insertprofile_GLSLAt(profile_GLSLType paramprofile_GLSLType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL", paramInt, paramprofile_GLSLType);
  }
  
  public void replaceprofile_GLSLAt(profile_GLSLType paramprofile_GLSLType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "profile_GLSL", paramInt, paramprofile_GLSLType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\effectType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */