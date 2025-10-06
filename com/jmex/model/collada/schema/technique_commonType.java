package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class technique_commonType extends Node {
  public technique_commonType(technique_commonType paramtechnique_commonType) {
    super(paramtechnique_commonType);
  }
  
  public technique_commonType(Node paramNode) {
    super(paramNode);
  }
  
  public technique_commonType(Document paramDocument) {
    super(paramDocument);
  }
  
  public technique_commonType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_material"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_material", node)) {
      internalAdjustPrefix(node, true);
      (new instance_materialType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique_common");
  }
  
  public static int getinstance_materialMinCount() {
    return 1;
  }
  
  public static int getinstance_materialMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_materialCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_material");
  }
  
  public boolean hasinstance_material() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_material");
  }
  
  public instance_materialType newinstance_material() {
    return new instance_materialType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_material"));
  }
  
  public instance_materialType getinstance_materialAt(int paramInt) throws Exception {
    return new instance_materialType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_material", paramInt));
  }
  
  public Node getStartinginstance_materialCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_material");
  }
  
  public Node getAdvancedinstance_materialCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_material", paramNode);
  }
  
  public instance_materialType getinstance_materialValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new instance_materialType(paramNode);
  }
  
  public instance_materialType getinstance_material() throws Exception {
    return getinstance_materialAt(0);
  }
  
  public void removeinstance_materialAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_material", paramInt);
  }
  
  public void removeinstance_material() {
    while (hasinstance_material())
      removeinstance_materialAt(0); 
  }
  
  public Node addinstance_material(instance_materialType paraminstance_materialType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_material", paraminstance_materialType);
  }
  
  public void insertinstance_materialAt(instance_materialType paraminstance_materialType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_material", paramInt, paraminstance_materialType);
  }
  
  public void replaceinstance_materialAt(instance_materialType paraminstance_materialType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_material", paramInt, paraminstance_materialType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\technique_commonType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */