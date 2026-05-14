package org.texttechnologylab.annotation.uce;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.tcas.Annotation;

public class Metadata extends Annotation {
  public static final String _TypeName = "org.texttechnologylab.annotation.uce.Metadata";
  public static final int typeIndexID = JCasRegistry.register(Metadata.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Metadata() {}

  public Metadata(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Metadata(JCas jcas) { super(jcas); }

  public Metadata(JCas jcas, int begin, int end) {
    super(jcas, begin, end);
  }

  private String getStringFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? null : getStringValue(feature);
  }

  private void setStringFeature(String name, String value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) {
      setStringValue(feature, value);
    }
  }

  public String getKey() { return getStringFeature("key"); }

  public void setKey(String value) { setStringFeature("key", value); }

  public String getValue() { return getStringFeature("value"); }

  public void setValue(String value) { setStringFeature("value", value); }

  public String getValueType() { return getStringFeature("valueType"); }

  public void setValueType(String value) { setStringFeature("valueType", value); }

  public String getComment() { return getStringFeature("comment"); }

  public void setComment(String value) { setStringFeature("comment", value); }
}
