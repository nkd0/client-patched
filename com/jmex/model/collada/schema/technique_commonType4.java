package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class technique_commonType4 extends Node {
  public technique_commonType4(technique_commonType4 paramtechnique_commonType4) {
    super(paramtechnique_commonType4);
  }
  
  public technique_commonType4(Node paramNode) {
    super(paramNode);
  }
  
  public technique_commonType4(Document paramDocument) {
    super(paramDocument);
  }
  
  public technique_commonType4(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient", node)) {
      internalAdjustPrefix(node, true);
      (new ambientType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "directional"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "directional", node)) {
      internalAdjustPrefix(node, true);
      (new directionalType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point", node)) {
      internalAdjustPrefix(node, true);
      (new pointType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spot"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spot", node)) {
      internalAdjustPrefix(node, true);
      (new spotType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique_common");
  }
  
  public static int getambientMinCount() {
    return 1;
  }
  
  public static int getambientMaxCount() {
    return 1;
  }
  
  public int getambientCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient");
  }
  
  public boolean hasambient() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient");
  }
  
  public ambientType newambient() {
    return new ambientType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "ambient"));
  }
  
  public ambientType getambientAt(int paramInt) throws Exception {
    return new ambientType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient", paramInt));
  }
  
  public Node getStartingambientCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient");
  }
  
  public Node getAdvancedambientCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient", paramNode);
  }
  
  public ambientType getambientValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new ambientType(paramNode);
  }
  
  public ambientType getambient() throws Exception {
    return getambientAt(0);
  }
  
  public void removeambientAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient", paramInt);
  }
  
  public void removeambient() {
    removeambientAt(0);
  }
  
  public Node addambient(ambientType paramambientType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "ambient", paramambientType);
  }
  
  public void insertambientAt(ambientType paramambientType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ambient", paramInt, paramambientType);
  }
  
  public void replaceambientAt(ambientType paramambientType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ambient", paramInt, paramambientType);
  }
  
  public static int getdirectionalMinCount() {
    return 1;
  }
  
  public static int getdirectionalMaxCount() {
    return 1;
  }
  
  public int getdirectionalCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "directional");
  }
  
  public boolean hasdirectional() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "directional");
  }
  
  public directionalType newdirectional() {
    return new directionalType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "directional"));
  }
  
  public directionalType getdirectionalAt(int paramInt) throws Exception {
    return new directionalType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "directional", paramInt));
  }
  
  public Node getStartingdirectionalCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "directional");
  }
  
  public Node getAdvanceddirectionalCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "directional", paramNode);
  }
  
  public directionalType getdirectionalValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new directionalType(paramNode);
  }
  
  public directionalType getdirectional() throws Exception {
    return getdirectionalAt(0);
  }
  
  public void removedirectionalAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "directional", paramInt);
  }
  
  public void removedirectional() {
    removedirectionalAt(0);
  }
  
  public Node adddirectional(directionalType paramdirectionalType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "directional", paramdirectionalType);
  }
  
  public void insertdirectionalAt(directionalType paramdirectionalType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "directional", paramInt, paramdirectionalType);
  }
  
  public void replacedirectionalAt(directionalType paramdirectionalType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "directional", paramInt, paramdirectionalType);
  }
  
  public static int getpointMinCount() {
    return 1;
  }
  
  public static int getpointMaxCount() {
    return 1;
  }
  
  public int getpointCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "point");
  }
  
  public boolean haspoint() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point");
  }
  
  public pointType newpoint() {
    return new pointType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point"));
  }
  
  public pointType getpointAt(int paramInt) throws Exception {
    return new pointType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point", paramInt));
  }
  
  public Node getStartingpointCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point");
  }
  
  public Node getAdvancedpointCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point", paramNode);
  }
  
  public pointType getpointValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new pointType(paramNode);
  }
  
  public pointType getpoint() throws Exception {
    return getpointAt(0);
  }
  
  public void removepointAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point", paramInt);
  }
  
  public void removepoint() {
    removepointAt(0);
  }
  
  public Node addpoint(pointType parampointType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point", parampointType);
  }
  
  public void insertpointAt(pointType parampointType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point", paramInt, parampointType);
  }
  
  public void replacepointAt(pointType parampointType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point", paramInt, parampointType);
  }
  
  public static int getspotMinCount() {
    return 1;
  }
  
  public static int getspotMaxCount() {
    return 1;
  }
  
  public int getspotCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "spot");
  }
  
  public boolean hasspot() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spot");
  }
  
  public spotType newspot() {
    return new spotType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "spot"));
  }
  
  public spotType getspotAt(int paramInt) throws Exception {
    return new spotType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "spot", paramInt));
  }
  
  public Node getStartingspotCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spot");
  }
  
  public Node getAdvancedspotCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spot", paramNode);
  }
  
  public spotType getspotValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new spotType(paramNode);
  }
  
  public spotType getspot() throws Exception {
    return getspotAt(0);
  }
  
  public void removespotAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "spot", paramInt);
  }
  
  public void removespot() {
    removespotAt(0);
  }
  
  public Node addspot(spotType paramspotType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "spot", paramspotType);
  }
  
  public void insertspotAt(spotType paramspotType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "spot", paramInt, paramspotType);
  }
  
  public void replacespotAt(spotType paramspotType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "spot", paramInt, paramspotType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\technique_commonType4.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */