package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class swing_cone_and_twistType extends Node {
  public swing_cone_and_twistType(swing_cone_and_twistType paramswing_cone_and_twistType) {
    super(paramswing_cone_and_twistType);
  }
  
  public swing_cone_and_twistType(Node paramNode) {
    super(paramNode);
  }
  
  public swing_cone_and_twistType(Document paramDocument) {
    super(paramDocument);
  }
  
  public swing_cone_and_twistType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "min"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "min", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "max"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "max", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "swing_cone_and_twist");
  }
  
  public static int getminMinCount() {
    return 0;
  }
  
  public static int getminMaxCount() {
    return 1;
  }
  
  public int getminCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "min");
  }
  
  public boolean hasmin() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "min");
  }
  
  public TargetableFloat3 newmin() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "min"));
  }
  
  public TargetableFloat3 getminAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "min", paramInt));
  }
  
  public Node getStartingminCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "min");
  }
  
  public Node getAdvancedminCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "min", paramNode);
  }
  
  public TargetableFloat3 getminValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 getmin() throws Exception {
    return getminAt(0);
  }
  
  public void removeminAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "min", paramInt);
  }
  
  public void removemin() {
    removeminAt(0);
  }
  
  public Node addmin(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "min", paramTargetableFloat3);
  }
  
  public void insertminAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "min", paramInt, paramTargetableFloat3);
  }
  
  public void replaceminAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "min", paramInt, paramTargetableFloat3);
  }
  
  public static int getmaxMinCount() {
    return 0;
  }
  
  public static int getmaxMaxCount() {
    return 1;
  }
  
  public int getmaxCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "max");
  }
  
  public boolean hasmax() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "max");
  }
  
  public TargetableFloat3 newmax() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "max"));
  }
  
  public TargetableFloat3 getmaxAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "max", paramInt));
  }
  
  public Node getStartingmaxCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "max");
  }
  
  public Node getAdvancedmaxCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "max", paramNode);
  }
  
  public TargetableFloat3 getmaxValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 getmax() throws Exception {
    return getmaxAt(0);
  }
  
  public void removemaxAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "max", paramInt);
  }
  
  public void removemax() {
    removemaxAt(0);
  }
  
  public Node addmax(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "max", paramTargetableFloat3);
  }
  
  public void insertmaxAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "max", paramInt, paramTargetableFloat3);
  }
  
  public void replacemaxAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "max", paramInt, paramTargetableFloat3);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\swing_cone_and_twistType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */