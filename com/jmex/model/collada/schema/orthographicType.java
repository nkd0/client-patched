package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class orthographicType extends Node {
  public orthographicType(orthographicType paramorthographicType) {
    super(paramorthographicType);
  }
  
  public orthographicType(Node paramNode) {
    super(paramNode);
  }
  
  public orthographicType(Document paramDocument) {
    super(paramDocument);
  }
  
  public orthographicType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "xmag"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "xmag", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ymag"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ymag", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "znear"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "znear", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfar"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfar", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "orthographic");
  }
  
  public static int getxmagMinCount() {
    return 1;
  }
  
  public static int getxmagMaxCount() {
    return 1;
  }
  
  public int getxmagCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "xmag");
  }
  
  public boolean hasxmag() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "xmag");
  }
  
  public TargetableFloat newxmag() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "xmag"));
  }
  
  public TargetableFloat getxmagAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "xmag", paramInt));
  }
  
  public Node getStartingxmagCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "xmag");
  }
  
  public Node getAdvancedxmagCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "xmag", paramNode);
  }
  
  public TargetableFloat getxmagValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getxmag() throws Exception {
    return getxmagAt(0);
  }
  
  public void removexmagAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "xmag", paramInt);
  }
  
  public void removexmag() {
    removexmagAt(0);
  }
  
  public Node addxmag(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "xmag", paramTargetableFloat);
  }
  
  public void insertxmagAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "xmag", paramInt, paramTargetableFloat);
  }
  
  public void replacexmagAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "xmag", paramInt, paramTargetableFloat);
  }
  
  public static int getymagMinCount() {
    return 1;
  }
  
  public static int getymagMaxCount() {
    return 1;
  }
  
  public int getymagCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "ymag");
  }
  
  public boolean hasymag() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ymag");
  }
  
  public TargetableFloat newymag() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "ymag"));
  }
  
  public TargetableFloat getymagAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ymag", paramInt));
  }
  
  public Node getStartingymagCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ymag");
  }
  
  public Node getAdvancedymagCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ymag", paramNode);
  }
  
  public TargetableFloat getymagValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getymag() throws Exception {
    return getymagAt(0);
  }
  
  public void removeymagAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ymag", paramInt);
  }
  
  public void removeymag() {
    removeymagAt(0);
  }
  
  public Node addymag(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "ymag", paramTargetableFloat);
  }
  
  public void insertymagAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ymag", paramInt, paramTargetableFloat);
  }
  
  public void replaceymagAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ymag", paramInt, paramTargetableFloat);
  }
  
  public static int getaspect_ratioMinCount() {
    return 1;
  }
  
  public static int getaspect_ratioMaxCount() {
    return 1;
  }
  
  public int getaspect_ratioCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio");
  }
  
  public boolean hasaspect_ratio() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio");
  }
  
  public TargetableFloat newaspect_ratio() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio"));
  }
  
  public TargetableFloat getaspect_ratioAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio", paramInt));
  }
  
  public Node getStartingaspect_ratioCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio");
  }
  
  public Node getAdvancedaspect_ratioCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio", paramNode);
  }
  
  public TargetableFloat getaspect_ratioValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getaspect_ratio() throws Exception {
    return getaspect_ratioAt(0);
  }
  
  public void removeaspect_ratioAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio", paramInt);
  }
  
  public void removeaspect_ratio() {
    removeaspect_ratioAt(0);
  }
  
  public Node addaspect_ratio(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio", paramTargetableFloat);
  }
  
  public void insertaspect_ratioAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio", paramInt, paramTargetableFloat);
  }
  
  public void replaceaspect_ratioAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "aspect_ratio", paramInt, paramTargetableFloat);
  }
  
  public static int getznearMinCount() {
    return 1;
  }
  
  public static int getznearMaxCount() {
    return 1;
  }
  
  public int getznearCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "znear");
  }
  
  public boolean hasznear() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "znear");
  }
  
  public TargetableFloat newznear() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "znear"));
  }
  
  public TargetableFloat getznearAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "znear", paramInt));
  }
  
  public Node getStartingznearCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "znear");
  }
  
  public Node getAdvancedznearCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "znear", paramNode);
  }
  
  public TargetableFloat getznearValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getznear() throws Exception {
    return getznearAt(0);
  }
  
  public void removeznearAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "znear", paramInt);
  }
  
  public void removeznear() {
    removeznearAt(0);
  }
  
  public Node addznear(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "znear", paramTargetableFloat);
  }
  
  public void insertznearAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "znear", paramInt, paramTargetableFloat);
  }
  
  public void replaceznearAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "znear", paramInt, paramTargetableFloat);
  }
  
  public static int getzfarMinCount() {
    return 1;
  }
  
  public static int getzfarMaxCount() {
    return 1;
  }
  
  public int getzfarCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "zfar");
  }
  
  public boolean haszfar() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfar");
  }
  
  public TargetableFloat newzfar() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "zfar"));
  }
  
  public TargetableFloat getzfarAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zfar", paramInt));
  }
  
  public Node getStartingzfarCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfar");
  }
  
  public Node getAdvancedzfarCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "zfar", paramNode);
  }
  
  public TargetableFloat getzfarValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getzfar() throws Exception {
    return getzfarAt(0);
  }
  
  public void removezfarAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "zfar", paramInt);
  }
  
  public void removezfar() {
    removezfarAt(0);
  }
  
  public Node addzfar(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "zfar", paramTargetableFloat);
  }
  
  public void insertzfarAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zfar", paramInt, paramTargetableFloat);
  }
  
  public void replacezfarAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "zfar", paramInt, paramTargetableFloat);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\orthographicType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */