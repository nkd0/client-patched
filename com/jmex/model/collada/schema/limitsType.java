package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class limitsType extends Node {
  public limitsType(limitsType paramlimitsType) {
    super(paramlimitsType);
  }
  
  public limitsType(Node paramNode) {
    super(paramNode);
  }
  
  public limitsType(Document paramDocument) {
    super(paramDocument);
  }
  
  public limitsType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist", node)) {
      internalAdjustPrefix(node, true);
      (new swing_cone_and_twistType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear", node)) {
      internalAdjustPrefix(node, true);
      (new linearType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "limits");
  }
  
  public static int getswing_cone_and_twistMinCount() {
    return 0;
  }
  
  public static int getswing_cone_and_twistMaxCount() {
    return 1;
  }
  
  public int getswing_cone_and_twistCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist");
  }
  
  public boolean hasswing_cone_and_twist() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist");
  }
  
  public swing_cone_and_twistType newswing_cone_and_twist() {
    return new swing_cone_and_twistType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist"));
  }
  
  public swing_cone_and_twistType getswing_cone_and_twistAt(int paramInt) throws Exception {
    return new swing_cone_and_twistType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist", paramInt));
  }
  
  public Node getStartingswing_cone_and_twistCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist");
  }
  
  public Node getAdvancedswing_cone_and_twistCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist", paramNode);
  }
  
  public swing_cone_and_twistType getswing_cone_and_twistValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new swing_cone_and_twistType(paramNode);
  }
  
  public swing_cone_and_twistType getswing_cone_and_twist() throws Exception {
    return getswing_cone_and_twistAt(0);
  }
  
  public void removeswing_cone_and_twistAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist", paramInt);
  }
  
  public void removeswing_cone_and_twist() {
    removeswing_cone_and_twistAt(0);
  }
  
  public Node addswing_cone_and_twist(swing_cone_and_twistType paramswing_cone_and_twistType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist", paramswing_cone_and_twistType);
  }
  
  public void insertswing_cone_and_twistAt(swing_cone_and_twistType paramswing_cone_and_twistType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist", paramInt, paramswing_cone_and_twistType);
  }
  
  public void replaceswing_cone_and_twistAt(swing_cone_and_twistType paramswing_cone_and_twistType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "swing_cone_and_twist", paramInt, paramswing_cone_and_twistType);
  }
  
  public static int getlinearMinCount() {
    return 0;
  }
  
  public static int getlinearMaxCount() {
    return 1;
  }
  
  public int getlinearCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "linear");
  }
  
  public boolean haslinear() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear");
  }
  
  public linearType newlinear() {
    return new linearType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "linear"));
  }
  
  public linearType getlinearAt(int paramInt) throws Exception {
    return new linearType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "linear", paramInt));
  }
  
  public Node getStartinglinearCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear");
  }
  
  public Node getAdvancedlinearCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear", paramNode);
  }
  
  public linearType getlinearValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new linearType(paramNode);
  }
  
  public linearType getlinear() throws Exception {
    return getlinearAt(0);
  }
  
  public void removelinearAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "linear", paramInt);
  }
  
  public void removelinear() {
    removelinearAt(0);
  }
  
  public Node addlinear(linearType paramlinearType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "linear", paramlinearType);
  }
  
  public void insertlinearAt(linearType paramlinearType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "linear", paramInt, paramlinearType);
  }
  
  public void replacelinearAt(linearType paramlinearType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "linear", paramInt, paramlinearType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\limitsType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */