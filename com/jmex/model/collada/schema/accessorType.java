package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class accessorType extends Node {
  private static final long serialVersionUID = -7811591855556168960L;
  
  public accessorType(accessorType paramaccessorType) {
    super(paramaccessorType);
  }
  
  public accessorType(Node paramNode) {
    super(paramNode);
  }
  
  public accessorType(Document paramDocument) {
    super(paramDocument);
  }
  
  public accessorType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "count"); node != null; node = getDomNextChild(0, null, "count", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "offset"); node != null; node = getDomNextChild(0, null, "offset", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "source"); node != null; node = getDomNextChild(0, null, "source", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "stride"); node != null; node = getDomNextChild(0, null, "stride", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param", node)) {
      internalAdjustPrefix(node, true);
      (new paramType3(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "accessor");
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
  
  public static int getoffsetMinCount() {
    return 0;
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
  
  public static int getsourceMinCount() {
    return 0;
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
  
  public SchemaString newsource() {
    return new SchemaString();
  }
  
  public SchemaString getsourceAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(0, null, "source", paramInt)));
  }
  
  public Node getStartingsourceCursor() throws Exception {
    return getDomFirstChild(0, null, "source");
  }
  
  public Node getAdvancedsourceCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "source", paramNode);
  }
  
  public SchemaString getsourceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getsource() throws Exception {
    return getsourceAt(0);
  }
  
  public void removesourceAt(int paramInt) {
    removeDomChildAt(0, null, "source", paramInt);
  }
  
  public void removesource() {
    removesourceAt(0);
  }
  
  public Node addsource(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(0, null, "source", paramSchemaString.toString());
  }
  
  public Node addsource(String paramString) throws Exception {
    return addsource(new SchemaString(paramString));
  }
  
  public void insertsourceAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(0, null, "source", paramInt, paramSchemaString.toString());
  }
  
  public void insertsourceAt(String paramString, int paramInt) throws Exception {
    insertsourceAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacesourceAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(0, null, "source", paramInt, paramSchemaString.toString());
  }
  
  public void replacesourceAt(String paramString, int paramInt) throws Exception {
    replacesourceAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getstrideMinCount() {
    return 0;
  }
  
  public static int getstrideMaxCount() {
    return 1;
  }
  
  public int getstrideCount() {
    return getDomChildCount(0, null, "stride");
  }
  
  public boolean hasstride() {
    return hasDomChild(0, null, "stride");
  }
  
  public uint newstride() {
    return new uint();
  }
  
  public uint getstrideAt(int paramInt) throws Exception {
    return new uint(getDomNodeValue(getDomChildAt(0, null, "stride", paramInt)));
  }
  
  public Node getStartingstrideCursor() throws Exception {
    return getDomFirstChild(0, null, "stride");
  }
  
  public Node getAdvancedstrideCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "stride", paramNode);
  }
  
  public uint getstrideValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new uint(getDomNodeValue(paramNode));
  }
  
  public uint getstride() throws Exception {
    return getstrideAt(0);
  }
  
  public void removestrideAt(int paramInt) {
    removeDomChildAt(0, null, "stride", paramInt);
  }
  
  public void removestride() {
    removestrideAt(0);
  }
  
  public Node addstride(uint paramuint) {
    return paramuint.isNull() ? null : appendDomChild(0, null, "stride", paramuint.toString());
  }
  
  public Node addstride(String paramString) throws Exception {
    return addstride(new uint(paramString));
  }
  
  public void insertstrideAt(uint paramuint, int paramInt) {
    insertDomChildAt(0, null, "stride", paramInt, paramuint.toString());
  }
  
  public void insertstrideAt(String paramString, int paramInt) throws Exception {
    insertstrideAt(new uint(paramString), paramInt);
  }
  
  public void replacestrideAt(uint paramuint, int paramInt) {
    replaceDomChildAt(0, null, "stride", paramInt, paramuint.toString());
  }
  
  public void replacestrideAt(String paramString, int paramInt) throws Exception {
    replacestrideAt(new uint(paramString), paramInt);
  }
  
  public static int getparamMinCount() {
    return 0;
  }
  
  public static int getparamMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getparamCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "param");
  }
  
  public boolean hasparam() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param");
  }
  
  public paramType3 newparam() {
    return new paramType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "param"));
  }
  
  public paramType3 getparamAt(int paramInt) throws Exception {
    return new paramType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "param", paramInt));
  }
  
  public Node getStartingparamCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param");
  }
  
  public Node getAdvancedparamCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "param", paramNode);
  }
  
  public paramType3 getparamValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new paramType3(paramNode);
  }
  
  public paramType3 getparam() throws Exception {
    return getparamAt(0);
  }
  
  public void removeparamAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "param", paramInt);
  }
  
  public void removeparam() {
    while (hasparam())
      removeparamAt(0); 
  }
  
  public Node addparam(paramType3 paramparamType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "param", paramparamType3);
  }
  
  public void insertparamAt(paramType3 paramparamType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "param", paramInt, paramparamType3);
  }
  
  public void replaceparamAt(paramType3 paramparamType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "param", paramInt, paramparamType3);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\accessorType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */