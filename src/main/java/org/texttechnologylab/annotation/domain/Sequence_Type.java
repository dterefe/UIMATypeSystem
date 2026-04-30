package org.texttechnologylab.annotation.domain;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Sequence_Type extends Association_Type {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = Sequence.typeIndexID;
  @SuppressWarnings("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.annotation.domain.Sequence");

  final Feature casFeat_previous;
  final int casFeatCode_previous;
  public int getPrevious(int addr) {
    if (featOkTst && casFeat_previous == null)
      jcas.throwFeatMissing("previous", "org.texttechnologylab.annotation.domain.Sequence");
    return ll_cas.ll_getRefValue(addr, casFeatCode_previous);
  }
  public void setPrevious(int addr, int v) {
    if (featOkTst && casFeat_previous == null)
      jcas.throwFeatMissing("previous", "org.texttechnologylab.annotation.domain.Sequence");
    ll_cas.ll_setRefValue(addr, casFeatCode_previous, v);
  }

  final Feature casFeat_next;
  final int casFeatCode_next;
  public int getNext(int addr) {
    if (featOkTst && casFeat_next == null)
      jcas.throwFeatMissing("next", "org.texttechnologylab.annotation.domain.Sequence");
    return ll_cas.ll_getRefValue(addr, casFeatCode_next);
  }
  public void setNext(int addr, int v) {
    if (featOkTst && casFeat_next == null)
      jcas.throwFeatMissing("next", "org.texttechnologylab.annotation.domain.Sequence");
    ll_cas.ll_setRefValue(addr, casFeatCode_next, v);
  }

  final Feature casFeat_order;
  final int casFeatCode_order;
  public int getOrder(int addr) {
    if (featOkTst && casFeat_order == null)
      jcas.throwFeatMissing("order", "org.texttechnologylab.annotation.domain.Sequence");
    return ll_cas.ll_getIntValue(addr, casFeatCode_order);
  }
  public void setOrder(int addr, int v) {
    if (featOkTst && casFeat_order == null)
      jcas.throwFeatMissing("order", "org.texttechnologylab.annotation.domain.Sequence");
    ll_cas.ll_setIntValue(addr, casFeatCode_order, v);
  }

  public Sequence_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl) this.casType, getFSGenerator());
    casFeat_previous = jcas.getRequiredFeatureDE(casType, "previous", "org.texttechnologylab.annotation.domain.Domain", featOkTst);
    casFeatCode_previous = (null == casFeat_previous) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_previous).getCode();
    casFeat_next = jcas.getRequiredFeatureDE(casType, "next", "org.texttechnologylab.annotation.domain.Domain", featOkTst);
    casFeatCode_next = (null == casFeat_next) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_next).getCode();
    casFeat_order = jcas.getRequiredFeatureDE(casType, "order", "uima.cas.Integer", featOkTst);
    casFeatCode_order = (null == casFeat_order) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_order).getCode();
  }
}
