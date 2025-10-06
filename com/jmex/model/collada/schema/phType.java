package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class phType extends Node {
  public phType(phType paramphType) {
    super(paramphType);
  }
  
  public phType(Node paramNode) {
    super(paramNode);
  }
  
  public phType(Document paramDocument) {
    super(paramDocument);
  }
  
  public phType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "p"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "p", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "h"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "h", node))
      internalAdjustPrefix(node, true); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "ph");
  }
  
  public static int getpMinCount() {
    return 1;
  }
  
  public static int getpMaxCount() {
    return 1;
  }
  
  public int getpCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "p");
  }
  
  public boolean hasp() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "p");
  }
  
  public ListOfUInts newp() {
    return new ListOfUInts();
  }
  
  public ListOfUInts getpAt(int paramInt) throws Exception {
    return new ListOfUInts(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "p", paramInt)));
  }
  
  public Node getStartingpCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "p");
  }
  
  public Node getAdvancedpCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "p", paramNode);
  }
  
  public ListOfUInts getpValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new ListOfUInts(getDomNodeValue(paramNode));
  }
  
  public ListOfUInts getp() throws Exception {
    return getpAt(0);
  }
  
  public void removepAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "p", paramInt);
  }
  
  public void removep() {
    removepAt(0);
  }
  
  public Node addp(ListOfUInts paramListOfUInts) {
    return paramListOfUInts.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "p", paramListOfUInts.toString());
  }
  
  public Node addp(String paramString) throws Exception {
    return addp(new ListOfUInts(paramString));
  }
  
  public void insertpAt(ListOfUInts paramListOfUInts, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "p", paramInt, paramListOfUInts.toString());
  }
  
  public void insertpAt(String paramString, int paramInt) throws Exception {
    insertpAt(new ListOfUInts(paramString), paramInt);
  }
  
  public void replacepAt(ListOfUInts paramListOfUInts, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "p", paramInt, paramListOfUInts.toString());
  }
  
  public void replacepAt(String paramString, int paramInt) throws Exception {
    replacepAt(new ListOfUInts(paramString), paramInt);
  }
  
  public static int gethMinCount() {
    return 1;
  }
  
  public static int gethMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int gethCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "h");
  }
  
  public boolean hash() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "h");
  }
  
  public ListOfUInts newh() {
    return new ListOfUInts();
  }
  
  public ListOfUInts gethAt(int paramInt) throws Exception {
    return new ListOfUInts(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "h", paramInt)));
  }
  
  public Node getStartinghCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "h");
  }
  
  public Node getAdvancedhCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "h", paramNode);
  }
  
  public ListOfUInts gethValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new ListOfUInts(getDomNodeValue(paramNode));
  }
  
  public ListOfUInts geth() throws Exception {
    return gethAt(0);
  }
  
  public void removehAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "h", paramInt);
  }
  
  public void removeh() {
    while (hash())
      removehAt(0); 
  }
  
  public Node addh(ListOfUInts paramListOfUInts) {
    return paramListOfUInts.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "h", paramListOfUInts.toString());
  }
  
  public Node addh(String paramString) throws Exception {
    return addh(new ListOfUInts(paramString));
  }
  
  public void inserthAt(ListOfUInts paramListOfUInts, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "h", paramInt, paramListOfUInts.toString());
  }
  
  public void inserthAt(String paramString, int paramInt) throws Exception {
    inserthAt(new ListOfUInts(paramString), paramInt);
  }
  
  public void replacehAt(ListOfUInts paramListOfUInts, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "h", paramInt, paramListOfUInts.toString());
  }
  
  public void replacehAt(String paramString, int paramInt) throws Exception {
    replacehAt(new ListOfUInts(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\phType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */