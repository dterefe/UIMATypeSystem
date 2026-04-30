package org.texttechnologylab.annotation.domain;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Membership_Type extends Association_Type {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = Membership.typeIndexID;
  @SuppressWarnings("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.annotation.domain.Membership");

  final Feature casFeat_whole;
  final int casFeatCode_whole;
  public int getWhole(int addr) {
    if (featOkTst && casFeat_whole == null)
      jcas.throwFeatMissing("whole", "org.texttechnologylab.annotation.domain.Membership");
    return ll_cas.ll_getRefValue(addr, casFeatCode_whole);
  }
  public void setWhole(int addr, int v) {
    if (featOkTst && casFeat_whole == null)
      jcas.throwFeatMissing("whole", "org.texttechnologylab.annotation.domain.Membership");
    ll_cas.ll_setRefValue(addr, casFeatCode_whole, v);
  }

  final Feature casFeat_part;
  final int casFeatCode_part;
  public int getPart(int addr) {
    if (featOkTst && casFeat_part == null)
      jcas.throwFeatMissing("part", "org.texttechnologylab.annotation.domain.Membership");
    return ll_cas.ll_getRefValue(addr, casFeatCode_part);
  }
  public void setPart(int addr, int v) {
    if (featOkTst && casFeat_part == null)
      jcas.throwFeatMissing("part", "org.texttechnologylab.annotation.domain.Membership");
    ll_cas.ll_setRefValue(addr, casFeatCode_part, v);
  }

  final Feature casFeat_order;
  final int casFeatCode_order;
  public int getOrder(int addr) {
    if (featOkTst && casFeat_order == null)
      jcas.throwFeatMissing("order", "org.texttechnologylab.annotation.domain.Membership");
    return ll_cas.ll_getIntValue(addr, casFeatCode_order);
  }
  public void setOrder(int addr, int v) {
    if (featOkTst && casFeat_order == null)
      jcas.throwFeatMissing("order", "org.texttechnologylab.annotation.domain.Membership");
    ll_cas.ll_setIntValue(addr, casFeatCode_order, v);
  }

  public Membership_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl) this.casType, getFSGenerator());
    casFeat_whole = jcas.getRequiredFeatureDE(casType, "whole", "org.texttechnologylab.annotation.domain.Domain", featOkTst);
    casFeatCode_whole = (null == casFeat_whole) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_whole).getCode();
    casFeat_part = jcas.getRequiredFeatureDE(casType, "part", "org.texttechnologylab.annotation.domain.Domain", featOkTst);
    casFeatCode_part = (null == casFeat_part) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_part).getCode();
    casFeat_order = jcas.getRequiredFeatureDE(casType, "order", "uima.cas.Integer", featOkTst);
    casFeatCode_order = (null == casFeat_order) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_order).getCode();
  }
}
