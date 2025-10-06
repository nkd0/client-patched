package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class common_float_or_param_type extends Node {
  public common_float_or_param_type(common_float_or_param_type paramcommon_float_or_param_type) {
    super(paramcommon_float_or_param_type);
  }
  
  public common_float_or_param_type(Node paramNode) {
    super(paramNode);
  }
  
  public common_float_or_param_type(Document paramDocument) {
    super(paramDocument);
  }
  
  public common_float_or_param_type(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", node)) {
      internalAdjustPrefix(node, true);
      (new floatType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param", node)) {
      internalAdjustPrefix(node, true);
      (new paramType2(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "common_float_or_param_type");
  }
  
  public static int getfloat2MinCount() {
    return 1;
  }
  
  public static int getfloat2MaxCount() {
    return 1;
  }
  
  public int getfloat2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float");
  }
  
  public boolean hasfloat2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float");
  }
  
  public floatType newfloat2() {
    return new floatType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "float"));
  }
  
  public floatType getfloat2At(int paramInt) throws Exception {
    return new floatType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt));
  }
  
  public Node getStartingfloat2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float");
  }
  
  public Node getAdvancedfloat2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramNode);
  }
  
  public floatType getfloat2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new floatType(paramNode);
  }
  
  public floatType getfloat2() throws Exception {
    return getfloat2At(0);
  }
  
  public void removefloat2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt);
  }
  
  public void removefloat2() {
    removefloat2At(0);
  }
  
  public Node addfloat2(floatType paramfloatType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "float", paramfloatType);
  }
  
  public void insertfloat2At(floatType paramfloatType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "float", paramInt, paramfloatType);
  }
  
  public void replacefloat2At(floatType paramfloatType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "float", paramInt, paramfloatType);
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
  
  public paramType2 newparam() {
    return new paramType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "param"));
  }
  
  public paramType2 getparamAt(int paramInt) throws Exception {
    return new paramType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "param", paramInt));
  }
  
  public Node getStartingparamCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param");
  }
  
  public Node getAdvancedparamCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param", paramNode);
  }
  
  public paramType2 getparamValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new paramType2(paramNode);
  }
  
  public paramType2 getparam() throws Exception {
    return getparamAt(0);
  }
  
  public void removeparamAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "param", paramInt);
  }
  
  public void removeparam() {
    removeparamAt(0);
  }
  
  public Node addparam(paramType2 paramparamType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "param", paramparamType2);
  }
  
  public void insertparamAt(paramType2 paramparamType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "param", paramInt, paramparamType2);
  }
  
  public void replaceparamAt(paramType2 paramparamType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "param", paramInt, paramparamType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\common_float_or_param_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */