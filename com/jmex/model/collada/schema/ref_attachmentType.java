package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class ref_attachmentType extends Node {
  public ref_attachmentType(ref_attachmentType paramref_attachmentType) {
    super(paramref_attachmentType);
  }
  
  public ref_attachmentType(Node paramNode) {
    super(paramNode);
  }
  
  public ref_attachmentType(Document paramDocument) {
    super(paramDocument);
  }
  
  public ref_attachmentType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "rigid_body"); node != null; node = getDomNextChild(0, null, "rigid_body", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", node)) {
      internalAdjustPrefix(node, true);
      (new rotateType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "ref_attachment");
  }
  
  public static int getrigid_bodyMinCount() {
    return 0;
  }
  
  public static int getrigid_bodyMaxCount() {
    return 1;
  }
  
  public int getrigid_bodyCount() {
    return getDomChildCount(0, null, "rigid_body");
  }
  
  public boolean hasrigid_body() {
    return hasDomChild(0, null, "rigid_body");
  }
  
  public SchemaString newrigid_body() {
    return new SchemaString();
  }
  
  public SchemaString getrigid_bodyAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(0, null, "rigid_body", paramInt)));
  }
  
  public Node getStartingrigid_bodyCursor() throws Exception {
    return getDomFirstChild(0, null, "rigid_body");
  }
  
  public Node getAdvancedrigid_bodyCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "rigid_body", paramNode);
  }
  
  public SchemaString getrigid_bodyValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getrigid_body() throws Exception {
    return getrigid_bodyAt(0);
  }
  
  public void removerigid_bodyAt(int paramInt) {
    removeDomChildAt(0, null, "rigid_body", paramInt);
  }
  
  public void removerigid_body() {
    removerigid_bodyAt(0);
  }
  
  public Node addrigid_body(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(0, null, "rigid_body", paramSchemaString.toString());
  }
  
  public Node addrigid_body(String paramString) throws Exception {
    return addrigid_body(new SchemaString(paramString));
  }
  
  public void insertrigid_bodyAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(0, null, "rigid_body", paramInt, paramSchemaString.toString());
  }
  
  public void insertrigid_bodyAt(String paramString, int paramInt) throws Exception {
    insertrigid_bodyAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacerigid_bodyAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(0, null, "rigid_body", paramInt, paramSchemaString.toString());
  }
  
  public void replacerigid_bodyAt(String paramString, int paramInt) throws Exception {
    replacerigid_bodyAt(new SchemaString(paramString), paramInt);
  }
  
  public static int gettranslateMinCount() {
    return 1;
  }
  
  public static int gettranslateMaxCount() {
    return 1;
  }
  
  public int gettranslateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public boolean hastranslate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public TargetableFloat3 newtranslate() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "translate"));
  }
  
  public TargetableFloat3 gettranslateAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt));
  }
  
  public Node getStartingtranslateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public Node getAdvancedtranslateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramNode);
  }
  
  public TargetableFloat3 gettranslateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 gettranslate() throws Exception {
    return gettranslateAt(0);
  }
  
  public void removetranslateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt);
  }
  
  public void removetranslate() {
    removetranslateAt(0);
  }
  
  public Node addtranslate(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "translate", paramTargetableFloat3);
  }
  
  public void inserttranslateAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt, paramTargetableFloat3);
  }
  
  public void replacetranslateAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt, paramTargetableFloat3);
  }
  
  public static int getrotateMinCount() {
    return 1;
  }
  
  public static int getrotateMaxCount() {
    return 1;
  }
  
  public int getrotateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public boolean hasrotate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public rotateType newrotate() {
    return new rotateType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "rotate"));
  }
  
  public rotateType getrotateAt(int paramInt) throws Exception {
    return new rotateType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt));
  }
  
  public Node getStartingrotateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public Node getAdvancedrotateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramNode);
  }
  
  public rotateType getrotateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new rotateType(paramNode);
  }
  
  public rotateType getrotate() throws Exception {
    return getrotateAt(0);
  }
  
  public void removerotateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt);
  }
  
  public void removerotate() {
    removerotateAt(0);
  }
  
  public Node addrotate(rotateType paramrotateType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramrotateType);
  }
  
  public void insertrotateAt(rotateType paramrotateType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt, paramrotateType);
  }
  
  public void replacerotateAt(rotateType paramrotateType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt, paramrotateType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\ref_attachmentType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */