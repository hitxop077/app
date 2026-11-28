package com.google.common.collect;

import java.io.Serializable;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IDClkQ0 implements Comparable, Serializable {
    private static final long serialVersionUID = 0;
    final Comparable endpoint;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends IDClkQ0 {
        private static final AAnYcst INSTANCE = new AAnYcst();
        private static final long serialVersionUID = 0;

        private AAnYcst() {
            super("");
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.collect.IDClkQ0, java.lang.Comparable
        public int compareTo(IDClkQ0 iDClkQ0) {
            return iDClkQ0 == this ? 0 : 1;
        }

        @Override // com.google.common.collect.IDClkQ0
        public void describeAsLowerBound(StringBuilder sb2) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.IDClkQ0
        public void describeAsUpperBound(StringBuilder sb2) {
            sb2.append("+∞)");
        }

        @Override // com.google.common.collect.IDClkQ0
        public Comparable<?> endpoint() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.IDClkQ0
        public Comparable<?> greatestValueBelow(IGmZk iGmZk) {
            return iGmZk.maxValue();
        }

        @Override // com.google.common.collect.IDClkQ0
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.IDClkQ0
        public boolean isLessThan(Comparable<?> comparable) {
            return false;
        }

        @Override // com.google.common.collect.IDClkQ0
        public Comparable<?> leastValueAbove(IGmZk iGmZk) {
            throw new AssertionError();
        }

        public String toString() {
            return "+∞";
        }

        @Override // com.google.common.collect.IDClkQ0
        public U080F typeAsLowerBound() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.IDClkQ0
        public U080F typeAsUpperBound() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.IDClkQ0
        public IDClkQ0 withLowerBoundType(U080F u080f, IGmZk iGmZk) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.IDClkQ0
        public IDClkQ0 withUpperBoundType(U080F u080f, IGmZk iGmZk) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends IDClkQ0 {
        private static final LNd998w INSTANCE = new LNd998w();
        private static final long serialVersionUID = 0;

        private LNd998w() {
            super("");
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.collect.IDClkQ0
        public IDClkQ0 canonical(IGmZk iGmZk) {
            try {
                return IDClkQ0.belowValue(iGmZk.minValue());
            } catch (NoSuchElementException unused) {
                return this;
            }
        }

        @Override // com.google.common.collect.IDClkQ0, java.lang.Comparable
        public int compareTo(IDClkQ0 iDClkQ0) {
            return iDClkQ0 == this ? 0 : -1;
        }

        @Override // com.google.common.collect.IDClkQ0
        public void describeAsLowerBound(StringBuilder sb2) {
            sb2.append("(-∞");
        }

        @Override // com.google.common.collect.IDClkQ0
        public void describeAsUpperBound(StringBuilder sb2) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.IDClkQ0
        public Comparable<?> endpoint() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.IDClkQ0
        public Comparable<?> greatestValueBelow(IGmZk iGmZk) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.IDClkQ0
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.IDClkQ0
        public boolean isLessThan(Comparable<?> comparable) {
            return true;
        }

        @Override // com.google.common.collect.IDClkQ0
        public Comparable<?> leastValueAbove(IGmZk iGmZk) {
            return iGmZk.minValue();
        }

        public String toString() {
            return "-∞";
        }

        @Override // com.google.common.collect.IDClkQ0
        public U080F typeAsLowerBound() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.IDClkQ0
        public U080F typeAsUpperBound() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.IDClkQ0
        public IDClkQ0 withLowerBoundType(U080F u080f, IGmZk iGmZk) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.IDClkQ0
        public IDClkQ0 withUpperBoundType(U080F u080f, IGmZk iGmZk) {
            throw new AssertionError("this statement should be unreachable");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[U080F.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[U080F.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[U080F.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends IDClkQ0 {
        private static final long serialVersionUID = 0;

        public N1vNRFSd(Comparable comparable) {
            super((Comparable) com.google.common.base.O5Z56VT6.uYRSwDm(comparable));
        }

        @Override // com.google.common.collect.IDClkQ0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((IDClkQ0) obj);
        }

        @Override // com.google.common.collect.IDClkQ0
        public void describeAsLowerBound(StringBuilder sb2) {
            sb2.append('[');
            sb2.append(this.endpoint);
        }

        @Override // com.google.common.collect.IDClkQ0
        public void describeAsUpperBound(StringBuilder sb2) {
            sb2.append(this.endpoint);
            sb2.append(')');
        }

        @Override // com.google.common.collect.IDClkQ0
        public Comparable greatestValueBelow(IGmZk iGmZk) {
            return iGmZk.previous(this.endpoint);
        }

        @Override // com.google.common.collect.IDClkQ0
        public int hashCode() {
            return this.endpoint.hashCode();
        }

        @Override // com.google.common.collect.IDClkQ0
        public boolean isLessThan(Comparable comparable) {
            return SUkpKn2.compareOrThrow(this.endpoint, comparable) <= 0;
        }

        @Override // com.google.common.collect.IDClkQ0
        public Comparable leastValueAbove(IGmZk iGmZk) {
            return this.endpoint;
        }

        public String toString() {
            return "\\" + this.endpoint + "/";
        }

        @Override // com.google.common.collect.IDClkQ0
        public U080F typeAsLowerBound() {
            return U080F.CLOSED;
        }

        @Override // com.google.common.collect.IDClkQ0
        public U080F typeAsUpperBound() {
            return U080F.OPEN;
        }

        @Override // com.google.common.collect.IDClkQ0
        public IDClkQ0 withLowerBoundType(U080F u080f, IGmZk iGmZk) {
            int i10 = MY3jR.eszJ2B0a[u080f.ordinal()];
            if (i10 == 1) {
                return this;
            }
            if (i10 != 2) {
                throw new AssertionError();
            }
            Comparable comparablePrevious = iGmZk.previous(this.endpoint);
            return comparablePrevious == null ? IDClkQ0.belowAll() : new RFQ3AA8(comparablePrevious);
        }

        @Override // com.google.common.collect.IDClkQ0
        public IDClkQ0 withUpperBoundType(U080F u080f, IGmZk iGmZk) {
            int i10 = MY3jR.eszJ2B0a[u080f.ordinal()];
            if (i10 == 1) {
                Comparable comparablePrevious = iGmZk.previous(this.endpoint);
                return comparablePrevious == null ? IDClkQ0.aboveAll() : new RFQ3AA8(comparablePrevious);
            }
            if (i10 == 2) {
                return this;
            }
            throw new AssertionError();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends IDClkQ0 {
        private static final long serialVersionUID = 0;

        public RFQ3AA8(Comparable comparable) {
            super((Comparable) com.google.common.base.O5Z56VT6.uYRSwDm(comparable));
        }

        @Override // com.google.common.collect.IDClkQ0
        public IDClkQ0 canonical(IGmZk iGmZk) {
            Comparable comparableLeastValueAbove = leastValueAbove(iGmZk);
            return comparableLeastValueAbove != null ? IDClkQ0.belowValue(comparableLeastValueAbove) : IDClkQ0.aboveAll();
        }

        @Override // com.google.common.collect.IDClkQ0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((IDClkQ0) obj);
        }

        @Override // com.google.common.collect.IDClkQ0
        public void describeAsLowerBound(StringBuilder sb2) {
            sb2.append('(');
            sb2.append(this.endpoint);
        }

        @Override // com.google.common.collect.IDClkQ0
        public void describeAsUpperBound(StringBuilder sb2) {
            sb2.append(this.endpoint);
            sb2.append(']');
        }

        @Override // com.google.common.collect.IDClkQ0
        public Comparable greatestValueBelow(IGmZk iGmZk) {
            return this.endpoint;
        }

        @Override // com.google.common.collect.IDClkQ0
        public int hashCode() {
            return ~this.endpoint.hashCode();
        }

        @Override // com.google.common.collect.IDClkQ0
        public boolean isLessThan(Comparable comparable) {
            return SUkpKn2.compareOrThrow(this.endpoint, comparable) < 0;
        }

        @Override // com.google.common.collect.IDClkQ0
        public Comparable leastValueAbove(IGmZk iGmZk) {
            return iGmZk.next(this.endpoint);
        }

        public String toString() {
            return "/" + this.endpoint + "\\";
        }

        @Override // com.google.common.collect.IDClkQ0
        public U080F typeAsLowerBound() {
            return U080F.OPEN;
        }

        @Override // com.google.common.collect.IDClkQ0
        public U080F typeAsUpperBound() {
            return U080F.CLOSED;
        }

        @Override // com.google.common.collect.IDClkQ0
        public IDClkQ0 withLowerBoundType(U080F u080f, IGmZk iGmZk) {
            int i10 = MY3jR.eszJ2B0a[u080f.ordinal()];
            if (i10 == 1) {
                Comparable next = iGmZk.next(this.endpoint);
                return next == null ? IDClkQ0.belowAll() : IDClkQ0.belowValue(next);
            }
            if (i10 == 2) {
                return this;
            }
            throw new AssertionError();
        }

        @Override // com.google.common.collect.IDClkQ0
        public IDClkQ0 withUpperBoundType(U080F u080f, IGmZk iGmZk) {
            int i10 = MY3jR.eszJ2B0a[u080f.ordinal()];
            if (i10 == 1) {
                return this;
            }
            if (i10 != 2) {
                throw new AssertionError();
            }
            Comparable next = iGmZk.next(this.endpoint);
            return next == null ? IDClkQ0.aboveAll() : IDClkQ0.belowValue(next);
        }
    }

    public IDClkQ0(Comparable comparable) {
        this.endpoint = comparable;
    }

    public static <C extends Comparable> IDClkQ0 aboveAll() {
        return AAnYcst.INSTANCE;
    }

    public static <C extends Comparable> IDClkQ0 aboveValue(C c10) {
        return new RFQ3AA8(c10);
    }

    public static <C extends Comparable> IDClkQ0 belowAll() {
        return LNd998w.INSTANCE;
    }

    public static <C extends Comparable> IDClkQ0 belowValue(C c10) {
        return new N1vNRFSd(c10);
    }

    public abstract void describeAsLowerBound(StringBuilder sb2);

    public abstract void describeAsUpperBound(StringBuilder sb2);

    public Comparable endpoint() {
        return this.endpoint;
    }

    public boolean equals(Object obj) {
        if (obj instanceof IDClkQ0) {
            try {
                if (compareTo((IDClkQ0) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract Comparable greatestValueBelow(IGmZk iGmZk);

    public abstract int hashCode();

    public abstract boolean isLessThan(Comparable comparable);

    public abstract Comparable leastValueAbove(IGmZk iGmZk);

    public abstract U080F typeAsLowerBound();

    public abstract U080F typeAsUpperBound();

    public abstract IDClkQ0 withLowerBoundType(U080F u080f, IGmZk iGmZk);

    public abstract IDClkQ0 withUpperBoundType(U080F u080f, IGmZk iGmZk);

    @Override // java.lang.Comparable
    public int compareTo(IDClkQ0 iDClkQ0) {
        if (iDClkQ0 == belowAll()) {
            return 1;
        }
        if (iDClkQ0 == aboveAll()) {
            return -1;
        }
        int iCompareOrThrow = SUkpKn2.compareOrThrow(this.endpoint, iDClkQ0.endpoint);
        return iCompareOrThrow != 0 ? iCompareOrThrow : Boolean.compare(this instanceof RFQ3AA8, iDClkQ0 instanceof RFQ3AA8);
    }

    public IDClkQ0 canonical(IGmZk iGmZk) {
        return this;
    }
}
