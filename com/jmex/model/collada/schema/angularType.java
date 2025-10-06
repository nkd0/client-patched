package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class angularType extends Node {
  public angularType(angularType paramangularType) {
    super(paramangularType);
  }
  
  public angularType(Node paramNode) {
    super(paramNode);
  }
  
  public angularType(Document paramDocument) {
    super(paramDocument);
  }
  
  public angularType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stiffness"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stiffness", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "damping"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "damping", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "target_value"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "target_value", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "angular");
  }
  
  public static int getstiffnessMinCount() {
    return 0;
  }
  
  public static int getstiffnessMaxCount() {
    return 1;
  }
  
  public int getstiffnessCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stiffness");
  }
  
  public boolean hasstiffness() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stiffness");
  }
  
  public TargetableFloat newstiffness() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stiffness"));
  }
  
  public TargetableFloat getstiffnessAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stiffness", paramInt));
  }
  
  public Node getStartingstiffnessCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stiffness");
  }
  
  public Node getAdvancedstiffnessCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stiffness", paramNode);
  }
  
  public TargetableFloat getstiffnessValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getstiffness() throws Exception {
    return getstiffnessAt(0);
  }
  
  public void removestiffnessAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stiffness", paramInt);
  }
  
  public void removestiffness() {
    removestiffnessAt(0);
  }
  
  public Node addstiffness(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stiffness", paramTargetableFloat);
  }
  
  public void insertstiffnessAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stiffness", paramInt, paramTargetableFloat);
  }
  
  public void replacestiffnessAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stiffness", paramInt, paramTargetableFloat);
  }
  
  public static int getdampingMinCount() {
    return 0;
  }
  
  public static int getdampingMaxCount() {
    return 1;
  }
  
  public int getdampingCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "damping");
  }
  
  public boolean hasdamping() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "damping");
  }
  
  public TargetableFloat newdamping() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "damping"));
  }
  
  public TargetableFloat getdampingAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "damping", paramInt));
  }
  
  public Node getStartingdampingCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "damping");
  }
  
  public Node getAdvanceddampingCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "damping", paramNode);
  }
  
  public TargetableFloat getdampingValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getdamping() throws Exception {
    return getdampingAt(0);
  }
  
  public void removedampingAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "damping", paramInt);
  }
  
  public void removedamping() {
    removedampingAt(0);
  }
  
  public Node adddamping(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "damping", paramTargetableFloat);
  }
  
  public void insertdampingAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "damping", paramInt, paramTargetableFloat);
  }
  
  public void replacedampingAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "damping", paramInt, paramTargetableFloat);
  }
  
  public static int gettarget_valueMinCount() {
    return 0;
  }
  
  public static int gettarget_valueMaxCount() {
    return 1;
  }
  
  public int gettarget_valueCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "target_value");
  }
  
  public boolean hastarget_value() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "target_value");
  }
  
  public TargetableFloat newtarget_value() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "target_value"));
  }
  
  public TargetableFloat gettarget_valueAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "target_value", paramInt));
  }
  
  public Node getStartingtarget_valueCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "target_value");
  }
  
  public Node getAdvancedtarget_valueCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "target_value", paramNode);
  }
  
  public TargetableFloat gettarget_valueValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat gettarget_value() throws Exception {
    return gettarget_valueAt(0);
  }
  
  public void removetarget_valueAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "target_value", paramInt);
  }
  
  public void removetarget_value() {
    removetarget_valueAt(0);
  }
  
  public Node addtarget_value(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "target_value", paramTargetableFloat);
  }
  
  public void inserttarget_valueAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "target_value", paramInt, paramTargetableFloat);
  }
  
  public void replacetarget_valueAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "target_value", paramInt, paramTargetableFloat);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\angularType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */