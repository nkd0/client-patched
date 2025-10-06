package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_surface_init_volume_common extends Node {
  public fx_surface_init_volume_common(fx_surface_init_volume_common paramfx_surface_init_volume_common) {
    super(paramfx_surface_init_volume_common);
  }
  
  public fx_surface_init_volume_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_surface_init_volume_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_surface_init_volume_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all", node)) {
      internalAdjustPrefix(node, true);
      (new allType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "primary"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "primary", node)) {
      internalAdjustPrefix(node, true);
      (new primaryType2(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_surface_init_volume_common");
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
  
  public allType2 newall() {
    return new allType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "all"));
  }
  
  public allType2 getallAt(int paramInt) throws Exception {
    return new allType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "all", paramInt));
  }
  
  public Node getStartingallCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all");
  }
  
  public Node getAdvancedallCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all", paramNode);
  }
  
  public allType2 getallValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new allType2(paramNode);
  }
  
  public allType2 getall() throws Exception {
    return getallAt(0);
  }
  
  public void removeallAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "all", paramInt);
  }
  
  public void removeall() {
    removeallAt(0);
  }
  
  public Node addall(allType2 paramallType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "all", paramallType2);
  }
  
  public void insertallAt(allType2 paramallType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "all", paramInt, paramallType2);
  }
  
  public void replaceallAt(allType2 paramallType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "all", paramInt, paramallType2);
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
  
  public primaryType2 newprimary() {
    return new primaryType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "primary"));
  }
  
  public primaryType2 getprimaryAt(int paramInt) throws Exception {
    return new primaryType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "primary", paramInt));
  }
  
  public Node getStartingprimaryCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "primary");
  }
  
  public Node getAdvancedprimaryCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "primary", paramNode);
  }
  
  public primaryType2 getprimaryValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new primaryType2(paramNode);
  }
  
  public primaryType2 getprimary() throws Exception {
    return getprimaryAt(0);
  }
  
  public void removeprimaryAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "primary", paramInt);
  }
  
  public void removeprimary() {
    removeprimaryAt(0);
  }
  
  public Node addprimary(primaryType2 paramprimaryType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "primary", paramprimaryType2);
  }
  
  public void insertprimaryAt(primaryType2 paramprimaryType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "primary", paramInt, paramprimaryType2);
  }
  
  public void replaceprimaryAt(primaryType2 paramprimaryType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "primary", paramInt, paramprimaryType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_surface_init_volume_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */