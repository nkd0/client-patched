package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class boxType extends Node {
  public boxType(boxType paramboxType) {
    super(paramboxType);
  }
  
  public boxType(Node paramNode) {
    super(paramNode);
  }
  
  public boxType(Document paramDocument) {
    super(paramDocument);
  }
  
  public boxType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "box");
  }
  
  public static int gethalf_extentsMinCount() {
    return 1;
  }
  
  public static int gethalf_extentsMaxCount() {
    return 1;
  }
  
  public int gethalf_extentsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents");
  }
  
  public boolean hashalf_extents() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents");
  }
  
  public float3 newhalf_extents() {
    return new float3();
  }
  
  public float3 gethalf_extentsAt(int paramInt) throws Exception {
    return new float3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents", paramInt)));
  }
  
  public Node getStartinghalf_extentsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents");
  }
  
  public Node getAdvancedhalf_extentsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents", paramNode);
  }
  
  public float3 gethalf_extentsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3(getDomNodeValue(paramNode));
  }
  
  public float3 gethalf_extents() throws Exception {
    return gethalf_extentsAt(0);
  }
  
  public void removehalf_extentsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents", paramInt);
  }
  
  public void removehalf_extents() {
    removehalf_extentsAt(0);
  }
  
  public Node addhalf_extents(float3 paramfloat3) {
    return paramfloat3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents", paramfloat3.toString());
  }
  
  public Node addhalf_extents(String paramString) throws Exception {
    return addhalf_extents(new float3(paramString));
  }
  
  public void inserthalf_extentsAt(float3 paramfloat3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents", paramInt, paramfloat3.toString());
  }
  
  public void inserthalf_extentsAt(String paramString, int paramInt) throws Exception {
    inserthalf_extentsAt(new float3(paramString), paramInt);
  }
  
  public void replacehalf_extentsAt(float3 paramfloat3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "half_extents", paramInt, paramfloat3.toString());
  }
  
  public void replacehalf_extentsAt(String paramString, int paramInt) throws Exception {
    replacehalf_extentsAt(new float3(paramString), paramInt);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\boxType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */