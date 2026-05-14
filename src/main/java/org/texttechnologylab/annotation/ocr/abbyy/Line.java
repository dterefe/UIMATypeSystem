package org.texttechnologylab.annotation.ocr.abbyy;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Line extends StructuralElement {
  public static final String _TypeName = "org.texttechnologylab.annotation.ocr.abbyy.Line";
  public static final int typeIndexID = JCasRegistry.register(Line.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Line() {}

  public Line(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Line(JCas jcas) { super(jcas); }

  public Line(JCas jcas, int begin, int end) { super(jcas, begin, end); }

  public int getBaseline() { return getIntFeature("baseline"); }

  public void setBaseline(int value) { setIntFeature("baseline", value); }

  public Format getFormat() {
    Feature feature = getType().getFeatureByBaseName("format");
    return feature == null ? null : (Format) getFeatureValue(feature);
  }

  public void setFormat(Format value) {
    Feature feature = getType().getFeatureByBaseName("format");
    if (feature != null) setFeatureValue(feature, value);
  }
}
