package org.texttechnologylab.annotation.domain;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.FeatureStructure;
import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.AnnotationBase;

public class Domain extends AnnotationBase {
  public static final String _TypeName = "org.texttechnologylab.annotation.domain.Domain";
  public static final int typeIndexID = JCasRegistry.register(Domain.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Domain() {}

  public Domain(TypeImpl type, CASImpl cas) {
    super(type, cas);
  }

  public Domain(JCas jcas) {
    super(jcas);
  }

  protected String getStringFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? null : getStringValue(feature);
  }

  protected void setStringFeature(String name, String value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) {
      setStringValue(feature, value);
    }
  }

  protected int getIntFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? 0 : getIntValue(feature);
  }

  protected void setIntFeature(String name, int value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) {
      setIntValue(feature, value);
    }
  }

  @SuppressWarnings("unchecked")
  protected <T extends FeatureStructure> T getFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? null : (T) getFeatureValue(feature);
  }

  protected void setFeature(String name, FeatureStructure value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) {
      setFeatureValue(feature, value);
    }
  }

  public String getId() { return getStringFeature("id"); }

  public void setId(String value) { setStringFeature("id", value); }

  public String getName() { return getStringFeature("name"); }

  public void setName(String value) { setStringFeature("name", value); }

  public String getUri() { return getStringFeature("uri"); }

  public void setUri(String value) { setStringFeature("uri", value); }

  public String getMetadata() { return getStringFeature("metadata"); }

  public void setMetadata(String value) { setStringFeature("metadata", value); }
}
