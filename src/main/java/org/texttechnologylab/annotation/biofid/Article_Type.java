package org.texttechnologylab.annotation.biofid;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain_Type;

public class Article_Type extends Domain_Type {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = Article.typeIndexID;
  @SuppressWarnings("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.annotation.biofid.Article");

  final Feature casFeat_year;
  final int casFeatCode_year;
  public String getYear(int addr) {
    if (featOkTst && casFeat_year == null)
      jcas.throwFeatMissing("year", "org.texttechnologylab.annotation.biofid.Article");
    return ll_cas.ll_getStringValue(addr, casFeatCode_year);
  }
  public void setYear(int addr, String v) {
    if (featOkTst && casFeat_year == null)
      jcas.throwFeatMissing("year", "org.texttechnologylab.annotation.biofid.Article");
    ll_cas.ll_setStringValue(addr, casFeatCode_year, v);
  }

  final Feature casFeat_language;
  final int casFeatCode_language;
  public String getLanguage(int addr) {
    if (featOkTst && casFeat_language == null)
      jcas.throwFeatMissing("language", "org.texttechnologylab.annotation.biofid.Article");
    return ll_cas.ll_getStringValue(addr, casFeatCode_language);
  }
  public void setLanguage(int addr, String v) {
    if (featOkTst && casFeat_language == null)
      jcas.throwFeatMissing("language", "org.texttechnologylab.annotation.biofid.Article");
    ll_cas.ll_setStringValue(addr, casFeatCode_language, v);
  }

  final Feature casFeat_kind;
  final int casFeatCode_kind;
  public String getKind(int addr) {
    if (featOkTst && casFeat_kind == null)
      jcas.throwFeatMissing("kind", "org.texttechnologylab.annotation.biofid.Article");
    return ll_cas.ll_getStringValue(addr, casFeatCode_kind);
  }
  public void setKind(int addr, String v) {
    if (featOkTst && casFeat_kind == null)
      jcas.throwFeatMissing("kind", "org.texttechnologylab.annotation.biofid.Article");
    ll_cas.ll_setStringValue(addr, casFeatCode_kind, v);
  }

  final Feature casFeat_vendor;
  final int casFeatCode_vendor;
  public String getVendor(int addr) {
    if (featOkTst && casFeat_vendor == null)
      jcas.throwFeatMissing("vendor", "org.texttechnologylab.annotation.biofid.Article");
    return ll_cas.ll_getStringValue(addr, casFeatCode_vendor);
  }
  public void setVendor(int addr, String v) {
    if (featOkTst && casFeat_vendor == null)
      jcas.throwFeatMissing("vendor", "org.texttechnologylab.annotation.biofid.Article");
    ll_cas.ll_setStringValue(addr, casFeatCode_vendor, v);
  }

  final Feature casFeat_doi;
  final int casFeatCode_doi;
  public String getDoi(int addr) {
    if (featOkTst && casFeat_doi == null)
      jcas.throwFeatMissing("doi", "org.texttechnologylab.annotation.biofid.Article");
    return ll_cas.ll_getStringValue(addr, casFeatCode_doi);
  }
  public void setDoi(int addr, String v) {
    if (featOkTst && casFeat_doi == null)
      jcas.throwFeatMissing("doi", "org.texttechnologylab.annotation.biofid.Article");
    ll_cas.ll_setStringValue(addr, casFeatCode_doi, v);
  }

  final Feature casFeat_license;
  final int casFeatCode_license;
  public String getLicense(int addr) {
    if (featOkTst && casFeat_license == null)
      jcas.throwFeatMissing("license", "org.texttechnologylab.annotation.biofid.Article");
    return ll_cas.ll_getStringValue(addr, casFeatCode_license);
  }
  public void setLicense(int addr, String v) {
    if (featOkTst && casFeat_license == null)
      jcas.throwFeatMissing("license", "org.texttechnologylab.annotation.biofid.Article");
    ll_cas.ll_setStringValue(addr, casFeatCode_license, v);
  }

  final Feature casFeat_pdf;
  final int casFeatCode_pdf;
  public String getPdf(int addr) {
    if (featOkTst && casFeat_pdf == null)
      jcas.throwFeatMissing("pdf", "org.texttechnologylab.annotation.biofid.Article");
    return ll_cas.ll_getStringValue(addr, casFeatCode_pdf);
  }
  public void setPdf(int addr, String v) {
    if (featOkTst && casFeat_pdf == null)
      jcas.throwFeatMissing("pdf", "org.texttechnologylab.annotation.biofid.Article");
    ll_cas.ll_setStringValue(addr, casFeatCode_pdf, v);
  }

  final Feature casFeat_pages;
  final int casFeatCode_pages;
  public String getPages(int addr) {
    if (featOkTst && casFeat_pages == null)
      jcas.throwFeatMissing("pages", "org.texttechnologylab.annotation.biofid.Article");
    return ll_cas.ll_getStringValue(addr, casFeatCode_pages);
  }
  public void setPages(int addr, String v) {
    if (featOkTst && casFeat_pages == null)
      jcas.throwFeatMissing("pages", "org.texttechnologylab.annotation.biofid.Article");
    ll_cas.ll_setStringValue(addr, casFeatCode_pages, v);
  }

  final Feature casFeat_abstractText;
  final int casFeatCode_abstractText;
  public String getAbstractText(int addr) {
    if (featOkTst && casFeat_abstractText == null)
      jcas.throwFeatMissing("abstractText", "org.texttechnologylab.annotation.biofid.Article");
    return ll_cas.ll_getStringValue(addr, casFeatCode_abstractText);
  }
  public void setAbstractText(int addr, String v) {
    if (featOkTst && casFeat_abstractText == null)
      jcas.throwFeatMissing("abstractText", "org.texttechnologylab.annotation.biofid.Article");
    ll_cas.ll_setStringValue(addr, casFeatCode_abstractText, v);
  }

  public Article_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl) this.casType, getFSGenerator());
    casFeat_year = jcas.getRequiredFeatureDE(casType, "year", "uima.cas.String", featOkTst);
    casFeatCode_year = (null == casFeat_year) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_year).getCode();
    casFeat_language = jcas.getRequiredFeatureDE(casType, "language", "uima.cas.String", featOkTst);
    casFeatCode_language = (null == casFeat_language) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_language).getCode();
    casFeat_kind = jcas.getRequiredFeatureDE(casType, "kind", "uima.cas.String", featOkTst);
    casFeatCode_kind = (null == casFeat_kind) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_kind).getCode();
    casFeat_vendor = jcas.getRequiredFeatureDE(casType, "vendor", "uima.cas.String", featOkTst);
    casFeatCode_vendor = (null == casFeat_vendor) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_vendor).getCode();
    casFeat_doi = jcas.getRequiredFeatureDE(casType, "doi", "uima.cas.String", featOkTst);
    casFeatCode_doi = (null == casFeat_doi) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_doi).getCode();
    casFeat_license = jcas.getRequiredFeatureDE(casType, "license", "uima.cas.String", featOkTst);
    casFeatCode_license = (null == casFeat_license) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_license).getCode();
    casFeat_pdf = jcas.getRequiredFeatureDE(casType, "pdf", "uima.cas.String", featOkTst);
    casFeatCode_pdf = (null == casFeat_pdf) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_pdf).getCode();
    casFeat_pages = jcas.getRequiredFeatureDE(casType, "pages", "uima.cas.String", featOkTst);
    casFeatCode_pages = (null == casFeat_pages) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_pages).getCode();
    casFeat_abstractText = jcas.getRequiredFeatureDE(casType, "abstractText", "uima.cas.String", featOkTst);
    casFeatCode_abstractText = (null == casFeat_abstractText) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_abstractText).getCode();
  }
}
