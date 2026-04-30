package org.texttechnologylab.annotation.biofid;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain_Type;

public class Page_Type extends Domain_Type {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = Page.typeIndexID;
  @SuppressWarnings("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.annotation.biofid.Page");

  final Feature casFeat_number;
  final int casFeatCode_number;
  public int getNumber(int addr) {
    if (featOkTst && casFeat_number == null)
      jcas.throwFeatMissing("number", "org.texttechnologylab.annotation.biofid.Page");
    return ll_cas.ll_getIntValue(addr, casFeatCode_number);
  }
  public void setNumber(int addr, int v) {
    if (featOkTst && casFeat_number == null)
      jcas.throwFeatMissing("number", "org.texttechnologylab.annotation.biofid.Page");
    ll_cas.ll_setIntValue(addr, casFeatCode_number, v);
  }

  public Page_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl) this.casType, getFSGenerator());
    casFeat_number = jcas.getRequiredFeatureDE(casType, "number", "uima.cas.Integer", featOkTst);
    casFeatCode_number = (null == casFeat_number) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_number).getCode();
  }
}
