package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class technique_commonType8 extends Node {
  public technique_commonType8(technique_commonType8 paramtechnique_commonType8) {
    super(paramtechnique_commonType8);
  }
  
  public technique_commonType8(Node paramNode) {
    super(paramNode);
  }
  
  public technique_commonType8(Document paramDocument) {
    super(paramDocument);
  }
  
  public technique_commonType8(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enabled"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enabled", node)) {
      internalAdjustPrefix(node, true);
      (new enabledType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "interpenetrate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "interpenetrate", node)) {
      internalAdjustPrefix(node, true);
      (new interpenetrateType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "limits"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "limits", node)) {
      internalAdjustPrefix(node, true);
      (new limitsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spring"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spring", node)) {
      internalAdjustPrefix(node, true);
      (new springType2(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique_common");
  }
  
  public static int getenabledMinCount() {
    return 0;
  }
  
  public static int getenabledMaxCount() {
    return 1;
  }
  
  public int getenabledCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "enabled");
  }
  
  public boolean hasenabled() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enabled");
  }
  
  public enabledType newenabled() {
    return new enabledType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "enabled"));
  }
  
  public enabledType getenabledAt(int paramInt) throws Exception {
    return new enabledType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "enabled", paramInt));
  }
  
  public Node getStartingenabledCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enabled");
  }
  
  public Node getAdvancedenabledCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enabled", paramNode);
  }
  
  public enabledType getenabledValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new enabledType(paramNode);
  }
  
  public enabledType getenabled() throws Exception {
    return getenabledAt(0);
  }
  
  public void removeenabledAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "enabled", paramInt);
  }
  
  public void removeenabled() {
    removeenabledAt(0);
  }
  
  public Node addenabled(enabledType paramenabledType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "enabled", paramenabledType);
  }
  
  public void insertenabledAt(enabledType paramenabledType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "enabled", paramInt, paramenabledType);
  }
  
  public void replaceenabledAt(enabledType paramenabledType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "enabled", paramInt, paramenabledType);
  }
  
  public static int getinterpenetrateMinCount() {
    return 0;
  }
  
  public static int getinterpenetrateMaxCount() {
    return 1;
  }
  
  public int getinterpenetrateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "interpenetrate");
  }
  
  public boolean hasinterpenetrate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "interpenetrate");
  }
  
  public interpenetrateType newinterpenetrate() {
    return new interpenetrateType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "interpenetrate"));
  }
  
  public interpenetrateType getinterpenetrateAt(int paramInt) throws Exception {
    return new interpenetrateType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "interpenetrate", paramInt));
  }
  
  public Node getStartinginterpenetrateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "interpenetrate");
  }
  
  public Node getAdvancedinterpenetrateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "interpenetrate", paramNode);
  }
  
  public interpenetrateType getinterpenetrateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new interpenetrateType(paramNode);
  }
  
  public interpenetrateType getinterpenetrate() throws Exception {
    return getinterpenetrateAt(0);
  }
  
  public void removeinterpenetrateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "interpenetrate", paramInt);
  }
  
  public void removeinterpenetrate() {
    removeinterpenetrateAt(0);
  }
  
  public Node addinterpenetrate(interpenetrateType paraminterpenetrateType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "interpenetrate", paraminterpenetrateType);
  }
  
  public void insertinterpenetrateAt(interpenetrateType paraminterpenetrateType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "interpenetrate", paramInt, paraminterpenetrateType);
  }
  
  public void replaceinterpenetrateAt(interpenetrateType paraminterpenetrateType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "interpenetrate", paramInt, paraminterpenetrateType);
  }
  
  public static int getlimitsMinCount() {
    return 0;
  }
  
  public static int getlimitsMaxCount() {
    return 1;
  }
  
  public int getlimitsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "limits");
  }
  
  public boolean haslimits() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "limits");
  }
  
  public limitsType newlimits() {
    return new limitsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "limits"));
  }
  
  public limitsType getlimitsAt(int paramInt) throws Exception {
    return new limitsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "limits", paramInt));
  }
  
  public Node getStartinglimitsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "limits");
  }
  
  public Node getAdvancedlimitsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "limits", paramNode);
  }
  
  public limitsType getlimitsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new limitsType(paramNode);
  }
  
  public limitsType getlimits() throws Exception {
    return getlimitsAt(0);
  }
  
  public void removelimitsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "limits", paramInt);
  }
  
  public void removelimits() {
    removelimitsAt(0);
  }
  
  public Node addlimits(limitsType paramlimitsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "limits", paramlimitsType);
  }
  
  public void insertlimitsAt(limitsType paramlimitsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "limits", paramInt, paramlimitsType);
  }
  
  public void replacelimitsAt(limitsType paramlimitsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "limits", paramInt, paramlimitsType);
  }
  
  public static int getspringMinCount() {
    return 0;
  }
  
  public static int getspringMaxCount() {
    return 1;
  }
  
  public int getspringCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "spring");
  }
  
  public boolean hasspring() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spring");
  }
  
  public springType2 newspring() {
    return new springType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "spring"));
  }
  
  public springType2 getspringAt(int paramInt) throws Exception {
    return new springType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "spring", paramInt));
  }
  
  public Node getStartingspringCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spring");
  }
  
  public Node getAdvancedspringCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "spring", paramNode);
  }
  
  public springType2 getspringValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new springType2(paramNode);
  }
  
  public springType2 getspring() throws Exception {
    return getspringAt(0);
  }
  
  public void removespringAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "spring", paramInt);
  }
  
  public void removespring() {
    removespringAt(0);
  }
  
  public Node addspring(springType2 paramspringType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "spring", paramspringType2);
  }
  
  public void insertspringAt(springType2 paramspringType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "spring", paramInt, paramspringType2);
  }
  
  public void replacespringAt(springType2 paramspringType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "spring", paramInt, paramspringType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\technique_commonType8.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */