package org.texttechnologylab.annotation.ocr.abbyy;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Document extends de.tudarmstadt.ukp.dkpro.core.api.segmentation.type.Document {
  public static final String _TypeName = "org.texttechnologylab.annotation.ocr.abbyy.Document";
  public static final int typeIndexID = JCasRegistry.register(Document.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Document() {}

  public Document(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Document(JCas jcas) { super(jcas); }

  public Document(JCas jcas, int begin, int end) { super(jcas, begin, end); }

  private Feature feature(String name) { return getType().getFeatureByBaseName(name); }

  private String getStringFeature(String name) {
    Feature feature = feature(name);
    return feature == null ? null : getStringValue(feature);
  }

  private void setStringFeature(String name, String value) {
    Feature feature = feature(name);
    if (feature != null) setStringValue(feature, value);
  }

  private int getIntFeature(String name) {
    Feature feature = feature(name);
    return feature == null ? 0 : getIntValue(feature);
  }

  private void setIntFeature(String name, int value) {
    Feature feature = feature(name);
    if (feature != null) setIntValue(feature, value);
  }

  public String getDocumentName() { return getStringFeature("documentName"); }

  public void setDocumentName(String value) { setStringFeature("documentName", value); }

  public String getVersion() { return getStringFeature("version"); }

  public void setVersion(String value) { setStringFeature("version", value); }

  public String getProducer() { return getStringFeature("producer"); }

  public void setProducer(String value) { setStringFeature("producer", value); }

  public int getPagesCount() { return getIntFeature("pagesCount"); }

  public void setPagesCount(int value) { setIntFeature("pagesCount", value); }

  public String getMainLanguage() { return getStringFeature("mainLanguage"); }

  public void setMainLanguage(String value) { setStringFeature("mainLanguage", value); }

  public String getLanguages() { return getStringFeature("languages"); }

  public void setLanguages(String value) { setStringFeature("languages", value); }
}
