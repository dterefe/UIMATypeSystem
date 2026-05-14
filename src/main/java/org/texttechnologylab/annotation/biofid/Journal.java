package org.texttechnologylab.annotation.biofid;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class Journal extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.biofid.Journal";
  public static final int typeIndexID = JCasRegistry.register(Journal.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Journal() {}

  public Journal(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Journal(JCas jcas) { super(jcas); }
}
