package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class stencil_funcType extends Node {
  public stencil_funcType(stencil_funcType paramstencil_funcType) {
    super(paramstencil_funcType);
  }
  
  public stencil_funcType(Node paramNode) {
    super(paramNode);
  }
  
  public stencil_funcType(Document paramDocument) {
    super(paramDocument);
  }
  
  public stencil_funcType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func", node)) {
      internalAdjustPrefix(node, true);
      (new funcType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", node)) {
      internalAdjustPrefix(node, true);
      (new refType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", node)) {
      internalAdjustPrefix(node, true);
      (new maskType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "stencil_func");
  }
  
  public static int getfuncMinCount() {
    return 1;
  }
  
  public static int getfuncMaxCount() {
    return 1;
  }
  
  public int getfuncCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "func");
  }
  
  public boolean hasfunc() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func");
  }
  
  public funcType2 newfunc() {
    return new funcType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "func"));
  }
  
  public funcType2 getfuncAt(int paramInt) throws Exception {
    return new funcType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramInt));
  }
  
  public Node getStartingfuncCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func");
  }
  
  public Node getAdvancedfuncCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramNode);
  }
  
  public funcType2 getfuncValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new funcType2(paramNode);
  }
  
  public funcType2 getfunc() throws Exception {
    return getfuncAt(0);
  }
  
  public void removefuncAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramInt);
  }
  
  public void removefunc() {
    removefuncAt(0);
  }
  
  public Node addfunc(funcType2 paramfuncType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "func", paramfuncType2);
  }
  
  public void insertfuncAt(funcType2 paramfuncType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "func", paramInt, paramfuncType2);
  }
  
  public void replacefuncAt(funcType2 paramfuncType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "func", paramInt, paramfuncType2);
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
  
  public refType newref() {
    return new refType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "ref"));
  }
  
  public refType getrefAt(int paramInt) throws Exception {
    return new refType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt));
  }
  
  public Node getStartingrefCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref");
  }
  
  public Node getAdvancedrefCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", paramNode);
  }
  
  public refType getrefValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new refType(paramNode);
  }
  
  public refType getref() throws Exception {
    return getrefAt(0);
  }
  
  public void removerefAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt);
  }
  
  public void removeref() {
    removerefAt(0);
  }
  
  public Node addref(refType paramrefType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "ref", paramrefType);
  }
  
  public void insertrefAt(refType paramrefType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt, paramrefType);
  }
  
  public void replacerefAt(refType paramrefType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt, paramrefType);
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
  
  public maskType newmask() {
    return new maskType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "mask"));
  }
  
  public maskType getmaskAt(int paramInt) throws Exception {
    return new maskType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt));
  }
  
  public Node getStartingmaskCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask");
  }
  
  public Node getAdvancedmaskCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramNode);
  }
  
  public maskType getmaskValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new maskType(paramNode);
  }
  
  public maskType getmask() throws Exception {
    return getmaskAt(0);
  }
  
  public void removemaskAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt);
  }
  
  public void removemask() {
    removemaskAt(0);
  }
  
  public Node addmask(maskType parammaskType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "mask", parammaskType);
  }
  
  public void insertmaskAt(maskType parammaskType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt, parammaskType);
  }
  
  public void replacemaskAt(maskType parammaskType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt, parammaskType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\stencil_funcType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */