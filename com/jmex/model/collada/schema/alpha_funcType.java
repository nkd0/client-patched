package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class alpha_funcType extends Node {
  private static final long serialVersionUID = -7749906725482239947L;
  
  public alpha_funcType(alpha_funcType paramalpha_funcType) {
    super(paramalpha_funcType);
  }
  
  public alpha_funcType(Node paramNode) {
    super(paramNode);
  }
  
  public alpha_funcType(Document paramDocument) {
    super(paramDocument);
  }
  
  public alpha_funcType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func", node)) {
      internalAdjustPrefix(node, true);
      (new funcType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value", node)) {
      internalAdjustPrefix(node, true);
      (new valueType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "alpha_func");
  }
  
  public static int getfuncMinCount() {
    return 1;
  }
  
  public static int getfuncMaxCount() {
    return 1;
  }
  
  public int getfuncCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "func");
  }
  
  public boolean hasfunc() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func");
  }
  
  public funcType newfunc() {
    return new funcType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "func"));
  }
  
  public funcType getfuncAt(int paramInt) throws Exception {
    return new funcType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramInt));
  }
  
  public Node getStartingfuncCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func");
  }
  
  public Node getAdvancedfuncCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramNode);
  }
  
  public funcType getfuncValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new funcType(paramNode);
  }
  
  public funcType getfunc() throws Exception {
    return getfuncAt(0);
  }
  
  public void removefuncAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramInt);
  }
  
  public void removefunc() {
    removefuncAt(0);
  }
  
  public Node addfunc(funcType paramfuncType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "func", paramfuncType);
  }
  
  public void insertfuncAt(funcType paramfuncType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "func", paramInt, paramfuncType);
  }
  
  public void replacefuncAt(funcType paramfuncType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "func", paramInt, paramfuncType);
  }
  
  public static int getvalue2MinCount() {
    return 1;
  }
  
  public static int getvalue2MaxCount() {
    return 1;
  }
  
  public int getvalue2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "value");
  }
  
  public boolean hasvalue2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value");
  }
  
  public valueType newvalue2() {
    return new valueType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "value"));
  }
  
  public valueType getvalue2At(int paramInt) throws Exception {
    return new valueType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "value", paramInt));
  }
  
  public Node getStartingvalue2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value");
  }
  
  public Node getAdvancedvalue2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value", paramNode);
  }
  
  public valueType getvalue2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new valueType(paramNode);
  }
  
  public valueType getvalue2() throws Exception {
    return getvalue2At(0);
  }
  
  public void removevalue2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "value", paramInt);
  }
  
  public void removevalue2() {
    removevalue2At(0);
  }
  
  public Node addvalue2(valueType paramvalueType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "value", paramvalueType);
  }
  
  public void insertvalue2At(valueType paramvalueType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "value", paramInt, paramvalueType);
  }
  
  public void replacevalue2At(valueType paramvalueType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "value", paramInt, paramvalueType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\alpha_funcType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */