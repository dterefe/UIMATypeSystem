package org.texttechnologylab.annotation.domain;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Reference_Type extends Association_Type {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = Reference.typeIndexID;
  @SuppressWarnings("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.annotation.domain.Reference");

  final Feature casFeat_context;
  final int casFeatCode_context;
  public int getContext(int addr) {
    if (featOkTst && casFeat_context == null)
      jcas.throwFeatMissing("context", "org.texttechnologylab.annotation.domain.Reference");
    return ll_cas.ll_getRefValue(addr, casFeatCode_context);
  }
  public void setContext(int addr, int v) {
    if (featOkTst && casFeat_context == null)
      jcas.throwFeatMissing("context", "org.texttechnologylab.annotation.domain.Reference");
    ll_cas.ll_setRefValue(addr, casFeatCode_context, v);
  }

  final Feature casFeat_referent;
  final int casFeatCode_referent;
  public int getReferent(int addr) {
    if (featOkTst && casFeat_referent == null)
      jcas.throwFeatMissing("referent", "org.texttechnologylab.annotation.domain.Reference");
    return ll_cas.ll_getRefValue(addr, casFeatCode_referent);
  }
  public void setReferent(int addr, int v) {
    if (featOkTst && casFeat_referent == null)
      jcas.throwFeatMissing("referent", "org.texttechnologylab.annotation.domain.Reference");
    ll_cas.ll_setRefValue(addr, casFeatCode_referent, v);
  }

  final Feature casFeat_role;
  final int casFeatCode_role;
  public String getRole(int addr) {
    if (featOkTst && casFeat_role == null)
      jcas.throwFeatMissing("role", "org.texttechnologylab.annotation.domain.Reference");
    return ll_cas.ll_getStringValue(addr, casFeatCode_role);
  }
  public void setRole(int addr, String v) {
    if (featOkTst && casFeat_role == null)
      jcas.throwFeatMissing("role", "org.texttechnologylab.annotation.domain.Reference");
    ll_cas.ll_setStringValue(addr, casFeatCode_role, v);
  }

  public Reference_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl) this.casType, getFSGenerator());
    casFeat_context = jcas.getRequiredFeatureDE(casType, "context", "org.texttechnologylab.annotation.domain.Domain", featOkTst);
    casFeatCode_context = (null == casFeat_context) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_context).getCode();
    casFeat_referent = jcas.getRequiredFeatureDE(casType, "referent", "org.texttechnologylab.annotation.domain.Domain", featOkTst);
    casFeatCode_referent = (null == casFeat_referent) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_referent).getCode();
    casFeat_role = jcas.getRequiredFeatureDE(casType, "role", "uima.cas.String", featOkTst);
    casFeatCode_role = (null == casFeat_role) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_role).getCode();
  }
}
