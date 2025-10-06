package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class cg_connect_param extends Node {
  public cg_connect_param(cg_connect_param paramcg_connect_param) {
    super(paramcg_connect_param);
  }
  
  public cg_connect_param(Node paramNode) {
    super(paramNode);
  }
  
  public cg_connect_param(Document paramDocument) {
    super(paramDocument);
  }
  
  public cg_connect_param(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(0, null, "ref"); node != null; node = getDomNextChild(0, null, "ref", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "cg_connect_param");
  }
  
  public static int getrefMinCount() {
    return 1;
  }
  
  public static int getrefMaxCount() {
    return 1;
  }
  
  public int getrefCount() {
    return getDomChildCount(0, null, "ref");
  }
  
  public boolean hasref() {
    return hasDomChild(0, null, "ref");
  }
  
  public cg_identifier newref() {
    return new cg_identifier();
  }
  
  public cg_identifier getrefAt(int paramInt) throws Exception {
    return new cg_identifier(getDomNodeValue(getDomChildAt(0, null, "ref", paramInt)));
  }
  
  public Node getStartingrefCursor() throws Exception {
    return getDomFirstChild(0, null, "ref");
  }
  
  public Node getAdvancedrefCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "ref", paramNode);
  }
  
  public cg_identifier getrefValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new cg_identifier(getDomNodeValue(paramNode));
  }
  
  public cg_identifier getref() throws Exception {
    return getrefAt(0);
  }
  
  public void removerefAt(int paramInt) {
    removeDomChildAt(0, null, "ref", paramInt);
  }
  
  public void removeref() {
    removerefAt(0);
  }
  
  public Node addref(cg_identifier paramcg_identifier) {
    return paramcg_identifier.isNull() ? null : appendDomChild(0, null, "ref", paramcg_identifier.toString());
  }
  
  public Node addref(String paramString) throws Exception {
    return addref(new cg_identifier(paramString));
  }
  
  public void insertrefAt(cg_identifier paramcg_identifier, int paramInt) {
    insertDomChildAt(0, null, "ref", paramInt, paramcg_identifier.toString());
  }
  
  public void insertrefAt(String paramString, int paramInt) throws Exception {
    insertrefAt(new cg_identifier(paramString), paramInt);
  }
  
  public void replacerefAt(cg_identifier paramcg_identifier, int paramInt) {
    replaceDomChildAt(0, null, "ref", paramInt, paramcg_identifier.toString());
  }
  
  public void replacerefAt(String paramString, int paramInt) throws Exception {
    replacerefAt(new cg_identifier(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\cg_connect_param.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */