package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class gles_texcombiner_command_type extends Node {
  public gles_texcombiner_command_type(gles_texcombiner_command_type paramgles_texcombiner_command_type) {
    super(paramgles_texcombiner_command_type);
  }
  
  public gles_texcombiner_command_type(Node paramNode) {
    super(paramNode);
  }
  
  public gles_texcombiner_command_type(Document paramDocument) {
    super(paramDocument);
  }
  
  public gles_texcombiner_command_type(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", node)) {
      internalAdjustPrefix(node, true);
      (new gles_texture_constant_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "RGB"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "RGB", node)) {
      internalAdjustPrefix(node, true);
      (new gles_texcombiner_commandRGB_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha", node)) {
      internalAdjustPrefix(node, true);
      (new gles_texcombiner_commandAlpha_type(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "gles_texcombiner_command_type");
  }
  
  public static int getconstantMinCount() {
    return 0;
  }
  
  public static int getconstantMaxCount() {
    return 1;
  }
  
  public int getconstantCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "constant");
  }
  
  public boolean hasconstant() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant");
  }
  
  public gles_texture_constant_type newconstant() {
    return new gles_texture_constant_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "constant"));
  }
  
  public gles_texture_constant_type getconstantAt(int paramInt) throws Exception {
    return new gles_texture_constant_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt));
  }
  
  public Node getStartingconstantCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant");
  }
  
  public Node getAdvancedconstantCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", paramNode);
  }
  
  public gles_texture_constant_type getconstantValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texture_constant_type(paramNode);
  }
  
  public gles_texture_constant_type getconstant() throws Exception {
    return getconstantAt(0);
  }
  
  public void removeconstantAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt);
  }
  
  public void removeconstant() {
    removeconstantAt(0);
  }
  
  public Node addconstant(gles_texture_constant_type paramgles_texture_constant_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "constant", paramgles_texture_constant_type);
  }
  
  public void insertconstantAt(gles_texture_constant_type paramgles_texture_constant_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt, paramgles_texture_constant_type);
  }
  
  public void replaceconstantAt(gles_texture_constant_type paramgles_texture_constant_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "constant", paramInt, paramgles_texture_constant_type);
  }
  
  public static int getRGBMinCount() {
    return 0;
  }
  
  public static int getRGBMaxCount() {
    return 1;
  }
  
  public int getRGBCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "RGB");
  }
  
  public boolean hasRGB() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "RGB");
  }
  
  public gles_texcombiner_commandRGB_type newRGB() {
    return new gles_texcombiner_commandRGB_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "RGB"));
  }
  
  public gles_texcombiner_commandRGB_type getRGBAt(int paramInt) throws Exception {
    return new gles_texcombiner_commandRGB_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "RGB", paramInt));
  }
  
  public Node getStartingRGBCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "RGB");
  }
  
  public Node getAdvancedRGBCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "RGB", paramNode);
  }
  
  public gles_texcombiner_commandRGB_type getRGBValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texcombiner_commandRGB_type(paramNode);
  }
  
  public gles_texcombiner_commandRGB_type getRGB() throws Exception {
    return getRGBAt(0);
  }
  
  public void removeRGBAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "RGB", paramInt);
  }
  
  public void removeRGB() {
    removeRGBAt(0);
  }
  
  public Node addRGB(gles_texcombiner_commandRGB_type paramgles_texcombiner_commandRGB_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "RGB", paramgles_texcombiner_commandRGB_type);
  }
  
  public void insertRGBAt(gles_texcombiner_commandRGB_type paramgles_texcombiner_commandRGB_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "RGB", paramInt, paramgles_texcombiner_commandRGB_type);
  }
  
  public void replaceRGBAt(gles_texcombiner_commandRGB_type paramgles_texcombiner_commandRGB_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "RGB", paramInt, paramgles_texcombiner_commandRGB_type);
  }
  
  public static int getalphaMinCount() {
    return 0;
  }
  
  public static int getalphaMaxCount() {
    return 1;
  }
  
  public int getalphaCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha");
  }
  
  public boolean hasalpha() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha");
  }
  
  public gles_texcombiner_commandAlpha_type newalpha() {
    return new gles_texcombiner_commandAlpha_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "alpha"));
  }
  
  public gles_texcombiner_commandAlpha_type getalphaAt(int paramInt) throws Exception {
    return new gles_texcombiner_commandAlpha_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha", paramInt));
  }
  
  public Node getStartingalphaCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha");
  }
  
  public Node getAdvancedalphaCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha", paramNode);
  }
  
  public gles_texcombiner_commandAlpha_type getalphaValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_texcombiner_commandAlpha_type(paramNode);
  }
  
  public gles_texcombiner_commandAlpha_type getalpha() throws Exception {
    return getalphaAt(0);
  }
  
  public void removealphaAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha", paramInt);
  }
  
  public void removealpha() {
    removealphaAt(0);
  }
  
  public Node addalpha(gles_texcombiner_commandAlpha_type paramgles_texcombiner_commandAlpha_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "alpha", paramgles_texcombiner_commandAlpha_type);
  }
  
  public void insertalphaAt(gles_texcombiner_commandAlpha_type paramgles_texcombiner_commandAlpha_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha", paramInt, paramgles_texcombiner_commandAlpha_type);
  }
  
  public void replacealphaAt(gles_texcombiner_commandAlpha_type paramgles_texcombiner_commandAlpha_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha", paramInt, paramgles_texcombiner_commandAlpha_type);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_texcombiner_command_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */