package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class color_materialType extends Node {
  public color_materialType(color_materialType paramcolor_materialType) {
    super(paramcolor_materialType);
  }
  
  public color_materialType(Node paramNode) {
    super(paramNode);
  }
  
  public color_materialType(Document paramDocument) {
    super(paramDocument);
  }
  
  public color_materialType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face", node)) {
      internalAdjustPrefix(node, true);
      (new faceType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mode"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mode", node)) {
      internalAdjustPrefix(node, true);
      (new modeType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "color_material");
  }
  
  public static int getfaceMinCount() {
    return 1;
  }
  
  public static int getfaceMaxCount() {
    return 1;
  }
  
  public int getfaceCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public boolean hasface() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public faceType2 newface() {
    return new faceType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "face"));
  }
  
  public faceType2 getfaceAt(int paramInt) throws Exception {
    return new faceType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramInt));
  }
  
  public Node getStartingfaceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public Node getAdvancedfaceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramNode);
  }
  
  public faceType2 getfaceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new faceType2(paramNode);
  }
  
  public faceType2 getface() throws Exception {
    return getfaceAt(0);
  }
  
  public void removefaceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramInt);
  }
  
  public void removeface() {
    removefaceAt(0);
  }
  
  public Node addface(faceType2 paramfaceType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "face", paramfaceType2);
  }
  
  public void insertfaceAt(faceType2 paramfaceType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "face", paramInt, paramfaceType2);
  }
  
  public void replacefaceAt(faceType2 paramfaceType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "face", paramInt, paramfaceType2);
  }
  
  public static int getmodeMinCount() {
    return 1;
  }
  
  public static int getmodeMaxCount() {
    return 1;
  }
  
  public int getmodeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "mode");
  }
  
  public boolean hasmode() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mode");
  }
  
  public modeType newmode() {
    return new modeType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "mode"));
  }
  
  public modeType getmodeAt(int paramInt) throws Exception {
    return new modeType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mode", paramInt));
  }
  
  public Node getStartingmodeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mode");
  }
  
  public Node getAdvancedmodeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mode", paramNode);
  }
  
  public modeType getmodeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new modeType(paramNode);
  }
  
  public modeType getmode() throws Exception {
    return getmodeAt(0);
  }
  
  public void removemodeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mode", paramInt);
  }
  
  public void removemode() {
    removemodeAt(0);
  }
  
  public Node addmode(modeType parammodeType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "mode", parammodeType);
  }
  
  public void insertmodeAt(modeType parammodeType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mode", paramInt, parammodeType);
  }
  
  public void replacemodeAt(modeType parammodeType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mode", paramInt, parammodeType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\color_materialType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */