package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class passType3 extends Node {
  public passType3(passType3 parampassType3) {
    super(parampassType3);
  }
  
  public passType3(Node paramNode) {
    super(paramNode);
  }
  
  public passType3(Document paramDocument) {
    super(paramDocument);
  }
  
  public passType3(Document paramDocument, String paramString1, String paramString2, String paramString3) {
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
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", node)) {
      internalAdjustPrefix(node, true);
      (new fx_colortarget_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", node)) {
      internalAdjustPrefix(node, true);
      (new fx_depthtarget_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", node)) {
      internalAdjustPrefix(node, true);
      (new fx_stenciltarget_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", node)) {
      internalAdjustPrefix(node, true);
      (new fx_clearcolor_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", node)) {
      internalAdjustPrefix(node, true);
      (new fx_cleardepth_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", node)) {
      internalAdjustPrefix(node, true);
      (new fx_clearstencil_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "draw"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "draw", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func", node)) {
      internalAdjustPrefix(node, true);
      (new alpha_funcType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func", node)) {
      internalAdjustPrefix(node, true);
      (new blend_funcType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate", node)) {
      internalAdjustPrefix(node, true);
      (new blend_func_separateType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation", node)) {
      internalAdjustPrefix(node, true);
      (new blend_equationType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate", node)) {
      internalAdjustPrefix(node, true);
      (new blend_equation_separateType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material", node)) {
      internalAdjustPrefix(node, true);
      (new color_materialType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face", node)) {
      internalAdjustPrefix(node, true);
      (new cull_faceType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func", node)) {
      internalAdjustPrefix(node, true);
      (new depth_funcType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode", node)) {
      internalAdjustPrefix(node, true);
      (new fog_modeType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src", node)) {
      internalAdjustPrefix(node, true);
      (new fog_coord_srcType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face", node)) {
      internalAdjustPrefix(node, true);
      (new front_faceType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control", node)) {
      internalAdjustPrefix(node, true);
      (new light_model_color_controlType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op", node)) {
      internalAdjustPrefix(node, true);
      (new logic_opType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_mode"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_mode", node)) {
      internalAdjustPrefix(node, true);
      (new polygon_modeType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model", node)) {
      internalAdjustPrefix(node, true);
      (new shade_modelType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_funcType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_opType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_func_separateType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_op_separateType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_mask_separateType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable", node)) {
      internalAdjustPrefix(node, true);
      (new light_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient", node)) {
      internalAdjustPrefix(node, true);
      (new light_ambientType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", node)) {
      internalAdjustPrefix(node, true);
      (new light_diffuseType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular", node)) {
      internalAdjustPrefix(node, true);
      (new light_specularType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position", node)) {
      internalAdjustPrefix(node, true);
      (new light_positionType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", node)) {
      internalAdjustPrefix(node, true);
      (new light_constant_attenuationType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation", node)) {
      internalAdjustPrefix(node, true);
      (new light_linear_attenuationType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", node)) {
      internalAdjustPrefix(node, true);
      (new light_quadratic_attenuationType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", node)) {
      internalAdjustPrefix(node, true);
      (new light_spot_cutoffType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", node)) {
      internalAdjustPrefix(node, true);
      (new light_spot_directionType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", node)) {
      internalAdjustPrefix(node, true);
      (new light_spot_exponentType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D", node)) {
      internalAdjustPrefix(node, true);
      (new texture1DType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D", node)) {
      internalAdjustPrefix(node, true);
      (new texture2DType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D", node)) {
      internalAdjustPrefix(node, true);
      (new texture3DType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE", node)) {
      internalAdjustPrefix(node, true);
      (new textureCUBEType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT", node)) {
      internalAdjustPrefix(node, true);
      (new textureRECTType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH", node)) {
      internalAdjustPrefix(node, true);
      (new textureDEPTHType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable", node)) {
      internalAdjustPrefix(node, true);
      (new texture1D_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable", node)) {
      internalAdjustPrefix(node, true);
      (new texture2D_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable", node)) {
      internalAdjustPrefix(node, true);
      (new texture3D_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable", node)) {
      internalAdjustPrefix(node, true);
      (new textureCUBE_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable", node)) {
      internalAdjustPrefix(node, true);
      (new textureRECT_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable", node)) {
      internalAdjustPrefix(node, true);
      (new textureDEPTH_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_color"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_color", node)) {
      internalAdjustPrefix(node, true);
      (new texture_env_colorType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode", node)) {
      internalAdjustPrefix(node, true);
      (new texture_env_modeType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane", node)) {
      internalAdjustPrefix(node, true);
      (new clip_planeType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", node)) {
      internalAdjustPrefix(node, true);
      (new clip_plane_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_color"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_color", node)) {
      internalAdjustPrefix(node, true);
      (new blend_colorType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color", node)) {
      internalAdjustPrefix(node, true);
      (new clear_colorType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", node)) {
      internalAdjustPrefix(node, true);
      (new clear_stencilType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth", node)) {
      internalAdjustPrefix(node, true);
      (new clear_depthType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask", node)) {
      internalAdjustPrefix(node, true);
      (new color_maskType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds", node)) {
      internalAdjustPrefix(node, true);
      (new depth_boundsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask", node)) {
      internalAdjustPrefix(node, true);
      (new depth_maskType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range", node)) {
      internalAdjustPrefix(node, true);
      (new depth_rangeType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density", node)) {
      internalAdjustPrefix(node, true);
      (new fog_densityType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start", node)) {
      internalAdjustPrefix(node, true);
      (new fog_startType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end", node)) {
      internalAdjustPrefix(node, true);
      (new fog_endType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color", node)) {
      internalAdjustPrefix(node, true);
      (new fog_colorType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", node)) {
      internalAdjustPrefix(node, true);
      (new light_model_ambientType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", node)) {
      internalAdjustPrefix(node, true);
      (new lighting_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple", node)) {
      internalAdjustPrefix(node, true);
      (new line_stippleType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width", node)) {
      internalAdjustPrefix(node, true);
      (new line_widthType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient", node)) {
      internalAdjustPrefix(node, true);
      (new material_ambientType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", node)) {
      internalAdjustPrefix(node, true);
      (new material_diffuseType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission", node)) {
      internalAdjustPrefix(node, true);
      (new material_emissionType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess", node)) {
      internalAdjustPrefix(node, true);
      (new material_shininessType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular", node)) {
      internalAdjustPrefix(node, true);
      (new material_specularType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", node)) {
      internalAdjustPrefix(node, true);
      (new model_view_matrixType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", node)) {
      internalAdjustPrefix(node, true);
      (new point_distance_attenuationType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", node)) {
      internalAdjustPrefix(node, true);
      (new point_fade_threshold_sizeType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size", node)) {
      internalAdjustPrefix(node, true);
      (new point_sizeType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min", node)) {
      internalAdjustPrefix(node, true);
      (new point_size_minType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max", node)) {
      internalAdjustPrefix(node, true);
      (new point_size_maxType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", node)) {
      internalAdjustPrefix(node, true);
      (new polygon_offsetType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", node)) {
      internalAdjustPrefix(node, true);
      (new projection_matrixType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor", node)) {
      internalAdjustPrefix(node, true);
      (new scissorType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_maskType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", node)) {
      internalAdjustPrefix(node, true);
      (new alpha_test_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable", node)) {
      internalAdjustPrefix(node, true);
      (new auto_normal_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable", node)) {
      internalAdjustPrefix(node, true);
      (new blend_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", node)) {
      internalAdjustPrefix(node, true);
      (new color_logic_op_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", node)) {
      internalAdjustPrefix(node, true);
      (new color_material_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", node)) {
      internalAdjustPrefix(node, true);
      (new cull_face_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable", node)) {
      internalAdjustPrefix(node, true);
      (new depth_bounds_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable", node)) {
      internalAdjustPrefix(node, true);
      (new depth_clamp_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", node)) {
      internalAdjustPrefix(node, true);
      (new depth_test_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable", node)) {
      internalAdjustPrefix(node, true);
      (new dither_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable", node)) {
      internalAdjustPrefix(node, true);
      (new fog_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable", node)) {
      internalAdjustPrefix(node, true);
      (new light_model_local_viewer_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", node)) {
      internalAdjustPrefix(node, true);
      (new light_model_two_side_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", node)) {
      internalAdjustPrefix(node, true);
      (new line_smooth_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable", node)) {
      internalAdjustPrefix(node, true);
      (new line_stipple_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable", node)) {
      internalAdjustPrefix(node, true);
      (new logic_op_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", node)) {
      internalAdjustPrefix(node, true);
      (new multisample_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", node)) {
      internalAdjustPrefix(node, true);
      (new normalize_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", node)) {
      internalAdjustPrefix(node, true);
      (new point_smooth_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", node)) {
      internalAdjustPrefix(node, true);
      (new polygon_offset_fill_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable", node)) {
      internalAdjustPrefix(node, true);
      (new polygon_offset_line_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable", node)) {
      internalAdjustPrefix(node, true);
      (new polygon_offset_point_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable", node)) {
      internalAdjustPrefix(node, true);
      (new polygon_smooth_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable", node)) {
      internalAdjustPrefix(node, true);
      (new polygon_stipple_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", node)) {
      internalAdjustPrefix(node, true);
      (new rescale_normal_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", node)) {
      internalAdjustPrefix(node, true);
      (new sample_alpha_to_coverage_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", node)) {
      internalAdjustPrefix(node, true);
      (new sample_alpha_to_one_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", node)) {
      internalAdjustPrefix(node, true);
      (new sample_coverage_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", node)) {
      internalAdjustPrefix(node, true);
      (new scissor_test_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_test_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shader"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shader", node)) {
      internalAdjustPrefix(node, true);
      (new shaderType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "pass");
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
  
  public static int getcolor_targetMinCount() {
    return 0;
  }
  
  public static int getcolor_targetMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getcolor_targetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target");
  }
  
  public boolean hascolor_target() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target");
  }
  
  public fx_colortarget_common newcolor_target() {
    return new fx_colortarget_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color_target"));
  }
  
  public fx_colortarget_common getcolor_targetAt(int paramInt) throws Exception {
    return new fx_colortarget_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", paramInt));
  }
  
  public Node getStartingcolor_targetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target");
  }
  
  public Node getAdvancedcolor_targetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", paramNode);
  }
  
  public fx_colortarget_common getcolor_targetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_colortarget_common(paramNode);
  }
  
  public fx_colortarget_common getcolor_target() throws Exception {
    return getcolor_targetAt(0);
  }
  
  public void removecolor_targetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", paramInt);
  }
  
  public void removecolor_target() {
    while (hascolor_target())
      removecolor_targetAt(0); 
  }
  
  public Node addcolor_target(fx_colortarget_common paramfx_colortarget_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color_target", paramfx_colortarget_common);
  }
  
  public void insertcolor_targetAt(fx_colortarget_common paramfx_colortarget_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_target", paramInt, paramfx_colortarget_common);
  }
  
  public void replacecolor_targetAt(fx_colortarget_common paramfx_colortarget_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_target", paramInt, paramfx_colortarget_common);
  }
  
  public static int getdepth_targetMinCount() {
    return 0;
  }
  
  public static int getdepth_targetMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getdepth_targetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target");
  }
  
  public boolean hasdepth_target() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target");
  }
  
  public fx_depthtarget_common newdepth_target() {
    return new fx_depthtarget_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_target"));
  }
  
  public fx_depthtarget_common getdepth_targetAt(int paramInt) throws Exception {
    return new fx_depthtarget_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramInt));
  }
  
  public Node getStartingdepth_targetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target");
  }
  
  public Node getAdvanceddepth_targetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramNode);
  }
  
  public fx_depthtarget_common getdepth_targetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_depthtarget_common(paramNode);
  }
  
  public fx_depthtarget_common getdepth_target() throws Exception {
    return getdepth_targetAt(0);
  }
  
  public void removedepth_targetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramInt);
  }
  
  public void removedepth_target() {
    while (hasdepth_target())
      removedepth_targetAt(0); 
  }
  
  public Node adddepth_target(fx_depthtarget_common paramfx_depthtarget_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramfx_depthtarget_common);
  }
  
  public void insertdepth_targetAt(fx_depthtarget_common paramfx_depthtarget_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramInt, paramfx_depthtarget_common);
  }
  
  public void replacedepth_targetAt(fx_depthtarget_common paramfx_depthtarget_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramInt, paramfx_depthtarget_common);
  }
  
  public static int getstencil_targetMinCount() {
    return 0;
  }
  
  public static int getstencil_targetMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getstencil_targetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target");
  }
  
  public boolean hasstencil_target() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target");
  }
  
  public fx_stenciltarget_common newstencil_target() {
    return new fx_stenciltarget_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_target"));
  }
  
  public fx_stenciltarget_common getstencil_targetAt(int paramInt) throws Exception {
    return new fx_stenciltarget_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramInt));
  }
  
  public Node getStartingstencil_targetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target");
  }
  
  public Node getAdvancedstencil_targetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramNode);
  }
  
  public fx_stenciltarget_common getstencil_targetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_stenciltarget_common(paramNode);
  }
  
  public fx_stenciltarget_common getstencil_target() throws Exception {
    return getstencil_targetAt(0);
  }
  
  public void removestencil_targetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramInt);
  }
  
  public void removestencil_target() {
    while (hasstencil_target())
      removestencil_targetAt(0); 
  }
  
  public Node addstencil_target(fx_stenciltarget_common paramfx_stenciltarget_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramfx_stenciltarget_common);
  }
  
  public void insertstencil_targetAt(fx_stenciltarget_common paramfx_stenciltarget_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramInt, paramfx_stenciltarget_common);
  }
  
  public void replacestencil_targetAt(fx_stenciltarget_common paramfx_stenciltarget_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramInt, paramfx_stenciltarget_common);
  }
  
  public static int getcolor_clearMinCount() {
    return 0;
  }
  
  public static int getcolor_clearMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getcolor_clearCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear");
  }
  
  public boolean hascolor_clear() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear");
  }
  
  public fx_clearcolor_common newcolor_clear() {
    return new fx_clearcolor_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color_clear"));
  }
  
  public fx_clearcolor_common getcolor_clearAt(int paramInt) throws Exception {
    return new fx_clearcolor_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramInt));
  }
  
  public Node getStartingcolor_clearCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear");
  }
  
  public Node getAdvancedcolor_clearCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramNode);
  }
  
  public fx_clearcolor_common getcolor_clearValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_clearcolor_common(paramNode);
  }
  
  public fx_clearcolor_common getcolor_clear() throws Exception {
    return getcolor_clearAt(0);
  }
  
  public void removecolor_clearAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramInt);
  }
  
  public void removecolor_clear() {
    while (hascolor_clear())
      removecolor_clearAt(0); 
  }
  
  public Node addcolor_clear(fx_clearcolor_common paramfx_clearcolor_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramfx_clearcolor_common);
  }
  
  public void insertcolor_clearAt(fx_clearcolor_common paramfx_clearcolor_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramInt, paramfx_clearcolor_common);
  }
  
  public void replacecolor_clearAt(fx_clearcolor_common paramfx_clearcolor_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramInt, paramfx_clearcolor_common);
  }
  
  public static int getdepth_clearMinCount() {
    return 0;
  }
  
  public static int getdepth_clearMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getdepth_clearCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear");
  }
  
  public boolean hasdepth_clear() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear");
  }
  
  public fx_cleardepth_common newdepth_clear() {
    return new fx_cleardepth_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_clear"));
  }
  
  public fx_cleardepth_common getdepth_clearAt(int paramInt) throws Exception {
    return new fx_cleardepth_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramInt));
  }
  
  public Node getStartingdepth_clearCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear");
  }
  
  public Node getAdvanceddepth_clearCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramNode);
  }
  
  public fx_cleardepth_common getdepth_clearValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_cleardepth_common(paramNode);
  }
  
  public fx_cleardepth_common getdepth_clear() throws Exception {
    return getdepth_clearAt(0);
  }
  
  public void removedepth_clearAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramInt);
  }
  
  public void removedepth_clear() {
    while (hasdepth_clear())
      removedepth_clearAt(0); 
  }
  
  public Node adddepth_clear(fx_cleardepth_common paramfx_cleardepth_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramfx_cleardepth_common);
  }
  
  public void insertdepth_clearAt(fx_cleardepth_common paramfx_cleardepth_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramInt, paramfx_cleardepth_common);
  }
  
  public void replacedepth_clearAt(fx_cleardepth_common paramfx_cleardepth_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramInt, paramfx_cleardepth_common);
  }
  
  public static int getstencil_clearMinCount() {
    return 0;
  }
  
  public static int getstencil_clearMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getstencil_clearCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear");
  }
  
  public boolean hasstencil_clear() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear");
  }
  
  public fx_clearstencil_common newstencil_clear() {
    return new fx_clearstencil_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_clear"));
  }
  
  public fx_clearstencil_common getstencil_clearAt(int paramInt) throws Exception {
    return new fx_clearstencil_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramInt));
  }
  
  public Node getStartingstencil_clearCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear");
  }
  
  public Node getAdvancedstencil_clearCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramNode);
  }
  
  public fx_clearstencil_common getstencil_clearValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_clearstencil_common(paramNode);
  }
  
  public fx_clearstencil_common getstencil_clear() throws Exception {
    return getstencil_clearAt(0);
  }
  
  public void removestencil_clearAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramInt);
  }
  
  public void removestencil_clear() {
    while (hasstencil_clear())
      removestencil_clearAt(0); 
  }
  
  public Node addstencil_clear(fx_clearstencil_common paramfx_clearstencil_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramfx_clearstencil_common);
  }
  
  public void insertstencil_clearAt(fx_clearstencil_common paramfx_clearstencil_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramInt, paramfx_clearstencil_common);
  }
  
  public void replacestencil_clearAt(fx_clearstencil_common paramfx_clearstencil_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramInt, paramfx_clearstencil_common);
  }
  
  public static int getdrawMinCount() {
    return 0;
  }
  
  public static int getdrawMaxCount() {
    return 1;
  }
  
  public int getdrawCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "draw");
  }
  
  public boolean hasdraw() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "draw");
  }
  
  public fx_draw_common newdraw() {
    return new fx_draw_common();
  }
  
  public fx_draw_common getdrawAt(int paramInt) throws Exception {
    return new fx_draw_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "draw", paramInt)));
  }
  
  public Node getStartingdrawCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "draw");
  }
  
  public Node getAdvanceddrawCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "draw", paramNode);
  }
  
  public fx_draw_common getdrawValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_draw_common(getDomNodeValue(paramNode));
  }
  
  public fx_draw_common getdraw() throws Exception {
    return getdrawAt(0);
  }
  
  public void removedrawAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "draw", paramInt);
  }
  
  public void removedraw() {
    removedrawAt(0);
  }
  
  public Node adddraw(fx_draw_common paramfx_draw_common) {
    return paramfx_draw_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "draw", paramfx_draw_common.toString());
  }
  
  public Node adddraw(String paramString) throws Exception {
    return adddraw(new fx_draw_common(paramString));
  }
  
  public void insertdrawAt(fx_draw_common paramfx_draw_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "draw", paramInt, paramfx_draw_common.toString());
  }
  
  public void insertdrawAt(String paramString, int paramInt) throws Exception {
    insertdrawAt(new fx_draw_common(paramString), paramInt);
  }
  
  public void replacedrawAt(fx_draw_common paramfx_draw_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "draw", paramInt, paramfx_draw_common.toString());
  }
  
  public void replacedrawAt(String paramString, int paramInt) throws Exception {
    replacedrawAt(new fx_draw_common(paramString), paramInt);
  }
  
  public static int getalpha_funcMinCount() {
    return 1;
  }
  
  public static int getalpha_funcMaxCount() {
    return 1;
  }
  
  public int getalpha_funcCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func");
  }
  
  public boolean hasalpha_func() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func");
  }
  
  public alpha_funcType newalpha_func() {
    return new alpha_funcType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "alpha_func"));
  }
  
  public alpha_funcType getalpha_funcAt(int paramInt) throws Exception {
    return new alpha_funcType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramInt));
  }
  
  public Node getStartingalpha_funcCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func");
  }
  
  public Node getAdvancedalpha_funcCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramNode);
  }
  
  public alpha_funcType getalpha_funcValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new alpha_funcType(paramNode);
  }
  
  public alpha_funcType getalpha_func() throws Exception {
    return getalpha_funcAt(0);
  }
  
  public void removealpha_funcAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramInt);
  }
  
  public void removealpha_func() {
    removealpha_funcAt(0);
  }
  
  public Node addalpha_func(alpha_funcType paramalpha_funcType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramalpha_funcType);
  }
  
  public void insertalpha_funcAt(alpha_funcType paramalpha_funcType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramInt, paramalpha_funcType);
  }
  
  public void replacealpha_funcAt(alpha_funcType paramalpha_funcType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramInt, paramalpha_funcType);
  }
  
  public static int getblend_funcMinCount() {
    return 1;
  }
  
  public static int getblend_funcMaxCount() {
    return 1;
  }
  
  public int getblend_funcCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func");
  }
  
  public boolean hasblend_func() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func");
  }
  
  public blend_funcType newblend_func() {
    return new blend_funcType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "blend_func"));
  }
  
  public blend_funcType getblend_funcAt(int paramInt) throws Exception {
    return new blend_funcType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramInt));
  }
  
  public Node getStartingblend_funcCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func");
  }
  
  public Node getAdvancedblend_funcCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramNode);
  }
  
  public blend_funcType getblend_funcValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new blend_funcType(paramNode);
  }
  
  public blend_funcType getblend_func() throws Exception {
    return getblend_funcAt(0);
  }
  
  public void removeblend_funcAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramInt);
  }
  
  public void removeblend_func() {
    removeblend_funcAt(0);
  }
  
  public Node addblend_func(blend_funcType paramblend_funcType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramblend_funcType);
  }
  
  public void insertblend_funcAt(blend_funcType paramblend_funcType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramInt, paramblend_funcType);
  }
  
  public void replaceblend_funcAt(blend_funcType paramblend_funcType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramInt, paramblend_funcType);
  }
  
  public static int getblend_func_separateMinCount() {
    return 1;
  }
  
  public static int getblend_func_separateMaxCount() {
    return 1;
  }
  
  public int getblend_func_separateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate");
  }
  
  public boolean hasblend_func_separate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate");
  }
  
  public blend_func_separateType newblend_func_separate() {
    return new blend_func_separateType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate"));
  }
  
  public blend_func_separateType getblend_func_separateAt(int paramInt) throws Exception {
    return new blend_func_separateType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate", paramInt));
  }
  
  public Node getStartingblend_func_separateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate");
  }
  
  public Node getAdvancedblend_func_separateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate", paramNode);
  }
  
  public blend_func_separateType getblend_func_separateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new blend_func_separateType(paramNode);
  }
  
  public blend_func_separateType getblend_func_separate() throws Exception {
    return getblend_func_separateAt(0);
  }
  
  public void removeblend_func_separateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate", paramInt);
  }
  
  public void removeblend_func_separate() {
    removeblend_func_separateAt(0);
  }
  
  public Node addblend_func_separate(blend_func_separateType paramblend_func_separateType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate", paramblend_func_separateType);
  }
  
  public void insertblend_func_separateAt(blend_func_separateType paramblend_func_separateType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate", paramInt, paramblend_func_separateType);
  }
  
  public void replaceblend_func_separateAt(blend_func_separateType paramblend_func_separateType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_func_separate", paramInt, paramblend_func_separateType);
  }
  
  public static int getblend_equationMinCount() {
    return 1;
  }
  
  public static int getblend_equationMaxCount() {
    return 1;
  }
  
  public int getblend_equationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation");
  }
  
  public boolean hasblend_equation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation");
  }
  
  public blend_equationType newblend_equation() {
    return new blend_equationType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "blend_equation"));
  }
  
  public blend_equationType getblend_equationAt(int paramInt) throws Exception {
    return new blend_equationType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation", paramInt));
  }
  
  public Node getStartingblend_equationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation");
  }
  
  public Node getAdvancedblend_equationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation", paramNode);
  }
  
  public blend_equationType getblend_equationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new blend_equationType(paramNode);
  }
  
  public blend_equationType getblend_equation() throws Exception {
    return getblend_equationAt(0);
  }
  
  public void removeblend_equationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation", paramInt);
  }
  
  public void removeblend_equation() {
    removeblend_equationAt(0);
  }
  
  public Node addblend_equation(blend_equationType paramblend_equationType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "blend_equation", paramblend_equationType);
  }
  
  public void insertblend_equationAt(blend_equationType paramblend_equationType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_equation", paramInt, paramblend_equationType);
  }
  
  public void replaceblend_equationAt(blend_equationType paramblend_equationType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_equation", paramInt, paramblend_equationType);
  }
  
  public static int getblend_equation_separateMinCount() {
    return 1;
  }
  
  public static int getblend_equation_separateMaxCount() {
    return 1;
  }
  
  public int getblend_equation_separateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate");
  }
  
  public boolean hasblend_equation_separate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate");
  }
  
  public blend_equation_separateType newblend_equation_separate() {
    return new blend_equation_separateType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate"));
  }
  
  public blend_equation_separateType getblend_equation_separateAt(int paramInt) throws Exception {
    return new blend_equation_separateType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate", paramInt));
  }
  
  public Node getStartingblend_equation_separateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate");
  }
  
  public Node getAdvancedblend_equation_separateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate", paramNode);
  }
  
  public blend_equation_separateType getblend_equation_separateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new blend_equation_separateType(paramNode);
  }
  
  public blend_equation_separateType getblend_equation_separate() throws Exception {
    return getblend_equation_separateAt(0);
  }
  
  public void removeblend_equation_separateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate", paramInt);
  }
  
  public void removeblend_equation_separate() {
    removeblend_equation_separateAt(0);
  }
  
  public Node addblend_equation_separate(blend_equation_separateType paramblend_equation_separateType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate", paramblend_equation_separateType);
  }
  
  public void insertblend_equation_separateAt(blend_equation_separateType paramblend_equation_separateType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate", paramInt, paramblend_equation_separateType);
  }
  
  public void replaceblend_equation_separateAt(blend_equation_separateType paramblend_equation_separateType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_equation_separate", paramInt, paramblend_equation_separateType);
  }
  
  public static int getcolor_materialMinCount() {
    return 1;
  }
  
  public static int getcolor_materialMaxCount() {
    return 1;
  }
  
  public int getcolor_materialCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material");
  }
  
  public boolean hascolor_material() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material");
  }
  
  public color_materialType newcolor_material() {
    return new color_materialType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color_material"));
  }
  
  public color_materialType getcolor_materialAt(int paramInt) throws Exception {
    return new color_materialType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material", paramInt));
  }
  
  public Node getStartingcolor_materialCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material");
  }
  
  public Node getAdvancedcolor_materialCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material", paramNode);
  }
  
  public color_materialType getcolor_materialValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new color_materialType(paramNode);
  }
  
  public color_materialType getcolor_material() throws Exception {
    return getcolor_materialAt(0);
  }
  
  public void removecolor_materialAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material", paramInt);
  }
  
  public void removecolor_material() {
    removecolor_materialAt(0);
  }
  
  public Node addcolor_material(color_materialType paramcolor_materialType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color_material", paramcolor_materialType);
  }
  
  public void insertcolor_materialAt(color_materialType paramcolor_materialType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_material", paramInt, paramcolor_materialType);
  }
  
  public void replacecolor_materialAt(color_materialType paramcolor_materialType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_material", paramInt, paramcolor_materialType);
  }
  
  public static int getcull_faceMinCount() {
    return 1;
  }
  
  public static int getcull_faceMaxCount() {
    return 1;
  }
  
  public int getcull_faceCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face");
  }
  
  public boolean hascull_face() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face");
  }
  
  public cull_faceType newcull_face() {
    return new cull_faceType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "cull_face"));
  }
  
  public cull_faceType getcull_faceAt(int paramInt) throws Exception {
    return new cull_faceType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramInt));
  }
  
  public Node getStartingcull_faceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face");
  }
  
  public Node getAdvancedcull_faceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramNode);
  }
  
  public cull_faceType getcull_faceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new cull_faceType(paramNode);
  }
  
  public cull_faceType getcull_face() throws Exception {
    return getcull_faceAt(0);
  }
  
  public void removecull_faceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramInt);
  }
  
  public void removecull_face() {
    removecull_faceAt(0);
  }
  
  public Node addcull_face(cull_faceType paramcull_faceType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramcull_faceType);
  }
  
  public void insertcull_faceAt(cull_faceType paramcull_faceType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramInt, paramcull_faceType);
  }
  
  public void replacecull_faceAt(cull_faceType paramcull_faceType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramInt, paramcull_faceType);
  }
  
  public static int getdepth_funcMinCount() {
    return 1;
  }
  
  public static int getdepth_funcMaxCount() {
    return 1;
  }
  
  public int getdepth_funcCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func");
  }
  
  public boolean hasdepth_func() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func");
  }
  
  public depth_funcType newdepth_func() {
    return new depth_funcType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_func"));
  }
  
  public depth_funcType getdepth_funcAt(int paramInt) throws Exception {
    return new depth_funcType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramInt));
  }
  
  public Node getStartingdepth_funcCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func");
  }
  
  public Node getAdvanceddepth_funcCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramNode);
  }
  
  public depth_funcType getdepth_funcValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_funcType(paramNode);
  }
  
  public depth_funcType getdepth_func() throws Exception {
    return getdepth_funcAt(0);
  }
  
  public void removedepth_funcAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramInt);
  }
  
  public void removedepth_func() {
    removedepth_funcAt(0);
  }
  
  public Node adddepth_func(depth_funcType paramdepth_funcType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramdepth_funcType);
  }
  
  public void insertdepth_funcAt(depth_funcType paramdepth_funcType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramInt, paramdepth_funcType);
  }
  
  public void replacedepth_funcAt(depth_funcType paramdepth_funcType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramInt, paramdepth_funcType);
  }
  
  public static int getfog_modeMinCount() {
    return 1;
  }
  
  public static int getfog_modeMaxCount() {
    return 1;
  }
  
  public int getfog_modeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode");
  }
  
  public boolean hasfog_mode() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode");
  }
  
  public fog_modeType newfog_mode() {
    return new fog_modeType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_mode"));
  }
  
  public fog_modeType getfog_modeAt(int paramInt) throws Exception {
    return new fog_modeType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramInt));
  }
  
  public Node getStartingfog_modeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode");
  }
  
  public Node getAdvancedfog_modeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramNode);
  }
  
  public fog_modeType getfog_modeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_modeType(paramNode);
  }
  
  public fog_modeType getfog_mode() throws Exception {
    return getfog_modeAt(0);
  }
  
  public void removefog_modeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramInt);
  }
  
  public void removefog_mode() {
    removefog_modeAt(0);
  }
  
  public Node addfog_mode(fog_modeType paramfog_modeType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramfog_modeType);
  }
  
  public void insertfog_modeAt(fog_modeType paramfog_modeType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramInt, paramfog_modeType);
  }
  
  public void replacefog_modeAt(fog_modeType paramfog_modeType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramInt, paramfog_modeType);
  }
  
  public static int getfog_coord_srcMinCount() {
    return 1;
  }
  
  public static int getfog_coord_srcMaxCount() {
    return 1;
  }
  
  public int getfog_coord_srcCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src");
  }
  
  public boolean hasfog_coord_src() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src");
  }
  
  public fog_coord_srcType newfog_coord_src() {
    return new fog_coord_srcType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src"));
  }
  
  public fog_coord_srcType getfog_coord_srcAt(int paramInt) throws Exception {
    return new fog_coord_srcType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src", paramInt));
  }
  
  public Node getStartingfog_coord_srcCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src");
  }
  
  public Node getAdvancedfog_coord_srcCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src", paramNode);
  }
  
  public fog_coord_srcType getfog_coord_srcValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_coord_srcType(paramNode);
  }
  
  public fog_coord_srcType getfog_coord_src() throws Exception {
    return getfog_coord_srcAt(0);
  }
  
  public void removefog_coord_srcAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src", paramInt);
  }
  
  public void removefog_coord_src() {
    removefog_coord_srcAt(0);
  }
  
  public Node addfog_coord_src(fog_coord_srcType paramfog_coord_srcType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src", paramfog_coord_srcType);
  }
  
  public void insertfog_coord_srcAt(fog_coord_srcType paramfog_coord_srcType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src", paramInt, paramfog_coord_srcType);
  }
  
  public void replacefog_coord_srcAt(fog_coord_srcType paramfog_coord_srcType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_coord_src", paramInt, paramfog_coord_srcType);
  }
  
  public static int getfront_faceMinCount() {
    return 1;
  }
  
  public static int getfront_faceMaxCount() {
    return 1;
  }
  
  public int getfront_faceCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face");
  }
  
  public boolean hasfront_face() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face");
  }
  
  public front_faceType newfront_face() {
    return new front_faceType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "front_face"));
  }
  
  public front_faceType getfront_faceAt(int paramInt) throws Exception {
    return new front_faceType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face", paramInt));
  }
  
  public Node getStartingfront_faceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face");
  }
  
  public Node getAdvancedfront_faceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face", paramNode);
  }
  
  public front_faceType getfront_faceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new front_faceType(paramNode);
  }
  
  public front_faceType getfront_face() throws Exception {
    return getfront_faceAt(0);
  }
  
  public void removefront_faceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face", paramInt);
  }
  
  public void removefront_face() {
    removefront_faceAt(0);
  }
  
  public Node addfront_face(front_faceType paramfront_faceType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "front_face", paramfront_faceType);
  }
  
  public void insertfront_faceAt(front_faceType paramfront_faceType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "front_face", paramInt, paramfront_faceType);
  }
  
  public void replacefront_faceAt(front_faceType paramfront_faceType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "front_face", paramInt, paramfront_faceType);
  }
  
  public static int getlight_model_color_controlMinCount() {
    return 1;
  }
  
  public static int getlight_model_color_controlMaxCount() {
    return 1;
  }
  
  public int getlight_model_color_controlCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control");
  }
  
  public boolean haslight_model_color_control() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control");
  }
  
  public light_model_color_controlType newlight_model_color_control() {
    return new light_model_color_controlType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control"));
  }
  
  public light_model_color_controlType getlight_model_color_controlAt(int paramInt) throws Exception {
    return new light_model_color_controlType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control", paramInt));
  }
  
  public Node getStartinglight_model_color_controlCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control");
  }
  
  public Node getAdvancedlight_model_color_controlCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control", paramNode);
  }
  
  public light_model_color_controlType getlight_model_color_controlValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_model_color_controlType(paramNode);
  }
  
  public light_model_color_controlType getlight_model_color_control() throws Exception {
    return getlight_model_color_controlAt(0);
  }
  
  public void removelight_model_color_controlAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control", paramInt);
  }
  
  public void removelight_model_color_control() {
    removelight_model_color_controlAt(0);
  }
  
  public Node addlight_model_color_control(light_model_color_controlType paramlight_model_color_controlType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control", paramlight_model_color_controlType);
  }
  
  public void insertlight_model_color_controlAt(light_model_color_controlType paramlight_model_color_controlType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control", paramInt, paramlight_model_color_controlType);
  }
  
  public void replacelight_model_color_controlAt(light_model_color_controlType paramlight_model_color_controlType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_color_control", paramInt, paramlight_model_color_controlType);
  }
  
  public static int getlogic_opMinCount() {
    return 1;
  }
  
  public static int getlogic_opMaxCount() {
    return 1;
  }
  
  public int getlogic_opCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op");
  }
  
  public boolean haslogic_op() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op");
  }
  
  public logic_opType newlogic_op() {
    return new logic_opType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "logic_op"));
  }
  
  public logic_opType getlogic_opAt(int paramInt) throws Exception {
    return new logic_opType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramInt));
  }
  
  public Node getStartinglogic_opCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op");
  }
  
  public Node getAdvancedlogic_opCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramNode);
  }
  
  public logic_opType getlogic_opValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new logic_opType(paramNode);
  }
  
  public logic_opType getlogic_op() throws Exception {
    return getlogic_opAt(0);
  }
  
  public void removelogic_opAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramInt);
  }
  
  public void removelogic_op() {
    removelogic_opAt(0);
  }
  
  public Node addlogic_op(logic_opType paramlogic_opType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramlogic_opType);
  }
  
  public void insertlogic_opAt(logic_opType paramlogic_opType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramInt, paramlogic_opType);
  }
  
  public void replacelogic_opAt(logic_opType paramlogic_opType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramInt, paramlogic_opType);
  }
  
  public static int getpolygon_modeMinCount() {
    return 1;
  }
  
  public static int getpolygon_modeMaxCount() {
    return 1;
  }
  
  public int getpolygon_modeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_mode");
  }
  
  public boolean haspolygon_mode() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_mode");
  }
  
  public polygon_modeType newpolygon_mode() {
    return new polygon_modeType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polygon_mode"));
  }
  
  public polygon_modeType getpolygon_modeAt(int paramInt) throws Exception {
    return new polygon_modeType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_mode", paramInt));
  }
  
  public Node getStartingpolygon_modeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_mode");
  }
  
  public Node getAdvancedpolygon_modeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_mode", paramNode);
  }
  
  public polygon_modeType getpolygon_modeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polygon_modeType(paramNode);
  }
  
  public polygon_modeType getpolygon_mode() throws Exception {
    return getpolygon_modeAt(0);
  }
  
  public void removepolygon_modeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_mode", paramInt);
  }
  
  public void removepolygon_mode() {
    removepolygon_modeAt(0);
  }
  
  public Node addpolygon_mode(polygon_modeType parampolygon_modeType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polygon_mode", parampolygon_modeType);
  }
  
  public void insertpolygon_modeAt(polygon_modeType parampolygon_modeType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_mode", paramInt, parampolygon_modeType);
  }
  
  public void replacepolygon_modeAt(polygon_modeType parampolygon_modeType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_mode", paramInt, parampolygon_modeType);
  }
  
  public static int getshade_modelMinCount() {
    return 1;
  }
  
  public static int getshade_modelMaxCount() {
    return 1;
  }
  
  public int getshade_modelCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model");
  }
  
  public boolean hasshade_model() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model");
  }
  
  public shade_modelType newshade_model() {
    return new shade_modelType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "shade_model"));
  }
  
  public shade_modelType getshade_modelAt(int paramInt) throws Exception {
    return new shade_modelType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramInt));
  }
  
  public Node getStartingshade_modelCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model");
  }
  
  public Node getAdvancedshade_modelCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramNode);
  }
  
  public shade_modelType getshade_modelValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new shade_modelType(paramNode);
  }
  
  public shade_modelType getshade_model() throws Exception {
    return getshade_modelAt(0);
  }
  
  public void removeshade_modelAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramInt);
  }
  
  public void removeshade_model() {
    removeshade_modelAt(0);
  }
  
  public Node addshade_model(shade_modelType paramshade_modelType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramshade_modelType);
  }
  
  public void insertshade_modelAt(shade_modelType paramshade_modelType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramInt, paramshade_modelType);
  }
  
  public void replaceshade_modelAt(shade_modelType paramshade_modelType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramInt, paramshade_modelType);
  }
  
  public static int getstencil_funcMinCount() {
    return 1;
  }
  
  public static int getstencil_funcMaxCount() {
    return 1;
  }
  
  public int getstencil_funcCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func");
  }
  
  public boolean hasstencil_func() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func");
  }
  
  public stencil_funcType newstencil_func() {
    return new stencil_funcType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_func"));
  }
  
  public stencil_funcType getstencil_funcAt(int paramInt) throws Exception {
    return new stencil_funcType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramInt));
  }
  
  public Node getStartingstencil_funcCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func");
  }
  
  public Node getAdvancedstencil_funcCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramNode);
  }
  
  public stencil_funcType getstencil_funcValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_funcType(paramNode);
  }
  
  public stencil_funcType getstencil_func() throws Exception {
    return getstencil_funcAt(0);
  }
  
  public void removestencil_funcAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramInt);
  }
  
  public void removestencil_func() {
    removestencil_funcAt(0);
  }
  
  public Node addstencil_func(stencil_funcType paramstencil_funcType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramstencil_funcType);
  }
  
  public void insertstencil_funcAt(stencil_funcType paramstencil_funcType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramInt, paramstencil_funcType);
  }
  
  public void replacestencil_funcAt(stencil_funcType paramstencil_funcType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramInt, paramstencil_funcType);
  }
  
  public static int getstencil_opMinCount() {
    return 1;
  }
  
  public static int getstencil_opMaxCount() {
    return 1;
  }
  
  public int getstencil_opCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op");
  }
  
  public boolean hasstencil_op() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op");
  }
  
  public stencil_opType newstencil_op() {
    return new stencil_opType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_op"));
  }
  
  public stencil_opType getstencil_opAt(int paramInt) throws Exception {
    return new stencil_opType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramInt));
  }
  
  public Node getStartingstencil_opCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op");
  }
  
  public Node getAdvancedstencil_opCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramNode);
  }
  
  public stencil_opType getstencil_opValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_opType(paramNode);
  }
  
  public stencil_opType getstencil_op() throws Exception {
    return getstencil_opAt(0);
  }
  
  public void removestencil_opAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramInt);
  }
  
  public void removestencil_op() {
    removestencil_opAt(0);
  }
  
  public Node addstencil_op(stencil_opType paramstencil_opType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramstencil_opType);
  }
  
  public void insertstencil_opAt(stencil_opType paramstencil_opType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramInt, paramstencil_opType);
  }
  
  public void replacestencil_opAt(stencil_opType paramstencil_opType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramInt, paramstencil_opType);
  }
  
  public static int getstencil_func_separateMinCount() {
    return 1;
  }
  
  public static int getstencil_func_separateMaxCount() {
    return 1;
  }
  
  public int getstencil_func_separateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate");
  }
  
  public boolean hasstencil_func_separate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate");
  }
  
  public stencil_func_separateType newstencil_func_separate() {
    return new stencil_func_separateType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate"));
  }
  
  public stencil_func_separateType getstencil_func_separateAt(int paramInt) throws Exception {
    return new stencil_func_separateType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate", paramInt));
  }
  
  public Node getStartingstencil_func_separateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate");
  }
  
  public Node getAdvancedstencil_func_separateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate", paramNode);
  }
  
  public stencil_func_separateType getstencil_func_separateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_func_separateType(paramNode);
  }
  
  public stencil_func_separateType getstencil_func_separate() throws Exception {
    return getstencil_func_separateAt(0);
  }
  
  public void removestencil_func_separateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate", paramInt);
  }
  
  public void removestencil_func_separate() {
    removestencil_func_separateAt(0);
  }
  
  public Node addstencil_func_separate(stencil_func_separateType paramstencil_func_separateType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate", paramstencil_func_separateType);
  }
  
  public void insertstencil_func_separateAt(stencil_func_separateType paramstencil_func_separateType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate", paramInt, paramstencil_func_separateType);
  }
  
  public void replacestencil_func_separateAt(stencil_func_separateType paramstencil_func_separateType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_func_separate", paramInt, paramstencil_func_separateType);
  }
  
  public static int getstencil_op_separateMinCount() {
    return 1;
  }
  
  public static int getstencil_op_separateMaxCount() {
    return 1;
  }
  
  public int getstencil_op_separateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate");
  }
  
  public boolean hasstencil_op_separate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate");
  }
  
  public stencil_op_separateType newstencil_op_separate() {
    return new stencil_op_separateType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate"));
  }
  
  public stencil_op_separateType getstencil_op_separateAt(int paramInt) throws Exception {
    return new stencil_op_separateType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate", paramInt));
  }
  
  public Node getStartingstencil_op_separateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate");
  }
  
  public Node getAdvancedstencil_op_separateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate", paramNode);
  }
  
  public stencil_op_separateType getstencil_op_separateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_op_separateType(paramNode);
  }
  
  public stencil_op_separateType getstencil_op_separate() throws Exception {
    return getstencil_op_separateAt(0);
  }
  
  public void removestencil_op_separateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate", paramInt);
  }
  
  public void removestencil_op_separate() {
    removestencil_op_separateAt(0);
  }
  
  public Node addstencil_op_separate(stencil_op_separateType paramstencil_op_separateType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate", paramstencil_op_separateType);
  }
  
  public void insertstencil_op_separateAt(stencil_op_separateType paramstencil_op_separateType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate", paramInt, paramstencil_op_separateType);
  }
  
  public void replacestencil_op_separateAt(stencil_op_separateType paramstencil_op_separateType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_op_separate", paramInt, paramstencil_op_separateType);
  }
  
  public static int getstencil_mask_separateMinCount() {
    return 1;
  }
  
  public static int getstencil_mask_separateMaxCount() {
    return 1;
  }
  
  public int getstencil_mask_separateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate");
  }
  
  public boolean hasstencil_mask_separate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate");
  }
  
  public stencil_mask_separateType newstencil_mask_separate() {
    return new stencil_mask_separateType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate"));
  }
  
  public stencil_mask_separateType getstencil_mask_separateAt(int paramInt) throws Exception {
    return new stencil_mask_separateType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate", paramInt));
  }
  
  public Node getStartingstencil_mask_separateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate");
  }
  
  public Node getAdvancedstencil_mask_separateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate", paramNode);
  }
  
  public stencil_mask_separateType getstencil_mask_separateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_mask_separateType(paramNode);
  }
  
  public stencil_mask_separateType getstencil_mask_separate() throws Exception {
    return getstencil_mask_separateAt(0);
  }
  
  public void removestencil_mask_separateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate", paramInt);
  }
  
  public void removestencil_mask_separate() {
    removestencil_mask_separateAt(0);
  }
  
  public Node addstencil_mask_separate(stencil_mask_separateType paramstencil_mask_separateType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate", paramstencil_mask_separateType);
  }
  
  public void insertstencil_mask_separateAt(stencil_mask_separateType paramstencil_mask_separateType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate", paramInt, paramstencil_mask_separateType);
  }
  
  public void replacestencil_mask_separateAt(stencil_mask_separateType paramstencil_mask_separateType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask_separate", paramInt, paramstencil_mask_separateType);
  }
  
  public static int getlight_enableMinCount() {
    return 1;
  }
  
  public static int getlight_enableMaxCount() {
    return 1;
  }
  
  public int getlight_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable");
  }
  
  public boolean haslight_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable");
  }
  
  public light_enableType newlight_enable() {
    return new light_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_enable"));
  }
  
  public light_enableType getlight_enableAt(int paramInt) throws Exception {
    return new light_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramInt));
  }
  
  public Node getStartinglight_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable");
  }
  
  public Node getAdvancedlight_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramNode);
  }
  
  public light_enableType getlight_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_enableType(paramNode);
  }
  
  public light_enableType getlight_enable() throws Exception {
    return getlight_enableAt(0);
  }
  
  public void removelight_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramInt);
  }
  
  public void removelight_enable() {
    removelight_enableAt(0);
  }
  
  public Node addlight_enable(light_enableType paramlight_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramlight_enableType);
  }
  
  public void insertlight_enableAt(light_enableType paramlight_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramInt, paramlight_enableType);
  }
  
  public void replacelight_enableAt(light_enableType paramlight_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramInt, paramlight_enableType);
  }
  
  public static int getlight_ambientMinCount() {
    return 1;
  }
  
  public static int getlight_ambientMaxCount() {
    return 1;
  }
  
  public int getlight_ambientCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient");
  }
  
  public boolean haslight_ambient() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient");
  }
  
  public light_ambientType newlight_ambient() {
    return new light_ambientType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_ambient"));
  }
  
  public light_ambientType getlight_ambientAt(int paramInt) throws Exception {
    return new light_ambientType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramInt));
  }
  
  public Node getStartinglight_ambientCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient");
  }
  
  public Node getAdvancedlight_ambientCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramNode);
  }
  
  public light_ambientType getlight_ambientValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_ambientType(paramNode);
  }
  
  public light_ambientType getlight_ambient() throws Exception {
    return getlight_ambientAt(0);
  }
  
  public void removelight_ambientAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramInt);
  }
  
  public void removelight_ambient() {
    removelight_ambientAt(0);
  }
  
  public Node addlight_ambient(light_ambientType paramlight_ambientType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramlight_ambientType);
  }
  
  public void insertlight_ambientAt(light_ambientType paramlight_ambientType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramInt, paramlight_ambientType);
  }
  
  public void replacelight_ambientAt(light_ambientType paramlight_ambientType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramInt, paramlight_ambientType);
  }
  
  public static int getlight_diffuseMinCount() {
    return 1;
  }
  
  public static int getlight_diffuseMaxCount() {
    return 1;
  }
  
  public int getlight_diffuseCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse");
  }
  
  public boolean haslight_diffuse() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse");
  }
  
  public light_diffuseType newlight_diffuse() {
    return new light_diffuseType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_diffuse"));
  }
  
  public light_diffuseType getlight_diffuseAt(int paramInt) throws Exception {
    return new light_diffuseType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramInt));
  }
  
  public Node getStartinglight_diffuseCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse");
  }
  
  public Node getAdvancedlight_diffuseCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramNode);
  }
  
  public light_diffuseType getlight_diffuseValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_diffuseType(paramNode);
  }
  
  public light_diffuseType getlight_diffuse() throws Exception {
    return getlight_diffuseAt(0);
  }
  
  public void removelight_diffuseAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramInt);
  }
  
  public void removelight_diffuse() {
    removelight_diffuseAt(0);
  }
  
  public Node addlight_diffuse(light_diffuseType paramlight_diffuseType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramlight_diffuseType);
  }
  
  public void insertlight_diffuseAt(light_diffuseType paramlight_diffuseType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramInt, paramlight_diffuseType);
  }
  
  public void replacelight_diffuseAt(light_diffuseType paramlight_diffuseType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramInt, paramlight_diffuseType);
  }
  
  public static int getlight_specularMinCount() {
    return 1;
  }
  
  public static int getlight_specularMaxCount() {
    return 1;
  }
  
  public int getlight_specularCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular");
  }
  
  public boolean haslight_specular() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular");
  }
  
  public light_specularType newlight_specular() {
    return new light_specularType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_specular"));
  }
  
  public light_specularType getlight_specularAt(int paramInt) throws Exception {
    return new light_specularType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramInt));
  }
  
  public Node getStartinglight_specularCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular");
  }
  
  public Node getAdvancedlight_specularCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramNode);
  }
  
  public light_specularType getlight_specularValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_specularType(paramNode);
  }
  
  public light_specularType getlight_specular() throws Exception {
    return getlight_specularAt(0);
  }
  
  public void removelight_specularAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramInt);
  }
  
  public void removelight_specular() {
    removelight_specularAt(0);
  }
  
  public Node addlight_specular(light_specularType paramlight_specularType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramlight_specularType);
  }
  
  public void insertlight_specularAt(light_specularType paramlight_specularType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramInt, paramlight_specularType);
  }
  
  public void replacelight_specularAt(light_specularType paramlight_specularType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramInt, paramlight_specularType);
  }
  
  public static int getlight_positionMinCount() {
    return 1;
  }
  
  public static int getlight_positionMaxCount() {
    return 1;
  }
  
  public int getlight_positionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position");
  }
  
  public boolean haslight_position() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position");
  }
  
  public light_positionType newlight_position() {
    return new light_positionType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_position"));
  }
  
  public light_positionType getlight_positionAt(int paramInt) throws Exception {
    return new light_positionType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position", paramInt));
  }
  
  public Node getStartinglight_positionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position");
  }
  
  public Node getAdvancedlight_positionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position", paramNode);
  }
  
  public light_positionType getlight_positionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_positionType(paramNode);
  }
  
  public light_positionType getlight_position() throws Exception {
    return getlight_positionAt(0);
  }
  
  public void removelight_positionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position", paramInt);
  }
  
  public void removelight_position() {
    removelight_positionAt(0);
  }
  
  public Node addlight_position(light_positionType paramlight_positionType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_position", paramlight_positionType);
  }
  
  public void insertlight_positionAt(light_positionType paramlight_positionType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_position", paramInt, paramlight_positionType);
  }
  
  public void replacelight_positionAt(light_positionType paramlight_positionType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_position", paramInt, paramlight_positionType);
  }
  
  public static int getlight_constant_attenuationMinCount() {
    return 1;
  }
  
  public static int getlight_constant_attenuationMaxCount() {
    return 1;
  }
  
  public int getlight_constant_attenuationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation");
  }
  
  public boolean haslight_constant_attenuation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation");
  }
  
  public light_constant_attenuationType newlight_constant_attenuation() {
    return new light_constant_attenuationType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation"));
  }
  
  public light_constant_attenuationType getlight_constant_attenuationAt(int paramInt) throws Exception {
    return new light_constant_attenuationType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramInt));
  }
  
  public Node getStartinglight_constant_attenuationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation");
  }
  
  public Node getAdvancedlight_constant_attenuationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramNode);
  }
  
  public light_constant_attenuationType getlight_constant_attenuationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_constant_attenuationType(paramNode);
  }
  
  public light_constant_attenuationType getlight_constant_attenuation() throws Exception {
    return getlight_constant_attenuationAt(0);
  }
  
  public void removelight_constant_attenuationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramInt);
  }
  
  public void removelight_constant_attenuation() {
    removelight_constant_attenuationAt(0);
  }
  
  public Node addlight_constant_attenuation(light_constant_attenuationType paramlight_constant_attenuationType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramlight_constant_attenuationType);
  }
  
  public void insertlight_constant_attenuationAt(light_constant_attenuationType paramlight_constant_attenuationType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramInt, paramlight_constant_attenuationType);
  }
  
  public void replacelight_constant_attenuationAt(light_constant_attenuationType paramlight_constant_attenuationType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramInt, paramlight_constant_attenuationType);
  }
  
  public static int getlight_linear_attenuationMinCount() {
    return 1;
  }
  
  public static int getlight_linear_attenuationMaxCount() {
    return 1;
  }
  
  public int getlight_linear_attenuationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation");
  }
  
  public boolean haslight_linear_attenuation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation");
  }
  
  public light_linear_attenuationType newlight_linear_attenuation() {
    return new light_linear_attenuationType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation"));
  }
  
  public light_linear_attenuationType getlight_linear_attenuationAt(int paramInt) throws Exception {
    return new light_linear_attenuationType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation", paramInt));
  }
  
  public Node getStartinglight_linear_attenuationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation");
  }
  
  public Node getAdvancedlight_linear_attenuationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation", paramNode);
  }
  
  public light_linear_attenuationType getlight_linear_attenuationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_linear_attenuationType(paramNode);
  }
  
  public light_linear_attenuationType getlight_linear_attenuation() throws Exception {
    return getlight_linear_attenuationAt(0);
  }
  
  public void removelight_linear_attenuationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation", paramInt);
  }
  
  public void removelight_linear_attenuation() {
    removelight_linear_attenuationAt(0);
  }
  
  public Node addlight_linear_attenuation(light_linear_attenuationType paramlight_linear_attenuationType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation", paramlight_linear_attenuationType);
  }
  
  public void insertlight_linear_attenuationAt(light_linear_attenuationType paramlight_linear_attenuationType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation", paramInt, paramlight_linear_attenuationType);
  }
  
  public void replacelight_linear_attenuationAt(light_linear_attenuationType paramlight_linear_attenuationType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenuation", paramInt, paramlight_linear_attenuationType);
  }
  
  public static int getlight_quadratic_attenuationMinCount() {
    return 1;
  }
  
  public static int getlight_quadratic_attenuationMaxCount() {
    return 1;
  }
  
  public int getlight_quadratic_attenuationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation");
  }
  
  public boolean haslight_quadratic_attenuation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation");
  }
  
  public light_quadratic_attenuationType newlight_quadratic_attenuation() {
    return new light_quadratic_attenuationType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation"));
  }
  
  public light_quadratic_attenuationType getlight_quadratic_attenuationAt(int paramInt) throws Exception {
    return new light_quadratic_attenuationType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramInt));
  }
  
  public Node getStartinglight_quadratic_attenuationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation");
  }
  
  public Node getAdvancedlight_quadratic_attenuationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramNode);
  }
  
  public light_quadratic_attenuationType getlight_quadratic_attenuationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_quadratic_attenuationType(paramNode);
  }
  
  public light_quadratic_attenuationType getlight_quadratic_attenuation() throws Exception {
    return getlight_quadratic_attenuationAt(0);
  }
  
  public void removelight_quadratic_attenuationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramInt);
  }
  
  public void removelight_quadratic_attenuation() {
    removelight_quadratic_attenuationAt(0);
  }
  
  public Node addlight_quadratic_attenuation(light_quadratic_attenuationType paramlight_quadratic_attenuationType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramlight_quadratic_attenuationType);
  }
  
  public void insertlight_quadratic_attenuationAt(light_quadratic_attenuationType paramlight_quadratic_attenuationType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramInt, paramlight_quadratic_attenuationType);
  }
  
  public void replacelight_quadratic_attenuationAt(light_quadratic_attenuationType paramlight_quadratic_attenuationType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramInt, paramlight_quadratic_attenuationType);
  }
  
  public static int getlight_spot_cutoffMinCount() {
    return 1;
  }
  
  public static int getlight_spot_cutoffMaxCount() {
    return 1;
  }
  
  public int getlight_spot_cutoffCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff");
  }
  
  public boolean haslight_spot_cutoff() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff");
  }
  
  public light_spot_cutoffType newlight_spot_cutoff() {
    return new light_spot_cutoffType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff"));
  }
  
  public light_spot_cutoffType getlight_spot_cutoffAt(int paramInt) throws Exception {
    return new light_spot_cutoffType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramInt));
  }
  
  public Node getStartinglight_spot_cutoffCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff");
  }
  
  public Node getAdvancedlight_spot_cutoffCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramNode);
  }
  
  public light_spot_cutoffType getlight_spot_cutoffValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_spot_cutoffType(paramNode);
  }
  
  public light_spot_cutoffType getlight_spot_cutoff() throws Exception {
    return getlight_spot_cutoffAt(0);
  }
  
  public void removelight_spot_cutoffAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramInt);
  }
  
  public void removelight_spot_cutoff() {
    removelight_spot_cutoffAt(0);
  }
  
  public Node addlight_spot_cutoff(light_spot_cutoffType paramlight_spot_cutoffType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramlight_spot_cutoffType);
  }
  
  public void insertlight_spot_cutoffAt(light_spot_cutoffType paramlight_spot_cutoffType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramInt, paramlight_spot_cutoffType);
  }
  
  public void replacelight_spot_cutoffAt(light_spot_cutoffType paramlight_spot_cutoffType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramInt, paramlight_spot_cutoffType);
  }
  
  public static int getlight_spot_directionMinCount() {
    return 1;
  }
  
  public static int getlight_spot_directionMaxCount() {
    return 1;
  }
  
  public int getlight_spot_directionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction");
  }
  
  public boolean haslight_spot_direction() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction");
  }
  
  public light_spot_directionType newlight_spot_direction() {
    return new light_spot_directionType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction"));
  }
  
  public light_spot_directionType getlight_spot_directionAt(int paramInt) throws Exception {
    return new light_spot_directionType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramInt));
  }
  
  public Node getStartinglight_spot_directionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction");
  }
  
  public Node getAdvancedlight_spot_directionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramNode);
  }
  
  public light_spot_directionType getlight_spot_directionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_spot_directionType(paramNode);
  }
  
  public light_spot_directionType getlight_spot_direction() throws Exception {
    return getlight_spot_directionAt(0);
  }
  
  public void removelight_spot_directionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramInt);
  }
  
  public void removelight_spot_direction() {
    removelight_spot_directionAt(0);
  }
  
  public Node addlight_spot_direction(light_spot_directionType paramlight_spot_directionType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramlight_spot_directionType);
  }
  
  public void insertlight_spot_directionAt(light_spot_directionType paramlight_spot_directionType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramInt, paramlight_spot_directionType);
  }
  
  public void replacelight_spot_directionAt(light_spot_directionType paramlight_spot_directionType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramInt, paramlight_spot_directionType);
  }
  
  public static int getlight_spot_exponentMinCount() {
    return 1;
  }
  
  public static int getlight_spot_exponentMaxCount() {
    return 1;
  }
  
  public int getlight_spot_exponentCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent");
  }
  
  public boolean haslight_spot_exponent() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent");
  }
  
  public light_spot_exponentType newlight_spot_exponent() {
    return new light_spot_exponentType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent"));
  }
  
  public light_spot_exponentType getlight_spot_exponentAt(int paramInt) throws Exception {
    return new light_spot_exponentType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramInt));
  }
  
  public Node getStartinglight_spot_exponentCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent");
  }
  
  public Node getAdvancedlight_spot_exponentCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramNode);
  }
  
  public light_spot_exponentType getlight_spot_exponentValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_spot_exponentType(paramNode);
  }
  
  public light_spot_exponentType getlight_spot_exponent() throws Exception {
    return getlight_spot_exponentAt(0);
  }
  
  public void removelight_spot_exponentAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramInt);
  }
  
  public void removelight_spot_exponent() {
    removelight_spot_exponentAt(0);
  }
  
  public Node addlight_spot_exponent(light_spot_exponentType paramlight_spot_exponentType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramlight_spot_exponentType);
  }
  
  public void insertlight_spot_exponentAt(light_spot_exponentType paramlight_spot_exponentType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramInt, paramlight_spot_exponentType);
  }
  
  public void replacelight_spot_exponentAt(light_spot_exponentType paramlight_spot_exponentType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramInt, paramlight_spot_exponentType);
  }
  
  public static int gettexture1DMinCount() {
    return 1;
  }
  
  public static int gettexture1DMaxCount() {
    return 1;
  }
  
  public int gettexture1DCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D");
  }
  
  public boolean hastexture1D() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D");
  }
  
  public texture1DType newtexture1D() {
    return new texture1DType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture1D"));
  }
  
  public texture1DType gettexture1DAt(int paramInt) throws Exception {
    return new texture1DType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D", paramInt));
  }
  
  public Node getStartingtexture1DCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D");
  }
  
  public Node getAdvancedtexture1DCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D", paramNode);
  }
  
  public texture1DType gettexture1DValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texture1DType(paramNode);
  }
  
  public texture1DType gettexture1D() throws Exception {
    return gettexture1DAt(0);
  }
  
  public void removetexture1DAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D", paramInt);
  }
  
  public void removetexture1D() {
    removetexture1DAt(0);
  }
  
  public Node addtexture1D(texture1DType paramtexture1DType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture1D", paramtexture1DType);
  }
  
  public void inserttexture1DAt(texture1DType paramtexture1DType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture1D", paramInt, paramtexture1DType);
  }
  
  public void replacetexture1DAt(texture1DType paramtexture1DType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture1D", paramInt, paramtexture1DType);
  }
  
  public static int gettexture2DMinCount() {
    return 1;
  }
  
  public static int gettexture2DMaxCount() {
    return 1;
  }
  
  public int gettexture2DCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D");
  }
  
  public boolean hastexture2D() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D");
  }
  
  public texture2DType newtexture2D() {
    return new texture2DType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture2D"));
  }
  
  public texture2DType gettexture2DAt(int paramInt) throws Exception {
    return new texture2DType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D", paramInt));
  }
  
  public Node getStartingtexture2DCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D");
  }
  
  public Node getAdvancedtexture2DCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D", paramNode);
  }
  
  public texture2DType gettexture2DValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texture2DType(paramNode);
  }
  
  public texture2DType gettexture2D() throws Exception {
    return gettexture2DAt(0);
  }
  
  public void removetexture2DAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D", paramInt);
  }
  
  public void removetexture2D() {
    removetexture2DAt(0);
  }
  
  public Node addtexture2D(texture2DType paramtexture2DType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture2D", paramtexture2DType);
  }
  
  public void inserttexture2DAt(texture2DType paramtexture2DType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture2D", paramInt, paramtexture2DType);
  }
  
  public void replacetexture2DAt(texture2DType paramtexture2DType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture2D", paramInt, paramtexture2DType);
  }
  
  public static int gettexture3DMinCount() {
    return 1;
  }
  
  public static int gettexture3DMaxCount() {
    return 1;
  }
  
  public int gettexture3DCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D");
  }
  
  public boolean hastexture3D() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D");
  }
  
  public texture3DType newtexture3D() {
    return new texture3DType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture3D"));
  }
  
  public texture3DType gettexture3DAt(int paramInt) throws Exception {
    return new texture3DType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D", paramInt));
  }
  
  public Node getStartingtexture3DCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D");
  }
  
  public Node getAdvancedtexture3DCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D", paramNode);
  }
  
  public texture3DType gettexture3DValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texture3DType(paramNode);
  }
  
  public texture3DType gettexture3D() throws Exception {
    return gettexture3DAt(0);
  }
  
  public void removetexture3DAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D", paramInt);
  }
  
  public void removetexture3D() {
    removetexture3DAt(0);
  }
  
  public Node addtexture3D(texture3DType paramtexture3DType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture3D", paramtexture3DType);
  }
  
  public void inserttexture3DAt(texture3DType paramtexture3DType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture3D", paramInt, paramtexture3DType);
  }
  
  public void replacetexture3DAt(texture3DType paramtexture3DType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture3D", paramInt, paramtexture3DType);
  }
  
  public static int gettextureCUBEMinCount() {
    return 1;
  }
  
  public static int gettextureCUBEMaxCount() {
    return 1;
  }
  
  public int gettextureCUBECount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE");
  }
  
  public boolean hastextureCUBE() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE");
  }
  
  public textureCUBEType newtextureCUBE() {
    return new textureCUBEType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "textureCUBE"));
  }
  
  public textureCUBEType gettextureCUBEAt(int paramInt) throws Exception {
    return new textureCUBEType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE", paramInt));
  }
  
  public Node getStartingtextureCUBECursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE");
  }
  
  public Node getAdvancedtextureCUBECursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE", paramNode);
  }
  
  public textureCUBEType gettextureCUBEValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new textureCUBEType(paramNode);
  }
  
  public textureCUBEType gettextureCUBE() throws Exception {
    return gettextureCUBEAt(0);
  }
  
  public void removetextureCUBEAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE", paramInt);
  }
  
  public void removetextureCUBE() {
    removetextureCUBEAt(0);
  }
  
  public Node addtextureCUBE(textureCUBEType paramtextureCUBEType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "textureCUBE", paramtextureCUBEType);
  }
  
  public void inserttextureCUBEAt(textureCUBEType paramtextureCUBEType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureCUBE", paramInt, paramtextureCUBEType);
  }
  
  public void replacetextureCUBEAt(textureCUBEType paramtextureCUBEType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureCUBE", paramInt, paramtextureCUBEType);
  }
  
  public static int gettextureRECTMinCount() {
    return 1;
  }
  
  public static int gettextureRECTMaxCount() {
    return 1;
  }
  
  public int gettextureRECTCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT");
  }
  
  public boolean hastextureRECT() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT");
  }
  
  public textureRECTType newtextureRECT() {
    return new textureRECTType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "textureRECT"));
  }
  
  public textureRECTType gettextureRECTAt(int paramInt) throws Exception {
    return new textureRECTType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT", paramInt));
  }
  
  public Node getStartingtextureRECTCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT");
  }
  
  public Node getAdvancedtextureRECTCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT", paramNode);
  }
  
  public textureRECTType gettextureRECTValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new textureRECTType(paramNode);
  }
  
  public textureRECTType gettextureRECT() throws Exception {
    return gettextureRECTAt(0);
  }
  
  public void removetextureRECTAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT", paramInt);
  }
  
  public void removetextureRECT() {
    removetextureRECTAt(0);
  }
  
  public Node addtextureRECT(textureRECTType paramtextureRECTType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "textureRECT", paramtextureRECTType);
  }
  
  public void inserttextureRECTAt(textureRECTType paramtextureRECTType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureRECT", paramInt, paramtextureRECTType);
  }
  
  public void replacetextureRECTAt(textureRECTType paramtextureRECTType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureRECT", paramInt, paramtextureRECTType);
  }
  
  public static int gettextureDEPTHMinCount() {
    return 1;
  }
  
  public static int gettextureDEPTHMaxCount() {
    return 1;
  }
  
  public int gettextureDEPTHCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH");
  }
  
  public boolean hastextureDEPTH() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH");
  }
  
  public textureDEPTHType newtextureDEPTH() {
    return new textureDEPTHType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH"));
  }
  
  public textureDEPTHType gettextureDEPTHAt(int paramInt) throws Exception {
    return new textureDEPTHType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH", paramInt));
  }
  
  public Node getStartingtextureDEPTHCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH");
  }
  
  public Node getAdvancedtextureDEPTHCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH", paramNode);
  }
  
  public textureDEPTHType gettextureDEPTHValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new textureDEPTHType(paramNode);
  }
  
  public textureDEPTHType gettextureDEPTH() throws Exception {
    return gettextureDEPTHAt(0);
  }
  
  public void removetextureDEPTHAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH", paramInt);
  }
  
  public void removetextureDEPTH() {
    removetextureDEPTHAt(0);
  }
  
  public Node addtextureDEPTH(textureDEPTHType paramtextureDEPTHType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH", paramtextureDEPTHType);
  }
  
  public void inserttextureDEPTHAt(textureDEPTHType paramtextureDEPTHType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH", paramInt, paramtextureDEPTHType);
  }
  
  public void replacetextureDEPTHAt(textureDEPTHType paramtextureDEPTHType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH", paramInt, paramtextureDEPTHType);
  }
  
  public static int gettexture1D_enableMinCount() {
    return 1;
  }
  
  public static int gettexture1D_enableMaxCount() {
    return 1;
  }
  
  public int gettexture1D_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable");
  }
  
  public boolean hastexture1D_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable");
  }
  
  public texture1D_enableType newtexture1D_enable() {
    return new texture1D_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable"));
  }
  
  public texture1D_enableType gettexture1D_enableAt(int paramInt) throws Exception {
    return new texture1D_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable", paramInt));
  }
  
  public Node getStartingtexture1D_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable");
  }
  
  public Node getAdvancedtexture1D_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable", paramNode);
  }
  
  public texture1D_enableType gettexture1D_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texture1D_enableType(paramNode);
  }
  
  public texture1D_enableType gettexture1D_enable() throws Exception {
    return gettexture1D_enableAt(0);
  }
  
  public void removetexture1D_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable", paramInt);
  }
  
  public void removetexture1D_enable() {
    removetexture1D_enableAt(0);
  }
  
  public Node addtexture1D_enable(texture1D_enableType paramtexture1D_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable", paramtexture1D_enableType);
  }
  
  public void inserttexture1D_enableAt(texture1D_enableType paramtexture1D_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable", paramInt, paramtexture1D_enableType);
  }
  
  public void replacetexture1D_enableAt(texture1D_enableType paramtexture1D_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture1D_enable", paramInt, paramtexture1D_enableType);
  }
  
  public static int gettexture2D_enableMinCount() {
    return 1;
  }
  
  public static int gettexture2D_enableMaxCount() {
    return 1;
  }
  
  public int gettexture2D_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable");
  }
  
  public boolean hastexture2D_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable");
  }
  
  public texture2D_enableType newtexture2D_enable() {
    return new texture2D_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable"));
  }
  
  public texture2D_enableType gettexture2D_enableAt(int paramInt) throws Exception {
    return new texture2D_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable", paramInt));
  }
  
  public Node getStartingtexture2D_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable");
  }
  
  public Node getAdvancedtexture2D_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable", paramNode);
  }
  
  public texture2D_enableType gettexture2D_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texture2D_enableType(paramNode);
  }
  
  public texture2D_enableType gettexture2D_enable() throws Exception {
    return gettexture2D_enableAt(0);
  }
  
  public void removetexture2D_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable", paramInt);
  }
  
  public void removetexture2D_enable() {
    removetexture2D_enableAt(0);
  }
  
  public Node addtexture2D_enable(texture2D_enableType paramtexture2D_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable", paramtexture2D_enableType);
  }
  
  public void inserttexture2D_enableAt(texture2D_enableType paramtexture2D_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable", paramInt, paramtexture2D_enableType);
  }
  
  public void replacetexture2D_enableAt(texture2D_enableType paramtexture2D_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture2D_enable", paramInt, paramtexture2D_enableType);
  }
  
  public static int gettexture3D_enableMinCount() {
    return 1;
  }
  
  public static int gettexture3D_enableMaxCount() {
    return 1;
  }
  
  public int gettexture3D_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable");
  }
  
  public boolean hastexture3D_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable");
  }
  
  public texture3D_enableType newtexture3D_enable() {
    return new texture3D_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable"));
  }
  
  public texture3D_enableType gettexture3D_enableAt(int paramInt) throws Exception {
    return new texture3D_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable", paramInt));
  }
  
  public Node getStartingtexture3D_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable");
  }
  
  public Node getAdvancedtexture3D_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable", paramNode);
  }
  
  public texture3D_enableType gettexture3D_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texture3D_enableType(paramNode);
  }
  
  public texture3D_enableType gettexture3D_enable() throws Exception {
    return gettexture3D_enableAt(0);
  }
  
  public void removetexture3D_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable", paramInt);
  }
  
  public void removetexture3D_enable() {
    removetexture3D_enableAt(0);
  }
  
  public Node addtexture3D_enable(texture3D_enableType paramtexture3D_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable", paramtexture3D_enableType);
  }
  
  public void inserttexture3D_enableAt(texture3D_enableType paramtexture3D_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable", paramInt, paramtexture3D_enableType);
  }
  
  public void replacetexture3D_enableAt(texture3D_enableType paramtexture3D_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture3D_enable", paramInt, paramtexture3D_enableType);
  }
  
  public static int gettextureCUBE_enableMinCount() {
    return 1;
  }
  
  public static int gettextureCUBE_enableMaxCount() {
    return 1;
  }
  
  public int gettextureCUBE_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable");
  }
  
  public boolean hastextureCUBE_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable");
  }
  
  public textureCUBE_enableType newtextureCUBE_enable() {
    return new textureCUBE_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable"));
  }
  
  public textureCUBE_enableType gettextureCUBE_enableAt(int paramInt) throws Exception {
    return new textureCUBE_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable", paramInt));
  }
  
  public Node getStartingtextureCUBE_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable");
  }
  
  public Node getAdvancedtextureCUBE_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable", paramNode);
  }
  
  public textureCUBE_enableType gettextureCUBE_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new textureCUBE_enableType(paramNode);
  }
  
  public textureCUBE_enableType gettextureCUBE_enable() throws Exception {
    return gettextureCUBE_enableAt(0);
  }
  
  public void removetextureCUBE_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable", paramInt);
  }
  
  public void removetextureCUBE_enable() {
    removetextureCUBE_enableAt(0);
  }
  
  public Node addtextureCUBE_enable(textureCUBE_enableType paramtextureCUBE_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable", paramtextureCUBE_enableType);
  }
  
  public void inserttextureCUBE_enableAt(textureCUBE_enableType paramtextureCUBE_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable", paramInt, paramtextureCUBE_enableType);
  }
  
  public void replacetextureCUBE_enableAt(textureCUBE_enableType paramtextureCUBE_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureCUBE_enable", paramInt, paramtextureCUBE_enableType);
  }
  
  public static int gettextureRECT_enableMinCount() {
    return 1;
  }
  
  public static int gettextureRECT_enableMaxCount() {
    return 1;
  }
  
  public int gettextureRECT_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable");
  }
  
  public boolean hastextureRECT_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable");
  }
  
  public textureRECT_enableType newtextureRECT_enable() {
    return new textureRECT_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable"));
  }
  
  public textureRECT_enableType gettextureRECT_enableAt(int paramInt) throws Exception {
    return new textureRECT_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable", paramInt));
  }
  
  public Node getStartingtextureRECT_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable");
  }
  
  public Node getAdvancedtextureRECT_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable", paramNode);
  }
  
  public textureRECT_enableType gettextureRECT_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new textureRECT_enableType(paramNode);
  }
  
  public textureRECT_enableType gettextureRECT_enable() throws Exception {
    return gettextureRECT_enableAt(0);
  }
  
  public void removetextureRECT_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable", paramInt);
  }
  
  public void removetextureRECT_enable() {
    removetextureRECT_enableAt(0);
  }
  
  public Node addtextureRECT_enable(textureRECT_enableType paramtextureRECT_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable", paramtextureRECT_enableType);
  }
  
  public void inserttextureRECT_enableAt(textureRECT_enableType paramtextureRECT_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable", paramInt, paramtextureRECT_enableType);
  }
  
  public void replacetextureRECT_enableAt(textureRECT_enableType paramtextureRECT_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureRECT_enable", paramInt, paramtextureRECT_enableType);
  }
  
  public static int gettextureDEPTH_enableMinCount() {
    return 1;
  }
  
  public static int gettextureDEPTH_enableMaxCount() {
    return 1;
  }
  
  public int gettextureDEPTH_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable");
  }
  
  public boolean hastextureDEPTH_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable");
  }
  
  public textureDEPTH_enableType newtextureDEPTH_enable() {
    return new textureDEPTH_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable"));
  }
  
  public textureDEPTH_enableType gettextureDEPTH_enableAt(int paramInt) throws Exception {
    return new textureDEPTH_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable", paramInt));
  }
  
  public Node getStartingtextureDEPTH_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable");
  }
  
  public Node getAdvancedtextureDEPTH_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable", paramNode);
  }
  
  public textureDEPTH_enableType gettextureDEPTH_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new textureDEPTH_enableType(paramNode);
  }
  
  public textureDEPTH_enableType gettextureDEPTH_enable() throws Exception {
    return gettextureDEPTH_enableAt(0);
  }
  
  public void removetextureDEPTH_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable", paramInt);
  }
  
  public void removetextureDEPTH_enable() {
    removetextureDEPTH_enableAt(0);
  }
  
  public Node addtextureDEPTH_enable(textureDEPTH_enableType paramtextureDEPTH_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable", paramtextureDEPTH_enableType);
  }
  
  public void inserttextureDEPTH_enableAt(textureDEPTH_enableType paramtextureDEPTH_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable", paramInt, paramtextureDEPTH_enableType);
  }
  
  public void replacetextureDEPTH_enableAt(textureDEPTH_enableType paramtextureDEPTH_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "textureDEPTH_enable", paramInt, paramtextureDEPTH_enableType);
  }
  
  public static int gettexture_env_colorMinCount() {
    return 1;
  }
  
  public static int gettexture_env_colorMaxCount() {
    return 1;
  }
  
  public int gettexture_env_colorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_color");
  }
  
  public boolean hastexture_env_color() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_color");
  }
  
  public texture_env_colorType newtexture_env_color() {
    return new texture_env_colorType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture_env_color"));
  }
  
  public texture_env_colorType gettexture_env_colorAt(int paramInt) throws Exception {
    return new texture_env_colorType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_color", paramInt));
  }
  
  public Node getStartingtexture_env_colorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_color");
  }
  
  public Node getAdvancedtexture_env_colorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_color", paramNode);
  }
  
  public texture_env_colorType gettexture_env_colorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texture_env_colorType(paramNode);
  }
  
  public texture_env_colorType gettexture_env_color() throws Exception {
    return gettexture_env_colorAt(0);
  }
  
  public void removetexture_env_colorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_color", paramInt);
  }
  
  public void removetexture_env_color() {
    removetexture_env_colorAt(0);
  }
  
  public Node addtexture_env_color(texture_env_colorType paramtexture_env_colorType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture_env_color", paramtexture_env_colorType);
  }
  
  public void inserttexture_env_colorAt(texture_env_colorType paramtexture_env_colorType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture_env_color", paramInt, paramtexture_env_colorType);
  }
  
  public void replacetexture_env_colorAt(texture_env_colorType paramtexture_env_colorType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture_env_color", paramInt, paramtexture_env_colorType);
  }
  
  public static int gettexture_env_modeMinCount() {
    return 1;
  }
  
  public static int gettexture_env_modeMaxCount() {
    return 1;
  }
  
  public int gettexture_env_modeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode");
  }
  
  public boolean hastexture_env_mode() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode");
  }
  
  public texture_env_modeType newtexture_env_mode() {
    return new texture_env_modeType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode"));
  }
  
  public texture_env_modeType gettexture_env_modeAt(int paramInt) throws Exception {
    return new texture_env_modeType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode", paramInt));
  }
  
  public Node getStartingtexture_env_modeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode");
  }
  
  public Node getAdvancedtexture_env_modeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode", paramNode);
  }
  
  public texture_env_modeType gettexture_env_modeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texture_env_modeType(paramNode);
  }
  
  public texture_env_modeType gettexture_env_mode() throws Exception {
    return gettexture_env_modeAt(0);
  }
  
  public void removetexture_env_modeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode", paramInt);
  }
  
  public void removetexture_env_mode() {
    removetexture_env_modeAt(0);
  }
  
  public Node addtexture_env_mode(texture_env_modeType paramtexture_env_modeType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode", paramtexture_env_modeType);
  }
  
  public void inserttexture_env_modeAt(texture_env_modeType paramtexture_env_modeType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode", paramInt, paramtexture_env_modeType);
  }
  
  public void replacetexture_env_modeAt(texture_env_modeType paramtexture_env_modeType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture_env_mode", paramInt, paramtexture_env_modeType);
  }
  
  public static int getclip_planeMinCount() {
    return 1;
  }
  
  public static int getclip_planeMaxCount() {
    return 1;
  }
  
  public int getclip_planeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane");
  }
  
  public boolean hasclip_plane() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane");
  }
  
  public clip_planeType newclip_plane() {
    return new clip_planeType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "clip_plane"));
  }
  
  public clip_planeType getclip_planeAt(int paramInt) throws Exception {
    return new clip_planeType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramInt));
  }
  
  public Node getStartingclip_planeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane");
  }
  
  public Node getAdvancedclip_planeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramNode);
  }
  
  public clip_planeType getclip_planeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new clip_planeType(paramNode);
  }
  
  public clip_planeType getclip_plane() throws Exception {
    return getclip_planeAt(0);
  }
  
  public void removeclip_planeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramInt);
  }
  
  public void removeclip_plane() {
    removeclip_planeAt(0);
  }
  
  public Node addclip_plane(clip_planeType paramclip_planeType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramclip_planeType);
  }
  
  public void insertclip_planeAt(clip_planeType paramclip_planeType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramInt, paramclip_planeType);
  }
  
  public void replaceclip_planeAt(clip_planeType paramclip_planeType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramInt, paramclip_planeType);
  }
  
  public static int getclip_plane_enableMinCount() {
    return 1;
  }
  
  public static int getclip_plane_enableMaxCount() {
    return 1;
  }
  
  public int getclip_plane_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable");
  }
  
  public boolean hasclip_plane_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable");
  }
  
  public clip_plane_enableType newclip_plane_enable() {
    return new clip_plane_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable"));
  }
  
  public clip_plane_enableType getclip_plane_enableAt(int paramInt) throws Exception {
    return new clip_plane_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramInt));
  }
  
  public Node getStartingclip_plane_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable");
  }
  
  public Node getAdvancedclip_plane_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramNode);
  }
  
  public clip_plane_enableType getclip_plane_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new clip_plane_enableType(paramNode);
  }
  
  public clip_plane_enableType getclip_plane_enable() throws Exception {
    return getclip_plane_enableAt(0);
  }
  
  public void removeclip_plane_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramInt);
  }
  
  public void removeclip_plane_enable() {
    removeclip_plane_enableAt(0);
  }
  
  public Node addclip_plane_enable(clip_plane_enableType paramclip_plane_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramclip_plane_enableType);
  }
  
  public void insertclip_plane_enableAt(clip_plane_enableType paramclip_plane_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramInt, paramclip_plane_enableType);
  }
  
  public void replaceclip_plane_enableAt(clip_plane_enableType paramclip_plane_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramInt, paramclip_plane_enableType);
  }
  
  public static int getblend_colorMinCount() {
    return 1;
  }
  
  public static int getblend_colorMaxCount() {
    return 1;
  }
  
  public int getblend_colorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_color");
  }
  
  public boolean hasblend_color() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_color");
  }
  
  public blend_colorType newblend_color() {
    return new blend_colorType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "blend_color"));
  }
  
  public blend_colorType getblend_colorAt(int paramInt) throws Exception {
    return new blend_colorType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_color", paramInt));
  }
  
  public Node getStartingblend_colorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_color");
  }
  
  public Node getAdvancedblend_colorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_color", paramNode);
  }
  
  public blend_colorType getblend_colorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new blend_colorType(paramNode);
  }
  
  public blend_colorType getblend_color() throws Exception {
    return getblend_colorAt(0);
  }
  
  public void removeblend_colorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_color", paramInt);
  }
  
  public void removeblend_color() {
    removeblend_colorAt(0);
  }
  
  public Node addblend_color(blend_colorType paramblend_colorType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "blend_color", paramblend_colorType);
  }
  
  public void insertblend_colorAt(blend_colorType paramblend_colorType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_color", paramInt, paramblend_colorType);
  }
  
  public void replaceblend_colorAt(blend_colorType paramblend_colorType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_color", paramInt, paramblend_colorType);
  }
  
  public static int getclear_colorMinCount() {
    return 1;
  }
  
  public static int getclear_colorMaxCount() {
    return 1;
  }
  
  public int getclear_colorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color");
  }
  
  public boolean hasclear_color() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color");
  }
  
  public clear_colorType newclear_color() {
    return new clear_colorType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "clear_color"));
  }
  
  public clear_colorType getclear_colorAt(int paramInt) throws Exception {
    return new clear_colorType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramInt));
  }
  
  public Node getStartingclear_colorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color");
  }
  
  public Node getAdvancedclear_colorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramNode);
  }
  
  public clear_colorType getclear_colorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new clear_colorType(paramNode);
  }
  
  public clear_colorType getclear_color() throws Exception {
    return getclear_colorAt(0);
  }
  
  public void removeclear_colorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramInt);
  }
  
  public void removeclear_color() {
    removeclear_colorAt(0);
  }
  
  public Node addclear_color(clear_colorType paramclear_colorType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramclear_colorType);
  }
  
  public void insertclear_colorAt(clear_colorType paramclear_colorType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramInt, paramclear_colorType);
  }
  
  public void replaceclear_colorAt(clear_colorType paramclear_colorType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramInt, paramclear_colorType);
  }
  
  public static int getclear_stencilMinCount() {
    return 1;
  }
  
  public static int getclear_stencilMaxCount() {
    return 1;
  }
  
  public int getclear_stencilCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil");
  }
  
  public boolean hasclear_stencil() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil");
  }
  
  public clear_stencilType newclear_stencil() {
    return new clear_stencilType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "clear_stencil"));
  }
  
  public clear_stencilType getclear_stencilAt(int paramInt) throws Exception {
    return new clear_stencilType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramInt));
  }
  
  public Node getStartingclear_stencilCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil");
  }
  
  public Node getAdvancedclear_stencilCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramNode);
  }
  
  public clear_stencilType getclear_stencilValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new clear_stencilType(paramNode);
  }
  
  public clear_stencilType getclear_stencil() throws Exception {
    return getclear_stencilAt(0);
  }
  
  public void removeclear_stencilAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramInt);
  }
  
  public void removeclear_stencil() {
    removeclear_stencilAt(0);
  }
  
  public Node addclear_stencil(clear_stencilType paramclear_stencilType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramclear_stencilType);
  }
  
  public void insertclear_stencilAt(clear_stencilType paramclear_stencilType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramInt, paramclear_stencilType);
  }
  
  public void replaceclear_stencilAt(clear_stencilType paramclear_stencilType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramInt, paramclear_stencilType);
  }
  
  public static int getclear_depthMinCount() {
    return 1;
  }
  
  public static int getclear_depthMaxCount() {
    return 1;
  }
  
  public int getclear_depthCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth");
  }
  
  public boolean hasclear_depth() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth");
  }
  
  public clear_depthType newclear_depth() {
    return new clear_depthType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "clear_depth"));
  }
  
  public clear_depthType getclear_depthAt(int paramInt) throws Exception {
    return new clear_depthType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramInt));
  }
  
  public Node getStartingclear_depthCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth");
  }
  
  public Node getAdvancedclear_depthCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramNode);
  }
  
  public clear_depthType getclear_depthValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new clear_depthType(paramNode);
  }
  
  public clear_depthType getclear_depth() throws Exception {
    return getclear_depthAt(0);
  }
  
  public void removeclear_depthAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramInt);
  }
  
  public void removeclear_depth() {
    removeclear_depthAt(0);
  }
  
  public Node addclear_depth(clear_depthType paramclear_depthType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramclear_depthType);
  }
  
  public void insertclear_depthAt(clear_depthType paramclear_depthType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramInt, paramclear_depthType);
  }
  
  public void replaceclear_depthAt(clear_depthType paramclear_depthType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramInt, paramclear_depthType);
  }
  
  public static int getcolor_maskMinCount() {
    return 1;
  }
  
  public static int getcolor_maskMaxCount() {
    return 1;
  }
  
  public int getcolor_maskCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask");
  }
  
  public boolean hascolor_mask() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask");
  }
  
  public color_maskType newcolor_mask() {
    return new color_maskType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color_mask"));
  }
  
  public color_maskType getcolor_maskAt(int paramInt) throws Exception {
    return new color_maskType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramInt));
  }
  
  public Node getStartingcolor_maskCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask");
  }
  
  public Node getAdvancedcolor_maskCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramNode);
  }
  
  public color_maskType getcolor_maskValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new color_maskType(paramNode);
  }
  
  public color_maskType getcolor_mask() throws Exception {
    return getcolor_maskAt(0);
  }
  
  public void removecolor_maskAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramInt);
  }
  
  public void removecolor_mask() {
    removecolor_maskAt(0);
  }
  
  public Node addcolor_mask(color_maskType paramcolor_maskType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramcolor_maskType);
  }
  
  public void insertcolor_maskAt(color_maskType paramcolor_maskType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramInt, paramcolor_maskType);
  }
  
  public void replacecolor_maskAt(color_maskType paramcolor_maskType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramInt, paramcolor_maskType);
  }
  
  public static int getdepth_boundsMinCount() {
    return 1;
  }
  
  public static int getdepth_boundsMaxCount() {
    return 1;
  }
  
  public int getdepth_boundsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds");
  }
  
  public boolean hasdepth_bounds() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds");
  }
  
  public depth_boundsType newdepth_bounds() {
    return new depth_boundsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_bounds"));
  }
  
  public depth_boundsType getdepth_boundsAt(int paramInt) throws Exception {
    return new depth_boundsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds", paramInt));
  }
  
  public Node getStartingdepth_boundsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds");
  }
  
  public Node getAdvanceddepth_boundsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds", paramNode);
  }
  
  public depth_boundsType getdepth_boundsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_boundsType(paramNode);
  }
  
  public depth_boundsType getdepth_bounds() throws Exception {
    return getdepth_boundsAt(0);
  }
  
  public void removedepth_boundsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds", paramInt);
  }
  
  public void removedepth_bounds() {
    removedepth_boundsAt(0);
  }
  
  public Node adddepth_bounds(depth_boundsType paramdepth_boundsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_bounds", paramdepth_boundsType);
  }
  
  public void insertdepth_boundsAt(depth_boundsType paramdepth_boundsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_bounds", paramInt, paramdepth_boundsType);
  }
  
  public void replacedepth_boundsAt(depth_boundsType paramdepth_boundsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_bounds", paramInt, paramdepth_boundsType);
  }
  
  public static int getdepth_maskMinCount() {
    return 1;
  }
  
  public static int getdepth_maskMaxCount() {
    return 1;
  }
  
  public int getdepth_maskCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask");
  }
  
  public boolean hasdepth_mask() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask");
  }
  
  public depth_maskType newdepth_mask() {
    return new depth_maskType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_mask"));
  }
  
  public depth_maskType getdepth_maskAt(int paramInt) throws Exception {
    return new depth_maskType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramInt));
  }
  
  public Node getStartingdepth_maskCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask");
  }
  
  public Node getAdvanceddepth_maskCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramNode);
  }
  
  public depth_maskType getdepth_maskValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_maskType(paramNode);
  }
  
  public depth_maskType getdepth_mask() throws Exception {
    return getdepth_maskAt(0);
  }
  
  public void removedepth_maskAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramInt);
  }
  
  public void removedepth_mask() {
    removedepth_maskAt(0);
  }
  
  public Node adddepth_mask(depth_maskType paramdepth_maskType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramdepth_maskType);
  }
  
  public void insertdepth_maskAt(depth_maskType paramdepth_maskType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramInt, paramdepth_maskType);
  }
  
  public void replacedepth_maskAt(depth_maskType paramdepth_maskType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramInt, paramdepth_maskType);
  }
  
  public static int getdepth_rangeMinCount() {
    return 1;
  }
  
  public static int getdepth_rangeMaxCount() {
    return 1;
  }
  
  public int getdepth_rangeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range");
  }
  
  public boolean hasdepth_range() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range");
  }
  
  public depth_rangeType newdepth_range() {
    return new depth_rangeType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_range"));
  }
  
  public depth_rangeType getdepth_rangeAt(int paramInt) throws Exception {
    return new depth_rangeType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramInt));
  }
  
  public Node getStartingdepth_rangeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range");
  }
  
  public Node getAdvanceddepth_rangeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramNode);
  }
  
  public depth_rangeType getdepth_rangeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_rangeType(paramNode);
  }
  
  public depth_rangeType getdepth_range() throws Exception {
    return getdepth_rangeAt(0);
  }
  
  public void removedepth_rangeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramInt);
  }
  
  public void removedepth_range() {
    removedepth_rangeAt(0);
  }
  
  public Node adddepth_range(depth_rangeType paramdepth_rangeType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramdepth_rangeType);
  }
  
  public void insertdepth_rangeAt(depth_rangeType paramdepth_rangeType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramInt, paramdepth_rangeType);
  }
  
  public void replacedepth_rangeAt(depth_rangeType paramdepth_rangeType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramInt, paramdepth_rangeType);
  }
  
  public static int getfog_densityMinCount() {
    return 1;
  }
  
  public static int getfog_densityMaxCount() {
    return 1;
  }
  
  public int getfog_densityCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density");
  }
  
  public boolean hasfog_density() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density");
  }
  
  public fog_densityType newfog_density() {
    return new fog_densityType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_density"));
  }
  
  public fog_densityType getfog_densityAt(int paramInt) throws Exception {
    return new fog_densityType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramInt));
  }
  
  public Node getStartingfog_densityCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density");
  }
  
  public Node getAdvancedfog_densityCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramNode);
  }
  
  public fog_densityType getfog_densityValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_densityType(paramNode);
  }
  
  public fog_densityType getfog_density() throws Exception {
    return getfog_densityAt(0);
  }
  
  public void removefog_densityAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramInt);
  }
  
  public void removefog_density() {
    removefog_densityAt(0);
  }
  
  public Node addfog_density(fog_densityType paramfog_densityType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramfog_densityType);
  }
  
  public void insertfog_densityAt(fog_densityType paramfog_densityType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramInt, paramfog_densityType);
  }
  
  public void replacefog_densityAt(fog_densityType paramfog_densityType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramInt, paramfog_densityType);
  }
  
  public static int getfog_startMinCount() {
    return 1;
  }
  
  public static int getfog_startMaxCount() {
    return 1;
  }
  
  public int getfog_startCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start");
  }
  
  public boolean hasfog_start() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start");
  }
  
  public fog_startType newfog_start() {
    return new fog_startType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_start"));
  }
  
  public fog_startType getfog_startAt(int paramInt) throws Exception {
    return new fog_startType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramInt));
  }
  
  public Node getStartingfog_startCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start");
  }
  
  public Node getAdvancedfog_startCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramNode);
  }
  
  public fog_startType getfog_startValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_startType(paramNode);
  }
  
  public fog_startType getfog_start() throws Exception {
    return getfog_startAt(0);
  }
  
  public void removefog_startAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramInt);
  }
  
  public void removefog_start() {
    removefog_startAt(0);
  }
  
  public Node addfog_start(fog_startType paramfog_startType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramfog_startType);
  }
  
  public void insertfog_startAt(fog_startType paramfog_startType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramInt, paramfog_startType);
  }
  
  public void replacefog_startAt(fog_startType paramfog_startType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramInt, paramfog_startType);
  }
  
  public static int getfog_endMinCount() {
    return 1;
  }
  
  public static int getfog_endMaxCount() {
    return 1;
  }
  
  public int getfog_endCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end");
  }
  
  public boolean hasfog_end() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end");
  }
  
  public fog_endType newfog_end() {
    return new fog_endType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_end"));
  }
  
  public fog_endType getfog_endAt(int paramInt) throws Exception {
    return new fog_endType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramInt));
  }
  
  public Node getStartingfog_endCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end");
  }
  
  public Node getAdvancedfog_endCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramNode);
  }
  
  public fog_endType getfog_endValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_endType(paramNode);
  }
  
  public fog_endType getfog_end() throws Exception {
    return getfog_endAt(0);
  }
  
  public void removefog_endAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramInt);
  }
  
  public void removefog_end() {
    removefog_endAt(0);
  }
  
  public Node addfog_end(fog_endType paramfog_endType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramfog_endType);
  }
  
  public void insertfog_endAt(fog_endType paramfog_endType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramInt, paramfog_endType);
  }
  
  public void replacefog_endAt(fog_endType paramfog_endType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramInt, paramfog_endType);
  }
  
  public static int getfog_colorMinCount() {
    return 1;
  }
  
  public static int getfog_colorMaxCount() {
    return 1;
  }
  
  public int getfog_colorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color");
  }
  
  public boolean hasfog_color() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color");
  }
  
  public fog_colorType newfog_color() {
    return new fog_colorType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_color"));
  }
  
  public fog_colorType getfog_colorAt(int paramInt) throws Exception {
    return new fog_colorType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramInt));
  }
  
  public Node getStartingfog_colorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color");
  }
  
  public Node getAdvancedfog_colorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramNode);
  }
  
  public fog_colorType getfog_colorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_colorType(paramNode);
  }
  
  public fog_colorType getfog_color() throws Exception {
    return getfog_colorAt(0);
  }
  
  public void removefog_colorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramInt);
  }
  
  public void removefog_color() {
    removefog_colorAt(0);
  }
  
  public Node addfog_color(fog_colorType paramfog_colorType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramfog_colorType);
  }
  
  public void insertfog_colorAt(fog_colorType paramfog_colorType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramInt, paramfog_colorType);
  }
  
  public void replacefog_colorAt(fog_colorType paramfog_colorType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramInt, paramfog_colorType);
  }
  
  public static int getlight_model_ambientMinCount() {
    return 1;
  }
  
  public static int getlight_model_ambientMaxCount() {
    return 1;
  }
  
  public int getlight_model_ambientCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient");
  }
  
  public boolean haslight_model_ambient() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient");
  }
  
  public light_model_ambientType newlight_model_ambient() {
    return new light_model_ambientType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient"));
  }
  
  public light_model_ambientType getlight_model_ambientAt(int paramInt) throws Exception {
    return new light_model_ambientType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramInt));
  }
  
  public Node getStartinglight_model_ambientCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient");
  }
  
  public Node getAdvancedlight_model_ambientCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramNode);
  }
  
  public light_model_ambientType getlight_model_ambientValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_model_ambientType(paramNode);
  }
  
  public light_model_ambientType getlight_model_ambient() throws Exception {
    return getlight_model_ambientAt(0);
  }
  
  public void removelight_model_ambientAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramInt);
  }
  
  public void removelight_model_ambient() {
    removelight_model_ambientAt(0);
  }
  
  public Node addlight_model_ambient(light_model_ambientType paramlight_model_ambientType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramlight_model_ambientType);
  }
  
  public void insertlight_model_ambientAt(light_model_ambientType paramlight_model_ambientType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramInt, paramlight_model_ambientType);
  }
  
  public void replacelight_model_ambientAt(light_model_ambientType paramlight_model_ambientType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramInt, paramlight_model_ambientType);
  }
  
  public static int getlighting_enableMinCount() {
    return 1;
  }
  
  public static int getlighting_enableMaxCount() {
    return 1;
  }
  
  public int getlighting_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable");
  }
  
  public boolean haslighting_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable");
  }
  
  public lighting_enableType newlighting_enable() {
    return new lighting_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "lighting_enable"));
  }
  
  public lighting_enableType getlighting_enableAt(int paramInt) throws Exception {
    return new lighting_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramInt));
  }
  
  public Node getStartinglighting_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable");
  }
  
  public Node getAdvancedlighting_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramNode);
  }
  
  public lighting_enableType getlighting_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new lighting_enableType(paramNode);
  }
  
  public lighting_enableType getlighting_enable() throws Exception {
    return getlighting_enableAt(0);
  }
  
  public void removelighting_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramInt);
  }
  
  public void removelighting_enable() {
    removelighting_enableAt(0);
  }
  
  public Node addlighting_enable(lighting_enableType paramlighting_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramlighting_enableType);
  }
  
  public void insertlighting_enableAt(lighting_enableType paramlighting_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramInt, paramlighting_enableType);
  }
  
  public void replacelighting_enableAt(lighting_enableType paramlighting_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramInt, paramlighting_enableType);
  }
  
  public static int getline_stippleMinCount() {
    return 1;
  }
  
  public static int getline_stippleMaxCount() {
    return 1;
  }
  
  public int getline_stippleCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple");
  }
  
  public boolean hasline_stipple() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple");
  }
  
  public line_stippleType newline_stipple() {
    return new line_stippleType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "line_stipple"));
  }
  
  public line_stippleType getline_stippleAt(int paramInt) throws Exception {
    return new line_stippleType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple", paramInt));
  }
  
  public Node getStartingline_stippleCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple");
  }
  
  public Node getAdvancedline_stippleCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple", paramNode);
  }
  
  public line_stippleType getline_stippleValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new line_stippleType(paramNode);
  }
  
  public line_stippleType getline_stipple() throws Exception {
    return getline_stippleAt(0);
  }
  
  public void removeline_stippleAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple", paramInt);
  }
  
  public void removeline_stipple() {
    removeline_stippleAt(0);
  }
  
  public Node addline_stipple(line_stippleType paramline_stippleType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "line_stipple", paramline_stippleType);
  }
  
  public void insertline_stippleAt(line_stippleType paramline_stippleType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_stipple", paramInt, paramline_stippleType);
  }
  
  public void replaceline_stippleAt(line_stippleType paramline_stippleType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_stipple", paramInt, paramline_stippleType);
  }
  
  public static int getline_widthMinCount() {
    return 1;
  }
  
  public static int getline_widthMaxCount() {
    return 1;
  }
  
  public int getline_widthCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width");
  }
  
  public boolean hasline_width() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width");
  }
  
  public line_widthType newline_width() {
    return new line_widthType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "line_width"));
  }
  
  public line_widthType getline_widthAt(int paramInt) throws Exception {
    return new line_widthType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width", paramInt));
  }
  
  public Node getStartingline_widthCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width");
  }
  
  public Node getAdvancedline_widthCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width", paramNode);
  }
  
  public line_widthType getline_widthValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new line_widthType(paramNode);
  }
  
  public line_widthType getline_width() throws Exception {
    return getline_widthAt(0);
  }
  
  public void removeline_widthAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width", paramInt);
  }
  
  public void removeline_width() {
    removeline_widthAt(0);
  }
  
  public Node addline_width(line_widthType paramline_widthType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "line_width", paramline_widthType);
  }
  
  public void insertline_widthAt(line_widthType paramline_widthType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_width", paramInt, paramline_widthType);
  }
  
  public void replaceline_widthAt(line_widthType paramline_widthType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_width", paramInt, paramline_widthType);
  }
  
  public static int getmaterial_ambientMinCount() {
    return 1;
  }
  
  public static int getmaterial_ambientMaxCount() {
    return 1;
  }
  
  public int getmaterial_ambientCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient");
  }
  
  public boolean hasmaterial_ambient() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient");
  }
  
  public material_ambientType newmaterial_ambient() {
    return new material_ambientType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "material_ambient"));
  }
  
  public material_ambientType getmaterial_ambientAt(int paramInt) throws Exception {
    return new material_ambientType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient", paramInt));
  }
  
  public Node getStartingmaterial_ambientCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient");
  }
  
  public Node getAdvancedmaterial_ambientCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient", paramNode);
  }
  
  public material_ambientType getmaterial_ambientValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new material_ambientType(paramNode);
  }
  
  public material_ambientType getmaterial_ambient() throws Exception {
    return getmaterial_ambientAt(0);
  }
  
  public void removematerial_ambientAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient", paramInt);
  }
  
  public void removematerial_ambient() {
    removematerial_ambientAt(0);
  }
  
  public Node addmaterial_ambient(material_ambientType parammaterial_ambientType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "material_ambient", parammaterial_ambientType);
  }
  
  public void insertmaterial_ambientAt(material_ambientType parammaterial_ambientType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_ambient", paramInt, parammaterial_ambientType);
  }
  
  public void replacematerial_ambientAt(material_ambientType parammaterial_ambientType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_ambient", paramInt, parammaterial_ambientType);
  }
  
  public static int getmaterial_diffuseMinCount() {
    return 1;
  }
  
  public static int getmaterial_diffuseMaxCount() {
    return 1;
  }
  
  public int getmaterial_diffuseCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse");
  }
  
  public boolean hasmaterial_diffuse() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse");
  }
  
  public material_diffuseType newmaterial_diffuse() {
    return new material_diffuseType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "material_diffuse"));
  }
  
  public material_diffuseType getmaterial_diffuseAt(int paramInt) throws Exception {
    return new material_diffuseType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", paramInt));
  }
  
  public Node getStartingmaterial_diffuseCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse");
  }
  
  public Node getAdvancedmaterial_diffuseCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", paramNode);
  }
  
  public material_diffuseType getmaterial_diffuseValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new material_diffuseType(paramNode);
  }
  
  public material_diffuseType getmaterial_diffuse() throws Exception {
    return getmaterial_diffuseAt(0);
  }
  
  public void removematerial_diffuseAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", paramInt);
  }
  
  public void removematerial_diffuse() {
    removematerial_diffuseAt(0);
  }
  
  public Node addmaterial_diffuse(material_diffuseType parammaterial_diffuseType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", parammaterial_diffuseType);
  }
  
  public void insertmaterial_diffuseAt(material_diffuseType parammaterial_diffuseType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", paramInt, parammaterial_diffuseType);
  }
  
  public void replacematerial_diffuseAt(material_diffuseType parammaterial_diffuseType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", paramInt, parammaterial_diffuseType);
  }
  
  public static int getmaterial_emissionMinCount() {
    return 1;
  }
  
  public static int getmaterial_emissionMaxCount() {
    return 1;
  }
  
  public int getmaterial_emissionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission");
  }
  
  public boolean hasmaterial_emission() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission");
  }
  
  public material_emissionType newmaterial_emission() {
    return new material_emissionType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "material_emission"));
  }
  
  public material_emissionType getmaterial_emissionAt(int paramInt) throws Exception {
    return new material_emissionType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission", paramInt));
  }
  
  public Node getStartingmaterial_emissionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission");
  }
  
  public Node getAdvancedmaterial_emissionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission", paramNode);
  }
  
  public material_emissionType getmaterial_emissionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new material_emissionType(paramNode);
  }
  
  public material_emissionType getmaterial_emission() throws Exception {
    return getmaterial_emissionAt(0);
  }
  
  public void removematerial_emissionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission", paramInt);
  }
  
  public void removematerial_emission() {
    removematerial_emissionAt(0);
  }
  
  public Node addmaterial_emission(material_emissionType parammaterial_emissionType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "material_emission", parammaterial_emissionType);
  }
  
  public void insertmaterial_emissionAt(material_emissionType parammaterial_emissionType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_emission", paramInt, parammaterial_emissionType);
  }
  
  public void replacematerial_emissionAt(material_emissionType parammaterial_emissionType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_emission", paramInt, parammaterial_emissionType);
  }
  
  public static int getmaterial_shininessMinCount() {
    return 1;
  }
  
  public static int getmaterial_shininessMaxCount() {
    return 1;
  }
  
  public int getmaterial_shininessCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess");
  }
  
  public boolean hasmaterial_shininess() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess");
  }
  
  public material_shininessType newmaterial_shininess() {
    return new material_shininessType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "material_shininess"));
  }
  
  public material_shininessType getmaterial_shininessAt(int paramInt) throws Exception {
    return new material_shininessType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess", paramInt));
  }
  
  public Node getStartingmaterial_shininessCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess");
  }
  
  public Node getAdvancedmaterial_shininessCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess", paramNode);
  }
  
  public material_shininessType getmaterial_shininessValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new material_shininessType(paramNode);
  }
  
  public material_shininessType getmaterial_shininess() throws Exception {
    return getmaterial_shininessAt(0);
  }
  
  public void removematerial_shininessAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess", paramInt);
  }
  
  public void removematerial_shininess() {
    removematerial_shininessAt(0);
  }
  
  public Node addmaterial_shininess(material_shininessType parammaterial_shininessType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "material_shininess", parammaterial_shininessType);
  }
  
  public void insertmaterial_shininessAt(material_shininessType parammaterial_shininessType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_shininess", paramInt, parammaterial_shininessType);
  }
  
  public void replacematerial_shininessAt(material_shininessType parammaterial_shininessType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_shininess", paramInt, parammaterial_shininessType);
  }
  
  public static int getmaterial_specularMinCount() {
    return 1;
  }
  
  public static int getmaterial_specularMaxCount() {
    return 1;
  }
  
  public int getmaterial_specularCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular");
  }
  
  public boolean hasmaterial_specular() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular");
  }
  
  public material_specularType newmaterial_specular() {
    return new material_specularType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "material_specular"));
  }
  
  public material_specularType getmaterial_specularAt(int paramInt) throws Exception {
    return new material_specularType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular", paramInt));
  }
  
  public Node getStartingmaterial_specularCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular");
  }
  
  public Node getAdvancedmaterial_specularCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular", paramNode);
  }
  
  public material_specularType getmaterial_specularValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new material_specularType(paramNode);
  }
  
  public material_specularType getmaterial_specular() throws Exception {
    return getmaterial_specularAt(0);
  }
  
  public void removematerial_specularAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular", paramInt);
  }
  
  public void removematerial_specular() {
    removematerial_specularAt(0);
  }
  
  public Node addmaterial_specular(material_specularType parammaterial_specularType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "material_specular", parammaterial_specularType);
  }
  
  public void insertmaterial_specularAt(material_specularType parammaterial_specularType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_specular", paramInt, parammaterial_specularType);
  }
  
  public void replacematerial_specularAt(material_specularType parammaterial_specularType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_specular", paramInt, parammaterial_specularType);
  }
  
  public static int getmodel_view_matrixMinCount() {
    return 1;
  }
  
  public static int getmodel_view_matrixMaxCount() {
    return 1;
  }
  
  public int getmodel_view_matrixCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix");
  }
  
  public boolean hasmodel_view_matrix() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix");
  }
  
  public model_view_matrixType newmodel_view_matrix() {
    return new model_view_matrixType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix"));
  }
  
  public model_view_matrixType getmodel_view_matrixAt(int paramInt) throws Exception {
    return new model_view_matrixType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", paramInt));
  }
  
  public Node getStartingmodel_view_matrixCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix");
  }
  
  public Node getAdvancedmodel_view_matrixCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", paramNode);
  }
  
  public model_view_matrixType getmodel_view_matrixValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new model_view_matrixType(paramNode);
  }
  
  public model_view_matrixType getmodel_view_matrix() throws Exception {
    return getmodel_view_matrixAt(0);
  }
  
  public void removemodel_view_matrixAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", paramInt);
  }
  
  public void removemodel_view_matrix() {
    removemodel_view_matrixAt(0);
  }
  
  public Node addmodel_view_matrix(model_view_matrixType parammodel_view_matrixType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", parammodel_view_matrixType);
  }
  
  public void insertmodel_view_matrixAt(model_view_matrixType parammodel_view_matrixType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", paramInt, parammodel_view_matrixType);
  }
  
  public void replacemodel_view_matrixAt(model_view_matrixType parammodel_view_matrixType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", paramInt, parammodel_view_matrixType);
  }
  
  public static int getpoint_distance_attenuationMinCount() {
    return 1;
  }
  
  public static int getpoint_distance_attenuationMaxCount() {
    return 1;
  }
  
  public int getpoint_distance_attenuationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation");
  }
  
  public boolean haspoint_distance_attenuation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation");
  }
  
  public point_distance_attenuationType newpoint_distance_attenuation() {
    return new point_distance_attenuationType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation"));
  }
  
  public point_distance_attenuationType getpoint_distance_attenuationAt(int paramInt) throws Exception {
    return new point_distance_attenuationType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", paramInt));
  }
  
  public Node getStartingpoint_distance_attenuationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation");
  }
  
  public Node getAdvancedpoint_distance_attenuationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", paramNode);
  }
  
  public point_distance_attenuationType getpoint_distance_attenuationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_distance_attenuationType(paramNode);
  }
  
  public point_distance_attenuationType getpoint_distance_attenuation() throws Exception {
    return getpoint_distance_attenuationAt(0);
  }
  
  public void removepoint_distance_attenuationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", paramInt);
  }
  
  public void removepoint_distance_attenuation() {
    removepoint_distance_attenuationAt(0);
  }
  
  public Node addpoint_distance_attenuation(point_distance_attenuationType parampoint_distance_attenuationType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", parampoint_distance_attenuationType);
  }
  
  public void insertpoint_distance_attenuationAt(point_distance_attenuationType parampoint_distance_attenuationType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", paramInt, parampoint_distance_attenuationType);
  }
  
  public void replacepoint_distance_attenuationAt(point_distance_attenuationType parampoint_distance_attenuationType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", paramInt, parampoint_distance_attenuationType);
  }
  
  public static int getpoint_fade_threshold_sizeMinCount() {
    return 1;
  }
  
  public static int getpoint_fade_threshold_sizeMaxCount() {
    return 1;
  }
  
  public int getpoint_fade_threshold_sizeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size");
  }
  
  public boolean haspoint_fade_threshold_size() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size");
  }
  
  public point_fade_threshold_sizeType newpoint_fade_threshold_size() {
    return new point_fade_threshold_sizeType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size"));
  }
  
  public point_fade_threshold_sizeType getpoint_fade_threshold_sizeAt(int paramInt) throws Exception {
    return new point_fade_threshold_sizeType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", paramInt));
  }
  
  public Node getStartingpoint_fade_threshold_sizeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size");
  }
  
  public Node getAdvancedpoint_fade_threshold_sizeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", paramNode);
  }
  
  public point_fade_threshold_sizeType getpoint_fade_threshold_sizeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_fade_threshold_sizeType(paramNode);
  }
  
  public point_fade_threshold_sizeType getpoint_fade_threshold_size() throws Exception {
    return getpoint_fade_threshold_sizeAt(0);
  }
  
  public void removepoint_fade_threshold_sizeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", paramInt);
  }
  
  public void removepoint_fade_threshold_size() {
    removepoint_fade_threshold_sizeAt(0);
  }
  
  public Node addpoint_fade_threshold_size(point_fade_threshold_sizeType parampoint_fade_threshold_sizeType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", parampoint_fade_threshold_sizeType);
  }
  
  public void insertpoint_fade_threshold_sizeAt(point_fade_threshold_sizeType parampoint_fade_threshold_sizeType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", paramInt, parampoint_fade_threshold_sizeType);
  }
  
  public void replacepoint_fade_threshold_sizeAt(point_fade_threshold_sizeType parampoint_fade_threshold_sizeType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", paramInt, parampoint_fade_threshold_sizeType);
  }
  
  public static int getpoint_sizeMinCount() {
    return 1;
  }
  
  public static int getpoint_sizeMaxCount() {
    return 1;
  }
  
  public int getpoint_sizeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size");
  }
  
  public boolean haspoint_size() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size");
  }
  
  public point_sizeType newpoint_size() {
    return new point_sizeType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_size"));
  }
  
  public point_sizeType getpoint_sizeAt(int paramInt) throws Exception {
    return new point_sizeType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size", paramInt));
  }
  
  public Node getStartingpoint_sizeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size");
  }
  
  public Node getAdvancedpoint_sizeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size", paramNode);
  }
  
  public point_sizeType getpoint_sizeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_sizeType(paramNode);
  }
  
  public point_sizeType getpoint_size() throws Exception {
    return getpoint_sizeAt(0);
  }
  
  public void removepoint_sizeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size", paramInt);
  }
  
  public void removepoint_size() {
    removepoint_sizeAt(0);
  }
  
  public Node addpoint_size(point_sizeType parampoint_sizeType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_size", parampoint_sizeType);
  }
  
  public void insertpoint_sizeAt(point_sizeType parampoint_sizeType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size", paramInt, parampoint_sizeType);
  }
  
  public void replacepoint_sizeAt(point_sizeType parampoint_sizeType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size", paramInt, parampoint_sizeType);
  }
  
  public static int getpoint_size_minMinCount() {
    return 1;
  }
  
  public static int getpoint_size_minMaxCount() {
    return 1;
  }
  
  public int getpoint_size_minCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min");
  }
  
  public boolean haspoint_size_min() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min");
  }
  
  public point_size_minType newpoint_size_min() {
    return new point_size_minType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_size_min"));
  }
  
  public point_size_minType getpoint_size_minAt(int paramInt) throws Exception {
    return new point_size_minType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min", paramInt));
  }
  
  public Node getStartingpoint_size_minCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min");
  }
  
  public Node getAdvancedpoint_size_minCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min", paramNode);
  }
  
  public point_size_minType getpoint_size_minValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_size_minType(paramNode);
  }
  
  public point_size_minType getpoint_size_min() throws Exception {
    return getpoint_size_minAt(0);
  }
  
  public void removepoint_size_minAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min", paramInt);
  }
  
  public void removepoint_size_min() {
    removepoint_size_minAt(0);
  }
  
  public Node addpoint_size_min(point_size_minType parampoint_size_minType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_size_min", parampoint_size_minType);
  }
  
  public void insertpoint_size_minAt(point_size_minType parampoint_size_minType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size_min", paramInt, parampoint_size_minType);
  }
  
  public void replacepoint_size_minAt(point_size_minType parampoint_size_minType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size_min", paramInt, parampoint_size_minType);
  }
  
  public static int getpoint_size_maxMinCount() {
    return 1;
  }
  
  public static int getpoint_size_maxMaxCount() {
    return 1;
  }
  
  public int getpoint_size_maxCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max");
  }
  
  public boolean haspoint_size_max() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max");
  }
  
  public point_size_maxType newpoint_size_max() {
    return new point_size_maxType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_size_max"));
  }
  
  public point_size_maxType getpoint_size_maxAt(int paramInt) throws Exception {
    return new point_size_maxType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max", paramInt));
  }
  
  public Node getStartingpoint_size_maxCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max");
  }
  
  public Node getAdvancedpoint_size_maxCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max", paramNode);
  }
  
  public point_size_maxType getpoint_size_maxValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_size_maxType(paramNode);
  }
  
  public point_size_maxType getpoint_size_max() throws Exception {
    return getpoint_size_maxAt(0);
  }
  
  public void removepoint_size_maxAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max", paramInt);
  }
  
  public void removepoint_size_max() {
    removepoint_size_maxAt(0);
  }
  
  public Node addpoint_size_max(point_size_maxType parampoint_size_maxType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_size_max", parampoint_size_maxType);
  }
  
  public void insertpoint_size_maxAt(point_size_maxType parampoint_size_maxType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size_max", paramInt, parampoint_size_maxType);
  }
  
  public void replacepoint_size_maxAt(point_size_maxType parampoint_size_maxType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size_max", paramInt, parampoint_size_maxType);
  }
  
  public static int getpolygon_offsetMinCount() {
    return 1;
  }
  
  public static int getpolygon_offsetMaxCount() {
    return 1;
  }
  
  public int getpolygon_offsetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset");
  }
  
  public boolean haspolygon_offset() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset");
  }
  
  public polygon_offsetType newpolygon_offset() {
    return new polygon_offsetType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset"));
  }
  
  public polygon_offsetType getpolygon_offsetAt(int paramInt) throws Exception {
    return new polygon_offsetType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", paramInt));
  }
  
  public Node getStartingpolygon_offsetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset");
  }
  
  public Node getAdvancedpolygon_offsetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", paramNode);
  }
  
  public polygon_offsetType getpolygon_offsetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polygon_offsetType(paramNode);
  }
  
  public polygon_offsetType getpolygon_offset() throws Exception {
    return getpolygon_offsetAt(0);
  }
  
  public void removepolygon_offsetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", paramInt);
  }
  
  public void removepolygon_offset() {
    removepolygon_offsetAt(0);
  }
  
  public Node addpolygon_offset(polygon_offsetType parampolygon_offsetType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", parampolygon_offsetType);
  }
  
  public void insertpolygon_offsetAt(polygon_offsetType parampolygon_offsetType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", paramInt, parampolygon_offsetType);
  }
  
  public void replacepolygon_offsetAt(polygon_offsetType parampolygon_offsetType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", paramInt, parampolygon_offsetType);
  }
  
  public static int getprojection_matrixMinCount() {
    return 1;
  }
  
  public static int getprojection_matrixMaxCount() {
    return 1;
  }
  
  public int getprojection_matrixCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix");
  }
  
  public boolean hasprojection_matrix() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix");
  }
  
  public projection_matrixType newprojection_matrix() {
    return new projection_matrixType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "projection_matrix"));
  }
  
  public projection_matrixType getprojection_matrixAt(int paramInt) throws Exception {
    return new projection_matrixType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramInt));
  }
  
  public Node getStartingprojection_matrixCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix");
  }
  
  public Node getAdvancedprojection_matrixCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramNode);
  }
  
  public projection_matrixType getprojection_matrixValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new projection_matrixType(paramNode);
  }
  
  public projection_matrixType getprojection_matrix() throws Exception {
    return getprojection_matrixAt(0);
  }
  
  public void removeprojection_matrixAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramInt);
  }
  
  public void removeprojection_matrix() {
    removeprojection_matrixAt(0);
  }
  
  public Node addprojection_matrix(projection_matrixType paramprojection_matrixType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramprojection_matrixType);
  }
  
  public void insertprojection_matrixAt(projection_matrixType paramprojection_matrixType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramInt, paramprojection_matrixType);
  }
  
  public void replaceprojection_matrixAt(projection_matrixType paramprojection_matrixType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramInt, paramprojection_matrixType);
  }
  
  public static int getscissorMinCount() {
    return 1;
  }
  
  public static int getscissorMaxCount() {
    return 1;
  }
  
  public int getscissorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor");
  }
  
  public boolean hasscissor() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor");
  }
  
  public scissorType newscissor() {
    return new scissorType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "scissor"));
  }
  
  public scissorType getscissorAt(int paramInt) throws Exception {
    return new scissorType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor", paramInt));
  }
  
  public Node getStartingscissorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor");
  }
  
  public Node getAdvancedscissorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor", paramNode);
  }
  
  public scissorType getscissorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new scissorType(paramNode);
  }
  
  public scissorType getscissor() throws Exception {
    return getscissorAt(0);
  }
  
  public void removescissorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor", paramInt);
  }
  
  public void removescissor() {
    removescissorAt(0);
  }
  
  public Node addscissor(scissorType paramscissorType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "scissor", paramscissorType);
  }
  
  public void insertscissorAt(scissorType paramscissorType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scissor", paramInt, paramscissorType);
  }
  
  public void replacescissorAt(scissorType paramscissorType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scissor", paramInt, paramscissorType);
  }
  
  public static int getstencil_maskMinCount() {
    return 1;
  }
  
  public static int getstencil_maskMaxCount() {
    return 1;
  }
  
  public int getstencil_maskCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask");
  }
  
  public boolean hasstencil_mask() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask");
  }
  
  public stencil_maskType newstencil_mask() {
    return new stencil_maskType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask"));
  }
  
  public stencil_maskType getstencil_maskAt(int paramInt) throws Exception {
    return new stencil_maskType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramInt));
  }
  
  public Node getStartingstencil_maskCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask");
  }
  
  public Node getAdvancedstencil_maskCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramNode);
  }
  
  public stencil_maskType getstencil_maskValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_maskType(paramNode);
  }
  
  public stencil_maskType getstencil_mask() throws Exception {
    return getstencil_maskAt(0);
  }
  
  public void removestencil_maskAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramInt);
  }
  
  public void removestencil_mask() {
    removestencil_maskAt(0);
  }
  
  public Node addstencil_mask(stencil_maskType paramstencil_maskType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramstencil_maskType);
  }
  
  public void insertstencil_maskAt(stencil_maskType paramstencil_maskType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramInt, paramstencil_maskType);
  }
  
  public void replacestencil_maskAt(stencil_maskType paramstencil_maskType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramInt, paramstencil_maskType);
  }
  
  public static int getalpha_test_enableMinCount() {
    return 1;
  }
  
  public static int getalpha_test_enableMaxCount() {
    return 1;
  }
  
  public int getalpha_test_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable");
  }
  
  public boolean hasalpha_test_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable");
  }
  
  public alpha_test_enableType newalpha_test_enable() {
    return new alpha_test_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable"));
  }
  
  public alpha_test_enableType getalpha_test_enableAt(int paramInt) throws Exception {
    return new alpha_test_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramInt));
  }
  
  public Node getStartingalpha_test_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable");
  }
  
  public Node getAdvancedalpha_test_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramNode);
  }
  
  public alpha_test_enableType getalpha_test_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new alpha_test_enableType(paramNode);
  }
  
  public alpha_test_enableType getalpha_test_enable() throws Exception {
    return getalpha_test_enableAt(0);
  }
  
  public void removealpha_test_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramInt);
  }
  
  public void removealpha_test_enable() {
    removealpha_test_enableAt(0);
  }
  
  public Node addalpha_test_enable(alpha_test_enableType paramalpha_test_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramalpha_test_enableType);
  }
  
  public void insertalpha_test_enableAt(alpha_test_enableType paramalpha_test_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramInt, paramalpha_test_enableType);
  }
  
  public void replacealpha_test_enableAt(alpha_test_enableType paramalpha_test_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramInt, paramalpha_test_enableType);
  }
  
  public static int getauto_normal_enableMinCount() {
    return 1;
  }
  
  public static int getauto_normal_enableMaxCount() {
    return 1;
  }
  
  public int getauto_normal_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable");
  }
  
  public boolean hasauto_normal_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable");
  }
  
  public auto_normal_enableType newauto_normal_enable() {
    return new auto_normal_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable"));
  }
  
  public auto_normal_enableType getauto_normal_enableAt(int paramInt) throws Exception {
    return new auto_normal_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable", paramInt));
  }
  
  public Node getStartingauto_normal_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable");
  }
  
  public Node getAdvancedauto_normal_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable", paramNode);
  }
  
  public auto_normal_enableType getauto_normal_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new auto_normal_enableType(paramNode);
  }
  
  public auto_normal_enableType getauto_normal_enable() throws Exception {
    return getauto_normal_enableAt(0);
  }
  
  public void removeauto_normal_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable", paramInt);
  }
  
  public void removeauto_normal_enable() {
    removeauto_normal_enableAt(0);
  }
  
  public Node addauto_normal_enable(auto_normal_enableType paramauto_normal_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable", paramauto_normal_enableType);
  }
  
  public void insertauto_normal_enableAt(auto_normal_enableType paramauto_normal_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable", paramInt, paramauto_normal_enableType);
  }
  
  public void replaceauto_normal_enableAt(auto_normal_enableType paramauto_normal_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "auto_normal_enable", paramInt, paramauto_normal_enableType);
  }
  
  public static int getblend_enableMinCount() {
    return 1;
  }
  
  public static int getblend_enableMaxCount() {
    return 1;
  }
  
  public int getblend_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable");
  }
  
  public boolean hasblend_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable");
  }
  
  public blend_enableType newblend_enable() {
    return new blend_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "blend_enable"));
  }
  
  public blend_enableType getblend_enableAt(int paramInt) throws Exception {
    return new blend_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramInt));
  }
  
  public Node getStartingblend_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable");
  }
  
  public Node getAdvancedblend_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramNode);
  }
  
  public blend_enableType getblend_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new blend_enableType(paramNode);
  }
  
  public blend_enableType getblend_enable() throws Exception {
    return getblend_enableAt(0);
  }
  
  public void removeblend_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramInt);
  }
  
  public void removeblend_enable() {
    removeblend_enableAt(0);
  }
  
  public Node addblend_enable(blend_enableType paramblend_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramblend_enableType);
  }
  
  public void insertblend_enableAt(blend_enableType paramblend_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramInt, paramblend_enableType);
  }
  
  public void replaceblend_enableAt(blend_enableType paramblend_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramInt, paramblend_enableType);
  }
  
  public static int getcolor_logic_op_enableMinCount() {
    return 1;
  }
  
  public static int getcolor_logic_op_enableMaxCount() {
    return 1;
  }
  
  public int getcolor_logic_op_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable");
  }
  
  public boolean hascolor_logic_op_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable");
  }
  
  public color_logic_op_enableType newcolor_logic_op_enable() {
    return new color_logic_op_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable"));
  }
  
  public color_logic_op_enableType getcolor_logic_op_enableAt(int paramInt) throws Exception {
    return new color_logic_op_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramInt));
  }
  
  public Node getStartingcolor_logic_op_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable");
  }
  
  public Node getAdvancedcolor_logic_op_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramNode);
  }
  
  public color_logic_op_enableType getcolor_logic_op_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new color_logic_op_enableType(paramNode);
  }
  
  public color_logic_op_enableType getcolor_logic_op_enable() throws Exception {
    return getcolor_logic_op_enableAt(0);
  }
  
  public void removecolor_logic_op_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramInt);
  }
  
  public void removecolor_logic_op_enable() {
    removecolor_logic_op_enableAt(0);
  }
  
  public Node addcolor_logic_op_enable(color_logic_op_enableType paramcolor_logic_op_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramcolor_logic_op_enableType);
  }
  
  public void insertcolor_logic_op_enableAt(color_logic_op_enableType paramcolor_logic_op_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramInt, paramcolor_logic_op_enableType);
  }
  
  public void replacecolor_logic_op_enableAt(color_logic_op_enableType paramcolor_logic_op_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramInt, paramcolor_logic_op_enableType);
  }
  
  public static int getcolor_material_enableMinCount() {
    return 1;
  }
  
  public static int getcolor_material_enableMaxCount() {
    return 1;
  }
  
  public int getcolor_material_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable");
  }
  
  public boolean hascolor_material_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable");
  }
  
  public color_material_enableType newcolor_material_enable() {
    return new color_material_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color_material_enable"));
  }
  
  public color_material_enableType getcolor_material_enableAt(int paramInt) throws Exception {
    return new color_material_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramInt));
  }
  
  public Node getStartingcolor_material_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable");
  }
  
  public Node getAdvancedcolor_material_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramNode);
  }
  
  public color_material_enableType getcolor_material_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new color_material_enableType(paramNode);
  }
  
  public color_material_enableType getcolor_material_enable() throws Exception {
    return getcolor_material_enableAt(0);
  }
  
  public void removecolor_material_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramInt);
  }
  
  public void removecolor_material_enable() {
    removecolor_material_enableAt(0);
  }
  
  public Node addcolor_material_enable(color_material_enableType paramcolor_material_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramcolor_material_enableType);
  }
  
  public void insertcolor_material_enableAt(color_material_enableType paramcolor_material_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramInt, paramcolor_material_enableType);
  }
  
  public void replacecolor_material_enableAt(color_material_enableType paramcolor_material_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramInt, paramcolor_material_enableType);
  }
  
  public static int getcull_face_enableMinCount() {
    return 1;
  }
  
  public static int getcull_face_enableMaxCount() {
    return 1;
  }
  
  public int getcull_face_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable");
  }
  
  public boolean hascull_face_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable");
  }
  
  public cull_face_enableType newcull_face_enable() {
    return new cull_face_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable"));
  }
  
  public cull_face_enableType getcull_face_enableAt(int paramInt) throws Exception {
    return new cull_face_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramInt));
  }
  
  public Node getStartingcull_face_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable");
  }
  
  public Node getAdvancedcull_face_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramNode);
  }
  
  public cull_face_enableType getcull_face_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new cull_face_enableType(paramNode);
  }
  
  public cull_face_enableType getcull_face_enable() throws Exception {
    return getcull_face_enableAt(0);
  }
  
  public void removecull_face_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramInt);
  }
  
  public void removecull_face_enable() {
    removecull_face_enableAt(0);
  }
  
  public Node addcull_face_enable(cull_face_enableType paramcull_face_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramcull_face_enableType);
  }
  
  public void insertcull_face_enableAt(cull_face_enableType paramcull_face_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramInt, paramcull_face_enableType);
  }
  
  public void replacecull_face_enableAt(cull_face_enableType paramcull_face_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramInt, paramcull_face_enableType);
  }
  
  public static int getdepth_bounds_enableMinCount() {
    return 1;
  }
  
  public static int getdepth_bounds_enableMaxCount() {
    return 1;
  }
  
  public int getdepth_bounds_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable");
  }
  
  public boolean hasdepth_bounds_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable");
  }
  
  public depth_bounds_enableType newdepth_bounds_enable() {
    return new depth_bounds_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable"));
  }
  
  public depth_bounds_enableType getdepth_bounds_enableAt(int paramInt) throws Exception {
    return new depth_bounds_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable", paramInt));
  }
  
  public Node getStartingdepth_bounds_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable");
  }
  
  public Node getAdvanceddepth_bounds_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable", paramNode);
  }
  
  public depth_bounds_enableType getdepth_bounds_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_bounds_enableType(paramNode);
  }
  
  public depth_bounds_enableType getdepth_bounds_enable() throws Exception {
    return getdepth_bounds_enableAt(0);
  }
  
  public void removedepth_bounds_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable", paramInt);
  }
  
  public void removedepth_bounds_enable() {
    removedepth_bounds_enableAt(0);
  }
  
  public Node adddepth_bounds_enable(depth_bounds_enableType paramdepth_bounds_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable", paramdepth_bounds_enableType);
  }
  
  public void insertdepth_bounds_enableAt(depth_bounds_enableType paramdepth_bounds_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable", paramInt, paramdepth_bounds_enableType);
  }
  
  public void replacedepth_bounds_enableAt(depth_bounds_enableType paramdepth_bounds_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_bounds_enable", paramInt, paramdepth_bounds_enableType);
  }
  
  public static int getdepth_clamp_enableMinCount() {
    return 1;
  }
  
  public static int getdepth_clamp_enableMaxCount() {
    return 1;
  }
  
  public int getdepth_clamp_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable");
  }
  
  public boolean hasdepth_clamp_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable");
  }
  
  public depth_clamp_enableType newdepth_clamp_enable() {
    return new depth_clamp_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable"));
  }
  
  public depth_clamp_enableType getdepth_clamp_enableAt(int paramInt) throws Exception {
    return new depth_clamp_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable", paramInt));
  }
  
  public Node getStartingdepth_clamp_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable");
  }
  
  public Node getAdvanceddepth_clamp_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable", paramNode);
  }
  
  public depth_clamp_enableType getdepth_clamp_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_clamp_enableType(paramNode);
  }
  
  public depth_clamp_enableType getdepth_clamp_enable() throws Exception {
    return getdepth_clamp_enableAt(0);
  }
  
  public void removedepth_clamp_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable", paramInt);
  }
  
  public void removedepth_clamp_enable() {
    removedepth_clamp_enableAt(0);
  }
  
  public Node adddepth_clamp_enable(depth_clamp_enableType paramdepth_clamp_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable", paramdepth_clamp_enableType);
  }
  
  public void insertdepth_clamp_enableAt(depth_clamp_enableType paramdepth_clamp_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable", paramInt, paramdepth_clamp_enableType);
  }
  
  public void replacedepth_clamp_enableAt(depth_clamp_enableType paramdepth_clamp_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_clamp_enable", paramInt, paramdepth_clamp_enableType);
  }
  
  public static int getdepth_test_enableMinCount() {
    return 1;
  }
  
  public static int getdepth_test_enableMaxCount() {
    return 1;
  }
  
  public int getdepth_test_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable");
  }
  
  public boolean hasdepth_test_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable");
  }
  
  public depth_test_enableType newdepth_test_enable() {
    return new depth_test_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable"));
  }
  
  public depth_test_enableType getdepth_test_enableAt(int paramInt) throws Exception {
    return new depth_test_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramInt));
  }
  
  public Node getStartingdepth_test_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable");
  }
  
  public Node getAdvanceddepth_test_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramNode);
  }
  
  public depth_test_enableType getdepth_test_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_test_enableType(paramNode);
  }
  
  public depth_test_enableType getdepth_test_enable() throws Exception {
    return getdepth_test_enableAt(0);
  }
  
  public void removedepth_test_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramInt);
  }
  
  public void removedepth_test_enable() {
    removedepth_test_enableAt(0);
  }
  
  public Node adddepth_test_enable(depth_test_enableType paramdepth_test_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramdepth_test_enableType);
  }
  
  public void insertdepth_test_enableAt(depth_test_enableType paramdepth_test_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramInt, paramdepth_test_enableType);
  }
  
  public void replacedepth_test_enableAt(depth_test_enableType paramdepth_test_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramInt, paramdepth_test_enableType);
  }
  
  public static int getdither_enableMinCount() {
    return 1;
  }
  
  public static int getdither_enableMaxCount() {
    return 1;
  }
  
  public int getdither_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable");
  }
  
  public boolean hasdither_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable");
  }
  
  public dither_enableType newdither_enable() {
    return new dither_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "dither_enable"));
  }
  
  public dither_enableType getdither_enableAt(int paramInt) throws Exception {
    return new dither_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramInt));
  }
  
  public Node getStartingdither_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable");
  }
  
  public Node getAdvanceddither_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramNode);
  }
  
  public dither_enableType getdither_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new dither_enableType(paramNode);
  }
  
  public dither_enableType getdither_enable() throws Exception {
    return getdither_enableAt(0);
  }
  
  public void removedither_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramInt);
  }
  
  public void removedither_enable() {
    removedither_enableAt(0);
  }
  
  public Node adddither_enable(dither_enableType paramdither_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramdither_enableType);
  }
  
  public void insertdither_enableAt(dither_enableType paramdither_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramInt, paramdither_enableType);
  }
  
  public void replacedither_enableAt(dither_enableType paramdither_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramInt, paramdither_enableType);
  }
  
  public static int getfog_enableMinCount() {
    return 1;
  }
  
  public static int getfog_enableMaxCount() {
    return 1;
  }
  
  public int getfog_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable");
  }
  
  public boolean hasfog_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable");
  }
  
  public fog_enableType newfog_enable() {
    return new fog_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_enable"));
  }
  
  public fog_enableType getfog_enableAt(int paramInt) throws Exception {
    return new fog_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramInt));
  }
  
  public Node getStartingfog_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable");
  }
  
  public Node getAdvancedfog_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramNode);
  }
  
  public fog_enableType getfog_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_enableType(paramNode);
  }
  
  public fog_enableType getfog_enable() throws Exception {
    return getfog_enableAt(0);
  }
  
  public void removefog_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramInt);
  }
  
  public void removefog_enable() {
    removefog_enableAt(0);
  }
  
  public Node addfog_enable(fog_enableType paramfog_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramfog_enableType);
  }
  
  public void insertfog_enableAt(fog_enableType paramfog_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramInt, paramfog_enableType);
  }
  
  public void replacefog_enableAt(fog_enableType paramfog_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramInt, paramfog_enableType);
  }
  
  public static int getlight_model_local_viewer_enableMinCount() {
    return 1;
  }
  
  public static int getlight_model_local_viewer_enableMaxCount() {
    return 1;
  }
  
  public int getlight_model_local_viewer_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable");
  }
  
  public boolean haslight_model_local_viewer_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable");
  }
  
  public light_model_local_viewer_enableType newlight_model_local_viewer_enable() {
    return new light_model_local_viewer_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable"));
  }
  
  public light_model_local_viewer_enableType getlight_model_local_viewer_enableAt(int paramInt) throws Exception {
    return new light_model_local_viewer_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable", paramInt));
  }
  
  public Node getStartinglight_model_local_viewer_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable");
  }
  
  public Node getAdvancedlight_model_local_viewer_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable", paramNode);
  }
  
  public light_model_local_viewer_enableType getlight_model_local_viewer_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_model_local_viewer_enableType(paramNode);
  }
  
  public light_model_local_viewer_enableType getlight_model_local_viewer_enable() throws Exception {
    return getlight_model_local_viewer_enableAt(0);
  }
  
  public void removelight_model_local_viewer_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable", paramInt);
  }
  
  public void removelight_model_local_viewer_enable() {
    removelight_model_local_viewer_enableAt(0);
  }
  
  public Node addlight_model_local_viewer_enable(light_model_local_viewer_enableType paramlight_model_local_viewer_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable", paramlight_model_local_viewer_enableType);
  }
  
  public void insertlight_model_local_viewer_enableAt(light_model_local_viewer_enableType paramlight_model_local_viewer_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable", paramInt, paramlight_model_local_viewer_enableType);
  }
  
  public void replacelight_model_local_viewer_enableAt(light_model_local_viewer_enableType paramlight_model_local_viewer_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_local_viewer_enable", paramInt, paramlight_model_local_viewer_enableType);
  }
  
  public static int getlight_model_two_side_enableMinCount() {
    return 1;
  }
  
  public static int getlight_model_two_side_enableMaxCount() {
    return 1;
  }
  
  public int getlight_model_two_side_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable");
  }
  
  public boolean haslight_model_two_side_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable");
  }
  
  public light_model_two_side_enableType newlight_model_two_side_enable() {
    return new light_model_two_side_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable"));
  }
  
  public light_model_two_side_enableType getlight_model_two_side_enableAt(int paramInt) throws Exception {
    return new light_model_two_side_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramInt));
  }
  
  public Node getStartinglight_model_two_side_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable");
  }
  
  public Node getAdvancedlight_model_two_side_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramNode);
  }
  
  public light_model_two_side_enableType getlight_model_two_side_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_model_two_side_enableType(paramNode);
  }
  
  public light_model_two_side_enableType getlight_model_two_side_enable() throws Exception {
    return getlight_model_two_side_enableAt(0);
  }
  
  public void removelight_model_two_side_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramInt);
  }
  
  public void removelight_model_two_side_enable() {
    removelight_model_two_side_enableAt(0);
  }
  
  public Node addlight_model_two_side_enable(light_model_two_side_enableType paramlight_model_two_side_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramlight_model_two_side_enableType);
  }
  
  public void insertlight_model_two_side_enableAt(light_model_two_side_enableType paramlight_model_two_side_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramInt, paramlight_model_two_side_enableType);
  }
  
  public void replacelight_model_two_side_enableAt(light_model_two_side_enableType paramlight_model_two_side_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramInt, paramlight_model_two_side_enableType);
  }
  
  public static int getline_smooth_enableMinCount() {
    return 1;
  }
  
  public static int getline_smooth_enableMaxCount() {
    return 1;
  }
  
  public int getline_smooth_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable");
  }
  
  public boolean hasline_smooth_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable");
  }
  
  public line_smooth_enableType newline_smooth_enable() {
    return new line_smooth_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable"));
  }
  
  public line_smooth_enableType getline_smooth_enableAt(int paramInt) throws Exception {
    return new line_smooth_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramInt));
  }
  
  public Node getStartingline_smooth_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable");
  }
  
  public Node getAdvancedline_smooth_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramNode);
  }
  
  public line_smooth_enableType getline_smooth_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new line_smooth_enableType(paramNode);
  }
  
  public line_smooth_enableType getline_smooth_enable() throws Exception {
    return getline_smooth_enableAt(0);
  }
  
  public void removeline_smooth_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramInt);
  }
  
  public void removeline_smooth_enable() {
    removeline_smooth_enableAt(0);
  }
  
  public Node addline_smooth_enable(line_smooth_enableType paramline_smooth_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramline_smooth_enableType);
  }
  
  public void insertline_smooth_enableAt(line_smooth_enableType paramline_smooth_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramInt, paramline_smooth_enableType);
  }
  
  public void replaceline_smooth_enableAt(line_smooth_enableType paramline_smooth_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramInt, paramline_smooth_enableType);
  }
  
  public static int getline_stipple_enableMinCount() {
    return 1;
  }
  
  public static int getline_stipple_enableMaxCount() {
    return 1;
  }
  
  public int getline_stipple_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable");
  }
  
  public boolean hasline_stipple_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable");
  }
  
  public line_stipple_enableType newline_stipple_enable() {
    return new line_stipple_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable"));
  }
  
  public line_stipple_enableType getline_stipple_enableAt(int paramInt) throws Exception {
    return new line_stipple_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable", paramInt));
  }
  
  public Node getStartingline_stipple_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable");
  }
  
  public Node getAdvancedline_stipple_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable", paramNode);
  }
  
  public line_stipple_enableType getline_stipple_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new line_stipple_enableType(paramNode);
  }
  
  public line_stipple_enableType getline_stipple_enable() throws Exception {
    return getline_stipple_enableAt(0);
  }
  
  public void removeline_stipple_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable", paramInt);
  }
  
  public void removeline_stipple_enable() {
    removeline_stipple_enableAt(0);
  }
  
  public Node addline_stipple_enable(line_stipple_enableType paramline_stipple_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable", paramline_stipple_enableType);
  }
  
  public void insertline_stipple_enableAt(line_stipple_enableType paramline_stipple_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable", paramInt, paramline_stipple_enableType);
  }
  
  public void replaceline_stipple_enableAt(line_stipple_enableType paramline_stipple_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_stipple_enable", paramInt, paramline_stipple_enableType);
  }
  
  public static int getlogic_op_enableMinCount() {
    return 1;
  }
  
  public static int getlogic_op_enableMaxCount() {
    return 1;
  }
  
  public int getlogic_op_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable");
  }
  
  public boolean haslogic_op_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable");
  }
  
  public logic_op_enableType newlogic_op_enable() {
    return new logic_op_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable"));
  }
  
  public logic_op_enableType getlogic_op_enableAt(int paramInt) throws Exception {
    return new logic_op_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable", paramInt));
  }
  
  public Node getStartinglogic_op_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable");
  }
  
  public Node getAdvancedlogic_op_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable", paramNode);
  }
  
  public logic_op_enableType getlogic_op_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new logic_op_enableType(paramNode);
  }
  
  public logic_op_enableType getlogic_op_enable() throws Exception {
    return getlogic_op_enableAt(0);
  }
  
  public void removelogic_op_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable", paramInt);
  }
  
  public void removelogic_op_enable() {
    removelogic_op_enableAt(0);
  }
  
  public Node addlogic_op_enable(logic_op_enableType paramlogic_op_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable", paramlogic_op_enableType);
  }
  
  public void insertlogic_op_enableAt(logic_op_enableType paramlogic_op_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable", paramInt, paramlogic_op_enableType);
  }
  
  public void replacelogic_op_enableAt(logic_op_enableType paramlogic_op_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "logic_op_enable", paramInt, paramlogic_op_enableType);
  }
  
  public static int getmultisample_enableMinCount() {
    return 1;
  }
  
  public static int getmultisample_enableMaxCount() {
    return 1;
  }
  
  public int getmultisample_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable");
  }
  
  public boolean hasmultisample_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable");
  }
  
  public multisample_enableType newmultisample_enable() {
    return new multisample_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "multisample_enable"));
  }
  
  public multisample_enableType getmultisample_enableAt(int paramInt) throws Exception {
    return new multisample_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", paramInt));
  }
  
  public Node getStartingmultisample_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable");
  }
  
  public Node getAdvancedmultisample_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", paramNode);
  }
  
  public multisample_enableType getmultisample_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new multisample_enableType(paramNode);
  }
  
  public multisample_enableType getmultisample_enable() throws Exception {
    return getmultisample_enableAt(0);
  }
  
  public void removemultisample_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", paramInt);
  }
  
  public void removemultisample_enable() {
    removemultisample_enableAt(0);
  }
  
  public Node addmultisample_enable(multisample_enableType parammultisample_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", parammultisample_enableType);
  }
  
  public void insertmultisample_enableAt(multisample_enableType parammultisample_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", paramInt, parammultisample_enableType);
  }
  
  public void replacemultisample_enableAt(multisample_enableType parammultisample_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", paramInt, parammultisample_enableType);
  }
  
  public static int getnormalize_enableMinCount() {
    return 1;
  }
  
  public static int getnormalize_enableMaxCount() {
    return 1;
  }
  
  public int getnormalize_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable");
  }
  
  public boolean hasnormalize_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable");
  }
  
  public normalize_enableType newnormalize_enable() {
    return new normalize_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "normalize_enable"));
  }
  
  public normalize_enableType getnormalize_enableAt(int paramInt) throws Exception {
    return new normalize_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramInt));
  }
  
  public Node getStartingnormalize_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable");
  }
  
  public Node getAdvancednormalize_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramNode);
  }
  
  public normalize_enableType getnormalize_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new normalize_enableType(paramNode);
  }
  
  public normalize_enableType getnormalize_enable() throws Exception {
    return getnormalize_enableAt(0);
  }
  
  public void removenormalize_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramInt);
  }
  
  public void removenormalize_enable() {
    removenormalize_enableAt(0);
  }
  
  public Node addnormalize_enable(normalize_enableType paramnormalize_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramnormalize_enableType);
  }
  
  public void insertnormalize_enableAt(normalize_enableType paramnormalize_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramInt, paramnormalize_enableType);
  }
  
  public void replacenormalize_enableAt(normalize_enableType paramnormalize_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramInt, paramnormalize_enableType);
  }
  
  public static int getpoint_smooth_enableMinCount() {
    return 1;
  }
  
  public static int getpoint_smooth_enableMaxCount() {
    return 1;
  }
  
  public int getpoint_smooth_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable");
  }
  
  public boolean haspoint_smooth_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable");
  }
  
  public point_smooth_enableType newpoint_smooth_enable() {
    return new point_smooth_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable"));
  }
  
  public point_smooth_enableType getpoint_smooth_enableAt(int paramInt) throws Exception {
    return new point_smooth_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", paramInt));
  }
  
  public Node getStartingpoint_smooth_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable");
  }
  
  public Node getAdvancedpoint_smooth_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", paramNode);
  }
  
  public point_smooth_enableType getpoint_smooth_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_smooth_enableType(paramNode);
  }
  
  public point_smooth_enableType getpoint_smooth_enable() throws Exception {
    return getpoint_smooth_enableAt(0);
  }
  
  public void removepoint_smooth_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", paramInt);
  }
  
  public void removepoint_smooth_enable() {
    removepoint_smooth_enableAt(0);
  }
  
  public Node addpoint_smooth_enable(point_smooth_enableType parampoint_smooth_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", parampoint_smooth_enableType);
  }
  
  public void insertpoint_smooth_enableAt(point_smooth_enableType parampoint_smooth_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", paramInt, parampoint_smooth_enableType);
  }
  
  public void replacepoint_smooth_enableAt(point_smooth_enableType parampoint_smooth_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", paramInt, parampoint_smooth_enableType);
  }
  
  public static int getpolygon_offset_fill_enableMinCount() {
    return 1;
  }
  
  public static int getpolygon_offset_fill_enableMaxCount() {
    return 1;
  }
  
  public int getpolygon_offset_fill_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable");
  }
  
  public boolean haspolygon_offset_fill_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable");
  }
  
  public polygon_offset_fill_enableType newpolygon_offset_fill_enable() {
    return new polygon_offset_fill_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable"));
  }
  
  public polygon_offset_fill_enableType getpolygon_offset_fill_enableAt(int paramInt) throws Exception {
    return new polygon_offset_fill_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", paramInt));
  }
  
  public Node getStartingpolygon_offset_fill_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable");
  }
  
  public Node getAdvancedpolygon_offset_fill_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", paramNode);
  }
  
  public polygon_offset_fill_enableType getpolygon_offset_fill_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polygon_offset_fill_enableType(paramNode);
  }
  
  public polygon_offset_fill_enableType getpolygon_offset_fill_enable() throws Exception {
    return getpolygon_offset_fill_enableAt(0);
  }
  
  public void removepolygon_offset_fill_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", paramInt);
  }
  
  public void removepolygon_offset_fill_enable() {
    removepolygon_offset_fill_enableAt(0);
  }
  
  public Node addpolygon_offset_fill_enable(polygon_offset_fill_enableType parampolygon_offset_fill_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", parampolygon_offset_fill_enableType);
  }
  
  public void insertpolygon_offset_fill_enableAt(polygon_offset_fill_enableType parampolygon_offset_fill_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", paramInt, parampolygon_offset_fill_enableType);
  }
  
  public void replacepolygon_offset_fill_enableAt(polygon_offset_fill_enableType parampolygon_offset_fill_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", paramInt, parampolygon_offset_fill_enableType);
  }
  
  public static int getpolygon_offset_line_enableMinCount() {
    return 1;
  }
  
  public static int getpolygon_offset_line_enableMaxCount() {
    return 1;
  }
  
  public int getpolygon_offset_line_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable");
  }
  
  public boolean haspolygon_offset_line_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable");
  }
  
  public polygon_offset_line_enableType newpolygon_offset_line_enable() {
    return new polygon_offset_line_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable"));
  }
  
  public polygon_offset_line_enableType getpolygon_offset_line_enableAt(int paramInt) throws Exception {
    return new polygon_offset_line_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable", paramInt));
  }
  
  public Node getStartingpolygon_offset_line_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable");
  }
  
  public Node getAdvancedpolygon_offset_line_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable", paramNode);
  }
  
  public polygon_offset_line_enableType getpolygon_offset_line_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polygon_offset_line_enableType(paramNode);
  }
  
  public polygon_offset_line_enableType getpolygon_offset_line_enable() throws Exception {
    return getpolygon_offset_line_enableAt(0);
  }
  
  public void removepolygon_offset_line_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable", paramInt);
  }
  
  public void removepolygon_offset_line_enable() {
    removepolygon_offset_line_enableAt(0);
  }
  
  public Node addpolygon_offset_line_enable(polygon_offset_line_enableType parampolygon_offset_line_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable", parampolygon_offset_line_enableType);
  }
  
  public void insertpolygon_offset_line_enableAt(polygon_offset_line_enableType parampolygon_offset_line_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable", paramInt, parampolygon_offset_line_enableType);
  }
  
  public void replacepolygon_offset_line_enableAt(polygon_offset_line_enableType parampolygon_offset_line_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_line_enable", paramInt, parampolygon_offset_line_enableType);
  }
  
  public static int getpolygon_offset_point_enableMinCount() {
    return 1;
  }
  
  public static int getpolygon_offset_point_enableMaxCount() {
    return 1;
  }
  
  public int getpolygon_offset_point_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable");
  }
  
  public boolean haspolygon_offset_point_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable");
  }
  
  public polygon_offset_point_enableType newpolygon_offset_point_enable() {
    return new polygon_offset_point_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable"));
  }
  
  public polygon_offset_point_enableType getpolygon_offset_point_enableAt(int paramInt) throws Exception {
    return new polygon_offset_point_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable", paramInt));
  }
  
  public Node getStartingpolygon_offset_point_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable");
  }
  
  public Node getAdvancedpolygon_offset_point_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable", paramNode);
  }
  
  public polygon_offset_point_enableType getpolygon_offset_point_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polygon_offset_point_enableType(paramNode);
  }
  
  public polygon_offset_point_enableType getpolygon_offset_point_enable() throws Exception {
    return getpolygon_offset_point_enableAt(0);
  }
  
  public void removepolygon_offset_point_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable", paramInt);
  }
  
  public void removepolygon_offset_point_enable() {
    removepolygon_offset_point_enableAt(0);
  }
  
  public Node addpolygon_offset_point_enable(polygon_offset_point_enableType parampolygon_offset_point_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable", parampolygon_offset_point_enableType);
  }
  
  public void insertpolygon_offset_point_enableAt(polygon_offset_point_enableType parampolygon_offset_point_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable", paramInt, parampolygon_offset_point_enableType);
  }
  
  public void replacepolygon_offset_point_enableAt(polygon_offset_point_enableType parampolygon_offset_point_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_point_enable", paramInt, parampolygon_offset_point_enableType);
  }
  
  public static int getpolygon_smooth_enableMinCount() {
    return 1;
  }
  
  public static int getpolygon_smooth_enableMaxCount() {
    return 1;
  }
  
  public int getpolygon_smooth_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable");
  }
  
  public boolean haspolygon_smooth_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable");
  }
  
  public polygon_smooth_enableType newpolygon_smooth_enable() {
    return new polygon_smooth_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable"));
  }
  
  public polygon_smooth_enableType getpolygon_smooth_enableAt(int paramInt) throws Exception {
    return new polygon_smooth_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable", paramInt));
  }
  
  public Node getStartingpolygon_smooth_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable");
  }
  
  public Node getAdvancedpolygon_smooth_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable", paramNode);
  }
  
  public polygon_smooth_enableType getpolygon_smooth_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polygon_smooth_enableType(paramNode);
  }
  
  public polygon_smooth_enableType getpolygon_smooth_enable() throws Exception {
    return getpolygon_smooth_enableAt(0);
  }
  
  public void removepolygon_smooth_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable", paramInt);
  }
  
  public void removepolygon_smooth_enable() {
    removepolygon_smooth_enableAt(0);
  }
  
  public Node addpolygon_smooth_enable(polygon_smooth_enableType parampolygon_smooth_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable", parampolygon_smooth_enableType);
  }
  
  public void insertpolygon_smooth_enableAt(polygon_smooth_enableType parampolygon_smooth_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable", paramInt, parampolygon_smooth_enableType);
  }
  
  public void replacepolygon_smooth_enableAt(polygon_smooth_enableType parampolygon_smooth_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_smooth_enable", paramInt, parampolygon_smooth_enableType);
  }
  
  public static int getpolygon_stipple_enableMinCount() {
    return 1;
  }
  
  public static int getpolygon_stipple_enableMaxCount() {
    return 1;
  }
  
  public int getpolygon_stipple_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable");
  }
  
  public boolean haspolygon_stipple_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable");
  }
  
  public polygon_stipple_enableType newpolygon_stipple_enable() {
    return new polygon_stipple_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable"));
  }
  
  public polygon_stipple_enableType getpolygon_stipple_enableAt(int paramInt) throws Exception {
    return new polygon_stipple_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable", paramInt));
  }
  
  public Node getStartingpolygon_stipple_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable");
  }
  
  public Node getAdvancedpolygon_stipple_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable", paramNode);
  }
  
  public polygon_stipple_enableType getpolygon_stipple_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polygon_stipple_enableType(paramNode);
  }
  
  public polygon_stipple_enableType getpolygon_stipple_enable() throws Exception {
    return getpolygon_stipple_enableAt(0);
  }
  
  public void removepolygon_stipple_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable", paramInt);
  }
  
  public void removepolygon_stipple_enable() {
    removepolygon_stipple_enableAt(0);
  }
  
  public Node addpolygon_stipple_enable(polygon_stipple_enableType parampolygon_stipple_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable", parampolygon_stipple_enableType);
  }
  
  public void insertpolygon_stipple_enableAt(polygon_stipple_enableType parampolygon_stipple_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable", paramInt, parampolygon_stipple_enableType);
  }
  
  public void replacepolygon_stipple_enableAt(polygon_stipple_enableType parampolygon_stipple_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_stipple_enable", paramInt, parampolygon_stipple_enableType);
  }
  
  public static int getrescale_normal_enableMinCount() {
    return 1;
  }
  
  public static int getrescale_normal_enableMaxCount() {
    return 1;
  }
  
  public int getrescale_normal_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable");
  }
  
  public boolean hasrescale_normal_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable");
  }
  
  public rescale_normal_enableType newrescale_normal_enable() {
    return new rescale_normal_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable"));
  }
  
  public rescale_normal_enableType getrescale_normal_enableAt(int paramInt) throws Exception {
    return new rescale_normal_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramInt));
  }
  
  public Node getStartingrescale_normal_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable");
  }
  
  public Node getAdvancedrescale_normal_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramNode);
  }
  
  public rescale_normal_enableType getrescale_normal_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new rescale_normal_enableType(paramNode);
  }
  
  public rescale_normal_enableType getrescale_normal_enable() throws Exception {
    return getrescale_normal_enableAt(0);
  }
  
  public void removerescale_normal_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramInt);
  }
  
  public void removerescale_normal_enable() {
    removerescale_normal_enableAt(0);
  }
  
  public Node addrescale_normal_enable(rescale_normal_enableType paramrescale_normal_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramrescale_normal_enableType);
  }
  
  public void insertrescale_normal_enableAt(rescale_normal_enableType paramrescale_normal_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramInt, paramrescale_normal_enableType);
  }
  
  public void replacerescale_normal_enableAt(rescale_normal_enableType paramrescale_normal_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramInt, paramrescale_normal_enableType);
  }
  
  public static int getsample_alpha_to_coverage_enableMinCount() {
    return 1;
  }
  
  public static int getsample_alpha_to_coverage_enableMaxCount() {
    return 1;
  }
  
  public int getsample_alpha_to_coverage_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable");
  }
  
  public boolean hassample_alpha_to_coverage_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable");
  }
  
  public sample_alpha_to_coverage_enableType newsample_alpha_to_coverage_enable() {
    return new sample_alpha_to_coverage_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable"));
  }
  
  public sample_alpha_to_coverage_enableType getsample_alpha_to_coverage_enableAt(int paramInt) throws Exception {
    return new sample_alpha_to_coverage_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramInt));
  }
  
  public Node getStartingsample_alpha_to_coverage_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable");
  }
  
  public Node getAdvancedsample_alpha_to_coverage_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramNode);
  }
  
  public sample_alpha_to_coverage_enableType getsample_alpha_to_coverage_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sample_alpha_to_coverage_enableType(paramNode);
  }
  
  public sample_alpha_to_coverage_enableType getsample_alpha_to_coverage_enable() throws Exception {
    return getsample_alpha_to_coverage_enableAt(0);
  }
  
  public void removesample_alpha_to_coverage_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramInt);
  }
  
  public void removesample_alpha_to_coverage_enable() {
    removesample_alpha_to_coverage_enableAt(0);
  }
  
  public Node addsample_alpha_to_coverage_enable(sample_alpha_to_coverage_enableType paramsample_alpha_to_coverage_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramsample_alpha_to_coverage_enableType);
  }
  
  public void insertsample_alpha_to_coverage_enableAt(sample_alpha_to_coverage_enableType paramsample_alpha_to_coverage_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramInt, paramsample_alpha_to_coverage_enableType);
  }
  
  public void replacesample_alpha_to_coverage_enableAt(sample_alpha_to_coverage_enableType paramsample_alpha_to_coverage_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramInt, paramsample_alpha_to_coverage_enableType);
  }
  
  public static int getsample_alpha_to_one_enableMinCount() {
    return 1;
  }
  
  public static int getsample_alpha_to_one_enableMaxCount() {
    return 1;
  }
  
  public int getsample_alpha_to_one_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable");
  }
  
  public boolean hassample_alpha_to_one_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable");
  }
  
  public sample_alpha_to_one_enableType newsample_alpha_to_one_enable() {
    return new sample_alpha_to_one_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable"));
  }
  
  public sample_alpha_to_one_enableType getsample_alpha_to_one_enableAt(int paramInt) throws Exception {
    return new sample_alpha_to_one_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramInt));
  }
  
  public Node getStartingsample_alpha_to_one_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable");
  }
  
  public Node getAdvancedsample_alpha_to_one_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramNode);
  }
  
  public sample_alpha_to_one_enableType getsample_alpha_to_one_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sample_alpha_to_one_enableType(paramNode);
  }
  
  public sample_alpha_to_one_enableType getsample_alpha_to_one_enable() throws Exception {
    return getsample_alpha_to_one_enableAt(0);
  }
  
  public void removesample_alpha_to_one_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramInt);
  }
  
  public void removesample_alpha_to_one_enable() {
    removesample_alpha_to_one_enableAt(0);
  }
  
  public Node addsample_alpha_to_one_enable(sample_alpha_to_one_enableType paramsample_alpha_to_one_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramsample_alpha_to_one_enableType);
  }
  
  public void insertsample_alpha_to_one_enableAt(sample_alpha_to_one_enableType paramsample_alpha_to_one_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramInt, paramsample_alpha_to_one_enableType);
  }
  
  public void replacesample_alpha_to_one_enableAt(sample_alpha_to_one_enableType paramsample_alpha_to_one_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramInt, paramsample_alpha_to_one_enableType);
  }
  
  public static int getsample_coverage_enableMinCount() {
    return 1;
  }
  
  public static int getsample_coverage_enableMaxCount() {
    return 1;
  }
  
  public int getsample_coverage_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable");
  }
  
  public boolean hassample_coverage_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable");
  }
  
  public sample_coverage_enableType newsample_coverage_enable() {
    return new sample_coverage_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable"));
  }
  
  public sample_coverage_enableType getsample_coverage_enableAt(int paramInt) throws Exception {
    return new sample_coverage_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramInt));
  }
  
  public Node getStartingsample_coverage_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable");
  }
  
  public Node getAdvancedsample_coverage_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramNode);
  }
  
  public sample_coverage_enableType getsample_coverage_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sample_coverage_enableType(paramNode);
  }
  
  public sample_coverage_enableType getsample_coverage_enable() throws Exception {
    return getsample_coverage_enableAt(0);
  }
  
  public void removesample_coverage_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramInt);
  }
  
  public void removesample_coverage_enable() {
    removesample_coverage_enableAt(0);
  }
  
  public Node addsample_coverage_enable(sample_coverage_enableType paramsample_coverage_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramsample_coverage_enableType);
  }
  
  public void insertsample_coverage_enableAt(sample_coverage_enableType paramsample_coverage_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramInt, paramsample_coverage_enableType);
  }
  
  public void replacesample_coverage_enableAt(sample_coverage_enableType paramsample_coverage_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramInt, paramsample_coverage_enableType);
  }
  
  public static int getscissor_test_enableMinCount() {
    return 1;
  }
  
  public static int getscissor_test_enableMaxCount() {
    return 1;
  }
  
  public int getscissor_test_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable");
  }
  
  public boolean hasscissor_test_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable");
  }
  
  public scissor_test_enableType newscissor_test_enable() {
    return new scissor_test_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable"));
  }
  
  public scissor_test_enableType getscissor_test_enableAt(int paramInt) throws Exception {
    return new scissor_test_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramInt));
  }
  
  public Node getStartingscissor_test_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable");
  }
  
  public Node getAdvancedscissor_test_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramNode);
  }
  
  public scissor_test_enableType getscissor_test_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new scissor_test_enableType(paramNode);
  }
  
  public scissor_test_enableType getscissor_test_enable() throws Exception {
    return getscissor_test_enableAt(0);
  }
  
  public void removescissor_test_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramInt);
  }
  
  public void removescissor_test_enable() {
    removescissor_test_enableAt(0);
  }
  
  public Node addscissor_test_enable(scissor_test_enableType paramscissor_test_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramscissor_test_enableType);
  }
  
  public void insertscissor_test_enableAt(scissor_test_enableType paramscissor_test_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramInt, paramscissor_test_enableType);
  }
  
  public void replacescissor_test_enableAt(scissor_test_enableType paramscissor_test_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramInt, paramscissor_test_enableType);
  }
  
  public static int getstencil_test_enableMinCount() {
    return 1;
  }
  
  public static int getstencil_test_enableMaxCount() {
    return 1;
  }
  
  public int getstencil_test_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable");
  }
  
  public boolean hasstencil_test_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable");
  }
  
  public stencil_test_enableType newstencil_test_enable() {
    return new stencil_test_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable"));
  }
  
  public stencil_test_enableType getstencil_test_enableAt(int paramInt) throws Exception {
    return new stencil_test_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramInt));
  }
  
  public Node getStartingstencil_test_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable");
  }
  
  public Node getAdvancedstencil_test_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramNode);
  }
  
  public stencil_test_enableType getstencil_test_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_test_enableType(paramNode);
  }
  
  public stencil_test_enableType getstencil_test_enable() throws Exception {
    return getstencil_test_enableAt(0);
  }
  
  public void removestencil_test_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramInt);
  }
  
  public void removestencil_test_enable() {
    removestencil_test_enableAt(0);
  }
  
  public Node addstencil_test_enable(stencil_test_enableType paramstencil_test_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramstencil_test_enableType);
  }
  
  public void insertstencil_test_enableAt(stencil_test_enableType paramstencil_test_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramInt, paramstencil_test_enableType);
  }
  
  public void replacestencil_test_enableAt(stencil_test_enableType paramstencil_test_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramInt, paramstencil_test_enableType);
  }
  
  public static int getshaderMinCount() {
    return 1;
  }
  
  public static int getshaderMaxCount() {
    return 1;
  }
  
  public int getshaderCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "shader");
  }
  
  public boolean hasshader() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shader");
  }
  
  public shaderType2 newshader() {
    return new shaderType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "shader"));
  }
  
  public shaderType2 getshaderAt(int paramInt) throws Exception {
    return new shaderType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shader", paramInt));
  }
  
  public Node getStartingshaderCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shader");
  }
  
  public Node getAdvancedshaderCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shader", paramNode);
  }
  
  public shaderType2 getshaderValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new shaderType2(paramNode);
  }
  
  public shaderType2 getshader() throws Exception {
    return getshaderAt(0);
  }
  
  public void removeshaderAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shader", paramInt);
  }
  
  public void removeshader() {
    removeshaderAt(0);
  }
  
  public Node addshader(shaderType2 paramshaderType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "shader", paramshaderType2);
  }
  
  public void insertshaderAt(shaderType2 paramshaderType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shader", paramInt, paramshaderType2);
  }
  
  public void replaceshaderAt(shaderType2 paramshaderType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shader", paramInt, paramshaderType2);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\passType3.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */