package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class vertex_weightsType extends Node {
  public vertex_weightsType(vertex_weightsType paramvertex_weightsType) {
    super(paramvertex_weightsType);
  }
  
  public vertex_weightsType(Node paramNode) {
    super(paramNode);
  }
  
  public vertex_weightsType(Document paramDocument) {
    super(paramDocument);
  }
  
  public vertex_weightsType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "count"); node != null; node = getDomNextChild(0, null, "count", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input", node)) {
      internalAdjustPrefix(node, true);
      (new InputLocalOffset(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "v"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "v", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "vertex_weights");
  }
  
  public static int getcountMinCount() {
    return 1;
  }
  
  public static int getcountMaxCount() {
    return 1;
  }
  
  public int getcountCount() {
    return getDomChildCount(0, null, "count");
  }
  
  public boolean hascount() {
    return hasDomChild(0, null, "count");
  }
  
  public uint newcount() {
    return new uint();
  }
  
  public uint getcountAt(int paramInt) throws Exception {
    return new uint(getDomNodeValue(getDomChildAt(0, null, "count", paramInt)));
  }
  
  public Node getStartingcountCursor() throws Exception {
    return getDomFirstChild(0, null, "count");
  }
  
  public Node getAdvancedcountCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "count", paramNode);
  }
  
  public uint getcountValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new uint(getDomNodeValue(paramNode));
  }
  
  public uint getcount() throws Exception {
    return getcountAt(0);
  }
  
  public void removecountAt(int paramInt) {
    removeDomChildAt(0, null, "count", paramInt);
  }
  
  public void removecount() {
    removecountAt(0);
  }
  
  public Node addcount(uint paramuint) {
    return paramuint.isNull() ? null : appendDomChild(0, null, "count", paramuint.toString());
  }
  
  public Node addcount(String paramString) throws Exception {
    return addcount(new uint(paramString));
  }
  
  public void insertcountAt(uint paramuint, int paramInt) {
    insertDomChildAt(0, null, "count", paramInt, paramuint.toString());
  }
  
  public void insertcountAt(String paramString, int paramInt) throws Exception {
    insertcountAt(new uint(paramString), paramInt);
  }
  
  public void replacecountAt(uint paramuint, int paramInt) {
    replaceDomChildAt(0, null, "count", paramInt, paramuint.toString());
  }
  
  public void replacecountAt(String paramString, int paramInt) throws Exception {
    replacecountAt(new uint(paramString), paramInt);
  }
  
  public static int getinputMinCount() {
    return 2;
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
  
  public InputLocalOffset newinput() {
    return new InputLocalOffset(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "input"));
  }
  
  public InputLocalOffset getinputAt(int paramInt) throws Exception {
    return new InputLocalOffset(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "input", paramInt));
  }
  
  public Node getStartinginputCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input");
  }
  
  public Node getAdvancedinputCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "input", paramNode);
  }
  
  public InputLocalOffset getinputValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InputLocalOffset(paramNode);
  }
  
  public InputLocalOffset getinput() throws Exception {
    return getinputAt(0);
  }
  
  public void removeinputAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "input", paramInt);
  }
  
  public void removeinput() {
    while (hasinput())
      removeinputAt(0); 
  }
  
  public Node addinput(InputLocalOffset paramInputLocalOffset) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "input", paramInputLocalOffset);
  }
  
  public void insertinputAt(InputLocalOffset paramInputLocalOffset, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "input", paramInt, paramInputLocalOffset);
  }
  
  public void replaceinputAt(InputLocalOffset paramInputLocalOffset, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "input", paramInt, paramInputLocalOffset);
  }
  
  public static int getvcountMinCount() {
    return 0;
  }
  
  public static int getvcountMaxCount() {
    return 1;
  }
  
  public int getvcountCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount");
  }
  
  public boolean hasvcount() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount");
  }
  
  public ListOfUInts newvcount() {
    return new ListOfUInts();
  }
  
  public ListOfUInts getvcountAt(int paramInt) throws Exception {
    return new ListOfUInts(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount", paramInt)));
  }
  
  public Node getStartingvcountCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount");
  }
  
  public Node getAdvancedvcountCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount", paramNode);
  }
  
  public ListOfUInts getvcountValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new ListOfUInts(getDomNodeValue(paramNode));
  }
  
  public ListOfUInts getvcount() throws Exception {
    return getvcountAt(0);
  }
  
  public void removevcountAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount", paramInt);
  }
  
  public void removevcount() {
    removevcountAt(0);
  }
  
  public Node addvcount(ListOfUInts paramListOfUInts) {
    return paramListOfUInts.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount", paramListOfUInts.toString());
  }
  
  public Node addvcount(String paramString) throws Exception {
    return addvcount(new ListOfUInts(paramString));
  }
  
  public void insertvcountAt(ListOfUInts paramListOfUInts, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount", paramInt, paramListOfUInts.toString());
  }
  
  public void insertvcountAt(String paramString, int paramInt) throws Exception {
    insertvcountAt(new ListOfUInts(paramString), paramInt);
  }
  
  public void replacevcountAt(ListOfUInts paramListOfUInts, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "vcount", paramInt, paramListOfUInts.toString());
  }
  
  public void replacevcountAt(String paramString, int paramInt) throws Exception {
    replacevcountAt(new ListOfUInts(paramString), paramInt);
  }
  
  public static int getvMinCount() {
    return 0;
  }
  
  public static int getvMaxCount() {
    return 1;
  }
  
  public int getvCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "v");
  }
  
  public boolean hasv() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "v");
  }
  
  public ListOfInts newv() {
    return new ListOfInts();
  }
  
  public ListOfInts getvAt(int paramInt) throws Exception {
    return new ListOfInts(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "v", paramInt)));
  }
  
  public Node getStartingvCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "v");
  }
  
  public Node getAdvancedvCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "v", paramNode);
  }
  
  public ListOfInts getvValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new ListOfInts(getDomNodeValue(paramNode));
  }
  
  public ListOfInts getv() throws Exception {
    return getvAt(0);
  }
  
  public void removevAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "v", paramInt);
  }
  
  public void removev() {
    removevAt(0);
  }
  
  public Node addv(ListOfInts paramListOfInts) {
    return paramListOfInts.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "v", paramListOfInts.toString());
  }
  
  public Node addv(String paramString) throws Exception {
    return addv(new ListOfInts(paramString));
  }
  
  public void insertvAt(ListOfInts paramListOfInts, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "v", paramInt, paramListOfInts.toString());
  }
  
  public void insertvAt(String paramString, int paramInt) throws Exception {
    insertvAt(new ListOfInts(paramString), paramInt);
  }
  
  public void replacevAt(ListOfInts paramListOfInts, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "v", paramInt, paramListOfInts.toString());
  }
  
  public void replacevAt(String paramString, int paramInt) throws Exception {
    replacevAt(new ListOfInts(paramString), paramInt);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\vertex_weightsType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */