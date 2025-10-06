package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaDouble;
import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class animation_clipType extends Node {
  public animation_clipType(animation_clipType paramanimation_clipType) {
    super(paramanimation_clipType);
  }
  
  public animation_clipType(Node paramNode) {
    super(paramNode);
  }
  
  public animation_clipType(Document paramDocument) {
    super(paramDocument);
  }
  
  public animation_clipType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "start"); node != null; node = getDomNextChild(0, null, "start", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "end"); node != null; node = getDomNextChild(0, null, "end", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", node)) {
      internalAdjustPrefix(node, true);
      (new assetType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_animation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_animation", node)) {
      internalAdjustPrefix(node, true);
      (new InstanceWithExtra(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "animation_clip");
  }
  
  public static int getidMinCount() {
    return 0;
  }
  
  public static int getidMaxCount() {
    return 1;
  }
  
  public int getidCount() {
    return getDomChildCount(0, null, "id");
  }
  
  public boolean hasid() {
    return hasDomChild(0, null, "id");
  }
  
  public SchemaID newid() {
    return new SchemaID();
  }
  
  public SchemaID getidAt(int paramInt) throws Exception {
    return new SchemaID(getDomNodeValue(getDomChildAt(0, null, "id", paramInt)));
  }
  
  public Node getStartingidCursor() throws Exception {
    return getDomFirstChild(0, null, "id");
  }
  
  public Node getAdvancedidCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "id", paramNode);
  }
  
  public SchemaID getidValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaID(getDomNodeValue(paramNode));
  }
  
  public SchemaID getid() throws Exception {
    return getidAt(0);
  }
  
  public void removeidAt(int paramInt) {
    removeDomChildAt(0, null, "id", paramInt);
  }
  
  public void removeid() {
    removeidAt(0);
  }
  
  public Node addid(SchemaID paramSchemaID) {
    return paramSchemaID.isNull() ? null : appendDomChild(0, null, "id", paramSchemaID.toString());
  }
  
  public Node addid(String paramString) throws Exception {
    return addid(new SchemaID(paramString));
  }
  
  public void insertidAt(SchemaID paramSchemaID, int paramInt) {
    insertDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void insertidAt(String paramString, int paramInt) throws Exception {
    insertidAt(new SchemaID(paramString), paramInt);
  }
  
  public void replaceidAt(SchemaID paramSchemaID, int paramInt) {
    replaceDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void replaceidAt(String paramString, int paramInt) throws Exception {
    replaceidAt(new SchemaID(paramString), paramInt);
  }
  
  public static int getnameMinCount() {
    return 0;
  }
  
  public static int getnameMaxCount() {
    return 1;
  }
  
  public int getnameCount() {
    return getDomChildCount(0, null, "name");
  }
  
  public boolean hasname() {
    return hasDomChild(0, null, "name");
  }
  
  public SchemaNCName newname() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getnameAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "name", paramInt)));
  }
  
  public Node getStartingnameCursor() throws Exception {
    return getDomFirstChild(0, null, "name");
  }
  
  public Node getAdvancednameCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "name", paramNode);
  }
  
  public SchemaNCName getnameValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getname() throws Exception {
    return getnameAt(0);
  }
  
  public void removenameAt(int paramInt) {
    removeDomChildAt(0, null, "name", paramInt);
  }
  
  public void removename() {
    removenameAt(0);
  }
  
  public Node addname(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "name", paramSchemaNCName.toString());
  }
  
  public Node addname(String paramString) throws Exception {
    return addname(new SchemaNCName(paramString));
  }
  
  public void insertnameAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "name", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertnameAt(String paramString, int paramInt) throws Exception {
    insertnameAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacenameAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "name", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacenameAt(String paramString, int paramInt) throws Exception {
    replacenameAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getstartMinCount() {
    return 0;
  }
  
  public static int getstartMaxCount() {
    return 1;
  }
  
  public int getstartCount() {
    return getDomChildCount(0, null, "start");
  }
  
  public boolean hasstart() {
    return hasDomChild(0, null, "start");
  }
  
  public SchemaDouble newstart() {
    return new SchemaDouble();
  }
  
  public SchemaDouble getstartAt(int paramInt) throws Exception {
    return new SchemaDouble(getDomNodeValue(getDomChildAt(0, null, "start", paramInt)));
  }
  
  public Node getStartingstartCursor() throws Exception {
    return getDomFirstChild(0, null, "start");
  }
  
  public Node getAdvancedstartCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "start", paramNode);
  }
  
  public SchemaDouble getstartValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaDouble(getDomNodeValue(paramNode));
  }
  
  public SchemaDouble getstart() throws Exception {
    return getstartAt(0);
  }
  
  public void removestartAt(int paramInt) {
    removeDomChildAt(0, null, "start", paramInt);
  }
  
  public void removestart() {
    removestartAt(0);
  }
  
  public Node addstart(SchemaDouble paramSchemaDouble) {
    return paramSchemaDouble.isNull() ? null : appendDomChild(0, null, "start", paramSchemaDouble.toString());
  }
  
  public Node addstart(String paramString) throws Exception {
    return addstart(new SchemaDouble(paramString));
  }
  
  public void insertstartAt(SchemaDouble paramSchemaDouble, int paramInt) {
    insertDomChildAt(0, null, "start", paramInt, paramSchemaDouble.toString());
  }
  
  public void insertstartAt(String paramString, int paramInt) throws Exception {
    insertstartAt(new SchemaDouble(paramString), paramInt);
  }
  
  public void replacestartAt(SchemaDouble paramSchemaDouble, int paramInt) {
    replaceDomChildAt(0, null, "start", paramInt, paramSchemaDouble.toString());
  }
  
  public void replacestartAt(String paramString, int paramInt) throws Exception {
    replacestartAt(new SchemaDouble(paramString), paramInt);
  }
  
  public static int getendMinCount() {
    return 0;
  }
  
  public static int getendMaxCount() {
    return 1;
  }
  
  public int getendCount() {
    return getDomChildCount(0, null, "end");
  }
  
  public boolean hasend() {
    return hasDomChild(0, null, "end");
  }
  
  public SchemaDouble newend() {
    return new SchemaDouble();
  }
  
  public SchemaDouble getendAt(int paramInt) throws Exception {
    return new SchemaDouble(getDomNodeValue(getDomChildAt(0, null, "end", paramInt)));
  }
  
  public Node getStartingendCursor() throws Exception {
    return getDomFirstChild(0, null, "end");
  }
  
  public Node getAdvancedendCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "end", paramNode);
  }
  
  public SchemaDouble getendValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaDouble(getDomNodeValue(paramNode));
  }
  
  public SchemaDouble getend() throws Exception {
    return getendAt(0);
  }
  
  public void removeendAt(int paramInt) {
    removeDomChildAt(0, null, "end", paramInt);
  }
  
  public void removeend() {
    removeendAt(0);
  }
  
  public Node addend(SchemaDouble paramSchemaDouble) {
    return paramSchemaDouble.isNull() ? null : appendDomChild(0, null, "end", paramSchemaDouble.toString());
  }
  
  public Node addend(String paramString) throws Exception {
    return addend(new SchemaDouble(paramString));
  }
  
  public void insertendAt(SchemaDouble paramSchemaDouble, int paramInt) {
    insertDomChildAt(0, null, "end", paramInt, paramSchemaDouble.toString());
  }
  
  public void insertendAt(String paramString, int paramInt) throws Exception {
    insertendAt(new SchemaDouble(paramString), paramInt);
  }
  
  public void replaceendAt(SchemaDouble paramSchemaDouble, int paramInt) {
    replaceDomChildAt(0, null, "end", paramInt, paramSchemaDouble.toString());
  }
  
  public void replaceendAt(String paramString, int paramInt) throws Exception {
    replaceendAt(new SchemaDouble(paramString), paramInt);
  }
  
  public static int getassetMinCount() {
    return 0;
  }
  
  public static int getassetMaxCount() {
    return 1;
  }
  
  public int getassetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public boolean hasasset() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public assetType newasset() {
    return new assetType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "asset"));
  }
  
  public assetType getassetAt(int paramInt) throws Exception {
    return new assetType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt));
  }
  
  public Node getStartingassetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public Node getAdvancedassetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramNode);
  }
  
  public assetType getassetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new assetType(paramNode);
  }
  
  public assetType getasset() throws Exception {
    return getassetAt(0);
  }
  
  public void removeassetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt);
  }
  
  public void removeasset() {
    removeassetAt(0);
  }
  
  public Node addasset(assetType paramassetType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "asset", paramassetType);
  }
  
  public void insertassetAt(assetType paramassetType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt, paramassetType);
  }
  
  public void replaceassetAt(assetType paramassetType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt, paramassetType);
  }
  
  public static int getinstance_animationMinCount() {
    return 1;
  }
  
  public static int getinstance_animationMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_animationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_animation");
  }
  
  public boolean hasinstance_animation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_animation");
  }
  
  public InstanceWithExtra newinstance_animation() {
    return new InstanceWithExtra(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_animation"));
  }
  
  public InstanceWithExtra getinstance_animationAt(int paramInt) throws Exception {
    return new InstanceWithExtra(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_animation", paramInt));
  }
  
  public Node getStartinginstance_animationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_animation");
  }
  
  public Node getAdvancedinstance_animationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_animation", paramNode);
  }
  
  public InstanceWithExtra getinstance_animationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InstanceWithExtra(paramNode);
  }
  
  public InstanceWithExtra getinstance_animation() throws Exception {
    return getinstance_animationAt(0);
  }
  
  public void removeinstance_animationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_animation", paramInt);
  }
  
  public void removeinstance_animation() {
    while (hasinstance_animation())
      removeinstance_animationAt(0); 
  }
  
  public Node addinstance_animation(InstanceWithExtra paramInstanceWithExtra) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_animation", paramInstanceWithExtra);
  }
  
  public void insertinstance_animationAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_animation", paramInt, paramInstanceWithExtra);
  }
  
  public void replaceinstance_animationAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_animation", paramInt, paramInstanceWithExtra);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\animation_clipType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */