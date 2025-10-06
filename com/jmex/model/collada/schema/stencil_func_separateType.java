package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class stencil_func_separateType extends Node {
  public stencil_func_separateType(stencil_func_separateType paramstencil_func_separateType) {
    super(paramstencil_func_separateType);
  }
  
  public stencil_func_separateType(Node paramNode) {
    super(paramNode);
  }
  
  public stencil_func_separateType(Document paramDocument) {
    super(paramDocument);
  }
  
  public stencil_func_separateType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front", node)) {
      internalAdjustPrefix(node, true);
      (new frontType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "back"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "back", node)) {
      internalAdjustPrefix(node, true);
      (new backType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", node)) {
      internalAdjustPrefix(node, true);
      (new refType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", node)) {
      internalAdjustPrefix(node, true);
      (new maskType2(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "stencil_func_separate");
  }
  
  public static int getfrontMinCount() {
    return 1;
  }
  
  public static int getfrontMaxCount() {
    return 1;
  }
  
  public int getfrontCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "front");
  }
  
  public boolean hasfront() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front");
  }
  
  public frontType newfront() {
    return new frontType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "front"));
  }
  
  public frontType getfrontAt(int paramInt) throws Exception {
    return new frontType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "front", paramInt));
  }
  
  public Node getStartingfrontCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front");
  }
  
  public Node getAdvancedfrontCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front", paramNode);
  }
  
  public frontType getfrontValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new frontType(paramNode);
  }
  
  public frontType getfront() throws Exception {
    return getfrontAt(0);
  }
  
  public void removefrontAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "front", paramInt);
  }
  
  public void removefront() {
    removefrontAt(0);
  }
  
  public Node addfront(frontType paramfrontType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "front", paramfrontType);
  }
  
  public void insertfrontAt(frontType paramfrontType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "front", paramInt, paramfrontType);
  }
  
  public void replacefrontAt(frontType paramfrontType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "front", paramInt, paramfrontType);
  }
  
  public static int getbackMinCount() {
    return 1;
  }
  
  public static int getbackMaxCount() {
    return 1;
  }
  
  public int getbackCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "back");
  }
  
  public boolean hasback() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "back");
  }
  
  public backType newback() {
    return new backType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "back"));
  }
  
  public backType getbackAt(int paramInt) throws Exception {
    return new backType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "back", paramInt));
  }
  
  public Node getStartingbackCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "back");
  }
  
  public Node getAdvancedbackCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "back", paramNode);
  }
  
  public backType getbackValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new backType(paramNode);
  }
  
  public backType getback() throws Exception {
    return getbackAt(0);
  }
  
  public void removebackAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "back", paramInt);
  }
  
  public void removeback() {
    removebackAt(0);
  }
  
  public Node addback(backType parambackType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "back", parambackType);
  }
  
  public void insertbackAt(backType parambackType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "back", paramInt, parambackType);
  }
  
  public void replacebackAt(backType parambackType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "back", paramInt, parambackType);
  }
  
  public static int getrefMinCount() {
    return 1;
  }
  
  public static int getrefMaxCount() {
    return 1;
  }
  
  public int getrefCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "ref");
  }
  
  public boolean hasref() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref");
  }
  
  public refType2 newref() {
    return new refType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "ref"));
  }
  
  public refType2 getrefAt(int paramInt) throws Exception {
    return new refType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt));
  }
  
  public Node getStartingrefCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref");
  }
  
  public Node getAdvancedrefCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", paramNode);
  }
  
  public refType2 getrefValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new refType2(paramNode);
  }
  
  public refType2 getref() throws Exception {
    return getrefAt(0);
  }
  
  public void removerefAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt);
  }
  
  public void removeref() {
    removerefAt(0);
  }
  
  public Node addref(refType2 paramrefType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "ref", paramrefType2);
  }
  
  public void insertrefAt(refType2 paramrefType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt, paramrefType2);
  }
  
  public void replacerefAt(refType2 paramrefType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt, paramrefType2);
  }
  
  public static int getmaskMinCount() {
    return 1;
  }
  
  public static int getmaskMaxCount() {
    return 1;
  }
  
  public int getmaskCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "mask");
  }
  
  public boolean hasmask() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask");
  }
  
  public maskType2 newmask() {
    return new maskType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "mask"));
  }
  
  public maskType2 getmaskAt(int paramInt) throws Exception {
    return new maskType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt));
  }
  
  public Node getStartingmaskCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask");
  }
  
  public Node getAdvancedmaskCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramNode);
  }
  
  public maskType2 getmaskValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new maskType2(paramNode);
  }
  
  public maskType2 getmask() throws Exception {
    return getmaskAt(0);
  }
  
  public void removemaskAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt);
  }
  
  public void removemask() {
    removemaskAt(0);
  }
  
  public Node addmask(maskType2 parammaskType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "mask", parammaskType2);
  }
  
  public void insertmaskAt(maskType2 parammaskType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt, parammaskType2);
  }
  
  public void replacemaskAt(maskType2 parammaskType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt, parammaskType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\stencil_func_separateType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */