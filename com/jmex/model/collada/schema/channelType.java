package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaToken;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class channelType extends Node {
  public channelType(channelType paramchannelType) {
    super(paramchannelType);
  }
  
  public channelType(Node paramNode) {
    super(paramNode);
  }
  
  public channelType(Document paramDocument) {
    super(paramDocument);
  }
  
  public channelType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "source"); node != null; node = getDomNextChild(0, null, "source", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "target"); node != null; node = getDomNextChild(0, null, "target", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "channel");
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
  
  public static int gettargetMinCount() {
    return 1;
  }
  
  public static int gettargetMaxCount() {
    return 1;
  }
  
  public int gettargetCount() {
    return getDomChildCount(0, null, "target");
  }
  
  public boolean hastarget() {
    return hasDomChild(0, null, "target");
  }
  
  public SchemaToken newtarget() {
    return new SchemaToken();
  }
  
  public SchemaToken gettargetAt(int paramInt) throws Exception {
    return new SchemaToken(getDomNodeValue(getDomChildAt(0, null, "target", paramInt)));
  }
  
  public Node getStartingtargetCursor() throws Exception {
    return getDomFirstChild(0, null, "target");
  }
  
  public Node getAdvancedtargetCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "target", paramNode);
  }
  
  public SchemaToken gettargetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaToken(getDomNodeValue(paramNode));
  }
  
  public SchemaToken gettarget() throws Exception {
    return gettargetAt(0);
  }
  
  public void removetargetAt(int paramInt) {
    removeDomChildAt(0, null, "target", paramInt);
  }
  
  public void removetarget() {
    removetargetAt(0);
  }
  
  public Node addtarget(SchemaToken paramSchemaToken) {
    return paramSchemaToken.isNull() ? null : appendDomChild(0, null, "target", paramSchemaToken.toString());
  }
  
  public Node addtarget(String paramString) throws Exception {
    return addtarget(new SchemaToken(paramString));
  }
  
  public void inserttargetAt(SchemaToken paramSchemaToken, int paramInt) {
    insertDomChildAt(0, null, "target", paramInt, paramSchemaToken.toString());
  }
  
  public void inserttargetAt(String paramString, int paramInt) throws Exception {
    inserttargetAt(new SchemaToken(paramString), paramInt);
  }
  
  public void replacetargetAt(SchemaToken paramSchemaToken, int paramInt) {
    replaceDomChildAt(0, null, "target", paramInt, paramSchemaToken.toString());
  }
  
  public void replacetargetAt(String paramString, int paramInt) throws Exception {
    replacetargetAt(new SchemaToken(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\channelType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */