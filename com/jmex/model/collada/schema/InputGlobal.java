package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class InputGlobal extends Node {
  public InputGlobal(InputGlobal paramInputGlobal) {
    super(paramInputGlobal);
  }
  
  public InputGlobal(Node paramNode) {
    super(paramNode);
  }
  
  public InputGlobal(Document paramDocument) {
    super(paramDocument);
  }
  
  public InputGlobal(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "semantic"); node != null; node = getDomNextChild(0, null, "semantic", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "source"); node != null; node = getDomNextChild(0, null, "source", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "InputGlobal");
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
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\InputGlobal.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */