package org.texttechnologylab.annotation.uce;

import org.apache.uima.cas.Feature;
import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.tcas.Annotation;

public class Permission extends Annotation {
  public static final String _TypeName = "org.texttechnologylab.annotation.uce.Permission";
  public static final int typeIndexID = JCasRegistry.register(Permission.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Permission() {}

  public Permission(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Permission(JCas jcas) { super(jcas); }

  public Permission(JCas jcas, int begin, int end) {
    super(jcas, begin, end);
  }

  private String getStringFeature(String name) {
    Feature feature = getType().getFeatureByBaseName(name);
    return feature == null ? null : getStringValue(feature);
  }

  private void setStringFeature(String name, String value) {
    Feature feature = getType().getFeatureByBaseName(name);
    if (feature != null) {
      setStringValue(feature, value);
    }
  }

  public String getPermissionType() { return getStringFeature("permissionType"); }

  public void setPermissionType(String value) { setStringFeature("permissionType", value); }

  public String getPermissionLevel() { return getStringFeature("permissionLevel"); }

  public void setPermissionLevel(String value) { setStringFeature("permissionLevel", value); }

  public String getUser() { return getStringFeature("user"); }

  public void setUser(String value) { setStringFeature("user", value); }
}
