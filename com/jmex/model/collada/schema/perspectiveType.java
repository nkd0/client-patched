package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class perspectiveType extends Node {
  public perspectiveType(perspectiveType paramperspectiveType) {
    super(paramperspectiveType);
  }
  
  public perspectiveType(Node paramNode) {
    super(paramNode);
  }
  
  public perspectiveType(Document paramDocument) {
    super(paramDocument);
  }
  
  public perspectiveType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "xfov"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "xfov", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "yfov"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "yfov", node)) {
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
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "perspective");
  }
  
  public static int getxfovMinCount() {
    return 1;
  }
  
  public static int getxfovMaxCount() {
    return 1;
  }
  
  public int getxfovCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "xfov");
  }
  
  public boolean hasxfov() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "xfov");
  }
  
  public TargetableFloat newxfov() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "xfov"));
  }
  
  public TargetableFloat getxfovAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "xfov", paramInt));
  }
  
  public Node getStartingxfovCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "xfov");
  }
  
  public Node getAdvancedxfovCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "xfov", paramNode);
  }
  
  public TargetableFloat getxfovValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getxfov() throws Exception {
    return getxfovAt(0);
  }
  
  public void removexfovAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "xfov", paramInt);
  }
  
  public void removexfov() {
    removexfovAt(0);
  }
  
  public Node addxfov(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "xfov", paramTargetableFloat);
  }
  
  public void insertxfovAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "xfov", paramInt, paramTargetableFloat);
  }
  
  public void replacexfovAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "xfov", paramInt, paramTargetableFloat);
  }
  
  public static int getyfovMinCount() {
    return 1;
  }
  
  public static int getyfovMaxCount() {
    return 1;
  }
  
  public int getyfovCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "yfov");
  }
  
  public boolean hasyfov() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "yfov");
  }
  
  public TargetableFloat newyfov() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "yfov"));
  }
  
  public TargetableFloat getyfovAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "yfov", paramInt));
  }
  
  public Node getStartingyfovCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "yfov");
  }
  
  public Node getAdvancedyfovCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "yfov", paramNode);
  }
  
  public TargetableFloat getyfovValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getyfov() throws Exception {
    return getyfovAt(0);
  }
  
  public void removeyfovAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "yfov", paramInt);
  }
  
  public void removeyfov() {
    removeyfovAt(0);
  }
  
  public Node addyfov(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "yfov", paramTargetableFloat);
  }
  
  public void insertyfovAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "yfov", paramInt, paramTargetableFloat);
  }
  
  public void replaceyfovAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "yfov", paramInt, paramTargetableFloat);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\perspectiveType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */