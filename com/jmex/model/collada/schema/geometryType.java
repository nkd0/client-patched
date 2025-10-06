package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class geometryType extends Node {
  public geometryType(geometryType paramgeometryType) {
    super(paramgeometryType);
  }
  
  public geometryType(Node paramNode) {
    super(paramNode);
  }
  
  public geometryType(Document paramDocument) {
    super(paramDocument);
  }
  
  public geometryType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", node)) {
      internalAdjustPrefix(node, true);
      (new assetType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "convex_mesh"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "convex_mesh", node)) {
      internalAdjustPrefix(node, true);
      (new convex_meshType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mesh"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mesh", node)) {
      internalAdjustPrefix(node, true);
      (new meshType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spline"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spline", node)) {
      internalAdjustPrefix(node, true);
      (new splineType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "geometry");
  }
  
  public static int getidMinCount() {
    return 0;
  }
  
  public static int getidMaxCount() {
    return 1;
  }
  
  public int getidCount() {
    return getDomChildCount(0, null, "id");
  }
  
  public boolean hasid() {
    return hasDomChild(0, null, "id");
  }
  
  public SchemaID newid() {
    return new SchemaID();
  }
  
  public SchemaID getidAt(int paramInt) throws Exception {
    return new SchemaID(getDomNodeValue(getDomChildAt(0, null, "id", paramInt)));
  }
  
  public Node getStartingidCursor() throws Exception {
    return getDomFirstChild(0, null, "id");
  }
  
  public Node getAdvancedidCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "id", paramNode);
  }
  
  public SchemaID getidValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaID(getDomNodeValue(paramNode));
  }
  
  public SchemaID getid() throws Exception {
    return getidAt(0);
  }
  
  public void removeidAt(int paramInt) {
    removeDomChildAt(0, null, "id", paramInt);
  }
  
  public void removeid() {
    removeidAt(0);
  }
  
  public Node addid(SchemaID paramSchemaID) {
    return paramSchemaID.isNull() ? null : appendDomChild(0, null, "id", paramSchemaID.toString());
  }
  
  public Node addid(String paramString) throws Exception {
    return addid(new SchemaID(paramString));
  }
  
  public void insertidAt(SchemaID paramSchemaID, int paramInt) {
    insertDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void insertidAt(String paramString, int paramInt) throws Exception {
    insertidAt(new SchemaID(paramString), paramInt);
  }
  
  public void replaceidAt(SchemaID paramSchemaID, int paramInt) {
    replaceDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void replaceidAt(String paramString, int paramInt) throws Exception {
    replaceidAt(new SchemaID(paramString), paramInt);
  }
  
  public static int getnameMinCount() {
    return 0;
  }
  
  public static int getnameMaxCount() {
    return 1;
  }
  
  public int getnameCount() {
    return getDomChildCount(0, null, "name");
  }
  
  public boolean hasname() {
    return hasDomChild(0, null, "name");
  }
  
  public SchemaNCName newname() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getnameAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "name", paramInt)));
  }
  
  public Node getStartingnameCursor() throws Exception {
    return getDomFirstChild(0, null, "name");
  }
  
  public Node getAdvancednameCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "name", paramNode);
  }
  
  public SchemaNCName getnameValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getname() throws Exception {
    return getnameAt(0);
  }
  
  public void removenameAt(int paramInt) {
    removeDomChildAt(0, null, "name", paramInt);
  }
  
  public void removename() {
    removenameAt(0);
  }
  
  public Node addname(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "name", paramSchemaNCName.toString());
  }
  
  public Node addname(String paramString) throws Exception {
    return addname(new SchemaNCName(paramString));
  }
  
  public void insertnameAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "name", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertnameAt(String paramString, int paramInt) throws Exception {
    insertnameAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacenameAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "name", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacenameAt(String paramString, int paramInt) throws Exception {
    replacenameAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getassetMinCount() {
    return 0;
  }
  
  public static int getassetMaxCount() {
    return 1;
  }
  
  public int getassetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public boolean hasasset() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public assetType newasset() {
    return new assetType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "asset"));
  }
  
  public assetType getassetAt(int paramInt) throws Exception {
    return new assetType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt));
  }
  
  public Node getStartingassetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public Node getAdvancedassetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramNode);
  }
  
  public assetType getassetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new assetType(paramNode);
  }
  
  public assetType getasset() throws Exception {
    return getassetAt(0);
  }
  
  public void removeassetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt);
  }
  
  public void removeasset() {
    removeassetAt(0);
  }
  
  public Node addasset(assetType paramassetType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "asset", paramassetType);
  }
  
  public void insertassetAt(assetType paramassetType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt, paramassetType);
  }
  
  public void replaceassetAt(assetType paramassetType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt, paramassetType);
  }
  
  public static int getconvex_meshMinCount() {
    return 1;
  }
  
  public static int getconvex_meshMaxCount() {
    return 1;
  }
  
  public int getconvex_meshCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "convex_mesh");
  }
  
  public boolean hasconvex_mesh() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "convex_mesh");
  }
  
  public convex_meshType newconvex_mesh() {
    return new convex_meshType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "convex_mesh"));
  }
  
  public convex_meshType getconvex_meshAt(int paramInt) throws Exception {
    return new convex_meshType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "convex_mesh", paramInt));
  }
  
  public Node getStartingconvex_meshCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "convex_mesh");
  }
  
  public Node getAdvancedconvex_meshCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "convex_mesh", paramNode);
  }
  
  public convex_meshType getconvex_meshValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new convex_meshType(paramNode);
  }
  
  public convex_meshType getconvex_mesh() throws Exception {
    return getconvex_meshAt(0);
  }
  
  public void removeconvex_meshAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "convex_mesh", paramInt);
  }
  
  public void removeconvex_mesh() {
    removeconvex_meshAt(0);
  }
  
  public Node addconvex_mesh(convex_meshType paramconvex_meshType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "convex_mesh", paramconvex_meshType);
  }
  
  public void insertconvex_meshAt(convex_meshType paramconvex_meshType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "convex_mesh", paramInt, paramconvex_meshType);
  }
  
  public void replaceconvex_meshAt(convex_meshType paramconvex_meshType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "convex_mesh", paramInt, paramconvex_meshType);
  }
  
  public static int getmeshMinCount() {
    return 1;
  }
  
  public static int getmeshMaxCount() {
    return 1;
  }
  
  public int getmeshCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "mesh");
  }
  
  public boolean hasmesh() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mesh");
  }
  
  public meshType newmesh() {
    return new meshType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "mesh"));
  }
  
  public meshType getmeshAt(int paramInt) throws Exception {
    return new meshType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mesh", paramInt));
  }
  
  public Node getStartingmeshCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mesh");
  }
  
  public Node getAdvancedmeshCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mesh", paramNode);
  }
  
  public meshType getmeshValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new meshType(paramNode);
  }
  
  public meshType getmesh() throws Exception {
    return getmeshAt(0);
  }
  
  public void removemeshAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mesh", paramInt);
  }
  
  public void removemesh() {
    removemeshAt(0);
  }
  
  public Node addmesh(meshType parammeshType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "mesh", parammeshType);
  }
  
  public void insertmeshAt(meshType parammeshType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mesh", paramInt, parammeshType);
  }
  
  public void replacemeshAt(meshType parammeshType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mesh", paramInt, parammeshType);
  }
  
  public static int getsplineMinCount() {
    return 1;
  }
  
  public static int getsplineMaxCount() {
    return 1;
  }
  
  public int getsplineCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "spline");
  }
  
  public boolean hasspline() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spline");
  }
  
  public splineType newspline() {
    return new splineType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "spline"));
  }
  
  public splineType getsplineAt(int paramInt) throws Exception {
    return new splineType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "spline", paramInt));
  }
  
  public Node getStartingsplineCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spline");
  }
  
  public Node getAdvancedsplineCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spline", paramNode);
  }
  
  public splineType getsplineValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new splineType(paramNode);
  }
  
  public splineType getspline() throws Exception {
    return getsplineAt(0);
  }
  
  public void removesplineAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "spline", paramInt);
  }
  
  public void removespline() {
    removesplineAt(0);
  }
  
  public Node addspline(splineType paramsplineType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "spline", paramsplineType);
  }
  
  public void insertsplineAt(splineType paramsplineType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "spline", paramInt, paramsplineType);
  }
  
  public void replacesplineAt(splineType paramsplineType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "spline", paramInt, paramsplineType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\geometryType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */