package org.texttechnologylab.annotation.domain;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;
import org.apache.uima.jcas.cas.AnnotationBase;

public class Domain extends AnnotationBase {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Domain.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Domain() {}

  public Domain(int addr, TOP_Type type) {
    super(addr, type);
    readObject();
  }

  public Domain(JCas jcas) {
    super(jcas);
    readObject();
  }

  private void readObject() {}

  public String getId() {
    if (Domain_Type.featOkTst && ((Domain_Type) jcasType).casFeat_id == null)
      jcasType.jcas.throwFeatMissing("id", "org.texttechnologylab.annotation.domain.Domain");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Domain_Type) jcasType).casFeatCode_id);
  }

  public void setId(String v) {
    if (Domain_Type.featOkTst && ((Domain_Type) jcasType).casFeat_id == null)
      jcasType.jcas.throwFeatMissing("id", "org.texttechnologylab.annotation.domain.Domain");
    jcasType.ll_cas.ll_setStringValue(addr, ((Domain_Type) jcasType).casFeatCode_id, v);
  }

  public String getName() {
    if (Domain_Type.featOkTst && ((Domain_Type) jcasType).casFeat_name == null)
      jcasType.jcas.throwFeatMissing("name", "org.texttechnologylab.annotation.domain.Domain");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Domain_Type) jcasType).casFeatCode_name);
  }

  public void setName(String v) {
    if (Domain_Type.featOkTst && ((Domain_Type) jcasType).casFeat_name == null)
      jcasType.jcas.throwFeatMissing("name", "org.texttechnologylab.annotation.domain.Domain");
    jcasType.ll_cas.ll_setStringValue(addr, ((Domain_Type) jcasType).casFeatCode_name, v);
  }

  public String getUri() {
    if (Domain_Type.featOkTst && ((Domain_Type) jcasType).casFeat_uri == null)
      jcasType.jcas.throwFeatMissing("uri", "org.texttechnologylab.annotation.domain.Domain");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Domain_Type) jcasType).casFeatCode_uri);
  }

  public void setUri(String v) {
    if (Domain_Type.featOkTst && ((Domain_Type) jcasType).casFeat_uri == null)
      jcasType.jcas.throwFeatMissing("uri", "org.texttechnologylab.annotation.domain.Domain");
    jcasType.ll_cas.ll_setStringValue(addr, ((Domain_Type) jcasType).casFeatCode_uri, v);
  }

  public String getMetadata() {
    if (Domain_Type.featOkTst && ((Domain_Type) jcasType).casFeat_metadata == null)
      jcasType.jcas.throwFeatMissing("metadata", "org.texttechnologylab.annotation.domain.Domain");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Domain_Type) jcasType).casFeatCode_metadata);
  }

  public void setMetadata(String v) {
    if (Domain_Type.featOkTst && ((Domain_Type) jcasType).casFeat_metadata == null)
      jcasType.jcas.throwFeatMissing("metadata", "org.texttechnologylab.annotation.domain.Domain");
    jcasType.ll_cas.ll_setStringValue(addr, ((Domain_Type) jcasType).casFeatCode_metadata, v);
  }
}
