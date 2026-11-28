package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Jgaqro extends ANdw3bYe {
    static final Jgaqro EMPTY = new Jgaqro(XHtY1tQ.aXYSYCVY());
    final transient XHtY1tQ contents;
    private transient GAJbYy elementSet;
    private final transient int size;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends SvaBAkIt {
        private AAnYcst() {
        }

        @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public boolean contains(Object obj) {
            return Jgaqro.this.contains(obj);
        }

        @Override // com.google.common.collect.SvaBAkIt
        public Object get(int i10) {
            return Jgaqro.this.contents.rjljd6i(i10);
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Jgaqro.this.contents.wtGiK9b();
        }

        @Override // com.google.common.collect.SvaBAkIt, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final Object[] elements;

        public RFQ3AA8(QwG7ExJ qwG7ExJ) {
            int size = qwG7ExJ.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i10 = 0;
            for (QwG7ExJ.MY3jR mY3jR : qwG7ExJ.entrySet()) {
                this.elements[i10] = mY3jR.getElement();
                this.counts[i10] = mY3jR.getCount();
                i10++;
            }
        }

        public Object readResolve() {
            ANdw3bYe.AAnYcst aAnYcst = new ANdw3bYe.AAnYcst(this.elements.length);
            int i10 = 0;
            while (true) {
                Object[] objArr = this.elements;
                if (i10 >= objArr.length) {
                    return aAnYcst.ivfTYNl();
                }
                aAnYcst.qLLw0g(objArr[i10], this.counts[i10]);
                i10++;
            }
        }
    }

    public Jgaqro(XHtY1tQ xHtY1tQ) {
        this.contents = xHtY1tQ;
        long jQLLw0g = 0;
        for (int i10 = 0; i10 < xHtY1tQ.wtGiK9b(); i10++) {
            jQLLw0g += (long) xHtY1tQ.qLLw0g(i10);
        }
        this.size = com.google.common.primitives.LNd998w.rjljd6i(jQLLw0g);
    }

    @Override // com.google.common.collect.ANdw3bYe, com.google.common.collect.QwG7ExJ
    public int count(Object obj) {
        return this.contents.osx7Pl0E(obj);
    }

    @Override // com.google.common.collect.ANdw3bYe
    public QwG7ExJ.MY3jR getEntry(int i10) {
        return this.contents.dUI84(i10);
    }

    @Override // com.google.common.collect.Wl27nX2
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.ANdw3bYe, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return new RFQ3AA8(this);
    }

    @Override // com.google.common.collect.ANdw3bYe, com.google.common.collect.QwG7ExJ
    public GAJbYy elementSet() {
        GAJbYy gAJbYy = this.elementSet;
        if (gAJbYy != null) {
            return gAJbYy;
        }
        AAnYcst aAnYcst = new AAnYcst();
        this.elementSet = aAnYcst;
        return aAnYcst;
    }
}
