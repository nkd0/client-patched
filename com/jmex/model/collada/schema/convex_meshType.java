package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class convex_meshType extends Node {
  public convex_meshType(convex_meshType paramconvex_meshType) {
    super(paramconvex_meshType);
  }
  
  public convex_meshType(Node paramNode) {
    super(paramNode);
  }
  
  public convex_meshType(Document paramDocument) {
    super(paramDocument);
  }
  
  public convex_meshType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "convex_hull_of"); node != null; node = getDomNextChild(0, null, "convex_hull_of", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", node)) {
      internalAdjustPrefix(node, true);
      (new sourceType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vertices"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vertices", node)) {
      internalAdjustPrefix(node, true);
      (new verticesType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lines"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lines", node)) {
      internalAdjustPrefix(node, true);
      (new linesType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linestrips"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linestrips", node)) {
      internalAdjustPrefix(node, true);
      (new linestripsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygons"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygons", node)) {
      internalAdjustPrefix(node, true);
      (new polygonsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polylist"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polylist", node)) {
      internalAdjustPrefix(node, true);
      (new polylistType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "triangles"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "triangles", node)) {
      internalAdjustPrefix(node, true);
      (new trianglesType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "trifans"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "trifans", node)) {
      internalAdjustPrefix(node, true);
      (new trifansType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tristrips"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tristrips", node)) {
      internalAdjustPrefix(node, true);
      (new tristripsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "convex_mesh");
  }
  
  public static int getconvex_hull_ofMinCount() {
    return 0;
  }
  
  public static int getconvex_hull_ofMaxCount() {
    return 1;
  }
  
  public int getconvex_hull_ofCount() {
    return getDomChildCount(0, null, "convex_hull_of");
  }
  
  public boolean hasconvex_hull_of() {
    return hasDomChild(0, null, "convex_hull_of");
  }
  
  public SchemaString newconvex_hull_of() {
    return new SchemaString();
  }
  
  public SchemaString getconvex_hull_ofAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(0, null, "convex_hull_of", paramInt)));
  }
  
  public Node getStartingconvex_hull_ofCursor() throws Exception {
    return getDomFirstChild(0, null, "convex_hull_of");
  }
  
  public Node getAdvancedconvex_hull_ofCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "convex_hull_of", paramNode);
  }
  
  public SchemaString getconvex_hull_ofValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getconvex_hull_of() throws Exception {
    return getconvex_hull_ofAt(0);
  }
  
  public void removeconvex_hull_ofAt(int paramInt) {
    removeDomChildAt(0, null, "convex_hull_of", paramInt);
  }
  
  public void removeconvex_hull_of() {
    removeconvex_hull_ofAt(0);
  }
  
  public Node addconvex_hull_of(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(0, null, "convex_hull_of", paramSchemaString.toString());
  }
  
  public Node addconvex_hull_of(String paramString) throws Exception {
    return addconvex_hull_of(new SchemaString(paramString));
  }
  
  public void insertconvex_hull_ofAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(0, null, "convex_hull_of", paramInt, paramSchemaString.toString());
  }
  
  public void insertconvex_hull_ofAt(String paramString, int paramInt) throws Exception {
    insertconvex_hull_ofAt(new SchemaString(paramString), paramInt);
  }
  
  public void replaceconvex_hull_ofAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(0, null, "convex_hull_of", paramInt, paramSchemaString.toString());
  }
  
  public void replaceconvex_hull_ofAt(String paramString, int paramInt) throws Exception {
    replaceconvex_hull_ofAt(new SchemaString(paramString), paramInt);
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
  
  public static int getverticesMinCount() {
    return 1;
  }
  
  public static int getverticesMaxCount() {
    return 1;
  }
  
  public int getverticesCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "vertices");
  }
  
  public boolean hasvertices() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vertices");
  }
  
  public verticesType newvertices() {
    return new verticesType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "vertices"));
  }
  
  public verticesType getverticesAt(int paramInt) throws Exception {
    return new verticesType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "vertices", paramInt));
  }
  
  public Node getStartingverticesCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vertices");
  }
  
  public Node getAdvancedverticesCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vertices", paramNode);
  }
  
  public verticesType getverticesValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new verticesType(paramNode);
  }
  
  public verticesType getvertices() throws Exception {
    return getverticesAt(0);
  }
  
  public void removeverticesAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "vertices", paramInt);
  }
  
  public void removevertices() {
    removeverticesAt(0);
  }
  
  public Node addvertices(verticesType paramverticesType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "vertices", paramverticesType);
  }
  
  public void insertverticesAt(verticesType paramverticesType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "vertices", paramInt, paramverticesType);
  }
  
  public void replaceverticesAt(verticesType paramverticesType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "vertices", paramInt, paramverticesType);
  }
  
  public static int getlinesMinCount() {
    return 1;
  }
  
  public static int getlinesMaxCount() {
    return 1;
  }
  
  public int getlinesCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "lines");
  }
  
  public boolean haslines() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lines");
  }
  
  public linesType newlines() {
    return new linesType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "lines"));
  }
  
  public linesType getlinesAt(int paramInt) throws Exception {
    return new linesType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "lines", paramInt));
  }
  
  public Node getStartinglinesCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lines");
  }
  
  public Node getAdvancedlinesCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lines", paramNode);
  }
  
  public linesType getlinesValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new linesType(paramNode);
  }
  
  public linesType getlines() throws Exception {
    return getlinesAt(0);
  }
  
  public void removelinesAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "lines", paramInt);
  }
  
  public void removelines() {
    removelinesAt(0);
  }
  
  public Node addlines(linesType paramlinesType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "lines", paramlinesType);
  }
  
  public void insertlinesAt(linesType paramlinesType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "lines", paramInt, paramlinesType);
  }
  
  public void replacelinesAt(linesType paramlinesType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "lines", paramInt, paramlinesType);
  }
  
  public static int getlinestripsMinCount() {
    return 1;
  }
  
  public static int getlinestripsMaxCount() {
    return 1;
  }
  
  public int getlinestripsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "linestrips");
  }
  
  public boolean haslinestrips() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linestrips");
  }
  
  public linestripsType newlinestrips() {
    return new linestripsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "linestrips"));
  }
  
  public linestripsType getlinestripsAt(int paramInt) throws Exception {
    return new linestripsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "linestrips", paramInt));
  }
  
  public Node getStartinglinestripsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linestrips");
  }
  
  public Node getAdvancedlinestripsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linestrips", paramNode);
  }
  
  public linestripsType getlinestripsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new linestripsType(paramNode);
  }
  
  public linestripsType getlinestrips() throws Exception {
    return getlinestripsAt(0);
  }
  
  public void removelinestripsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "linestrips", paramInt);
  }
  
  public void removelinestrips() {
    removelinestripsAt(0);
  }
  
  public Node addlinestrips(linestripsType paramlinestripsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "linestrips", paramlinestripsType);
  }
  
  public void insertlinestripsAt(linestripsType paramlinestripsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "linestrips", paramInt, paramlinestripsType);
  }
  
  public void replacelinestripsAt(linestripsType paramlinestripsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "linestrips", paramInt, paramlinestripsType);
  }
  
  public static int getpolygonsMinCount() {
    return 1;
  }
  
  public static int getpolygonsMaxCount() {
    return 1;
  }
  
  public int getpolygonsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "polygons");
  }
  
  public boolean haspolygons() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygons");
  }
  
  public polygonsType newpolygons() {
    return new polygonsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polygons"));
  }
  
  public polygonsType getpolygonsAt(int paramInt) throws Exception {
    return new polygonsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygons", paramInt));
  }
  
  public Node getStartingpolygonsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygons");
  }
  
  public Node getAdvancedpolygonsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygons", paramNode);
  }
  
  public polygonsType getpolygonsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polygonsType(paramNode);
  }
  
  public polygonsType getpolygons() throws Exception {
    return getpolygonsAt(0);
  }
  
  public void removepolygonsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygons", paramInt);
  }
  
  public void removepolygons() {
    removepolygonsAt(0);
  }
  
  public Node addpolygons(polygonsType parampolygonsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polygons", parampolygonsType);
  }
  
  public void insertpolygonsAt(polygonsType parampolygonsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygons", paramInt, parampolygonsType);
  }
  
  public void replacepolygonsAt(polygonsType parampolygonsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygons", paramInt, parampolygonsType);
  }
  
  public static int getpolylistMinCount() {
    return 1;
  }
  
  public static int getpolylistMaxCount() {
    return 1;
  }
  
  public int getpolylistCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "polylist");
  }
  
  public boolean haspolylist() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polylist");
  }
  
  public polylistType newpolylist() {
    return new polylistType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polylist"));
  }
  
  public polylistType getpolylistAt(int paramInt) throws Exception {
    return new polylistType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polylist", paramInt));
  }
  
  public Node getStartingpolylistCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polylist");
  }
  
  public Node getAdvancedpolylistCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polylist", paramNode);
  }
  
  public polylistType getpolylistValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polylistType(paramNode);
  }
  
  public polylistType getpolylist() throws Exception {
    return getpolylistAt(0);
  }
  
  public void removepolylistAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polylist", paramInt);
  }
  
  public void removepolylist() {
    removepolylistAt(0);
  }
  
  public Node addpolylist(polylistType parampolylistType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polylist", parampolylistType);
  }
  
  public void insertpolylistAt(polylistType parampolylistType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polylist", paramInt, parampolylistType);
  }
  
  public void replacepolylistAt(polylistType parampolylistType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polylist", paramInt, parampolylistType);
  }
  
  public static int gettrianglesMinCount() {
    return 1;
  }
  
  public static int gettrianglesMaxCount() {
    return 1;
  }
  
  public int gettrianglesCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "triangles");
  }
  
  public boolean hastriangles() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "triangles");
  }
  
  public trianglesType newtriangles() {
    return new trianglesType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "triangles"));
  }
  
  public trianglesType gettrianglesAt(int paramInt) throws Exception {
    return new trianglesType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "triangles", paramInt));
  }
  
  public Node getStartingtrianglesCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "triangles");
  }
  
  public Node getAdvancedtrianglesCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "triangles", paramNode);
  }
  
  public trianglesType gettrianglesValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new trianglesType(paramNode);
  }
  
  public trianglesType gettriangles() throws Exception {
    return gettrianglesAt(0);
  }
  
  public void removetrianglesAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "triangles", paramInt);
  }
  
  public void removetriangles() {
    removetrianglesAt(0);
  }
  
  public Node addtriangles(trianglesType paramtrianglesType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "triangles", paramtrianglesType);
  }
  
  public void inserttrianglesAt(trianglesType paramtrianglesType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "triangles", paramInt, paramtrianglesType);
  }
  
  public void replacetrianglesAt(trianglesType paramtrianglesType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "triangles", paramInt, paramtrianglesType);
  }
  
  public static int gettrifansMinCount() {
    return 1;
  }
  
  public static int gettrifansMaxCount() {
    return 1;
  }
  
  public int gettrifansCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "trifans");
  }
  
  public boolean hastrifans() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "trifans");
  }
  
  public trifansType newtrifans() {
    return new trifansType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "trifans"));
  }
  
  public trifansType gettrifansAt(int paramInt) throws Exception {
    return new trifansType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "trifans", paramInt));
  }
  
  public Node getStartingtrifansCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "trifans");
  }
  
  public Node getAdvancedtrifansCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "trifans", paramNode);
  }
  
  public trifansType gettrifansValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new trifansType(paramNode);
  }
  
  public trifansType gettrifans() throws Exception {
    return gettrifansAt(0);
  }
  
  public void removetrifansAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "trifans", paramInt);
  }
  
  public void removetrifans() {
    removetrifansAt(0);
  }
  
  public Node addtrifans(trifansType paramtrifansType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "trifans", paramtrifansType);
  }
  
  public void inserttrifansAt(trifansType paramtrifansType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "trifans", paramInt, paramtrifansType);
  }
  
  public void replacetrifansAt(trifansType paramtrifansType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "trifans", paramInt, paramtrifansType);
  }
  
  public static int gettristripsMinCount() {
    return 1;
  }
  
  public static int gettristripsMaxCount() {
    return 1;
  }
  
  public int gettristripsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "tristrips");
  }
  
  public boolean hastristrips() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tristrips");
  }
  
  public tristripsType newtristrips() {
    return new tristripsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "tristrips"));
  }
  
  public tristripsType gettristripsAt(int paramInt) throws Exception {
    return new tristripsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "tristrips", paramInt));
  }
  
  public Node getStartingtristripsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tristrips");
  }
  
  public Node getAdvancedtristripsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tristrips", paramNode);
  }
  
  public tristripsType gettristripsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new tristripsType(paramNode);
  }
  
  public tristripsType gettristrips() throws Exception {
    return gettristripsAt(0);
  }
  
  public void removetristripsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "tristrips", paramInt);
  }
  
  public void removetristrips() {
    removetristripsAt(0);
  }
  
  public Node addtristrips(tristripsType paramtristripsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "tristrips", paramtristripsType);
  }
  
  public void inserttristripsAt(tristripsType paramtristripsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "tristrips", paramInt, paramtristripsType);
  }
  
  public void replacetristripsAt(tristripsType paramtristripsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "tristrips", paramInt, paramtristripsType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\convex_meshType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */