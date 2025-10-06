package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class common_color_or_texture_type extends Node {
  public common_color_or_texture_type(common_color_or_texture_type paramcommon_color_or_texture_type) {
    super(paramcommon_color_or_texture_type);
  }
  
  public common_color_or_texture_type(Node paramNode) {
    super(paramNode);
  }
  
  public common_color_or_texture_type(Document paramDocument) {
    super(paramDocument);
  }
  
  public common_color_or_texture_type(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color", node)) {
      internalAdjustPrefix(node, true);
      (new colorType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param", node)) {
      internalAdjustPrefix(node, true);
      (new paramType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture", node)) {
      internalAdjustPrefix(node, true);
      (new textureType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "common_color_or_texture_type");
  }
  
  public static int getcolorMinCount() {
    return 1;
  }
  
  public static int getcolorMaxCount() {
    return 1;
  }
  
  public int getcolorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "color");
  }
  
  public boolean hascolor() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color");
  }
  
  public colorType newcolor() {
    return new colorType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color"));
  }
  
  public colorType getcolorAt(int paramInt) throws Exception {
    return new colorType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color", paramInt));
  }
  
  public Node getStartingcolorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color");
  }
  
  public Node getAdvancedcolorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color", paramNode);
  }
  
  public colorType getcolorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new colorType(paramNode);
  }
  
  public colorType getcolor() throws Exception {
    return getcolorAt(0);
  }
  
  public void removecolorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color", paramInt);
  }
  
  public void removecolor() {
    removecolorAt(0);
  }
  
  public Node addcolor(colorType paramcolorType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color", paramcolorType);
  }
  
  public void insertcolorAt(colorType paramcolorType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color", paramInt, paramcolorType);
  }
  
  public void replacecolorAt(colorType paramcolorType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color", paramInt, paramcolorType);
  }
  
  public static int getparamMinCount() {
    return 1;
  }
  
  public static int getparamMaxCount() {
    return 1;
  }
  
  public int getparamCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "param");
  }
  
  public boolean hasparam() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param");
  }
  
  public paramType newparam() {
    return new paramType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "param"));
  }
  
  public paramType getparamAt(int paramInt) throws Exception {
    return new paramType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "param", paramInt));
  }
  
  public Node getStartingparamCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param");
  }
  
  public Node getAdvancedparamCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param", paramNode);
  }
  
  public paramType getparamValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new paramType(paramNode);
  }
  
  public paramType getparam() throws Exception {
    return getparamAt(0);
  }
  
  public void removeparamAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "param", paramInt);
  }
  
  public void removeparam() {
    removeparamAt(0);
  }
  
  public Node addparam(paramType paramparamType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "param", paramparamType);
  }
  
  public void insertparamAt(paramType paramparamType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "param", paramInt, paramparamType);
  }
  
  public void replaceparamAt(paramType paramparamType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "param", paramInt, paramparamType);
  }
  
  public static int gettextureMinCount() {
    return 1;
  }
  
  public static int gettextureMaxCount() {
    return 1;
  }
  
  public int gettextureCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture");
  }
  
  public boolean hastexture() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture");
  }
  
  public textureType newtexture() {
    return new textureType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture"));
  }
  
  public textureType gettextureAt(int paramInt) throws Exception {
    return new textureType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture", paramInt));
  }
  
  public Node getStartingtextureCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture");
  }
  
  public Node getAdvancedtextureCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture", paramNode);
  }
  
  public textureType gettextureValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new textureType(paramNode);
  }
  
  public textureType gettexture() throws Exception {
    return gettextureAt(0);
  }
  
  public void removetextureAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture", paramInt);
  }
  
  public void removetexture() {
    removetextureAt(0);
  }
  
  public Node addtexture(textureType paramtextureType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture", paramtextureType);
  }
  
  public void inserttextureAt(textureType paramtextureType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture", paramInt, paramtextureType);
  }
  
  public void replacetextureAt(textureType paramtextureType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture", paramInt, paramtextureType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\common_color_or_texture_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */