package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LV4CzgpJ extends JQAVH implements Serializable {
    private transient LV4CzgpJ complement;
    private final transient UhFXwfhx ranges;
    private static final LV4CzgpJ EMPTY = new LV4CzgpJ(UhFXwfhx.of());
    private static final LV4CzgpJ ALL = new LV4CzgpJ(UhFXwfhx.of(SUkpKn2.all()));

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends KeEzd6Yp {
        private final IGmZk domain;
        private transient Integer size;

        /* JADX INFO: renamed from: com.google.common.collect.LV4CzgpJ$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0871AAnYcst extends com.google.common.collect.AAnYcst {
            public final Iterator gmzPK;
            public Iterator zYD7SXW6 = DfHk7.dUI84();

            public C0871AAnYcst() {
                this.gmzPK = LV4CzgpJ.this.ranges.reverse().iterator();
            }

            @Override // com.google.common.collect.AAnYcst
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public Comparable eszJ2B0a() {
                while (!this.zYD7SXW6.hasNext()) {
                    if (!this.gmzPK.hasNext()) {
                        return (Comparable) aXYSYCVY();
                    }
                    this.zYD7SXW6 = IvVqPzQ.create((SUkpKn2) this.gmzPK.next(), AAnYcst.this.domain).descendingIterator();
                }
                return (Comparable) this.zYD7SXW6.next();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends com.google.common.collect.AAnYcst {
            public final Iterator gmzPK;
            public Iterator zYD7SXW6 = DfHk7.dUI84();

            public MY3jR() {
                this.gmzPK = LV4CzgpJ.this.ranges.iterator();
            }

            @Override // com.google.common.collect.AAnYcst
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public Comparable eszJ2B0a() {
                while (!this.zYD7SXW6.hasNext()) {
                    if (!this.gmzPK.hasNext()) {
                        return (Comparable) aXYSYCVY();
                    }
                    this.zYD7SXW6 = IvVqPzQ.create((SUkpKn2) this.gmzPK.next(), AAnYcst.this.domain).iterator();
                }
                return (Comparable) this.zYD7SXW6.next();
            }
        }

        public AAnYcst(IGmZk iGmZk) {
            super(TYys0Y.natural());
            this.domain = iGmZk;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public boolean contains(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return LV4CzgpJ.this.contains((Comparable) obj);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        @Override // com.google.common.collect.KeEzd6Yp
        public KeEzd6Yp createDescendingSet() {
            return new PI2oT3rO(this);
        }

        @Override // com.google.common.collect.KeEzd6Yp
        public int indexOf(Object obj) {
            if (!contains(obj)) {
                return -1;
            }
            Objects.requireNonNull(obj);
            Comparable comparable = (Comparable) obj;
            Acgsei it2 = LV4CzgpJ.this.ranges.iterator();
            long size = 0;
            while (it2.hasNext()) {
                SUkpKn2 sUkpKn2 = (SUkpKn2) it2.next();
                if (sUkpKn2.contains(comparable)) {
                    return com.google.common.primitives.LNd998w.rjljd6i(size + ((long) IvVqPzQ.create(sUkpKn2, this.domain).indexOf(comparable)));
                }
                size += (long) IvVqPzQ.create(sUkpKn2, this.domain).size();
            }
            throw new AssertionError("impossible");
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return LV4CzgpJ.this.ranges.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer numValueOf = this.size;
            if (numValueOf == null) {
                Acgsei it2 = LV4CzgpJ.this.ranges.iterator();
                long size = 0;
                while (it2.hasNext()) {
                    size += (long) IvVqPzQ.create((SUkpKn2) it2.next(), this.domain).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = Integer.valueOf(com.google.common.primitives.LNd998w.rjljd6i(size));
                this.size = numValueOf;
            }
            return numValueOf.intValue();
        }

        public KeEzd6Yp subSet(SUkpKn2 sUkpKn2) {
            return LV4CzgpJ.this.subRangeSet(sUkpKn2).asSet(this.domain);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return LV4CzgpJ.this.ranges.toString();
        }

        @Override // com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return new RFQ3AA8(LV4CzgpJ.this.ranges, this.domain);
        }

        @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
        public Acgsei descendingIterator() {
            return new C0871AAnYcst();
        }

        @Override // com.google.common.collect.KeEzd6Yp
        public KeEzd6Yp headSetImpl(Comparable comparable, boolean z10) {
            return subSet(SUkpKn2.upTo(comparable, U080F.forBoolean(z10)));
        }

        @Override // com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Acgsei iterator() {
            return new MY3jR();
        }

        @Override // com.google.common.collect.KeEzd6Yp
        public KeEzd6Yp subSetImpl(Comparable comparable, boolean z10, Comparable comparable2, boolean z11) {
            return (z10 || z11 || SUkpKn2.compareOrThrow(comparable, comparable2) != 0) ? subSet(SUkpKn2.range(comparable, U080F.forBoolean(z10), comparable2, U080F.forBoolean(z11))) : KeEzd6Yp.of();
        }

        @Override // com.google.common.collect.KeEzd6Yp
        public KeEzd6Yp tailSetImpl(Comparable comparable, boolean z10) {
            return subSet(SUkpKn2.downTo(comparable, U080F.forBoolean(z10)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public final List eszJ2B0a = XVd5q.oZ7qYn();

        public LNd998w aXYSYCVY(Iterable iterable) {
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                eszJ2B0a((SUkpKn2) it2.next());
            }
            return this;
        }

        public LV4CzgpJ eLbhX59K() {
            UhFXwfhx.MY3jR mY3jR = new UhFXwfhx.MY3jR(this.eszJ2B0a.size());
            Collections.sort(this.eszJ2B0a, SUkpKn2.rangeLexOrdering());
            EmRtIy emRtIyMTWLV = DfHk7.mTWLV(this.eszJ2B0a.iterator());
            while (emRtIyMTWLV.hasNext()) {
                SUkpKn2 sUkpKn2Span = (SUkpKn2) emRtIyMTWLV.next();
                while (emRtIyMTWLV.hasNext()) {
                    SUkpKn2 sUkpKn2 = (SUkpKn2) emRtIyMTWLV.peek();
                    if (!sUkpKn2Span.isConnected(sUkpKn2)) {
                        break;
                    }
                    com.google.common.base.O5Z56VT6.qLLw0g(sUkpKn2Span.intersection(sUkpKn2).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", sUkpKn2Span, sUkpKn2);
                    sUkpKn2Span = sUkpKn2Span.span((SUkpKn2) emRtIyMTWLV.next());
                }
                mY3jR.eszJ2B0a(sUkpKn2Span);
            }
            UhFXwfhx uhFXwfhxIvfTYNl = mY3jR.ivfTYNl();
            if (uhFXwfhxIvfTYNl.isEmpty()) {
                return LV4CzgpJ.of();
            }
            return (uhFXwfhxIvfTYNl.size() == 1 && ((SUkpKn2) JnxaAci.rjljd6i(uhFXwfhxIvfTYNl)).equals(SUkpKn2.all())) ? LV4CzgpJ.all() : new LV4CzgpJ(uhFXwfhxIvfTYNl);
        }

        public LNd998w eszJ2B0a(SUkpKn2 sUkpKn2) {
            com.google.common.base.O5Z56VT6.zPJpxWz(!sUkpKn2.isEmpty(), "range must not be empty, but was %s", sUkpKn2);
            this.eszJ2B0a.add(sUkpKn2);
            return this;
        }

        public LNd998w zDWsfFRp(LNd998w lNd998w) {
            aXYSYCVY(lNd998w.eszJ2B0a);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends UhFXwfhx {
        final /* synthetic */ LV4CzgpJ this$0;
        final /* synthetic */ int val$fromIndex;
        final /* synthetic */ int val$length;
        final /* synthetic */ SUkpKn2 val$range;

        public MY3jR(LV4CzgpJ lV4CzgpJ, int i10, int i11, SUkpKn2 sUkpKn2) {
            this.val$length = i10;
            this.val$fromIndex = i11;
            this.val$range = sUkpKn2;
            this.this$0 = lV4CzgpJ;
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.val$length;
        }

        @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // java.util.List
        public SUkpKn2 get(int i10) {
            com.google.common.base.O5Z56VT6.q1ORKN(i10, this.val$length);
            return (i10 == 0 || i10 == this.val$length + (-1)) ? ((SUkpKn2) this.this$0.ranges.get(i10 + this.val$fromIndex)).intersection(this.val$range) : (SUkpKn2) this.this$0.ranges.get(i10 + this.val$fromIndex);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends UhFXwfhx {
        private final boolean positiveBoundedAbove;
        private final boolean positiveBoundedBelow;
        private final int size;

        public N1vNRFSd() {
            boolean zHasLowerBound = ((SUkpKn2) LV4CzgpJ.this.ranges.get(0)).hasLowerBound();
            this.positiveBoundedBelow = zHasLowerBound;
            boolean zHasUpperBound = ((SUkpKn2) JnxaAci.dUI84(LV4CzgpJ.this.ranges)).hasUpperBound();
            this.positiveBoundedAbove = zHasUpperBound;
            int size = LV4CzgpJ.this.ranges.size();
            size = zHasLowerBound ? size : size - 1;
            this.size = zHasUpperBound ? size + 1 : size;
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }

        @Override // com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // java.util.List
        public SUkpKn2 get(int i10) {
            IDClkQ0 iDClkQ0BelowAll;
            com.google.common.base.O5Z56VT6.q1ORKN(i10, this.size);
            if (this.positiveBoundedBelow) {
                iDClkQ0BelowAll = i10 == 0 ? IDClkQ0.belowAll() : ((SUkpKn2) LV4CzgpJ.this.ranges.get(i10 - 1)).upperBound;
            } else {
                iDClkQ0BelowAll = ((SUkpKn2) LV4CzgpJ.this.ranges.get(i10)).upperBound;
            }
            return SUkpKn2.create(iDClkQ0BelowAll, (this.positiveBoundedAbove && i10 == this.size + (-1)) ? IDClkQ0.aboveAll() : ((SUkpKn2) LV4CzgpJ.this.ranges.get(i10 + (!this.positiveBoundedBelow ? 1 : 0))).lowerBound);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Serializable {
        private final IGmZk domain;
        private final UhFXwfhx ranges;

        public RFQ3AA8(UhFXwfhx uhFXwfhx, IGmZk iGmZk) {
            this.ranges = uhFXwfhx;
            this.domain = iGmZk;
        }

        public Object readResolve() {
            return new LV4CzgpJ(this.ranges).asSet(this.domain);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Serializable {
        private final UhFXwfhx ranges;

        public XbU7b(UhFXwfhx uhFXwfhx) {
            this.ranges = uhFXwfhx;
        }

        public Object readResolve() {
            if (this.ranges.isEmpty()) {
                return LV4CzgpJ.of();
            }
            return this.ranges.equals(UhFXwfhx.of(SUkpKn2.all())) ? LV4CzgpJ.all() : new LV4CzgpJ(this.ranges);
        }
    }

    public LV4CzgpJ(UhFXwfhx uhFXwfhx) {
        this.ranges = uhFXwfhx;
    }

    public static <C extends Comparable> LV4CzgpJ all() {
        return ALL;
    }

    public static <C extends Comparable<?>> LNd998w builder() {
        return new LNd998w();
    }

    public static <C extends Comparable> LV4CzgpJ copyOf(AM305 am305) {
        com.google.common.base.O5Z56VT6.uYRSwDm(am305);
        if (am305.isEmpty()) {
            return of();
        }
        if (am305.encloses(SUkpKn2.all())) {
            return all();
        }
        if (am305 instanceof LV4CzgpJ) {
            LV4CzgpJ lV4CzgpJ = (LV4CzgpJ) am305;
            if (!lV4CzgpJ.isPartialView()) {
                return lV4CzgpJ;
            }
        }
        return new LV4CzgpJ(UhFXwfhx.copyOf((Collection) am305.asRanges()));
    }

    private UhFXwfhx intersectRanges(SUkpKn2 sUkpKn2) {
        if (this.ranges.isEmpty() || sUkpKn2.isEmpty()) {
            return UhFXwfhx.of();
        }
        if (sUkpKn2.encloses(span())) {
            return this.ranges;
        }
        int iEszJ2B0a = sUkpKn2.hasLowerBound() ? IeqQhX.eszJ2B0a(this.ranges, new com.google.common.base.GU39Hcg() { // from class: com.google.common.collect.SiyNFU
            @Override // com.google.common.base.GU39Hcg
            public final Object apply(Object obj) {
                return ((SUkpKn2) obj).upperBound();
            }
        }, sUkpKn2.lowerBound, IeqQhX.RFQ3AA8.FIRST_AFTER, IeqQhX.AAnYcst.NEXT_HIGHER) : 0;
        int iEszJ2B0a2 = (sUkpKn2.hasUpperBound() ? IeqQhX.eszJ2B0a(this.ranges, new I8loLBkM(), sUkpKn2.upperBound, IeqQhX.RFQ3AA8.FIRST_PRESENT, IeqQhX.AAnYcst.NEXT_HIGHER) : this.ranges.size()) - iEszJ2B0a;
        return iEszJ2B0a2 == 0 ? UhFXwfhx.of() : new MY3jR(this, iEszJ2B0a2, iEszJ2B0a, sUkpKn2);
    }

    public static <C extends Comparable> LV4CzgpJ of() {
        return EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> Collector<SUkpKn2, ?, LV4CzgpJ> toImmutableRangeSet() {
        return AjKBk.eImdmIyv();
    }

    public static <C extends Comparable<?>> LV4CzgpJ unionOf(Iterable<SUkpKn2> iterable) {
        return copyOf(T7aDR.create(iterable));
    }

    @Override // com.google.common.collect.JQAVH
    @Deprecated
    public void add(SUkpKn2 sUkpKn2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.JQAVH
    @Deprecated
    public void addAll(AM305 am305) {
        throw new UnsupportedOperationException();
    }

    public KeEzd6Yp asSet(IGmZk iGmZk) {
        com.google.common.base.O5Z56VT6.uYRSwDm(iGmZk);
        if (isEmpty()) {
            return KeEzd6Yp.of();
        }
        SUkpKn2 sUkpKn2Canonical = span().canonical(iGmZk);
        if (!sUkpKn2Canonical.hasLowerBound()) {
            throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        }
        if (!sUkpKn2Canonical.hasUpperBound()) {
            try {
                iGmZk.maxValue();
            } catch (NoSuchElementException unused) {
                throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        }
        return new AAnYcst(iGmZk);
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    public LV4CzgpJ difference(AM305 am305) {
        T7aDR t7aDRCreate = T7aDR.create(this);
        t7aDRCreate.removeAll(am305);
        return copyOf(t7aDRCreate);
    }

    @Override // com.google.common.collect.JQAVH, com.google.common.collect.AM305
    public boolean encloses(SUkpKn2 sUkpKn2) {
        int iAXYSYCVY = IeqQhX.aXYSYCVY(this.ranges, new I8loLBkM(), sUkpKn2.lowerBound, TYys0Y.natural(), IeqQhX.RFQ3AA8.ANY_PRESENT, IeqQhX.AAnYcst.NEXT_LOWER);
        return iAXYSYCVY != -1 && ((SUkpKn2) this.ranges.get(iAXYSYCVY)).encloses(sUkpKn2);
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ boolean enclosesAll(AM305 am305) {
        return super.enclosesAll(am305);
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public LV4CzgpJ intersection(AM305 am305) {
        T7aDR t7aDRCreate = T7aDR.create(this);
        t7aDRCreate.removeAll(am305.complement());
        return copyOf(t7aDRCreate);
    }

    public boolean intersects(SUkpKn2 sUkpKn2) {
        int iAXYSYCVY = IeqQhX.aXYSYCVY(this.ranges, new I8loLBkM(), sUkpKn2.lowerBound, TYys0Y.natural(), IeqQhX.RFQ3AA8.ANY_PRESENT, IeqQhX.AAnYcst.NEXT_HIGHER);
        if (iAXYSYCVY < this.ranges.size() && ((SUkpKn2) this.ranges.get(iAXYSYCVY)).isConnected(sUkpKn2) && !((SUkpKn2) this.ranges.get(iAXYSYCVY)).intersection(sUkpKn2).isEmpty()) {
            return true;
        }
        if (iAXYSYCVY <= 0) {
            return false;
        }
        int i10 = iAXYSYCVY - 1;
        return ((SUkpKn2) this.ranges.get(i10)).isConnected(sUkpKn2) && !((SUkpKn2) this.ranges.get(i10)).intersection(sUkpKn2).isEmpty();
    }

    @Override // com.google.common.collect.JQAVH, com.google.common.collect.AM305
    public boolean isEmpty() {
        return this.ranges.isEmpty();
    }

    public boolean isPartialView() {
        return this.ranges.isPartialView();
    }

    @Override // com.google.common.collect.JQAVH
    public SUkpKn2 rangeContaining(Comparable comparable) {
        int iAXYSYCVY = IeqQhX.aXYSYCVY(this.ranges, new I8loLBkM(), IDClkQ0.belowValue(comparable), TYys0Y.natural(), IeqQhX.RFQ3AA8.ANY_PRESENT, IeqQhX.AAnYcst.NEXT_LOWER);
        if (iAXYSYCVY != -1) {
            SUkpKn2 sUkpKn2 = (SUkpKn2) this.ranges.get(iAXYSYCVY);
            if (sUkpKn2.contains(comparable)) {
                return sUkpKn2;
            }
        }
        return null;
    }

    @Override // com.google.common.collect.JQAVH
    @Deprecated
    public void remove(SUkpKn2 sUkpKn2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.JQAVH, com.google.common.collect.AM305
    @Deprecated
    public void removeAll(AM305 am305) {
        throw new UnsupportedOperationException();
    }

    public SUkpKn2 span() {
        if (this.ranges.isEmpty()) {
            throw new NoSuchElementException();
        }
        IDClkQ0 iDClkQ0 = ((SUkpKn2) this.ranges.get(0)).lowerBound;
        UhFXwfhx uhFXwfhx = this.ranges;
        return SUkpKn2.create(iDClkQ0, ((SUkpKn2) uhFXwfhx.get(uhFXwfhx.size() - 1)).upperBound);
    }

    public LV4CzgpJ union(AM305 am305) {
        return unionOf(JnxaAci.zDWsfFRp(asRanges(), am305.asRanges()));
    }

    public Object writeReplace() {
        return new XbU7b(this.ranges);
    }

    public static <C extends Comparable> LV4CzgpJ of(SUkpKn2 sUkpKn2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(sUkpKn2);
        if (sUkpKn2.isEmpty()) {
            return of();
        }
        return sUkpKn2.equals(SUkpKn2.all()) ? all() : new LV4CzgpJ(UhFXwfhx.of(sUkpKn2));
    }

    @Override // com.google.common.collect.JQAVH
    @Deprecated
    public void addAll(Iterable<SUkpKn2> iterable) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: asDescendingSetOfRanges, reason: merged with bridge method [inline-methods] */
    public GAJbYy m321asDescendingSetOfRanges() {
        return this.ranges.isEmpty() ? GAJbYy.of() : new C0PPI(this.ranges.reverse(), SUkpKn2.rangeLexOrdering().reverse());
    }

    @Override // com.google.common.collect.AM305
    public GAJbYy asRanges() {
        return this.ranges.isEmpty() ? GAJbYy.of() : new C0PPI(this.ranges, SUkpKn2.rangeLexOrdering());
    }

    @Override // com.google.common.collect.AM305
    public LV4CzgpJ complement() {
        LV4CzgpJ lV4CzgpJ = this.complement;
        if (lV4CzgpJ != null) {
            return lV4CzgpJ;
        }
        if (this.ranges.isEmpty()) {
            LV4CzgpJ lV4CzgpJAll = all();
            this.complement = lV4CzgpJAll;
            return lV4CzgpJAll;
        }
        if (this.ranges.size() == 1 && ((SUkpKn2) this.ranges.get(0)).equals(SUkpKn2.all())) {
            LV4CzgpJ lV4CzgpJOf = of();
            this.complement = lV4CzgpJOf;
            return lV4CzgpJOf;
        }
        LV4CzgpJ lV4CzgpJ2 = new LV4CzgpJ(new N1vNRFSd(), this);
        this.complement = lV4CzgpJ2;
        return lV4CzgpJ2;
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    @Override // com.google.common.collect.JQAVH
    @Deprecated
    public void removeAll(Iterable<SUkpKn2> iterable) {
        throw new UnsupportedOperationException();
    }

    public LV4CzgpJ subRangeSet(SUkpKn2 sUkpKn2) {
        if (!isEmpty()) {
            SUkpKn2 sUkpKn2Span = span();
            if (sUkpKn2.encloses(sUkpKn2Span)) {
                return this;
            }
            if (sUkpKn2.isConnected(sUkpKn2Span)) {
                return new LV4CzgpJ(intersectRanges(sUkpKn2));
            }
        }
        return of();
    }

    private LV4CzgpJ(UhFXwfhx uhFXwfhx, LV4CzgpJ lV4CzgpJ) {
        this.ranges = uhFXwfhx;
        this.complement = lV4CzgpJ;
    }

    public static <C extends Comparable<?>> LV4CzgpJ copyOf(Iterable<SUkpKn2> iterable) {
        return new LNd998w().aXYSYCVY(iterable).eLbhX59K();
    }
}
