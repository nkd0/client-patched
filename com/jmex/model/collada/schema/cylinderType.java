package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class cylinderType extends Node {
  public cylinderType(cylinderType paramcylinderType) {
    super(paramcylinderType);
  }
  
  public cylinderType(Node paramNode) {
    super(paramNode);
  }
  
  public cylinderType(Document paramDocument) {
    super(paramDocument);
  }
  
  public cylinderType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "height"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "height", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "radius"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "radius", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "cylinder");
  }
  
  public static int getheightMinCount() {
    return 1;
  }
  
  public static int getheightMaxCount() {
    return 1;
  }
  
  public int getheightCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "height");
  }
  
  public boolean hasheight() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "height");
  }
  
  public float2 newheight() {
    return new float2();
  }
  
  public float2 getheightAt(int paramInt) throws Exception {
    return new float2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "height", paramInt)));
  }
  
  public Node getStartingheightCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "height");
  }
  
  public Node getAdvancedheightCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "height", paramNode);
  }
  
  public float2 getheightValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float2(getDomNodeValue(paramNode));
  }
  
  public float2 getheight() throws Exception {
    return getheightAt(0);
  }
  
  public void removeheightAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "height", paramInt);
  }
  
  public void removeheight() {
    removeheightAt(0);
  }
  
  public Node addheight(float2 paramfloat2) {
    return paramfloat2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "height", paramfloat2.toString());
  }
  
  public Node addheight(String paramString) throws Exception {
    return addheight(new float2(paramString));
  }
  
  public void insertheightAt(float2 paramfloat2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "height", paramInt, paramfloat2.toString());
  }
  
  public void insertheightAt(String paramString, int paramInt) throws Exception {
    insertheightAt(new float2(paramString), paramInt);
  }
  
  public void replaceheightAt(float2 paramfloat2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "height", paramInt, paramfloat2.toString());
  }
  
  public void replaceheightAt(String paramString, int paramInt) throws Exception {
    replaceheightAt(new float2(paramString), paramInt);
  }
  
  public static int getradiusMinCount() {
    return 1;
  }
  
  public static int getradiusMaxCount() {
    return 1;
  }
  
  public int getradiusCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "radius");
  }
  
  public boolean hasradius() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "radius");
  }
  
  public float22 newradius() {
    return new float22();
  }
  
  public float22 getradiusAt(int paramInt) throws Exception {
    return new float22(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "radius", paramInt)));
  }
  
  public Node getStartingradiusCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "radius");
  }
  
  public Node getAdvancedradiusCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "radius", paramNode);
  }
  
  public float22 getradiusValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float22(getDomNodeValue(paramNode));
  }
  
  public float22 getradius() throws Exception {
    return getradiusAt(0);
  }
  
  public void removeradiusAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "radius", paramInt);
  }
  
  public void removeradius() {
    removeradiusAt(0);
  }
  
  public Node addradius(float22 paramfloat22) {
    return paramfloat22.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "radius", paramfloat22.toString());
  }
  
  public Node addradius(String paramString) throws Exception {
    return addradius(new float22(paramString));
  }
  
  public void insertradiusAt(float22 paramfloat22, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "radius", paramInt, paramfloat22.toString());
  }
  
  public void insertradiusAt(String paramString, int paramInt) throws Exception {
    insertradiusAt(new float22(paramString), paramInt);
  }
  
  public void replaceradiusAt(float22 paramfloat22, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "radius", paramInt, paramfloat22.toString());
  }
  
  public void replaceradiusAt(String paramString, int paramInt) throws Exception {
    replaceradiusAt(new float22(paramString), paramInt);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\cylinderType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */