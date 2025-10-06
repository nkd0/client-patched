package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class InputLocalOffset extends Node {
  public InputLocalOffset(InputLocalOffset paramInputLocalOffset) {
    super(paramInputLocalOffset);
  }
  
  public InputLocalOffset(Node paramNode) {
    super(paramNode);
  }
  
  public InputLocalOffset(Document paramDocument) {
    super(paramDocument);
  }
  
  public InputLocalOffset(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "offset"); node != null; node = getDomNextChild(0, null, "offset", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "semantic"); node != null; node = getDomNextChild(0, null, "semantic", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "source"); node != null; node = getDomNextChild(0, null, "source", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "set"); node != null; node = getDomNextChild(0, null, "set", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "InputLocalOffset");
  }
  
  public static int getoffsetMinCount() {
    return 1;
  }
  
  public static int getoffsetMaxCount() {
    return 1;
  }
  
  public int getoffsetCount() {
    return getDomChildCount(0, null, "offset");
  }
  
  public boolean hasoffset() {
    return hasDomChild(0, null, "offset");
  }
  
  public uint newoffset() {
    return new uint();
  }
  
  public uint getoffsetAt(int paramInt) throws Exception {
    return new uint(getDomNodeValue(getDomChildAt(0, null, "offset", paramInt)));
  }
  
  public Node getStartingoffsetCursor() throws Exception {
    return getDomFirstChild(0, null, "offset");
  }
  
  public Node getAdvancedoffsetCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "offset", paramNode);
  }
  
  public uint getoffsetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new uint(getDomNodeValue(paramNode));
  }
  
  public uint getoffset() throws Exception {
    return getoffsetAt(0);
  }
  
  public void removeoffsetAt(int paramInt) {
    removeDomChildAt(0, null, "offset", paramInt);
  }
  
  public void removeoffset() {
    removeoffsetAt(0);
  }
  
  public Node addoffset(uint paramuint) {
    return paramuint.isNull() ? null : appendDomChild(0, null, "offset", paramuint.toString());
  }
  
  public Node addoffset(String paramString) throws Exception {
    return addoffset(new uint(paramString));
  }
  
  public void insertoffsetAt(uint paramuint, int paramInt) {
    insertDomChildAt(0, null, "offset", paramInt, paramuint.toString());
  }
  
  public void insertoffsetAt(String paramString, int paramInt) throws Exception {
    insertoffsetAt(new uint(paramString), paramInt);
  }
  
  public void replaceoffsetAt(uint paramuint, int paramInt) {
    replaceDomChildAt(0, null, "offset", paramInt, paramuint.toString());
  }
  
  public void replaceoffsetAt(String paramString, int paramInt) throws Exception {
    replaceoffsetAt(new uint(paramString), paramInt);
  }
  
  public static int getsemanticMinCount() {
    return 1;
  }
  
  public static int getsemanticMaxCount() {
    return 1;
  }
  
  public int getsemanticCount() {
    return getDomChildCount(0, null, "semantic");
  }
  
  public boolean hassemantic() {
    return hasDomChild(0, null, "semantic");
  }
  
  public SchemaNMToken newsemantic() {
    return new SchemaNMToken();
  }
  
  public SchemaNMToken getsemanticAt(int paramInt) throws Exception {
    return new SchemaNMToken(getDomNodeValue(getDomChildAt(0, null, "semantic", paramInt)));
  }
  
  public Node getStartingsemanticCursor() throws Exception {
    return getDomFirstChild(0, null, "semantic");
  }
  
  public Node getAdvancedsemanticCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "semantic", paramNode);
  }
  
  public SchemaNMToken getsemanticValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNMToken(getDomNodeValue(paramNode));
  }
  
  public SchemaNMToken getsemantic() throws Exception {
    return getsemanticAt(0);
  }
  
  public void removesemanticAt(int paramInt) {
    removeDomChildAt(0, null, "semantic", paramInt);
  }
  
  public void removesemantic() {
    removesemanticAt(0);
  }
  
  public Node addsemantic(SchemaNMToken paramSchemaNMToken) {
    return paramSchemaNMToken.isNull() ? null : appendDomChild(0, null, "semantic", paramSchemaNMToken.toString());
  }
  
  public Node addsemantic(String paramString) throws Exception {
    return addsemantic(new SchemaNMToken(paramString));
  }
  
  public void insertsemanticAt(SchemaNMToken paramSchemaNMToken, int paramInt) {
    insertDomChildAt(0, null, "semantic", paramInt, paramSchemaNMToken.toString());
  }
  
  public void insertsemanticAt(String paramString, int paramInt) throws Exception {
    insertsemanticAt(new SchemaNMToken(paramString), paramInt);
  }
  
  public void replacesemanticAt(SchemaNMToken paramSchemaNMToken, int paramInt) {
    replaceDomChildAt(0, null, "semantic", paramInt, paramSchemaNMToken.toString());
  }
  
  public void replacesemanticAt(String paramString, int paramInt) throws Exception {
    replacesemanticAt(new SchemaNMToken(paramString), paramInt);
  }
  
  public static int getsourceMinCount() {
    return 1;
  }
  
  public static int getsourceMaxCount() {
    return 1;
  }
  
  public int getsourceCount() {
    return getDomChildCount(0, null, "source");
  }
  
  public boolean hassource() {
    return hasDomChild(0, null, "source");
  }
  
  public URIFragmentType newsource() {
    return new URIFragmentType();
  }
  
  public URIFragmentType getsourceAt(int paramInt) throws Exception {
    return new URIFragmentType(getDomNodeValue(getDomChildAt(0, null, "source", paramInt)));
  }
  
  public Node getStartingsourceCursor() throws Exception {
    return getDomFirstChild(0, null, "source");
  }
  
  public Node getAdvancedsourceCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "source", paramNode);
  }
  
  public URIFragmentType getsourceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new URIFragmentType(getDomNodeValue(paramNode));
  }
  
  public URIFragmentType getsource() throws Exception {
    return getsourceAt(0);
  }
  
  public void removesourceAt(int paramInt) {
    removeDomChildAt(0, null, "source", paramInt);
  }
  
  public void removesource() {
    removesourceAt(0);
  }
  
  public Node addsource(URIFragmentType paramURIFragmentType) {
    return paramURIFragmentType.isNull() ? null : appendDomChild(0, null, "source", paramURIFragmentType.toString());
  }
  
  public Node addsource(String paramString) throws Exception {
    return addsource(new URIFragmentType(paramString));
  }
  
  public void insertsourceAt(URIFragmentType paramURIFragmentType, int paramInt) {
    insertDomChildAt(0, null, "source", paramInt, paramURIFragmentType.toString());
  }
  
  public void insertsourceAt(String paramString, int paramInt) throws Exception {
    insertsourceAt(new URIFragmentType(paramString), paramInt);
  }
  
  public void replacesourceAt(URIFragmentType paramURIFragmentType, int paramInt) {
    replaceDomChildAt(0, null, "source", paramInt, paramURIFragmentType.toString());
  }
  
  public void replacesourceAt(String paramString, int paramInt) throws Exception {
    replacesourceAt(new URIFragmentType(paramString), paramInt);
  }
  
  public static int getsetMinCount() {
    return 0;
  }
  
  public static int getsetMaxCount() {
    return 1;
  }
  
  public int getsetCount() {
    return getDomChildCount(0, null, "set");
  }
  
  public boolean hasset() {
    return hasDomChild(0, null, "set");
  }
  
  public uint newset() {
    return new uint();
  }
  
  public uint getsetAt(int paramInt) throws Exception {
    return new uint(getDomNodeValue(getDomChildAt(0, null, "set", paramInt)));
  }
  
  public Node getStartingsetCursor() throws Exception {
    return getDomFirstChild(0, null, "set");
  }
  
  public Node getAdvancedsetCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "set", paramNode);
  }
  
  public uint getsetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new uint(getDomNodeValue(paramNode));
  }
  
  public uint getset() throws Exception {
    return getsetAt(0);
  }
  
  public void removesetAt(int paramInt) {
    removeDomChildAt(0, null, "set", paramInt);
  }
  
  public void removeset() {
    removesetAt(0);
  }
  
  public Node addset(uint paramuint) {
    return paramuint.isNull() ? null : appendDomChild(0, null, "set", paramuint.toString());
  }
  
  public Node addset(String paramString) throws Exception {
    return addset(new uint(paramString));
  }
  
  public void insertsetAt(uint paramuint, int paramInt) {
    insertDomChildAt(0, null, "set", paramInt, paramuint.toString());
  }
  
  public void insertsetAt(String paramString, int paramInt) throws Exception {
    insertsetAt(new uint(paramString), paramInt);
  }
  
  public void replacesetAt(uint paramuint, int paramInt) {
    replaceDomChildAt(0, null, "set", paramInt, paramuint.toString());
  }
  
  public void replacesetAt(String paramString, int paramInt) throws Exception {
    replacesetAt(new uint(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\InputLocalOffset.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */