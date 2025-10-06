package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class mass_frameType2 extends Node {
  public mass_frameType2(mass_frameType2 parammass_frameType2) {
    super(parammass_frameType2);
  }
  
  public mass_frameType2(Node paramNode) {
    super(paramNode);
  }
  
  public mass_frameType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public mass_frameType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", node)) {
      internalAdjustPrefix(node, true);
      (new rotateType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "mass_frame");
  }
  
  public static int gettranslateMinCount() {
    return 1;
  }
  
  public static int gettranslateMaxCount() {
    return 1;
  }
  
  public int gettranslateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public boolean hastranslate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public TargetableFloat3 newtranslate() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "translate"));
  }
  
  public TargetableFloat3 gettranslateAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt));
  }
  
  public Node getStartingtranslateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public Node getAdvancedtranslateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramNode);
  }
  
  public TargetableFloat3 gettranslateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 gettranslate() throws Exception {
    return gettranslateAt(0);
  }
  
  public void removetranslateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt);
  }
  
  public void removetranslate() {
    removetranslateAt(0);
  }
  
  public Node addtranslate(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "translate", paramTargetableFloat3);
  }
  
  public void inserttranslateAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt, paramTargetableFloat3);
  }
  
  public void replacetranslateAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt, paramTargetableFloat3);
  }
  
  public static int getrotateMinCount() {
    return 1;
  }
  
  public static int getrotateMaxCount() {
    return 1;
  }
  
  public int getrotateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public boolean hasrotate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public rotateType newrotate() {
    return new rotateType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "rotate"));
  }
  
  public rotateType getrotateAt(int paramInt) throws Exception {
    return new rotateType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt));
  }
  
  public Node getStartingrotateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public Node getAdvancedrotateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramNode);
  }
  
  public rotateType getrotateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new rotateType(paramNode);
  }
  
  public rotateType getrotate() throws Exception {
    return getrotateAt(0);
  }
  
  public void removerotateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt);
  }
  
  public void removerotate() {
    removerotateAt(0);
  }
  
  public Node addrotate(rotateType paramrotateType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramrotateType);
  }
  
  public void insertrotateAt(rotateType paramrotateType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt, paramrotateType);
  }
  
  public void replacerotateAt(rotateType paramrotateType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt, paramrotateType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\mass_frameType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */