package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class stencil_mask_separateType extends Node {
  public stencil_mask_separateType(stencil_mask_separateType paramstencil_mask_separateType) {
    super(paramstencil_mask_separateType);
  }
  
  public stencil_mask_separateType(Node paramNode) {
    super(paramNode);
  }
  
  public stencil_mask_separateType(Document paramDocument) {
    super(paramDocument);
  }
  
  public stencil_mask_separateType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face", node)) {
      internalAdjustPrefix(node, true);
      (new faceType5(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", node)) {
      internalAdjustPrefix(node, true);
      (new maskType3(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "stencil_mask_separate");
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
  
  public faceType5 newface() {
    return new faceType5(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "face"));
  }
  
  public faceType5 getfaceAt(int paramInt) throws Exception {
    return new faceType5(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramInt));
  }
  
  public Node getStartingfaceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public Node getAdvancedfaceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramNode);
  }
  
  public faceType5 getfaceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new faceType5(paramNode);
  }
  
  public faceType5 getface() throws Exception {
    return getfaceAt(0);
  }
  
  public void removefaceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramInt);
  }
  
  public void removeface() {
    removefaceAt(0);
  }
  
  public Node addface(faceType5 paramfaceType5) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "face", paramfaceType5);
  }
  
  public void insertfaceAt(faceType5 paramfaceType5, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "face", paramInt, paramfaceType5);
  }
  
  public void replacefaceAt(faceType5 paramfaceType5, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "face", paramInt, paramfaceType5);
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
  
  public maskType3 newmask() {
    return new maskType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "mask"));
  }
  
  public maskType3 getmaskAt(int paramInt) throws Exception {
    return new maskType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt));
  }
  
  public Node getStartingmaskCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask");
  }
  
  public Node getAdvancedmaskCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramNode);
  }
  
  public maskType3 getmaskValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new maskType3(paramNode);
  }
  
  public maskType3 getmask() throws Exception {
    return getmaskAt(0);
  }
  
  public void removemaskAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt);
  }
  
  public void removemask() {
    removemaskAt(0);
  }
  
  public Node addmask(maskType3 parammaskType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "mask", parammaskType3);
  }
  
  public void insertmaskAt(maskType3 parammaskType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt, parammaskType3);
  }
  
  public void replacemaskAt(maskType3 parammaskType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mask", paramInt, parammaskType3);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\stencil_mask_separateType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */