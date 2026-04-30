package org.texttechnologylab.annotation.domain;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Equivalence_Type extends Association_Type {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = Equivalence.typeIndexID;
  @SuppressWarnings("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.annotation.domain.Equivalence");

  final Feature casFeat_one;
  final int casFeatCode_one;
  public int getOne(int addr) {
    if (featOkTst && casFeat_one == null)
      jcas.throwFeatMissing("one", "org.texttechnologylab.annotation.domain.Equivalence");
    return ll_cas.ll_getRefValue(addr, casFeatCode_one);
  }
  public void setOne(int addr, int v) {
    if (featOkTst && casFeat_one == null)
      jcas.throwFeatMissing("one", "org.texttechnologylab.annotation.domain.Equivalence");
    ll_cas.ll_setRefValue(addr, casFeatCode_one, v);
  }

  final Feature casFeat_other;
  final int casFeatCode_other;
  public int getOther(int addr) {
    if (featOkTst && casFeat_other == null)
      jcas.throwFeatMissing("other", "org.texttechnologylab.annotation.domain.Equivalence");
    return ll_cas.ll_getRefValue(addr, casFeatCode_other);
  }
  public void setOther(int addr, int v) {
    if (featOkTst && casFeat_other == null)
      jcas.throwFeatMissing("other", "org.texttechnologylab.annotation.domain.Equivalence");
    ll_cas.ll_setRefValue(addr, casFeatCode_other, v);
  }

  final Feature casFeat_basis;
  final int casFeatCode_basis;
  public String getBasis(int addr) {
    if (featOkTst && casFeat_basis == null)
      jcas.throwFeatMissing("basis", "org.texttechnologylab.annotation.domain.Equivalence");
    return ll_cas.ll_getStringValue(addr, casFeatCode_basis);
  }
  public void setBasis(int addr, String v) {
    if (featOkTst && casFeat_basis == null)
      jcas.throwFeatMissing("basis", "org.texttechnologylab.annotation.domain.Equivalence");
    ll_cas.ll_setStringValue(addr, casFeatCode_basis, v);
  }

  public Equivalence_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl) this.casType, getFSGenerator());
    casFeat_one = jcas.getRequiredFeatureDE(casType, "one", "org.texttechnologylab.annotation.domain.Domain", featOkTst);
    casFeatCode_one = (null == casFeat_one) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_one).getCode();
    casFeat_other = jcas.getRequiredFeatureDE(casType, "other", "org.texttechnologylab.annotation.domain.Domain", featOkTst);
    casFeatCode_other = (null == casFeat_other) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_other).getCode();
    casFeat_basis = jcas.getRequiredFeatureDE(casType, "basis", "uima.cas.String", featOkTst);
    casFeatCode_basis = (null == casFeat_basis) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_basis).getCode();
  }
}
