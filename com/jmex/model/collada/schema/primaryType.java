package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaIDRef;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class primaryType extends Node {
  public primaryType(primaryType paramprimaryType) {
    super(paramprimaryType);
  }
  
  public primaryType(Node paramNode) {
    super(paramNode);
  }
  
  public primaryType(Document paramDocument) {
    super(paramDocument);
  }
  
  public primaryType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "ref"); node != null; node = getDomNextChild(0, null, "ref", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "order"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "order", node))
      internalAdjustPrefix(node, true); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "primary");
  }
  
  public static int getrefMinCount() {
    return 1;
  }
  
  public static int getrefMaxCount() {
    return 1;
  }
  
  public int getrefCount() {
    return getDomChildCount(0, null, "ref");
  }
  
  public boolean hasref() {
    return hasDomChild(0, null, "ref");
  }
  
  public SchemaIDRef newref() {
    return new SchemaIDRef();
  }
  
  public SchemaIDRef getrefAt(int paramInt) throws Exception {
    return new SchemaIDRef(getDomNodeValue(getDomChildAt(0, null, "ref", paramInt)));
  }
  
  public Node getStartingrefCursor() throws Exception {
    return getDomFirstChild(0, null, "ref");
  }
  
  public Node getAdvancedrefCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "ref", paramNode);
  }
  
  public SchemaIDRef getrefValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaIDRef(getDomNodeValue(paramNode));
  }
  
  public SchemaIDRef getref() throws Exception {
    return getrefAt(0);
  }
  
  public void removerefAt(int paramInt) {
    removeDomChildAt(0, null, "ref", paramInt);
  }
  
  public void removeref() {
    removerefAt(0);
  }
  
  public Node addref(SchemaIDRef paramSchemaIDRef) {
    return paramSchemaIDRef.isNull() ? null : appendDomChild(0, null, "ref", paramSchemaIDRef.toString());
  }
  
  public Node addref(String paramString) throws Exception {
    return addref(new SchemaIDRef(paramString));
  }
  
  public void insertrefAt(SchemaIDRef paramSchemaIDRef, int paramInt) {
    insertDomChildAt(0, null, "ref", paramInt, paramSchemaIDRef.toString());
  }
  
  public void insertrefAt(String paramString, int paramInt) throws Exception {
    insertrefAt(new SchemaIDRef(paramString), paramInt);
  }
  
  public void replacerefAt(SchemaIDRef paramSchemaIDRef, int paramInt) {
    replaceDomChildAt(0, null, "ref", paramInt, paramSchemaIDRef.toString());
  }
  
  public void replacerefAt(String paramString, int paramInt) throws Exception {
    replacerefAt(new SchemaIDRef(paramString), paramInt);
  }
  
  public static int getorderMinCount() {
    return 6;
  }
  
  public static int getorderMaxCount() {
    return 6;
  }
  
  public int getorderCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "order");
  }
  
  public boolean hasorder() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "order");
  }
  
  public fx_surface_face_enum neworder() {
    return new fx_surface_face_enum();
  }
  
  public fx_surface_face_enum getorderAt(int paramInt) throws Exception {
    return new fx_surface_face_enum(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "order", paramInt)));
  }
  
  public Node getStartingorderCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "order");
  }
  
  public Node getAdvancedorderCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "order", paramNode);
  }
  
  public fx_surface_face_enum getorderValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_face_enum(getDomNodeValue(paramNode));
  }
  
  public fx_surface_face_enum getorder() throws Exception {
    return getorderAt(0);
  }
  
  public void removeorderAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "order", paramInt);
  }
  
  public void removeorder() {
    while (hasorder())
      removeorderAt(0); 
  }
  
  public Node addorder(fx_surface_face_enum paramfx_surface_face_enum) {
    return paramfx_surface_face_enum.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "order", paramfx_surface_face_enum.toString());
  }
  
  public Node addorder(String paramString) throws Exception {
    return addorder(new fx_surface_face_enum(paramString));
  }
  
  public void insertorderAt(fx_surface_face_enum paramfx_surface_face_enum, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "order", paramInt, paramfx_surface_face_enum.toString());
  }
  
  public void insertorderAt(String paramString, int paramInt) throws Exception {
    insertorderAt(new fx_surface_face_enum(paramString), paramInt);
  }
  
  public void replaceorderAt(fx_surface_face_enum paramfx_surface_face_enum, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "order", paramInt, paramfx_surface_face_enum.toString());
  }
  
  public void replaceorderAt(String paramString, int paramInt) throws Exception {
    replaceorderAt(new fx_surface_face_enum(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\primaryType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */