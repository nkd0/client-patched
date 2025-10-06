package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class alpha_funcType2 extends Node {
  private static final long serialVersionUID = -2499804925106435668L;
  
  public alpha_funcType2(alpha_funcType2 paramalpha_funcType2) {
    super(paramalpha_funcType2);
  }
  
  public alpha_funcType2(Node paramNode) {
    super(paramNode);
  }
  
  public alpha_funcType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public alpha_funcType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func", node)) {
      internalAdjustPrefix(node, true);
      (new funcType3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value", node)) {
      internalAdjustPrefix(node, true);
      (new valueType2(node)).adjustPrefix();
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
  
  public funcType3 newfunc() {
    return new funcType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "func"));
  }
  
  public funcType3 getfuncAt(int paramInt) throws Exception {
    return new funcType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramInt));
  }
  
  public Node getStartingfuncCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func");
  }
  
  public Node getAdvancedfuncCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramNode);
  }
  
  public funcType3 getfuncValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new funcType3(paramNode);
  }
  
  public funcType3 getfunc() throws Exception {
    return getfuncAt(0);
  }
  
  public void removefuncAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "func", paramInt);
  }
  
  public void removefunc() {
    removefuncAt(0);
  }
  
  public Node addfunc(funcType3 paramfuncType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "func", paramfuncType3);
  }
  
  public void insertfuncAt(funcType3 paramfuncType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "func", paramInt, paramfuncType3);
  }
  
  public void replacefuncAt(funcType3 paramfuncType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "func", paramInt, paramfuncType3);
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
  
  public valueType2 newvalue2() {
    return new valueType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "value"));
  }
  
  public valueType2 getvalue2At(int paramInt) throws Exception {
    return new valueType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "value", paramInt));
  }
  
  public Node getStartingvalue2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value");
  }
  
  public Node getAdvancedvalue2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "value", paramNode);
  }
  
  public valueType2 getvalue2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new valueType2(paramNode);
  }
  
  public valueType2 getvalue2() throws Exception {
    return getvalue2At(0);
  }
  
  public void removevalue2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "value", paramInt);
  }
  
  public void removevalue2() {
    removevalue2At(0);
  }
  
  public Node addvalue2(valueType2 paramvalueType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "value", paramvalueType2);
  }
  
  public void insertvalue2At(valueType2 paramvalueType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "value", paramInt, paramvalueType2);
  }
  
  public void replacevalue2At(valueType2 paramvalueType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "value", paramInt, paramvalueType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\alpha_funcType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */