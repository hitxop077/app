package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends XbU7b implements Serializable {
        static final AAnYcst INSTANCE = new AAnYcst();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.XbU7b
        public boolean doEquivalent(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.google.common.base.XbU7b
        public int doHash(Object obj) {
            return obj.hashCode();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends XbU7b implements Serializable {
        static final LNd998w INSTANCE = new LNd998w();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.XbU7b
        public boolean doEquivalent(Object obj, Object obj2) {
            return false;
        }

        @Override // com.google.common.base.XbU7b
        public int doHash(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Serializable {
        private static final long serialVersionUID = 0;
        private final XbU7b equivalence;
        private final Object reference;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            if (this.equivalence.equals(n1vNRFSd.equivalence)) {
                return this.equivalence.equivalent(this.reference, n1vNRFSd.reference);
            }
            return false;
        }

        public Object get() {
            return this.reference;
        }

        public int hashCode() {
            return this.equivalence.hash(this.reference);
        }

        public String toString() {
            return this.equivalence + ".wrap(" + this.reference + ")";
        }

        private N1vNRFSd(XbU7b xbU7b, Object obj) {
            this.equivalence = (XbU7b) O5Z56VT6.uYRSwDm(xbU7b);
            this.reference = obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AXWzg4r, Serializable {
        private static final long serialVersionUID = 0;
        private final XbU7b equivalence;
        private final Object target;

        public RFQ3AA8(XbU7b xbU7b, Object obj) {
            this.equivalence = (XbU7b) O5Z56VT6.uYRSwDm(xbU7b);
            this.target = obj;
        }

        @Override // com.google.common.base.AXWzg4r
        public boolean apply(Object obj) {
            return this.equivalence.equivalent(obj, this.target);
        }

        @Override // com.google.common.base.AXWzg4r
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof RFQ3AA8) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                if (this.equivalence.equals(rfq3aa8.equivalence) && VVpVRy.eszJ2B0a(this.target, rfq3aa8.target)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return VVpVRy.aXYSYCVY(this.equivalence, this.target);
        }

        public String toString() {
            return this.equivalence + ".equivalentTo(" + this.target + ")";
        }
    }

    public static XbU7b equals() {
        return AAnYcst.INSTANCE;
    }

    public static XbU7b identity() {
        return LNd998w.INSTANCE;
    }

    public abstract boolean doEquivalent(Object obj, Object obj2);

    public abstract int doHash(Object obj);

    public final boolean equivalent(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return doEquivalent(obj, obj2);
    }

    public final AXWzg4r equivalentTo(Object obj) {
        return new RFQ3AA8(this, obj);
    }

    public final int hash(Object obj) {
        if (obj == null) {
            return 0;
        }
        return doHash(obj);
    }

    public final <F> XbU7b onResultOf(GU39Hcg gU39Hcg) {
        return new HicDZW(gU39Hcg, this);
    }

    public final <S> XbU7b pairwise() {
        return new VI3TfJlk(this);
    }

    public final <S> N1vNRFSd wrap(S s10) {
        return new N1vNRFSd(s10);
    }
}
