package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class textureType extends Node {
  public textureType(textureType paramtextureType) {
    super(paramtextureType);
  }
  
  public textureType(Node paramNode) {
    super(paramNode);
  }
  
  public textureType(Document paramDocument) {
    super(paramDocument);
  }
  
  public textureType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "texture"); node != null; node = getDomNextChild(0, null, "texture", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "texcoord"); node != null; node = getDomNextChild(0, null, "texcoord", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "texture");
  }
  
  public static int gettextureMinCount() {
    return 1;
  }
  
  public static int gettextureMaxCount() {
    return 1;
  }
  
  public int gettextureCount() {
    return getDomChildCount(0, null, "texture");
  }
  
  public boolean hastexture() {
    return hasDomChild(0, null, "texture");
  }
  
  public SchemaNCName newtexture() {
    return new SchemaNCName();
  }
  
  public SchemaNCName gettextureAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "texture", paramInt)));
  }
  
  public Node getStartingtextureCursor() throws Exception {
    return getDomFirstChild(0, null, "texture");
  }
  
  public Node getAdvancedtextureCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "texture", paramNode);
  }
  
  public SchemaNCName gettextureValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName gettexture() throws Exception {
    return gettextureAt(0);
  }
  
  public void removetextureAt(int paramInt) {
    removeDomChildAt(0, null, "texture", paramInt);
  }
  
  public void removetexture() {
    removetextureAt(0);
  }
  
  public Node addtexture(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "texture", paramSchemaNCName.toString());
  }
  
  public Node addtexture(String paramString) throws Exception {
    return addtexture(new SchemaNCName(paramString));
  }
  
  public void inserttextureAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "texture", paramInt, paramSchemaNCName.toString());
  }
  
  public void inserttextureAt(String paramString, int paramInt) throws Exception {
    inserttextureAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacetextureAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "texture", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacetextureAt(String paramString, int paramInt) throws Exception {
    replacetextureAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int gettexcoordMinCount() {
    return 1;
  }
  
  public static int gettexcoordMaxCount() {
    return 1;
  }
  
  public int gettexcoordCount() {
    return getDomChildCount(0, null, "texcoord");
  }
  
  public boolean hastexcoord() {
    return hasDomChild(0, null, "texcoord");
  }
  
  public SchemaNCName newtexcoord() {
    return new SchemaNCName();
  }
  
  public SchemaNCName gettexcoordAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "texcoord", paramInt)));
  }
  
  public Node getStartingtexcoordCursor() throws Exception {
    return getDomFirstChild(0, null, "texcoord");
  }
  
  public Node getAdvancedtexcoordCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "texcoord", paramNode);
  }
  
  public SchemaNCName gettexcoordValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName gettexcoord() throws Exception {
    return gettexcoordAt(0);
  }
  
  public void removetexcoordAt(int paramInt) {
    removeDomChildAt(0, null, "texcoord", paramInt);
  }
  
  public void removetexcoord() {
    removetexcoordAt(0);
  }
  
  public Node addtexcoord(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "texcoord", paramSchemaNCName.toString());
  }
  
  public Node addtexcoord(String paramString) throws Exception {
    return addtexcoord(new SchemaNCName(paramString));
  }
  
  public void inserttexcoordAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "texcoord", paramInt, paramSchemaNCName.toString());
  }
  
  public void inserttexcoordAt(String paramString, int paramInt) throws Exception {
    inserttexcoordAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacetexcoordAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "texcoord", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacetexcoordAt(String paramString, int paramInt) throws Exception {
    replacetexcoordAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getextraMinCount() {
    return 0;
  }
  
  public static int getextraMaxCount() {
    return 1;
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\textureType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */