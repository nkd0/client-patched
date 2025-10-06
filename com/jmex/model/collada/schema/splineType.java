package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class splineType extends Node {
  public splineType(splineType paramsplineType) {
    super(paramsplineType);
  }
  
  public splineType(Node paramNode) {
    super(paramNode);
  }
  
  public splineType(Document paramDocument) {
    super(paramDocument);
  }
  
  public splineType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "closed"); node != null; node = getDomNextChild(0, null, "closed", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", node)) {
      internalAdjustPrefix(node, true);
      (new sourceType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "control_vertices"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "control_vertices", node)) {
      internalAdjustPrefix(node, true);
      (new control_verticesType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "spline");
  }
  
  public static int getclosedMinCount() {
    return 0;
  }
  
  public static int getclosedMaxCount() {
    return 1;
  }
  
  public int getclosedCount() {
    return getDomChildCount(0, null, "closed");
  }
  
  public boolean hasclosed() {
    return hasDomChild(0, null, "closed");
  }
  
  public bool newclosed() {
    return new bool();
  }
  
  public bool getclosedAt(int paramInt) throws Exception {
    return new bool(getDomNodeValue(getDomChildAt(0, null, "closed", paramInt)));
  }
  
  public Node getStartingclosedCursor() throws Exception {
    return getDomFirstChild(0, null, "closed");
  }
  
  public Node getAdvancedclosedCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "closed", paramNode);
  }
  
  public bool getclosedValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bool(getDomNodeValue(paramNode));
  }
  
  public bool getclosed() throws Exception {
    return getclosedAt(0);
  }
  
  public void removeclosedAt(int paramInt) {
    removeDomChildAt(0, null, "closed", paramInt);
  }
  
  public void removeclosed() {
    removeclosedAt(0);
  }
  
  public Node addclosed(bool parambool) {
    return parambool.isNull() ? null : appendDomChild(0, null, "closed", parambool.toString());
  }
  
  public Node addclosed(String paramString) throws Exception {
    return addclosed(new bool(paramString));
  }
  
  public void insertclosedAt(bool parambool, int paramInt) {
    insertDomChildAt(0, null, "closed", paramInt, parambool.toString());
  }
  
  public void insertclosedAt(String paramString, int paramInt) throws Exception {
    insertclosedAt(new bool(paramString), paramInt);
  }
  
  public void replaceclosedAt(bool parambool, int paramInt) {
    replaceDomChildAt(0, null, "closed", paramInt, parambool.toString());
  }
  
  public void replaceclosedAt(String paramString, int paramInt) throws Exception {
    replaceclosedAt(new bool(paramString), paramInt);
  }
  
  public static int getsourceMinCount() {
    return 1;
  }
  
  public static int getsourceMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getsourceCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public boolean hassource() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public sourceType newsource() {
    return new sourceType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "source"));
  }
  
  public sourceType getsourceAt(int paramInt) throws Exception {
    return new sourceType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt));
  }
  
  public Node getStartingsourceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public Node getAdvancedsourceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramNode);
  }
  
  public sourceType getsourceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sourceType(paramNode);
  }
  
  public sourceType getsource() throws Exception {
    return getsourceAt(0);
  }
  
  public void removesourceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt);
  }
  
  public void removesource() {
    while (hassource())
      removesourceAt(0); 
  }
  
  public Node addsource(sourceType paramsourceType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "source", paramsourceType);
  }
  
  public void insertsourceAt(sourceType paramsourceType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "source", paramInt, paramsourceType);
  }
  
  public void replacesourceAt(sourceType paramsourceType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "source", paramInt, paramsourceType);
  }
  
  public static int getcontrol_verticesMinCount() {
    return 1;
  }
  
  public static int getcontrol_verticesMaxCount() {
    return 1;
  }
  
  public int getcontrol_verticesCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "control_vertices");
  }
  
  public boolean hascontrol_vertices() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "control_vertices");
  }
  
  public control_verticesType newcontrol_vertices() {
    return new control_verticesType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "control_vertices"));
  }
  
  public control_verticesType getcontrol_verticesAt(int paramInt) throws Exception {
    return new control_verticesType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "control_vertices", paramInt));
  }
  
  public Node getStartingcontrol_verticesCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "control_vertices");
  }
  
  public Node getAdvancedcontrol_verticesCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "control_vertices", paramNode);
  }
  
  public control_verticesType getcontrol_verticesValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new control_verticesType(paramNode);
  }
  
  public control_verticesType getcontrol_vertices() throws Exception {
    return getcontrol_verticesAt(0);
  }
  
  public void removecontrol_verticesAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "control_vertices", paramInt);
  }
  
  public void removecontrol_vertices() {
    removecontrol_verticesAt(0);
  }
  
  public Node addcontrol_vertices(control_verticesType paramcontrol_verticesType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "control_vertices", paramcontrol_verticesType);
  }
  
  public void insertcontrol_verticesAt(control_verticesType paramcontrol_verticesType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "control_vertices", paramInt, paramcontrol_verticesType);
  }
  
  public void replacecontrol_verticesAt(control_verticesType paramcontrol_verticesType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "control_vertices", paramInt, paramcontrol_verticesType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\splineType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */