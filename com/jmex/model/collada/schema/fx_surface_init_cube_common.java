package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_surface_init_cube_common extends Node {
  public fx_surface_init_cube_common(fx_surface_init_cube_common paramfx_surface_init_cube_common) {
    super(paramfx_surface_init_cube_common);
  }
  
  public fx_surface_init_cube_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_surface_init_cube_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_surface_init_cube_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all", node)) {
      internalAdjustPrefix(node, true);
      (new allType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "primary"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "primary", node)) {
      internalAdjustPrefix(node, true);
      (new primaryType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face", node)) {
      internalAdjustPrefix(node, true);
      (new faceType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_surface_init_cube_common");
  }
  
  public static int getallMinCount() {
    return 1;
  }
  
  public static int getallMaxCount() {
    return 1;
  }
  
  public int getallCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "all");
  }
  
  public boolean hasall() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all");
  }
  
  public allType newall() {
    return new allType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "all"));
  }
  
  public allType getallAt(int paramInt) throws Exception {
    return new allType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "all", paramInt));
  }
  
  public Node getStartingallCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all");
  }
  
  public Node getAdvancedallCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all", paramNode);
  }
  
  public allType getallValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new allType(paramNode);
  }
  
  public allType getall() throws Exception {
    return getallAt(0);
  }
  
  public void removeallAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "all", paramInt);
  }
  
  public void removeall() {
    removeallAt(0);
  }
  
  public Node addall(allType paramallType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "all", paramallType);
  }
  
  public void insertallAt(allType paramallType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "all", paramInt, paramallType);
  }
  
  public void replaceallAt(allType paramallType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "all", paramInt, paramallType);
  }
  
  public static int getprimaryMinCount() {
    return 1;
  }
  
  public static int getprimaryMaxCount() {
    return 1;
  }
  
  public int getprimaryCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "primary");
  }
  
  public boolean hasprimary() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "primary");
  }
  
  public primaryType newprimary() {
    return new primaryType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "primary"));
  }
  
  public primaryType getprimaryAt(int paramInt) throws Exception {
    return new primaryType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "primary", paramInt));
  }
  
  public Node getStartingprimaryCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "primary");
  }
  
  public Node getAdvancedprimaryCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "primary", paramNode);
  }
  
  public primaryType getprimaryValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new primaryType(paramNode);
  }
  
  public primaryType getprimary() throws Exception {
    return getprimaryAt(0);
  }
  
  public void removeprimaryAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "primary", paramInt);
  }
  
  public void removeprimary() {
    removeprimaryAt(0);
  }
  
  public Node addprimary(primaryType paramprimaryType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "primary", paramprimaryType);
  }
  
  public void insertprimaryAt(primaryType paramprimaryType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "primary", paramInt, paramprimaryType);
  }
  
  public void replaceprimaryAt(primaryType paramprimaryType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "primary", paramInt, paramprimaryType);
  }
  
  public static int getfaceMinCount() {
    return 6;
  }
  
  public static int getfaceMaxCount() {
    return 6;
  }
  
  public int getfaceCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public boolean hasface() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public faceType newface() {
    return new faceType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "face"));
  }
  
  public faceType getfaceAt(int paramInt) throws Exception {
    return new faceType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramInt));
  }
  
  public Node getStartingfaceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public Node getAdvancedfaceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramNode);
  }
  
  public faceType getfaceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new faceType(paramNode);
  }
  
  public faceType getface() throws Exception {
    return getfaceAt(0);
  }
  
  public void removefaceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramInt);
  }
  
  public void removeface() {
    while (hasface())
      removefaceAt(0); 
  }
  
  public Node addface(faceType paramfaceType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "face", paramfaceType);
  }
  
  public void insertfaceAt(faceType paramfaceType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "face", paramInt, paramfaceType);
  }
  
  public void replacefaceAt(faceType paramfaceType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "face", paramInt, paramfaceType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_surface_init_cube_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */