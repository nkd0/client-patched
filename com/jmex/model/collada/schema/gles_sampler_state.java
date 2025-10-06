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

public class gles_sampler_state extends Node {
  public gles_sampler_state(gles_sampler_state paramgles_sampler_state) {
    super(paramgles_sampler_state);
  }
  
  public gles_sampler_state(Node paramNode) {
    super(paramNode);
  }
  
  public gles_sampler_state(Document paramDocument) {
    super(paramDocument);
  }
  
  public gles_sampler_state(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "minfilter", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "magfilter", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipfilter", node))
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
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "gles_sampler_state");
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
  
  public gles_sampler_wrap newwrap_s() {
    return new gles_sampler_wrap();
  }
  
  public gles_sampler_wrap getwrap_sAt(int paramInt) throws Exception {
    return new gles_sampler_wrap(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramInt)));
  }
  
  public Node getStartingwrap_sCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s");
  }
  
  public Node getAdvancedwrap_sCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramNode);
  }
  
  public gles_sampler_wrap getwrap_sValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_sampler_wrap(getDomNodeValue(paramNode));
  }
  
  public gles_sampler_wrap getwrap_s() throws Exception {
    return getwrap_sAt(0);
  }
  
  public void removewrap_sAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramInt);
  }
  
  public void removewrap_s() {
    removewrap_sAt(0);
  }
  
  public Node addwrap_s(gles_sampler_wrap paramgles_sampler_wrap) {
    return paramgles_sampler_wrap.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramgles_sampler_wrap.toString());
  }
  
  public Node addwrap_s(String paramString) throws Exception {
    return addwrap_s(new gles_sampler_wrap(paramString));
  }
  
  public void insertwrap_sAt(gles_sampler_wrap paramgles_sampler_wrap, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramInt, paramgles_sampler_wrap.toString());
  }
  
  public void insertwrap_sAt(String paramString, int paramInt) throws Exception {
    insertwrap_sAt(new gles_sampler_wrap(paramString), paramInt);
  }
  
  public void replacewrap_sAt(gles_sampler_wrap paramgles_sampler_wrap, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_s", paramInt, paramgles_sampler_wrap.toString());
  }
  
  public void replacewrap_sAt(String paramString, int paramInt) throws Exception {
    replacewrap_sAt(new gles_sampler_wrap(paramString), paramInt);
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
  
  public gles_sampler_wrap newwrap_t() {
    return new gles_sampler_wrap();
  }
  
  public gles_sampler_wrap getwrap_tAt(int paramInt) throws Exception {
    return new gles_sampler_wrap(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramInt)));
  }
  
  public Node getStartingwrap_tCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t");
  }
  
  public Node getAdvancedwrap_tCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramNode);
  }
  
  public gles_sampler_wrap getwrap_tValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_sampler_wrap(getDomNodeValue(paramNode));
  }
  
  public gles_sampler_wrap getwrap_t() throws Exception {
    return getwrap_tAt(0);
  }
  
  public void removewrap_tAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramInt);
  }
  
  public void removewrap_t() {
    removewrap_tAt(0);
  }
  
  public Node addwrap_t(gles_sampler_wrap paramgles_sampler_wrap) {
    return paramgles_sampler_wrap.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramgles_sampler_wrap.toString());
  }
  
  public Node addwrap_t(String paramString) throws Exception {
    return addwrap_t(new gles_sampler_wrap(paramString));
  }
  
  public void insertwrap_tAt(gles_sampler_wrap paramgles_sampler_wrap, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramInt, paramgles_sampler_wrap.toString());
  }
  
  public void insertwrap_tAt(String paramString, int paramInt) throws Exception {
    insertwrap_tAt(new gles_sampler_wrap(paramString), paramInt);
  }
  
  public void replacewrap_tAt(gles_sampler_wrap paramgles_sampler_wrap, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "wrap_t", paramInt, paramgles_sampler_wrap.toString());
  }
  
  public void replacewrap_tAt(String paramString, int paramInt) throws Exception {
    replacewrap_tAt(new gles_sampler_wrap(paramString), paramInt);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gles_sampler_state.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */