package org.texttechnologylab.annotation.biofid;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class Article extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.biofid.Article";
  public static final int typeIndexID = JCasRegistry.register(Article.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Article() {}

  public Article(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Article(JCas jcas) { super(jcas); }

  public String getYear() { return getStringFeature("year"); }

  public void setYear(String value) { setStringFeature("year", value); }

  public String getLanguage() { return getStringFeature("language"); }

  public void setLanguage(String value) { setStringFeature("language", value); }

  public String getKind() { return getStringFeature("kind"); }

  public void setKind(String value) { setStringFeature("kind", value); }

  public String getVendor() { return getStringFeature("vendor"); }

  public void setVendor(String value) { setStringFeature("vendor", value); }

  public String getDoi() { return getStringFeature("doi"); }

  public void setDoi(String value) { setStringFeature("doi", value); }

  public String getLicense() { return getStringFeature("license"); }

  public void setLicense(String value) { setStringFeature("license", value); }

  public String getPdf() { return getStringFeature("pdf"); }

  public void setPdf(String value) { setStringFeature("pdf", value); }

  public String getPages() { return getStringFeature("pages"); }

  public void setPages(String value) { setStringFeature("pages", value); }

  public String getAbstractText() { return getStringFeature("abstractText"); }

  public void setAbstractText(String value) { setStringFeature("abstractText", value); }
}
