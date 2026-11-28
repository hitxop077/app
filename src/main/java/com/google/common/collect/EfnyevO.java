package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class EfnyevO implements Iterable {
    public final com.google.common.base.U080F njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends EfnyevO {
        public final /* synthetic */ Iterable[] vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends com.google.common.collect.MY3jR {
            public final /* synthetic */ Iterable[] gmzPK;
            public final /* synthetic */ AAnYcst zYD7SXW6;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AAnYcst aAnYcst, int i10, Iterable[] iterableArr) {
                super(i10);
                this.gmzPK = iterableArr;
                this.zYD7SXW6 = aAnYcst;
            }

            @Override // com.google.common.collect.MY3jR
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public Iterator eszJ2B0a(int i10) {
                return this.gmzPK[i10].iterator();
            }
        }

        public AAnYcst(Iterable[] iterableArr) {
            this.vo5p9AUA = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            Iterable[] iterableArr = this.vo5p9AUA;
            return DfHk7.zDWsfFRp(new MY3jR(this, iterableArr.length, iterableArr));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends EfnyevO {
        public final /* synthetic */ Iterable vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Iterable iterable, Iterable iterable2) {
            super(iterable);
            this.vo5p9AUA = iterable2;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.vo5p9AUA.iterator();
        }
    }

    public EfnyevO() {
        this.njNibPNp = com.google.common.base.U080F.absent();
    }

    public static EfnyevO aXYSYCVY(Iterable iterable, Iterable iterable2) {
        return eLbhX59K(iterable, iterable2);
    }

    public static EfnyevO eLbhX59K(Iterable... iterableArr) {
        for (Iterable iterable : iterableArr) {
            com.google.common.base.O5Z56VT6.uYRSwDm(iterable);
        }
        return new AAnYcst(iterableArr);
    }

    public static EfnyevO ivfTYNl(Iterable iterable) {
        return iterable instanceof EfnyevO ? (EfnyevO) iterable : new MY3jR(iterable, iterable);
    }

    public final Iterable dUI84() {
        return (Iterable) this.njNibPNp.or(this);
    }

    public final GAJbYy qLLw0g() {
        return GAJbYy.copyOf(dUI84());
    }

    public String toString() {
        return JnxaAci.mTWLV(dUI84());
    }

    public final EfnyevO zDWsfFRp(com.google.common.base.AXWzg4r aXWzg4r) {
        return ivfTYNl(JnxaAci.ivfTYNl(dUI84(), aXWzg4r));
    }

    public EfnyevO(Iterable iterable) {
        this.njNibPNp = com.google.common.base.U080F.of(iterable);
    }
}
