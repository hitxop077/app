package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class OKFkKs extends IvVqPzQ {
    private static final long serialVersionUID = 0;
    private final SUkpKn2 range;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Lx1jI {
        public final Comparable vo5p9AUA;

        public AAnYcst(Comparable comparable) {
            super(comparable);
            this.vo5p9AUA = OKFkKs.this.first();
        }

        @Override // com.google.common.collect.Lx1jI
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Comparable eszJ2B0a(Comparable comparable) {
            if (OKFkKs.equalsOrThrow(comparable, this.vo5p9AUA)) {
                return null;
            }
            return OKFkKs.this.domain.previous(comparable);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Serializable {
        final IGmZk domain;
        final SUkpKn2 range;

        public /* synthetic */ LNd998w(SUkpKn2 sUkpKn2, IGmZk iGmZk, MY3jR mY3jR) {
            this(sUkpKn2, iGmZk);
        }

        private Object readResolve() {
            return new OKFkKs(this.range, this.domain);
        }

        private LNd998w(SUkpKn2 sUkpKn2, IGmZk iGmZk) {
            this.range = sUkpKn2;
            this.domain = iGmZk;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Lx1jI {
        public final Comparable vo5p9AUA;

        public MY3jR(Comparable comparable) {
            super(comparable);
            this.vo5p9AUA = OKFkKs.this.last();
        }

        @Override // com.google.common.collect.Lx1jI
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Comparable eszJ2B0a(Comparable comparable) {
            if (OKFkKs.equalsOrThrow(comparable, this.vo5p9AUA)) {
                return null;
            }
            return OKFkKs.this.domain.next(comparable);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends IGWlX {
        public RFQ3AA8() {
        }

        @Override // com.google.common.collect.IGWlX, com.google.common.collect.UhFXwfhx, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.IGWlX
        public KeEzd6Yp delegateCollection() {
            return OKFkKs.this;
        }

        @Override // java.util.List
        public Comparable get(int i10) {
            com.google.common.base.O5Z56VT6.q1ORKN(i10, size());
            OKFkKs oKFkKs = OKFkKs.this;
            return oKFkKs.domain.offset(oKFkKs.first(), i10);
        }
    }

    public OKFkKs(SUkpKn2 sUkpKn2, IGmZk iGmZk) {
        super(iGmZk);
        this.range = sUkpKn2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean equalsOrThrow(Comparable<?> comparable, Comparable<?> comparable2) {
        return comparable2 != null && SUkpKn2.compareOrThrow(comparable, comparable2) == 0;
    }

    private IvVqPzQ intersectionInCurrentDomain(SUkpKn2 sUkpKn2) {
        return this.range.isConnected(sUkpKn2) ? IvVqPzQ.create(this.range.intersection(sUkpKn2), this.domain) : new FtzTzIH2(this.domain);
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
            return this.range.contains((Comparable) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        return ZIAa4n.eszJ2B0a(this, collection);
    }

    @Override // com.google.common.collect.GAJbYy
    public UhFXwfhx createAsList() {
        return this.domain.supportsFastOffset ? new RFQ3AA8() : super.createAsList();
    }

    @Override // com.google.common.collect.GAJbYy, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof OKFkKs) {
            OKFkKs oKFkKs = (OKFkKs) obj;
            if (this.domain.equals(oKFkKs.domain)) {
                return first().equals(oKFkKs.first()) && last().equals(oKFkKs.last());
            }
        }
        return super.equals(obj);
    }

    @Override // com.google.common.collect.GAJbYy, java.util.Collection, java.util.Set
    public int hashCode() {
        return NrgHOGN.zDWsfFRp(this);
    }

    @Override // com.google.common.collect.KeEzd6Yp
    public int indexOf(Object obj) {
        if (!contains(obj)) {
            return -1;
        }
        Objects.requireNonNull(obj);
        return (int) this.domain.distance(first(), (Comparable) obj);
    }

    @Override // com.google.common.collect.IvVqPzQ
    public IvVqPzQ intersection(IvVqPzQ ivVqPzQ) {
        com.google.common.base.O5Z56VT6.uYRSwDm(ivVqPzQ);
        com.google.common.base.O5Z56VT6.zDWsfFRp(this.domain.equals(ivVqPzQ.domain));
        if (ivVqPzQ.isEmpty()) {
            return ivVqPzQ;
        }
        Comparable comparable = (Comparable) TYys0Y.natural().max(first(), (Comparable) ivVqPzQ.first());
        Comparable comparable2 = (Comparable) TYys0Y.natural().min(last(), (Comparable) ivVqPzQ.last());
        return comparable.compareTo(comparable2) <= 0 ? IvVqPzQ.create(SUkpKn2.closed(comparable, comparable2), this.domain) : new FtzTzIH2(this.domain);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return false;
    }

    @Override // com.google.common.collect.Wl27nX2
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.IvVqPzQ
    public SUkpKn2 range() {
        U080F u080f = U080F.CLOSED;
        return range(u080f, u080f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        long jDistance = this.domain.distance(first(), last());
        return jDistance >= 2147483647L ? IntCompanionObject.MAX_VALUE : ((int) jDistance) + 1;
    }

    @Override // com.google.common.collect.IvVqPzQ, com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
    public Object writeReplace() {
        return new LNd998w(this.range, this.domain, null);
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.NavigableSet
    public Acgsei descendingIterator() {
        return new AAnYcst(last());
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.SortedSet
    public Comparable first() {
        Comparable comparableLeastValueAbove = this.range.lowerBound.leastValueAbove(this.domain);
        Objects.requireNonNull(comparableLeastValueAbove);
        return comparableLeastValueAbove;
    }

    @Override // com.google.common.collect.IvVqPzQ, com.google.common.collect.KeEzd6Yp
    public IvVqPzQ headSetImpl(Comparable comparable, boolean z10) {
        return intersectionInCurrentDomain(SUkpKn2.upTo(comparable, U080F.forBoolean(z10)));
    }

    @Override // com.google.common.collect.KeEzd6Yp, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Acgsei iterator() {
        return new MY3jR(first());
    }

    @Override // com.google.common.collect.KeEzd6Yp, java.util.SortedSet
    public Comparable last() {
        Comparable comparableGreatestValueBelow = this.range.upperBound.greatestValueBelow(this.domain);
        Objects.requireNonNull(comparableGreatestValueBelow);
        return comparableGreatestValueBelow;
    }

    @Override // com.google.common.collect.IvVqPzQ
    public SUkpKn2 range(U080F u080f, U080F u080f2) {
        return SUkpKn2.create(this.range.lowerBound.withLowerBoundType(u080f, this.domain), this.range.upperBound.withUpperBoundType(u080f2, this.domain));
    }

    @Override // com.google.common.collect.IvVqPzQ, com.google.common.collect.KeEzd6Yp
    public IvVqPzQ subSetImpl(Comparable comparable, boolean z10, Comparable comparable2, boolean z11) {
        return (comparable.compareTo(comparable2) != 0 || z10 || z11) ? intersectionInCurrentDomain(SUkpKn2.range(comparable, U080F.forBoolean(z10), comparable2, U080F.forBoolean(z11))) : new FtzTzIH2(this.domain);
    }

    @Override // com.google.common.collect.IvVqPzQ, com.google.common.collect.KeEzd6Yp
    public IvVqPzQ tailSetImpl(Comparable comparable, boolean z10) {
        return intersectionInCurrentDomain(SUkpKn2.downTo(comparable, U080F.forBoolean(z10)));
    }
}
