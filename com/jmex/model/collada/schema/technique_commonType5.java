package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class technique_commonType5 extends Node {
  public technique_commonType5(technique_commonType5 paramtechnique_commonType5) {
    super(paramtechnique_commonType5);
  }
  
  public technique_commonType5(Node paramNode) {
    super(paramNode);
  }
  
  public technique_commonType5(Document paramDocument) {
    super(paramDocument);
  }
  
  public technique_commonType5(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "restitution"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "restitution", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "static_friction"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "static_friction", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique_common");
  }
  
  public static int getdynamic_frictionMinCount() {
    return 0;
  }
  
  public static int getdynamic_frictionMaxCount() {
    return 1;
  }
  
  public int getdynamic_frictionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction");
  }
  
  public boolean hasdynamic_friction() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction");
  }
  
  public TargetableFloat newdynamic_friction() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction"));
  }
  
  public TargetableFloat getdynamic_frictionAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction", paramInt));
  }
  
  public Node getStartingdynamic_frictionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction");
  }
  
  public Node getAdvanceddynamic_frictionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction", paramNode);
  }
  
  public TargetableFloat getdynamic_frictionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getdynamic_friction() throws Exception {
    return getdynamic_frictionAt(0);
  }
  
  public void removedynamic_frictionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction", paramInt);
  }
  
  public void removedynamic_friction() {
    removedynamic_frictionAt(0);
  }
  
  public Node adddynamic_friction(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction", paramTargetableFloat);
  }
  
  public void insertdynamic_frictionAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction", paramInt, paramTargetableFloat);
  }
  
  public void replacedynamic_frictionAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dynamic_friction", paramInt, paramTargetableFloat);
  }
  
  public static int getrestitutionMinCount() {
    return 0;
  }
  
  public static int getrestitutionMaxCount() {
    return 1;
  }
  
  public int getrestitutionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "restitution");
  }
  
  public boolean hasrestitution() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "restitution");
  }
  
  public TargetableFloat newrestitution() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "restitution"));
  }
  
  public TargetableFloat getrestitutionAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "restitution", paramInt));
  }
  
  public Node getStartingrestitutionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "restitution");
  }
  
  public Node getAdvancedrestitutionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "restitution", paramNode);
  }
  
  public TargetableFloat getrestitutionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getrestitution() throws Exception {
    return getrestitutionAt(0);
  }
  
  public void removerestitutionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "restitution", paramInt);
  }
  
  public void removerestitution() {
    removerestitutionAt(0);
  }
  
  public Node addrestitution(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "restitution", paramTargetableFloat);
  }
  
  public void insertrestitutionAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "restitution", paramInt, paramTargetableFloat);
  }
  
  public void replacerestitutionAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "restitution", paramInt, paramTargetableFloat);
  }
  
  public static int getstatic_frictionMinCount() {
    return 0;
  }
  
  public static int getstatic_frictionMaxCount() {
    return 1;
  }
  
  public int getstatic_frictionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "static_friction");
  }
  
  public boolean hasstatic_friction() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "static_friction");
  }
  
  public TargetableFloat newstatic_friction() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "static_friction"));
  }
  
  public TargetableFloat getstatic_frictionAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "static_friction", paramInt));
  }
  
  public Node getStartingstatic_frictionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "static_friction");
  }
  
  public Node getAdvancedstatic_frictionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "static_friction", paramNode);
  }
  
  public TargetableFloat getstatic_frictionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getstatic_friction() throws Exception {
    return getstatic_frictionAt(0);
  }
  
  public void removestatic_frictionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "static_friction", paramInt);
  }
  
  public void removestatic_friction() {
    removestatic_frictionAt(0);
  }
  
  public Node addstatic_friction(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "static_friction", paramTargetableFloat);
  }
  
  public void insertstatic_frictionAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "static_friction", paramInt, paramTargetableFloat);
  }
  
  public void replacestatic_frictionAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "static_friction", paramInt, paramTargetableFloat);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\technique_commonType5.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */