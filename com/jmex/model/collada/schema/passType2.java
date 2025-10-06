package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaByte;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class passType2 extends Node {
  public passType2(passType2 parampassType2) {
    super(parampassType2);
  }
  
  public passType2(Node paramNode) {
    super(paramNode);
  }
  
  public passType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public passType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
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
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "draw"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "draw", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func", node)) {
      internalAdjustPrefix(node, true);
      (new alpha_funcType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func", node)) {
      internalAdjustPrefix(node, true);
      (new blend_funcType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color", node)) {
      internalAdjustPrefix(node, true);
      (new clear_colorType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", node)) {
      internalAdjustPrefix(node, true);
      (new clear_stencilType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth", node)) {
      internalAdjustPrefix(node, true);
      (new clear_depthType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane", node)) {
      internalAdjustPrefix(node, true);
      (new clip_planeType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask", node)) {
      internalAdjustPrefix(node, true);
      (new color_maskType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face", node)) {
      internalAdjustPrefix(node, true);
      (new cull_faceType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func", node)) {
      internalAdjustPrefix(node, true);
      (new depth_funcType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask", node)) {
      internalAdjustPrefix(node, true);
      (new depth_maskType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range", node)) {
      internalAdjustPrefix(node, true);
      (new depth_rangeType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color", node)) {
      internalAdjustPrefix(node, true);
      (new fog_colorType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density", node)) {
      internalAdjustPrefix(node, true);
      (new fog_densityType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode", node)) {
      internalAdjustPrefix(node, true);
      (new fog_modeType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start", node)) {
      internalAdjustPrefix(node, true);
      (new fog_startType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end", node)) {
      internalAdjustPrefix(node, true);
      (new fog_endType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face", node)) {
      internalAdjustPrefix(node, true);
      (new front_faceType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline", node)) {
      internalAdjustPrefix(node, true);
      (new texture_pipelineType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op", node)) {
      internalAdjustPrefix(node, true);
      (new logic_opType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient", node)) {
      internalAdjustPrefix(node, true);
      (new light_ambientType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", node)) {
      internalAdjustPrefix(node, true);
      (new light_diffuseType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular", node)) {
      internalAdjustPrefix(node, true);
      (new light_specularType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position", node)) {
      internalAdjustPrefix(node, true);
      (new light_positionType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", node)) {
      internalAdjustPrefix(node, true);
      (new light_constant_attenuationType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation", node)) {
      internalAdjustPrefix(node, true);
      (new light_linear_attenutationType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", node)) {
      internalAdjustPrefix(node, true);
      (new light_quadratic_attenuationType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", node)) {
      internalAdjustPrefix(node, true);
      (new light_spot_cutoffType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", node)) {
      internalAdjustPrefix(node, true);
      (new light_spot_directionType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", node)) {
      internalAdjustPrefix(node, true);
      (new light_spot_exponentType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", node)) {
      internalAdjustPrefix(node, true);
      (new light_model_ambientType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width", node)) {
      internalAdjustPrefix(node, true);
      (new line_widthType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient", node)) {
      internalAdjustPrefix(node, true);
      (new material_ambientType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", node)) {
      internalAdjustPrefix(node, true);
      (new material_diffuseType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission", node)) {
      internalAdjustPrefix(node, true);
      (new material_emissionType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess", node)) {
      internalAdjustPrefix(node, true);
      (new material_shininessType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular", node)) {
      internalAdjustPrefix(node, true);
      (new material_specularType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", node)) {
      internalAdjustPrefix(node, true);
      (new model_view_matrixType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", node)) {
      internalAdjustPrefix(node, true);
      (new point_distance_attenuationType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", node)) {
      internalAdjustPrefix(node, true);
      (new point_fade_threshold_sizeType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size", node)) {
      internalAdjustPrefix(node, true);
      (new point_sizeType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min", node)) {
      internalAdjustPrefix(node, true);
      (new point_size_minType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max", node)) {
      internalAdjustPrefix(node, true);
      (new point_size_maxType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", node)) {
      internalAdjustPrefix(node, true);
      (new polygon_offsetType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", node)) {
      internalAdjustPrefix(node, true);
      (new projection_matrixType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor", node)) {
      internalAdjustPrefix(node, true);
      (new scissorType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model", node)) {
      internalAdjustPrefix(node, true);
      (new shade_modelType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_funcType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_maskType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_opType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", node)) {
      internalAdjustPrefix(node, true);
      (new alpha_test_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable", node)) {
      internalAdjustPrefix(node, true);
      (new blend_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", node)) {
      internalAdjustPrefix(node, true);
      (new clip_plane_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", node)) {
      internalAdjustPrefix(node, true);
      (new color_logic_op_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", node)) {
      internalAdjustPrefix(node, true);
      (new color_material_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", node)) {
      internalAdjustPrefix(node, true);
      (new cull_face_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", node)) {
      internalAdjustPrefix(node, true);
      (new depth_test_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable", node)) {
      internalAdjustPrefix(node, true);
      (new dither_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable", node)) {
      internalAdjustPrefix(node, true);
      (new fog_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable", node)) {
      internalAdjustPrefix(node, true);
      (new texture_pipeline_enableType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable", node)) {
      internalAdjustPrefix(node, true);
      (new light_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", node)) {
      internalAdjustPrefix(node, true);
      (new lighting_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", node)) {
      internalAdjustPrefix(node, true);
      (new light_model_two_side_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", node)) {
      internalAdjustPrefix(node, true);
      (new line_smooth_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", node)) {
      internalAdjustPrefix(node, true);
      (new multisample_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", node)) {
      internalAdjustPrefix(node, true);
      (new normalize_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", node)) {
      internalAdjustPrefix(node, true);
      (new point_smooth_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", node)) {
      internalAdjustPrefix(node, true);
      (new polygon_offset_fill_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", node)) {
      internalAdjustPrefix(node, true);
      (new rescale_normal_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", node)) {
      internalAdjustPrefix(node, true);
      (new sample_alpha_to_coverage_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", node)) {
      internalAdjustPrefix(node, true);
      (new sample_alpha_to_one_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", node)) {
      internalAdjustPrefix(node, true);
      (new sample_coverage_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", node)) {
      internalAdjustPrefix(node, true);
      (new scissor_test_enableType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", node)) {
      internalAdjustPrefix(node, true);
      (new stencil_test_enableType2(node)).adjustPrefix();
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
    return 1;
  }
  
  public int getcolor_targetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target");
  }
  
  public boolean hascolor_target() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target");
  }
  
  public gles_rendertarget_common newcolor_target() {
    return new gles_rendertarget_common();
  }
  
  public gles_rendertarget_common getcolor_targetAt(int paramInt) throws Exception {
    return new gles_rendertarget_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", paramInt)));
  }
  
  public Node getStartingcolor_targetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target");
  }
  
  public Node getAdvancedcolor_targetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", paramNode);
  }
  
  public gles_rendertarget_common getcolor_targetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_rendertarget_common(getDomNodeValue(paramNode));
  }
  
  public gles_rendertarget_common getcolor_target() throws Exception {
    return getcolor_targetAt(0);
  }
  
  public void removecolor_targetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", paramInt);
  }
  
  public void removecolor_target() {
    removecolor_targetAt(0);
  }
  
  public Node addcolor_target(gles_rendertarget_common paramgles_rendertarget_common) {
    return paramgles_rendertarget_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", paramgles_rendertarget_common.toString());
  }
  
  public Node addcolor_target(String paramString) throws Exception {
    return addcolor_target(new gles_rendertarget_common(paramString));
  }
  
  public void insertcolor_targetAt(gles_rendertarget_common paramgles_rendertarget_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", paramInt, paramgles_rendertarget_common.toString());
  }
  
  public void insertcolor_targetAt(String paramString, int paramInt) throws Exception {
    insertcolor_targetAt(new gles_rendertarget_common(paramString), paramInt);
  }
  
  public void replacecolor_targetAt(gles_rendertarget_common paramgles_rendertarget_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_target", paramInt, paramgles_rendertarget_common.toString());
  }
  
  public void replacecolor_targetAt(String paramString, int paramInt) throws Exception {
    replacecolor_targetAt(new gles_rendertarget_common(paramString), paramInt);
  }
  
  public static int getdepth_targetMinCount() {
    return 0;
  }
  
  public static int getdepth_targetMaxCount() {
    return 1;
  }
  
  public int getdepth_targetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target");
  }
  
  public boolean hasdepth_target() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target");
  }
  
  public gles_rendertarget_common newdepth_target() {
    return new gles_rendertarget_common();
  }
  
  public gles_rendertarget_common getdepth_targetAt(int paramInt) throws Exception {
    return new gles_rendertarget_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramInt)));
  }
  
  public Node getStartingdepth_targetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target");
  }
  
  public Node getAdvanceddepth_targetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramNode);
  }
  
  public gles_rendertarget_common getdepth_targetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_rendertarget_common(getDomNodeValue(paramNode));
  }
  
  public gles_rendertarget_common getdepth_target() throws Exception {
    return getdepth_targetAt(0);
  }
  
  public void removedepth_targetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramInt);
  }
  
  public void removedepth_target() {
    removedepth_targetAt(0);
  }
  
  public Node adddepth_target(gles_rendertarget_common paramgles_rendertarget_common) {
    return paramgles_rendertarget_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramgles_rendertarget_common.toString());
  }
  
  public Node adddepth_target(String paramString) throws Exception {
    return adddepth_target(new gles_rendertarget_common(paramString));
  }
  
  public void insertdepth_targetAt(gles_rendertarget_common paramgles_rendertarget_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramInt, paramgles_rendertarget_common.toString());
  }
  
  public void insertdepth_targetAt(String paramString, int paramInt) throws Exception {
    insertdepth_targetAt(new gles_rendertarget_common(paramString), paramInt);
  }
  
  public void replacedepth_targetAt(gles_rendertarget_common paramgles_rendertarget_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_target", paramInt, paramgles_rendertarget_common.toString());
  }
  
  public void replacedepth_targetAt(String paramString, int paramInt) throws Exception {
    replacedepth_targetAt(new gles_rendertarget_common(paramString), paramInt);
  }
  
  public static int getstencil_targetMinCount() {
    return 0;
  }
  
  public static int getstencil_targetMaxCount() {
    return 1;
  }
  
  public int getstencil_targetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target");
  }
  
  public boolean hasstencil_target() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target");
  }
  
  public gles_rendertarget_common newstencil_target() {
    return new gles_rendertarget_common();
  }
  
  public gles_rendertarget_common getstencil_targetAt(int paramInt) throws Exception {
    return new gles_rendertarget_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramInt)));
  }
  
  public Node getStartingstencil_targetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target");
  }
  
  public Node getAdvancedstencil_targetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramNode);
  }
  
  public gles_rendertarget_common getstencil_targetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new gles_rendertarget_common(getDomNodeValue(paramNode));
  }
  
  public gles_rendertarget_common getstencil_target() throws Exception {
    return getstencil_targetAt(0);
  }
  
  public void removestencil_targetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramInt);
  }
  
  public void removestencil_target() {
    removestencil_targetAt(0);
  }
  
  public Node addstencil_target(gles_rendertarget_common paramgles_rendertarget_common) {
    return paramgles_rendertarget_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramgles_rendertarget_common.toString());
  }
  
  public Node addstencil_target(String paramString) throws Exception {
    return addstencil_target(new gles_rendertarget_common(paramString));
  }
  
  public void insertstencil_targetAt(gles_rendertarget_common paramgles_rendertarget_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramInt, paramgles_rendertarget_common.toString());
  }
  
  public void insertstencil_targetAt(String paramString, int paramInt) throws Exception {
    insertstencil_targetAt(new gles_rendertarget_common(paramString), paramInt);
  }
  
  public void replacestencil_targetAt(gles_rendertarget_common paramgles_rendertarget_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_target", paramInt, paramgles_rendertarget_common.toString());
  }
  
  public void replacestencil_targetAt(String paramString, int paramInt) throws Exception {
    replacestencil_targetAt(new gles_rendertarget_common(paramString), paramInt);
  }
  
  public static int getcolor_clearMinCount() {
    return 0;
  }
  
  public static int getcolor_clearMaxCount() {
    return 1;
  }
  
  public int getcolor_clearCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear");
  }
  
  public boolean hascolor_clear() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear");
  }
  
  public fx_color_common newcolor_clear() {
    return new fx_color_common();
  }
  
  public fx_color_common getcolor_clearAt(int paramInt) throws Exception {
    return new fx_color_common(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramInt)));
  }
  
  public Node getStartingcolor_clearCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear");
  }
  
  public Node getAdvancedcolor_clearCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramNode);
  }
  
  public fx_color_common getcolor_clearValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_color_common(getDomNodeValue(paramNode));
  }
  
  public fx_color_common getcolor_clear() throws Exception {
    return getcolor_clearAt(0);
  }
  
  public void removecolor_clearAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramInt);
  }
  
  public void removecolor_clear() {
    removecolor_clearAt(0);
  }
  
  public Node addcolor_clear(fx_color_common paramfx_color_common) {
    return paramfx_color_common.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramfx_color_common.toString());
  }
  
  public Node addcolor_clear(String paramString) throws Exception {
    return addcolor_clear(new fx_color_common(paramString));
  }
  
  public void insertcolor_clearAt(fx_color_common paramfx_color_common, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramInt, paramfx_color_common.toString());
  }
  
  public void insertcolor_clearAt(String paramString, int paramInt) throws Exception {
    insertcolor_clearAt(new fx_color_common(paramString), paramInt);
  }
  
  public void replacecolor_clearAt(fx_color_common paramfx_color_common, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_clear", paramInt, paramfx_color_common.toString());
  }
  
  public void replacecolor_clearAt(String paramString, int paramInt) throws Exception {
    replacecolor_clearAt(new fx_color_common(paramString), paramInt);
  }
  
  public static int getdepth_clearMinCount() {
    return 0;
  }
  
  public static int getdepth_clearMaxCount() {
    return 1;
  }
  
  public int getdepth_clearCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear");
  }
  
  public boolean hasdepth_clear() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear");
  }
  
  public float2 newdepth_clear() {
    return new float2();
  }
  
  public float2 getdepth_clearAt(int paramInt) throws Exception {
    return new float2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramInt)));
  }
  
  public Node getStartingdepth_clearCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear");
  }
  
  public Node getAdvanceddepth_clearCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramNode);
  }
  
  public float2 getdepth_clearValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float2(getDomNodeValue(paramNode));
  }
  
  public float2 getdepth_clear() throws Exception {
    return getdepth_clearAt(0);
  }
  
  public void removedepth_clearAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramInt);
  }
  
  public void removedepth_clear() {
    removedepth_clearAt(0);
  }
  
  public Node adddepth_clear(float2 paramfloat2) {
    return paramfloat2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramfloat2.toString());
  }
  
  public Node adddepth_clear(String paramString) throws Exception {
    return adddepth_clear(new float2(paramString));
  }
  
  public void insertdepth_clearAt(float2 paramfloat2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramInt, paramfloat2.toString());
  }
  
  public void insertdepth_clearAt(String paramString, int paramInt) throws Exception {
    insertdepth_clearAt(new float2(paramString), paramInt);
  }
  
  public void replacedepth_clearAt(float2 paramfloat2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_clear", paramInt, paramfloat2.toString());
  }
  
  public void replacedepth_clearAt(String paramString, int paramInt) throws Exception {
    replacedepth_clearAt(new float2(paramString), paramInt);
  }
  
  public static int getstencil_clearMinCount() {
    return 0;
  }
  
  public static int getstencil_clearMaxCount() {
    return 1;
  }
  
  public int getstencil_clearCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear");
  }
  
  public boolean hasstencil_clear() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear");
  }
  
  public SchemaByte newstencil_clear() {
    return new SchemaByte();
  }
  
  public SchemaByte getstencil_clearAt(int paramInt) throws Exception {
    return new SchemaByte(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramInt)));
  }
  
  public Node getStartingstencil_clearCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear");
  }
  
  public Node getAdvancedstencil_clearCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramNode);
  }
  
  public SchemaByte getstencil_clearValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaByte(getDomNodeValue(paramNode));
  }
  
  public SchemaByte getstencil_clear() throws Exception {
    return getstencil_clearAt(0);
  }
  
  public void removestencil_clearAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramInt);
  }
  
  public void removestencil_clear() {
    removestencil_clearAt(0);
  }
  
  public Node addstencil_clear(SchemaByte paramSchemaByte) {
    return paramSchemaByte.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramSchemaByte.toString());
  }
  
  public Node addstencil_clear(String paramString) throws Exception {
    return addstencil_clear(new SchemaByte(paramString));
  }
  
  public void insertstencil_clearAt(SchemaByte paramSchemaByte, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramInt, paramSchemaByte.toString());
  }
  
  public void insertstencil_clearAt(String paramString, int paramInt) throws Exception {
    insertstencil_clearAt(new SchemaByte(paramString), paramInt);
  }
  
  public void replacestencil_clearAt(SchemaByte paramSchemaByte, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_clear", paramInt, paramSchemaByte.toString());
  }
  
  public void replacestencil_clearAt(String paramString, int paramInt) throws Exception {
    replacestencil_clearAt(new SchemaByte(paramString), paramInt);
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
  
  public alpha_funcType2 newalpha_func() {
    return new alpha_funcType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "alpha_func"));
  }
  
  public alpha_funcType2 getalpha_funcAt(int paramInt) throws Exception {
    return new alpha_funcType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramInt));
  }
  
  public Node getStartingalpha_funcCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func");
  }
  
  public Node getAdvancedalpha_funcCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramNode);
  }
  
  public alpha_funcType2 getalpha_funcValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new alpha_funcType2(paramNode);
  }
  
  public alpha_funcType2 getalpha_func() throws Exception {
    return getalpha_funcAt(0);
  }
  
  public void removealpha_funcAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramInt);
  }
  
  public void removealpha_func() {
    removealpha_funcAt(0);
  }
  
  public Node addalpha_func(alpha_funcType2 paramalpha_funcType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramalpha_funcType2);
  }
  
  public void insertalpha_funcAt(alpha_funcType2 paramalpha_funcType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramInt, paramalpha_funcType2);
  }
  
  public void replacealpha_funcAt(alpha_funcType2 paramalpha_funcType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha_func", paramInt, paramalpha_funcType2);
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
  
  public blend_funcType2 newblend_func() {
    return new blend_funcType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "blend_func"));
  }
  
  public blend_funcType2 getblend_funcAt(int paramInt) throws Exception {
    return new blend_funcType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramInt));
  }
  
  public Node getStartingblend_funcCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func");
  }
  
  public Node getAdvancedblend_funcCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramNode);
  }
  
  public blend_funcType2 getblend_funcValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new blend_funcType2(paramNode);
  }
  
  public blend_funcType2 getblend_func() throws Exception {
    return getblend_funcAt(0);
  }
  
  public void removeblend_funcAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramInt);
  }
  
  public void removeblend_func() {
    removeblend_funcAt(0);
  }
  
  public Node addblend_func(blend_funcType2 paramblend_funcType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramblend_funcType2);
  }
  
  public void insertblend_funcAt(blend_funcType2 paramblend_funcType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramInt, paramblend_funcType2);
  }
  
  public void replaceblend_funcAt(blend_funcType2 paramblend_funcType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_func", paramInt, paramblend_funcType2);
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
  
  public clear_colorType2 newclear_color() {
    return new clear_colorType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "clear_color"));
  }
  
  public clear_colorType2 getclear_colorAt(int paramInt) throws Exception {
    return new clear_colorType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramInt));
  }
  
  public Node getStartingclear_colorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color");
  }
  
  public Node getAdvancedclear_colorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramNode);
  }
  
  public clear_colorType2 getclear_colorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new clear_colorType2(paramNode);
  }
  
  public clear_colorType2 getclear_color() throws Exception {
    return getclear_colorAt(0);
  }
  
  public void removeclear_colorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramInt);
  }
  
  public void removeclear_color() {
    removeclear_colorAt(0);
  }
  
  public Node addclear_color(clear_colorType2 paramclear_colorType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramclear_colorType2);
  }
  
  public void insertclear_colorAt(clear_colorType2 paramclear_colorType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramInt, paramclear_colorType2);
  }
  
  public void replaceclear_colorAt(clear_colorType2 paramclear_colorType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_color", paramInt, paramclear_colorType2);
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
  
  public clear_stencilType2 newclear_stencil() {
    return new clear_stencilType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "clear_stencil"));
  }
  
  public clear_stencilType2 getclear_stencilAt(int paramInt) throws Exception {
    return new clear_stencilType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramInt));
  }
  
  public Node getStartingclear_stencilCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil");
  }
  
  public Node getAdvancedclear_stencilCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramNode);
  }
  
  public clear_stencilType2 getclear_stencilValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new clear_stencilType2(paramNode);
  }
  
  public clear_stencilType2 getclear_stencil() throws Exception {
    return getclear_stencilAt(0);
  }
  
  public void removeclear_stencilAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramInt);
  }
  
  public void removeclear_stencil() {
    removeclear_stencilAt(0);
  }
  
  public Node addclear_stencil(clear_stencilType2 paramclear_stencilType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramclear_stencilType2);
  }
  
  public void insertclear_stencilAt(clear_stencilType2 paramclear_stencilType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramInt, paramclear_stencilType2);
  }
  
  public void replaceclear_stencilAt(clear_stencilType2 paramclear_stencilType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_stencil", paramInt, paramclear_stencilType2);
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
  
  public clear_depthType2 newclear_depth() {
    return new clear_depthType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "clear_depth"));
  }
  
  public clear_depthType2 getclear_depthAt(int paramInt) throws Exception {
    return new clear_depthType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramInt));
  }
  
  public Node getStartingclear_depthCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth");
  }
  
  public Node getAdvancedclear_depthCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramNode);
  }
  
  public clear_depthType2 getclear_depthValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new clear_depthType2(paramNode);
  }
  
  public clear_depthType2 getclear_depth() throws Exception {
    return getclear_depthAt(0);
  }
  
  public void removeclear_depthAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramInt);
  }
  
  public void removeclear_depth() {
    removeclear_depthAt(0);
  }
  
  public Node addclear_depth(clear_depthType2 paramclear_depthType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramclear_depthType2);
  }
  
  public void insertclear_depthAt(clear_depthType2 paramclear_depthType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramInt, paramclear_depthType2);
  }
  
  public void replaceclear_depthAt(clear_depthType2 paramclear_depthType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clear_depth", paramInt, paramclear_depthType2);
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
  
  public clip_planeType2 newclip_plane() {
    return new clip_planeType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "clip_plane"));
  }
  
  public clip_planeType2 getclip_planeAt(int paramInt) throws Exception {
    return new clip_planeType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramInt));
  }
  
  public Node getStartingclip_planeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane");
  }
  
  public Node getAdvancedclip_planeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramNode);
  }
  
  public clip_planeType2 getclip_planeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new clip_planeType2(paramNode);
  }
  
  public clip_planeType2 getclip_plane() throws Exception {
    return getclip_planeAt(0);
  }
  
  public void removeclip_planeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramInt);
  }
  
  public void removeclip_plane() {
    removeclip_planeAt(0);
  }
  
  public Node addclip_plane(clip_planeType2 paramclip_planeType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramclip_planeType2);
  }
  
  public void insertclip_planeAt(clip_planeType2 paramclip_planeType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramInt, paramclip_planeType2);
  }
  
  public void replaceclip_planeAt(clip_planeType2 paramclip_planeType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clip_plane", paramInt, paramclip_planeType2);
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
  
  public color_maskType2 newcolor_mask() {
    return new color_maskType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color_mask"));
  }
  
  public color_maskType2 getcolor_maskAt(int paramInt) throws Exception {
    return new color_maskType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramInt));
  }
  
  public Node getStartingcolor_maskCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask");
  }
  
  public Node getAdvancedcolor_maskCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramNode);
  }
  
  public color_maskType2 getcolor_maskValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new color_maskType2(paramNode);
  }
  
  public color_maskType2 getcolor_mask() throws Exception {
    return getcolor_maskAt(0);
  }
  
  public void removecolor_maskAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramInt);
  }
  
  public void removecolor_mask() {
    removecolor_maskAt(0);
  }
  
  public Node addcolor_mask(color_maskType2 paramcolor_maskType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramcolor_maskType2);
  }
  
  public void insertcolor_maskAt(color_maskType2 paramcolor_maskType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramInt, paramcolor_maskType2);
  }
  
  public void replacecolor_maskAt(color_maskType2 paramcolor_maskType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_mask", paramInt, paramcolor_maskType2);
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
  
  public cull_faceType2 newcull_face() {
    return new cull_faceType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "cull_face"));
  }
  
  public cull_faceType2 getcull_faceAt(int paramInt) throws Exception {
    return new cull_faceType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramInt));
  }
  
  public Node getStartingcull_faceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face");
  }
  
  public Node getAdvancedcull_faceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramNode);
  }
  
  public cull_faceType2 getcull_faceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new cull_faceType2(paramNode);
  }
  
  public cull_faceType2 getcull_face() throws Exception {
    return getcull_faceAt(0);
  }
  
  public void removecull_faceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramInt);
  }
  
  public void removecull_face() {
    removecull_faceAt(0);
  }
  
  public Node addcull_face(cull_faceType2 paramcull_faceType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramcull_faceType2);
  }
  
  public void insertcull_faceAt(cull_faceType2 paramcull_faceType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramInt, paramcull_faceType2);
  }
  
  public void replacecull_faceAt(cull_faceType2 paramcull_faceType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "cull_face", paramInt, paramcull_faceType2);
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
  
  public depth_funcType2 newdepth_func() {
    return new depth_funcType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_func"));
  }
  
  public depth_funcType2 getdepth_funcAt(int paramInt) throws Exception {
    return new depth_funcType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramInt));
  }
  
  public Node getStartingdepth_funcCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func");
  }
  
  public Node getAdvanceddepth_funcCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramNode);
  }
  
  public depth_funcType2 getdepth_funcValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_funcType2(paramNode);
  }
  
  public depth_funcType2 getdepth_func() throws Exception {
    return getdepth_funcAt(0);
  }
  
  public void removedepth_funcAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramInt);
  }
  
  public void removedepth_func() {
    removedepth_funcAt(0);
  }
  
  public Node adddepth_func(depth_funcType2 paramdepth_funcType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramdepth_funcType2);
  }
  
  public void insertdepth_funcAt(depth_funcType2 paramdepth_funcType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramInt, paramdepth_funcType2);
  }
  
  public void replacedepth_funcAt(depth_funcType2 paramdepth_funcType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_func", paramInt, paramdepth_funcType2);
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
  
  public depth_maskType2 newdepth_mask() {
    return new depth_maskType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_mask"));
  }
  
  public depth_maskType2 getdepth_maskAt(int paramInt) throws Exception {
    return new depth_maskType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramInt));
  }
  
  public Node getStartingdepth_maskCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask");
  }
  
  public Node getAdvanceddepth_maskCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramNode);
  }
  
  public depth_maskType2 getdepth_maskValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_maskType2(paramNode);
  }
  
  public depth_maskType2 getdepth_mask() throws Exception {
    return getdepth_maskAt(0);
  }
  
  public void removedepth_maskAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramInt);
  }
  
  public void removedepth_mask() {
    removedepth_maskAt(0);
  }
  
  public Node adddepth_mask(depth_maskType2 paramdepth_maskType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramdepth_maskType2);
  }
  
  public void insertdepth_maskAt(depth_maskType2 paramdepth_maskType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramInt, paramdepth_maskType2);
  }
  
  public void replacedepth_maskAt(depth_maskType2 paramdepth_maskType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_mask", paramInt, paramdepth_maskType2);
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
  
  public depth_rangeType2 newdepth_range() {
    return new depth_rangeType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_range"));
  }
  
  public depth_rangeType2 getdepth_rangeAt(int paramInt) throws Exception {
    return new depth_rangeType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramInt));
  }
  
  public Node getStartingdepth_rangeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range");
  }
  
  public Node getAdvanceddepth_rangeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramNode);
  }
  
  public depth_rangeType2 getdepth_rangeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_rangeType2(paramNode);
  }
  
  public depth_rangeType2 getdepth_range() throws Exception {
    return getdepth_rangeAt(0);
  }
  
  public void removedepth_rangeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramInt);
  }
  
  public void removedepth_range() {
    removedepth_rangeAt(0);
  }
  
  public Node adddepth_range(depth_rangeType2 paramdepth_rangeType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramdepth_rangeType2);
  }
  
  public void insertdepth_rangeAt(depth_rangeType2 paramdepth_rangeType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramInt, paramdepth_rangeType2);
  }
  
  public void replacedepth_rangeAt(depth_rangeType2 paramdepth_rangeType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_range", paramInt, paramdepth_rangeType2);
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
  
  public fog_colorType2 newfog_color() {
    return new fog_colorType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_color"));
  }
  
  public fog_colorType2 getfog_colorAt(int paramInt) throws Exception {
    return new fog_colorType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramInt));
  }
  
  public Node getStartingfog_colorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color");
  }
  
  public Node getAdvancedfog_colorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramNode);
  }
  
  public fog_colorType2 getfog_colorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_colorType2(paramNode);
  }
  
  public fog_colorType2 getfog_color() throws Exception {
    return getfog_colorAt(0);
  }
  
  public void removefog_colorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramInt);
  }
  
  public void removefog_color() {
    removefog_colorAt(0);
  }
  
  public Node addfog_color(fog_colorType2 paramfog_colorType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramfog_colorType2);
  }
  
  public void insertfog_colorAt(fog_colorType2 paramfog_colorType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramInt, paramfog_colorType2);
  }
  
  public void replacefog_colorAt(fog_colorType2 paramfog_colorType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_color", paramInt, paramfog_colorType2);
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
  
  public fog_densityType2 newfog_density() {
    return new fog_densityType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_density"));
  }
  
  public fog_densityType2 getfog_densityAt(int paramInt) throws Exception {
    return new fog_densityType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramInt));
  }
  
  public Node getStartingfog_densityCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density");
  }
  
  public Node getAdvancedfog_densityCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramNode);
  }
  
  public fog_densityType2 getfog_densityValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_densityType2(paramNode);
  }
  
  public fog_densityType2 getfog_density() throws Exception {
    return getfog_densityAt(0);
  }
  
  public void removefog_densityAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramInt);
  }
  
  public void removefog_density() {
    removefog_densityAt(0);
  }
  
  public Node addfog_density(fog_densityType2 paramfog_densityType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramfog_densityType2);
  }
  
  public void insertfog_densityAt(fog_densityType2 paramfog_densityType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramInt, paramfog_densityType2);
  }
  
  public void replacefog_densityAt(fog_densityType2 paramfog_densityType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_density", paramInt, paramfog_densityType2);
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
  
  public fog_modeType2 newfog_mode() {
    return new fog_modeType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_mode"));
  }
  
  public fog_modeType2 getfog_modeAt(int paramInt) throws Exception {
    return new fog_modeType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramInt));
  }
  
  public Node getStartingfog_modeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode");
  }
  
  public Node getAdvancedfog_modeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramNode);
  }
  
  public fog_modeType2 getfog_modeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_modeType2(paramNode);
  }
  
  public fog_modeType2 getfog_mode() throws Exception {
    return getfog_modeAt(0);
  }
  
  public void removefog_modeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramInt);
  }
  
  public void removefog_mode() {
    removefog_modeAt(0);
  }
  
  public Node addfog_mode(fog_modeType2 paramfog_modeType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramfog_modeType2);
  }
  
  public void insertfog_modeAt(fog_modeType2 paramfog_modeType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramInt, paramfog_modeType2);
  }
  
  public void replacefog_modeAt(fog_modeType2 paramfog_modeType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_mode", paramInt, paramfog_modeType2);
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
  
  public fog_startType2 newfog_start() {
    return new fog_startType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_start"));
  }
  
  public fog_startType2 getfog_startAt(int paramInt) throws Exception {
    return new fog_startType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramInt));
  }
  
  public Node getStartingfog_startCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start");
  }
  
  public Node getAdvancedfog_startCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramNode);
  }
  
  public fog_startType2 getfog_startValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_startType2(paramNode);
  }
  
  public fog_startType2 getfog_start() throws Exception {
    return getfog_startAt(0);
  }
  
  public void removefog_startAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramInt);
  }
  
  public void removefog_start() {
    removefog_startAt(0);
  }
  
  public Node addfog_start(fog_startType2 paramfog_startType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramfog_startType2);
  }
  
  public void insertfog_startAt(fog_startType2 paramfog_startType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramInt, paramfog_startType2);
  }
  
  public void replacefog_startAt(fog_startType2 paramfog_startType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_start", paramInt, paramfog_startType2);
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
  
  public fog_endType2 newfog_end() {
    return new fog_endType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_end"));
  }
  
  public fog_endType2 getfog_endAt(int paramInt) throws Exception {
    return new fog_endType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramInt));
  }
  
  public Node getStartingfog_endCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end");
  }
  
  public Node getAdvancedfog_endCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramNode);
  }
  
  public fog_endType2 getfog_endValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_endType2(paramNode);
  }
  
  public fog_endType2 getfog_end() throws Exception {
    return getfog_endAt(0);
  }
  
  public void removefog_endAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramInt);
  }
  
  public void removefog_end() {
    removefog_endAt(0);
  }
  
  public Node addfog_end(fog_endType2 paramfog_endType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramfog_endType2);
  }
  
  public void insertfog_endAt(fog_endType2 paramfog_endType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramInt, paramfog_endType2);
  }
  
  public void replacefog_endAt(fog_endType2 paramfog_endType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_end", paramInt, paramfog_endType2);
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
  
  public front_faceType2 newfront_face() {
    return new front_faceType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "front_face"));
  }
  
  public front_faceType2 getfront_faceAt(int paramInt) throws Exception {
    return new front_faceType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face", paramInt));
  }
  
  public Node getStartingfront_faceCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face");
  }
  
  public Node getAdvancedfront_faceCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face", paramNode);
  }
  
  public front_faceType2 getfront_faceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new front_faceType2(paramNode);
  }
  
  public front_faceType2 getfront_face() throws Exception {
    return getfront_faceAt(0);
  }
  
  public void removefront_faceAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "front_face", paramInt);
  }
  
  public void removefront_face() {
    removefront_faceAt(0);
  }
  
  public Node addfront_face(front_faceType2 paramfront_faceType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "front_face", paramfront_faceType2);
  }
  
  public void insertfront_faceAt(front_faceType2 paramfront_faceType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "front_face", paramInt, paramfront_faceType2);
  }
  
  public void replacefront_faceAt(front_faceType2 paramfront_faceType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "front_face", paramInt, paramfront_faceType2);
  }
  
  public static int gettexture_pipelineMinCount() {
    return 1;
  }
  
  public static int gettexture_pipelineMaxCount() {
    return 1;
  }
  
  public int gettexture_pipelineCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline");
  }
  
  public boolean hastexture_pipeline() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline");
  }
  
  public texture_pipelineType newtexture_pipeline() {
    return new texture_pipelineType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline"));
  }
  
  public texture_pipelineType gettexture_pipelineAt(int paramInt) throws Exception {
    return new texture_pipelineType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline", paramInt));
  }
  
  public Node getStartingtexture_pipelineCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline");
  }
  
  public Node getAdvancedtexture_pipelineCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline", paramNode);
  }
  
  public texture_pipelineType gettexture_pipelineValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texture_pipelineType(paramNode);
  }
  
  public texture_pipelineType gettexture_pipeline() throws Exception {
    return gettexture_pipelineAt(0);
  }
  
  public void removetexture_pipelineAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline", paramInt);
  }
  
  public void removetexture_pipeline() {
    removetexture_pipelineAt(0);
  }
  
  public Node addtexture_pipeline(texture_pipelineType paramtexture_pipelineType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline", paramtexture_pipelineType);
  }
  
  public void inserttexture_pipelineAt(texture_pipelineType paramtexture_pipelineType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline", paramInt, paramtexture_pipelineType);
  }
  
  public void replacetexture_pipelineAt(texture_pipelineType paramtexture_pipelineType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline", paramInt, paramtexture_pipelineType);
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
  
  public logic_opType2 newlogic_op() {
    return new logic_opType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "logic_op"));
  }
  
  public logic_opType2 getlogic_opAt(int paramInt) throws Exception {
    return new logic_opType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramInt));
  }
  
  public Node getStartinglogic_opCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op");
  }
  
  public Node getAdvancedlogic_opCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramNode);
  }
  
  public logic_opType2 getlogic_opValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new logic_opType2(paramNode);
  }
  
  public logic_opType2 getlogic_op() throws Exception {
    return getlogic_opAt(0);
  }
  
  public void removelogic_opAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramInt);
  }
  
  public void removelogic_op() {
    removelogic_opAt(0);
  }
  
  public Node addlogic_op(logic_opType2 paramlogic_opType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramlogic_opType2);
  }
  
  public void insertlogic_opAt(logic_opType2 paramlogic_opType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramInt, paramlogic_opType2);
  }
  
  public void replacelogic_opAt(logic_opType2 paramlogic_opType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "logic_op", paramInt, paramlogic_opType2);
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
  
  public light_ambientType2 newlight_ambient() {
    return new light_ambientType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_ambient"));
  }
  
  public light_ambientType2 getlight_ambientAt(int paramInt) throws Exception {
    return new light_ambientType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramInt));
  }
  
  public Node getStartinglight_ambientCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient");
  }
  
  public Node getAdvancedlight_ambientCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramNode);
  }
  
  public light_ambientType2 getlight_ambientValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_ambientType2(paramNode);
  }
  
  public light_ambientType2 getlight_ambient() throws Exception {
    return getlight_ambientAt(0);
  }
  
  public void removelight_ambientAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramInt);
  }
  
  public void removelight_ambient() {
    removelight_ambientAt(0);
  }
  
  public Node addlight_ambient(light_ambientType2 paramlight_ambientType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramlight_ambientType2);
  }
  
  public void insertlight_ambientAt(light_ambientType2 paramlight_ambientType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramInt, paramlight_ambientType2);
  }
  
  public void replacelight_ambientAt(light_ambientType2 paramlight_ambientType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_ambient", paramInt, paramlight_ambientType2);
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
  
  public light_diffuseType2 newlight_diffuse() {
    return new light_diffuseType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_diffuse"));
  }
  
  public light_diffuseType2 getlight_diffuseAt(int paramInt) throws Exception {
    return new light_diffuseType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramInt));
  }
  
  public Node getStartinglight_diffuseCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse");
  }
  
  public Node getAdvancedlight_diffuseCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramNode);
  }
  
  public light_diffuseType2 getlight_diffuseValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_diffuseType2(paramNode);
  }
  
  public light_diffuseType2 getlight_diffuse() throws Exception {
    return getlight_diffuseAt(0);
  }
  
  public void removelight_diffuseAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramInt);
  }
  
  public void removelight_diffuse() {
    removelight_diffuseAt(0);
  }
  
  public Node addlight_diffuse(light_diffuseType2 paramlight_diffuseType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramlight_diffuseType2);
  }
  
  public void insertlight_diffuseAt(light_diffuseType2 paramlight_diffuseType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramInt, paramlight_diffuseType2);
  }
  
  public void replacelight_diffuseAt(light_diffuseType2 paramlight_diffuseType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_diffuse", paramInt, paramlight_diffuseType2);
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
  
  public light_specularType2 newlight_specular() {
    return new light_specularType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_specular"));
  }
  
  public light_specularType2 getlight_specularAt(int paramInt) throws Exception {
    return new light_specularType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramInt));
  }
  
  public Node getStartinglight_specularCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular");
  }
  
  public Node getAdvancedlight_specularCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramNode);
  }
  
  public light_specularType2 getlight_specularValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_specularType2(paramNode);
  }
  
  public light_specularType2 getlight_specular() throws Exception {
    return getlight_specularAt(0);
  }
  
  public void removelight_specularAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramInt);
  }
  
  public void removelight_specular() {
    removelight_specularAt(0);
  }
  
  public Node addlight_specular(light_specularType2 paramlight_specularType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramlight_specularType2);
  }
  
  public void insertlight_specularAt(light_specularType2 paramlight_specularType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramInt, paramlight_specularType2);
  }
  
  public void replacelight_specularAt(light_specularType2 paramlight_specularType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_specular", paramInt, paramlight_specularType2);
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
  
  public light_positionType2 newlight_position() {
    return new light_positionType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_position"));
  }
  
  public light_positionType2 getlight_positionAt(int paramInt) throws Exception {
    return new light_positionType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position", paramInt));
  }
  
  public Node getStartinglight_positionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position");
  }
  
  public Node getAdvancedlight_positionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position", paramNode);
  }
  
  public light_positionType2 getlight_positionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_positionType2(paramNode);
  }
  
  public light_positionType2 getlight_position() throws Exception {
    return getlight_positionAt(0);
  }
  
  public void removelight_positionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_position", paramInt);
  }
  
  public void removelight_position() {
    removelight_positionAt(0);
  }
  
  public Node addlight_position(light_positionType2 paramlight_positionType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_position", paramlight_positionType2);
  }
  
  public void insertlight_positionAt(light_positionType2 paramlight_positionType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_position", paramInt, paramlight_positionType2);
  }
  
  public void replacelight_positionAt(light_positionType2 paramlight_positionType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_position", paramInt, paramlight_positionType2);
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
  
  public light_constant_attenuationType2 newlight_constant_attenuation() {
    return new light_constant_attenuationType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation"));
  }
  
  public light_constant_attenuationType2 getlight_constant_attenuationAt(int paramInt) throws Exception {
    return new light_constant_attenuationType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramInt));
  }
  
  public Node getStartinglight_constant_attenuationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation");
  }
  
  public Node getAdvancedlight_constant_attenuationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramNode);
  }
  
  public light_constant_attenuationType2 getlight_constant_attenuationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_constant_attenuationType2(paramNode);
  }
  
  public light_constant_attenuationType2 getlight_constant_attenuation() throws Exception {
    return getlight_constant_attenuationAt(0);
  }
  
  public void removelight_constant_attenuationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramInt);
  }
  
  public void removelight_constant_attenuation() {
    removelight_constant_attenuationAt(0);
  }
  
  public Node addlight_constant_attenuation(light_constant_attenuationType2 paramlight_constant_attenuationType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramlight_constant_attenuationType2);
  }
  
  public void insertlight_constant_attenuationAt(light_constant_attenuationType2 paramlight_constant_attenuationType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramInt, paramlight_constant_attenuationType2);
  }
  
  public void replacelight_constant_attenuationAt(light_constant_attenuationType2 paramlight_constant_attenuationType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_constant_attenuation", paramInt, paramlight_constant_attenuationType2);
  }
  
  public static int getlight_linear_attenutationMinCount() {
    return 1;
  }
  
  public static int getlight_linear_attenutationMaxCount() {
    return 1;
  }
  
  public int getlight_linear_attenutationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation");
  }
  
  public boolean haslight_linear_attenutation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation");
  }
  
  public light_linear_attenutationType newlight_linear_attenutation() {
    return new light_linear_attenutationType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation"));
  }
  
  public light_linear_attenutationType getlight_linear_attenutationAt(int paramInt) throws Exception {
    return new light_linear_attenutationType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation", paramInt));
  }
  
  public Node getStartinglight_linear_attenutationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation");
  }
  
  public Node getAdvancedlight_linear_attenutationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation", paramNode);
  }
  
  public light_linear_attenutationType getlight_linear_attenutationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_linear_attenutationType(paramNode);
  }
  
  public light_linear_attenutationType getlight_linear_attenutation() throws Exception {
    return getlight_linear_attenutationAt(0);
  }
  
  public void removelight_linear_attenutationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation", paramInt);
  }
  
  public void removelight_linear_attenutation() {
    removelight_linear_attenutationAt(0);
  }
  
  public Node addlight_linear_attenutation(light_linear_attenutationType paramlight_linear_attenutationType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation", paramlight_linear_attenutationType);
  }
  
  public void insertlight_linear_attenutationAt(light_linear_attenutationType paramlight_linear_attenutationType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation", paramInt, paramlight_linear_attenutationType);
  }
  
  public void replacelight_linear_attenutationAt(light_linear_attenutationType paramlight_linear_attenutationType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_linear_attenutation", paramInt, paramlight_linear_attenutationType);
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
  
  public light_quadratic_attenuationType2 newlight_quadratic_attenuation() {
    return new light_quadratic_attenuationType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation"));
  }
  
  public light_quadratic_attenuationType2 getlight_quadratic_attenuationAt(int paramInt) throws Exception {
    return new light_quadratic_attenuationType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramInt));
  }
  
  public Node getStartinglight_quadratic_attenuationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation");
  }
  
  public Node getAdvancedlight_quadratic_attenuationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramNode);
  }
  
  public light_quadratic_attenuationType2 getlight_quadratic_attenuationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_quadratic_attenuationType2(paramNode);
  }
  
  public light_quadratic_attenuationType2 getlight_quadratic_attenuation() throws Exception {
    return getlight_quadratic_attenuationAt(0);
  }
  
  public void removelight_quadratic_attenuationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramInt);
  }
  
  public void removelight_quadratic_attenuation() {
    removelight_quadratic_attenuationAt(0);
  }
  
  public Node addlight_quadratic_attenuation(light_quadratic_attenuationType2 paramlight_quadratic_attenuationType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramlight_quadratic_attenuationType2);
  }
  
  public void insertlight_quadratic_attenuationAt(light_quadratic_attenuationType2 paramlight_quadratic_attenuationType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramInt, paramlight_quadratic_attenuationType2);
  }
  
  public void replacelight_quadratic_attenuationAt(light_quadratic_attenuationType2 paramlight_quadratic_attenuationType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_quadratic_attenuation", paramInt, paramlight_quadratic_attenuationType2);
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
  
  public light_spot_cutoffType2 newlight_spot_cutoff() {
    return new light_spot_cutoffType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff"));
  }
  
  public light_spot_cutoffType2 getlight_spot_cutoffAt(int paramInt) throws Exception {
    return new light_spot_cutoffType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramInt));
  }
  
  public Node getStartinglight_spot_cutoffCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff");
  }
  
  public Node getAdvancedlight_spot_cutoffCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramNode);
  }
  
  public light_spot_cutoffType2 getlight_spot_cutoffValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_spot_cutoffType2(paramNode);
  }
  
  public light_spot_cutoffType2 getlight_spot_cutoff() throws Exception {
    return getlight_spot_cutoffAt(0);
  }
  
  public void removelight_spot_cutoffAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramInt);
  }
  
  public void removelight_spot_cutoff() {
    removelight_spot_cutoffAt(0);
  }
  
  public Node addlight_spot_cutoff(light_spot_cutoffType2 paramlight_spot_cutoffType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramlight_spot_cutoffType2);
  }
  
  public void insertlight_spot_cutoffAt(light_spot_cutoffType2 paramlight_spot_cutoffType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramInt, paramlight_spot_cutoffType2);
  }
  
  public void replacelight_spot_cutoffAt(light_spot_cutoffType2 paramlight_spot_cutoffType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_cutoff", paramInt, paramlight_spot_cutoffType2);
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
  
  public light_spot_directionType2 newlight_spot_direction() {
    return new light_spot_directionType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction"));
  }
  
  public light_spot_directionType2 getlight_spot_directionAt(int paramInt) throws Exception {
    return new light_spot_directionType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramInt));
  }
  
  public Node getStartinglight_spot_directionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction");
  }
  
  public Node getAdvancedlight_spot_directionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramNode);
  }
  
  public light_spot_directionType2 getlight_spot_directionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_spot_directionType2(paramNode);
  }
  
  public light_spot_directionType2 getlight_spot_direction() throws Exception {
    return getlight_spot_directionAt(0);
  }
  
  public void removelight_spot_directionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramInt);
  }
  
  public void removelight_spot_direction() {
    removelight_spot_directionAt(0);
  }
  
  public Node addlight_spot_direction(light_spot_directionType2 paramlight_spot_directionType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramlight_spot_directionType2);
  }
  
  public void insertlight_spot_directionAt(light_spot_directionType2 paramlight_spot_directionType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramInt, paramlight_spot_directionType2);
  }
  
  public void replacelight_spot_directionAt(light_spot_directionType2 paramlight_spot_directionType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_direction", paramInt, paramlight_spot_directionType2);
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
  
  public light_spot_exponentType2 newlight_spot_exponent() {
    return new light_spot_exponentType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent"));
  }
  
  public light_spot_exponentType2 getlight_spot_exponentAt(int paramInt) throws Exception {
    return new light_spot_exponentType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramInt));
  }
  
  public Node getStartinglight_spot_exponentCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent");
  }
  
  public Node getAdvancedlight_spot_exponentCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramNode);
  }
  
  public light_spot_exponentType2 getlight_spot_exponentValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_spot_exponentType2(paramNode);
  }
  
  public light_spot_exponentType2 getlight_spot_exponent() throws Exception {
    return getlight_spot_exponentAt(0);
  }
  
  public void removelight_spot_exponentAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramInt);
  }
  
  public void removelight_spot_exponent() {
    removelight_spot_exponentAt(0);
  }
  
  public Node addlight_spot_exponent(light_spot_exponentType2 paramlight_spot_exponentType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramlight_spot_exponentType2);
  }
  
  public void insertlight_spot_exponentAt(light_spot_exponentType2 paramlight_spot_exponentType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramInt, paramlight_spot_exponentType2);
  }
  
  public void replacelight_spot_exponentAt(light_spot_exponentType2 paramlight_spot_exponentType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_spot_exponent", paramInt, paramlight_spot_exponentType2);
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
  
  public light_model_ambientType2 newlight_model_ambient() {
    return new light_model_ambientType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient"));
  }
  
  public light_model_ambientType2 getlight_model_ambientAt(int paramInt) throws Exception {
    return new light_model_ambientType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramInt));
  }
  
  public Node getStartinglight_model_ambientCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient");
  }
  
  public Node getAdvancedlight_model_ambientCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramNode);
  }
  
  public light_model_ambientType2 getlight_model_ambientValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_model_ambientType2(paramNode);
  }
  
  public light_model_ambientType2 getlight_model_ambient() throws Exception {
    return getlight_model_ambientAt(0);
  }
  
  public void removelight_model_ambientAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramInt);
  }
  
  public void removelight_model_ambient() {
    removelight_model_ambientAt(0);
  }
  
  public Node addlight_model_ambient(light_model_ambientType2 paramlight_model_ambientType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramlight_model_ambientType2);
  }
  
  public void insertlight_model_ambientAt(light_model_ambientType2 paramlight_model_ambientType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramInt, paramlight_model_ambientType2);
  }
  
  public void replacelight_model_ambientAt(light_model_ambientType2 paramlight_model_ambientType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_ambient", paramInt, paramlight_model_ambientType2);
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
  
  public line_widthType2 newline_width() {
    return new line_widthType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "line_width"));
  }
  
  public line_widthType2 getline_widthAt(int paramInt) throws Exception {
    return new line_widthType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width", paramInt));
  }
  
  public Node getStartingline_widthCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width");
  }
  
  public Node getAdvancedline_widthCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width", paramNode);
  }
  
  public line_widthType2 getline_widthValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new line_widthType2(paramNode);
  }
  
  public line_widthType2 getline_width() throws Exception {
    return getline_widthAt(0);
  }
  
  public void removeline_widthAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_width", paramInt);
  }
  
  public void removeline_width() {
    removeline_widthAt(0);
  }
  
  public Node addline_width(line_widthType2 paramline_widthType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "line_width", paramline_widthType2);
  }
  
  public void insertline_widthAt(line_widthType2 paramline_widthType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_width", paramInt, paramline_widthType2);
  }
  
  public void replaceline_widthAt(line_widthType2 paramline_widthType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_width", paramInt, paramline_widthType2);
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
  
  public material_ambientType2 newmaterial_ambient() {
    return new material_ambientType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "material_ambient"));
  }
  
  public material_ambientType2 getmaterial_ambientAt(int paramInt) throws Exception {
    return new material_ambientType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient", paramInt));
  }
  
  public Node getStartingmaterial_ambientCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient");
  }
  
  public Node getAdvancedmaterial_ambientCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient", paramNode);
  }
  
  public material_ambientType2 getmaterial_ambientValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new material_ambientType2(paramNode);
  }
  
  public material_ambientType2 getmaterial_ambient() throws Exception {
    return getmaterial_ambientAt(0);
  }
  
  public void removematerial_ambientAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_ambient", paramInt);
  }
  
  public void removematerial_ambient() {
    removematerial_ambientAt(0);
  }
  
  public Node addmaterial_ambient(material_ambientType2 parammaterial_ambientType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "material_ambient", parammaterial_ambientType2);
  }
  
  public void insertmaterial_ambientAt(material_ambientType2 parammaterial_ambientType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_ambient", paramInt, parammaterial_ambientType2);
  }
  
  public void replacematerial_ambientAt(material_ambientType2 parammaterial_ambientType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_ambient", paramInt, parammaterial_ambientType2);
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
  
  public material_diffuseType2 newmaterial_diffuse() {
    return new material_diffuseType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "material_diffuse"));
  }
  
  public material_diffuseType2 getmaterial_diffuseAt(int paramInt) throws Exception {
    return new material_diffuseType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", paramInt));
  }
  
  public Node getStartingmaterial_diffuseCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse");
  }
  
  public Node getAdvancedmaterial_diffuseCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", paramNode);
  }
  
  public material_diffuseType2 getmaterial_diffuseValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new material_diffuseType2(paramNode);
  }
  
  public material_diffuseType2 getmaterial_diffuse() throws Exception {
    return getmaterial_diffuseAt(0);
  }
  
  public void removematerial_diffuseAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", paramInt);
  }
  
  public void removematerial_diffuse() {
    removematerial_diffuseAt(0);
  }
  
  public Node addmaterial_diffuse(material_diffuseType2 parammaterial_diffuseType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", parammaterial_diffuseType2);
  }
  
  public void insertmaterial_diffuseAt(material_diffuseType2 parammaterial_diffuseType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", paramInt, parammaterial_diffuseType2);
  }
  
  public void replacematerial_diffuseAt(material_diffuseType2 parammaterial_diffuseType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_diffuse", paramInt, parammaterial_diffuseType2);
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
  
  public material_emissionType2 newmaterial_emission() {
    return new material_emissionType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "material_emission"));
  }
  
  public material_emissionType2 getmaterial_emissionAt(int paramInt) throws Exception {
    return new material_emissionType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission", paramInt));
  }
  
  public Node getStartingmaterial_emissionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission");
  }
  
  public Node getAdvancedmaterial_emissionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission", paramNode);
  }
  
  public material_emissionType2 getmaterial_emissionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new material_emissionType2(paramNode);
  }
  
  public material_emissionType2 getmaterial_emission() throws Exception {
    return getmaterial_emissionAt(0);
  }
  
  public void removematerial_emissionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_emission", paramInt);
  }
  
  public void removematerial_emission() {
    removematerial_emissionAt(0);
  }
  
  public Node addmaterial_emission(material_emissionType2 parammaterial_emissionType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "material_emission", parammaterial_emissionType2);
  }
  
  public void insertmaterial_emissionAt(material_emissionType2 parammaterial_emissionType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_emission", paramInt, parammaterial_emissionType2);
  }
  
  public void replacematerial_emissionAt(material_emissionType2 parammaterial_emissionType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_emission", paramInt, parammaterial_emissionType2);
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
  
  public material_shininessType2 newmaterial_shininess() {
    return new material_shininessType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "material_shininess"));
  }
  
  public material_shininessType2 getmaterial_shininessAt(int paramInt) throws Exception {
    return new material_shininessType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess", paramInt));
  }
  
  public Node getStartingmaterial_shininessCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess");
  }
  
  public Node getAdvancedmaterial_shininessCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess", paramNode);
  }
  
  public material_shininessType2 getmaterial_shininessValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new material_shininessType2(paramNode);
  }
  
  public material_shininessType2 getmaterial_shininess() throws Exception {
    return getmaterial_shininessAt(0);
  }
  
  public void removematerial_shininessAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_shininess", paramInt);
  }
  
  public void removematerial_shininess() {
    removematerial_shininessAt(0);
  }
  
  public Node addmaterial_shininess(material_shininessType2 parammaterial_shininessType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "material_shininess", parammaterial_shininessType2);
  }
  
  public void insertmaterial_shininessAt(material_shininessType2 parammaterial_shininessType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_shininess", paramInt, parammaterial_shininessType2);
  }
  
  public void replacematerial_shininessAt(material_shininessType2 parammaterial_shininessType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_shininess", paramInt, parammaterial_shininessType2);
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
  
  public material_specularType2 newmaterial_specular() {
    return new material_specularType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "material_specular"));
  }
  
  public material_specularType2 getmaterial_specularAt(int paramInt) throws Exception {
    return new material_specularType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular", paramInt));
  }
  
  public Node getStartingmaterial_specularCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular");
  }
  
  public Node getAdvancedmaterial_specularCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular", paramNode);
  }
  
  public material_specularType2 getmaterial_specularValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new material_specularType2(paramNode);
  }
  
  public material_specularType2 getmaterial_specular() throws Exception {
    return getmaterial_specularAt(0);
  }
  
  public void removematerial_specularAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "material_specular", paramInt);
  }
  
  public void removematerial_specular() {
    removematerial_specularAt(0);
  }
  
  public Node addmaterial_specular(material_specularType2 parammaterial_specularType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "material_specular", parammaterial_specularType2);
  }
  
  public void insertmaterial_specularAt(material_specularType2 parammaterial_specularType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_specular", paramInt, parammaterial_specularType2);
  }
  
  public void replacematerial_specularAt(material_specularType2 parammaterial_specularType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "material_specular", paramInt, parammaterial_specularType2);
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
  
  public model_view_matrixType2 newmodel_view_matrix() {
    return new model_view_matrixType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix"));
  }
  
  public model_view_matrixType2 getmodel_view_matrixAt(int paramInt) throws Exception {
    return new model_view_matrixType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", paramInt));
  }
  
  public Node getStartingmodel_view_matrixCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix");
  }
  
  public Node getAdvancedmodel_view_matrixCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", paramNode);
  }
  
  public model_view_matrixType2 getmodel_view_matrixValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new model_view_matrixType2(paramNode);
  }
  
  public model_view_matrixType2 getmodel_view_matrix() throws Exception {
    return getmodel_view_matrixAt(0);
  }
  
  public void removemodel_view_matrixAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", paramInt);
  }
  
  public void removemodel_view_matrix() {
    removemodel_view_matrixAt(0);
  }
  
  public Node addmodel_view_matrix(model_view_matrixType2 parammodel_view_matrixType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", parammodel_view_matrixType2);
  }
  
  public void insertmodel_view_matrixAt(model_view_matrixType2 parammodel_view_matrixType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", paramInt, parammodel_view_matrixType2);
  }
  
  public void replacemodel_view_matrixAt(model_view_matrixType2 parammodel_view_matrixType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "model_view_matrix", paramInt, parammodel_view_matrixType2);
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
  
  public point_distance_attenuationType2 newpoint_distance_attenuation() {
    return new point_distance_attenuationType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation"));
  }
  
  public point_distance_attenuationType2 getpoint_distance_attenuationAt(int paramInt) throws Exception {
    return new point_distance_attenuationType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", paramInt));
  }
  
  public Node getStartingpoint_distance_attenuationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation");
  }
  
  public Node getAdvancedpoint_distance_attenuationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", paramNode);
  }
  
  public point_distance_attenuationType2 getpoint_distance_attenuationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_distance_attenuationType2(paramNode);
  }
  
  public point_distance_attenuationType2 getpoint_distance_attenuation() throws Exception {
    return getpoint_distance_attenuationAt(0);
  }
  
  public void removepoint_distance_attenuationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", paramInt);
  }
  
  public void removepoint_distance_attenuation() {
    removepoint_distance_attenuationAt(0);
  }
  
  public Node addpoint_distance_attenuation(point_distance_attenuationType2 parampoint_distance_attenuationType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", parampoint_distance_attenuationType2);
  }
  
  public void insertpoint_distance_attenuationAt(point_distance_attenuationType2 parampoint_distance_attenuationType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", paramInt, parampoint_distance_attenuationType2);
  }
  
  public void replacepoint_distance_attenuationAt(point_distance_attenuationType2 parampoint_distance_attenuationType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_distance_attenuation", paramInt, parampoint_distance_attenuationType2);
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
  
  public point_fade_threshold_sizeType2 newpoint_fade_threshold_size() {
    return new point_fade_threshold_sizeType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size"));
  }
  
  public point_fade_threshold_sizeType2 getpoint_fade_threshold_sizeAt(int paramInt) throws Exception {
    return new point_fade_threshold_sizeType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", paramInt));
  }
  
  public Node getStartingpoint_fade_threshold_sizeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size");
  }
  
  public Node getAdvancedpoint_fade_threshold_sizeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", paramNode);
  }
  
  public point_fade_threshold_sizeType2 getpoint_fade_threshold_sizeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_fade_threshold_sizeType2(paramNode);
  }
  
  public point_fade_threshold_sizeType2 getpoint_fade_threshold_size() throws Exception {
    return getpoint_fade_threshold_sizeAt(0);
  }
  
  public void removepoint_fade_threshold_sizeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", paramInt);
  }
  
  public void removepoint_fade_threshold_size() {
    removepoint_fade_threshold_sizeAt(0);
  }
  
  public Node addpoint_fade_threshold_size(point_fade_threshold_sizeType2 parampoint_fade_threshold_sizeType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", parampoint_fade_threshold_sizeType2);
  }
  
  public void insertpoint_fade_threshold_sizeAt(point_fade_threshold_sizeType2 parampoint_fade_threshold_sizeType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", paramInt, parampoint_fade_threshold_sizeType2);
  }
  
  public void replacepoint_fade_threshold_sizeAt(point_fade_threshold_sizeType2 parampoint_fade_threshold_sizeType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_fade_threshold_size", paramInt, parampoint_fade_threshold_sizeType2);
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
  
  public point_sizeType2 newpoint_size() {
    return new point_sizeType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_size"));
  }
  
  public point_sizeType2 getpoint_sizeAt(int paramInt) throws Exception {
    return new point_sizeType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size", paramInt));
  }
  
  public Node getStartingpoint_sizeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size");
  }
  
  public Node getAdvancedpoint_sizeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size", paramNode);
  }
  
  public point_sizeType2 getpoint_sizeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_sizeType2(paramNode);
  }
  
  public point_sizeType2 getpoint_size() throws Exception {
    return getpoint_sizeAt(0);
  }
  
  public void removepoint_sizeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size", paramInt);
  }
  
  public void removepoint_size() {
    removepoint_sizeAt(0);
  }
  
  public Node addpoint_size(point_sizeType2 parampoint_sizeType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_size", parampoint_sizeType2);
  }
  
  public void insertpoint_sizeAt(point_sizeType2 parampoint_sizeType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size", paramInt, parampoint_sizeType2);
  }
  
  public void replacepoint_sizeAt(point_sizeType2 parampoint_sizeType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size", paramInt, parampoint_sizeType2);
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
  
  public point_size_minType2 newpoint_size_min() {
    return new point_size_minType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_size_min"));
  }
  
  public point_size_minType2 getpoint_size_minAt(int paramInt) throws Exception {
    return new point_size_minType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min", paramInt));
  }
  
  public Node getStartingpoint_size_minCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min");
  }
  
  public Node getAdvancedpoint_size_minCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min", paramNode);
  }
  
  public point_size_minType2 getpoint_size_minValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_size_minType2(paramNode);
  }
  
  public point_size_minType2 getpoint_size_min() throws Exception {
    return getpoint_size_minAt(0);
  }
  
  public void removepoint_size_minAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_min", paramInt);
  }
  
  public void removepoint_size_min() {
    removepoint_size_minAt(0);
  }
  
  public Node addpoint_size_min(point_size_minType2 parampoint_size_minType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_size_min", parampoint_size_minType2);
  }
  
  public void insertpoint_size_minAt(point_size_minType2 parampoint_size_minType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size_min", paramInt, parampoint_size_minType2);
  }
  
  public void replacepoint_size_minAt(point_size_minType2 parampoint_size_minType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size_min", paramInt, parampoint_size_minType2);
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
  
  public point_size_maxType2 newpoint_size_max() {
    return new point_size_maxType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_size_max"));
  }
  
  public point_size_maxType2 getpoint_size_maxAt(int paramInt) throws Exception {
    return new point_size_maxType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max", paramInt));
  }
  
  public Node getStartingpoint_size_maxCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max");
  }
  
  public Node getAdvancedpoint_size_maxCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max", paramNode);
  }
  
  public point_size_maxType2 getpoint_size_maxValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_size_maxType2(paramNode);
  }
  
  public point_size_maxType2 getpoint_size_max() throws Exception {
    return getpoint_size_maxAt(0);
  }
  
  public void removepoint_size_maxAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_size_max", paramInt);
  }
  
  public void removepoint_size_max() {
    removepoint_size_maxAt(0);
  }
  
  public Node addpoint_size_max(point_size_maxType2 parampoint_size_maxType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_size_max", parampoint_size_maxType2);
  }
  
  public void insertpoint_size_maxAt(point_size_maxType2 parampoint_size_maxType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size_max", paramInt, parampoint_size_maxType2);
  }
  
  public void replacepoint_size_maxAt(point_size_maxType2 parampoint_size_maxType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_size_max", paramInt, parampoint_size_maxType2);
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
  
  public polygon_offsetType2 newpolygon_offset() {
    return new polygon_offsetType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset"));
  }
  
  public polygon_offsetType2 getpolygon_offsetAt(int paramInt) throws Exception {
    return new polygon_offsetType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", paramInt));
  }
  
  public Node getStartingpolygon_offsetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset");
  }
  
  public Node getAdvancedpolygon_offsetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", paramNode);
  }
  
  public polygon_offsetType2 getpolygon_offsetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polygon_offsetType2(paramNode);
  }
  
  public polygon_offsetType2 getpolygon_offset() throws Exception {
    return getpolygon_offsetAt(0);
  }
  
  public void removepolygon_offsetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", paramInt);
  }
  
  public void removepolygon_offset() {
    removepolygon_offsetAt(0);
  }
  
  public Node addpolygon_offset(polygon_offsetType2 parampolygon_offsetType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", parampolygon_offsetType2);
  }
  
  public void insertpolygon_offsetAt(polygon_offsetType2 parampolygon_offsetType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", paramInt, parampolygon_offsetType2);
  }
  
  public void replacepolygon_offsetAt(polygon_offsetType2 parampolygon_offsetType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset", paramInt, parampolygon_offsetType2);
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
  
  public projection_matrixType2 newprojection_matrix() {
    return new projection_matrixType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "projection_matrix"));
  }
  
  public projection_matrixType2 getprojection_matrixAt(int paramInt) throws Exception {
    return new projection_matrixType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramInt));
  }
  
  public Node getStartingprojection_matrixCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix");
  }
  
  public Node getAdvancedprojection_matrixCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramNode);
  }
  
  public projection_matrixType2 getprojection_matrixValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new projection_matrixType2(paramNode);
  }
  
  public projection_matrixType2 getprojection_matrix() throws Exception {
    return getprojection_matrixAt(0);
  }
  
  public void removeprojection_matrixAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramInt);
  }
  
  public void removeprojection_matrix() {
    removeprojection_matrixAt(0);
  }
  
  public Node addprojection_matrix(projection_matrixType2 paramprojection_matrixType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramprojection_matrixType2);
  }
  
  public void insertprojection_matrixAt(projection_matrixType2 paramprojection_matrixType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramInt, paramprojection_matrixType2);
  }
  
  public void replaceprojection_matrixAt(projection_matrixType2 paramprojection_matrixType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "projection_matrix", paramInt, paramprojection_matrixType2);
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
  
  public scissorType2 newscissor() {
    return new scissorType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "scissor"));
  }
  
  public scissorType2 getscissorAt(int paramInt) throws Exception {
    return new scissorType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor", paramInt));
  }
  
  public Node getStartingscissorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor");
  }
  
  public Node getAdvancedscissorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor", paramNode);
  }
  
  public scissorType2 getscissorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new scissorType2(paramNode);
  }
  
  public scissorType2 getscissor() throws Exception {
    return getscissorAt(0);
  }
  
  public void removescissorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor", paramInt);
  }
  
  public void removescissor() {
    removescissorAt(0);
  }
  
  public Node addscissor(scissorType2 paramscissorType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "scissor", paramscissorType2);
  }
  
  public void insertscissorAt(scissorType2 paramscissorType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scissor", paramInt, paramscissorType2);
  }
  
  public void replacescissorAt(scissorType2 paramscissorType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scissor", paramInt, paramscissorType2);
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
  
  public shade_modelType2 newshade_model() {
    return new shade_modelType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "shade_model"));
  }
  
  public shade_modelType2 getshade_modelAt(int paramInt) throws Exception {
    return new shade_modelType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramInt));
  }
  
  public Node getStartingshade_modelCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model");
  }
  
  public Node getAdvancedshade_modelCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramNode);
  }
  
  public shade_modelType2 getshade_modelValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new shade_modelType2(paramNode);
  }
  
  public shade_modelType2 getshade_model() throws Exception {
    return getshade_modelAt(0);
  }
  
  public void removeshade_modelAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramInt);
  }
  
  public void removeshade_model() {
    removeshade_modelAt(0);
  }
  
  public Node addshade_model(shade_modelType2 paramshade_modelType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramshade_modelType2);
  }
  
  public void insertshade_modelAt(shade_modelType2 paramshade_modelType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramInt, paramshade_modelType2);
  }
  
  public void replaceshade_modelAt(shade_modelType2 paramshade_modelType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shade_model", paramInt, paramshade_modelType2);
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
  
  public stencil_funcType2 newstencil_func() {
    return new stencil_funcType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_func"));
  }
  
  public stencil_funcType2 getstencil_funcAt(int paramInt) throws Exception {
    return new stencil_funcType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramInt));
  }
  
  public Node getStartingstencil_funcCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func");
  }
  
  public Node getAdvancedstencil_funcCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramNode);
  }
  
  public stencil_funcType2 getstencil_funcValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_funcType2(paramNode);
  }
  
  public stencil_funcType2 getstencil_func() throws Exception {
    return getstencil_funcAt(0);
  }
  
  public void removestencil_funcAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramInt);
  }
  
  public void removestencil_func() {
    removestencil_funcAt(0);
  }
  
  public Node addstencil_func(stencil_funcType2 paramstencil_funcType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramstencil_funcType2);
  }
  
  public void insertstencil_funcAt(stencil_funcType2 paramstencil_funcType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramInt, paramstencil_funcType2);
  }
  
  public void replacestencil_funcAt(stencil_funcType2 paramstencil_funcType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_func", paramInt, paramstencil_funcType2);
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
  
  public stencil_maskType2 newstencil_mask() {
    return new stencil_maskType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask"));
  }
  
  public stencil_maskType2 getstencil_maskAt(int paramInt) throws Exception {
    return new stencil_maskType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramInt));
  }
  
  public Node getStartingstencil_maskCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask");
  }
  
  public Node getAdvancedstencil_maskCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramNode);
  }
  
  public stencil_maskType2 getstencil_maskValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_maskType2(paramNode);
  }
  
  public stencil_maskType2 getstencil_mask() throws Exception {
    return getstencil_maskAt(0);
  }
  
  public void removestencil_maskAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramInt);
  }
  
  public void removestencil_mask() {
    removestencil_maskAt(0);
  }
  
  public Node addstencil_mask(stencil_maskType2 paramstencil_maskType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramstencil_maskType2);
  }
  
  public void insertstencil_maskAt(stencil_maskType2 paramstencil_maskType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramInt, paramstencil_maskType2);
  }
  
  public void replacestencil_maskAt(stencil_maskType2 paramstencil_maskType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_mask", paramInt, paramstencil_maskType2);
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
  
  public stencil_opType2 newstencil_op() {
    return new stencil_opType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_op"));
  }
  
  public stencil_opType2 getstencil_opAt(int paramInt) throws Exception {
    return new stencil_opType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramInt));
  }
  
  public Node getStartingstencil_opCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op");
  }
  
  public Node getAdvancedstencil_opCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramNode);
  }
  
  public stencil_opType2 getstencil_opValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_opType2(paramNode);
  }
  
  public stencil_opType2 getstencil_op() throws Exception {
    return getstencil_opAt(0);
  }
  
  public void removestencil_opAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramInt);
  }
  
  public void removestencil_op() {
    removestencil_opAt(0);
  }
  
  public Node addstencil_op(stencil_opType2 paramstencil_opType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramstencil_opType2);
  }
  
  public void insertstencil_opAt(stencil_opType2 paramstencil_opType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramInt, paramstencil_opType2);
  }
  
  public void replacestencil_opAt(stencil_opType2 paramstencil_opType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_op", paramInt, paramstencil_opType2);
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
  
  public alpha_test_enableType2 newalpha_test_enable() {
    return new alpha_test_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable"));
  }
  
  public alpha_test_enableType2 getalpha_test_enableAt(int paramInt) throws Exception {
    return new alpha_test_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramInt));
  }
  
  public Node getStartingalpha_test_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable");
  }
  
  public Node getAdvancedalpha_test_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramNode);
  }
  
  public alpha_test_enableType2 getalpha_test_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new alpha_test_enableType2(paramNode);
  }
  
  public alpha_test_enableType2 getalpha_test_enable() throws Exception {
    return getalpha_test_enableAt(0);
  }
  
  public void removealpha_test_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramInt);
  }
  
  public void removealpha_test_enable() {
    removealpha_test_enableAt(0);
  }
  
  public Node addalpha_test_enable(alpha_test_enableType2 paramalpha_test_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramalpha_test_enableType2);
  }
  
  public void insertalpha_test_enableAt(alpha_test_enableType2 paramalpha_test_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramInt, paramalpha_test_enableType2);
  }
  
  public void replacealpha_test_enableAt(alpha_test_enableType2 paramalpha_test_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "alpha_test_enable", paramInt, paramalpha_test_enableType2);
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
  
  public blend_enableType2 newblend_enable() {
    return new blend_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "blend_enable"));
  }
  
  public blend_enableType2 getblend_enableAt(int paramInt) throws Exception {
    return new blend_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramInt));
  }
  
  public Node getStartingblend_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable");
  }
  
  public Node getAdvancedblend_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramNode);
  }
  
  public blend_enableType2 getblend_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new blend_enableType2(paramNode);
  }
  
  public blend_enableType2 getblend_enable() throws Exception {
    return getblend_enableAt(0);
  }
  
  public void removeblend_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramInt);
  }
  
  public void removeblend_enable() {
    removeblend_enableAt(0);
  }
  
  public Node addblend_enable(blend_enableType2 paramblend_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramblend_enableType2);
  }
  
  public void insertblend_enableAt(blend_enableType2 paramblend_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramInt, paramblend_enableType2);
  }
  
  public void replaceblend_enableAt(blend_enableType2 paramblend_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "blend_enable", paramInt, paramblend_enableType2);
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
  
  public clip_plane_enableType2 newclip_plane_enable() {
    return new clip_plane_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable"));
  }
  
  public clip_plane_enableType2 getclip_plane_enableAt(int paramInt) throws Exception {
    return new clip_plane_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramInt));
  }
  
  public Node getStartingclip_plane_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable");
  }
  
  public Node getAdvancedclip_plane_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramNode);
  }
  
  public clip_plane_enableType2 getclip_plane_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new clip_plane_enableType2(paramNode);
  }
  
  public clip_plane_enableType2 getclip_plane_enable() throws Exception {
    return getclip_plane_enableAt(0);
  }
  
  public void removeclip_plane_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramInt);
  }
  
  public void removeclip_plane_enable() {
    removeclip_plane_enableAt(0);
  }
  
  public Node addclip_plane_enable(clip_plane_enableType2 paramclip_plane_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramclip_plane_enableType2);
  }
  
  public void insertclip_plane_enableAt(clip_plane_enableType2 paramclip_plane_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramInt, paramclip_plane_enableType2);
  }
  
  public void replaceclip_plane_enableAt(clip_plane_enableType2 paramclip_plane_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "clip_plane_enable", paramInt, paramclip_plane_enableType2);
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
  
  public color_logic_op_enableType2 newcolor_logic_op_enable() {
    return new color_logic_op_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable"));
  }
  
  public color_logic_op_enableType2 getcolor_logic_op_enableAt(int paramInt) throws Exception {
    return new color_logic_op_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramInt));
  }
  
  public Node getStartingcolor_logic_op_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable");
  }
  
  public Node getAdvancedcolor_logic_op_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramNode);
  }
  
  public color_logic_op_enableType2 getcolor_logic_op_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new color_logic_op_enableType2(paramNode);
  }
  
  public color_logic_op_enableType2 getcolor_logic_op_enable() throws Exception {
    return getcolor_logic_op_enableAt(0);
  }
  
  public void removecolor_logic_op_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramInt);
  }
  
  public void removecolor_logic_op_enable() {
    removecolor_logic_op_enableAt(0);
  }
  
  public Node addcolor_logic_op_enable(color_logic_op_enableType2 paramcolor_logic_op_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramcolor_logic_op_enableType2);
  }
  
  public void insertcolor_logic_op_enableAt(color_logic_op_enableType2 paramcolor_logic_op_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramInt, paramcolor_logic_op_enableType2);
  }
  
  public void replacecolor_logic_op_enableAt(color_logic_op_enableType2 paramcolor_logic_op_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_logic_op_enable", paramInt, paramcolor_logic_op_enableType2);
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
  
  public color_material_enableType2 newcolor_material_enable() {
    return new color_material_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color_material_enable"));
  }
  
  public color_material_enableType2 getcolor_material_enableAt(int paramInt) throws Exception {
    return new color_material_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramInt));
  }
  
  public Node getStartingcolor_material_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable");
  }
  
  public Node getAdvancedcolor_material_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramNode);
  }
  
  public color_material_enableType2 getcolor_material_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new color_material_enableType2(paramNode);
  }
  
  public color_material_enableType2 getcolor_material_enable() throws Exception {
    return getcolor_material_enableAt(0);
  }
  
  public void removecolor_material_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramInt);
  }
  
  public void removecolor_material_enable() {
    removecolor_material_enableAt(0);
  }
  
  public Node addcolor_material_enable(color_material_enableType2 paramcolor_material_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramcolor_material_enableType2);
  }
  
  public void insertcolor_material_enableAt(color_material_enableType2 paramcolor_material_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramInt, paramcolor_material_enableType2);
  }
  
  public void replacecolor_material_enableAt(color_material_enableType2 paramcolor_material_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color_material_enable", paramInt, paramcolor_material_enableType2);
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
  
  public cull_face_enableType2 newcull_face_enable() {
    return new cull_face_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable"));
  }
  
  public cull_face_enableType2 getcull_face_enableAt(int paramInt) throws Exception {
    return new cull_face_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramInt));
  }
  
  public Node getStartingcull_face_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable");
  }
  
  public Node getAdvancedcull_face_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramNode);
  }
  
  public cull_face_enableType2 getcull_face_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new cull_face_enableType2(paramNode);
  }
  
  public cull_face_enableType2 getcull_face_enable() throws Exception {
    return getcull_face_enableAt(0);
  }
  
  public void removecull_face_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramInt);
  }
  
  public void removecull_face_enable() {
    removecull_face_enableAt(0);
  }
  
  public Node addcull_face_enable(cull_face_enableType2 paramcull_face_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramcull_face_enableType2);
  }
  
  public void insertcull_face_enableAt(cull_face_enableType2 paramcull_face_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramInt, paramcull_face_enableType2);
  }
  
  public void replacecull_face_enableAt(cull_face_enableType2 paramcull_face_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "cull_face_enable", paramInt, paramcull_face_enableType2);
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
  
  public depth_test_enableType2 newdepth_test_enable() {
    return new depth_test_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable"));
  }
  
  public depth_test_enableType2 getdepth_test_enableAt(int paramInt) throws Exception {
    return new depth_test_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramInt));
  }
  
  public Node getStartingdepth_test_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable");
  }
  
  public Node getAdvanceddepth_test_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramNode);
  }
  
  public depth_test_enableType2 getdepth_test_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new depth_test_enableType2(paramNode);
  }
  
  public depth_test_enableType2 getdepth_test_enable() throws Exception {
    return getdepth_test_enableAt(0);
  }
  
  public void removedepth_test_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramInt);
  }
  
  public void removedepth_test_enable() {
    removedepth_test_enableAt(0);
  }
  
  public Node adddepth_test_enable(depth_test_enableType2 paramdepth_test_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramdepth_test_enableType2);
  }
  
  public void insertdepth_test_enableAt(depth_test_enableType2 paramdepth_test_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramInt, paramdepth_test_enableType2);
  }
  
  public void replacedepth_test_enableAt(depth_test_enableType2 paramdepth_test_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "depth_test_enable", paramInt, paramdepth_test_enableType2);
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
  
  public dither_enableType2 newdither_enable() {
    return new dither_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "dither_enable"));
  }
  
  public dither_enableType2 getdither_enableAt(int paramInt) throws Exception {
    return new dither_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramInt));
  }
  
  public Node getStartingdither_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable");
  }
  
  public Node getAdvanceddither_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramNode);
  }
  
  public dither_enableType2 getdither_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new dither_enableType2(paramNode);
  }
  
  public dither_enableType2 getdither_enable() throws Exception {
    return getdither_enableAt(0);
  }
  
  public void removedither_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramInt);
  }
  
  public void removedither_enable() {
    removedither_enableAt(0);
  }
  
  public Node adddither_enable(dither_enableType2 paramdither_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramdither_enableType2);
  }
  
  public void insertdither_enableAt(dither_enableType2 paramdither_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramInt, paramdither_enableType2);
  }
  
  public void replacedither_enableAt(dither_enableType2 paramdither_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dither_enable", paramInt, paramdither_enableType2);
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
  
  public fog_enableType2 newfog_enable() {
    return new fog_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "fog_enable"));
  }
  
  public fog_enableType2 getfog_enableAt(int paramInt) throws Exception {
    return new fog_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramInt));
  }
  
  public Node getStartingfog_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable");
  }
  
  public Node getAdvancedfog_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramNode);
  }
  
  public fog_enableType2 getfog_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fog_enableType2(paramNode);
  }
  
  public fog_enableType2 getfog_enable() throws Exception {
    return getfog_enableAt(0);
  }
  
  public void removefog_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramInt);
  }
  
  public void removefog_enable() {
    removefog_enableAt(0);
  }
  
  public Node addfog_enable(fog_enableType2 paramfog_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramfog_enableType2);
  }
  
  public void insertfog_enableAt(fog_enableType2 paramfog_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramInt, paramfog_enableType2);
  }
  
  public void replacefog_enableAt(fog_enableType2 paramfog_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "fog_enable", paramInt, paramfog_enableType2);
  }
  
  public static int gettexture_pipeline_enableMinCount() {
    return 1;
  }
  
  public static int gettexture_pipeline_enableMaxCount() {
    return 1;
  }
  
  public int gettexture_pipeline_enableCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable");
  }
  
  public boolean hastexture_pipeline_enable() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable");
  }
  
  public texture_pipeline_enableType newtexture_pipeline_enable() {
    return new texture_pipeline_enableType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable"));
  }
  
  public texture_pipeline_enableType gettexture_pipeline_enableAt(int paramInt) throws Exception {
    return new texture_pipeline_enableType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable", paramInt));
  }
  
  public Node getStartingtexture_pipeline_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable");
  }
  
  public Node getAdvancedtexture_pipeline_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable", paramNode);
  }
  
  public texture_pipeline_enableType gettexture_pipeline_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new texture_pipeline_enableType(paramNode);
  }
  
  public texture_pipeline_enableType gettexture_pipeline_enable() throws Exception {
    return gettexture_pipeline_enableAt(0);
  }
  
  public void removetexture_pipeline_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable", paramInt);
  }
  
  public void removetexture_pipeline_enable() {
    removetexture_pipeline_enableAt(0);
  }
  
  public Node addtexture_pipeline_enable(texture_pipeline_enableType paramtexture_pipeline_enableType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable", paramtexture_pipeline_enableType);
  }
  
  public void inserttexture_pipeline_enableAt(texture_pipeline_enableType paramtexture_pipeline_enableType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable", paramInt, paramtexture_pipeline_enableType);
  }
  
  public void replacetexture_pipeline_enableAt(texture_pipeline_enableType paramtexture_pipeline_enableType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "texture_pipeline_enable", paramInt, paramtexture_pipeline_enableType);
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
  
  public light_enableType2 newlight_enable() {
    return new light_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_enable"));
  }
  
  public light_enableType2 getlight_enableAt(int paramInt) throws Exception {
    return new light_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramInt));
  }
  
  public Node getStartinglight_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable");
  }
  
  public Node getAdvancedlight_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramNode);
  }
  
  public light_enableType2 getlight_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_enableType2(paramNode);
  }
  
  public light_enableType2 getlight_enable() throws Exception {
    return getlight_enableAt(0);
  }
  
  public void removelight_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramInt);
  }
  
  public void removelight_enable() {
    removelight_enableAt(0);
  }
  
  public Node addlight_enable(light_enableType2 paramlight_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramlight_enableType2);
  }
  
  public void insertlight_enableAt(light_enableType2 paramlight_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramInt, paramlight_enableType2);
  }
  
  public void replacelight_enableAt(light_enableType2 paramlight_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_enable", paramInt, paramlight_enableType2);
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
  
  public lighting_enableType2 newlighting_enable() {
    return new lighting_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "lighting_enable"));
  }
  
  public lighting_enableType2 getlighting_enableAt(int paramInt) throws Exception {
    return new lighting_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramInt));
  }
  
  public Node getStartinglighting_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable");
  }
  
  public Node getAdvancedlighting_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramNode);
  }
  
  public lighting_enableType2 getlighting_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new lighting_enableType2(paramNode);
  }
  
  public lighting_enableType2 getlighting_enable() throws Exception {
    return getlighting_enableAt(0);
  }
  
  public void removelighting_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramInt);
  }
  
  public void removelighting_enable() {
    removelighting_enableAt(0);
  }
  
  public Node addlighting_enable(lighting_enableType2 paramlighting_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramlighting_enableType2);
  }
  
  public void insertlighting_enableAt(lighting_enableType2 paramlighting_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramInt, paramlighting_enableType2);
  }
  
  public void replacelighting_enableAt(lighting_enableType2 paramlighting_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "lighting_enable", paramInt, paramlighting_enableType2);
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
  
  public light_model_two_side_enableType2 newlight_model_two_side_enable() {
    return new light_model_two_side_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable"));
  }
  
  public light_model_two_side_enableType2 getlight_model_two_side_enableAt(int paramInt) throws Exception {
    return new light_model_two_side_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramInt));
  }
  
  public Node getStartinglight_model_two_side_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable");
  }
  
  public Node getAdvancedlight_model_two_side_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramNode);
  }
  
  public light_model_two_side_enableType2 getlight_model_two_side_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new light_model_two_side_enableType2(paramNode);
  }
  
  public light_model_two_side_enableType2 getlight_model_two_side_enable() throws Exception {
    return getlight_model_two_side_enableAt(0);
  }
  
  public void removelight_model_two_side_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramInt);
  }
  
  public void removelight_model_two_side_enable() {
    removelight_model_two_side_enableAt(0);
  }
  
  public Node addlight_model_two_side_enable(light_model_two_side_enableType2 paramlight_model_two_side_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramlight_model_two_side_enableType2);
  }
  
  public void insertlight_model_two_side_enableAt(light_model_two_side_enableType2 paramlight_model_two_side_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramInt, paramlight_model_two_side_enableType2);
  }
  
  public void replacelight_model_two_side_enableAt(light_model_two_side_enableType2 paramlight_model_two_side_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "light_model_two_side_enable", paramInt, paramlight_model_two_side_enableType2);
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
  
  public line_smooth_enableType2 newline_smooth_enable() {
    return new line_smooth_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable"));
  }
  
  public line_smooth_enableType2 getline_smooth_enableAt(int paramInt) throws Exception {
    return new line_smooth_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramInt));
  }
  
  public Node getStartingline_smooth_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable");
  }
  
  public Node getAdvancedline_smooth_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramNode);
  }
  
  public line_smooth_enableType2 getline_smooth_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new line_smooth_enableType2(paramNode);
  }
  
  public line_smooth_enableType2 getline_smooth_enable() throws Exception {
    return getline_smooth_enableAt(0);
  }
  
  public void removeline_smooth_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramInt);
  }
  
  public void removeline_smooth_enable() {
    removeline_smooth_enableAt(0);
  }
  
  public Node addline_smooth_enable(line_smooth_enableType2 paramline_smooth_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramline_smooth_enableType2);
  }
  
  public void insertline_smooth_enableAt(line_smooth_enableType2 paramline_smooth_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramInt, paramline_smooth_enableType2);
  }
  
  public void replaceline_smooth_enableAt(line_smooth_enableType2 paramline_smooth_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "line_smooth_enable", paramInt, paramline_smooth_enableType2);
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
  
  public multisample_enableType2 newmultisample_enable() {
    return new multisample_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "multisample_enable"));
  }
  
  public multisample_enableType2 getmultisample_enableAt(int paramInt) throws Exception {
    return new multisample_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", paramInt));
  }
  
  public Node getStartingmultisample_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable");
  }
  
  public Node getAdvancedmultisample_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", paramNode);
  }
  
  public multisample_enableType2 getmultisample_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new multisample_enableType2(paramNode);
  }
  
  public multisample_enableType2 getmultisample_enable() throws Exception {
    return getmultisample_enableAt(0);
  }
  
  public void removemultisample_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", paramInt);
  }
  
  public void removemultisample_enable() {
    removemultisample_enableAt(0);
  }
  
  public Node addmultisample_enable(multisample_enableType2 parammultisample_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", parammultisample_enableType2);
  }
  
  public void insertmultisample_enableAt(multisample_enableType2 parammultisample_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", paramInt, parammultisample_enableType2);
  }
  
  public void replacemultisample_enableAt(multisample_enableType2 parammultisample_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "multisample_enable", paramInt, parammultisample_enableType2);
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
  
  public normalize_enableType2 newnormalize_enable() {
    return new normalize_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "normalize_enable"));
  }
  
  public normalize_enableType2 getnormalize_enableAt(int paramInt) throws Exception {
    return new normalize_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramInt));
  }
  
  public Node getStartingnormalize_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable");
  }
  
  public Node getAdvancednormalize_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramNode);
  }
  
  public normalize_enableType2 getnormalize_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new normalize_enableType2(paramNode);
  }
  
  public normalize_enableType2 getnormalize_enable() throws Exception {
    return getnormalize_enableAt(0);
  }
  
  public void removenormalize_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramInt);
  }
  
  public void removenormalize_enable() {
    removenormalize_enableAt(0);
  }
  
  public Node addnormalize_enable(normalize_enableType2 paramnormalize_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramnormalize_enableType2);
  }
  
  public void insertnormalize_enableAt(normalize_enableType2 paramnormalize_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramInt, paramnormalize_enableType2);
  }
  
  public void replacenormalize_enableAt(normalize_enableType2 paramnormalize_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "normalize_enable", paramInt, paramnormalize_enableType2);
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
  
  public point_smooth_enableType2 newpoint_smooth_enable() {
    return new point_smooth_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable"));
  }
  
  public point_smooth_enableType2 getpoint_smooth_enableAt(int paramInt) throws Exception {
    return new point_smooth_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", paramInt));
  }
  
  public Node getStartingpoint_smooth_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable");
  }
  
  public Node getAdvancedpoint_smooth_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", paramNode);
  }
  
  public point_smooth_enableType2 getpoint_smooth_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new point_smooth_enableType2(paramNode);
  }
  
  public point_smooth_enableType2 getpoint_smooth_enable() throws Exception {
    return getpoint_smooth_enableAt(0);
  }
  
  public void removepoint_smooth_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", paramInt);
  }
  
  public void removepoint_smooth_enable() {
    removepoint_smooth_enableAt(0);
  }
  
  public Node addpoint_smooth_enable(point_smooth_enableType2 parampoint_smooth_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", parampoint_smooth_enableType2);
  }
  
  public void insertpoint_smooth_enableAt(point_smooth_enableType2 parampoint_smooth_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", paramInt, parampoint_smooth_enableType2);
  }
  
  public void replacepoint_smooth_enableAt(point_smooth_enableType2 parampoint_smooth_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "point_smooth_enable", paramInt, parampoint_smooth_enableType2);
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
  
  public polygon_offset_fill_enableType2 newpolygon_offset_fill_enable() {
    return new polygon_offset_fill_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable"));
  }
  
  public polygon_offset_fill_enableType2 getpolygon_offset_fill_enableAt(int paramInt) throws Exception {
    return new polygon_offset_fill_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", paramInt));
  }
  
  public Node getStartingpolygon_offset_fill_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable");
  }
  
  public Node getAdvancedpolygon_offset_fill_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", paramNode);
  }
  
  public polygon_offset_fill_enableType2 getpolygon_offset_fill_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new polygon_offset_fill_enableType2(paramNode);
  }
  
  public polygon_offset_fill_enableType2 getpolygon_offset_fill_enable() throws Exception {
    return getpolygon_offset_fill_enableAt(0);
  }
  
  public void removepolygon_offset_fill_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", paramInt);
  }
  
  public void removepolygon_offset_fill_enable() {
    removepolygon_offset_fill_enableAt(0);
  }
  
  public Node addpolygon_offset_fill_enable(polygon_offset_fill_enableType2 parampolygon_offset_fill_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", parampolygon_offset_fill_enableType2);
  }
  
  public void insertpolygon_offset_fill_enableAt(polygon_offset_fill_enableType2 parampolygon_offset_fill_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", paramInt, parampolygon_offset_fill_enableType2);
  }
  
  public void replacepolygon_offset_fill_enableAt(polygon_offset_fill_enableType2 parampolygon_offset_fill_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "polygon_offset_fill_enable", paramInt, parampolygon_offset_fill_enableType2);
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
  
  public rescale_normal_enableType2 newrescale_normal_enable() {
    return new rescale_normal_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable"));
  }
  
  public rescale_normal_enableType2 getrescale_normal_enableAt(int paramInt) throws Exception {
    return new rescale_normal_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramInt));
  }
  
  public Node getStartingrescale_normal_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable");
  }
  
  public Node getAdvancedrescale_normal_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramNode);
  }
  
  public rescale_normal_enableType2 getrescale_normal_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new rescale_normal_enableType2(paramNode);
  }
  
  public rescale_normal_enableType2 getrescale_normal_enable() throws Exception {
    return getrescale_normal_enableAt(0);
  }
  
  public void removerescale_normal_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramInt);
  }
  
  public void removerescale_normal_enable() {
    removerescale_normal_enableAt(0);
  }
  
  public Node addrescale_normal_enable(rescale_normal_enableType2 paramrescale_normal_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramrescale_normal_enableType2);
  }
  
  public void insertrescale_normal_enableAt(rescale_normal_enableType2 paramrescale_normal_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramInt, paramrescale_normal_enableType2);
  }
  
  public void replacerescale_normal_enableAt(rescale_normal_enableType2 paramrescale_normal_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rescale_normal_enable", paramInt, paramrescale_normal_enableType2);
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
  
  public sample_alpha_to_coverage_enableType2 newsample_alpha_to_coverage_enable() {
    return new sample_alpha_to_coverage_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable"));
  }
  
  public sample_alpha_to_coverage_enableType2 getsample_alpha_to_coverage_enableAt(int paramInt) throws Exception {
    return new sample_alpha_to_coverage_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramInt));
  }
  
  public Node getStartingsample_alpha_to_coverage_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable");
  }
  
  public Node getAdvancedsample_alpha_to_coverage_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramNode);
  }
  
  public sample_alpha_to_coverage_enableType2 getsample_alpha_to_coverage_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sample_alpha_to_coverage_enableType2(paramNode);
  }
  
  public sample_alpha_to_coverage_enableType2 getsample_alpha_to_coverage_enable() throws Exception {
    return getsample_alpha_to_coverage_enableAt(0);
  }
  
  public void removesample_alpha_to_coverage_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramInt);
  }
  
  public void removesample_alpha_to_coverage_enable() {
    removesample_alpha_to_coverage_enableAt(0);
  }
  
  public Node addsample_alpha_to_coverage_enable(sample_alpha_to_coverage_enableType2 paramsample_alpha_to_coverage_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramsample_alpha_to_coverage_enableType2);
  }
  
  public void insertsample_alpha_to_coverage_enableAt(sample_alpha_to_coverage_enableType2 paramsample_alpha_to_coverage_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramInt, paramsample_alpha_to_coverage_enableType2);
  }
  
  public void replacesample_alpha_to_coverage_enableAt(sample_alpha_to_coverage_enableType2 paramsample_alpha_to_coverage_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_coverage_enable", paramInt, paramsample_alpha_to_coverage_enableType2);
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
  
  public sample_alpha_to_one_enableType2 newsample_alpha_to_one_enable() {
    return new sample_alpha_to_one_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable"));
  }
  
  public sample_alpha_to_one_enableType2 getsample_alpha_to_one_enableAt(int paramInt) throws Exception {
    return new sample_alpha_to_one_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramInt));
  }
  
  public Node getStartingsample_alpha_to_one_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable");
  }
  
  public Node getAdvancedsample_alpha_to_one_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramNode);
  }
  
  public sample_alpha_to_one_enableType2 getsample_alpha_to_one_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sample_alpha_to_one_enableType2(paramNode);
  }
  
  public sample_alpha_to_one_enableType2 getsample_alpha_to_one_enable() throws Exception {
    return getsample_alpha_to_one_enableAt(0);
  }
  
  public void removesample_alpha_to_one_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramInt);
  }
  
  public void removesample_alpha_to_one_enable() {
    removesample_alpha_to_one_enableAt(0);
  }
  
  public Node addsample_alpha_to_one_enable(sample_alpha_to_one_enableType2 paramsample_alpha_to_one_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramsample_alpha_to_one_enableType2);
  }
  
  public void insertsample_alpha_to_one_enableAt(sample_alpha_to_one_enableType2 paramsample_alpha_to_one_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramInt, paramsample_alpha_to_one_enableType2);
  }
  
  public void replacesample_alpha_to_one_enableAt(sample_alpha_to_one_enableType2 paramsample_alpha_to_one_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_alpha_to_one_enable", paramInt, paramsample_alpha_to_one_enableType2);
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
  
  public sample_coverage_enableType2 newsample_coverage_enable() {
    return new sample_coverage_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable"));
  }
  
  public sample_coverage_enableType2 getsample_coverage_enableAt(int paramInt) throws Exception {
    return new sample_coverage_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramInt));
  }
  
  public Node getStartingsample_coverage_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable");
  }
  
  public Node getAdvancedsample_coverage_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramNode);
  }
  
  public sample_coverage_enableType2 getsample_coverage_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sample_coverage_enableType2(paramNode);
  }
  
  public sample_coverage_enableType2 getsample_coverage_enable() throws Exception {
    return getsample_coverage_enableAt(0);
  }
  
  public void removesample_coverage_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramInt);
  }
  
  public void removesample_coverage_enable() {
    removesample_coverage_enableAt(0);
  }
  
  public Node addsample_coverage_enable(sample_coverage_enableType2 paramsample_coverage_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramsample_coverage_enableType2);
  }
  
  public void insertsample_coverage_enableAt(sample_coverage_enableType2 paramsample_coverage_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramInt, paramsample_coverage_enableType2);
  }
  
  public void replacesample_coverage_enableAt(sample_coverage_enableType2 paramsample_coverage_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sample_coverage_enable", paramInt, paramsample_coverage_enableType2);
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
  
  public scissor_test_enableType2 newscissor_test_enable() {
    return new scissor_test_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable"));
  }
  
  public scissor_test_enableType2 getscissor_test_enableAt(int paramInt) throws Exception {
    return new scissor_test_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramInt));
  }
  
  public Node getStartingscissor_test_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable");
  }
  
  public Node getAdvancedscissor_test_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramNode);
  }
  
  public scissor_test_enableType2 getscissor_test_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new scissor_test_enableType2(paramNode);
  }
  
  public scissor_test_enableType2 getscissor_test_enable() throws Exception {
    return getscissor_test_enableAt(0);
  }
  
  public void removescissor_test_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramInt);
  }
  
  public void removescissor_test_enable() {
    removescissor_test_enableAt(0);
  }
  
  public Node addscissor_test_enable(scissor_test_enableType2 paramscissor_test_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramscissor_test_enableType2);
  }
  
  public void insertscissor_test_enableAt(scissor_test_enableType2 paramscissor_test_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramInt, paramscissor_test_enableType2);
  }
  
  public void replacescissor_test_enableAt(scissor_test_enableType2 paramscissor_test_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scissor_test_enable", paramInt, paramscissor_test_enableType2);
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
  
  public stencil_test_enableType2 newstencil_test_enable() {
    return new stencil_test_enableType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable"));
  }
  
  public stencil_test_enableType2 getstencil_test_enableAt(int paramInt) throws Exception {
    return new stencil_test_enableType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramInt));
  }
  
  public Node getStartingstencil_test_enableCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable");
  }
  
  public Node getAdvancedstencil_test_enableCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramNode);
  }
  
  public stencil_test_enableType2 getstencil_test_enableValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new stencil_test_enableType2(paramNode);
  }
  
  public stencil_test_enableType2 getstencil_test_enable() throws Exception {
    return getstencil_test_enableAt(0);
  }
  
  public void removestencil_test_enableAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramInt);
  }
  
  public void removestencil_test_enable() {
    removestencil_test_enableAt(0);
  }
  
  public Node addstencil_test_enable(stencil_test_enableType2 paramstencil_test_enableType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramstencil_test_enableType2);
  }
  
  public void insertstencil_test_enableAt(stencil_test_enableType2 paramstencil_test_enableType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramInt, paramstencil_test_enableType2);
  }
  
  public void replacestencil_test_enableAt(stencil_test_enableType2 paramstencil_test_enableType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "stencil_test_enable", paramInt, paramstencil_test_enableType2);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\passType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */