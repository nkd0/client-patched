package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class springType2 extends Node {
  public springType2(springType2 paramspringType2) {
    super(paramspringType2);
  }
  
  public springType2(Node paramNode) {
    super(paramNode);
  }
  
  public springType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public springType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular", node)) {
      internalAdjustPrefix(node, true);
      (new angularType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear", node)) {
      internalAdjustPrefix(node, true);
      (new linearType2(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "spring");
  }
  
  public static int getangularMinCount() {
    return 0;
  }
  
  public static int getangularMaxCount() {
    return 1;
  }
  
  public int getangularCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "angular");
  }
  
  public boolean hasangular() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular");
  }
  
  public angularType newangular() {
    return new angularType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "angular"));
  }
  
  public angularType getangularAt(int paramInt) throws Exception {
    return new angularType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "angular", paramInt));
  }
  
  public Node getStartingangularCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular");
  }
  
  public Node getAdvancedangularCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular", paramNode);
  }
  
  public angularType getangularValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new angularType(paramNode);
  }
  
  public angularType getangular() throws Exception {
    return getangularAt(0);
  }
  
  public void removeangularAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "angular", paramInt);
  }
  
  public void removeangular() {
    removeangularAt(0);
  }
  
  public Node addangular(angularType paramangularType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "angular", paramangularType);
  }
  
  public void insertangularAt(angularType paramangularType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "angular", paramInt, paramangularType);
  }
  
  public void replaceangularAt(angularType paramangularType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "angular", paramInt, paramangularType);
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
  
  public linearType2 newlinear() {
    return new linearType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "linear"));
  }
  
  public linearType2 getlinearAt(int paramInt) throws Exception {
    return new linearType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "linear", paramInt));
  }
  
  public Node getStartinglinearCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear");
  }
  
  public Node getAdvancedlinearCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear", paramNode);
  }
  
  public linearType2 getlinearValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new linearType2(paramNode);
  }
  
  public linearType2 getlinear() throws Exception {
    return getlinearAt(0);
  }
  
  public void removelinearAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "linear", paramInt);
  }
  
  public void removelinear() {
    removelinearAt(0);
  }
  
  public Node addlinear(linearType2 paramlinearType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "linear", paramlinearType2);
  }
  
  public void insertlinearAt(linearType2 paramlinearType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "linear", paramInt, paramlinearType2);
  }
  
  public void replacelinearAt(linearType2 paramlinearType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "linear", paramInt, paramlinearType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\springType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */