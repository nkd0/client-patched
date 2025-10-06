package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class technique_commonType2 extends Node {
  public technique_commonType2(technique_commonType2 paramtechnique_commonType2) {
    super(paramtechnique_commonType2);
  }
  
  public technique_commonType2(Node paramNode) {
    super(paramNode);
  }
  
  public technique_commonType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public technique_commonType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "orthographic"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "orthographic", node)) {
      internalAdjustPrefix(node, true);
      (new orthographicType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "perspective"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "perspective", node)) {
      internalAdjustPrefix(node, true);
      (new perspectiveType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique_common");
  }
  
  public static int getorthographicMinCount() {
    return 1;
  }
  
  public static int getorthographicMaxCount() {
    return 1;
  }
  
  public int getorthographicCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "orthographic");
  }
  
  public boolean hasorthographic() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "orthographic");
  }
  
  public orthographicType neworthographic() {
    return new orthographicType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "orthographic"));
  }
  
  public orthographicType getorthographicAt(int paramInt) throws Exception {
    return new orthographicType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "orthographic", paramInt));
  }
  
  public Node getStartingorthographicCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "orthographic");
  }
  
  public Node getAdvancedorthographicCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "orthographic", paramNode);
  }
  
  public orthographicType getorthographicValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new orthographicType(paramNode);
  }
  
  public orthographicType getorthographic() throws Exception {
    return getorthographicAt(0);
  }
  
  public void removeorthographicAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "orthographic", paramInt);
  }
  
  public void removeorthographic() {
    removeorthographicAt(0);
  }
  
  public Node addorthographic(orthographicType paramorthographicType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "orthographic", paramorthographicType);
  }
  
  public void insertorthographicAt(orthographicType paramorthographicType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "orthographic", paramInt, paramorthographicType);
  }
  
  public void replaceorthographicAt(orthographicType paramorthographicType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "orthographic", paramInt, paramorthographicType);
  }
  
  public static int getperspectiveMinCount() {
    return 1;
  }
  
  public static int getperspectiveMaxCount() {
    return 1;
  }
  
  public int getperspectiveCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "perspective");
  }
  
  public boolean hasperspective() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "perspective");
  }
  
  public perspectiveType newperspective() {
    return new perspectiveType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "perspective"));
  }
  
  public perspectiveType getperspectiveAt(int paramInt) throws Exception {
    return new perspectiveType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "perspective", paramInt));
  }
  
  public Node getStartingperspectiveCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "perspective");
  }
  
  public Node getAdvancedperspectiveCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "perspective", paramNode);
  }
  
  public perspectiveType getperspectiveValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new perspectiveType(paramNode);
  }
  
  public perspectiveType getperspective() throws Exception {
    return getperspectiveAt(0);
  }
  
  public void removeperspectiveAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "perspective", paramInt);
  }
  
  public void removeperspective() {
    removeperspectiveAt(0);
  }
  
  public Node addperspective(perspectiveType paramperspectiveType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "perspective", paramperspectiveType);
  }
  
  public void insertperspectiveAt(perspectiveType paramperspectiveType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "perspective", paramInt, paramperspectiveType);
  }
  
  public void replaceperspectiveAt(perspectiveType paramperspectiveType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "perspective", paramInt, paramperspectiveType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\technique_commonType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */