package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class control_verticesType extends Node {
  public control_verticesType(control_verticesType paramcontrol_verticesType) {
    super(paramcontrol_verticesType);
  }
  
  public control_verticesType(Node paramNode) {
    super(paramNode);
  }
  
  public control_verticesType(Document paramDocument) {
    super(paramDocument);
  }
  
  public control_verticesType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input", node)) {
      internalAdjustPrefix(node, true);
      (new InputLocal(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "control_vertices");
  }
  
  public static int getinputMinCount() {
    return 1;
  }
  
  public static int getinputMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinputCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "input");
  }
  
  public boolean hasinput() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input");
  }
  
  public InputLocal newinput() {
    return new InputLocal(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "input"));
  }
  
  public InputLocal getinputAt(int paramInt) throws Exception {
    return new InputLocal(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "input", paramInt));
  }
  
  public Node getStartinginputCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input");
  }
  
  public Node getAdvancedinputCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input", paramNode);
  }
  
  public InputLocal getinputValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InputLocal(paramNode);
  }
  
  public InputLocal getinput() throws Exception {
    return getinputAt(0);
  }
  
  public void removeinputAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "input", paramInt);
  }
  
  public void removeinput() {
    while (hasinput())
      removeinputAt(0); 
  }
  
  public Node addinput(InputLocal paramInputLocal) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "input", paramInputLocal);
  }
  
  public void insertinputAt(InputLocal paramInputLocal, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "input", paramInt, paramInputLocal);
  }
  
  public void replaceinputAt(InputLocal paramInputLocal, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "input", paramInt, paramInputLocal);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\control_verticesType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */