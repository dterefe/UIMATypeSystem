package org.texttechnologylab.annotation.domain;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.Type;
import org.apache.uima.cas.impl.FeatureImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.AnnotationBase_Type;

public class Domain_Type extends AnnotationBase_Type {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = Domain.typeIndexID;
  @SuppressWarnings("hiding")
  public final static boolean featOkTst = JCasRegistry.getFeatOkTst("org.texttechnologylab.annotation.domain.Domain");

  final Feature casFeat_id;
  final int casFeatCode_id;
  public String getId(int addr) {
    if (featOkTst && casFeat_id == null)
      jcas.throwFeatMissing("id", "org.texttechnologylab.annotation.domain.Domain");
    return ll_cas.ll_getStringValue(addr, casFeatCode_id);
  }
  public void setId(int addr, String v) {
    if (featOkTst && casFeat_id == null)
      jcas.throwFeatMissing("id", "org.texttechnologylab.annotation.domain.Domain");
    ll_cas.ll_setStringValue(addr, casFeatCode_id, v);
  }

  final Feature casFeat_name;
  final int casFeatCode_name;
  public String getName(int addr) {
    if (featOkTst && casFeat_name == null)
      jcas.throwFeatMissing("name", "org.texttechnologylab.annotation.domain.Domain");
    return ll_cas.ll_getStringValue(addr, casFeatCode_name);
  }
  public void setName(int addr, String v) {
    if (featOkTst && casFeat_name == null)
      jcas.throwFeatMissing("name", "org.texttechnologylab.annotation.domain.Domain");
    ll_cas.ll_setStringValue(addr, casFeatCode_name, v);
  }

  final Feature casFeat_uri;
  final int casFeatCode_uri;
  public String getUri(int addr) {
    if (featOkTst && casFeat_uri == null)
      jcas.throwFeatMissing("uri", "org.texttechnologylab.annotation.domain.Domain");
    return ll_cas.ll_getStringValue(addr, casFeatCode_uri);
  }
  public void setUri(int addr, String v) {
    if (featOkTst && casFeat_uri == null)
      jcas.throwFeatMissing("uri", "org.texttechnologylab.annotation.domain.Domain");
    ll_cas.ll_setStringValue(addr, casFeatCode_uri, v);
  }

  final Feature casFeat_metadata;
  final int casFeatCode_metadata;
  public String getMetadata(int addr) {
    if (featOkTst && casFeat_metadata == null)
      jcas.throwFeatMissing("metadata", "org.texttechnologylab.annotation.domain.Domain");
    return ll_cas.ll_getStringValue(addr, casFeatCode_metadata);
  }
  public void setMetadata(int addr, String v) {
    if (featOkTst && casFeat_metadata == null)
      jcas.throwFeatMissing("metadata", "org.texttechnologylab.annotation.domain.Domain");
    ll_cas.ll_setStringValue(addr, casFeatCode_metadata, v);
  }

  public Domain_Type(JCas jcas, Type casType) {
    super(jcas, casType);
    casImpl.getFSClassRegistry().addGeneratorForType((TypeImpl) this.casType, getFSGenerator());
    casFeat_id = jcas.getRequiredFeatureDE(casType, "id", "uima.cas.String", featOkTst);
    casFeatCode_id = (null == casFeat_id) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_id).getCode();
    casFeat_name = jcas.getRequiredFeatureDE(casType, "name", "uima.cas.String", featOkTst);
    casFeatCode_name = (null == casFeat_name) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_name).getCode();
    casFeat_uri = jcas.getRequiredFeatureDE(casType, "uri", "uima.cas.String", featOkTst);
    casFeatCode_uri = (null == casFeat_uri) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_uri).getCode();
    casFeat_metadata = jcas.getRequiredFeatureDE(casType, "metadata", "uima.cas.String", featOkTst);
    casFeatCode_metadata = (null == casFeat_metadata) ? JCas.INVALID_FEATURE_CODE : ((FeatureImpl) casFeat_metadata).getCode();
  }
}
