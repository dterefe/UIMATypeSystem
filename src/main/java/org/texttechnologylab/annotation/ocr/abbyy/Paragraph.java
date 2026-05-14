package org.texttechnologylab.annotation.ocr.abbyy;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Paragraph extends de.tudarmstadt.ukp.dkpro.core.api.segmentation.type.Paragraph {
  public static final String _TypeName = "org.texttechnologylab.annotation.ocr.abbyy.Paragraph";
  public static final int typeIndexID = JCasRegistry.register(Paragraph.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Paragraph() {}

  public Paragraph(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Paragraph(JCas jcas) { super(jcas); }

  public Paragraph(JCas jcas, int begin, int end) { super(jcas, begin, end); }

  private String getStringFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? null : getStringValue(feature);
  }

  private void setStringFeature(String name, String value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) setStringValue(feature, value);
  }

  private int getIntFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? 0 : getIntValue(feature);
  }

  private void setIntFeature(String name, int value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) setIntValue(feature, value);
  }

  public int getLeftIndent() { return getIntFeature("leftIndent"); }

  public void setLeftIndent(int value) { setIntFeature("leftIndent", value); }

  public int getRightIndent() { return getIntFeature("rightIndent"); }

  public void setRightIndent(int value) { setIntFeature("rightIndent", value); }

  public int getStartIndent() { return getIntFeature("startIndent"); }

  public void setStartIndent(int value) { setIntFeature("startIndent", value); }

  public int getLineSpacing() { return getIntFeature("lineSpacing"); }

  public void setLineSpacing(int value) { setIntFeature("lineSpacing", value); }

  public String getAlignment() { return getStringFeature("alignment"); }

  public void setAlignment(String value) { setStringFeature("alignment", value); }
}
