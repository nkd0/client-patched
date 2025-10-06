package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaBoolean;
import com.jmex.xml.types.SchemaLong;
import com.jmex.xml.types.SchemaToken;
import com.jmex.xml.xml.AnyTypeNode;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_surface_common extends Node {
  public fx_surface_common(fx_surface_common paramfx_surface_common) {
    super(paramfx_surface_common);
  }
  
  public fx_surface_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_surface_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_surface_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "type"); node != null; node = getDomNextChild(0, null, "type", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_null"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_null", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_target"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_target", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_cube"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_cube", node)) {
      internalAdjustPrefix(node, true);
      (new fx_surface_init_cube_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_volume"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_volume", node)) {
      internalAdjustPrefix(node, true);
      (new fx_surface_init_volume_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_planar"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_planar", node)) {
      internalAdjustPrefix(node, true);
      (new fx_surface_init_planar_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", node)) {
      internalAdjustPrefix(node, true);
      (new fx_surface_init_from_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format_hint"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format_hint", node)) {
      internalAdjustPrefix(node, true);
      (new fx_surface_format_hint_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_surface_common");
  }
  
  public static int gettypeMinCount() {
    return 1;
  }
  
  public static int gettypeMaxCount() {
    return 1;
  }
  
  public int gettypeCount() {
    return getDomChildCount(0, null, "type");
  }
  
  public boolean hastype() {
    return hasDomChild(0, null, "type");
  }
  
  public fx_surface_type_enum newtype() {
    return new fx_surface_type_enum();
  }
  
  public fx_surface_type_enum gettypeAt(int paramInt) throws Exception {
    return new fx_surface_type_enum(getDomNodeValue(getDomChildAt(0, null, "type", paramInt)));
  }
  
  public Node getStartingtypeCursor() throws Exception {
    return getDomFirstChild(0, null, "type");
  }
  
  public Node getAdvancedtypeCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "type", paramNode);
  }
  
  public fx_surface_type_enum gettypeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_type_enum(getDomNodeValue(paramNode));
  }
  
  public fx_surface_type_enum gettype() throws Exception {
    return gettypeAt(0);
  }
  
  public void removetypeAt(int paramInt) {
    removeDomChildAt(0, null, "type", paramInt);
  }
  
  public void removetype() {
    removetypeAt(0);
  }
  
  public Node addtype(fx_surface_type_enum paramfx_surface_type_enum) {
    return paramfx_surface_type_enum.isNull() ? null : appendDomChild(0, null, "type", paramfx_surface_type_enum.toString());
  }
  
  public Node addtype(String paramString) throws Exception {
    return addtype(new fx_surface_type_enum(paramString));
  }
  
  public void inserttypeAt(fx_surface_type_enum paramfx_surface_type_enum, int paramInt) {
    insertDomChildAt(0, null, "type", paramInt, paramfx_surface_type_enum.toString());
  }
  
  public void inserttypeAt(String paramString, int paramInt) throws Exception {
    inserttypeAt(new fx_surface_type_enum(paramString), paramInt);
  }
  
  public void replacetypeAt(fx_surface_type_enum paramfx_surface_type_enum, int paramInt) {
    replaceDomChildAt(0, null, "type", paramInt, paramfx_surface_type_enum.toString());
  }
  
  public void replacetypeAt(String paramString, int paramInt) throws Exception {
    replacetypeAt(new fx_surface_type_enum(paramString), paramInt);
  }
  
  public static int getinit_as_nullMinCount() {
    return 1;
  }
  
  public static int getinit_as_nullMaxCount() {
    return 1;
  }
  
  public int getinit_as_nullCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_null");
  }
  
  public boolean hasinit_as_null() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_null");
  }
  
  public AnyTypeNode newinit_as_null() {
    return new AnyTypeNode(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "init_as_null"));
  }
  
  public AnyTypeNode getinit_as_nullAt(int paramInt) throws Exception {
    return new AnyTypeNode(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_null", paramInt));
  }
  
  public Node getStartinginit_as_nullCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_null");
  }
  
  public Node getAdvancedinit_as_nullCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_null", paramNode);
  }
  
  public AnyTypeNode getinit_as_nullValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new AnyTypeNode(paramNode);
  }
  
  public AnyTypeNode getinit_as_null() throws Exception {
    return getinit_as_nullAt(0);
  }
  
  public void removeinit_as_nullAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_null", paramInt);
  }
  
  public void removeinit_as_null() {
    removeinit_as_nullAt(0);
  }
  
  public Node addinit_as_null(AnyTypeNode paramAnyTypeNode) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "init_as_null", (Node)paramAnyTypeNode);
  }
  
  public void insertinit_as_nullAt(AnyTypeNode paramAnyTypeNode, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_as_null", paramInt, (Node)paramAnyTypeNode);
  }
  
  public void replaceinit_as_nullAt(AnyTypeNode paramAnyTypeNode, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_as_null", paramInt, (Node)paramAnyTypeNode);
  }
  
  public static int getinit_as_targetMinCount() {
    return 1;
  }
  
  public static int getinit_as_targetMaxCount() {
    return 1;
  }
  
  public int getinit_as_targetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_target");
  }
  
  public boolean hasinit_as_target() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_target");
  }
  
  public AnyTypeNode newinit_as_target() {
    return new AnyTypeNode(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "init_as_target"));
  }
  
  public AnyTypeNode getinit_as_targetAt(int paramInt) throws Exception {
    return new AnyTypeNode(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_target", paramInt));
  }
  
  public Node getStartinginit_as_targetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_target");
  }
  
  public Node getAdvancedinit_as_targetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_target", paramNode);
  }
  
  public AnyTypeNode getinit_as_targetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new AnyTypeNode(paramNode);
  }
  
  public AnyTypeNode getinit_as_target() throws Exception {
    return getinit_as_targetAt(0);
  }
  
  public void removeinit_as_targetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_as_target", paramInt);
  }
  
  public void removeinit_as_target() {
    removeinit_as_targetAt(0);
  }
  
  public Node addinit_as_target(AnyTypeNode paramAnyTypeNode) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "init_as_target", (Node)paramAnyTypeNode);
  }
  
  public void insertinit_as_targetAt(AnyTypeNode paramAnyTypeNode, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_as_target", paramInt, (Node)paramAnyTypeNode);
  }
  
  public void replaceinit_as_targetAt(AnyTypeNode paramAnyTypeNode, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_as_target", paramInt, (Node)paramAnyTypeNode);
  }
  
  public static int getinit_cubeMinCount() {
    return 1;
  }
  
  public static int getinit_cubeMaxCount() {
    return 1;
  }
  
  public int getinit_cubeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "init_cube");
  }
  
  public boolean hasinit_cube() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_cube");
  }
  
  public fx_surface_init_cube_common newinit_cube() {
    return new fx_surface_init_cube_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "init_cube"));
  }
  
  public fx_surface_init_cube_common getinit_cubeAt(int paramInt) throws Exception {
    return new fx_surface_init_cube_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_cube", paramInt));
  }
  
  public Node getStartinginit_cubeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_cube");
  }
  
  public Node getAdvancedinit_cubeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_cube", paramNode);
  }
  
  public fx_surface_init_cube_common getinit_cubeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_init_cube_common(paramNode);
  }
  
  public fx_surface_init_cube_common getinit_cube() throws Exception {
    return getinit_cubeAt(0);
  }
  
  public void removeinit_cubeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_cube", paramInt);
  }
  
  public void removeinit_cube() {
    removeinit_cubeAt(0);
  }
  
  public Node addinit_cube(fx_surface_init_cube_common paramfx_surface_init_cube_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "init_cube", paramfx_surface_init_cube_common);
  }
  
  public void insertinit_cubeAt(fx_surface_init_cube_common paramfx_surface_init_cube_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_cube", paramInt, paramfx_surface_init_cube_common);
  }
  
  public void replaceinit_cubeAt(fx_surface_init_cube_common paramfx_surface_init_cube_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_cube", paramInt, paramfx_surface_init_cube_common);
  }
  
  public static int getinit_volumeMinCount() {
    return 1;
  }
  
  public static int getinit_volumeMaxCount() {
    return 1;
  }
  
  public int getinit_volumeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "init_volume");
  }
  
  public boolean hasinit_volume() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_volume");
  }
  
  public fx_surface_init_volume_common newinit_volume() {
    return new fx_surface_init_volume_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "init_volume"));
  }
  
  public fx_surface_init_volume_common getinit_volumeAt(int paramInt) throws Exception {
    return new fx_surface_init_volume_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_volume", paramInt));
  }
  
  public Node getStartinginit_volumeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_volume");
  }
  
  public Node getAdvancedinit_volumeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_volume", paramNode);
  }
  
  public fx_surface_init_volume_common getinit_volumeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_init_volume_common(paramNode);
  }
  
  public fx_surface_init_volume_common getinit_volume() throws Exception {
    return getinit_volumeAt(0);
  }
  
  public void removeinit_volumeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_volume", paramInt);
  }
  
  public void removeinit_volume() {
    removeinit_volumeAt(0);
  }
  
  public Node addinit_volume(fx_surface_init_volume_common paramfx_surface_init_volume_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "init_volume", paramfx_surface_init_volume_common);
  }
  
  public void insertinit_volumeAt(fx_surface_init_volume_common paramfx_surface_init_volume_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_volume", paramInt, paramfx_surface_init_volume_common);
  }
  
  public void replaceinit_volumeAt(fx_surface_init_volume_common paramfx_surface_init_volume_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_volume", paramInt, paramfx_surface_init_volume_common);
  }
  
  public static int getinit_planarMinCount() {
    return 1;
  }
  
  public static int getinit_planarMaxCount() {
    return 1;
  }
  
  public int getinit_planarCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "init_planar");
  }
  
  public boolean hasinit_planar() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_planar");
  }
  
  public fx_surface_init_planar_common newinit_planar() {
    return new fx_surface_init_planar_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "init_planar"));
  }
  
  public fx_surface_init_planar_common getinit_planarAt(int paramInt) throws Exception {
    return new fx_surface_init_planar_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_planar", paramInt));
  }
  
  public Node getStartinginit_planarCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_planar");
  }
  
  public Node getAdvancedinit_planarCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_planar", paramNode);
  }
  
  public fx_surface_init_planar_common getinit_planarValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_init_planar_common(paramNode);
  }
  
  public fx_surface_init_planar_common getinit_planar() throws Exception {
    return getinit_planarAt(0);
  }
  
  public void removeinit_planarAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_planar", paramInt);
  }
  
  public void removeinit_planar() {
    removeinit_planarAt(0);
  }
  
  public Node addinit_planar(fx_surface_init_planar_common paramfx_surface_init_planar_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "init_planar", paramfx_surface_init_planar_common);
  }
  
  public void insertinit_planarAt(fx_surface_init_planar_common paramfx_surface_init_planar_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_planar", paramInt, paramfx_surface_init_planar_common);
  }
  
  public void replaceinit_planarAt(fx_surface_init_planar_common paramfx_surface_init_planar_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_planar", paramInt, paramfx_surface_init_planar_common);
  }
  
  public static int getinit_fromMinCount() {
    return 1;
  }
  
  public static int getinit_fromMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinit_fromCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from");
  }
  
  public boolean hasinit_from() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from");
  }
  
  public fx_surface_init_from_common newinit_from() {
    return new fx_surface_init_from_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "init_from"));
  }
  
  public fx_surface_init_from_common getinit_fromAt(int paramInt) throws Exception {
    return new fx_surface_init_from_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", paramInt));
  }
  
  public Node getStartinginit_fromCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from");
  }
  
  public Node getAdvancedinit_fromCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", paramNode);
  }
  
  public fx_surface_init_from_common getinit_fromValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_init_from_common(paramNode);
  }
  
  public fx_surface_init_from_common getinit_from() throws Exception {
    return getinit_fromAt(0);
  }
  
  public void removeinit_fromAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "init_from", paramInt);
  }
  
  public void removeinit_from() {
    while (hasinit_from())
      removeinit_fromAt(0); 
  }
  
  public Node addinit_from(fx_surface_init_from_common paramfx_surface_init_from_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "init_from", paramfx_surface_init_from_common);
  }
  
  public void insertinit_fromAt(fx_surface_init_from_common paramfx_surface_init_from_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_from", paramInt, paramfx_surface_init_from_common);
  }
  
  public void replaceinit_fromAt(fx_surface_init_from_common paramfx_surface_init_from_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "init_from", paramInt, paramfx_surface_init_from_common);
  }
  
  public static int getformatMinCount() {
    return 0;
  }
  
  public static int getformatMaxCount() {
    return 1;
  }
  
  public int getformatCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "format");
  }
  
  public boolean hasformat() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format");
  }
  
  public SchemaToken newformat() {
    return new SchemaToken();
  }
  
  public SchemaToken getformatAt(int paramInt) throws Exception {
    return new SchemaToken(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "format", paramInt)));
  }
  
  public Node getStartingformatCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format");
  }
  
  public Node getAdvancedformatCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format", paramNode);
  }
  
  public SchemaToken getformatValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaToken(getDomNodeValue(paramNode));
  }
  
  public SchemaToken getformat() throws Exception {
    return getformatAt(0);
  }
  
  public void removeformatAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "format", paramInt);
  }
  
  public void removeformat() {
    removeformatAt(0);
  }
  
  public Node addformat(SchemaToken paramSchemaToken) {
    return paramSchemaToken.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format", paramSchemaToken.toString());
  }
  
  public Node addformat(String paramString) throws Exception {
    return addformat(new SchemaToken(paramString));
  }
  
  public void insertformatAt(SchemaToken paramSchemaToken, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "format", paramInt, paramSchemaToken.toString());
  }
  
  public void insertformatAt(String paramString, int paramInt) throws Exception {
    insertformatAt(new SchemaToken(paramString), paramInt);
  }
  
  public void replaceformatAt(SchemaToken paramSchemaToken, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "format", paramInt, paramSchemaToken.toString());
  }
  
  public void replaceformatAt(String paramString, int paramInt) throws Exception {
    replaceformatAt(new SchemaToken(paramString), paramInt);
  }
  
  public static int getformat_hintMinCount() {
    return 0;
  }
  
  public static int getformat_hintMaxCount() {
    return 1;
  }
  
  public int getformat_hintCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "format_hint");
  }
  
  public boolean hasformat_hint() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format_hint");
  }
  
  public fx_surface_format_hint_common newformat_hint() {
    return new fx_surface_format_hint_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "format_hint"));
  }
  
  public fx_surface_format_hint_common getformat_hintAt(int paramInt) throws Exception {
    return new fx_surface_format_hint_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "format_hint", paramInt));
  }
  
  public Node getStartingformat_hintCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format_hint");
  }
  
  public Node getAdvancedformat_hintCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "format_hint", paramNode);
  }
  
  public fx_surface_format_hint_common getformat_hintValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_format_hint_common(paramNode);
  }
  
  public fx_surface_format_hint_common getformat_hint() throws Exception {
    return getformat_hintAt(0);
  }
  
  public void removeformat_hintAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "format_hint", paramInt);
  }
  
  public void removeformat_hint() {
    removeformat_hintAt(0);
  }
  
  public Node addformat_hint(fx_surface_format_hint_common paramfx_surface_format_hint_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "format_hint", paramfx_surface_format_hint_common);
  }
  
  public void insertformat_hintAt(fx_surface_format_hint_common paramfx_surface_format_hint_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "format_hint", paramInt, paramfx_surface_format_hint_common);
  }
  
  public void replaceformat_hintAt(fx_surface_format_hint_common paramfx_surface_format_hint_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "format_hint", paramInt, paramfx_surface_format_hint_common);
  }
  
  public static int getsizeMinCount() {
    return 1;
  }
  
  public static int getsizeMaxCount() {
    return 1;
  }
  
  public int getsizeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "size");
  }
  
  public boolean hassize() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size");
  }
  
  public int3 newsize() {
    return new int3();
  }
  
  public int3 getsizeAt(int paramInt) throws Exception {
    return new int3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramInt)));
  }
  
  public Node getStartingsizeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size");
  }
  
  public Node getAdvancedsizeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramNode);
  }
  
  public int3 getsizeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new int3(getDomNodeValue(paramNode));
  }
  
  public int3 getsize() throws Exception {
    return getsizeAt(0);
  }
  
  public void removesizeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramInt);
  }
  
  public void removesize() {
    removesizeAt(0);
  }
  
  public Node addsize(int3 paramint3) {
    return paramint3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramint3.toString());
  }
  
  public Node addsize(String paramString) throws Exception {
    return addsize(new int3(paramString));
  }
  
  public void insertsizeAt(int3 paramint3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramInt, paramint3.toString());
  }
  
  public void insertsizeAt(String paramString, int paramInt) throws Exception {
    insertsizeAt(new int3(paramString), paramInt);
  }
  
  public void replacesizeAt(int3 paramint3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "size", paramInt, paramint3.toString());
  }
  
  public void replacesizeAt(String paramString, int paramInt) throws Exception {
    replacesizeAt(new int3(paramString), paramInt);
  }
  
  public static int getviewport_ratioMinCount() {
    return 1;
  }
  
  public static int getviewport_ratioMaxCount() {
    return 1;
  }
  
  public int getviewport_ratioCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio");
  }
  
  public boolean hasviewport_ratio() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio");
  }
  
  public float22 newviewport_ratio() {
    return new float22();
  }
  
  public float22 getviewport_ratioAt(int paramInt) throws Exception {
    return new float22(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio", paramInt)));
  }
  
  public Node getStartingviewport_ratioCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio");
  }
  
  public Node getAdvancedviewport_ratioCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio", paramNode);
  }
  
  public float22 getviewport_ratioValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float22(getDomNodeValue(paramNode));
  }
  
  public float22 getviewport_ratio() throws Exception {
    return getviewport_ratioAt(0);
  }
  
  public void removeviewport_ratioAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio", paramInt);
  }
  
  public void removeviewport_ratio() {
    removeviewport_ratioAt(0);
  }
  
  public Node addviewport_ratio(float22 paramfloat22) {
    return paramfloat22.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio", paramfloat22.toString());
  }
  
  public Node addviewport_ratio(String paramString) throws Exception {
    return addviewport_ratio(new float22(paramString));
  }
  
  public void insertviewport_ratioAt(float22 paramfloat22, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio", paramInt, paramfloat22.toString());
  }
  
  public void insertviewport_ratioAt(String paramString, int paramInt) throws Exception {
    insertviewport_ratioAt(new float22(paramString), paramInt);
  }
  
  public void replaceviewport_ratioAt(float22 paramfloat22, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "viewport_ratio", paramInt, paramfloat22.toString());
  }
  
  public void replaceviewport_ratioAt(String paramString, int paramInt) throws Exception {
    replaceviewport_ratioAt(new float22(paramString), paramInt);
  }
  
  public static int getmip_levelsMinCount() {
    return 0;
  }
  
  public static int getmip_levelsMaxCount() {
    return 1;
  }
  
  public int getmip_levelsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels");
  }
  
  public boolean hasmip_levels() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels");
  }
  
  public SchemaLong newmip_levels() {
    return new SchemaLong();
  }
  
  public SchemaLong getmip_levelsAt(int paramInt) throws Exception {
    return new SchemaLong(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels", paramInt)));
  }
  
  public Node getStartingmip_levelsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels");
  }
  
  public Node getAdvancedmip_levelsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels", paramNode);
  }
  
  public SchemaLong getmip_levelsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaLong(getDomNodeValue(paramNode));
  }
  
  public SchemaLong getmip_levels() throws Exception {
    return getmip_levelsAt(0);
  }
  
  public void removemip_levelsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels", paramInt);
  }
  
  public void removemip_levels() {
    removemip_levelsAt(0);
  }
  
  public Node addmip_levels(SchemaLong paramSchemaLong) {
    return paramSchemaLong.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels", paramSchemaLong.toString());
  }
  
  public Node addmip_levels(String paramString) throws Exception {
    return addmip_levels(new SchemaLong(paramString));
  }
  
  public void insertmip_levelsAt(SchemaLong paramSchemaLong, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels", paramInt, paramSchemaLong.toString());
  }
  
  public void insertmip_levelsAt(String paramString, int paramInt) throws Exception {
    insertmip_levelsAt(new SchemaLong(paramString), paramInt);
  }
  
  public void replacemip_levelsAt(SchemaLong paramSchemaLong, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mip_levels", paramInt, paramSchemaLong.toString());
  }
  
  public void replacemip_levelsAt(String paramString, int paramInt) throws Exception {
    replacemip_levelsAt(new SchemaLong(paramString), paramInt);
  }
  
  public static int getmipmap_generateMinCount() {
    return 0;
  }
  
  public static int getmipmap_generateMaxCount() {
    return 1;
  }
  
  public int getmipmap_generateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate");
  }
  
  public boolean hasmipmap_generate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate");
  }
  
  public SchemaBoolean newmipmap_generate() {
    return new SchemaBoolean();
  }
  
  public SchemaBoolean getmipmap_generateAt(int paramInt) throws Exception {
    return new SchemaBoolean(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate", paramInt)));
  }
  
  public Node getStartingmipmap_generateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate");
  }
  
  public Node getAdvancedmipmap_generateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate", paramNode);
  }
  
  public SchemaBoolean getmipmap_generateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaBoolean(getDomNodeValue(paramNode));
  }
  
  public SchemaBoolean getmipmap_generate() throws Exception {
    return getmipmap_generateAt(0);
  }
  
  public void removemipmap_generateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate", paramInt);
  }
  
  public void removemipmap_generate() {
    removemipmap_generateAt(0);
  }
  
  public Node addmipmap_generate(SchemaBoolean paramSchemaBoolean) {
    return paramSchemaBoolean.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate", paramSchemaBoolean.toString());
  }
  
  public Node addmipmap_generate(String paramString) throws Exception {
    return addmipmap_generate(new SchemaBoolean(paramString));
  }
  
  public void insertmipmap_generateAt(SchemaBoolean paramSchemaBoolean, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate", paramInt, paramSchemaBoolean.toString());
  }
  
  public void insertmipmap_generateAt(String paramString, int paramInt) throws Exception {
    insertmipmap_generateAt(new SchemaBoolean(paramString), paramInt);
  }
  
  public void replacemipmap_generateAt(SchemaBoolean paramSchemaBoolean, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mipmap_generate", paramInt, paramSchemaBoolean.toString());
  }
  
  public void replacemipmap_generateAt(String paramString, int paramInt) throws Exception {
    replacemipmap_generateAt(new SchemaBoolean(paramString), paramInt);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_surface_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */