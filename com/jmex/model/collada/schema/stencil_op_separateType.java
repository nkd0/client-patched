package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class stencil_op_separateType extends Node {
  public stencil_op_separateType(stencil_op_separateType paramstencil_op_separateType) {
    super(paramstencil_op_separateType);
  }
  
  public stencil_op_separateType(Node paramNode) {
    super(paramNode);
  }
  
  public stencil_op_separateType(Document paramDocument) {
    super(paramDocument);
  }
  
  public stencil_op_separateType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face", node)) {
      internalAdjustPrefix(node, true);
      (new faceType4(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", node)) {
      internalAdjustPrefix(node, true);
      (new failType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", node)) {
      internalAdjustPrefix(node, true);
      (new zfailType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", node)) {
      internalAdjustPrefix(node, true);
      (new zpassType2(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "stencil_op_separate");
  }
  
  public static int getfaceMinCount() {
    return 1;
  }
  
  public static int getfaceMaxCount() {
    return 1;
  }
  
  public int getfaceCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public boolean hasface() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public faceType4 newface() {
    return new faceType4(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "face"));
  }
  
  public faceType4 getfaceAt(int paramInt) throws Exception {
    return new faceType4(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramInt));
  }
  
  public Node getStartingfaceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public Node getAdvancedfaceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramNode);
  }
  
  public faceType4 getfaceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new faceType4(paramNode);
  }
  
  public faceType4 getface() throws Exception {
    return getfaceAt(0);
  }
  
  public void removefaceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramInt);
  }
  
  public void removeface() {
    removefaceAt(0);
  }
  
  public Node addface(faceType4 paramfaceType4) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "face", paramfaceType4);
  }
  
  public void insertfaceAt(faceType4 paramfaceType4, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "face", paramInt, paramfaceType4);
  }
  
  public void replacefaceAt(faceType4 paramfaceType4, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "face", paramInt, paramfaceType4);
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
  
  public failType2 newfail() {
    return new failType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fail"));
  }
  
  public failType2 getfailAt(int paramInt) throws Exception {
    return new failType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt));
  }
  
  public Node getStartingfailCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail");
  }
  
  public Node getAdvancedfailCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", paramNode);
  }
  
  public failType2 getfailValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new failType2(paramNode);
  }
  
  public failType2 getfail() throws Exception {
    return getfailAt(0);
  }
  
  public void removefailAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt);
  }
  
  public void removefail() {
    removefailAt(0);
  }
  
  public Node addfail(failType2 paramfailType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fail", paramfailType2);
  }
  
  public void insertfailAt(failType2 paramfailType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt, paramfailType2);
  }
  
  public void replacefailAt(failType2 paramfailType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fail", paramInt, paramfailType2);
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
  
  public zfailType2 newzfail() {
    return new zfailType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "zfail"));
  }
  
  public zfailType2 getzfailAt(int paramInt) throws Exception {
    return new zfailType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt));
  }
  
  public Node getStartingzfailCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail");
  }
  
  public Node getAdvancedzfailCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", paramNode);
  }
  
  public zfailType2 getzfailValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new zfailType2(paramNode);
  }
  
  public zfailType2 getzfail() throws Exception {
    return getzfailAt(0);
  }
  
  public void removezfailAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt);
  }
  
  public void removezfail() {
    removezfailAt(0);
  }
  
  public Node addzfail(zfailType2 paramzfailType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "zfail", paramzfailType2);
  }
  
  public void insertzfailAt(zfailType2 paramzfailType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt, paramzfailType2);
  }
  
  public void replacezfailAt(zfailType2 paramzfailType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zfail", paramInt, paramzfailType2);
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
  
  public zpassType2 newzpass() {
    return new zpassType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "zpass"));
  }
  
  public zpassType2 getzpassAt(int paramInt) throws Exception {
    return new zpassType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt));
  }
  
  public Node getStartingzpassCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass");
  }
  
  public Node getAdvancedzpassCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", paramNode);
  }
  
  public zpassType2 getzpassValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new zpassType2(paramNode);
  }
  
  public zpassType2 getzpass() throws Exception {
    return getzpassAt(0);
  }
  
  public void removezpassAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt);
  }
  
  public void removezpass() {
    removezpassAt(0);
  }
  
  public Node addzpass(zpassType2 paramzpassType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "zpass", paramzpassType2);
  }
  
  public void insertzpassAt(zpassType2 paramzpassType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt, paramzpassType2);
  }
  
  public void replacezpassAt(zpassType2 paramzpassType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zpass", paramInt, paramzpassType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\stencil_op_separateType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */