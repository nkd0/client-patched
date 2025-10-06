package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class glsl_newparam extends Node {
  public glsl_newparam(glsl_newparam paramglsl_newparam) {
    super(paramglsl_newparam);
  }
  
  public glsl_newparam(Node paramNode) {
    super(paramNode);
  }
  
  public glsl_newparam(Document paramDocument) {
    super(paramDocument);
  }
  
  public glsl_newparam(Document paramDocument, String paramString1, String paramString2, String paramString3) {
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
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", node)) {
      internalAdjustPrefix(node, true);
      (new glsl_surface_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D", node)) {
      internalAdjustPrefix(node, true);
      (new gl_sampler1D(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D", node)) {
      internalAdjustPrefix(node, true);
      (new gl_sampler2D(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D", node)) {
      internalAdjustPrefix(node, true);
      (new gl_sampler3D(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", node)) {
      internalAdjustPrefix(node, true);
      (new gl_samplerCUBE(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", node)) {
      internalAdjustPrefix(node, true);
      (new gl_samplerRECT(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", node)) {
      internalAdjustPrefix(node, true);
      (new gl_samplerDEPTH(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "array"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "array", node)) {
      internalAdjustPrefix(node, true);
      (new glsl_newarray_type(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "glsl_newparam");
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
  
  public glsl_identifier newsid() {
    return new glsl_identifier();
  }
  
  public glsl_identifier getsidAt(int paramInt) throws Exception {
    return new glsl_identifier(getDomNodeValue(getDomChildAt(0, null, "sid", paramInt)));
  }
  
  public Node getStartingsidCursor() throws Exception {
    return getDomFirstChild(0, null, "sid");
  }
  
  public Node getAdvancedsidCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "sid", paramNode);
  }
  
  public glsl_identifier getsidValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_identifier(getDomNodeValue(paramNode));
  }
  
  public glsl_identifier getsid() throws Exception {
    return getsidAt(0);
  }
  
  public void removesidAt(int paramInt) {
    removeDomChildAt(0, null, "sid", paramInt);
  }
  
  public void removesid() {
    removesidAt(0);
  }
  
  public Node addsid(glsl_identifier paramglsl_identifier) {
    return paramglsl_identifier.isNull() ? null : appendDomChild(0, null, "sid", paramglsl_identifier.toString());
  }
  
  public Node addsid(String paramString) throws Exception {
    return addsid(new glsl_identifier(paramString));
  }
  
  public void insertsidAt(glsl_identifier paramglsl_identifier, int paramInt) {
    insertDomChildAt(0, null, "sid", paramInt, paramglsl_identifier.toString());
  }
  
  public void insertsidAt(String paramString, int paramInt) throws Exception {
    insertsidAt(new glsl_identifier(paramString), paramInt);
  }
  
  public void replacesidAt(glsl_identifier paramglsl_identifier, int paramInt) {
    replaceDomChildAt(0, null, "sid", paramInt, paramglsl_identifier.toString());
  }
  
  public void replacesidAt(String paramString, int paramInt) throws Exception {
    replacesidAt(new glsl_identifier(paramString), paramInt);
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
  
  public glsl_bool newbool() {
    return new glsl_bool();
  }
  
  public glsl_bool getboolAt(int paramInt) throws Exception {
    return new glsl_bool(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt)));
  }
  
  public Node getStartingboolCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool");
  }
  
  public Node getAdvancedboolCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramNode);
  }
  
  public glsl_bool getboolValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_bool(getDomNodeValue(paramNode));
  }
  
  public glsl_bool getbool() throws Exception {
    return getboolAt(0);
  }
  
  public void removeboolAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt);
  }
  
  public void removebool() {
    removeboolAt(0);
  }
  
  public Node addbool(glsl_bool paramglsl_bool) {
    return paramglsl_bool.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramglsl_bool.toString());
  }
  
  public Node addbool(String paramString) throws Exception {
    return addbool(new glsl_bool(paramString));
  }
  
  public void insertboolAt(glsl_bool paramglsl_bool, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt, paramglsl_bool.toString());
  }
  
  public void insertboolAt(String paramString, int paramInt) throws Exception {
    insertboolAt(new glsl_bool(paramString), paramInt);
  }
  
  public void replaceboolAt(glsl_bool paramglsl_bool, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt, paramglsl_bool.toString());
  }
  
  public void replaceboolAt(String paramString, int paramInt) throws Exception {
    replaceboolAt(new glsl_bool(paramString), paramInt);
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
  
  public glsl_bool2 newbool2() {
    return new glsl_bool2();
  }
  
  public glsl_bool2 getbool2At(int paramInt) throws Exception {
    return new glsl_bool2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt)));
  }
  
  public Node getStartingbool2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2");
  }
  
  public Node getAdvancedbool2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramNode);
  }
  
  public glsl_bool2 getbool2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_bool2(getDomNodeValue(paramNode));
  }
  
  public glsl_bool2 getbool2() throws Exception {
    return getbool2At(0);
  }
  
  public void removebool2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt);
  }
  
  public void removebool2() {
    removebool2At(0);
  }
  
  public Node addbool2(glsl_bool2 paramglsl_bool2) {
    return paramglsl_bool2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramglsl_bool2.toString());
  }
  
  public Node addbool2(String paramString) throws Exception {
    return addbool2(new glsl_bool2(paramString));
  }
  
  public void insertbool2At(glsl_bool2 paramglsl_bool2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt, paramglsl_bool2.toString());
  }
  
  public void insertbool2At(String paramString, int paramInt) throws Exception {
    insertbool2At(new glsl_bool2(paramString), paramInt);
  }
  
  public void replacebool2At(glsl_bool2 paramglsl_bool2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt, paramglsl_bool2.toString());
  }
  
  public void replacebool2At(String paramString, int paramInt) throws Exception {
    replacebool2At(new glsl_bool2(paramString), paramInt);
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
  
  public glsl_bool3 newbool3() {
    return new glsl_bool3();
  }
  
  public glsl_bool3 getbool3At(int paramInt) throws Exception {
    return new glsl_bool3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt)));
  }
  
  public Node getStartingbool3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3");
  }
  
  public Node getAdvancedbool3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramNode);
  }
  
  public glsl_bool3 getbool3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_bool3(getDomNodeValue(paramNode));
  }
  
  public glsl_bool3 getbool3() throws Exception {
    return getbool3At(0);
  }
  
  public void removebool3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt);
  }
  
  public void removebool3() {
    removebool3At(0);
  }
  
  public Node addbool3(glsl_bool3 paramglsl_bool3) {
    return paramglsl_bool3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramglsl_bool3.toString());
  }
  
  public Node addbool3(String paramString) throws Exception {
    return addbool3(new glsl_bool3(paramString));
  }
  
  public void insertbool3At(glsl_bool3 paramglsl_bool3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt, paramglsl_bool3.toString());
  }
  
  public void insertbool3At(String paramString, int paramInt) throws Exception {
    insertbool3At(new glsl_bool3(paramString), paramInt);
  }
  
  public void replacebool3At(glsl_bool3 paramglsl_bool3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt, paramglsl_bool3.toString());
  }
  
  public void replacebool3At(String paramString, int paramInt) throws Exception {
    replacebool3At(new glsl_bool3(paramString), paramInt);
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
  
  public glsl_bool4 newbool4() {
    return new glsl_bool4();
  }
  
  public glsl_bool4 getbool4At(int paramInt) throws Exception {
    return new glsl_bool4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt)));
  }
  
  public Node getStartingbool4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4");
  }
  
  public Node getAdvancedbool4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramNode);
  }
  
  public glsl_bool4 getbool4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_bool4(getDomNodeValue(paramNode));
  }
  
  public glsl_bool4 getbool4() throws Exception {
    return getbool4At(0);
  }
  
  public void removebool4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt);
  }
  
  public void removebool4() {
    removebool4At(0);
  }
  
  public Node addbool4(glsl_bool4 paramglsl_bool4) {
    return paramglsl_bool4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramglsl_bool4.toString());
  }
  
  public Node addbool4(String paramString) throws Exception {
    return addbool4(new glsl_bool4(paramString));
  }
  
  public void insertbool4At(glsl_bool4 paramglsl_bool4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt, paramglsl_bool4.toString());
  }
  
  public void insertbool4At(String paramString, int paramInt) throws Exception {
    insertbool4At(new glsl_bool4(paramString), paramInt);
  }
  
  public void replacebool4At(glsl_bool4 paramglsl_bool4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt, paramglsl_bool4.toString());
  }
  
  public void replacebool4At(String paramString, int paramInt) throws Exception {
    replacebool4At(new glsl_bool4(paramString), paramInt);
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
  
  public glsl_float newfloat2() {
    return new glsl_float();
  }
  
  public glsl_float getfloat2At(int paramInt) throws Exception {
    return new glsl_float(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt)));
  }
  
  public Node getStartingfloat2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float");
  }
  
  public Node getAdvancedfloat2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramNode);
  }
  
  public glsl_float getfloat2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_float(getDomNodeValue(paramNode));
  }
  
  public glsl_float getfloat2() throws Exception {
    return getfloat2At(0);
  }
  
  public void removefloat2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt);
  }
  
  public void removefloat2() {
    removefloat2At(0);
  }
  
  public Node addfloat2(glsl_float paramglsl_float) {
    return paramglsl_float.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramglsl_float.toString());
  }
  
  public Node addfloat2(String paramString) throws Exception {
    return addfloat2(new glsl_float(paramString));
  }
  
  public void insertfloat2At(glsl_float paramglsl_float, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt, paramglsl_float.toString());
  }
  
  public void insertfloat2At(String paramString, int paramInt) throws Exception {
    insertfloat2At(new glsl_float(paramString), paramInt);
  }
  
  public void replacefloat2At(glsl_float paramglsl_float, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt, paramglsl_float.toString());
  }
  
  public void replacefloat2At(String paramString, int paramInt) throws Exception {
    replacefloat2At(new glsl_float(paramString), paramInt);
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
  
  public glsl_float2 newfloat22() {
    return new glsl_float2();
  }
  
  public glsl_float2 getfloat22At(int paramInt) throws Exception {
    return new glsl_float2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt)));
  }
  
  public Node getStartingfloat22Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2");
  }
  
  public Node getAdvancedfloat22Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramNode);
  }
  
  public glsl_float2 getfloat22ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_float2(getDomNodeValue(paramNode));
  }
  
  public glsl_float2 getfloat22() throws Exception {
    return getfloat22At(0);
  }
  
  public void removefloat22At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt);
  }
  
  public void removefloat22() {
    removefloat22At(0);
  }
  
  public Node addfloat22(glsl_float2 paramglsl_float2) {
    return paramglsl_float2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramglsl_float2.toString());
  }
  
  public Node addfloat22(String paramString) throws Exception {
    return addfloat22(new glsl_float2(paramString));
  }
  
  public void insertfloat22At(glsl_float2 paramglsl_float2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt, paramglsl_float2.toString());
  }
  
  public void insertfloat22At(String paramString, int paramInt) throws Exception {
    insertfloat22At(new glsl_float2(paramString), paramInt);
  }
  
  public void replacefloat22At(glsl_float2 paramglsl_float2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt, paramglsl_float2.toString());
  }
  
  public void replacefloat22At(String paramString, int paramInt) throws Exception {
    replacefloat22At(new glsl_float2(paramString), paramInt);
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
  
  public glsl_float3 newfloat3() {
    return new glsl_float3();
  }
  
  public glsl_float3 getfloat3At(int paramInt) throws Exception {
    return new glsl_float3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt)));
  }
  
  public Node getStartingfloat3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3");
  }
  
  public Node getAdvancedfloat3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramNode);
  }
  
  public glsl_float3 getfloat3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_float3(getDomNodeValue(paramNode));
  }
  
  public glsl_float3 getfloat3() throws Exception {
    return getfloat3At(0);
  }
  
  public void removefloat3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt);
  }
  
  public void removefloat3() {
    removefloat3At(0);
  }
  
  public Node addfloat3(glsl_float3 paramglsl_float3) {
    return paramglsl_float3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramglsl_float3.toString());
  }
  
  public Node addfloat3(String paramString) throws Exception {
    return addfloat3(new glsl_float3(paramString));
  }
  
  public void insertfloat3At(glsl_float3 paramglsl_float3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt, paramglsl_float3.toString());
  }
  
  public void insertfloat3At(String paramString, int paramInt) throws Exception {
    insertfloat3At(new glsl_float3(paramString), paramInt);
  }
  
  public void replacefloat3At(glsl_float3 paramglsl_float3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt, paramglsl_float3.toString());
  }
  
  public void replacefloat3At(String paramString, int paramInt) throws Exception {
    replacefloat3At(new glsl_float3(paramString), paramInt);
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
  
  public glsl_float4 newfloat4() {
    return new glsl_float4();
  }
  
  public glsl_float4 getfloat4At(int paramInt) throws Exception {
    return new glsl_float4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt)));
  }
  
  public Node getStartingfloat4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4");
  }
  
  public Node getAdvancedfloat4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramNode);
  }
  
  public glsl_float4 getfloat4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_float4(getDomNodeValue(paramNode));
  }
  
  public glsl_float4 getfloat4() throws Exception {
    return getfloat4At(0);
  }
  
  public void removefloat4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt);
  }
  
  public void removefloat4() {
    removefloat4At(0);
  }
  
  public Node addfloat4(glsl_float4 paramglsl_float4) {
    return paramglsl_float4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramglsl_float4.toString());
  }
  
  public Node addfloat4(String paramString) throws Exception {
    return addfloat4(new glsl_float4(paramString));
  }
  
  public void insertfloat4At(glsl_float4 paramglsl_float4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt, paramglsl_float4.toString());
  }
  
  public void insertfloat4At(String paramString, int paramInt) throws Exception {
    insertfloat4At(new glsl_float4(paramString), paramInt);
  }
  
  public void replacefloat4At(glsl_float4 paramglsl_float4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt, paramglsl_float4.toString());
  }
  
  public void replacefloat4At(String paramString, int paramInt) throws Exception {
    replacefloat4At(new glsl_float4(paramString), paramInt);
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
  
  public glsl_float2x2 newfloat2x2() {
    return new glsl_float2x2();
  }
  
  public glsl_float2x2 getfloat2x2At(int paramInt) throws Exception {
    return new glsl_float2x2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt)));
  }
  
  public Node getStartingfloat2x2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2");
  }
  
  public Node getAdvancedfloat2x2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramNode);
  }
  
  public glsl_float2x2 getfloat2x2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_float2x2(getDomNodeValue(paramNode));
  }
  
  public glsl_float2x2 getfloat2x2() throws Exception {
    return getfloat2x2At(0);
  }
  
  public void removefloat2x2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt);
  }
  
  public void removefloat2x2() {
    removefloat2x2At(0);
  }
  
  public Node addfloat2x2(glsl_float2x2 paramglsl_float2x2) {
    return paramglsl_float2x2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramglsl_float2x2.toString());
  }
  
  public Node addfloat2x2(String paramString) throws Exception {
    return addfloat2x2(new glsl_float2x2(paramString));
  }
  
  public void insertfloat2x2At(glsl_float2x2 paramglsl_float2x2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt, paramglsl_float2x2.toString());
  }
  
  public void insertfloat2x2At(String paramString, int paramInt) throws Exception {
    insertfloat2x2At(new glsl_float2x2(paramString), paramInt);
  }
  
  public void replacefloat2x2At(glsl_float2x2 paramglsl_float2x2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt, paramglsl_float2x2.toString());
  }
  
  public void replacefloat2x2At(String paramString, int paramInt) throws Exception {
    replacefloat2x2At(new glsl_float2x2(paramString), paramInt);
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
  
  public glsl_float3x3 newfloat3x3() {
    return new glsl_float3x3();
  }
  
  public glsl_float3x3 getfloat3x3At(int paramInt) throws Exception {
    return new glsl_float3x3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt)));
  }
  
  public Node getStartingfloat3x3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3");
  }
  
  public Node getAdvancedfloat3x3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramNode);
  }
  
  public glsl_float3x3 getfloat3x3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_float3x3(getDomNodeValue(paramNode));
  }
  
  public glsl_float3x3 getfloat3x3() throws Exception {
    return getfloat3x3At(0);
  }
  
  public void removefloat3x3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt);
  }
  
  public void removefloat3x3() {
    removefloat3x3At(0);
  }
  
  public Node addfloat3x3(glsl_float3x3 paramglsl_float3x3) {
    return paramglsl_float3x3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramglsl_float3x3.toString());
  }
  
  public Node addfloat3x3(String paramString) throws Exception {
    return addfloat3x3(new glsl_float3x3(paramString));
  }
  
  public void insertfloat3x3At(glsl_float3x3 paramglsl_float3x3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt, paramglsl_float3x3.toString());
  }
  
  public void insertfloat3x3At(String paramString, int paramInt) throws Exception {
    insertfloat3x3At(new glsl_float3x3(paramString), paramInt);
  }
  
  public void replacefloat3x3At(glsl_float3x3 paramglsl_float3x3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt, paramglsl_float3x3.toString());
  }
  
  public void replacefloat3x3At(String paramString, int paramInt) throws Exception {
    replacefloat3x3At(new glsl_float3x3(paramString), paramInt);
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
  
  public glsl_float4x4 newfloat4x4() {
    return new glsl_float4x4();
  }
  
  public glsl_float4x4 getfloat4x4At(int paramInt) throws Exception {
    return new glsl_float4x4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt)));
  }
  
  public Node getStartingfloat4x4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4");
  }
  
  public Node getAdvancedfloat4x4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramNode);
  }
  
  public glsl_float4x4 getfloat4x4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_float4x4(getDomNodeValue(paramNode));
  }
  
  public glsl_float4x4 getfloat4x4() throws Exception {
    return getfloat4x4At(0);
  }
  
  public void removefloat4x4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt);
  }
  
  public void removefloat4x4() {
    removefloat4x4At(0);
  }
  
  public Node addfloat4x4(glsl_float4x4 paramglsl_float4x4) {
    return paramglsl_float4x4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramglsl_float4x4.toString());
  }
  
  public Node addfloat4x4(String paramString) throws Exception {
    return addfloat4x4(new glsl_float4x4(paramString));
  }
  
  public void insertfloat4x4At(glsl_float4x4 paramglsl_float4x4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt, paramglsl_float4x4.toString());
  }
  
  public void insertfloat4x4At(String paramString, int paramInt) throws Exception {
    insertfloat4x4At(new glsl_float4x4(paramString), paramInt);
  }
  
  public void replacefloat4x4At(glsl_float4x4 paramglsl_float4x4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt, paramglsl_float4x4.toString());
  }
  
  public void replacefloat4x4At(String paramString, int paramInt) throws Exception {
    replacefloat4x4At(new glsl_float4x4(paramString), paramInt);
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
  
  public glsl_int newint2() {
    return new glsl_int();
  }
  
  public glsl_int getint2At(int paramInt) throws Exception {
    return new glsl_int(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt)));
  }
  
  public Node getStartingint2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int");
  }
  
  public Node getAdvancedint2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramNode);
  }
  
  public glsl_int getint2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_int(getDomNodeValue(paramNode));
  }
  
  public glsl_int getint2() throws Exception {
    return getint2At(0);
  }
  
  public void removeint2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt);
  }
  
  public void removeint2() {
    removeint2At(0);
  }
  
  public Node addint2(glsl_int paramglsl_int) {
    return paramglsl_int.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramglsl_int.toString());
  }
  
  public Node addint2(String paramString) throws Exception {
    return addint2(new glsl_int(paramString));
  }
  
  public void insertint2At(glsl_int paramglsl_int, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt, paramglsl_int.toString());
  }
  
  public void insertint2At(String paramString, int paramInt) throws Exception {
    insertint2At(new glsl_int(paramString), paramInt);
  }
  
  public void replaceint2At(glsl_int paramglsl_int, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt, paramglsl_int.toString());
  }
  
  public void replaceint2At(String paramString, int paramInt) throws Exception {
    replaceint2At(new glsl_int(paramString), paramInt);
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
  
  public glsl_int2 newint22() {
    return new glsl_int2();
  }
  
  public glsl_int2 getint22At(int paramInt) throws Exception {
    return new glsl_int2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt)));
  }
  
  public Node getStartingint22Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2");
  }
  
  public Node getAdvancedint22Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramNode);
  }
  
  public glsl_int2 getint22ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_int2(getDomNodeValue(paramNode));
  }
  
  public glsl_int2 getint22() throws Exception {
    return getint22At(0);
  }
  
  public void removeint22At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt);
  }
  
  public void removeint22() {
    removeint22At(0);
  }
  
  public Node addint22(glsl_int2 paramglsl_int2) {
    return paramglsl_int2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramglsl_int2.toString());
  }
  
  public Node addint22(String paramString) throws Exception {
    return addint22(new glsl_int2(paramString));
  }
  
  public void insertint22At(glsl_int2 paramglsl_int2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt, paramglsl_int2.toString());
  }
  
  public void insertint22At(String paramString, int paramInt) throws Exception {
    insertint22At(new glsl_int2(paramString), paramInt);
  }
  
  public void replaceint22At(glsl_int2 paramglsl_int2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt, paramglsl_int2.toString());
  }
  
  public void replaceint22At(String paramString, int paramInt) throws Exception {
    replaceint22At(new glsl_int2(paramString), paramInt);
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
  
  public glsl_int3 newint3() {
    return new glsl_int3();
  }
  
  public glsl_int3 getint3At(int paramInt) throws Exception {
    return new glsl_int3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt)));
  }
  
  public Node getStartingint3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3");
  }
  
  public Node getAdvancedint3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramNode);
  }
  
  public glsl_int3 getint3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_int3(getDomNodeValue(paramNode));
  }
  
  public glsl_int3 getint3() throws Exception {
    return getint3At(0);
  }
  
  public void removeint3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt);
  }
  
  public void removeint3() {
    removeint3At(0);
  }
  
  public Node addint3(glsl_int3 paramglsl_int3) {
    return paramglsl_int3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramglsl_int3.toString());
  }
  
  public Node addint3(String paramString) throws Exception {
    return addint3(new glsl_int3(paramString));
  }
  
  public void insertint3At(glsl_int3 paramglsl_int3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt, paramglsl_int3.toString());
  }
  
  public void insertint3At(String paramString, int paramInt) throws Exception {
    insertint3At(new glsl_int3(paramString), paramInt);
  }
  
  public void replaceint3At(glsl_int3 paramglsl_int3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt, paramglsl_int3.toString());
  }
  
  public void replaceint3At(String paramString, int paramInt) throws Exception {
    replaceint3At(new glsl_int3(paramString), paramInt);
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
  
  public glsl_int4 newint4() {
    return new glsl_int4();
  }
  
  public glsl_int4 getint4At(int paramInt) throws Exception {
    return new glsl_int4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt)));
  }
  
  public Node getStartingint4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4");
  }
  
  public Node getAdvancedint4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramNode);
  }
  
  public glsl_int4 getint4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_int4(getDomNodeValue(paramNode));
  }
  
  public glsl_int4 getint4() throws Exception {
    return getint4At(0);
  }
  
  public void removeint4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt);
  }
  
  public void removeint4() {
    removeint4At(0);
  }
  
  public Node addint4(glsl_int4 paramglsl_int4) {
    return paramglsl_int4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramglsl_int4.toString());
  }
  
  public Node addint4(String paramString) throws Exception {
    return addint4(new glsl_int4(paramString));
  }
  
  public void insertint4At(glsl_int4 paramglsl_int4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt, paramglsl_int4.toString());
  }
  
  public void insertint4At(String paramString, int paramInt) throws Exception {
    insertint4At(new glsl_int4(paramString), paramInt);
  }
  
  public void replaceint4At(glsl_int4 paramglsl_int4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt, paramglsl_int4.toString());
  }
  
  public void replaceint4At(String paramString, int paramInt) throws Exception {
    replaceint4At(new glsl_int4(paramString), paramInt);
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
  
  public glsl_surface_type newsurface() {
    return new glsl_surface_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "surface"));
  }
  
  public glsl_surface_type getsurfaceAt(int paramInt) throws Exception {
    return new glsl_surface_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt));
  }
  
  public Node getStartingsurfaceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface");
  }
  
  public Node getAdvancedsurfaceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramNode);
  }
  
  public glsl_surface_type getsurfaceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_surface_type(paramNode);
  }
  
  public glsl_surface_type getsurface() throws Exception {
    return getsurfaceAt(0);
  }
  
  public void removesurfaceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt);
  }
  
  public void removesurface() {
    removesurfaceAt(0);
  }
  
  public Node addsurface(glsl_surface_type paramglsl_surface_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "surface", paramglsl_surface_type);
  }
  
  public void insertsurfaceAt(glsl_surface_type paramglsl_surface_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt, paramglsl_surface_type);
  }
  
  public void replacesurfaceAt(glsl_surface_type paramglsl_surface_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "surface", paramInt, paramglsl_surface_type);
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
  
  public gl_sampler1D newsampler1D() {
    return new gl_sampler1D(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sampler1D"));
  }
  
  public gl_sampler1D getsampler1DAt(int paramInt) throws Exception {
    return new gl_sampler1D(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramInt));
  }
  
  public Node getStartingsampler1DCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D");
  }
  
  public Node getAdvancedsampler1DCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramNode);
  }
  
  public gl_sampler1D getsampler1DValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gl_sampler1D(paramNode);
  }
  
  public gl_sampler1D getsampler1D() throws Exception {
    return getsampler1DAt(0);
  }
  
  public void removesampler1DAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramInt);
  }
  
  public void removesampler1D() {
    removesampler1DAt(0);
  }
  
  public Node addsampler1D(gl_sampler1D paramgl_sampler1D) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramgl_sampler1D);
  }
  
  public void insertsampler1DAt(gl_sampler1D paramgl_sampler1D, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramInt, paramgl_sampler1D);
  }
  
  public void replacesampler1DAt(gl_sampler1D paramgl_sampler1D, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler1D", paramInt, paramgl_sampler1D);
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
  
  public gl_sampler2D newsampler2D() {
    return new gl_sampler2D(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sampler2D"));
  }
  
  public gl_sampler2D getsampler2DAt(int paramInt) throws Exception {
    return new gl_sampler2D(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramInt));
  }
  
  public Node getStartingsampler2DCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D");
  }
  
  public Node getAdvancedsampler2DCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramNode);
  }
  
  public gl_sampler2D getsampler2DValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gl_sampler2D(paramNode);
  }
  
  public gl_sampler2D getsampler2D() throws Exception {
    return getsampler2DAt(0);
  }
  
  public void removesampler2DAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramInt);
  }
  
  public void removesampler2D() {
    removesampler2DAt(0);
  }
  
  public Node addsampler2D(gl_sampler2D paramgl_sampler2D) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramgl_sampler2D);
  }
  
  public void insertsampler2DAt(gl_sampler2D paramgl_sampler2D, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramInt, paramgl_sampler2D);
  }
  
  public void replacesampler2DAt(gl_sampler2D paramgl_sampler2D, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler2D", paramInt, paramgl_sampler2D);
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
  
  public gl_sampler3D newsampler3D() {
    return new gl_sampler3D(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sampler3D"));
  }
  
  public gl_sampler3D getsampler3DAt(int paramInt) throws Exception {
    return new gl_sampler3D(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramInt));
  }
  
  public Node getStartingsampler3DCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D");
  }
  
  public Node getAdvancedsampler3DCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramNode);
  }
  
  public gl_sampler3D getsampler3DValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gl_sampler3D(paramNode);
  }
  
  public gl_sampler3D getsampler3D() throws Exception {
    return getsampler3DAt(0);
  }
  
  public void removesampler3DAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramInt);
  }
  
  public void removesampler3D() {
    removesampler3DAt(0);
  }
  
  public Node addsampler3D(gl_sampler3D paramgl_sampler3D) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramgl_sampler3D);
  }
  
  public void insertsampler3DAt(gl_sampler3D paramgl_sampler3D, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramInt, paramgl_sampler3D);
  }
  
  public void replacesampler3DAt(gl_sampler3D paramgl_sampler3D, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sampler3D", paramInt, paramgl_sampler3D);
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
  
  public gl_samplerCUBE newsamplerCUBE() {
    return new gl_samplerCUBE(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE"));
  }
  
  public gl_samplerCUBE getsamplerCUBEAt(int paramInt) throws Exception {
    return new gl_samplerCUBE(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramInt));
  }
  
  public Node getStartingsamplerCUBECursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE");
  }
  
  public Node getAdvancedsamplerCUBECursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramNode);
  }
  
  public gl_samplerCUBE getsamplerCUBEValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gl_samplerCUBE(paramNode);
  }
  
  public gl_samplerCUBE getsamplerCUBE() throws Exception {
    return getsamplerCUBEAt(0);
  }
  
  public void removesamplerCUBEAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramInt);
  }
  
  public void removesamplerCUBE() {
    removesamplerCUBEAt(0);
  }
  
  public Node addsamplerCUBE(gl_samplerCUBE paramgl_samplerCUBE) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramgl_samplerCUBE);
  }
  
  public void insertsamplerCUBEAt(gl_samplerCUBE paramgl_samplerCUBE, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramInt, paramgl_samplerCUBE);
  }
  
  public void replacesamplerCUBEAt(gl_samplerCUBE paramgl_samplerCUBE, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerCUBE", paramInt, paramgl_samplerCUBE);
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
  
  public gl_samplerRECT newsamplerRECT() {
    return new gl_samplerRECT(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "samplerRECT"));
  }
  
  public gl_samplerRECT getsamplerRECTAt(int paramInt) throws Exception {
    return new gl_samplerRECT(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramInt));
  }
  
  public Node getStartingsamplerRECTCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT");
  }
  
  public Node getAdvancedsamplerRECTCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramNode);
  }
  
  public gl_samplerRECT getsamplerRECTValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gl_samplerRECT(paramNode);
  }
  
  public gl_samplerRECT getsamplerRECT() throws Exception {
    return getsamplerRECTAt(0);
  }
  
  public void removesamplerRECTAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramInt);
  }
  
  public void removesamplerRECT() {
    removesamplerRECTAt(0);
  }
  
  public Node addsamplerRECT(gl_samplerRECT paramgl_samplerRECT) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramgl_samplerRECT);
  }
  
  public void insertsamplerRECTAt(gl_samplerRECT paramgl_samplerRECT, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramInt, paramgl_samplerRECT);
  }
  
  public void replacesamplerRECTAt(gl_samplerRECT paramgl_samplerRECT, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerRECT", paramInt, paramgl_samplerRECT);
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
  
  public gl_samplerDEPTH newsamplerDEPTH() {
    return new gl_samplerDEPTH(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH"));
  }
  
  public gl_samplerDEPTH getsamplerDEPTHAt(int paramInt) throws Exception {
    return new gl_samplerDEPTH(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramInt));
  }
  
  public Node getStartingsamplerDEPTHCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH");
  }
  
  public Node getAdvancedsamplerDEPTHCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramNode);
  }
  
  public gl_samplerDEPTH getsamplerDEPTHValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gl_samplerDEPTH(paramNode);
  }
  
  public gl_samplerDEPTH getsamplerDEPTH() throws Exception {
    return getsamplerDEPTHAt(0);
  }
  
  public void removesamplerDEPTHAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramInt);
  }
  
  public void removesamplerDEPTH() {
    removesamplerDEPTHAt(0);
  }
  
  public Node addsamplerDEPTH(gl_samplerDEPTH paramgl_samplerDEPTH) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramgl_samplerDEPTH);
  }
  
  public void insertsamplerDEPTHAt(gl_samplerDEPTH paramgl_samplerDEPTH, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramInt, paramgl_samplerDEPTH);
  }
  
  public void replacesamplerDEPTHAt(gl_samplerDEPTH paramgl_samplerDEPTH, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "samplerDEPTH", paramInt, paramgl_samplerDEPTH);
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
  
  public gl_enumeration newenum() {
    return new gl_enumeration();
  }
  
  public gl_enumeration getenumAt(int paramInt) throws Exception {
    return new gl_enumeration(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramInt)));
  }
  
  public Node getStartingenumCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum");
  }
  
  public Node getAdvancedenumCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramNode);
  }
  
  public gl_enumeration getenumValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gl_enumeration(getDomNodeValue(paramNode));
  }
  
  public gl_enumeration getenum() throws Exception {
    return getenumAt(0);
  }
  
  public void removeenumAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramInt);
  }
  
  public void removeenum() {
    removeenumAt(0);
  }
  
  public Node addenum(gl_enumeration paramgl_enumeration) {
    return paramgl_enumeration.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramgl_enumeration.toString());
  }
  
  public Node addenum(String paramString) throws Exception {
    return addenum(new gl_enumeration(paramString));
  }
  
  public void insertenumAt(gl_enumeration paramgl_enumeration, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramInt, paramgl_enumeration.toString());
  }
  
  public void insertenumAt(String paramString, int paramInt) throws Exception {
    insertenumAt(new gl_enumeration(paramString), paramInt);
  }
  
  public void replaceenumAt(gl_enumeration paramgl_enumeration, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "enum", paramInt, paramgl_enumeration.toString());
  }
  
  public void replaceenumAt(String paramString, int paramInt) throws Exception {
    replaceenumAt(new gl_enumeration(paramString), paramInt);
  }
  
  public static int getarrayMinCount() {
    return 1;
  }
  
  public static int getarrayMaxCount() {
    return 1;
  }
  
  public int getarrayCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "array");
  }
  
  public boolean hasarray() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "array");
  }
  
  public glsl_newarray_type newarray() {
    return new glsl_newarray_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "array"));
  }
  
  public glsl_newarray_type getarrayAt(int paramInt) throws Exception {
    return new glsl_newarray_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "array", paramInt));
  }
  
  public Node getStartingarrayCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "array");
  }
  
  public Node getAdvancedarrayCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "array", paramNode);
  }
  
  public glsl_newarray_type getarrayValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_newarray_type(paramNode);
  }
  
  public glsl_newarray_type getarray() throws Exception {
    return getarrayAt(0);
  }
  
  public void removearrayAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "array", paramInt);
  }
  
  public void removearray() {
    removearrayAt(0);
  }
  
  public Node addarray(glsl_newarray_type paramglsl_newarray_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "array", paramglsl_newarray_type);
  }
  
  public void insertarrayAt(glsl_newarray_type paramglsl_newarray_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "array", paramInt, paramglsl_newarray_type);
  }
  
  public void replacearrayAt(glsl_newarray_type paramglsl_newarray_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "array", paramInt, paramglsl_newarray_type);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\glsl_newparam.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */