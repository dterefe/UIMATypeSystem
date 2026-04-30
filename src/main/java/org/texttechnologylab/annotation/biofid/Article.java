package org.texttechnologylab.annotation.biofid;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;
import org.texttechnologylab.annotation.domain.Domain;

public class Article extends Domain {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Article.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }
  protected Article() {}
  public Article(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Article(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}

  public String getYear() {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_year == null)
      jcasType.jcas.throwFeatMissing("year", "org.texttechnologylab.annotation.biofid.Article");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Article_Type) jcasType).casFeatCode_year);
  }
  public void setYear(String v) {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_year == null)
      jcasType.jcas.throwFeatMissing("year", "org.texttechnologylab.annotation.biofid.Article");
    jcasType.ll_cas.ll_setStringValue(addr, ((Article_Type) jcasType).casFeatCode_year, v);
  }

  public String getLanguage() {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_language == null)
      jcasType.jcas.throwFeatMissing("language", "org.texttechnologylab.annotation.biofid.Article");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Article_Type) jcasType).casFeatCode_language);
  }
  public void setLanguage(String v) {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_language == null)
      jcasType.jcas.throwFeatMissing("language", "org.texttechnologylab.annotation.biofid.Article");
    jcasType.ll_cas.ll_setStringValue(addr, ((Article_Type) jcasType).casFeatCode_language, v);
  }

  public String getKind() {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_kind == null)
      jcasType.jcas.throwFeatMissing("kind", "org.texttechnologylab.annotation.biofid.Article");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Article_Type) jcasType).casFeatCode_kind);
  }
  public void setKind(String v) {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_kind == null)
      jcasType.jcas.throwFeatMissing("kind", "org.texttechnologylab.annotation.biofid.Article");
    jcasType.ll_cas.ll_setStringValue(addr, ((Article_Type) jcasType).casFeatCode_kind, v);
  }

  public String getVendor() {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_vendor == null)
      jcasType.jcas.throwFeatMissing("vendor", "org.texttechnologylab.annotation.biofid.Article");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Article_Type) jcasType).casFeatCode_vendor);
  }
  public void setVendor(String v) {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_vendor == null)
      jcasType.jcas.throwFeatMissing("vendor", "org.texttechnologylab.annotation.biofid.Article");
    jcasType.ll_cas.ll_setStringValue(addr, ((Article_Type) jcasType).casFeatCode_vendor, v);
  }

  public String getDoi() {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_doi == null)
      jcasType.jcas.throwFeatMissing("doi", "org.texttechnologylab.annotation.biofid.Article");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Article_Type) jcasType).casFeatCode_doi);
  }
  public void setDoi(String v) {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_doi == null)
      jcasType.jcas.throwFeatMissing("doi", "org.texttechnologylab.annotation.biofid.Article");
    jcasType.ll_cas.ll_setStringValue(addr, ((Article_Type) jcasType).casFeatCode_doi, v);
  }

  public String getLicense() {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_license == null)
      jcasType.jcas.throwFeatMissing("license", "org.texttechnologylab.annotation.biofid.Article");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Article_Type) jcasType).casFeatCode_license);
  }
  public void setLicense(String v) {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_license == null)
      jcasType.jcas.throwFeatMissing("license", "org.texttechnologylab.annotation.biofid.Article");
    jcasType.ll_cas.ll_setStringValue(addr, ((Article_Type) jcasType).casFeatCode_license, v);
  }

  public String getPdf() {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_pdf == null)
      jcasType.jcas.throwFeatMissing("pdf", "org.texttechnologylab.annotation.biofid.Article");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Article_Type) jcasType).casFeatCode_pdf);
  }
  public void setPdf(String v) {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_pdf == null)
      jcasType.jcas.throwFeatMissing("pdf", "org.texttechnologylab.annotation.biofid.Article");
    jcasType.ll_cas.ll_setStringValue(addr, ((Article_Type) jcasType).casFeatCode_pdf, v);
  }

  public String getPages() {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_pages == null)
      jcasType.jcas.throwFeatMissing("pages", "org.texttechnologylab.annotation.biofid.Article");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Article_Type) jcasType).casFeatCode_pages);
  }
  public void setPages(String v) {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_pages == null)
      jcasType.jcas.throwFeatMissing("pages", "org.texttechnologylab.annotation.biofid.Article");
    jcasType.ll_cas.ll_setStringValue(addr, ((Article_Type) jcasType).casFeatCode_pages, v);
  }

  public String getAbstractText() {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_abstractText == null)
      jcasType.jcas.throwFeatMissing("abstractText", "org.texttechnologylab.annotation.biofid.Article");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Article_Type) jcasType).casFeatCode_abstractText);
  }
  public void setAbstractText(String v) {
    if (Article_Type.featOkTst && ((Article_Type) jcasType).casFeat_abstractText == null)
      jcasType.jcas.throwFeatMissing("abstractText", "org.texttechnologylab.annotation.biofid.Article");
    jcasType.ll_cas.ll_setStringValue(addr, ((Article_Type) jcasType).casFeatCode_abstractText, v);
  }
}
