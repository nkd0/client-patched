package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class animationType extends Node {
  public animationType(animationType paramanimationType) {
    super(paramanimationType);
  }
  
  public animationType(Node paramNode) {
    super(paramNode);
  }
  
  public animationType(Document paramDocument) {
    super(paramDocument);
  }
  
  public animationType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", node)) {
      internalAdjustPrefix(node, true);
      (new assetType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", node)) {
      internalAdjustPrefix(node, true);
      (new sourceType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler", node)) {
      internalAdjustPrefix(node, true);
      (new samplerType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channel"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channel", node)) {
      internalAdjustPrefix(node, true);
      (new channelType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "animation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "animation", node)) {
      internalAdjustPrefix(node, true);
      (new animationType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "animation");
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
  
  public static int getsourceMinCount() {
    return 1;
  }
  
  public static int getsourceMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getsourceCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public boolean hassource() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public sourceType newsource() {
    return new sourceType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "source"));
  }
  
  public sourceType getsourceAt(int paramInt) throws Exception {
    return new sourceType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt));
  }
  
  public Node getStartingsourceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public Node getAdvancedsourceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramNode);
  }
  
  public sourceType getsourceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sourceType(paramNode);
  }
  
  public sourceType getsource() throws Exception {
    return getsourceAt(0);
  }
  
  public void removesourceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt);
  }
  
  public void removesource() {
    while (hassource())
      removesourceAt(0); 
  }
  
  public Node addsource(sourceType paramsourceType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "source", paramsourceType);
  }
  
  public void insertsourceAt(sourceType paramsourceType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "source", paramInt, paramsourceType);
  }
  
  public void replacesourceAt(sourceType paramsourceType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "source", paramInt, paramsourceType);
  }
  
  public static int getsamplerMinCount() {
    return 1;
  }
  
  public static int getsamplerMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getsamplerCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler");
  }
  
  public boolean hassampler() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler");
  }
  
  public samplerType newsampler() {
    return new samplerType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sampler"));
  }
  
  public samplerType getsamplerAt(int paramInt) throws Exception {
    return new samplerType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler", paramInt));
  }
  
  public Node getStartingsamplerCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler");
  }
  
  public Node getAdvancedsamplerCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler", paramNode);
  }
  
  public samplerType getsamplerValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new samplerType(paramNode);
  }
  
  public samplerType getsampler() throws Exception {
    return getsamplerAt(0);
  }
  
  public void removesamplerAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler", paramInt);
  }
  
  public void removesampler() {
    while (hassampler())
      removesamplerAt(0); 
  }
  
  public Node addsampler(samplerType paramsamplerType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sampler", paramsamplerType);
  }
  
  public void insertsamplerAt(samplerType paramsamplerType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler", paramInt, paramsamplerType);
  }
  
  public void replacesamplerAt(samplerType paramsamplerType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler", paramInt, paramsamplerType);
  }
  
  public static int getchannelMinCount() {
    return 1;
  }
  
  public static int getchannelMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getchannelCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "channel");
  }
  
  public boolean haschannel() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channel");
  }
  
  public channelType newchannel() {
    return new channelType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "channel"));
  }
  
  public channelType getchannelAt(int paramInt) throws Exception {
    return new channelType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "channel", paramInt));
  }
  
  public Node getStartingchannelCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channel");
  }
  
  public Node getAdvancedchannelCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channel", paramNode);
  }
  
  public channelType getchannelValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new channelType(paramNode);
  }
  
  public channelType getchannel() throws Exception {
    return getchannelAt(0);
  }
  
  public void removechannelAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "channel", paramInt);
  }
  
  public void removechannel() {
    while (haschannel())
      removechannelAt(0); 
  }
  
  public Node addchannel(channelType paramchannelType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "channel", paramchannelType);
  }
  
  public void insertchannelAt(channelType paramchannelType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "channel", paramInt, paramchannelType);
  }
  
  public void replacechannelAt(channelType paramchannelType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "channel", paramInt, paramchannelType);
  }
  
  public static int getanimationMinCount() {
    return 0;
  }
  
  public static int getanimationMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getanimationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "animation");
  }
  
  public boolean hasanimation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "animation");
  }
  
  public animationType newanimation() {
    return new animationType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "animation"));
  }
  
  public animationType getanimationAt(int paramInt) throws Exception {
    return new animationType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "animation", paramInt));
  }
  
  public Node getStartinganimationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "animation");
  }
  
  public Node getAdvancedanimationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "animation", paramNode);
  }
  
  public animationType getanimationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new animationType(paramNode);
  }
  
  public animationType getanimation() throws Exception {
    return getanimationAt(0);
  }
  
  public void removeanimationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "animation", paramInt);
  }
  
  public void removeanimation() {
    while (hasanimation())
      removeanimationAt(0); 
  }
  
  public Node addanimation(animationType paramanimationType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "animation", paramanimationType);
  }
  
  public void insertanimationAt(animationType paramanimationType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "animation", paramInt, paramanimationType);
  }
  
  public void replaceanimationAt(animationType paramanimationType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "animation", paramInt, paramanimationType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\animationType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */