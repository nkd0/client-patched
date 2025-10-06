package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class blend_equation_separateType extends Node {
  public blend_equation_separateType(blend_equation_separateType paramblend_equation_separateType) {
    super(paramblend_equation_separateType);
  }
  
  public blend_equation_separateType(Node paramNode) {
    super(paramNode);
  }
  
  public blend_equation_separateType(Document paramDocument) {
    super(paramDocument);
  }
  
  public blend_equation_separateType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rgb"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rgb", node)) {
      internalAdjustPrefix(node, true);
      (new rgbType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha", node)) {
      internalAdjustPrefix(node, true);
      (new alphaType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "blend_equation_separate");
  }
  
  public static int getrgbMinCount() {
    return 1;
  }
  
  public static int getrgbMaxCount() {
    return 1;
  }
  
  public int getrgbCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "rgb");
  }
  
  public boolean hasrgb() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rgb");
  }
  
  public rgbType newrgb() {
    return new rgbType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "rgb"));
  }
  
  public rgbType getrgbAt(int paramInt) throws Exception {
    return new rgbType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rgb", paramInt));
  }
  
  public Node getStartingrgbCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rgb");
  }
  
  public Node getAdvancedrgbCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rgb", paramNode);
  }
  
  public rgbType getrgbValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new rgbType(paramNode);
  }
  
  public rgbType getrgb() throws Exception {
    return getrgbAt(0);
  }
  
  public void removergbAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rgb", paramInt);
  }
  
  public void removergb() {
    removergbAt(0);
  }
  
  public Node addrgb(rgbType paramrgbType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "rgb", paramrgbType);
  }
  
  public void insertrgbAt(rgbType paramrgbType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rgb", paramInt, paramrgbType);
  }
  
  public void replacergbAt(rgbType paramrgbType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rgb", paramInt, paramrgbType);
  }
  
  public static int getalphaMinCount() {
    return 1;
  }
  
  public static int getalphaMaxCount() {
    return 1;
  }
  
  public int getalphaCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha");
  }
  
  public boolean hasalpha() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha");
  }
  
  public alphaType newalpha() {
    return new alphaType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "alpha"));
  }
  
  public alphaType getalphaAt(int paramInt) throws Exception {
    return new alphaType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha", paramInt));
  }
  
  public Node getStartingalphaCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha");
  }
  
  public Node getAdvancedalphaCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha", paramNode);
  }
  
  public alphaType getalphaValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new alphaType(paramNode);
  }
  
  public alphaType getalpha() throws Exception {
    return getalphaAt(0);
  }
  
  public void removealphaAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha", paramInt);
  }
  
  public void removealpha() {
    removealphaAt(0);
  }
  
  public Node addalpha(alphaType paramalphaType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "alpha", paramalphaType);
  }
  
  public void insertalphaAt(alphaType paramalphaType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha", paramInt, paramalphaType);
  }
  
  public void replacealphaAt(alphaType paramalphaType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha", paramInt, paramalphaType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\blend_equation_separateType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */