package org.texttechnologylab.annotation.biofid;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class Collection extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.biofid.Collection";
  public static final int typeIndexID = JCasRegistry.register(Collection.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Collection() {}

  public Collection(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Collection(JCas jcas) { super(jcas); }
}
