package org.texttechnologylab.annotation.ocr.abbyy;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.StringList;

public class Token extends de.tudarmstadt.ukp.dkpro.core.api.segmentation.type.Token {
  public static final String _TypeName = "org.texttechnologylab.annotation.ocr.abbyy.Token";
  public static final int typeIndexID = JCasRegistry.register(Token.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Token() {}

  public Token(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Token(JCas jcas) { super(jcas); }

  public Token(JCas jcas, int begin, int end) { super(jcas, begin, end); }

  private Feature feature(String name) { return getType().getFeatureByBaseName(name); }

  public StringList getSubTokenList() {
    Feature feature = feature("subTokenList");
    return feature == null ? null : (StringList) getFeatureValue(feature);
  }

  public void setSubTokenList(StringList value) {
    Feature feature = feature("subTokenList");
    if (feature != null) setFeatureValue(feature, value);
  }

  public boolean getIsWordFromDictionary() {
    Feature feature = feature("isWordFromDictionary");
    return feature != null && getBooleanValue(feature);
  }

  public void setIsWordFromDictionary(boolean value) {
    Feature feature = feature("isWordFromDictionary");
    if (feature != null) setBooleanValue(feature, value);
  }

  public boolean getIsWordNormal() {
    Feature feature = feature("isWordNormal");
    return feature != null && getBooleanValue(feature);
  }

  public void setIsWordNormal(boolean value) {
    Feature feature = feature("isWordNormal");
    if (feature != null) setBooleanValue(feature, value);
  }

  public boolean getIsWordNumeric() {
    Feature feature = feature("isWordNumeric");
    return feature != null && getBooleanValue(feature);
  }

  public void setIsWordNumeric(boolean value) {
    Feature feature = feature("isWordNumeric");
    if (feature != null) setBooleanValue(feature, value);
  }

  public boolean getContainsHyphen() {
    Feature feature = feature("containsHyphen");
    return feature != null && getBooleanValue(feature);
  }

  public void setContainsHyphen(boolean value) {
    Feature feature = feature("containsHyphen");
    if (feature != null) setBooleanValue(feature, value);
  }

  public int getSuspiciousChars() {
    Feature feature = feature("suspiciousChars");
    return feature == null ? 0 : getIntValue(feature);
  }

  public void setSuspiciousChars(int value) {
    Feature feature = feature("suspiciousChars");
    if (feature != null) setIntValue(feature, value);
  }

  public short getMinCharConfidence() {
    Feature feature = feature("minCharConfidence");
    return feature == null ? 0 : getShortValue(feature);
  }

  public void setMinCharConfidence(short value) {
    Feature feature = feature("minCharConfidence");
    if (feature != null) setShortValue(feature, value);
  }

  public float getMeanCharConfidence() {
    Feature feature = feature("meanCharConfidence");
    return feature == null ? 0f : getFloatValue(feature);
  }

  public void setMeanCharConfidence(float value) {
    Feature feature = feature("meanCharConfidence");
    if (feature != null) setFloatValue(feature, value);
  }
}
