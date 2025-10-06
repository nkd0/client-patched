package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaFloat;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaShort;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_samplerCUBE_common extends Node {
  public fx_samplerCUBE_common(fx_samplerCUBE_common paramfx_samplerCUBE_common) {
    super(paramfx_samplerCUBE_common);
  }
  
  public fx_samplerCUBE_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_samplerCUBE_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_samplerCUBE_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_samplerCUBE_common");
  }
  
  public static int getsourceMinCount() {
    return 1;
  }
  
  public static int getsourceMaxCount() {
    return 1;
  }
  
  public int getsourceCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public boolean hassource() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public SchemaNCName newsource() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getsourceAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt)));
  }
  
  public Node getStartingsourceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source");
  }
  
  public Node getAdvancedsourceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramNode);
  }
  
  public SchemaNCName getsourceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getsource() throws Exception {
    return getsourceAt(0);
  }
  
  public void removesourceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt);
  }
  
  public void removesource() {
    removesourceAt(0);
  }
  
  public Node addsource(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramSchemaNCName.toString());
  }
  
  public Node addsource(String paramString) throws Exception {
    return addsource(new SchemaNCName(paramString));
  }
  
  public void insertsourceAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertsourceAt(String paramString, int paramInt) throws Exception {
    insertsourceAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacesourceAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacesourceAt(String paramString, int paramInt) throws Exception {
    replacesourceAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getwrap_sMinCount() {
    return 0;
  }
  
  public static int getwrap_sMaxCount() {
    return 1;
  }
  
  public int getwrap_sCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s");
  }
  
  public boolean haswrap_s() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s");
  }
  
  public fx_sampler_wrap_common newwrap_s() {
    return new fx_sampler_wrap_common();
  }
  
  public fx_sampler_wrap_common getwrap_sAt(int paramInt) throws Exception {
    return new fx_sampler_wrap_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramInt)));
  }
  
  public Node getStartingwrap_sCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s");
  }
  
  public Node getAdvancedwrap_sCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramNode);
  }
  
  public fx_sampler_wrap_common getwrap_sValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_sampler_wrap_common(getDomNodeValue(paramNode));
  }
  
  public fx_sampler_wrap_common getwrap_s() throws Exception {
    return getwrap_sAt(0);
  }
  
  public void removewrap_sAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramInt);
  }
  
  public void removewrap_s() {
    removewrap_sAt(0);
  }
  
  public Node addwrap_s(fx_sampler_wrap_common paramfx_sampler_wrap_common) {
    return paramfx_sampler_wrap_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramfx_sampler_wrap_common.toString());
  }
  
  public Node addwrap_s(String paramString) throws Exception {
    return addwrap_s(new fx_sampler_wrap_common(paramString));
  }
  
  public void insertwrap_sAt(fx_sampler_wrap_common paramfx_sampler_wrap_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramInt, paramfx_sampler_wrap_common.toString());
  }
  
  public void insertwrap_sAt(String paramString, int paramInt) throws Exception {
    insertwrap_sAt(new fx_sampler_wrap_common(paramString), paramInt);
  }
  
  public void replacewrap_sAt(fx_sampler_wrap_common paramfx_sampler_wrap_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramInt, paramfx_sampler_wrap_common.toString());
  }
  
  public void replacewrap_sAt(String paramString, int paramInt) throws Exception {
    replacewrap_sAt(new fx_sampler_wrap_common(paramString), paramInt);
  }
  
  public static int getwrap_tMinCount() {
    return 0;
  }
  
  public static int getwrap_tMaxCount() {
    return 1;
  }
  
  public int getwrap_tCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t");
  }
  
  public boolean haswrap_t() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t");
  }
  
  public fx_sampler_wrap_common newwrap_t() {
    return new fx_sampler_wrap_common();
  }
  
  public fx_sampler_wrap_common getwrap_tAt(int paramInt) throws Exception {
    return new fx_sampler_wrap_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramInt)));
  }
  
  public Node getStartingwrap_tCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t");
  }
  
  public Node getAdvancedwrap_tCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramNode);
  }
  
  public fx_sampler_wrap_common getwrap_tValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_sampler_wrap_common(getDomNodeValue(paramNode));
  }
  
  public fx_sampler_wrap_common getwrap_t() throws Exception {
    return getwrap_tAt(0);
  }
  
  public void removewrap_tAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramInt);
  }
  
  public void removewrap_t() {
    removewrap_tAt(0);
  }
  
  public Node addwrap_t(fx_sampler_wrap_common paramfx_sampler_wrap_common) {
    return paramfx_sampler_wrap_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramfx_sampler_wrap_common.toString());
  }
  
  public Node addwrap_t(String paramString) throws Exception {
    return addwrap_t(new fx_sampler_wrap_common(paramString));
  }
  
  public void insertwrap_tAt(fx_sampler_wrap_common paramfx_sampler_wrap_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramInt, paramfx_sampler_wrap_common.toString());
  }
  
  public void insertwrap_tAt(String paramString, int paramInt) throws Exception {
    insertwrap_tAt(new fx_sampler_wrap_common(paramString), paramInt);
  }
  
  public void replacewrap_tAt(fx_sampler_wrap_common paramfx_sampler_wrap_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramInt, paramfx_sampler_wrap_common.toString());
  }
  
  public void replacewrap_tAt(String paramString, int paramInt) throws Exception {
    replacewrap_tAt(new fx_sampler_wrap_common(paramString), paramInt);
  }
  
  public static int getwrap_pMinCount() {
    return 0;
  }
  
  public static int getwrap_pMaxCount() {
    return 1;
  }
  
  public int getwrap_pCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p");
  }
  
  public boolean haswrap_p() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p");
  }
  
  public fx_sampler_wrap_common newwrap_p() {
    return new fx_sampler_wrap_common();
  }
  
  public fx_sampler_wrap_common getwrap_pAt(int paramInt) throws Exception {
    return new fx_sampler_wrap_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p", paramInt)));
  }
  
  public Node getStartingwrap_pCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p");
  }
  
  public Node getAdvancedwrap_pCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p", paramNode);
  }
  
  public fx_sampler_wrap_common getwrap_pValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_sampler_wrap_common(getDomNodeValue(paramNode));
  }
  
  public fx_sampler_wrap_common getwrap_p() throws Exception {
    return getwrap_pAt(0);
  }
  
  public void removewrap_pAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p", paramInt);
  }
  
  public void removewrap_p() {
    removewrap_pAt(0);
  }
  
  public Node addwrap_p(fx_sampler_wrap_common paramfx_sampler_wrap_common) {
    return paramfx_sampler_wrap_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p", paramfx_sampler_wrap_common.toString());
  }
  
  public Node addwrap_p(String paramString) throws Exception {
    return addwrap_p(new fx_sampler_wrap_common(paramString));
  }
  
  public void insertwrap_pAt(fx_sampler_wrap_common paramfx_sampler_wrap_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p", paramInt, paramfx_sampler_wrap_common.toString());
  }
  
  public void insertwrap_pAt(String paramString, int paramInt) throws Exception {
    insertwrap_pAt(new fx_sampler_wrap_common(paramString), paramInt);
  }
  
  public void replacewrap_pAt(fx_sampler_wrap_common paramfx_sampler_wrap_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_p", paramInt, paramfx_sampler_wrap_common.toString());
  }
  
  public void replacewrap_pAt(String paramString, int paramInt) throws Exception {
    replacewrap_pAt(new fx_sampler_wrap_common(paramString), paramInt);
  }
  
  public static int getminfilterMinCount() {
    return 0;
  }
  
  public static int getminfilterMaxCount() {
    return 1;
  }
  
  public int getminfilterCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter");
  }
  
  public boolean hasminfilter() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter");
  }
  
  public fx_sampler_filter_common newminfilter() {
    return new fx_sampler_filter_common();
  }
  
  public fx_sampler_filter_common getminfilterAt(int paramInt) throws Exception {
    return new fx_sampler_filter_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter", paramInt)));
  }
  
  public Node getStartingminfilterCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter");
  }
  
  public Node getAdvancedminfilterCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter", paramNode);
  }
  
  public fx_sampler_filter_common getminfilterValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_sampler_filter_common(getDomNodeValue(paramNode));
  }
  
  public fx_sampler_filter_common getminfilter() throws Exception {
    return getminfilterAt(0);
  }
  
  public void removeminfilterAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter", paramInt);
  }
  
  public void removeminfilter() {
    removeminfilterAt(0);
  }
  
  public Node addminfilter(fx_sampler_filter_common paramfx_sampler_filter_common) {
    return paramfx_sampler_filter_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter", paramfx_sampler_filter_common.toString());
  }
  
  public Node addminfilter(String paramString) throws Exception {
    return addminfilter(new fx_sampler_filter_common(paramString));
  }
  
  public void insertminfilterAt(fx_sampler_filter_common paramfx_sampler_filter_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter", paramInt, paramfx_sampler_filter_common.toString());
  }
  
  public void insertminfilterAt(String paramString, int paramInt) throws Exception {
    insertminfilterAt(new fx_sampler_filter_common(paramString), paramInt);
  }
  
  public void replaceminfilterAt(fx_sampler_filter_common paramfx_sampler_filter_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter", paramInt, paramfx_sampler_filter_common.toString());
  }
  
  public void replaceminfilterAt(String paramString, int paramInt) throws Exception {
    replaceminfilterAt(new fx_sampler_filter_common(paramString), paramInt);
  }
  
  public static int getmagfilterMinCount() {
    return 0;
  }
  
  public static int getmagfilterMaxCount() {
    return 1;
  }
  
  public int getmagfilterCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter");
  }
  
  public boolean hasmagfilter() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter");
  }
  
  public fx_sampler_filter_common newmagfilter() {
    return new fx_sampler_filter_common();
  }
  
  public fx_sampler_filter_common getmagfilterAt(int paramInt) throws Exception {
    return new fx_sampler_filter_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter", paramInt)));
  }
  
  public Node getStartingmagfilterCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter");
  }
  
  public Node getAdvancedmagfilterCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter", paramNode);
  }
  
  public fx_sampler_filter_common getmagfilterValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_sampler_filter_common(getDomNodeValue(paramNode));
  }
  
  public fx_sampler_filter_common getmagfilter() throws Exception {
    return getmagfilterAt(0);
  }
  
  public void removemagfilterAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter", paramInt);
  }
  
  public void removemagfilter() {
    removemagfilterAt(0);
  }
  
  public Node addmagfilter(fx_sampler_filter_common paramfx_sampler_filter_common) {
    return paramfx_sampler_filter_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter", paramfx_sampler_filter_common.toString());
  }
  
  public Node addmagfilter(String paramString) throws Exception {
    return addmagfilter(new fx_sampler_filter_common(paramString));
  }
  
  public void insertmagfilterAt(fx_sampler_filter_common paramfx_sampler_filter_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter", paramInt, paramfx_sampler_filter_common.toString());
  }
  
  public void insertmagfilterAt(String paramString, int paramInt) throws Exception {
    insertmagfilterAt(new fx_sampler_filter_common(paramString), paramInt);
  }
  
  public void replacemagfilterAt(fx_sampler_filter_common paramfx_sampler_filter_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter", paramInt, paramfx_sampler_filter_common.toString());
  }
  
  public void replacemagfilterAt(String paramString, int paramInt) throws Exception {
    replacemagfilterAt(new fx_sampler_filter_common(paramString), paramInt);
  }
  
  public static int getmipfilterMinCount() {
    return 0;
  }
  
  public static int getmipfilterMaxCount() {
    return 1;
  }
  
  public int getmipfilterCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter");
  }
  
  public boolean hasmipfilter() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter");
  }
  
  public fx_sampler_filter_common newmipfilter() {
    return new fx_sampler_filter_common();
  }
  
  public fx_sampler_filter_common getmipfilterAt(int paramInt) throws Exception {
    return new fx_sampler_filter_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter", paramInt)));
  }
  
  public Node getStartingmipfilterCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter");
  }
  
  public Node getAdvancedmipfilterCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter", paramNode);
  }
  
  public fx_sampler_filter_common getmipfilterValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_sampler_filter_common(getDomNodeValue(paramNode));
  }
  
  public fx_sampler_filter_common getmipfilter() throws Exception {
    return getmipfilterAt(0);
  }
  
  public void removemipfilterAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter", paramInt);
  }
  
  public void removemipfilter() {
    removemipfilterAt(0);
  }
  
  public Node addmipfilter(fx_sampler_filter_common paramfx_sampler_filter_common) {
    return paramfx_sampler_filter_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter", paramfx_sampler_filter_common.toString());
  }
  
  public Node addmipfilter(String paramString) throws Exception {
    return addmipfilter(new fx_sampler_filter_common(paramString));
  }
  
  public void insertmipfilterAt(fx_sampler_filter_common paramfx_sampler_filter_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter", paramInt, paramfx_sampler_filter_common.toString());
  }
  
  public void insertmipfilterAt(String paramString, int paramInt) throws Exception {
    insertmipfilterAt(new fx_sampler_filter_common(paramString), paramInt);
  }
  
  public void replacemipfilterAt(fx_sampler_filter_common paramfx_sampler_filter_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter", paramInt, paramfx_sampler_filter_common.toString());
  }
  
  public void replacemipfilterAt(String paramString, int paramInt) throws Exception {
    replacemipfilterAt(new fx_sampler_filter_common(paramString), paramInt);
  }
  
  public static int getborder_colorMinCount() {
    return 0;
  }
  
  public static int getborder_colorMaxCount() {
    return 1;
  }
  
  public int getborder_colorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color");
  }
  
  public boolean hasborder_color() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color");
  }
  
  public fx_color_common newborder_color() {
    return new fx_color_common();
  }
  
  public fx_color_common getborder_colorAt(int paramInt) throws Exception {
    return new fx_color_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color", paramInt)));
  }
  
  public Node getStartingborder_colorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color");
  }
  
  public Node getAdvancedborder_colorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color", paramNode);
  }
  
  public fx_color_common getborder_colorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_color_common(getDomNodeValue(paramNode));
  }
  
  public fx_color_common getborder_color() throws Exception {
    return getborder_colorAt(0);
  }
  
  public void removeborder_colorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color", paramInt);
  }
  
  public void removeborder_color() {
    removeborder_colorAt(0);
  }
  
  public Node addborder_color(fx_color_common paramfx_color_common) {
    return paramfx_color_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color", paramfx_color_common.toString());
  }
  
  public Node addborder_color(String paramString) throws Exception {
    return addborder_color(new fx_color_common(paramString));
  }
  
  public void insertborder_colorAt(fx_color_common paramfx_color_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color", paramInt, paramfx_color_common.toString());
  }
  
  public void insertborder_colorAt(String paramString, int paramInt) throws Exception {
    insertborder_colorAt(new fx_color_common(paramString), paramInt);
  }
  
  public void replaceborder_colorAt(fx_color_common paramfx_color_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "border_color", paramInt, paramfx_color_common.toString());
  }
  
  public void replaceborder_colorAt(String paramString, int paramInt) throws Exception {
    replaceborder_colorAt(new fx_color_common(paramString), paramInt);
  }
  
  public static int getmipmap_maxlevelMinCount() {
    return 0;
  }
  
  public static int getmipmap_maxlevelMaxCount() {
    return 1;
  }
  
  public int getmipmap_maxlevelCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel");
  }
  
  public boolean hasmipmap_maxlevel() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel");
  }
  
  public SchemaShort newmipmap_maxlevel() {
    return new SchemaShort();
  }
  
  public SchemaShort getmipmap_maxlevelAt(int paramInt) throws Exception {
    return new SchemaShort(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel", paramInt)));
  }
  
  public Node getStartingmipmap_maxlevelCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel");
  }
  
  public Node getAdvancedmipmap_maxlevelCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel", paramNode);
  }
  
  public SchemaShort getmipmap_maxlevelValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaShort(getDomNodeValue(paramNode));
  }
  
  public SchemaShort getmipmap_maxlevel() throws Exception {
    return getmipmap_maxlevelAt(0);
  }
  
  public void removemipmap_maxlevelAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel", paramInt);
  }
  
  public void removemipmap_maxlevel() {
    removemipmap_maxlevelAt(0);
  }
  
  public Node addmipmap_maxlevel(SchemaShort paramSchemaShort) {
    return paramSchemaShort.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel", paramSchemaShort.toString());
  }
  
  public Node addmipmap_maxlevel(String paramString) throws Exception {
    return addmipmap_maxlevel(new SchemaShort(paramString));
  }
  
  public void insertmipmap_maxlevelAt(SchemaShort paramSchemaShort, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel", paramInt, paramSchemaShort.toString());
  }
  
  public void insertmipmap_maxlevelAt(String paramString, int paramInt) throws Exception {
    insertmipmap_maxlevelAt(new SchemaShort(paramString), paramInt);
  }
  
  public void replacemipmap_maxlevelAt(SchemaShort paramSchemaShort, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_maxlevel", paramInt, paramSchemaShort.toString());
  }
  
  public void replacemipmap_maxlevelAt(String paramString, int paramInt) throws Exception {
    replacemipmap_maxlevelAt(new SchemaShort(paramString), paramInt);
  }
  
  public static int getmipmap_biasMinCount() {
    return 0;
  }
  
  public static int getmipmap_biasMaxCount() {
    return 1;
  }
  
  public int getmipmap_biasCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias");
  }
  
  public boolean hasmipmap_bias() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias");
  }
  
  public SchemaFloat newmipmap_bias() {
    return new SchemaFloat();
  }
  
  public SchemaFloat getmipmap_biasAt(int paramInt) throws Exception {
    return new SchemaFloat(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias", paramInt)));
  }
  
  public Node getStartingmipmap_biasCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias");
  }
  
  public Node getAdvancedmipmap_biasCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias", paramNode);
  }
  
  public SchemaFloat getmipmap_biasValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaFloat(getDomNodeValue(paramNode));
  }
  
  public SchemaFloat getmipmap_bias() throws Exception {
    return getmipmap_biasAt(0);
  }
  
  public void removemipmap_biasAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias", paramInt);
  }
  
  public void removemipmap_bias() {
    removemipmap_biasAt(0);
  }
  
  public Node addmipmap_bias(SchemaFloat paramSchemaFloat) {
    return paramSchemaFloat.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias", paramSchemaFloat.toString());
  }
  
  public Node addmipmap_bias(String paramString) throws Exception {
    return addmipmap_bias(new SchemaFloat(paramString));
  }
  
  public void insertmipmap_biasAt(SchemaFloat paramSchemaFloat, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias", paramInt, paramSchemaFloat.toString());
  }
  
  public void insertmipmap_biasAt(String paramString, int paramInt) throws Exception {
    insertmipmap_biasAt(new SchemaFloat(paramString), paramInt);
  }
  
  public void replacemipmap_biasAt(SchemaFloat paramSchemaFloat, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_bias", paramInt, paramSchemaFloat.toString());
  }
  
  public void replacemipmap_biasAt(String paramString, int paramInt) throws Exception {
    replacemipmap_biasAt(new SchemaFloat(paramString), paramInt);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_samplerCUBE_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */