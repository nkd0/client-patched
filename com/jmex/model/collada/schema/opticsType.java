package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class opticsType extends Node {
  public opticsType(opticsType paramopticsType) {
    super(paramopticsType);
  }
  
  public opticsType(Node paramNode) {
    super(paramNode);
  }
  
  public opticsType(Document paramDocument) {
    super(paramDocument);
  }
  
  public opticsType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", node)) {
      internalAdjustPrefix(node, true);
      (new technique_commonType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", node)) {
      internalAdjustPrefix(node, true);
      (new techniqueType5(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "optics");
  }
  
  public static int gettechnique_commonMinCount() {
    return 1;
  }
  
  public static int gettechnique_commonMaxCount() {
    return 1;
  }
  
  public int gettechnique_commonCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public boolean hastechnique_common() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public technique_commonType2 newtechnique_common() {
    return new technique_commonType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique_common"));
  }
  
  public technique_commonType2 gettechnique_commonAt(int paramInt) throws Exception {
    return new technique_commonType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt));
  }
  
  public Node getStartingtechnique_commonCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public Node getAdvancedtechnique_commonCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramNode);
  }
  
  public technique_commonType2 gettechnique_commonValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new technique_commonType2(paramNode);
  }
  
  public technique_commonType2 gettechnique_common() throws Exception {
    return gettechnique_commonAt(0);
  }
  
  public void removetechnique_commonAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt);
  }
  
  public void removetechnique_common() {
    removetechnique_commonAt(0);
  }
  
  public Node addtechnique_common(technique_commonType2 paramtechnique_commonType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramtechnique_commonType2);
  }
  
  public void inserttechnique_commonAt(technique_commonType2 paramtechnique_commonType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt, paramtechnique_commonType2);
  }
  
  public void replacetechnique_commonAt(technique_commonType2 paramtechnique_commonType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt, paramtechnique_commonType2);
  }
  
  public static int gettechniqueMinCount() {
    return 0;
  }
  
  public static int gettechniqueMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int gettechniqueCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public boolean hastechnique() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public techniqueType5 newtechnique() {
    return new techniqueType5(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique"));
  }
  
  public techniqueType5 gettechniqueAt(int paramInt) throws Exception {
    return new techniqueType5(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt));
  }
  
  public Node getStartingtechniqueCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public Node getAdvancedtechniqueCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramNode);
  }
  
  public techniqueType5 gettechniqueValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new techniqueType5(paramNode);
  }
  
  public techniqueType5 gettechnique() throws Exception {
    return gettechniqueAt(0);
  }
  
  public void removetechniqueAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt);
  }
  
  public void removetechnique() {
    while (hastechnique())
      removetechniqueAt(0); 
  }
  
  public Node addtechnique(techniqueType5 paramtechniqueType5) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique", paramtechniqueType5);
  }
  
  public void inserttechniqueAt(techniqueType5 paramtechniqueType5, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType5);
  }
  
  public void replacetechniqueAt(techniqueType5 paramtechniqueType5, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType5);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\opticsType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */