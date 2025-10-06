package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class blend_funcType2 extends Node {
  public blend_funcType2(blend_funcType2 paramblend_funcType2) {
    super(paramblend_funcType2);
  }
  
  public blend_funcType2(Node paramNode) {
    super(paramNode);
  }
  
  public blend_funcType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public blend_funcType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src", node)) {
      internalAdjustPrefix(node, true);
      (new srcType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest", node)) {
      internalAdjustPrefix(node, true);
      (new destType2(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "blend_func");
  }
  
  public static int getsrcMinCount() {
    return 1;
  }
  
  public static int getsrcMaxCount() {
    return 1;
  }
  
  public int getsrcCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "src");
  }
  
  public boolean hassrc() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src");
  }
  
  public srcType2 newsrc() {
    return new srcType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "src"));
  }
  
  public srcType2 getsrcAt(int paramInt) throws Exception {
    return new srcType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "src", paramInt));
  }
  
  public Node getStartingsrcCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src");
  }
  
  public Node getAdvancedsrcCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src", paramNode);
  }
  
  public srcType2 getsrcValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new srcType2(paramNode);
  }
  
  public srcType2 getsrc() throws Exception {
    return getsrcAt(0);
  }
  
  public void removesrcAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "src", paramInt);
  }
  
  public void removesrc() {
    removesrcAt(0);
  }
  
  public Node addsrc(srcType2 paramsrcType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "src", paramsrcType2);
  }
  
  public void insertsrcAt(srcType2 paramsrcType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "src", paramInt, paramsrcType2);
  }
  
  public void replacesrcAt(srcType2 paramsrcType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "src", paramInt, paramsrcType2);
  }
  
  public static int getdestMinCount() {
    return 1;
  }
  
  public static int getdestMaxCount() {
    return 1;
  }
  
  public int getdestCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "dest");
  }
  
  public boolean hasdest() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest");
  }
  
  public destType2 newdest() {
    return new destType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "dest"));
  }
  
  public destType2 getdestAt(int paramInt) throws Exception {
    return new destType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dest", paramInt));
  }
  
  public Node getStartingdestCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest");
  }
  
  public Node getAdvanceddestCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest", paramNode);
  }
  
  public destType2 getdestValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new destType2(paramNode);
  }
  
  public destType2 getdest() throws Exception {
    return getdestAt(0);
  }
  
  public void removedestAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dest", paramInt);
  }
  
  public void removedest() {
    removedestAt(0);
  }
  
  public Node adddest(destType2 paramdestType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "dest", paramdestType2);
  }
  
  public void insertdestAt(destType2 paramdestType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dest", paramInt, paramdestType2);
  }
  
  public void replacedestAt(destType2 paramdestType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dest", paramInt, paramdestType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\blend_funcType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */