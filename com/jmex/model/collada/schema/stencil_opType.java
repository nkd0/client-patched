package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class stencil_opType extends Node {
  public stencil_opType(stencil_opType paramstencil_opType) {
    super(paramstencil_opType);
  }
  
  public stencil_opType(Node paramNode) {
    super(paramNode);
  }
  
  public stencil_opType(Document paramDocument) {
    super(paramDocument);
  }
  
  public stencil_opType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", node)) {
      internalAdjustPrefix(node, true);
      (new failType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", node)) {
      internalAdjustPrefix(node, true);
      (new zfailType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", node)) {
      internalAdjustPrefix(node, true);
      (new zpassType(node)).adjustPrefix();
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
  
  public failType newfail() {
    return new failType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fail"));
  }
  
  public failType getfailAt(int paramInt) throws Exception {
    return new failType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt));
  }
  
  public Node getStartingfailCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail");
  }
  
  public Node getAdvancedfailCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", paramNode);
  }
  
  public failType getfailValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new failType(paramNode);
  }
  
  public failType getfail() throws Exception {
    return getfailAt(0);
  }
  
  public void removefailAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt);
  }
  
  public void removefail() {
    removefailAt(0);
  }
  
  public Node addfail(failType paramfailType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fail", paramfailType);
  }
  
  public void insertfailAt(failType paramfailType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt, paramfailType);
  }
  
  public void replacefailAt(failType paramfailType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt, paramfailType);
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
  
  public zfailType newzfail() {
    return new zfailType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "zfail"));
  }
  
  public zfailType getzfailAt(int paramInt) throws Exception {
    return new zfailType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt));
  }
  
  public Node getStartingzfailCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail");
  }
  
  public Node getAdvancedzfailCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", paramNode);
  }
  
  public zfailType getzfailValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new zfailType(paramNode);
  }
  
  public zfailType getzfail() throws Exception {
    return getzfailAt(0);
  }
  
  public void removezfailAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt);
  }
  
  public void removezfail() {
    removezfailAt(0);
  }
  
  public Node addzfail(zfailType paramzfailType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "zfail", paramzfailType);
  }
  
  public void insertzfailAt(zfailType paramzfailType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt, paramzfailType);
  }
  
  public void replacezfailAt(zfailType paramzfailType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt, paramzfailType);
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
  
  public zpassType newzpass() {
    return new zpassType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "zpass"));
  }
  
  public zpassType getzpassAt(int paramInt) throws Exception {
    return new zpassType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt));
  }
  
  public Node getStartingzpassCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass");
  }
  
  public Node getAdvancedzpassCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", paramNode);
  }
  
  public zpassType getzpassValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new zpassType(paramNode);
  }
  
  public zpassType getzpass() throws Exception {
    return getzpassAt(0);
  }
  
  public void removezpassAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt);
  }
  
  public void removezpass() {
    removezpassAt(0);
  }
  
  public Node addzpass(zpassType paramzpassType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "zpass", paramzpassType);
  }
  
  public void insertzpassAt(zpassType paramzpassType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt, paramzpassType);
  }
  
  public void replacezpassAt(zpassType paramzpassType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt, paramzpassType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\stencil_opType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */