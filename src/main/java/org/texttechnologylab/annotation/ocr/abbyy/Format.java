package org.texttechnologylab.annotation.ocr.abbyy;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.tcas.Annotation;

public class Format extends Annotation {
  public static final String _TypeName = "org.texttechnologylab.annotation.ocr.abbyy.Format";
  public static final int typeIndexID = JCasRegistry.register(Format.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Format() {}

  public Format(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Format(JCas jcas) { super(jcas); }

  public Format(JCas jcas, int begin, int end) { super(jcas, begin, end); }

  private String getStringFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? null : getStringValue(feature);
  }

  private void setStringFeature(String name, String value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) setStringValue(feature, value);
  }

  private float getFloatFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? 0f : getFloatValue(feature);
  }

  private void setFloatFeature(String name, float value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) setFloatValue(feature, value);
  }

  private boolean getBooleanFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature != null && getBooleanValue(feature);
  }

  private void setBooleanFeature(String name, boolean value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) setBooleanValue(feature, value);
  }

  public String getLang() { return getStringFeature("lang"); }

  public void setLang(String value) { setStringFeature("lang", value); }

  public String getFf() { return getStringFeature("ff"); }

  public void setFf(String value) { setStringFeature("ff", value); }

  public float getFs() { return getFloatFeature("fs"); }

  public void setFs(float value) { setFloatFeature("fs", value); }

  public boolean getBold() { return getBooleanFeature("bold"); }

  public void setBold(boolean value) { setBooleanFeature("bold", value); }

  public boolean getItalic() { return getBooleanFeature("italic"); }

  public void setItalic(boolean value) { setBooleanFeature("italic", value); }

  public boolean getSubscript() { return getBooleanFeature("subscript"); }

  public void setSubscript(boolean value) { setBooleanFeature("subscript", value); }

  public boolean getSuperscript() { return getBooleanFeature("superscript"); }

  public void setSuperscript(boolean value) { setBooleanFeature("superscript", value); }

  public boolean getSmallcaps() { return getBooleanFeature("smallcaps"); }

  public void setSmallcaps(boolean value) { setBooleanFeature("smallcaps", value); }

  public boolean getUnderline() { return getBooleanFeature("underline"); }

  public void setUnderline(boolean value) { setBooleanFeature("underline", value); }

  public boolean getStrikeout() { return getBooleanFeature("strikeout"); }

  public void setStrikeout(boolean value) { setBooleanFeature("strikeout", value); }
}
