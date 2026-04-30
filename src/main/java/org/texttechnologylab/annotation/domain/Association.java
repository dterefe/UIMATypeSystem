package org.texttechnologylab.annotation.domain;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;
import org.apache.uima.jcas.cas.AnnotationBase;

public class Association extends AnnotationBase {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Association.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Association() {}
  public Association(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Association(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}

  public String getId() {
    if (Association_Type.featOkTst && ((Association_Type) jcasType).casFeat_id == null)
      jcasType.jcas.throwFeatMissing("id", "org.texttechnologylab.annotation.domain.Association");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Association_Type) jcasType).casFeatCode_id);
  }

  public void setId(String v) {
    if (Association_Type.featOkTst && ((Association_Type) jcasType).casFeat_id == null)
      jcasType.jcas.throwFeatMissing("id", "org.texttechnologylab.annotation.domain.Association");
    jcasType.ll_cas.ll_setStringValue(addr, ((Association_Type) jcasType).casFeatCode_id, v);
  }

  public String getName() {
    if (Association_Type.featOkTst && ((Association_Type) jcasType).casFeat_name == null)
      jcasType.jcas.throwFeatMissing("name", "org.texttechnologylab.annotation.domain.Association");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Association_Type) jcasType).casFeatCode_name);
  }

  public void setName(String v) {
    if (Association_Type.featOkTst && ((Association_Type) jcasType).casFeat_name == null)
      jcasType.jcas.throwFeatMissing("name", "org.texttechnologylab.annotation.domain.Association");
    jcasType.ll_cas.ll_setStringValue(addr, ((Association_Type) jcasType).casFeatCode_name, v);
  }

  public String getMetadata() {
    if (Association_Type.featOkTst && ((Association_Type) jcasType).casFeat_metadata == null)
      jcasType.jcas.throwFeatMissing("metadata", "org.texttechnologylab.annotation.domain.Association");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Association_Type) jcasType).casFeatCode_metadata);
  }

  public void setMetadata(String v) {
    if (Association_Type.featOkTst && ((Association_Type) jcasType).casFeat_metadata == null)
      jcasType.jcas.throwFeatMissing("metadata", "org.texttechnologylab.annotation.domain.Association");
    jcasType.ll_cas.ll_setStringValue(addr, ((Association_Type) jcasType).casFeatCode_metadata, v);
  }
}
