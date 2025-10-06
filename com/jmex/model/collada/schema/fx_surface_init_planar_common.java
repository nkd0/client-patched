package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_surface_init_planar_common extends Node {
  public fx_surface_init_planar_common(fx_surface_init_planar_common paramfx_surface_init_planar_common) {
    super(paramfx_surface_init_planar_common);
  }
  
  public fx_surface_init_planar_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_surface_init_planar_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_surface_init_planar_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all", node)) {
      internalAdjustPrefix(node, true);
      (new allType3(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_surface_init_planar_common");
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
  
  public allType3 newall() {
    return new allType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "all"));
  }
  
  public allType3 getallAt(int paramInt) throws Exception {
    return new allType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "all", paramInt));
  }
  
  public Node getStartingallCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all");
  }
  
  public Node getAdvancedallCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "all", paramNode);
  }
  
  public allType3 getallValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new allType3(paramNode);
  }
  
  public allType3 getall() throws Exception {
    return getallAt(0);
  }
  
  public void removeallAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "all", paramInt);
  }
  
  public void removeall() {
    removeallAt(0);
  }
  
  public Node addall(allType3 paramallType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "all", paramallType3);
  }
  
  public void insertallAt(allType3 paramallType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "all", paramInt, paramallType3);
  }
  
  public void replaceallAt(allType3 paramallType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "all", paramInt, paramallType3);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_surface_init_planar_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */