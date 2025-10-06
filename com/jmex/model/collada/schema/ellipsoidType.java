package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class ellipsoidType extends Node {
  public ellipsoidType(ellipsoidType paramellipsoidType) {
    super(paramellipsoidType);
  }
  
  public ellipsoidType(Node paramNode) {
    super(paramNode);
  }
  
  public ellipsoidType(Document paramDocument) {
    super(paramDocument);
  }
  
  public ellipsoidType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size", node))
      internalAdjustPrefix(node, true); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "ellipsoid");
  }
  
  public static int getsizeMinCount() {
    return 1;
  }
  
  public static int getsizeMaxCount() {
    return 1;
  }
  
  public int getsizeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "size");
  }
  
  public boolean hassize() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size");
  }
  
  public float3 newsize() {
    return new float3();
  }
  
  public float3 getsizeAt(int paramInt) throws Exception {
    return new float3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramInt)));
  }
  
  public Node getStartingsizeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size");
  }
  
  public Node getAdvancedsizeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramNode);
  }
  
  public float3 getsizeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3(getDomNodeValue(paramNode));
  }
  
  public float3 getsize() throws Exception {
    return getsizeAt(0);
  }
  
  public void removesizeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramInt);
  }
  
  public void removesize() {
    removesizeAt(0);
  }
  
  public Node addsize(float3 paramfloat3) {
    return paramfloat3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramfloat3.toString());
  }
  
  public Node addsize(String paramString) throws Exception {
    return addsize(new float3(paramString));
  }
  
  public void insertsizeAt(float3 paramfloat3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramInt, paramfloat3.toString());
  }
  
  public void insertsizeAt(String paramString, int paramInt) throws Exception {
    insertsizeAt(new float3(paramString), paramInt);
  }
  
  public void replacesizeAt(float3 paramfloat3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramInt, paramfloat3.toString());
  }
  
  public void replacesizeAt(String paramString, int paramInt) throws Exception {
    replacesizeAt(new float3(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\ellipsoidType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */