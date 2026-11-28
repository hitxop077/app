package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SUkpKn2 extends EcP69 implements com.google.common.base.AXWzg4r, Serializable {
    private static final SUkpKn2 ALL = new SUkpKn2(IDClkQ0.belowAll(), IDClkQ0.aboveAll());
    private static final long serialVersionUID = 0;
    final IDClkQ0 lowerBound;
    final IDClkQ0 upperBound;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends TYys0Y implements Serializable {
        static final TYys0Y INSTANCE = new AAnYcst();
        private static final long serialVersionUID = 0;

        private AAnYcst() {
        }

        @Override // com.google.common.collect.TYys0Y, java.util.Comparator
        public int compare(SUkpKn2 sUkpKn2, SUkpKn2 sUkpKn3) {
            return ANa7XE.qLLw0g().osx7Pl0E(sUkpKn2.lowerBound, sUkpKn3.lowerBound).osx7Pl0E(sUkpKn2.upperBound, sUkpKn3.upperBound).zPJpxWz();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[U080F.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[U080F.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[U080F.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private SUkpKn2(IDClkQ0 iDClkQ0, IDClkQ0 iDClkQ1) {
        this.lowerBound = (IDClkQ0) com.google.common.base.O5Z56VT6.uYRSwDm(iDClkQ0);
        this.upperBound = (IDClkQ0) com.google.common.base.O5Z56VT6.uYRSwDm(iDClkQ1);
        if (iDClkQ0.compareTo(iDClkQ1) > 0 || iDClkQ0 == IDClkQ0.aboveAll() || iDClkQ1 == IDClkQ0.belowAll()) {
            throw new IllegalArgumentException("Invalid range: " + toString(iDClkQ0, iDClkQ1));
        }
    }

    public static <C extends Comparable<?>> SUkpKn2 all() {
        return ALL;
    }

    public static <C extends Comparable<?>> SUkpKn2 atLeast(C c10) {
        return create(IDClkQ0.belowValue(c10), IDClkQ0.aboveAll());
    }

    public static <C extends Comparable<?>> SUkpKn2 atMost(C c10) {
        return create(IDClkQ0.belowAll(), IDClkQ0.aboveValue(c10));
    }

    public static <C extends Comparable<?>> SUkpKn2 closed(C c10, C c11) {
        return create(IDClkQ0.belowValue(c10), IDClkQ0.aboveValue(c11));
    }

    public static <C extends Comparable<?>> SUkpKn2 closedOpen(C c10, C c11) {
        return create(IDClkQ0.belowValue(c10), IDClkQ0.belowValue(c11));
    }

    public static int compareOrThrow(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    public static <C extends Comparable<?>> SUkpKn2 create(IDClkQ0 iDClkQ0, IDClkQ0 iDClkQ1) {
        return new SUkpKn2(iDClkQ0, iDClkQ1);
    }

    public static <C extends Comparable<?>> SUkpKn2 downTo(C c10, U080F u080f) {
        int i10 = MY3jR.eszJ2B0a[u080f.ordinal()];
        if (i10 == 1) {
            return greaterThan(c10);
        }
        if (i10 == 2) {
            return atLeast(c10);
        }
        throw new AssertionError();
    }

    public static <C extends Comparable<?>> SUkpKn2 encloseAll(Iterable<C> iterable) {
        com.google.common.base.O5Z56VT6.uYRSwDm(iterable);
        if (iterable instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) iterable;
            Comparator comparator = sortedSet.comparator();
            if (TYys0Y.natural().equals(comparator) || comparator == null) {
                return closed((Comparable) sortedSet.first(), (Comparable) sortedSet.last());
            }
        }
        Iterator<C> it2 = iterable.iterator();
        Comparable comparable = (Comparable) com.google.common.base.O5Z56VT6.uYRSwDm(it2.next());
        Comparable comparable2 = comparable;
        while (it2.hasNext()) {
            Comparable comparable3 = (Comparable) com.google.common.base.O5Z56VT6.uYRSwDm(it2.next());
            comparable = (Comparable) TYys0Y.natural().min(comparable, comparable3);
            comparable2 = (Comparable) TYys0Y.natural().max(comparable2, comparable3);
        }
        return closed(comparable, comparable2);
    }

    public static <C extends Comparable<?>> SUkpKn2 greaterThan(C c10) {
        return create(IDClkQ0.aboveValue(c10), IDClkQ0.aboveAll());
    }

    public static <C extends Comparable<?>> SUkpKn2 lessThan(C c10) {
        return create(IDClkQ0.belowAll(), IDClkQ0.belowValue(c10));
    }

    public static <C extends Comparable<?>> SUkpKn2 open(C c10, C c11) {
        return create(IDClkQ0.aboveValue(c10), IDClkQ0.belowValue(c11));
    }

    public static <C extends Comparable<?>> SUkpKn2 openClosed(C c10, C c11) {
        return create(IDClkQ0.aboveValue(c10), IDClkQ0.aboveValue(c11));
    }

    public static <C extends Comparable<?>> SUkpKn2 range(C c10, U080F u080f, C c11, U080F u080f2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(u080f);
        com.google.common.base.O5Z56VT6.uYRSwDm(u080f2);
        U080F u080f3 = U080F.OPEN;
        return create(u080f == u080f3 ? IDClkQ0.aboveValue(c10) : IDClkQ0.belowValue(c10), u080f2 == u080f3 ? IDClkQ0.belowValue(c11) : IDClkQ0.aboveValue(c11));
    }

    public static <C extends Comparable<?>> TYys0Y rangeLexOrdering() {
        return AAnYcst.INSTANCE;
    }

    public static <C extends Comparable<?>> SUkpKn2 singleton(C c10) {
        return closed(c10, c10);
    }

    public static <C extends Comparable<?>> SUkpKn2 upTo(C c10, U080F u080f) {
        int i10 = MY3jR.eszJ2B0a[u080f.ordinal()];
        if (i10 == 1) {
            return lessThan(c10);
        }
        if (i10 == 2) {
            return atMost(c10);
        }
        throw new AssertionError();
    }

    public SUkpKn2 canonical(IGmZk iGmZk) {
        com.google.common.base.O5Z56VT6.uYRSwDm(iGmZk);
        IDClkQ0 iDClkQ0Canonical = this.lowerBound.canonical(iGmZk);
        IDClkQ0 iDClkQ0Canonical2 = this.upperBound.canonical(iGmZk);
        return (iDClkQ0Canonical == this.lowerBound && iDClkQ0Canonical2 == this.upperBound) ? this : create(iDClkQ0Canonical, iDClkQ0Canonical2);
    }

    public boolean contains(Comparable comparable) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparable);
        return this.lowerBound.isLessThan(comparable) && !this.upperBound.isLessThan(comparable);
    }

    public boolean containsAll(Iterable<Comparable> iterable) {
        if (JnxaAci.zPJpxWz(iterable)) {
            return true;
        }
        if (iterable instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) iterable;
            Comparator comparator = sortedSet.comparator();
            if (TYys0Y.natural().equals(comparator) || comparator == null) {
                return contains((Comparable) sortedSet.first()) && contains((Comparable) sortedSet.last());
            }
        }
        Iterator<Comparable> it2 = iterable.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean encloses(SUkpKn2 sUkpKn2) {
        return this.lowerBound.compareTo(sUkpKn2.lowerBound) <= 0 && this.upperBound.compareTo(sUkpKn2.upperBound) >= 0;
    }

    @Override // com.google.common.base.AXWzg4r
    public boolean equals(Object obj) {
        if (obj instanceof SUkpKn2) {
            SUkpKn2 sUkpKn2 = (SUkpKn2) obj;
            if (this.lowerBound.equals(sUkpKn2.lowerBound) && this.upperBound.equals(sUkpKn2.upperBound)) {
                return true;
            }
        }
        return false;
    }

    public SUkpKn2 gap(SUkpKn2 sUkpKn2) {
        if (this.lowerBound.compareTo(sUkpKn2.upperBound) >= 0 || sUkpKn2.lowerBound.compareTo(this.upperBound) >= 0) {
            boolean z10 = this.lowerBound.compareTo(sUkpKn2.lowerBound) < 0;
            SUkpKn2 sUkpKn3 = z10 ? this : sUkpKn2;
            if (!z10) {
                sUkpKn2 = this;
            }
            return create(sUkpKn3.upperBound, sUkpKn2.lowerBound);
        }
        throw new IllegalArgumentException("Ranges have a nonempty intersection: " + this + ", " + sUkpKn2);
    }

    public boolean hasLowerBound() {
        return this.lowerBound != IDClkQ0.belowAll();
    }

    public boolean hasUpperBound() {
        return this.upperBound != IDClkQ0.aboveAll();
    }

    public int hashCode() {
        return (this.lowerBound.hashCode() * 31) + this.upperBound.hashCode();
    }

    public SUkpKn2 intersection(SUkpKn2 sUkpKn2) {
        int iCompareTo = this.lowerBound.compareTo(sUkpKn2.lowerBound);
        int iCompareTo2 = this.upperBound.compareTo(sUkpKn2.upperBound);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return sUkpKn2;
        }
        IDClkQ0 iDClkQ0 = iCompareTo >= 0 ? this.lowerBound : sUkpKn2.lowerBound;
        IDClkQ0 iDClkQ1 = iCompareTo2 <= 0 ? this.upperBound : sUkpKn2.upperBound;
        com.google.common.base.O5Z56VT6.qLLw0g(iDClkQ0.compareTo(iDClkQ1) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, sUkpKn2);
        return create(iDClkQ0, iDClkQ1);
    }

    public boolean isConnected(SUkpKn2 sUkpKn2) {
        return this.lowerBound.compareTo(sUkpKn2.upperBound) <= 0 && sUkpKn2.lowerBound.compareTo(this.upperBound) <= 0;
    }

    public boolean isEmpty() {
        return this.lowerBound.equals(this.upperBound);
    }

    public IDClkQ0 lowerBound() {
        return this.lowerBound;
    }

    public U080F lowerBoundType() {
        return this.lowerBound.typeAsLowerBound();
    }

    public Comparable lowerEndpoint() {
        return this.lowerBound.endpoint();
    }

    public Object readResolve() {
        return equals(ALL) ? all() : this;
    }

    public SUkpKn2 span(SUkpKn2 sUkpKn2) {
        int iCompareTo = this.lowerBound.compareTo(sUkpKn2.lowerBound);
        int iCompareTo2 = this.upperBound.compareTo(sUkpKn2.upperBound);
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return this;
        }
        if (iCompareTo < 0 || iCompareTo2 > 0) {
            return create(iCompareTo <= 0 ? this.lowerBound : sUkpKn2.lowerBound, iCompareTo2 >= 0 ? this.upperBound : sUkpKn2.upperBound);
        }
        return sUkpKn2;
    }

    public String toString() {
        return toString(this.lowerBound, this.upperBound);
    }

    public IDClkQ0 upperBound() {
        return this.upperBound;
    }

    public U080F upperBoundType() {
        return this.upperBound.typeAsUpperBound();
    }

    public Comparable upperEndpoint() {
        return this.upperBound.endpoint();
    }

    private static String toString(IDClkQ0 iDClkQ0, IDClkQ0 iDClkQ1) {
        StringBuilder sb2 = new StringBuilder(16);
        iDClkQ0.describeAsLowerBound(sb2);
        sb2.append("..");
        iDClkQ1.describeAsUpperBound(sb2);
        return sb2.toString();
    }

    @Override // com.google.common.base.AXWzg4r
    @Deprecated
    public boolean apply(Comparable comparable) {
        return contains(comparable);
    }
}
