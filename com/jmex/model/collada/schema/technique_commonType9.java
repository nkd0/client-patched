package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class technique_commonType9 extends Node {
  public technique_commonType9(technique_commonType9 paramtechnique_commonType9) {
    super(paramtechnique_commonType9);
  }
  
  public technique_commonType9(Node paramNode) {
    super(paramNode);
  }
  
  public technique_commonType9(Document paramDocument) {
    super(paramDocument);
  }
  
  public technique_commonType9(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "accessor"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "accessor", node)) {
      internalAdjustPrefix(node, true);
      (new accessorType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique_common");
  }
  
  public static int getaccessorMinCount() {
    return 1;
  }
  
  public static int getaccessorMaxCount() {
    return 1;
  }
  
  public int getaccessorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "accessor");
  }
  
  public boolean hasaccessor() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "accessor");
  }
  
  public accessorType newaccessor() {
    return new accessorType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "accessor"));
  }
  
  public accessorType getaccessorAt(int paramInt) throws Exception {
    return new accessorType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "accessor", paramInt));
  }
  
  public Node getStartingaccessorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "accessor");
  }
  
  public Node getAdvancedaccessorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "accessor", paramNode);
  }
  
  public accessorType getaccessorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new accessorType(paramNode);
  }
  
  public accessorType getaccessor() throws Exception {
    return getaccessorAt(0);
  }
  
  public void removeaccessorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "accessor", paramInt);
  }
  
  public void removeaccessor() {
    removeaccessorAt(0);
  }
  
  public Node addaccessor(accessorType paramaccessorType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "accessor", paramaccessorType);
  }
  
  public void insertaccessorAt(accessorType paramaccessorType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "accessor", paramInt, paramaccessorType);
  }
  
  public void replaceaccessorAt(accessorType paramaccessorType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "accessor", paramInt, paramaccessorType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\technique_commonType9.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */