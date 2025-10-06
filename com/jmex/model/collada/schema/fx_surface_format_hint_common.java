package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_surface_format_hint_common extends Node {
  public fx_surface_format_hint_common(fx_surface_format_hint_common paramfx_surface_format_hint_common) {
    super(paramfx_surface_format_hint_common);
  }
  
  public fx_surface_format_hint_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_surface_format_hint_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_surface_format_hint_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channels"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channels", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "range"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "range", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "precision"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "precision", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "option"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "option", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_surface_format_hint_common");
  }
  
  public static int getchannelsMinCount() {
    return 1;
  }
  
  public static int getchannelsMaxCount() {
    return 1;
  }
  
  public int getchannelsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "channels");
  }
  
  public boolean haschannels() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channels");
  }
  
  public fx_surface_format_hint_channels_enum newchannels() {
    return new fx_surface_format_hint_channels_enum();
  }
  
  public fx_surface_format_hint_channels_enum getchannelsAt(int paramInt) throws Exception {
    return new fx_surface_format_hint_channels_enum(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "channels", paramInt)));
  }
  
  public Node getStartingchannelsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channels");
  }
  
  public Node getAdvancedchannelsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channels", paramNode);
  }
  
  public fx_surface_format_hint_channels_enum getchannelsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_format_hint_channels_enum(getDomNodeValue(paramNode));
  }
  
  public fx_surface_format_hint_channels_enum getchannels() throws Exception {
    return getchannelsAt(0);
  }
  
  public void removechannelsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "channels", paramInt);
  }
  
  public void removechannels() {
    removechannelsAt(0);
  }
  
  public Node addchannels(fx_surface_format_hint_channels_enum paramfx_surface_format_hint_channels_enum) {
    return paramfx_surface_format_hint_channels_enum.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "channels", paramfx_surface_format_hint_channels_enum.toString());
  }
  
  public Node addchannels(String paramString) throws Exception {
    return addchannels(new fx_surface_format_hint_channels_enum(paramString));
  }
  
  public void insertchannelsAt(fx_surface_format_hint_channels_enum paramfx_surface_format_hint_channels_enum, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "channels", paramInt, paramfx_surface_format_hint_channels_enum.toString());
  }
  
  public void insertchannelsAt(String paramString, int paramInt) throws Exception {
    insertchannelsAt(new fx_surface_format_hint_channels_enum(paramString), paramInt);
  }
  
  public void replacechannelsAt(fx_surface_format_hint_channels_enum paramfx_surface_format_hint_channels_enum, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "channels", paramInt, paramfx_surface_format_hint_channels_enum.toString());
  }
  
  public void replacechannelsAt(String paramString, int paramInt) throws Exception {
    replacechannelsAt(new fx_surface_format_hint_channels_enum(paramString), paramInt);
  }
  
  public static int getrangeMinCount() {
    return 1;
  }
  
  public static int getrangeMaxCount() {
    return 1;
  }
  
  public int getrangeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "range");
  }
  
  public boolean hasrange() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "range");
  }
  
  public fx_surface_format_hint_range_enum newrange() {
    return new fx_surface_format_hint_range_enum();
  }
  
  public fx_surface_format_hint_range_enum getrangeAt(int paramInt) throws Exception {
    return new fx_surface_format_hint_range_enum(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "range", paramInt)));
  }
  
  public Node getStartingrangeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "range");
  }
  
  public Node getAdvancedrangeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "range", paramNode);
  }
  
  public fx_surface_format_hint_range_enum getrangeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_format_hint_range_enum(getDomNodeValue(paramNode));
  }
  
  public fx_surface_format_hint_range_enum getrange() throws Exception {
    return getrangeAt(0);
  }
  
  public void removerangeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "range", paramInt);
  }
  
  public void removerange() {
    removerangeAt(0);
  }
  
  public Node addrange(fx_surface_format_hint_range_enum paramfx_surface_format_hint_range_enum) {
    return paramfx_surface_format_hint_range_enum.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "range", paramfx_surface_format_hint_range_enum.toString());
  }
  
  public Node addrange(String paramString) throws Exception {
    return addrange(new fx_surface_format_hint_range_enum(paramString));
  }
  
  public void insertrangeAt(fx_surface_format_hint_range_enum paramfx_surface_format_hint_range_enum, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "range", paramInt, paramfx_surface_format_hint_range_enum.toString());
  }
  
  public void insertrangeAt(String paramString, int paramInt) throws Exception {
    insertrangeAt(new fx_surface_format_hint_range_enum(paramString), paramInt);
  }
  
  public void replacerangeAt(fx_surface_format_hint_range_enum paramfx_surface_format_hint_range_enum, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "range", paramInt, paramfx_surface_format_hint_range_enum.toString());
  }
  
  public void replacerangeAt(String paramString, int paramInt) throws Exception {
    replacerangeAt(new fx_surface_format_hint_range_enum(paramString), paramInt);
  }
  
  public static int getprecisionMinCount() {
    return 0;
  }
  
  public static int getprecisionMaxCount() {
    return 1;
  }
  
  public int getprecisionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "precision");
  }
  
  public boolean hasprecision() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "precision");
  }
  
  public fx_surface_format_hint_precision_enum newprecision() {
    return new fx_surface_format_hint_precision_enum();
  }
  
  public fx_surface_format_hint_precision_enum getprecisionAt(int paramInt) throws Exception {
    return new fx_surface_format_hint_precision_enum(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "precision", paramInt)));
  }
  
  public Node getStartingprecisionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "precision");
  }
  
  public Node getAdvancedprecisionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "precision", paramNode);
  }
  
  public fx_surface_format_hint_precision_enum getprecisionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_format_hint_precision_enum(getDomNodeValue(paramNode));
  }
  
  public fx_surface_format_hint_precision_enum getprecision() throws Exception {
    return getprecisionAt(0);
  }
  
  public void removeprecisionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "precision", paramInt);
  }
  
  public void removeprecision() {
    removeprecisionAt(0);
  }
  
  public Node addprecision(fx_surface_format_hint_precision_enum paramfx_surface_format_hint_precision_enum) {
    return paramfx_surface_format_hint_precision_enum.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "precision", paramfx_surface_format_hint_precision_enum.toString());
  }
  
  public Node addprecision(String paramString) throws Exception {
    return addprecision(new fx_surface_format_hint_precision_enum(paramString));
  }
  
  public void insertprecisionAt(fx_surface_format_hint_precision_enum paramfx_surface_format_hint_precision_enum, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "precision", paramInt, paramfx_surface_format_hint_precision_enum.toString());
  }
  
  public void insertprecisionAt(String paramString, int paramInt) throws Exception {
    insertprecisionAt(new fx_surface_format_hint_precision_enum(paramString), paramInt);
  }
  
  public void replaceprecisionAt(fx_surface_format_hint_precision_enum paramfx_surface_format_hint_precision_enum, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "precision", paramInt, paramfx_surface_format_hint_precision_enum.toString());
  }
  
  public void replaceprecisionAt(String paramString, int paramInt) throws Exception {
    replaceprecisionAt(new fx_surface_format_hint_precision_enum(paramString), paramInt);
  }
  
  public static int getoptionMinCount() {
    return 0;
  }
  
  public static int getoptionMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getoptionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "option");
  }
  
  public boolean hasoption() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "option");
  }
  
  public fx_surface_format_hint_option_enum newoption() {
    return new fx_surface_format_hint_option_enum();
  }
  
  public fx_surface_format_hint_option_enum getoptionAt(int paramInt) throws Exception {
    return new fx_surface_format_hint_option_enum(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "option", paramInt)));
  }
  
  public Node getStartingoptionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "option");
  }
  
  public Node getAdvancedoptionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "option", paramNode);
  }
  
  public fx_surface_format_hint_option_enum getoptionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_format_hint_option_enum(getDomNodeValue(paramNode));
  }
  
  public fx_surface_format_hint_option_enum getoption() throws Exception {
    return getoptionAt(0);
  }
  
  public void removeoptionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "option", paramInt);
  }
  
  public void removeoption() {
    while (hasoption())
      removeoptionAt(0); 
  }
  
  public Node addoption(fx_surface_format_hint_option_enum paramfx_surface_format_hint_option_enum) {
    return paramfx_surface_format_hint_option_enum.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "option", paramfx_surface_format_hint_option_enum.toString());
  }
  
  public Node addoption(String paramString) throws Exception {
    return addoption(new fx_surface_format_hint_option_enum(paramString));
  }
  
  public void insertoptionAt(fx_surface_format_hint_option_enum paramfx_surface_format_hint_option_enum, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "option", paramInt, paramfx_surface_format_hint_option_enum.toString());
  }
  
  public void insertoptionAt(String paramString, int paramInt) throws Exception {
    insertoptionAt(new fx_surface_format_hint_option_enum(paramString), paramInt);
  }
  
  public void replaceoptionAt(fx_surface_format_hint_option_enum paramfx_surface_format_hint_option_enum, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "option", paramInt, paramfx_surface_format_hint_option_enum.toString());
  }
  
  public void replaceoptionAt(String paramString, int paramInt) throws Exception {
    replaceoptionAt(new fx_surface_format_hint_option_enum(paramString), paramInt);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_surface_format_hint_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */