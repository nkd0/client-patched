package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class morphType extends Node {
  public morphType(morphType parammorphType) {
    super(parammorphType);
  }
  
  public morphType(Node paramNode) {
    super(paramNode);
  }
  
  public morphType(Document paramDocument) {
    super(paramDocument);
  }
  
  public morphType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "method"); node != null; node = getDomNextChild(0, null, "method", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "source"); node != null; node = getDomNextChild(0, null, "source", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", node)) {
      internalAdjustPrefix(node, true);
      (new sourceType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "targets"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "targets", node)) {
      internalAdjustPrefix(node, true);
      (new targetsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "morph");
  }
  
  public static int getmethodMinCount() {
    return 0;
  }
  
  public static int getmethodMaxCount() {
    return 1;
  }
  
  public int getmethodCount() {
    return getDomChildCount(0, null, "method");
  }
  
  public boolean hasmethod() {
    return hasDomChild(0, null, "method");
  }
  
  public MorphMethodType newmethod() {
    return new MorphMethodType();
  }
  
  public MorphMethodType getmethodAt(int paramInt) throws Exception {
    return new MorphMethodType(getDomNodeValue(getDomChildAt(0, null, "method", paramInt)));
  }
  
  public Node getStartingmethodCursor() throws Exception {
    return getDomFirstChild(0, null, "method");
  }
  
  public Node getAdvancedmethodCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "method", paramNode);
  }
  
  public MorphMethodType getmethodValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new MorphMethodType(getDomNodeValue(paramNode));
  }
  
  public MorphMethodType getmethod() throws Exception {
    return getmethodAt(0);
  }
  
  public void removemethodAt(int paramInt) {
    removeDomChildAt(0, null, "method", paramInt);
  }
  
  public void removemethod() {
    removemethodAt(0);
  }
  
  public Node addmethod(MorphMethodType paramMorphMethodType) {
    return paramMorphMethodType.isNull() ? null : appendDomChild(0, null, "method", paramMorphMethodType.toString());
  }
  
  public Node addmethod(String paramString) throws Exception {
    return addmethod(new MorphMethodType(paramString));
  }
  
  public void insertmethodAt(MorphMethodType paramMorphMethodType, int paramInt) {
    insertDomChildAt(0, null, "method", paramInt, paramMorphMethodType.toString());
  }
  
  public void insertmethodAt(String paramString, int paramInt) throws Exception {
    insertmethodAt(new MorphMethodType(paramString), paramInt);
  }
  
  public void replacemethodAt(MorphMethodType paramMorphMethodType, int paramInt) {
    replaceDomChildAt(0, null, "method", paramInt, paramMorphMethodType.toString());
  }
  
  public void replacemethodAt(String paramString, int paramInt) throws Exception {
    replacemethodAt(new MorphMethodType(paramString), paramInt);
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
  
  public static int getsource2MinCount() {
    return 2;
  }
  
  public static int getsource2MaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getsource2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public boolean hassource2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public sourceType newsource2() {
    return new sourceType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "source"));
  }
  
  public sourceType getsource2At(int paramInt) throws Exception {
    return new sourceType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt));
  }
  
  public Node getStartingsource2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public Node getAdvancedsource2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramNode);
  }
  
  public sourceType getsource2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sourceType(paramNode);
  }
  
  public sourceType getsource2() throws Exception {
    return getsource2At(0);
  }
  
  public void removesource2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt);
  }
  
  public void removesource2() {
    while (hassource2())
      removesource2At(0); 
  }
  
  public Node addsource2(sourceType paramsourceType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "source", paramsourceType);
  }
  
  public void insertsource2At(sourceType paramsourceType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "source", paramInt, paramsourceType);
  }
  
  public void replacesource2At(sourceType paramsourceType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "source", paramInt, paramsourceType);
  }
  
  public static int gettargetsMinCount() {
    return 1;
  }
  
  public static int gettargetsMaxCount() {
    return 1;
  }
  
  public int gettargetsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "targets");
  }
  
  public boolean hastargets() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "targets");
  }
  
  public targetsType newtargets() {
    return new targetsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "targets"));
  }
  
  public targetsType gettargetsAt(int paramInt) throws Exception {
    return new targetsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "targets", paramInt));
  }
  
  public Node getStartingtargetsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "targets");
  }
  
  public Node getAdvancedtargetsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "targets", paramNode);
  }
  
  public targetsType gettargetsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new targetsType(paramNode);
  }
  
  public targetsType gettargets() throws Exception {
    return gettargetsAt(0);
  }
  
  public void removetargetsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "targets", paramInt);
  }
  
  public void removetargets() {
    removetargetsAt(0);
  }
  
  public Node addtargets(targetsType paramtargetsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "targets", paramtargetsType);
  }
  
  public void inserttargetsAt(targetsType paramtargetsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "targets", paramInt, paramtargetsType);
  }
  
  public void replacetargetsAt(targetsType paramtargetsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "targets", paramInt, paramtargetsType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\morphType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */