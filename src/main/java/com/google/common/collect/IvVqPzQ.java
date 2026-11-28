package com.google.common.collect;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IvVqPzQ extends KeEzd6Yp {
    final IGmZk domain;

    public IvVqPzQ(IGmZk iGmZk) {
        super(TYys0Y.natural());
        this.domain = iGmZk;
    }

    @Deprecated
    public static <E> KeEzd6Yp.MY3jR builder() {
        throw new UnsupportedOperationException();
    }

    public static IvVqPzQ closed(int i10, int i11) {
        return create(SUkpKn2.closed(Integer.valueOf(i10), Integer.valueOf(i11)), IGmZk.integers());
    }

    public static IvVqPzQ closedOpen(int i10, int i11) {
        return create(SUkpKn2.closedOpen(Integer.valueOf(i10), Integer.valueOf(i11)), IGmZk.integers());
    }

    public static <C extends Comparable> IvVqPzQ create(SUkpKn2 sUkpKn2, IGmZk iGmZk) {
        com.google.common.base.O5Z56VT6.uYRSwDm(sUkpKn2);
        com.google.common.base.O5Z56VT6.uYRSwDm(iGmZk);
        try {
            SUkpKn2 sUkpKn2Intersection = !sUkpKn2.hasLowerBound() ? sUkpKn2.intersection(SUkpKn2.atLeast(iGmZk.minValue())) : sUkpKn2;
            if (!sUkpKn2.hasUpperBound()) {
                sUkpKn2Intersection = sUkpKn2Intersection.intersection(SUkpKn2.atMost(iGmZk.maxValue()));
            }
            if (!sUkpKn2Intersection.isEmpty()) {
                Comparable comparableLeastValueAbove = sUkpKn2.lowerBound.leastValueAbove(iGmZk);
                Objects.requireNonNull(comparableLeastValueAbove);
                Comparable comparableGreatestValueBelow = sUkpKn2.upperBound.greatestValueBelow(iGmZk);
                Objects.requireNonNull(comparableGreatestValueBelow);
                if (SUkpKn2.compareOrThrow(comparableLeastValueAbove, comparableGreatestValueBelow) <= 0) {
                    return new OKFkKs(sUkpKn2Intersection, iGmZk);
                }
            }
            return new FtzTzIH2(iGmZk);
        } catch (NoSuchElementException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public KeEzd6Yp createDescendingSet() {
        return new PI2oT3rO(this);
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public abstract IvVqPzQ headSetImpl(Comparable comparable, boolean z10);

    public abstract IvVqPzQ intersection(IvVqPzQ ivVqPzQ);

    public abstract SUkpKn2 range();

    public abstract SUkpKn2 range(U080F u080f, U080F u080f2);

    @Override // com.google.common.collect.KeEzd6Yp
    public abstract IvVqPzQ subSetImpl(Comparable comparable, boolean z10, Comparable comparable2, boolean z11);

    @Override // com.google.common.collect.KeEzd6Yp
    public abstract IvVqPzQ tailSetImpl(Comparable comparable, boolean z10);

    @Override // java.util.AbstractCollection
    public String toString() {
        return range().toString();
    }

    @Override // com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return super.writeReplace();
    }

    public static IvVqPzQ closed(long j10, long j11) {
        return create(SUkpKn2.closed(Long.valueOf(j10), Long.valueOf(j11)), IGmZk.longs());
    }

    public static IvVqPzQ closedOpen(long j10, long j11) {
        return create(SUkpKn2.closedOpen(Long.valueOf(j10), Long.valueOf(j11)), IGmZk.longs());
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet, java.util.SortedSet
    public IvVqPzQ headSet(Comparable comparable) {
        return headSetImpl((Comparable) com.google.common.base.O5Z56VT6.uYRSwDm(comparable), false);
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet, java.util.SortedSet
    public IvVqPzQ subSet(Comparable comparable, Comparable comparable2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparable);
        com.google.common.base.O5Z56VT6.uYRSwDm(comparable2);
        com.google.common.base.O5Z56VT6.zDWsfFRp(comparator().compare(comparable, comparable2) <= 0);
        return subSetImpl(comparable, true, comparable2, false);
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet, java.util.SortedSet
    public IvVqPzQ tailSet(Comparable comparable) {
        return tailSetImpl((Comparable) com.google.common.base.O5Z56VT6.uYRSwDm(comparable), true);
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public IvVqPzQ headSet(Comparable comparable, boolean z10) {
        return headSetImpl((Comparable) com.google.common.base.O5Z56VT6.uYRSwDm(comparable), z10);
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public IvVqPzQ tailSet(Comparable comparable, boolean z10) {
        return tailSetImpl((Comparable) com.google.common.base.O5Z56VT6.uYRSwDm(comparable), z10);
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public IvVqPzQ subSet(Comparable comparable, boolean z10, Comparable comparable2, boolean z11) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparable);
        com.google.common.base.O5Z56VT6.uYRSwDm(comparable2);
        com.google.common.base.O5Z56VT6.zDWsfFRp(comparator().compare(comparable, comparable2) <= 0);
        return subSetImpl(comparable, z10, comparable2, z11);
    }
}
