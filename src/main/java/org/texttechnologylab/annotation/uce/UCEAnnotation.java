package org.texttechnologylab.annotation.uce;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class UCEAnnotation extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.uce.UCEAnnotation";
  public static final int typeIndexID = JCasRegistry.register(UCEAnnotation.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected UCEAnnotation() {}

  public UCEAnnotation(TypeImpl type, CASImpl cas) { super(type, cas); }

  public UCEAnnotation(JCas jcas) { super(jcas); }

  public String getTypeName() { return getStringFeature("typeName"); }

  public void setTypeName(String value) { setStringFeature("typeName", value); }

  public int getBeginOffset() { return getIntFeature("beginOffset"); }

  public void setBeginOffset(int value) { setIntFeature("beginOffset", value); }

  public int getEndOffset() { return getIntFeature("endOffset"); }

  public void setEndOffset(int value) { setIntFeature("endOffset", value); }

  public String getCoveredText() { return getStringFeature("coveredText"); }

  public void setCoveredText(String value) { setStringFeature("coveredText", value); }

  public String getFeatureJson() { return getStringFeature("featureJson"); }

  public void setFeatureJson(String value) { setStringFeature("featureJson", value); }
}
