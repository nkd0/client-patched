package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class controllerType extends Node {
  public controllerType(controllerType paramcontrollerType) {
    super(paramcontrollerType);
  }
  
  public controllerType(Node paramNode) {
    super(paramNode);
  }
  
  public controllerType(Document paramDocument) {
    super(paramDocument);
  }
  
  public controllerType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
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
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skin"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skin", node)) {
      internalAdjustPrefix(node, true);
      (new skinType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "morph"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "morph", node)) {
      internalAdjustPrefix(node, true);
      (new morphType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "controller");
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
  
  public static int getskinMinCount() {
    return 1;
  }
  
  public static int getskinMaxCount() {
    return 1;
  }
  
  public int getskinCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "skin");
  }
  
  public boolean hasskin() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skin");
  }
  
  public skinType newskin() {
    return new skinType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "skin"));
  }
  
  public skinType getskinAt(int paramInt) throws Exception {
    return new skinType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "skin", paramInt));
  }
  
  public Node getStartingskinCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skin");
  }
  
  public Node getAdvancedskinCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skin", paramNode);
  }
  
  public skinType getskinValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new skinType(paramNode);
  }
  
  public skinType getskin() throws Exception {
    return getskinAt(0);
  }
  
  public void removeskinAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "skin", paramInt);
  }
  
  public void removeskin() {
    removeskinAt(0);
  }
  
  public Node addskin(skinType paramskinType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "skin", paramskinType);
  }
  
  public void insertskinAt(skinType paramskinType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "skin", paramInt, paramskinType);
  }
  
  public void replaceskinAt(skinType paramskinType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "skin", paramInt, paramskinType);
  }
  
  public static int getmorphMinCount() {
    return 1;
  }
  
  public static int getmorphMaxCount() {
    return 1;
  }
  
  public int getmorphCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "morph");
  }
  
  public boolean hasmorph() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "morph");
  }
  
  public morphType newmorph() {
    return new morphType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "morph"));
  }
  
  public morphType getmorphAt(int paramInt) throws Exception {
    return new morphType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "morph", paramInt));
  }
  
  public Node getStartingmorphCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "morph");
  }
  
  public Node getAdvancedmorphCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "morph", paramNode);
  }
  
  public morphType getmorphValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new morphType(paramNode);
  }
  
  public morphType getmorph() throws Exception {
    return getmorphAt(0);
  }
  
  public void removemorphAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "morph", paramInt);
  }
  
  public void removemorph() {
    removemorphAt(0);
  }
  
  public Node addmorph(morphType parammorphType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "morph", parammorphType);
  }
  
  public void insertmorphAt(morphType parammorphType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "morph", paramInt, parammorphType);
  }
  
  public void replacemorphAt(morphType parammorphType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "morph", paramInt, parammorphType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\controllerType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */