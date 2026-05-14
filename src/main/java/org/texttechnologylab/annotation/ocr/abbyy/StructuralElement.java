package org.texttechnologylab.annotation.ocr.abbyy;

import de.tudarmstadt.ukp.dkpro.core.api.segmentation.type.Div;
import org.apache.uima.cas.Feature;
import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class StructuralElement extends Div {
  public static final String _TypeName = "org.texttechnologylab.annotation.ocr.abbyy.StructuralElement";
  public static final int typeIndexID = JCasRegistry.register(StructuralElement.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected StructuralElement() {}

  public StructuralElement(TypeImpl type, CASImpl cas) { super(type, cas); }

  public StructuralElement(JCas jcas) { super(jcas); }

  public StructuralElement(JCas jcas, int begin, int end) { super(jcas, begin, end); }

  protected String getStringFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? null : getStringValue(feature);
  }

  protected void setStringFeature(String name, String value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) setStringValue(feature, value);
  }

  protected int getIntFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? 0 : getIntValue(feature);
  }

  protected void setIntFeature(String name, int value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) setIntValue(feature, value);
  }

  public int getTop() { return getIntFeature("top"); }

  public void setTop(int value) { setIntFeature("top", value); }

  public int getBottom() { return getIntFeature("bottom"); }

  public void setBottom(int value) { setIntFeature("bottom", value); }

  public int getLeft() { return getIntFeature("left"); }

  public void setLeft(int value) { setIntFeature("left", value); }

  public int getRight() { return getIntFeature("right"); }

  public void setRight(int value) { setIntFeature("right", value); }
}
