package org.texttechnologylab.annotation.biofid;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain_Type;

public class Volume_Type extends Domain_Type {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = Volume.typeIndexID;
  @SuppressWarnings("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.annotation.biofid.Volume");

  final Feature casFeat_number;
  final int casFeatCode_number;
  public String getNumber(int addr) {
    if (featOkTst && casFeat_number == null)
      jcas.throwFeatMissing("number", "org.texttechnologylab.annotation.biofid.Volume");
    return ll_cas.ll_getStringValue(addr, casFeatCode_number);
  }
  public void setNumber(int addr, String v) {
    if (featOkTst && casFeat_number == null)
      jcas.throwFeatMissing("number", "org.texttechnologylab.annotation.biofid.Volume");
    ll_cas.ll_setStringValue(addr, casFeatCode_number, v);
  }

  final Feature casFeat_year;
  final int casFeatCode_year;
  public String getYear(int addr) {
    if (featOkTst && casFeat_year == null)
      jcas.throwFeatMissing("year", "org.texttechnologylab.annotation.biofid.Volume");
    return ll_cas.ll_getStringValue(addr, casFeatCode_year);
  }
  public void setYear(int addr, String v) {
    if (featOkTst && casFeat_year == null)
      jcas.throwFeatMissing("year", "org.texttechnologylab.annotation.biofid.Volume");
    ll_cas.ll_setStringValue(addr, casFeatCode_year, v);
  }

  public Volume_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl) this.casType, getFSGenerator());
    casFeat_number = jcas.getRequiredFeatureDE(casType, "number", "uima.cas.String", featOkTst);
    casFeatCode_number = (null == casFeat_number) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_number).getCode();
    casFeat_year = jcas.getRequiredFeatureDE(casType, "year", "uima.cas.String", featOkTst);
    casFeatCode_year = (null == casFeat_year) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_year).getCode();
  }
}
