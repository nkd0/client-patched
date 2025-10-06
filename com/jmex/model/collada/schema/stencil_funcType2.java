package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class stencil_funcType2 extends Node {
  public stencil_funcType2(stencil_funcType2 paramstencil_funcType2) {
    super(paramstencil_funcType2);
  }
  
  public stencil_funcType2(Node paramNode) {
    super(paramNode);
  }
  
  public stencil_funcType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public stencil_funcType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func", node)) {
      internalAdjustPrefix(node, true);
      (new funcType4(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", node)) {
      internalAdjustPrefix(node, true);
      (new refType3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", node)) {
      internalAdjustPrefix(node, true);
      (new maskType4(node)).adjustPrefix();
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
  
  public funcType4 newfunc() {
    return new funcType4(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "func"));
  }
  
  public funcType4 getfuncAt(int paramInt) throws Exception {
    return new funcType4(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramInt));
  }
  
  public Node getStartingfuncCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func");
  }
  
  public Node getAdvancedfuncCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramNode);
  }
  
  public funcType4 getfuncValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new funcType4(paramNode);
  }
  
  public funcType4 getfunc() throws Exception {
    return getfuncAt(0);
  }
  
  public void removefuncAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramInt);
  }
  
  public void removefunc() {
    removefuncAt(0);
  }
  
  public Node addfunc(funcType4 paramfuncType4) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "func", paramfuncType4);
  }
  
  public void insertfuncAt(funcType4 paramfuncType4, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "func", paramInt, paramfuncType4);
  }
  
  public void replacefuncAt(funcType4 paramfuncType4, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "func", paramInt, paramfuncType4);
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
  
  public refType3 newref() {
    return new refType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "ref"));
  }
  
  public refType3 getrefAt(int paramInt) throws Exception {
    return new refType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt));
  }
  
  public Node getStartingrefCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref");
  }
  
  public Node getAdvancedrefCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", paramNode);
  }
  
  public refType3 getrefValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new refType3(paramNode);
  }
  
  public refType3 getref() throws Exception {
    return getrefAt(0);
  }
  
  public void removerefAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt);
  }
  
  public void removeref() {
    removerefAt(0);
  }
  
  public Node addref(refType3 paramrefType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "ref", paramrefType3);
  }
  
  public void insertrefAt(refType3 paramrefType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt, paramrefType3);
  }
  
  public void replacerefAt(refType3 paramrefType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ref", paramInt, paramrefType3);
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
  
  public maskType4 newmask() {
    return new maskType4(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "mask"));
  }
  
  public maskType4 getmaskAt(int paramInt) throws Exception {
    return new maskType4(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt));
  }
  
  public Node getStartingmaskCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask");
  }
  
  public Node getAdvancedmaskCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramNode);
  }
  
  public maskType4 getmaskValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new maskType4(paramNode);
  }
  
  public maskType4 getmask() throws Exception {
    return getmaskAt(0);
  }
  
  public void removemaskAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt);
  }
  
  public void removemask() {
    removemaskAt(0);
  }
  
  public Node addmask(maskType4 parammaskType4) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "mask", parammaskType4);
  }
  
  public void insertmaskAt(maskType4 parammaskType4, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt, parammaskType4);
  }
  
  public void replacemaskAt(maskType4 parammaskType4, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt, parammaskType4);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\stencil_funcType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */