package org.texttechnologylab.duui;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP;

public class ReproducibleAnnotation extends TOP {
  public static final String _TypeName = "org.texttechnologylab.duui.ReproducibleAnnotation";
  public static final int typeIndexID = JCasRegistry.register(ReproducibleAnnotation.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected ReproducibleAnnotation() {}

  public ReproducibleAnnotation(TypeImpl type, CASImpl cas) { super(type, cas); }

  public ReproducibleAnnotation(JCas jcas) { super(jcas); }

  private Feature feature(String name) { return getType().getFeatureByBaseName(name); }

  public long getTimestamp() {
    Feature feature = feature("timestamp");
    return feature == null ? 0L : getLongValue(feature);
  }

  public void setTimestamp(long value) {
    Feature feature = feature("timestamp");
    if (feature != null) setLongValue(feature, value);
  }

  public String getPipelineName() {
    Feature feature = feature("pipelineName");
    return feature == null ? null : getStringValue(feature);
  }

  public void setPipelineName(String value) {
    Feature feature = feature("pipelineName");
    if (feature != null) setStringValue(feature, value);
  }

  public String getDescription() {
    Feature feature = feature("description");
    return feature == null ? null : getStringValue(feature);
  }

  public void setDescription(String value) {
    Feature feature = feature("description");
    if (feature != null) setStringValue(feature, value);
  }

  public String getCompression() {
    Feature feature = feature("compression");
    return feature == null ? null : getStringValue(feature);
  }

  public void setCompression(String value) {
    Feature feature = feature("compression");
    if (feature != null) setStringValue(feature, value);
  }
}
