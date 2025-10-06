package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class directionalType extends Node {
  public directionalType(directionalType paramdirectionalType) {
    super(paramdirectionalType);
  }
  
  public directionalType(Node paramNode) {
    super(paramNode);
  }
  
  public directionalType(Document paramDocument) {
    super(paramDocument);
  }
  
  public directionalType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "directional");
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
  
  public TargetableFloat3 newcolor() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color"));
  }
  
  public TargetableFloat3 getcolorAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color", paramInt));
  }
  
  public Node getStartingcolorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color");
  }
  
  public Node getAdvancedcolorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color", paramNode);
  }
  
  public TargetableFloat3 getcolorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 getcolor() throws Exception {
    return getcolorAt(0);
  }
  
  public void removecolorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color", paramInt);
  }
  
  public void removecolor() {
    removecolorAt(0);
  }
  
  public Node addcolor(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color", paramTargetableFloat3);
  }
  
  public void insertcolorAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color", paramInt, paramTargetableFloat3);
  }
  
  public void replacecolorAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color", paramInt, paramTargetableFloat3);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\directionalType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */