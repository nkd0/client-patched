package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class skinType extends Node {
  public skinType(skinType paramskinType) {
    super(paramskinType);
  }
  
  public skinType(Node paramNode) {
    super(paramNode);
  }
  
  public skinType(Document paramDocument) {
    super(paramDocument);
  }
  
  public skinType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "source"); node != null; node = getDomNextChild(0, null, "source", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", node)) {
      internalAdjustPrefix(node, true);
      (new sourceType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "joints"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "joints", node)) {
      internalAdjustPrefix(node, true);
      (new jointsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vertex_weights"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vertex_weights", node)) {
      internalAdjustPrefix(node, true);
      (new vertex_weightsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "skin");
  }
  
  public static int getsourceMinCount() {
    return 1;
  }
  
  public static int getsourceMaxCount() {
    return 1;
  }
  
  public int getsourceCount() {
    return getDomChildCount(0, null, "source");
  }
  
  public boolean hassource() {
    return hasDomChild(0, null, "source");
  }
  
  public SchemaString newsource() {
    return new SchemaString();
  }
  
  public SchemaString getsourceAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(0, null, "source", paramInt)));
  }
  
  public Node getStartingsourceCursor() throws Exception {
    return getDomFirstChild(0, null, "source");
  }
  
  public Node getAdvancedsourceCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "source", paramNode);
  }
  
  public SchemaString getsourceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getsource() throws Exception {
    return getsourceAt(0);
  }
  
  public void removesourceAt(int paramInt) {
    removeDomChildAt(0, null, "source", paramInt);
  }
  
  public void removesource() {
    removesourceAt(0);
  }
  
  public Node addsource(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(0, null, "source", paramSchemaString.toString());
  }
  
  public Node addsource(String paramString) throws Exception {
    return addsource(new SchemaString(paramString));
  }
  
  public void insertsourceAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(0, null, "source", paramInt, paramSchemaString.toString());
  }
  
  public void insertsourceAt(String paramString, int paramInt) throws Exception {
    insertsourceAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacesourceAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(0, null, "source", paramInt, paramSchemaString.toString());
  }
  
  public void replacesourceAt(String paramString, int paramInt) throws Exception {
    replacesourceAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getbind_shape_matrixMinCount() {
    return 0;
  }
  
  public static int getbind_shape_matrixMaxCount() {
    return 1;
  }
  
  public int getbind_shape_matrixCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix");
  }
  
  public boolean hasbind_shape_matrix() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix");
  }
  
  public float4x4 newbind_shape_matrix() {
    return new float4x4();
  }
  
  public float4x4 getbind_shape_matrixAt(int paramInt) throws Exception {
    return new float4x4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix", paramInt)));
  }
  
  public Node getStartingbind_shape_matrixCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix");
  }
  
  public Node getAdvancedbind_shape_matrixCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix", paramNode);
  }
  
  public float4x4 getbind_shape_matrixValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4x4(getDomNodeValue(paramNode));
  }
  
  public float4x4 getbind_shape_matrix() throws Exception {
    return getbind_shape_matrixAt(0);
  }
  
  public void removebind_shape_matrixAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix", paramInt);
  }
  
  public void removebind_shape_matrix() {
    removebind_shape_matrixAt(0);
  }
  
  public Node addbind_shape_matrix(float4x4 paramfloat4x4) {
    return paramfloat4x4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix", paramfloat4x4.toString());
  }
  
  public Node addbind_shape_matrix(String paramString) throws Exception {
    return addbind_shape_matrix(new float4x4(paramString));
  }
  
  public void insertbind_shape_matrixAt(float4x4 paramfloat4x4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix", paramInt, paramfloat4x4.toString());
  }
  
  public void insertbind_shape_matrixAt(String paramString, int paramInt) throws Exception {
    insertbind_shape_matrixAt(new float4x4(paramString), paramInt);
  }
  
  public void replacebind_shape_matrixAt(float4x4 paramfloat4x4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_shape_matrix", paramInt, paramfloat4x4.toString());
  }
  
  public void replacebind_shape_matrixAt(String paramString, int paramInt) throws Exception {
    replacebind_shape_matrixAt(new float4x4(paramString), paramInt);
  }
  
  public static int getsource2MinCount() {
    return 3;
  }
  
  public static int getsource2MaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getsource2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public boolean hassource2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public sourceType newsource2() {
    return new sourceType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "source"));
  }
  
  public sourceType getsource2At(int paramInt) throws Exception {
    return new sourceType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt));
  }
  
  public Node getStartingsource2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public Node getAdvancedsource2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramNode);
  }
  
  public sourceType getsource2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sourceType(paramNode);
  }
  
  public sourceType getsource2() throws Exception {
    return getsource2At(0);
  }
  
  public void removesource2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt);
  }
  
  public void removesource2() {
    while (hassource2())
      removesource2At(0); 
  }
  
  public Node addsource2(sourceType paramsourceType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "source", paramsourceType);
  }
  
  public void insertsource2At(sourceType paramsourceType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "source", paramInt, paramsourceType);
  }
  
  public void replacesource2At(sourceType paramsourceType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "source", paramInt, paramsourceType);
  }
  
  public static int getjointsMinCount() {
    return 1;
  }
  
  public static int getjointsMaxCount() {
    return 1;
  }
  
  public int getjointsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "joints");
  }
  
  public boolean hasjoints() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "joints");
  }
  
  public jointsType newjoints() {
    return new jointsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "joints"));
  }
  
  public jointsType getjointsAt(int paramInt) throws Exception {
    return new jointsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "joints", paramInt));
  }
  
  public Node getStartingjointsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "joints");
  }
  
  public Node getAdvancedjointsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "joints", paramNode);
  }
  
  public jointsType getjointsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new jointsType(paramNode);
  }
  
  public jointsType getjoints() throws Exception {
    return getjointsAt(0);
  }
  
  public void removejointsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "joints", paramInt);
  }
  
  public void removejoints() {
    removejointsAt(0);
  }
  
  public Node addjoints(jointsType paramjointsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "joints", paramjointsType);
  }
  
  public void insertjointsAt(jointsType paramjointsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "joints", paramInt, paramjointsType);
  }
  
  public void replacejointsAt(jointsType paramjointsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "joints", paramInt, paramjointsType);
  }
  
  public static int getvertex_weightsMinCount() {
    return 1;
  }
  
  public static int getvertex_weightsMaxCount() {
    return 1;
  }
  
  public int getvertex_weightsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "vertex_weights");
  }
  
  public boolean hasvertex_weights() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vertex_weights");
  }
  
  public vertex_weightsType newvertex_weights() {
    return new vertex_weightsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "vertex_weights"));
  }
  
  public vertex_weightsType getvertex_weightsAt(int paramInt) throws Exception {
    return new vertex_weightsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "vertex_weights", paramInt));
  }
  
  public Node getStartingvertex_weightsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vertex_weights");
  }
  
  public Node getAdvancedvertex_weightsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vertex_weights", paramNode);
  }
  
  public vertex_weightsType getvertex_weightsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new vertex_weightsType(paramNode);
  }
  
  public vertex_weightsType getvertex_weights() throws Exception {
    return getvertex_weightsAt(0);
  }
  
  public void removevertex_weightsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "vertex_weights", paramInt);
  }
  
  public void removevertex_weights() {
    removevertex_weightsAt(0);
  }
  
  public Node addvertex_weights(vertex_weightsType paramvertex_weightsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "vertex_weights", paramvertex_weightsType);
  }
  
  public void insertvertex_weightsAt(vertex_weightsType paramvertex_weightsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "vertex_weights", paramInt, paramvertex_weightsType);
  }
  
  public void replacevertex_weightsAt(vertex_weightsType paramvertex_weightsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "vertex_weights", paramInt, paramvertex_weightsType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\skinType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */