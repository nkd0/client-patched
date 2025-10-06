package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class common_newparam_type extends Node {
  public common_newparam_type(common_newparam_type paramcommon_newparam_type) {
    super(paramcommon_newparam_type);
  }
  
  public common_newparam_type(Node paramNode) {
    super(paramNode);
  }
  
  public common_newparam_type(Document paramDocument) {
    super(paramDocument);
  }
  
  public common_newparam_type(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "semantic", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "surface", node)) {
      internalAdjustPrefix(node, true);
      (new fx_surface_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sampler2D", node)) {
      internalAdjustPrefix(node, true);
      (new fx_sampler2D_common(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "common_newparam_type");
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
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\common_newparam_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */