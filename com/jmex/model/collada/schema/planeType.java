package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class planeType extends Node {
  public planeType(planeType paramplaneType) {
    super(paramplaneType);
  }
  
  public planeType(Node paramNode) {
    super(paramNode);
  }
  
  public planeType(Document paramDocument) {
    super(paramDocument);
  }
  
  public planeType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "equation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "equation", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "plane");
  }
  
  public static int getequationMinCount() {
    return 1;
  }
  
  public static int getequationMaxCount() {
    return 1;
  }
  
  public int getequationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "equation");
  }
  
  public boolean hasequation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "equation");
  }
  
  public float4 newequation() {
    return new float4();
  }
  
  public float4 getequationAt(int paramInt) throws Exception {
    return new float4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "equation", paramInt)));
  }
  
  public Node getStartingequationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "equation");
  }
  
  public Node getAdvancedequationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "equation", paramNode);
  }
  
  public float4 getequationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4(getDomNodeValue(paramNode));
  }
  
  public float4 getequation() throws Exception {
    return getequationAt(0);
  }
  
  public void removeequationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "equation", paramInt);
  }
  
  public void removeequation() {
    removeequationAt(0);
  }
  
  public Node addequation(float4 paramfloat4) {
    return paramfloat4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "equation", paramfloat4.toString());
  }
  
  public Node addequation(String paramString) throws Exception {
    return addequation(new float4(paramString));
  }
  
  public void insertequationAt(float4 paramfloat4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "equation", paramInt, paramfloat4.toString());
  }
  
  public void insertequationAt(String paramString, int paramInt) throws Exception {
    insertequationAt(new float4(paramString), paramInt);
  }
  
  public void replaceequationAt(float4 paramfloat4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "equation", paramInt, paramfloat4.toString());
  }
  
  public void replaceequationAt(String paramString, int paramInt) throws Exception {
    replaceequationAt(new float4(paramString), paramInt);
  }
  
  public static int getextraMinCount() {
    return 0;
  }
  
  public static int getextraMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getextraCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "extra");
  }
  
  public boolean hasextra() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra");
  }
  
  public extraType newextra() {
    return new extraType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "extra"));
  }
  
  public extraType getextraAt(int paramInt) throws Exception {
    return new extraType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt));
  }
  
  public Node getStartingextraCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra");
  }
  
  public Node getAdvancedextraCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", paramNode);
  }
  
  public extraType getextraValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new extraType(paramNode);
  }
  
  public extraType getextra() throws Exception {
    return getextraAt(0);
  }
  
  public void removeextraAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt);
  }
  
  public void removeextra() {
    while (hasextra())
      removeextraAt(0); 
  }
  
  public Node addextra(extraType paramextraType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "extra", paramextraType);
  }
  
  public void insertextraAt(extraType paramextraType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt, paramextraType);
  }
  
  public void replaceextraAt(extraType paramextraType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt, paramextraType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\planeType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */