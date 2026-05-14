package org.texttechnologylab.annotation.ocr.abbyy;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Block extends StructuralElement {
  public static final String _TypeName = "org.texttechnologylab.annotation.ocr.abbyy.Block";
  public static final int typeIndexID = JCasRegistry.register(Block.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Block() {}

  public Block(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Block(JCas jcas) { super(jcas); }

  public Block(JCas jcas, int begin, int end) { super(jcas, begin, end); }

  public String getBlockType() { return getStringFeature("blockType"); }

  public void setBlockType(String value) { setStringFeature("blockType", value); }

  public String getBlockName() { return getStringFeature("blockName"); }

  public void setBlockName(String value) { setStringFeature("blockName", value); }
}
