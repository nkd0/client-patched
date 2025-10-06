package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class polygon_modeType extends Node {
  public polygon_modeType(polygon_modeType parampolygon_modeType) {
    super(parampolygon_modeType);
  }
  
  public polygon_modeType(Node paramNode) {
    super(paramNode);
  }
  
  public polygon_modeType(Document paramDocument) {
    super(paramDocument);
  }
  
  public polygon_modeType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face", node)) {
      internalAdjustPrefix(node, true);
      (new faceType3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mode"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mode", node)) {
      internalAdjustPrefix(node, true);
      (new modeType2(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "polygon_mode");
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
  
  public faceType3 newface() {
    return new faceType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "face"));
  }
  
  public faceType3 getfaceAt(int paramInt) throws Exception {
    return new faceType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramInt));
  }
  
  public Node getStartingfaceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face");
  }
  
  public Node getAdvancedfaceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramNode);
  }
  
  public faceType3 getfaceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new faceType3(paramNode);
  }
  
  public faceType3 getface() throws Exception {
    return getfaceAt(0);
  }
  
  public void removefaceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "face", paramInt);
  }
  
  public void removeface() {
    removefaceAt(0);
  }
  
  public Node addface(faceType3 paramfaceType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "face", paramfaceType3);
  }
  
  public void insertfaceAt(faceType3 paramfaceType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "face", paramInt, paramfaceType3);
  }
  
  public void replacefaceAt(faceType3 paramfaceType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "face", paramInt, paramfaceType3);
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
  
  public modeType2 newmode() {
    return new modeType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "mode"));
  }
  
  public modeType2 getmodeAt(int paramInt) throws Exception {
    return new modeType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mode", paramInt));
  }
  
  public Node getStartingmodeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mode");
  }
  
  public Node getAdvancedmodeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mode", paramNode);
  }
  
  public modeType2 getmodeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new modeType2(paramNode);
  }
  
  public modeType2 getmode() throws Exception {
    return getmodeAt(0);
  }
  
  public void removemodeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mode", paramInt);
  }
  
  public void removemode() {
    removemodeAt(0);
  }
  
  public Node addmode(modeType2 parammodeType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "mode", parammodeType2);
  }
  
  public void insertmodeAt(modeType2 parammodeType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mode", paramInt, parammodeType2);
  }
  
  public void replacemodeAt(modeType2 parammodeType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mode", paramInt, parammodeType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\polygon_modeType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */