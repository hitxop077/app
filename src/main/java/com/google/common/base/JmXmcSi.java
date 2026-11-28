package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements AXWzg4r, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends AXWzg4r> components;

        @Override // com.google.common.base.AXWzg4r
        public boolean apply(Object obj) {
            for (int i10 = 0; i10 < this.components.size(); i10++) {
                if (!this.components.get(i10).apply(obj)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.AXWzg4r
        public boolean equals(Object obj) {
            if (obj instanceof AAnYcst) {
                return this.components.equals(((AAnYcst) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 306654252;
        }

        public String toString() {
            return JmXmcSi.dUI84("and", this.components);
        }

        private AAnYcst(List<? extends AXWzg4r> list) {
            this.components = list;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements AXWzg4r, Serializable {
        private static final long serialVersionUID = 0;
        final AXWzg4r predicate;

        public LNd998w(AXWzg4r aXWzg4r) {
            this.predicate = (AXWzg4r) O5Z56VT6.uYRSwDm(aXWzg4r);
        }

        @Override // com.google.common.base.AXWzg4r
        public boolean apply(Object obj) {
            return !this.predicate.apply(obj);
        }

        @Override // com.google.common.base.AXWzg4r
        public boolean equals(Object obj) {
            if (obj instanceof LNd998w) {
                return this.predicate.equals(((LNd998w) obj).predicate);
            }
            return false;
        }

        public int hashCode() {
            return ~this.predicate.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.predicate + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements AXWzg4r, Serializable {
        private static final long serialVersionUID = 0;
        private final Object target;

        @Override // com.google.common.base.AXWzg4r
        public boolean apply(Object obj) {
            return this.target.equals(obj);
        }

        @Override // com.google.common.base.AXWzg4r
        public boolean equals(Object obj) {
            if (obj instanceof RFQ3AA8) {
                return this.target.equals(((RFQ3AA8) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.target + ")";
        }

        private RFQ3AA8(Object obj) {
            this.target = obj;
        }

        public <T> AXWzg4r withNarrowedType() {
            return this;
        }
    }

    public static AXWzg4r aXYSYCVY(AXWzg4r aXWzg4r, AXWzg4r aXWzg4r2) {
        return new AAnYcst(eLbhX59K((AXWzg4r) O5Z56VT6.uYRSwDm(aXWzg4r), (AXWzg4r) O5Z56VT6.uYRSwDm(aXWzg4r2)));
    }

    public static String dUI84(String str, Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : iterable) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static List eLbhX59K(AXWzg4r aXWzg4r, AXWzg4r aXWzg4r2) {
        return Arrays.asList(aXWzg4r, aXWzg4r2);
    }

    public static AXWzg4r ivfTYNl() {
        return N1vNRFSd.IS_NULL.withNarrowedType();
    }

    public static AXWzg4r osx7Pl0E(AXWzg4r aXWzg4r) {
        return new LNd998w(aXWzg4r);
    }

    public static AXWzg4r zDWsfFRp(Object obj) {
        return obj == null ? ivfTYNl() : new RFQ3AA8(obj).withNarrowedType();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd implements AXWzg4r {
        public static final N1vNRFSd ALWAYS_TRUE = new MY3jR("ALWAYS_TRUE", 0);
        public static final N1vNRFSd ALWAYS_FALSE = new AAnYcst("ALWAYS_FALSE", 1);
        public static final N1vNRFSd IS_NULL = new RFQ3AA8("IS_NULL", 2);
        public static final N1vNRFSd NOT_NULL = new LNd998w("NOT_NULL", 3);
        private static final /* synthetic */ N1vNRFSd[] $VALUES = $values();

        /* JADX INFO: compiled from: Obfuscated */
        public final enum AAnYcst extends N1vNRFSd {
            public AAnYcst(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.base.JmXmcSi.N1vNRFSd, com.google.common.base.AXWzg4r
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum LNd998w extends N1vNRFSd {
            public LNd998w(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.base.JmXmcSi.N1vNRFSd, com.google.common.base.AXWzg4r
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum MY3jR extends N1vNRFSd {
            public MY3jR(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.base.JmXmcSi.N1vNRFSd, com.google.common.base.AXWzg4r
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public final enum RFQ3AA8 extends N1vNRFSd {
            public RFQ3AA8(String str, int i10) {
                super(str, i10);
            }

            @Override // com.google.common.base.JmXmcSi.N1vNRFSd, com.google.common.base.AXWzg4r
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        private static /* synthetic */ N1vNRFSd[] $values() {
            return new N1vNRFSd[]{ALWAYS_TRUE, ALWAYS_FALSE, IS_NULL, NOT_NULL};
        }

        private N1vNRFSd(String str, int i10) {
            super(str, i10);
        }

        public static N1vNRFSd valueOf(String str) {
            return (N1vNRFSd) Enum.valueOf(N1vNRFSd.class, str);
        }

        public static N1vNRFSd[] values() {
            return (N1vNRFSd[]) $VALUES.clone();
        }

        @Override // com.google.common.base.AXWzg4r
        public abstract /* synthetic */ boolean apply(Object obj);

        public <T> AXWzg4r withNarrowedType() {
            return this;
        }
    }
}
