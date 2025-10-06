package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class technique_commonType6 extends Node {
  public technique_commonType6(technique_commonType6 paramtechnique_commonType6) {
    super(paramtechnique_commonType6);
  }
  
  public technique_commonType6(Node paramNode) {
    super(paramNode);
  }
  
  public technique_commonType6(Document paramDocument) {
    super(paramDocument);
  }
  
  public technique_commonType6(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "gravity"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "gravity", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "time_step"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "time_step", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique_common");
  }
  
  public static int getgravityMinCount() {
    return 0;
  }
  
  public static int getgravityMaxCount() {
    return 1;
  }
  
  public int getgravityCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "gravity");
  }
  
  public boolean hasgravity() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "gravity");
  }
  
  public TargetableFloat3 newgravity() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "gravity"));
  }
  
  public TargetableFloat3 getgravityAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "gravity", paramInt));
  }
  
  public Node getStartinggravityCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "gravity");
  }
  
  public Node getAdvancedgravityCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "gravity", paramNode);
  }
  
  public TargetableFloat3 getgravityValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 getgravity() throws Exception {
    return getgravityAt(0);
  }
  
  public void removegravityAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "gravity", paramInt);
  }
  
  public void removegravity() {
    removegravityAt(0);
  }
  
  public Node addgravity(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "gravity", paramTargetableFloat3);
  }
  
  public void insertgravityAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "gravity", paramInt, paramTargetableFloat3);
  }
  
  public void replacegravityAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "gravity", paramInt, paramTargetableFloat3);
  }
  
  public static int gettime_stepMinCount() {
    return 0;
  }
  
  public static int gettime_stepMaxCount() {
    return 1;
  }
  
  public int gettime_stepCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "time_step");
  }
  
  public boolean hastime_step() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "time_step");
  }
  
  public TargetableFloat newtime_step() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "time_step"));
  }
  
  public TargetableFloat gettime_stepAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "time_step", paramInt));
  }
  
  public Node getStartingtime_stepCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "time_step");
  }
  
  public Node getAdvancedtime_stepCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "time_step", paramNode);
  }
  
  public TargetableFloat gettime_stepValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat gettime_step() throws Exception {
    return gettime_stepAt(0);
  }
  
  public void removetime_stepAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "time_step", paramInt);
  }
  
  public void removetime_step() {
    removetime_stepAt(0);
  }
  
  public Node addtime_step(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "time_step", paramTargetableFloat);
  }
  
  public void inserttime_stepAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "time_step", paramInt, paramTargetableFloat);
  }
  
  public void replacetime_stepAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "time_step", paramInt, paramTargetableFloat);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\technique_commonType6.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */