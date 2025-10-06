package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class gles_texture_unit extends Node {
  public gles_texture_unit(gles_texture_unit paramgles_texture_unit) {
    super(paramgles_texture_unit);
  }
  
  public gles_texture_unit(Node paramNode) {
    super(paramNode);
  }
  
  public gles_texture_unit(Document paramDocument) {
    super(paramDocument);
  }
  
  public gles_texture_unit(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texcoord"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texcoord", node)) {
      internalAdjustPrefix(node, true);
      (new texcoordType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "gles_texture_unit");
  }
  
  public static int getsidMinCount() {
    return 0;
  }
  
  public static int getsidMaxCount() {
    return 1;
  }
  
  public int getsidCount() {
    return getDomChildCount(0, null, "sid");
  }
  
  public boolean hassid() {
    return hasDomChild(0, null, "sid");
  }
  
  public SchemaNCName newsid() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getsidAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "sid", paramInt)));
  }
  
  public Node getStartingsidCursor() throws Exception {
    return getDomFirstChild(0, null, "sid");
  }
  
  public Node getAdvancedsidCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "sid", paramNode);
  }
  
  public SchemaNCName getsidValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getsid() throws Exception {
    return getsidAt(0);
  }
  
  public void removesidAt(int paramInt) {
    removeDomChildAt(0, null, "sid", paramInt);
  }
  
  public void removesid() {
    removesidAt(0);
  }
  
  public Node addsid(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "sid", paramSchemaNCName.toString());
  }
  
  public Node addsid(String paramString) throws Exception {
    return addsid(new SchemaNCName(paramString));
  }
  
  public void insertsidAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "sid", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertsidAt(String paramString, int paramInt) throws Exception {
    insertsidAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacesidAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "sid", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacesidAt(String paramString, int paramInt) throws Exception {
    replacesidAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getsurfaceMinCount() {
    return 0;
  }
  
  public static int getsurfaceMaxCount() {
    return 1;
  }
  
  public int getsurfaceCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "surface");
  }
  
  public boolean hassurface() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface");
  }
  
  public SchemaNCName newsurface() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getsurfaceAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt)));
  }
  
  public Node getStartingsurfaceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface");
  }
  
  public Node getAdvancedsurfaceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramNode);
  }
  
  public SchemaNCName getsurfaceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getsurface() throws Exception {
    return getsurfaceAt(0);
  }
  
  public void removesurfaceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt);
  }
  
  public void removesurface() {
    removesurfaceAt(0);
  }
  
  public Node addsurface(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramSchemaNCName.toString());
  }
  
  public Node addsurface(String paramString) throws Exception {
    return addsurface(new SchemaNCName(paramString));
  }
  
  public void insertsurfaceAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertsurfaceAt(String paramString, int paramInt) throws Exception {
    insertsurfaceAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacesurfaceAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacesurfaceAt(String paramString, int paramInt) throws Exception {
    replacesurfaceAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getsampler_stateMinCount() {
    return 0;
  }
  
  public static int getsampler_stateMaxCount() {
    return 1;
  }
  
  public int getsampler_stateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state");
  }
  
  public boolean hassampler_state() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state");
  }
  
  public SchemaNCName newsampler_state() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getsampler_stateAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state", paramInt)));
  }
  
  public Node getStartingsampler_stateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state");
  }
  
  public Node getAdvancedsampler_stateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state", paramNode);
  }
  
  public SchemaNCName getsampler_stateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getsampler_state() throws Exception {
    return getsampler_stateAt(0);
  }
  
  public void removesampler_stateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state", paramInt);
  }
  
  public void removesampler_state() {
    removesampler_stateAt(0);
  }
  
  public Node addsampler_state(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state", paramSchemaNCName.toString());
  }
  
  public Node addsampler_state(String paramString) throws Exception {
    return addsampler_state(new SchemaNCName(paramString));
  }
  
  public void insertsampler_stateAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertsampler_stateAt(String paramString, int paramInt) throws Exception {
    insertsampler_stateAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacesampler_stateAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler_state", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacesampler_stateAt(String paramString, int paramInt) throws Exception {
    replacesampler_stateAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int gettexcoordMinCount() {
    return 0;
  }
  
  public static int gettexcoordMaxCount() {
    return 1;
  }
  
  public int gettexcoordCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texcoord");
  }
  
  public boolean hastexcoord() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texcoord");
  }
  
  public texcoordType newtexcoord() {
    return new texcoordType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texcoord"));
  }
  
  public texcoordType gettexcoordAt(int paramInt) throws Exception {
    return new texcoordType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texcoord", paramInt));
  }
  
  public Node getStartingtexcoordCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texcoord");
  }
  
  public Node getAdvancedtexcoordCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texcoord", paramNode);
  }
  
  public texcoordType gettexcoordValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texcoordType(paramNode);
  }
  
  public texcoordType gettexcoord() throws Exception {
    return gettexcoordAt(0);
  }
  
  public void removetexcoordAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texcoord", paramInt);
  }
  
  public void removetexcoord() {
    removetexcoordAt(0);
  }
  
  public Node addtexcoord(texcoordType paramtexcoordType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texcoord", paramtexcoordType);
  }
  
  public void inserttexcoordAt(texcoordType paramtexcoordType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texcoord", paramInt, paramtexcoordType);
  }
  
  public void replacetexcoordAt(texcoordType paramtexcoordType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texcoord", paramInt, paramtexcoordType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_texture_unit.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */