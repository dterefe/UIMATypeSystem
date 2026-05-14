package org.texttechnologylab.annotation.ocr.abbyy;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Page extends de.tudarmstadt.ukp.dkpro.core.api.segmentation.type.Div {
  public static final String _TypeName = "org.texttechnologylab.annotation.ocr.abbyy.Page";
  public static final int typeIndexID = JCasRegistry.register(Page.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Page() {}

  public Page(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Page(JCas jcas) { super(jcas); }

  public Page(JCas jcas, int begin, int end) { super(jcas, begin, end); }

  private org.apache.uima.cas.Feature feature(String name) { return getType().getFeatureByBaseName(name); }

  private int getIntFeature(String name) {
    var feature = feature(name);
    return feature == null ? 0 : getIntValue(feature);
  }

  private void setIntFeature(String name, int value) {
    var feature = feature(name);
    if (feature != null) setIntValue(feature, value);
  }

  private String getStringFeature(String name) {
    var feature = feature(name);
    return feature == null ? null : getStringValue(feature);
  }

  private void setStringFeature(String name, String value) {
    var feature = feature(name);
    if (feature != null) setStringValue(feature, value);
  }

  public int getIndex() { return getIntFeature("index"); }

  public void setIndex(int value) { setIntFeature("index", value); }

  public String getPageNumber() { return getStringFeature("pageNumber"); }

  public void setPageNumber(String value) { setStringFeature("pageNumber", value); }

  public String getUri() { return getStringFeature("uri"); }

  public void setUri(String value) { setStringFeature("uri", value); }

  public int getWidth() { return getIntFeature("width"); }

  public void setWidth(int value) { setIntFeature("width", value); }

  public int getHeight() { return getIntFeature("height"); }

  public void setHeight(int value) { setIntFeature("height", value); }

  public int getResolution() { return getIntFeature("resolution"); }

  public void setResolution(int value) { setIntFeature("resolution", value); }

  public String getRotation() { return getStringFeature("rotation"); }

  public void setRotation(String value) { setStringFeature("rotation", value); }
}
