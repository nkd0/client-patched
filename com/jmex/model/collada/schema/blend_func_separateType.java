package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class blend_func_separateType extends Node {
  public blend_func_separateType(blend_func_separateType paramblend_func_separateType) {
    super(paramblend_func_separateType);
  }
  
  public blend_func_separateType(Node paramNode) {
    super(paramNode);
  }
  
  public blend_func_separateType(Document paramDocument) {
    super(paramDocument);
  }
  
  public blend_func_separateType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src_rgb"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src_rgb", node)) {
      internalAdjustPrefix(node, true);
      (new src_rgbType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_rgb"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_rgb", node)) {
      internalAdjustPrefix(node, true);
      (new dest_rgbType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src_alpha"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src_alpha", node)) {
      internalAdjustPrefix(node, true);
      (new src_alphaType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_alpha"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_alpha", node)) {
      internalAdjustPrefix(node, true);
      (new dest_alphaType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "blend_func_separate");
  }
  
  public static int getsrc_rgbMinCount() {
    return 1;
  }
  
  public static int getsrc_rgbMaxCount() {
    return 1;
  }
  
  public int getsrc_rgbCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "src_rgb");
  }
  
  public boolean hassrc_rgb() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src_rgb");
  }
  
  public src_rgbType newsrc_rgb() {
    return new src_rgbType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "src_rgb"));
  }
  
  public src_rgbType getsrc_rgbAt(int paramInt) throws Exception {
    return new src_rgbType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "src_rgb", paramInt));
  }
  
  public Node getStartingsrc_rgbCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src_rgb");
  }
  
  public Node getAdvancedsrc_rgbCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src_rgb", paramNode);
  }
  
  public src_rgbType getsrc_rgbValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new src_rgbType(paramNode);
  }
  
  public src_rgbType getsrc_rgb() throws Exception {
    return getsrc_rgbAt(0);
  }
  
  public void removesrc_rgbAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "src_rgb", paramInt);
  }
  
  public void removesrc_rgb() {
    removesrc_rgbAt(0);
  }
  
  public Node addsrc_rgb(src_rgbType paramsrc_rgbType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "src_rgb", paramsrc_rgbType);
  }
  
  public void insertsrc_rgbAt(src_rgbType paramsrc_rgbType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "src_rgb", paramInt, paramsrc_rgbType);
  }
  
  public void replacesrc_rgbAt(src_rgbType paramsrc_rgbType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "src_rgb", paramInt, paramsrc_rgbType);
  }
  
  public static int getdest_rgbMinCount() {
    return 1;
  }
  
  public static int getdest_rgbMaxCount() {
    return 1;
  }
  
  public int getdest_rgbCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_rgb");
  }
  
  public boolean hasdest_rgb() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_rgb");
  }
  
  public dest_rgbType newdest_rgb() {
    return new dest_rgbType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "dest_rgb"));
  }
  
  public dest_rgbType getdest_rgbAt(int paramInt) throws Exception {
    return new dest_rgbType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_rgb", paramInt));
  }
  
  public Node getStartingdest_rgbCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_rgb");
  }
  
  public Node getAdvanceddest_rgbCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_rgb", paramNode);
  }
  
  public dest_rgbType getdest_rgbValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new dest_rgbType(paramNode);
  }
  
  public dest_rgbType getdest_rgb() throws Exception {
    return getdest_rgbAt(0);
  }
  
  public void removedest_rgbAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_rgb", paramInt);
  }
  
  public void removedest_rgb() {
    removedest_rgbAt(0);
  }
  
  public Node adddest_rgb(dest_rgbType paramdest_rgbType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "dest_rgb", paramdest_rgbType);
  }
  
  public void insertdest_rgbAt(dest_rgbType paramdest_rgbType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dest_rgb", paramInt, paramdest_rgbType);
  }
  
  public void replacedest_rgbAt(dest_rgbType paramdest_rgbType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dest_rgb", paramInt, paramdest_rgbType);
  }
  
  public static int getsrc_alphaMinCount() {
    return 1;
  }
  
  public static int getsrc_alphaMaxCount() {
    return 1;
  }
  
  public int getsrc_alphaCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "src_alpha");
  }
  
  public boolean hassrc_alpha() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src_alpha");
  }
  
  public src_alphaType newsrc_alpha() {
    return new src_alphaType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "src_alpha"));
  }
  
  public src_alphaType getsrc_alphaAt(int paramInt) throws Exception {
    return new src_alphaType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "src_alpha", paramInt));
  }
  
  public Node getStartingsrc_alphaCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src_alpha");
  }
  
  public Node getAdvancedsrc_alphaCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "src_alpha", paramNode);
  }
  
  public src_alphaType getsrc_alphaValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new src_alphaType(paramNode);
  }
  
  public src_alphaType getsrc_alpha() throws Exception {
    return getsrc_alphaAt(0);
  }
  
  public void removesrc_alphaAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "src_alpha", paramInt);
  }
  
  public void removesrc_alpha() {
    removesrc_alphaAt(0);
  }
  
  public Node addsrc_alpha(src_alphaType paramsrc_alphaType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "src_alpha", paramsrc_alphaType);
  }
  
  public void insertsrc_alphaAt(src_alphaType paramsrc_alphaType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "src_alpha", paramInt, paramsrc_alphaType);
  }
  
  public void replacesrc_alphaAt(src_alphaType paramsrc_alphaType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "src_alpha", paramInt, paramsrc_alphaType);
  }
  
  public static int getdest_alphaMinCount() {
    return 1;
  }
  
  public static int getdest_alphaMaxCount() {
    return 1;
  }
  
  public int getdest_alphaCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_alpha");
  }
  
  public boolean hasdest_alpha() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_alpha");
  }
  
  public dest_alphaType newdest_alpha() {
    return new dest_alphaType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "dest_alpha"));
  }
  
  public dest_alphaType getdest_alphaAt(int paramInt) throws Exception {
    return new dest_alphaType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_alpha", paramInt));
  }
  
  public Node getStartingdest_alphaCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_alpha");
  }
  
  public Node getAdvanceddest_alphaCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_alpha", paramNode);
  }
  
  public dest_alphaType getdest_alphaValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new dest_alphaType(paramNode);
  }
  
  public dest_alphaType getdest_alpha() throws Exception {
    return getdest_alphaAt(0);
  }
  
  public void removedest_alphaAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dest_alpha", paramInt);
  }
  
  public void removedest_alpha() {
    removedest_alphaAt(0);
  }
  
  public Node adddest_alpha(dest_alphaType paramdest_alphaType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "dest_alpha", paramdest_alphaType);
  }
  
  public void insertdest_alphaAt(dest_alphaType paramdest_alphaType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dest_alpha", paramInt, paramdest_alphaType);
  }
  
  public void replacedest_alphaAt(dest_alphaType paramdest_alphaType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dest_alpha", paramInt, paramdest_alphaType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\blend_func_separateType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */