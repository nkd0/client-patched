package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class stencil_opType2 extends Node {
  public stencil_opType2(stencil_opType2 paramstencil_opType2) {
    super(paramstencil_opType2);
  }
  
  public stencil_opType2(Node paramNode) {
    super(paramNode);
  }
  
  public stencil_opType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public stencil_opType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", node)) {
      internalAdjustPrefix(node, true);
      (new failType3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", node)) {
      internalAdjustPrefix(node, true);
      (new zfailType3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", node)) {
      internalAdjustPrefix(node, true);
      (new zpassType3(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "stencil_op");
  }
  
  public static int getfailMinCount() {
    return 1;
  }
  
  public static int getfailMaxCount() {
    return 1;
  }
  
  public int getfailCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "fail");
  }
  
  public boolean hasfail() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail");
  }
  
  public failType3 newfail() {
    return new failType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fail"));
  }
  
  public failType3 getfailAt(int paramInt) throws Exception {
    return new failType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt));
  }
  
  public Node getStartingfailCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail");
  }
  
  public Node getAdvancedfailCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", paramNode);
  }
  
  public failType3 getfailValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new failType3(paramNode);
  }
  
  public failType3 getfail() throws Exception {
    return getfailAt(0);
  }
  
  public void removefailAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt);
  }
  
  public void removefail() {
    removefailAt(0);
  }
  
  public Node addfail(failType3 paramfailType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fail", paramfailType3);
  }
  
  public void insertfailAt(failType3 paramfailType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt, paramfailType3);
  }
  
  public void replacefailAt(failType3 paramfailType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt, paramfailType3);
  }
  
  public static int getzfailMinCount() {
    return 1;
  }
  
  public static int getzfailMaxCount() {
    return 1;
  }
  
  public int getzfailCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail");
  }
  
  public boolean haszfail() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail");
  }
  
  public zfailType3 newzfail() {
    return new zfailType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "zfail"));
  }
  
  public zfailType3 getzfailAt(int paramInt) throws Exception {
    return new zfailType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt));
  }
  
  public Node getStartingzfailCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail");
  }
  
  public Node getAdvancedzfailCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", paramNode);
  }
  
  public zfailType3 getzfailValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new zfailType3(paramNode);
  }
  
  public zfailType3 getzfail() throws Exception {
    return getzfailAt(0);
  }
  
  public void removezfailAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt);
  }
  
  public void removezfail() {
    removezfailAt(0);
  }
  
  public Node addzfail(zfailType3 paramzfailType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "zfail", paramzfailType3);
  }
  
  public void insertzfailAt(zfailType3 paramzfailType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt, paramzfailType3);
  }
  
  public void replacezfailAt(zfailType3 paramzfailType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt, paramzfailType3);
  }
  
  public static int getzpassMinCount() {
    return 1;
  }
  
  public static int getzpassMaxCount() {
    return 1;
  }
  
  public int getzpassCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass");
  }
  
  public boolean haszpass() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass");
  }
  
  public zpassType3 newzpass() {
    return new zpassType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "zpass"));
  }
  
  public zpassType3 getzpassAt(int paramInt) throws Exception {
    return new zpassType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt));
  }
  
  public Node getStartingzpassCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass");
  }
  
  public Node getAdvancedzpassCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", paramNode);
  }
  
  public zpassType3 getzpassValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new zpassType3(paramNode);
  }
  
  public zpassType3 getzpass() throws Exception {
    return getzpassAt(0);
  }
  
  public void removezpassAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt);
  }
  
  public void removezpass() {
    removezpassAt(0);
  }
  
  public Node addzpass(zpassType3 paramzpassType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "zpass", paramzpassType3);
  }
  
  public void insertzpassAt(zpassType3 paramzpassType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt, paramzpassType3);
  }
  
  public void replacezpassAt(zpassType3 paramzpassType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt, paramzpassType3);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\stencil_opType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */