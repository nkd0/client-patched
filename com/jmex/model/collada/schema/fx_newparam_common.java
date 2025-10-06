package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_newparam_common extends Node {
  public fx_newparam_common(fx_newparam_common paramfx_newparam_common) {
    super(paramfx_newparam_common);
  }
  
  public fx_newparam_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_newparam_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_newparam_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", node)) {
      internalAdjustPrefix(node, true);
      (new fx_annotate_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", node)) {
      internalAdjustPrefix(node, true);
      (new fx_surface_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D", node)) {
      internalAdjustPrefix(node, true);
      (new fx_sampler1D_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D", node)) {
      internalAdjustPrefix(node, true);
      (new fx_sampler2D_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D", node)) {
      internalAdjustPrefix(node, true);
      (new fx_sampler3D_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", node)) {
      internalAdjustPrefix(node, true);
      (new fx_samplerCUBE_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", node)) {
      internalAdjustPrefix(node, true);
      (new fx_samplerRECT_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", node)) {
      internalAdjustPrefix(node, true);
      (new fx_samplerDEPTH_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", node))
      internalAdjustPrefix(node, true); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_newparam_common");
  }
  
  public static int getsidMinCount() {
    return 1;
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
  
  public static int getannotateMinCount() {
    return 0;
  }
  
  public static int getannotateMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getannotateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate");
  }
  
  public boolean hasannotate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate");
  }
  
  public fx_annotate_common newannotate() {
    return new fx_annotate_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "annotate"));
  }
  
  public fx_annotate_common getannotateAt(int paramInt) throws Exception {
    return new fx_annotate_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt));
  }
  
  public Node getStartingannotateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate");
  }
  
  public Node getAdvancedannotateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", paramNode);
  }
  
  public fx_annotate_common getannotateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_annotate_common(paramNode);
  }
  
  public fx_annotate_common getannotate() throws Exception {
    return getannotateAt(0);
  }
  
  public void removeannotateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt);
  }
  
  public void removeannotate() {
    while (hasannotate())
      removeannotateAt(0); 
  }
  
  public Node addannotate(fx_annotate_common paramfx_annotate_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "annotate", paramfx_annotate_common);
  }
  
  public void insertannotateAt(fx_annotate_common paramfx_annotate_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt, paramfx_annotate_common);
  }
  
  public void replaceannotateAt(fx_annotate_common paramfx_annotate_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt, paramfx_annotate_common);
  }
  
  public static int getsemanticMinCount() {
    return 0;
  }
  
  public static int getsemanticMaxCount() {
    return 1;
  }
  
  public int getsemanticCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic");
  }
  
  public boolean hassemantic() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic");
  }
  
  public SchemaNCName newsemantic() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getsemanticAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic", paramInt)));
  }
  
  public Node getStartingsemanticCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic");
  }
  
  public Node getAdvancedsemanticCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic", paramNode);
  }
  
  public SchemaNCName getsemanticValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getsemantic() throws Exception {
    return getsemanticAt(0);
  }
  
  public void removesemanticAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic", paramInt);
  }
  
  public void removesemantic() {
    removesemanticAt(0);
  }
  
  public Node addsemantic(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic", paramSchemaNCName.toString());
  }
  
  public Node addsemantic(String paramString) throws Exception {
    return addsemantic(new SchemaNCName(paramString));
  }
  
  public void insertsemanticAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertsemanticAt(String paramString, int paramInt) throws Exception {
    insertsemanticAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacesemanticAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacesemanticAt(String paramString, int paramInt) throws Exception {
    replacesemanticAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getmodifierMinCount() {
    return 0;
  }
  
  public static int getmodifierMaxCount() {
    return 1;
  }
  
  public int getmodifierCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier");
  }
  
  public boolean hasmodifier() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier");
  }
  
  public fx_modifier_enum_common newmodifier() {
    return new fx_modifier_enum_common();
  }
  
  public fx_modifier_enum_common getmodifierAt(int paramInt) throws Exception {
    return new fx_modifier_enum_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier", paramInt)));
  }
  
  public Node getStartingmodifierCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier");
  }
  
  public Node getAdvancedmodifierCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier", paramNode);
  }
  
  public fx_modifier_enum_common getmodifierValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_modifier_enum_common(getDomNodeValue(paramNode));
  }
  
  public fx_modifier_enum_common getmodifier() throws Exception {
    return getmodifierAt(0);
  }
  
  public void removemodifierAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier", paramInt);
  }
  
  public void removemodifier() {
    removemodifierAt(0);
  }
  
  public Node addmodifier(fx_modifier_enum_common paramfx_modifier_enum_common) {
    return paramfx_modifier_enum_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier", paramfx_modifier_enum_common.toString());
  }
  
  public Node addmodifier(String paramString) throws Exception {
    return addmodifier(new fx_modifier_enum_common(paramString));
  }
  
  public void insertmodifierAt(fx_modifier_enum_common paramfx_modifier_enum_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier", paramInt, paramfx_modifier_enum_common.toString());
  }
  
  public void insertmodifierAt(String paramString, int paramInt) throws Exception {
    insertmodifierAt(new fx_modifier_enum_common(paramString), paramInt);
  }
  
  public void replacemodifierAt(fx_modifier_enum_common paramfx_modifier_enum_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "modifier", paramInt, paramfx_modifier_enum_common.toString());
  }
  
  public void replacemodifierAt(String paramString, int paramInt) throws Exception {
    replacemodifierAt(new fx_modifier_enum_common(paramString), paramInt);
  }
  
  public static int getboolMinCount() {
    return 1;
  }
  
  public static int getboolMaxCount() {
    return 1;
  }
  
  public int getboolCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bool");
  }
  
  public boolean hasbool() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool");
  }
  
  public bool newbool() {
    return new bool();
  }
  
  public bool getboolAt(int paramInt) throws Exception {
    return new bool(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt)));
  }
  
  public Node getStartingboolCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool");
  }
  
  public Node getAdvancedboolCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramNode);
  }
  
  public bool getboolValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bool(getDomNodeValue(paramNode));
  }
  
  public bool getbool() throws Exception {
    return getboolAt(0);
  }
  
  public void removeboolAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt);
  }
  
  public void removebool() {
    removeboolAt(0);
  }
  
  public Node addbool(bool parambool) {
    return parambool.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", parambool.toString());
  }
  
  public Node addbool(String paramString) throws Exception {
    return addbool(new bool(paramString));
  }
  
  public void insertboolAt(bool parambool, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt, parambool.toString());
  }
  
  public void insertboolAt(String paramString, int paramInt) throws Exception {
    insertboolAt(new bool(paramString), paramInt);
  }
  
  public void replaceboolAt(bool parambool, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt, parambool.toString());
  }
  
  public void replaceboolAt(String paramString, int paramInt) throws Exception {
    replaceboolAt(new bool(paramString), paramInt);
  }
  
  public static int getbool2MinCount() {
    return 1;
  }
  
  public static int getbool2MaxCount() {
    return 1;
  }
  
  public int getbool2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2");
  }
  
  public boolean hasbool2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2");
  }
  
  public bool2 newbool2() {
    return new bool2();
  }
  
  public bool2 getbool2At(int paramInt) throws Exception {
    return new bool2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt)));
  }
  
  public Node getStartingbool2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2");
  }
  
  public Node getAdvancedbool2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramNode);
  }
  
  public bool2 getbool2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bool2(getDomNodeValue(paramNode));
  }
  
  public bool2 getbool2() throws Exception {
    return getbool2At(0);
  }
  
  public void removebool2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt);
  }
  
  public void removebool2() {
    removebool2At(0);
  }
  
  public Node addbool2(bool2 parambool2) {
    return parambool2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", parambool2.toString());
  }
  
  public Node addbool2(String paramString) throws Exception {
    return addbool2(new bool2(paramString));
  }
  
  public void insertbool2At(bool2 parambool2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt, parambool2.toString());
  }
  
  public void insertbool2At(String paramString, int paramInt) throws Exception {
    insertbool2At(new bool2(paramString), paramInt);
  }
  
  public void replacebool2At(bool2 parambool2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt, parambool2.toString());
  }
  
  public void replacebool2At(String paramString, int paramInt) throws Exception {
    replacebool2At(new bool2(paramString), paramInt);
  }
  
  public static int getbool3MinCount() {
    return 1;
  }
  
  public static int getbool3MaxCount() {
    return 1;
  }
  
  public int getbool3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3");
  }
  
  public boolean hasbool3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3");
  }
  
  public bool3 newbool3() {
    return new bool3();
  }
  
  public bool3 getbool3At(int paramInt) throws Exception {
    return new bool3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt)));
  }
  
  public Node getStartingbool3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3");
  }
  
  public Node getAdvancedbool3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramNode);
  }
  
  public bool3 getbool3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bool3(getDomNodeValue(paramNode));
  }
  
  public bool3 getbool3() throws Exception {
    return getbool3At(0);
  }
  
  public void removebool3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt);
  }
  
  public void removebool3() {
    removebool3At(0);
  }
  
  public Node addbool3(bool3 parambool3) {
    return parambool3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", parambool3.toString());
  }
  
  public Node addbool3(String paramString) throws Exception {
    return addbool3(new bool3(paramString));
  }
  
  public void insertbool3At(bool3 parambool3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt, parambool3.toString());
  }
  
  public void insertbool3At(String paramString, int paramInt) throws Exception {
    insertbool3At(new bool3(paramString), paramInt);
  }
  
  public void replacebool3At(bool3 parambool3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt, parambool3.toString());
  }
  
  public void replacebool3At(String paramString, int paramInt) throws Exception {
    replacebool3At(new bool3(paramString), paramInt);
  }
  
  public static int getbool4MinCount() {
    return 1;
  }
  
  public static int getbool4MaxCount() {
    return 1;
  }
  
  public int getbool4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4");
  }
  
  public boolean hasbool4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4");
  }
  
  public bool4 newbool4() {
    return new bool4();
  }
  
  public bool4 getbool4At(int paramInt) throws Exception {
    return new bool4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt)));
  }
  
  public Node getStartingbool4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4");
  }
  
  public Node getAdvancedbool4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramNode);
  }
  
  public bool4 getbool4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bool4(getDomNodeValue(paramNode));
  }
  
  public bool4 getbool4() throws Exception {
    return getbool4At(0);
  }
  
  public void removebool4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt);
  }
  
  public void removebool4() {
    removebool4At(0);
  }
  
  public Node addbool4(bool4 parambool4) {
    return parambool4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", parambool4.toString());
  }
  
  public Node addbool4(String paramString) throws Exception {
    return addbool4(new bool4(paramString));
  }
  
  public void insertbool4At(bool4 parambool4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt, parambool4.toString());
  }
  
  public void insertbool4At(String paramString, int paramInt) throws Exception {
    insertbool4At(new bool4(paramString), paramInt);
  }
  
  public void replacebool4At(bool4 parambool4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt, parambool4.toString());
  }
  
  public void replacebool4At(String paramString, int paramInt) throws Exception {
    replacebool4At(new bool4(paramString), paramInt);
  }
  
  public static int getint2MinCount() {
    return 1;
  }
  
  public static int getint2MaxCount() {
    return 1;
  }
  
  public int getint2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "int");
  }
  
  public boolean hasint2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int");
  }
  
  public int2 newint2() {
    return new int2();
  }
  
  public int2 getint2At(int paramInt) throws Exception {
    return new int2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt)));
  }
  
  public Node getStartingint2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int");
  }
  
  public Node getAdvancedint2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramNode);
  }
  
  public int2 getint2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new int2(getDomNodeValue(paramNode));
  }
  
  public int2 getint2() throws Exception {
    return getint2At(0);
  }
  
  public void removeint2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt);
  }
  
  public void removeint2() {
    removeint2At(0);
  }
  
  public Node addint2(int2 paramint2) {
    return paramint2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramint2.toString());
  }
  
  public Node addint2(String paramString) throws Exception {
    return addint2(new int2(paramString));
  }
  
  public void insertint2At(int2 paramint2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt, paramint2.toString());
  }
  
  public void insertint2At(String paramString, int paramInt) throws Exception {
    insertint2At(new int2(paramString), paramInt);
  }
  
  public void replaceint2At(int2 paramint2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt, paramint2.toString());
  }
  
  public void replaceint2At(String paramString, int paramInt) throws Exception {
    replaceint2At(new int2(paramString), paramInt);
  }
  
  public static int getint22MinCount() {
    return 1;
  }
  
  public static int getint22MaxCount() {
    return 1;
  }
  
  public int getint22Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "int2");
  }
  
  public boolean hasint22() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2");
  }
  
  public int22 newint22() {
    return new int22();
  }
  
  public int22 getint22At(int paramInt) throws Exception {
    return new int22(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt)));
  }
  
  public Node getStartingint22Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2");
  }
  
  public Node getAdvancedint22Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramNode);
  }
  
  public int22 getint22ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new int22(getDomNodeValue(paramNode));
  }
  
  public int22 getint22() throws Exception {
    return getint22At(0);
  }
  
  public void removeint22At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt);
  }
  
  public void removeint22() {
    removeint22At(0);
  }
  
  public Node addint22(int22 paramint22) {
    return paramint22.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramint22.toString());
  }
  
  public Node addint22(String paramString) throws Exception {
    return addint22(new int22(paramString));
  }
  
  public void insertint22At(int22 paramint22, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt, paramint22.toString());
  }
  
  public void insertint22At(String paramString, int paramInt) throws Exception {
    insertint22At(new int22(paramString), paramInt);
  }
  
  public void replaceint22At(int22 paramint22, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt, paramint22.toString());
  }
  
  public void replaceint22At(String paramString, int paramInt) throws Exception {
    replaceint22At(new int22(paramString), paramInt);
  }
  
  public static int getint3MinCount() {
    return 1;
  }
  
  public static int getint3MaxCount() {
    return 1;
  }
  
  public int getint3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "int3");
  }
  
  public boolean hasint3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3");
  }
  
  public int3 newint3() {
    return new int3();
  }
  
  public int3 getint3At(int paramInt) throws Exception {
    return new int3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt)));
  }
  
  public Node getStartingint3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3");
  }
  
  public Node getAdvancedint3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramNode);
  }
  
  public int3 getint3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new int3(getDomNodeValue(paramNode));
  }
  
  public int3 getint3() throws Exception {
    return getint3At(0);
  }
  
  public void removeint3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt);
  }
  
  public void removeint3() {
    removeint3At(0);
  }
  
  public Node addint3(int3 paramint3) {
    return paramint3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramint3.toString());
  }
  
  public Node addint3(String paramString) throws Exception {
    return addint3(new int3(paramString));
  }
  
  public void insertint3At(int3 paramint3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt, paramint3.toString());
  }
  
  public void insertint3At(String paramString, int paramInt) throws Exception {
    insertint3At(new int3(paramString), paramInt);
  }
  
  public void replaceint3At(int3 paramint3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt, paramint3.toString());
  }
  
  public void replaceint3At(String paramString, int paramInt) throws Exception {
    replaceint3At(new int3(paramString), paramInt);
  }
  
  public static int getint4MinCount() {
    return 1;
  }
  
  public static int getint4MaxCount() {
    return 1;
  }
  
  public int getint4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "int4");
  }
  
  public boolean hasint4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4");
  }
  
  public int4 newint4() {
    return new int4();
  }
  
  public int4 getint4At(int paramInt) throws Exception {
    return new int4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt)));
  }
  
  public Node getStartingint4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4");
  }
  
  public Node getAdvancedint4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramNode);
  }
  
  public int4 getint4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new int4(getDomNodeValue(paramNode));
  }
  
  public int4 getint4() throws Exception {
    return getint4At(0);
  }
  
  public void removeint4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt);
  }
  
  public void removeint4() {
    removeint4At(0);
  }
  
  public Node addint4(int4 paramint4) {
    return paramint4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramint4.toString());
  }
  
  public Node addint4(String paramString) throws Exception {
    return addint4(new int4(paramString));
  }
  
  public void insertint4At(int4 paramint4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt, paramint4.toString());
  }
  
  public void insertint4At(String paramString, int paramInt) throws Exception {
    insertint4At(new int4(paramString), paramInt);
  }
  
  public void replaceint4At(int4 paramint4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt, paramint4.toString());
  }
  
  public void replaceint4At(String paramString, int paramInt) throws Exception {
    replaceint4At(new int4(paramString), paramInt);
  }
  
  public static int getfloat2MinCount() {
    return 1;
  }
  
  public static int getfloat2MaxCount() {
    return 1;
  }
  
  public int getfloat2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float");
  }
  
  public boolean hasfloat2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float");
  }
  
  public float2 newfloat2() {
    return new float2();
  }
  
  public float2 getfloat2At(int paramInt) throws Exception {
    return new float2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt)));
  }
  
  public Node getStartingfloat2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float");
  }
  
  public Node getAdvancedfloat2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramNode);
  }
  
  public float2 getfloat2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float2(getDomNodeValue(paramNode));
  }
  
  public float2 getfloat2() throws Exception {
    return getfloat2At(0);
  }
  
  public void removefloat2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt);
  }
  
  public void removefloat2() {
    removefloat2At(0);
  }
  
  public Node addfloat2(float2 paramfloat2) {
    return paramfloat2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramfloat2.toString());
  }
  
  public Node addfloat2(String paramString) throws Exception {
    return addfloat2(new float2(paramString));
  }
  
  public void insertfloat2At(float2 paramfloat2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt, paramfloat2.toString());
  }
  
  public void insertfloat2At(String paramString, int paramInt) throws Exception {
    insertfloat2At(new float2(paramString), paramInt);
  }
  
  public void replacefloat2At(float2 paramfloat2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt, paramfloat2.toString());
  }
  
  public void replacefloat2At(String paramString, int paramInt) throws Exception {
    replacefloat2At(new float2(paramString), paramInt);
  }
  
  public static int getfloat22MinCount() {
    return 1;
  }
  
  public static int getfloat22MaxCount() {
    return 1;
  }
  
  public int getfloat22Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float2");
  }
  
  public boolean hasfloat22() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2");
  }
  
  public float22 newfloat22() {
    return new float22();
  }
  
  public float22 getfloat22At(int paramInt) throws Exception {
    return new float22(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt)));
  }
  
  public Node getStartingfloat22Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2");
  }
  
  public Node getAdvancedfloat22Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramNode);
  }
  
  public float22 getfloat22ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float22(getDomNodeValue(paramNode));
  }
  
  public float22 getfloat22() throws Exception {
    return getfloat22At(0);
  }
  
  public void removefloat22At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt);
  }
  
  public void removefloat22() {
    removefloat22At(0);
  }
  
  public Node addfloat22(float22 paramfloat22) {
    return paramfloat22.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramfloat22.toString());
  }
  
  public Node addfloat22(String paramString) throws Exception {
    return addfloat22(new float22(paramString));
  }
  
  public void insertfloat22At(float22 paramfloat22, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt, paramfloat22.toString());
  }
  
  public void insertfloat22At(String paramString, int paramInt) throws Exception {
    insertfloat22At(new float22(paramString), paramInt);
  }
  
  public void replacefloat22At(float22 paramfloat22, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt, paramfloat22.toString());
  }
  
  public void replacefloat22At(String paramString, int paramInt) throws Exception {
    replacefloat22At(new float22(paramString), paramInt);
  }
  
  public static int getfloat3MinCount() {
    return 1;
  }
  
  public static int getfloat3MaxCount() {
    return 1;
  }
  
  public int getfloat3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float3");
  }
  
  public boolean hasfloat3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3");
  }
  
  public float3 newfloat3() {
    return new float3();
  }
  
  public float3 getfloat3At(int paramInt) throws Exception {
    return new float3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt)));
  }
  
  public Node getStartingfloat3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3");
  }
  
  public Node getAdvancedfloat3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramNode);
  }
  
  public float3 getfloat3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3(getDomNodeValue(paramNode));
  }
  
  public float3 getfloat3() throws Exception {
    return getfloat3At(0);
  }
  
  public void removefloat3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt);
  }
  
  public void removefloat3() {
    removefloat3At(0);
  }
  
  public Node addfloat3(float3 paramfloat3) {
    return paramfloat3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramfloat3.toString());
  }
  
  public Node addfloat3(String paramString) throws Exception {
    return addfloat3(new float3(paramString));
  }
  
  public void insertfloat3At(float3 paramfloat3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt, paramfloat3.toString());
  }
  
  public void insertfloat3At(String paramString, int paramInt) throws Exception {
    insertfloat3At(new float3(paramString), paramInt);
  }
  
  public void replacefloat3At(float3 paramfloat3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt, paramfloat3.toString());
  }
  
  public void replacefloat3At(String paramString, int paramInt) throws Exception {
    replacefloat3At(new float3(paramString), paramInt);
  }
  
  public static int getfloat4MinCount() {
    return 1;
  }
  
  public static int getfloat4MaxCount() {
    return 1;
  }
  
  public int getfloat4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float4");
  }
  
  public boolean hasfloat4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4");
  }
  
  public float4 newfloat4() {
    return new float4();
  }
  
  public float4 getfloat4At(int paramInt) throws Exception {
    return new float4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt)));
  }
  
  public Node getStartingfloat4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4");
  }
  
  public Node getAdvancedfloat4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramNode);
  }
  
  public float4 getfloat4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4(getDomNodeValue(paramNode));
  }
  
  public float4 getfloat4() throws Exception {
    return getfloat4At(0);
  }
  
  public void removefloat4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt);
  }
  
  public void removefloat4() {
    removefloat4At(0);
  }
  
  public Node addfloat4(float4 paramfloat4) {
    return paramfloat4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramfloat4.toString());
  }
  
  public Node addfloat4(String paramString) throws Exception {
    return addfloat4(new float4(paramString));
  }
  
  public void insertfloat4At(float4 paramfloat4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt, paramfloat4.toString());
  }
  
  public void insertfloat4At(String paramString, int paramInt) throws Exception {
    insertfloat4At(new float4(paramString), paramInt);
  }
  
  public void replacefloat4At(float4 paramfloat4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt, paramfloat4.toString());
  }
  
  public void replacefloat4At(String paramString, int paramInt) throws Exception {
    replacefloat4At(new float4(paramString), paramInt);
  }
  
  public static int getfloat1x1MinCount() {
    return 1;
  }
  
  public static int getfloat1x1MaxCount() {
    return 1;
  }
  
  public int getfloat1x1Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1");
  }
  
  public boolean hasfloat1x1() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1");
  }
  
  public float2 newfloat1x1() {
    return new float2();
  }
  
  public float2 getfloat1x1At(int paramInt) throws Exception {
    return new float2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1", paramInt)));
  }
  
  public Node getStartingfloat1x1Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1");
  }
  
  public Node getAdvancedfloat1x1Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1", paramNode);
  }
  
  public float2 getfloat1x1ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float2(getDomNodeValue(paramNode));
  }
  
  public float2 getfloat1x1() throws Exception {
    return getfloat1x1At(0);
  }
  
  public void removefloat1x1At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1", paramInt);
  }
  
  public void removefloat1x1() {
    removefloat1x1At(0);
  }
  
  public Node addfloat1x1(float2 paramfloat2) {
    return paramfloat2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1", paramfloat2.toString());
  }
  
  public Node addfloat1x1(String paramString) throws Exception {
    return addfloat1x1(new float2(paramString));
  }
  
  public void insertfloat1x1At(float2 paramfloat2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1", paramInt, paramfloat2.toString());
  }
  
  public void insertfloat1x1At(String paramString, int paramInt) throws Exception {
    insertfloat1x1At(new float2(paramString), paramInt);
  }
  
  public void replacefloat1x1At(float2 paramfloat2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x1", paramInt, paramfloat2.toString());
  }
  
  public void replacefloat1x1At(String paramString, int paramInt) throws Exception {
    replacefloat1x1At(new float2(paramString), paramInt);
  }
  
  public static int getfloat1x2MinCount() {
    return 1;
  }
  
  public static int getfloat1x2MaxCount() {
    return 1;
  }
  
  public int getfloat1x2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2");
  }
  
  public boolean hasfloat1x2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2");
  }
  
  public float22 newfloat1x2() {
    return new float22();
  }
  
  public float22 getfloat1x2At(int paramInt) throws Exception {
    return new float22(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2", paramInt)));
  }
  
  public Node getStartingfloat1x2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2");
  }
  
  public Node getAdvancedfloat1x2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2", paramNode);
  }
  
  public float22 getfloat1x2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float22(getDomNodeValue(paramNode));
  }
  
  public float22 getfloat1x2() throws Exception {
    return getfloat1x2At(0);
  }
  
  public void removefloat1x2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2", paramInt);
  }
  
  public void removefloat1x2() {
    removefloat1x2At(0);
  }
  
  public Node addfloat1x2(float22 paramfloat22) {
    return paramfloat22.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2", paramfloat22.toString());
  }
  
  public Node addfloat1x2(String paramString) throws Exception {
    return addfloat1x2(new float22(paramString));
  }
  
  public void insertfloat1x2At(float22 paramfloat22, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2", paramInt, paramfloat22.toString());
  }
  
  public void insertfloat1x2At(String paramString, int paramInt) throws Exception {
    insertfloat1x2At(new float22(paramString), paramInt);
  }
  
  public void replacefloat1x2At(float22 paramfloat22, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x2", paramInt, paramfloat22.toString());
  }
  
  public void replacefloat1x2At(String paramString, int paramInt) throws Exception {
    replacefloat1x2At(new float22(paramString), paramInt);
  }
  
  public static int getfloat1x3MinCount() {
    return 1;
  }
  
  public static int getfloat1x3MaxCount() {
    return 1;
  }
  
  public int getfloat1x3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3");
  }
  
  public boolean hasfloat1x3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3");
  }
  
  public float3 newfloat1x3() {
    return new float3();
  }
  
  public float3 getfloat1x3At(int paramInt) throws Exception {
    return new float3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3", paramInt)));
  }
  
  public Node getStartingfloat1x3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3");
  }
  
  public Node getAdvancedfloat1x3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3", paramNode);
  }
  
  public float3 getfloat1x3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3(getDomNodeValue(paramNode));
  }
  
  public float3 getfloat1x3() throws Exception {
    return getfloat1x3At(0);
  }
  
  public void removefloat1x3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3", paramInt);
  }
  
  public void removefloat1x3() {
    removefloat1x3At(0);
  }
  
  public Node addfloat1x3(float3 paramfloat3) {
    return paramfloat3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3", paramfloat3.toString());
  }
  
  public Node addfloat1x3(String paramString) throws Exception {
    return addfloat1x3(new float3(paramString));
  }
  
  public void insertfloat1x3At(float3 paramfloat3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3", paramInt, paramfloat3.toString());
  }
  
  public void insertfloat1x3At(String paramString, int paramInt) throws Exception {
    insertfloat1x3At(new float3(paramString), paramInt);
  }
  
  public void replacefloat1x3At(float3 paramfloat3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x3", paramInt, paramfloat3.toString());
  }
  
  public void replacefloat1x3At(String paramString, int paramInt) throws Exception {
    replacefloat1x3At(new float3(paramString), paramInt);
  }
  
  public static int getfloat1x4MinCount() {
    return 1;
  }
  
  public static int getfloat1x4MaxCount() {
    return 1;
  }
  
  public int getfloat1x4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4");
  }
  
  public boolean hasfloat1x4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4");
  }
  
  public float4 newfloat1x4() {
    return new float4();
  }
  
  public float4 getfloat1x4At(int paramInt) throws Exception {
    return new float4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4", paramInt)));
  }
  
  public Node getStartingfloat1x4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4");
  }
  
  public Node getAdvancedfloat1x4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4", paramNode);
  }
  
  public float4 getfloat1x4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4(getDomNodeValue(paramNode));
  }
  
  public float4 getfloat1x4() throws Exception {
    return getfloat1x4At(0);
  }
  
  public void removefloat1x4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4", paramInt);
  }
  
  public void removefloat1x4() {
    removefloat1x4At(0);
  }
  
  public Node addfloat1x4(float4 paramfloat4) {
    return paramfloat4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4", paramfloat4.toString());
  }
  
  public Node addfloat1x4(String paramString) throws Exception {
    return addfloat1x4(new float4(paramString));
  }
  
  public void insertfloat1x4At(float4 paramfloat4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4", paramInt, paramfloat4.toString());
  }
  
  public void insertfloat1x4At(String paramString, int paramInt) throws Exception {
    insertfloat1x4At(new float4(paramString), paramInt);
  }
  
  public void replacefloat1x4At(float4 paramfloat4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float1x4", paramInt, paramfloat4.toString());
  }
  
  public void replacefloat1x4At(String paramString, int paramInt) throws Exception {
    replacefloat1x4At(new float4(paramString), paramInt);
  }
  
  public static int getfloat2x1MinCount() {
    return 1;
  }
  
  public static int getfloat2x1MaxCount() {
    return 1;
  }
  
  public int getfloat2x1Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1");
  }
  
  public boolean hasfloat2x1() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1");
  }
  
  public float22 newfloat2x1() {
    return new float22();
  }
  
  public float22 getfloat2x1At(int paramInt) throws Exception {
    return new float22(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1", paramInt)));
  }
  
  public Node getStartingfloat2x1Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1");
  }
  
  public Node getAdvancedfloat2x1Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1", paramNode);
  }
  
  public float22 getfloat2x1ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float22(getDomNodeValue(paramNode));
  }
  
  public float22 getfloat2x1() throws Exception {
    return getfloat2x1At(0);
  }
  
  public void removefloat2x1At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1", paramInt);
  }
  
  public void removefloat2x1() {
    removefloat2x1At(0);
  }
  
  public Node addfloat2x1(float22 paramfloat22) {
    return paramfloat22.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1", paramfloat22.toString());
  }
  
  public Node addfloat2x1(String paramString) throws Exception {
    return addfloat2x1(new float22(paramString));
  }
  
  public void insertfloat2x1At(float22 paramfloat22, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1", paramInt, paramfloat22.toString());
  }
  
  public void insertfloat2x1At(String paramString, int paramInt) throws Exception {
    insertfloat2x1At(new float22(paramString), paramInt);
  }
  
  public void replacefloat2x1At(float22 paramfloat22, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x1", paramInt, paramfloat22.toString());
  }
  
  public void replacefloat2x1At(String paramString, int paramInt) throws Exception {
    replacefloat2x1At(new float22(paramString), paramInt);
  }
  
  public static int getfloat2x2MinCount() {
    return 1;
  }
  
  public static int getfloat2x2MaxCount() {
    return 1;
  }
  
  public int getfloat2x2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2");
  }
  
  public boolean hasfloat2x2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2");
  }
  
  public float2x2 newfloat2x2() {
    return new float2x2();
  }
  
  public float2x2 getfloat2x2At(int paramInt) throws Exception {
    return new float2x2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt)));
  }
  
  public Node getStartingfloat2x2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2");
  }
  
  public Node getAdvancedfloat2x2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramNode);
  }
  
  public float2x2 getfloat2x2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float2x2(getDomNodeValue(paramNode));
  }
  
  public float2x2 getfloat2x2() throws Exception {
    return getfloat2x2At(0);
  }
  
  public void removefloat2x2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt);
  }
  
  public void removefloat2x2() {
    removefloat2x2At(0);
  }
  
  public Node addfloat2x2(float2x2 paramfloat2x2) {
    return paramfloat2x2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramfloat2x2.toString());
  }
  
  public Node addfloat2x2(String paramString) throws Exception {
    return addfloat2x2(new float2x2(paramString));
  }
  
  public void insertfloat2x2At(float2x2 paramfloat2x2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt, paramfloat2x2.toString());
  }
  
  public void insertfloat2x2At(String paramString, int paramInt) throws Exception {
    insertfloat2x2At(new float2x2(paramString), paramInt);
  }
  
  public void replacefloat2x2At(float2x2 paramfloat2x2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt, paramfloat2x2.toString());
  }
  
  public void replacefloat2x2At(String paramString, int paramInt) throws Exception {
    replacefloat2x2At(new float2x2(paramString), paramInt);
  }
  
  public static int getfloat2x3MinCount() {
    return 1;
  }
  
  public static int getfloat2x3MaxCount() {
    return 1;
  }
  
  public int getfloat2x3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3");
  }
  
  public boolean hasfloat2x3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3");
  }
  
  public float2x3 newfloat2x3() {
    return new float2x3();
  }
  
  public float2x3 getfloat2x3At(int paramInt) throws Exception {
    return new float2x3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3", paramInt)));
  }
  
  public Node getStartingfloat2x3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3");
  }
  
  public Node getAdvancedfloat2x3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3", paramNode);
  }
  
  public float2x3 getfloat2x3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float2x3(getDomNodeValue(paramNode));
  }
  
  public float2x3 getfloat2x3() throws Exception {
    return getfloat2x3At(0);
  }
  
  public void removefloat2x3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3", paramInt);
  }
  
  public void removefloat2x3() {
    removefloat2x3At(0);
  }
  
  public Node addfloat2x3(float2x3 paramfloat2x3) {
    return paramfloat2x3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3", paramfloat2x3.toString());
  }
  
  public Node addfloat2x3(String paramString) throws Exception {
    return addfloat2x3(new float2x3(paramString));
  }
  
  public void insertfloat2x3At(float2x3 paramfloat2x3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3", paramInt, paramfloat2x3.toString());
  }
  
  public void insertfloat2x3At(String paramString, int paramInt) throws Exception {
    insertfloat2x3At(new float2x3(paramString), paramInt);
  }
  
  public void replacefloat2x3At(float2x3 paramfloat2x3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x3", paramInt, paramfloat2x3.toString());
  }
  
  public void replacefloat2x3At(String paramString, int paramInt) throws Exception {
    replacefloat2x3At(new float2x3(paramString), paramInt);
  }
  
  public static int getfloat2x4MinCount() {
    return 1;
  }
  
  public static int getfloat2x4MaxCount() {
    return 1;
  }
  
  public int getfloat2x4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4");
  }
  
  public boolean hasfloat2x4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4");
  }
  
  public float2x4 newfloat2x4() {
    return new float2x4();
  }
  
  public float2x4 getfloat2x4At(int paramInt) throws Exception {
    return new float2x4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4", paramInt)));
  }
  
  public Node getStartingfloat2x4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4");
  }
  
  public Node getAdvancedfloat2x4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4", paramNode);
  }
  
  public float2x4 getfloat2x4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float2x4(getDomNodeValue(paramNode));
  }
  
  public float2x4 getfloat2x4() throws Exception {
    return getfloat2x4At(0);
  }
  
  public void removefloat2x4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4", paramInt);
  }
  
  public void removefloat2x4() {
    removefloat2x4At(0);
  }
  
  public Node addfloat2x4(float2x4 paramfloat2x4) {
    return paramfloat2x4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4", paramfloat2x4.toString());
  }
  
  public Node addfloat2x4(String paramString) throws Exception {
    return addfloat2x4(new float2x4(paramString));
  }
  
  public void insertfloat2x4At(float2x4 paramfloat2x4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4", paramInt, paramfloat2x4.toString());
  }
  
  public void insertfloat2x4At(String paramString, int paramInt) throws Exception {
    insertfloat2x4At(new float2x4(paramString), paramInt);
  }
  
  public void replacefloat2x4At(float2x4 paramfloat2x4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x4", paramInt, paramfloat2x4.toString());
  }
  
  public void replacefloat2x4At(String paramString, int paramInt) throws Exception {
    replacefloat2x4At(new float2x4(paramString), paramInt);
  }
  
  public static int getfloat3x1MinCount() {
    return 1;
  }
  
  public static int getfloat3x1MaxCount() {
    return 1;
  }
  
  public int getfloat3x1Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1");
  }
  
  public boolean hasfloat3x1() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1");
  }
  
  public float3 newfloat3x1() {
    return new float3();
  }
  
  public float3 getfloat3x1At(int paramInt) throws Exception {
    return new float3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1", paramInt)));
  }
  
  public Node getStartingfloat3x1Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1");
  }
  
  public Node getAdvancedfloat3x1Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1", paramNode);
  }
  
  public float3 getfloat3x1ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3(getDomNodeValue(paramNode));
  }
  
  public float3 getfloat3x1() throws Exception {
    return getfloat3x1At(0);
  }
  
  public void removefloat3x1At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1", paramInt);
  }
  
  public void removefloat3x1() {
    removefloat3x1At(0);
  }
  
  public Node addfloat3x1(float3 paramfloat3) {
    return paramfloat3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1", paramfloat3.toString());
  }
  
  public Node addfloat3x1(String paramString) throws Exception {
    return addfloat3x1(new float3(paramString));
  }
  
  public void insertfloat3x1At(float3 paramfloat3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1", paramInt, paramfloat3.toString());
  }
  
  public void insertfloat3x1At(String paramString, int paramInt) throws Exception {
    insertfloat3x1At(new float3(paramString), paramInt);
  }
  
  public void replacefloat3x1At(float3 paramfloat3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x1", paramInt, paramfloat3.toString());
  }
  
  public void replacefloat3x1At(String paramString, int paramInt) throws Exception {
    replacefloat3x1At(new float3(paramString), paramInt);
  }
  
  public static int getfloat3x2MinCount() {
    return 1;
  }
  
  public static int getfloat3x2MaxCount() {
    return 1;
  }
  
  public int getfloat3x2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2");
  }
  
  public boolean hasfloat3x2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2");
  }
  
  public float3x2 newfloat3x2() {
    return new float3x2();
  }
  
  public float3x2 getfloat3x2At(int paramInt) throws Exception {
    return new float3x2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2", paramInt)));
  }
  
  public Node getStartingfloat3x2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2");
  }
  
  public Node getAdvancedfloat3x2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2", paramNode);
  }
  
  public float3x2 getfloat3x2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3x2(getDomNodeValue(paramNode));
  }
  
  public float3x2 getfloat3x2() throws Exception {
    return getfloat3x2At(0);
  }
  
  public void removefloat3x2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2", paramInt);
  }
  
  public void removefloat3x2() {
    removefloat3x2At(0);
  }
  
  public Node addfloat3x2(float3x2 paramfloat3x2) {
    return paramfloat3x2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2", paramfloat3x2.toString());
  }
  
  public Node addfloat3x2(String paramString) throws Exception {
    return addfloat3x2(new float3x2(paramString));
  }
  
  public void insertfloat3x2At(float3x2 paramfloat3x2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2", paramInt, paramfloat3x2.toString());
  }
  
  public void insertfloat3x2At(String paramString, int paramInt) throws Exception {
    insertfloat3x2At(new float3x2(paramString), paramInt);
  }
  
  public void replacefloat3x2At(float3x2 paramfloat3x2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x2", paramInt, paramfloat3x2.toString());
  }
  
  public void replacefloat3x2At(String paramString, int paramInt) throws Exception {
    replacefloat3x2At(new float3x2(paramString), paramInt);
  }
  
  public static int getfloat3x3MinCount() {
    return 1;
  }
  
  public static int getfloat3x3MaxCount() {
    return 1;
  }
  
  public int getfloat3x3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3");
  }
  
  public boolean hasfloat3x3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3");
  }
  
  public float3x3 newfloat3x3() {
    return new float3x3();
  }
  
  public float3x3 getfloat3x3At(int paramInt) throws Exception {
    return new float3x3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt)));
  }
  
  public Node getStartingfloat3x3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3");
  }
  
  public Node getAdvancedfloat3x3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramNode);
  }
  
  public float3x3 getfloat3x3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3x3(getDomNodeValue(paramNode));
  }
  
  public float3x3 getfloat3x3() throws Exception {
    return getfloat3x3At(0);
  }
  
  public void removefloat3x3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt);
  }
  
  public void removefloat3x3() {
    removefloat3x3At(0);
  }
  
  public Node addfloat3x3(float3x3 paramfloat3x3) {
    return paramfloat3x3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramfloat3x3.toString());
  }
  
  public Node addfloat3x3(String paramString) throws Exception {
    return addfloat3x3(new float3x3(paramString));
  }
  
  public void insertfloat3x3At(float3x3 paramfloat3x3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt, paramfloat3x3.toString());
  }
  
  public void insertfloat3x3At(String paramString, int paramInt) throws Exception {
    insertfloat3x3At(new float3x3(paramString), paramInt);
  }
  
  public void replacefloat3x3At(float3x3 paramfloat3x3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt, paramfloat3x3.toString());
  }
  
  public void replacefloat3x3At(String paramString, int paramInt) throws Exception {
    replacefloat3x3At(new float3x3(paramString), paramInt);
  }
  
  public static int getfloat3x4MinCount() {
    return 1;
  }
  
  public static int getfloat3x4MaxCount() {
    return 1;
  }
  
  public int getfloat3x4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4");
  }
  
  public boolean hasfloat3x4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4");
  }
  
  public float3x4 newfloat3x4() {
    return new float3x4();
  }
  
  public float3x4 getfloat3x4At(int paramInt) throws Exception {
    return new float3x4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4", paramInt)));
  }
  
  public Node getStartingfloat3x4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4");
  }
  
  public Node getAdvancedfloat3x4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4", paramNode);
  }
  
  public float3x4 getfloat3x4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3x4(getDomNodeValue(paramNode));
  }
  
  public float3x4 getfloat3x4() throws Exception {
    return getfloat3x4At(0);
  }
  
  public void removefloat3x4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4", paramInt);
  }
  
  public void removefloat3x4() {
    removefloat3x4At(0);
  }
  
  public Node addfloat3x4(float3x4 paramfloat3x4) {
    return paramfloat3x4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4", paramfloat3x4.toString());
  }
  
  public Node addfloat3x4(String paramString) throws Exception {
    return addfloat3x4(new float3x4(paramString));
  }
  
  public void insertfloat3x4At(float3x4 paramfloat3x4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4", paramInt, paramfloat3x4.toString());
  }
  
  public void insertfloat3x4At(String paramString, int paramInt) throws Exception {
    insertfloat3x4At(new float3x4(paramString), paramInt);
  }
  
  public void replacefloat3x4At(float3x4 paramfloat3x4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x4", paramInt, paramfloat3x4.toString());
  }
  
  public void replacefloat3x4At(String paramString, int paramInt) throws Exception {
    replacefloat3x4At(new float3x4(paramString), paramInt);
  }
  
  public static int getfloat4x1MinCount() {
    return 1;
  }
  
  public static int getfloat4x1MaxCount() {
    return 1;
  }
  
  public int getfloat4x1Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1");
  }
  
  public boolean hasfloat4x1() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1");
  }
  
  public float4 newfloat4x1() {
    return new float4();
  }
  
  public float4 getfloat4x1At(int paramInt) throws Exception {
    return new float4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1", paramInt)));
  }
  
  public Node getStartingfloat4x1Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1");
  }
  
  public Node getAdvancedfloat4x1Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1", paramNode);
  }
  
  public float4 getfloat4x1ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4(getDomNodeValue(paramNode));
  }
  
  public float4 getfloat4x1() throws Exception {
    return getfloat4x1At(0);
  }
  
  public void removefloat4x1At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1", paramInt);
  }
  
  public void removefloat4x1() {
    removefloat4x1At(0);
  }
  
  public Node addfloat4x1(float4 paramfloat4) {
    return paramfloat4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1", paramfloat4.toString());
  }
  
  public Node addfloat4x1(String paramString) throws Exception {
    return addfloat4x1(new float4(paramString));
  }
  
  public void insertfloat4x1At(float4 paramfloat4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1", paramInt, paramfloat4.toString());
  }
  
  public void insertfloat4x1At(String paramString, int paramInt) throws Exception {
    insertfloat4x1At(new float4(paramString), paramInt);
  }
  
  public void replacefloat4x1At(float4 paramfloat4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x1", paramInt, paramfloat4.toString());
  }
  
  public void replacefloat4x1At(String paramString, int paramInt) throws Exception {
    replacefloat4x1At(new float4(paramString), paramInt);
  }
  
  public static int getfloat4x2MinCount() {
    return 1;
  }
  
  public static int getfloat4x2MaxCount() {
    return 1;
  }
  
  public int getfloat4x2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2");
  }
  
  public boolean hasfloat4x2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2");
  }
  
  public float4x2 newfloat4x2() {
    return new float4x2();
  }
  
  public float4x2 getfloat4x2At(int paramInt) throws Exception {
    return new float4x2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2", paramInt)));
  }
  
  public Node getStartingfloat4x2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2");
  }
  
  public Node getAdvancedfloat4x2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2", paramNode);
  }
  
  public float4x2 getfloat4x2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4x2(getDomNodeValue(paramNode));
  }
  
  public float4x2 getfloat4x2() throws Exception {
    return getfloat4x2At(0);
  }
  
  public void removefloat4x2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2", paramInt);
  }
  
  public void removefloat4x2() {
    removefloat4x2At(0);
  }
  
  public Node addfloat4x2(float4x2 paramfloat4x2) {
    return paramfloat4x2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2", paramfloat4x2.toString());
  }
  
  public Node addfloat4x2(String paramString) throws Exception {
    return addfloat4x2(new float4x2(paramString));
  }
  
  public void insertfloat4x2At(float4x2 paramfloat4x2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2", paramInt, paramfloat4x2.toString());
  }
  
  public void insertfloat4x2At(String paramString, int paramInt) throws Exception {
    insertfloat4x2At(new float4x2(paramString), paramInt);
  }
  
  public void replacefloat4x2At(float4x2 paramfloat4x2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x2", paramInt, paramfloat4x2.toString());
  }
  
  public void replacefloat4x2At(String paramString, int paramInt) throws Exception {
    replacefloat4x2At(new float4x2(paramString), paramInt);
  }
  
  public static int getfloat4x3MinCount() {
    return 1;
  }
  
  public static int getfloat4x3MaxCount() {
    return 1;
  }
  
  public int getfloat4x3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3");
  }
  
  public boolean hasfloat4x3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3");
  }
  
  public float4x3 newfloat4x3() {
    return new float4x3();
  }
  
  public float4x3 getfloat4x3At(int paramInt) throws Exception {
    return new float4x3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3", paramInt)));
  }
  
  public Node getStartingfloat4x3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3");
  }
  
  public Node getAdvancedfloat4x3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3", paramNode);
  }
  
  public float4x3 getfloat4x3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4x3(getDomNodeValue(paramNode));
  }
  
  public float4x3 getfloat4x3() throws Exception {
    return getfloat4x3At(0);
  }
  
  public void removefloat4x3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3", paramInt);
  }
  
  public void removefloat4x3() {
    removefloat4x3At(0);
  }
  
  public Node addfloat4x3(float4x3 paramfloat4x3) {
    return paramfloat4x3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3", paramfloat4x3.toString());
  }
  
  public Node addfloat4x3(String paramString) throws Exception {
    return addfloat4x3(new float4x3(paramString));
  }
  
  public void insertfloat4x3At(float4x3 paramfloat4x3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3", paramInt, paramfloat4x3.toString());
  }
  
  public void insertfloat4x3At(String paramString, int paramInt) throws Exception {
    insertfloat4x3At(new float4x3(paramString), paramInt);
  }
  
  public void replacefloat4x3At(float4x3 paramfloat4x3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x3", paramInt, paramfloat4x3.toString());
  }
  
  public void replacefloat4x3At(String paramString, int paramInt) throws Exception {
    replacefloat4x3At(new float4x3(paramString), paramInt);
  }
  
  public static int getfloat4x4MinCount() {
    return 1;
  }
  
  public static int getfloat4x4MaxCount() {
    return 1;
  }
  
  public int getfloat4x4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4");
  }
  
  public boolean hasfloat4x4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4");
  }
  
  public float4x4 newfloat4x4() {
    return new float4x4();
  }
  
  public float4x4 getfloat4x4At(int paramInt) throws Exception {
    return new float4x4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt)));
  }
  
  public Node getStartingfloat4x4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4");
  }
  
  public Node getAdvancedfloat4x4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramNode);
  }
  
  public float4x4 getfloat4x4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4x4(getDomNodeValue(paramNode));
  }
  
  public float4x4 getfloat4x4() throws Exception {
    return getfloat4x4At(0);
  }
  
  public void removefloat4x4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt);
  }
  
  public void removefloat4x4() {
    removefloat4x4At(0);
  }
  
  public Node addfloat4x4(float4x4 paramfloat4x4) {
    return paramfloat4x4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramfloat4x4.toString());
  }
  
  public Node addfloat4x4(String paramString) throws Exception {
    return addfloat4x4(new float4x4(paramString));
  }
  
  public void insertfloat4x4At(float4x4 paramfloat4x4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt, paramfloat4x4.toString());
  }
  
  public void insertfloat4x4At(String paramString, int paramInt) throws Exception {
    insertfloat4x4At(new float4x4(paramString), paramInt);
  }
  
  public void replacefloat4x4At(float4x4 paramfloat4x4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt, paramfloat4x4.toString());
  }
  
  public void replacefloat4x4At(String paramString, int paramInt) throws Exception {
    replacefloat4x4At(new float4x4(paramString), paramInt);
  }
  
  public static int getsurfaceMinCount() {
    return 1;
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
  
  public fx_surface_common newsurface() {
    return new fx_surface_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "surface"));
  }
  
  public fx_surface_common getsurfaceAt(int paramInt) throws Exception {
    return new fx_surface_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt));
  }
  
  public Node getStartingsurfaceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface");
  }
  
  public Node getAdvancedsurfaceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramNode);
  }
  
  public fx_surface_common getsurfaceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_common(paramNode);
  }
  
  public fx_surface_common getsurface() throws Exception {
    return getsurfaceAt(0);
  }
  
  public void removesurfaceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt);
  }
  
  public void removesurface() {
    removesurfaceAt(0);
  }
  
  public Node addsurface(fx_surface_common paramfx_surface_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "surface", paramfx_surface_common);
  }
  
  public void insertsurfaceAt(fx_surface_common paramfx_surface_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt, paramfx_surface_common);
  }
  
  public void replacesurfaceAt(fx_surface_common paramfx_surface_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt, paramfx_surface_common);
  }
  
  public static int getsampler1DMinCount() {
    return 1;
  }
  
  public static int getsampler1DMaxCount() {
    return 1;
  }
  
  public int getsampler1DCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D");
  }
  
  public boolean hassampler1D() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D");
  }
  
  public fx_sampler1D_common newsampler1D() {
    return new fx_sampler1D_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sampler1D"));
  }
  
  public fx_sampler1D_common getsampler1DAt(int paramInt) throws Exception {
    return new fx_sampler1D_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramInt));
  }
  
  public Node getStartingsampler1DCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D");
  }
  
  public Node getAdvancedsampler1DCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramNode);
  }
  
  public fx_sampler1D_common getsampler1DValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_sampler1D_common(paramNode);
  }
  
  public fx_sampler1D_common getsampler1D() throws Exception {
    return getsampler1DAt(0);
  }
  
  public void removesampler1DAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramInt);
  }
  
  public void removesampler1D() {
    removesampler1DAt(0);
  }
  
  public Node addsampler1D(fx_sampler1D_common paramfx_sampler1D_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramfx_sampler1D_common);
  }
  
  public void insertsampler1DAt(fx_sampler1D_common paramfx_sampler1D_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramInt, paramfx_sampler1D_common);
  }
  
  public void replacesampler1DAt(fx_sampler1D_common paramfx_sampler1D_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramInt, paramfx_sampler1D_common);
  }
  
  public static int getsampler2DMinCount() {
    return 1;
  }
  
  public static int getsampler2DMaxCount() {
    return 1;
  }
  
  public int getsampler2DCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D");
  }
  
  public boolean hassampler2D() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D");
  }
  
  public fx_sampler2D_common newsampler2D() {
    return new fx_sampler2D_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sampler2D"));
  }
  
  public fx_sampler2D_common getsampler2DAt(int paramInt) throws Exception {
    return new fx_sampler2D_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramInt));
  }
  
  public Node getStartingsampler2DCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D");
  }
  
  public Node getAdvancedsampler2DCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramNode);
  }
  
  public fx_sampler2D_common getsampler2DValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_sampler2D_common(paramNode);
  }
  
  public fx_sampler2D_common getsampler2D() throws Exception {
    return getsampler2DAt(0);
  }
  
  public void removesampler2DAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramInt);
  }
  
  public void removesampler2D() {
    removesampler2DAt(0);
  }
  
  public Node addsampler2D(fx_sampler2D_common paramfx_sampler2D_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramfx_sampler2D_common);
  }
  
  public void insertsampler2DAt(fx_sampler2D_common paramfx_sampler2D_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramInt, paramfx_sampler2D_common);
  }
  
  public void replacesampler2DAt(fx_sampler2D_common paramfx_sampler2D_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramInt, paramfx_sampler2D_common);
  }
  
  public static int getsampler3DMinCount() {
    return 1;
  }
  
  public static int getsampler3DMaxCount() {
    return 1;
  }
  
  public int getsampler3DCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D");
  }
  
  public boolean hassampler3D() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D");
  }
  
  public fx_sampler3D_common newsampler3D() {
    return new fx_sampler3D_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sampler3D"));
  }
  
  public fx_sampler3D_common getsampler3DAt(int paramInt) throws Exception {
    return new fx_sampler3D_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramInt));
  }
  
  public Node getStartingsampler3DCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D");
  }
  
  public Node getAdvancedsampler3DCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramNode);
  }
  
  public fx_sampler3D_common getsampler3DValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_sampler3D_common(paramNode);
  }
  
  public fx_sampler3D_common getsampler3D() throws Exception {
    return getsampler3DAt(0);
  }
  
  public void removesampler3DAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramInt);
  }
  
  public void removesampler3D() {
    removesampler3DAt(0);
  }
  
  public Node addsampler3D(fx_sampler3D_common paramfx_sampler3D_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramfx_sampler3D_common);
  }
  
  public void insertsampler3DAt(fx_sampler3D_common paramfx_sampler3D_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramInt, paramfx_sampler3D_common);
  }
  
  public void replacesampler3DAt(fx_sampler3D_common paramfx_sampler3D_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramInt, paramfx_sampler3D_common);
  }
  
  public static int getsamplerCUBEMinCount() {
    return 1;
  }
  
  public static int getsamplerCUBEMaxCount() {
    return 1;
  }
  
  public int getsamplerCUBECount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE");
  }
  
  public boolean hassamplerCUBE() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE");
  }
  
  public fx_samplerCUBE_common newsamplerCUBE() {
    return new fx_samplerCUBE_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE"));
  }
  
  public fx_samplerCUBE_common getsamplerCUBEAt(int paramInt) throws Exception {
    return new fx_samplerCUBE_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramInt));
  }
  
  public Node getStartingsamplerCUBECursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE");
  }
  
  public Node getAdvancedsamplerCUBECursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramNode);
  }
  
  public fx_samplerCUBE_common getsamplerCUBEValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_samplerCUBE_common(paramNode);
  }
  
  public fx_samplerCUBE_common getsamplerCUBE() throws Exception {
    return getsamplerCUBEAt(0);
  }
  
  public void removesamplerCUBEAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramInt);
  }
  
  public void removesamplerCUBE() {
    removesamplerCUBEAt(0);
  }
  
  public Node addsamplerCUBE(fx_samplerCUBE_common paramfx_samplerCUBE_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramfx_samplerCUBE_common);
  }
  
  public void insertsamplerCUBEAt(fx_samplerCUBE_common paramfx_samplerCUBE_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramInt, paramfx_samplerCUBE_common);
  }
  
  public void replacesamplerCUBEAt(fx_samplerCUBE_common paramfx_samplerCUBE_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramInt, paramfx_samplerCUBE_common);
  }
  
  public static int getsamplerRECTMinCount() {
    return 1;
  }
  
  public static int getsamplerRECTMaxCount() {
    return 1;
  }
  
  public int getsamplerRECTCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT");
  }
  
  public boolean hassamplerRECT() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT");
  }
  
  public fx_samplerRECT_common newsamplerRECT() {
    return new fx_samplerRECT_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "samplerRECT"));
  }
  
  public fx_samplerRECT_common getsamplerRECTAt(int paramInt) throws Exception {
    return new fx_samplerRECT_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramInt));
  }
  
  public Node getStartingsamplerRECTCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT");
  }
  
  public Node getAdvancedsamplerRECTCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramNode);
  }
  
  public fx_samplerRECT_common getsamplerRECTValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_samplerRECT_common(paramNode);
  }
  
  public fx_samplerRECT_common getsamplerRECT() throws Exception {
    return getsamplerRECTAt(0);
  }
  
  public void removesamplerRECTAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramInt);
  }
  
  public void removesamplerRECT() {
    removesamplerRECTAt(0);
  }
  
  public Node addsamplerRECT(fx_samplerRECT_common paramfx_samplerRECT_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramfx_samplerRECT_common);
  }
  
  public void insertsamplerRECTAt(fx_samplerRECT_common paramfx_samplerRECT_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramInt, paramfx_samplerRECT_common);
  }
  
  public void replacesamplerRECTAt(fx_samplerRECT_common paramfx_samplerRECT_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramInt, paramfx_samplerRECT_common);
  }
  
  public static int getsamplerDEPTHMinCount() {
    return 1;
  }
  
  public static int getsamplerDEPTHMaxCount() {
    return 1;
  }
  
  public int getsamplerDEPTHCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH");
  }
  
  public boolean hassamplerDEPTH() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH");
  }
  
  public fx_samplerDEPTH_common newsamplerDEPTH() {
    return new fx_samplerDEPTH_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH"));
  }
  
  public fx_samplerDEPTH_common getsamplerDEPTHAt(int paramInt) throws Exception {
    return new fx_samplerDEPTH_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramInt));
  }
  
  public Node getStartingsamplerDEPTHCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH");
  }
  
  public Node getAdvancedsamplerDEPTHCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramNode);
  }
  
  public fx_samplerDEPTH_common getsamplerDEPTHValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_samplerDEPTH_common(paramNode);
  }
  
  public fx_samplerDEPTH_common getsamplerDEPTH() throws Exception {
    return getsamplerDEPTHAt(0);
  }
  
  public void removesamplerDEPTHAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramInt);
  }
  
  public void removesamplerDEPTH() {
    removesamplerDEPTHAt(0);
  }
  
  public Node addsamplerDEPTH(fx_samplerDEPTH_common paramfx_samplerDEPTH_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramfx_samplerDEPTH_common);
  }
  
  public void insertsamplerDEPTHAt(fx_samplerDEPTH_common paramfx_samplerDEPTH_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramInt, paramfx_samplerDEPTH_common);
  }
  
  public void replacesamplerDEPTHAt(fx_samplerDEPTH_common paramfx_samplerDEPTH_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramInt, paramfx_samplerDEPTH_common);
  }
  
  public static int getenumMinCount() {
    return 1;
  }
  
  public static int getenumMaxCount() {
    return 1;
  }
  
  public int getenumCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "enum");
  }
  
  public boolean hasenum() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum");
  }
  
  public SchemaString newenum() {
    return new SchemaString();
  }
  
  public SchemaString getenumAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramInt)));
  }
  
  public Node getStartingenumCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum");
  }
  
  public Node getAdvancedenumCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramNode);
  }
  
  public SchemaString getenumValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getenum() throws Exception {
    return getenumAt(0);
  }
  
  public void removeenumAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramInt);
  }
  
  public void removeenum() {
    removeenumAt(0);
  }
  
  public Node addenum(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramSchemaString.toString());
  }
  
  public Node addenum(String paramString) throws Exception {
    return addenum(new SchemaString(paramString));
  }
  
  public void insertenumAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramInt, paramSchemaString.toString());
  }
  
  public void insertenumAt(String paramString, int paramInt) throws Exception {
    insertenumAt(new SchemaString(paramString), paramInt);
  }
  
  public void replaceenumAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramInt, paramSchemaString.toString());
  }
  
  public void replaceenumAt(String paramString, int paramInt) throws Exception {
    replaceenumAt(new SchemaString(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_newparam_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */