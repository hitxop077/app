package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class T7aDR extends JQAVH implements Serializable {
    private transient Set<SUkpKn2> asDescendingSetOfRanges;
    private transient Set<SUkpKn2> asRanges;
    private transient AM305 complement;
    final NavigableMap<IDClkQ0, SUkpKn2> rangesByLowerBound;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends FOuNY implements Set {
        public final Collection njNibPNp;

        public AAnYcst(Collection collection) {
            this.njNibPNp = collection;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return NrgHOGN.eszJ2B0a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return NrgHOGN.zDWsfFRp(this);
        }

        @Override // com.google.common.collect.XaeRKn
        public Collection delegate() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends HicDZW {
        public final SUkpKn2 gmzPK;
        public final NavigableMap njNibPNp;
        public final NavigableMap vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends com.google.common.collect.AAnYcst {
            public final /* synthetic */ LNd998w fdmP9GD;
            public IDClkQ0 gmzPK;
            public final /* synthetic */ EmRtIy xINpNt2d;
            public final /* synthetic */ IDClkQ0 zYD7SXW6;

            public AAnYcst(LNd998w lNd998w, IDClkQ0 iDClkQ0, EmRtIy emRtIy) {
                this.zYD7SXW6 = iDClkQ0;
                this.xINpNt2d = emRtIy;
                this.fdmP9GD = lNd998w;
                this.gmzPK = iDClkQ0;
            }

            @Override // com.google.common.collect.AAnYcst
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public Map.Entry eszJ2B0a() {
                if (this.gmzPK == IDClkQ0.belowAll()) {
                    return (Map.Entry) aXYSYCVY();
                }
                if (this.xINpNt2d.hasNext()) {
                    SUkpKn2 sUkpKn2 = (SUkpKn2) this.xINpNt2d.next();
                    SUkpKn2 sUkpKn2Create = SUkpKn2.create(sUkpKn2.upperBound, this.gmzPK);
                    this.gmzPK = sUkpKn2.lowerBound;
                    if (this.fdmP9GD.gmzPK.lowerBound.isLessThan(sUkpKn2Create.lowerBound)) {
                        return IWF8xU2q.ivfTYNl(sUkpKn2Create.lowerBound, sUkpKn2Create);
                    }
                } else if (this.fdmP9GD.gmzPK.lowerBound.isLessThan(IDClkQ0.belowAll())) {
                    SUkpKn2 sUkpKn2Create2 = SUkpKn2.create(IDClkQ0.belowAll(), this.gmzPK);
                    this.gmzPK = IDClkQ0.belowAll();
                    return IWF8xU2q.ivfTYNl(IDClkQ0.belowAll(), sUkpKn2Create2);
                }
                return (Map.Entry) aXYSYCVY();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends com.google.common.collect.AAnYcst {
            public final /* synthetic */ LNd998w fdmP9GD;
            public IDClkQ0 gmzPK;
            public final /* synthetic */ EmRtIy xINpNt2d;
            public final /* synthetic */ IDClkQ0 zYD7SXW6;

            public MY3jR(LNd998w lNd998w, IDClkQ0 iDClkQ0, EmRtIy emRtIy) {
                this.zYD7SXW6 = iDClkQ0;
                this.xINpNt2d = emRtIy;
                this.fdmP9GD = lNd998w;
                this.gmzPK = iDClkQ0;
            }

            @Override // com.google.common.collect.AAnYcst
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public Map.Entry eszJ2B0a() {
                SUkpKn2 sUkpKn2Create;
                if (this.fdmP9GD.gmzPK.upperBound.isLessThan(this.gmzPK) || this.gmzPK == IDClkQ0.aboveAll()) {
                    return (Map.Entry) aXYSYCVY();
                }
                if (this.xINpNt2d.hasNext()) {
                    SUkpKn2 sUkpKn2 = (SUkpKn2) this.xINpNt2d.next();
                    sUkpKn2Create = SUkpKn2.create(this.gmzPK, sUkpKn2.lowerBound);
                    this.gmzPK = sUkpKn2.upperBound;
                } else {
                    sUkpKn2Create = SUkpKn2.create(this.gmzPK, IDClkQ0.aboveAll());
                    this.gmzPK = IDClkQ0.aboveAll();
                }
                return IWF8xU2q.ivfTYNl(sUkpKn2Create.lowerBound, sUkpKn2Create);
            }
        }

        public LNd998w(NavigableMap navigableMap) {
            this(navigableMap, SUkpKn2.all());
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return TYys0Y.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // com.google.common.collect.IWF8xU2q.XbU7b
        public Iterator eszJ2B0a() {
            Collection collectionValues;
            IDClkQ0 iDClkQ0BelowAll;
            if (this.gmzPK.hasLowerBound()) {
                collectionValues = this.vo5p9AUA.tailMap((IDClkQ0) this.gmzPK.lowerEndpoint(), this.gmzPK.lowerBoundType() == U080F.CLOSED).values();
            } else {
                collectionValues = this.vo5p9AUA.values();
            }
            EmRtIy emRtIyMTWLV = DfHk7.mTWLV(collectionValues.iterator());
            if (this.gmzPK.contains(IDClkQ0.belowAll()) && (!emRtIyMTWLV.hasNext() || ((SUkpKn2) emRtIyMTWLV.peek()).lowerBound != IDClkQ0.belowAll())) {
                iDClkQ0BelowAll = IDClkQ0.belowAll();
            } else {
                if (!emRtIyMTWLV.hasNext()) {
                    return DfHk7.dUI84();
                }
                iDClkQ0BelowAll = ((SUkpKn2) emRtIyMTWLV.next()).upperBound;
            }
            return new MY3jR(this, iDClkQ0BelowAll, emRtIyMTWLV);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public SUkpKn2 get(Object obj) {
            if (obj instanceof IDClkQ0) {
                try {
                    IDClkQ0 iDClkQ0 = (IDClkQ0) obj;
                    Map.Entry entryFirstEntry = tailMap(iDClkQ0, true).firstEntry();
                    if (entryFirstEntry != null && ((IDClkQ0) entryFirstEntry.getKey()).equals(iDClkQ0)) {
                        return (SUkpKn2) entryFirstEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // com.google.common.collect.HicDZW
        public Iterator osx7Pl0E() {
            IDClkQ0 iDClkQ0;
            EmRtIy emRtIyMTWLV = DfHk7.mTWLV(this.vo5p9AUA.headMap(this.gmzPK.hasUpperBound() ? (IDClkQ0) this.gmzPK.upperEndpoint() : IDClkQ0.aboveAll(), this.gmzPK.hasUpperBound() && this.gmzPK.upperBoundType() == U080F.CLOSED).descendingMap().values().iterator());
            if (emRtIyMTWLV.hasNext()) {
                iDClkQ0 = ((SUkpKn2) emRtIyMTWLV.peek()).upperBound == IDClkQ0.aboveAll() ? ((SUkpKn2) emRtIyMTWLV.next()).lowerBound : (IDClkQ0) this.njNibPNp.higherKey(((SUkpKn2) emRtIyMTWLV.peek()).upperBound);
            } else {
                if (!this.gmzPK.contains(IDClkQ0.belowAll()) || this.njNibPNp.containsKey(IDClkQ0.belowAll())) {
                    return DfHk7.dUI84();
                }
                iDClkQ0 = (IDClkQ0) this.njNibPNp.higherKey(IDClkQ0.belowAll());
            }
            return new AAnYcst(this, (IDClkQ0) com.google.common.base.Lx1jI.eszJ2B0a(iDClkQ0, IDClkQ0.aboveAll()), emRtIyMTWLV);
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(IDClkQ0 iDClkQ0, boolean z10) {
            return qLLw0g(SUkpKn2.downTo(iDClkQ0, U080F.forBoolean(z10)));
        }

        public final NavigableMap qLLw0g(SUkpKn2 sUkpKn2) {
            if (!this.gmzPK.isConnected(sUkpKn2)) {
                return S9Hj6Bxi.of();
            }
            return new LNd998w(this.njNibPNp, sUkpKn2.intersection(this.gmzPK));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(IDClkQ0 iDClkQ0, boolean z10) {
            return qLLw0g(SUkpKn2.upTo(iDClkQ0, U080F.forBoolean(z10)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return DfHk7.bsO5Vo(eszJ2B0a());
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(IDClkQ0 iDClkQ0, boolean z10, IDClkQ0 iDClkQ1, boolean z11) {
            return qLLw0g(SUkpKn2.range(iDClkQ0, U080F.forBoolean(z10), iDClkQ1, U080F.forBoolean(z11)));
        }

        public LNd998w(NavigableMap navigableMap, SUkpKn2 sUkpKn2) {
            this.njNibPNp = navigableMap;
            this.vo5p9AUA = new N1vNRFSd(navigableMap);
            this.gmzPK = sUkpKn2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends T7aDR {
        public RFQ3AA8() {
            super(new LNd998w(T7aDR.this.rangesByLowerBound));
        }

        @Override // com.google.common.collect.T7aDR, com.google.common.collect.JQAVH
        public void add(SUkpKn2 sUkpKn2) {
            T7aDR.this.remove(sUkpKn2);
        }

        @Override // com.google.common.collect.T7aDR, com.google.common.collect.AM305
        public AM305 complement() {
            return T7aDR.this;
        }

        @Override // com.google.common.collect.T7aDR, com.google.common.collect.JQAVH
        public boolean contains(Comparable<?> comparable) {
            return !T7aDR.this.contains(comparable);
        }

        @Override // com.google.common.collect.T7aDR, com.google.common.collect.JQAVH
        public void remove(SUkpKn2 sUkpKn2) {
            T7aDR.this.add(sUkpKn2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends HicDZW {
        public final NavigableMap gmzPK;
        public final SUkpKn2 njNibPNp;
        public final SUkpKn2 vo5p9AUA;
        public final NavigableMap zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends com.google.common.collect.AAnYcst {
            public final /* synthetic */ Iterator gmzPK;
            public final /* synthetic */ W7Cnq5 zYD7SXW6;

            public AAnYcst(W7Cnq5 w7Cnq5, Iterator it2) {
                this.gmzPK = it2;
                this.zYD7SXW6 = w7Cnq5;
            }

            @Override // com.google.common.collect.AAnYcst
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public Map.Entry eszJ2B0a() {
                if (!this.gmzPK.hasNext()) {
                    return (Map.Entry) aXYSYCVY();
                }
                SUkpKn2 sUkpKn2 = (SUkpKn2) this.gmzPK.next();
                if (this.zYD7SXW6.vo5p9AUA.lowerBound.compareTo(sUkpKn2.upperBound) >= 0) {
                    return (Map.Entry) aXYSYCVY();
                }
                SUkpKn2 sUkpKn2Intersection = sUkpKn2.intersection(this.zYD7SXW6.vo5p9AUA);
                return this.zYD7SXW6.njNibPNp.contains(sUkpKn2Intersection.lowerBound) ? IWF8xU2q.ivfTYNl(sUkpKn2Intersection.lowerBound, sUkpKn2Intersection) : (Map.Entry) aXYSYCVY();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends com.google.common.collect.AAnYcst {
            public final /* synthetic */ Iterator gmzPK;
            public final /* synthetic */ W7Cnq5 xINpNt2d;
            public final /* synthetic */ IDClkQ0 zYD7SXW6;

            public MY3jR(W7Cnq5 w7Cnq5, Iterator it2, IDClkQ0 iDClkQ0) {
                this.gmzPK = it2;
                this.zYD7SXW6 = iDClkQ0;
                this.xINpNt2d = w7Cnq5;
            }

            @Override // com.google.common.collect.AAnYcst
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public Map.Entry eszJ2B0a() {
                if (!this.gmzPK.hasNext()) {
                    return (Map.Entry) aXYSYCVY();
                }
                SUkpKn2 sUkpKn2 = (SUkpKn2) this.gmzPK.next();
                if (this.zYD7SXW6.isLessThan(sUkpKn2.lowerBound)) {
                    return (Map.Entry) aXYSYCVY();
                }
                SUkpKn2 sUkpKn2Intersection = sUkpKn2.intersection(this.xINpNt2d.vo5p9AUA);
                return IWF8xU2q.ivfTYNl(sUkpKn2Intersection.lowerBound, sUkpKn2Intersection);
            }
        }

        private NavigableMap q1ORKN(SUkpKn2 sUkpKn2) {
            return !sUkpKn2.isConnected(this.njNibPNp) ? S9Hj6Bxi.of() : new W7Cnq5(this.njNibPNp.intersection(sUkpKn2), this.vo5p9AUA, this.gmzPK);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return TYys0Y.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // com.google.common.collect.IWF8xU2q.XbU7b
        public Iterator eszJ2B0a() {
            Iterator it2;
            if (this.vo5p9AUA.isEmpty()) {
                return DfHk7.dUI84();
            }
            if (this.njNibPNp.upperBound.isLessThan(this.vo5p9AUA.lowerBound)) {
                return DfHk7.dUI84();
            }
            if (this.njNibPNp.lowerBound.isLessThan(this.vo5p9AUA.lowerBound)) {
                it2 = this.zYD7SXW6.tailMap(this.vo5p9AUA.lowerBound, false).values().iterator();
            } else {
                it2 = this.gmzPK.tailMap((IDClkQ0) this.njNibPNp.lowerBound.endpoint(), this.njNibPNp.lowerBoundType() == U080F.CLOSED).values().iterator();
            }
            return new MY3jR(this, it2, (IDClkQ0) TYys0Y.natural().min(this.njNibPNp.upperBound, IDClkQ0.belowValue(this.vo5p9AUA.upperBound)));
        }

        @Override // com.google.common.collect.HicDZW
        public Iterator osx7Pl0E() {
            if (this.vo5p9AUA.isEmpty()) {
                return DfHk7.dUI84();
            }
            IDClkQ0 iDClkQ0 = (IDClkQ0) TYys0Y.natural().min(this.njNibPNp.upperBound, IDClkQ0.belowValue(this.vo5p9AUA.upperBound));
            return new AAnYcst(this, this.gmzPK.headMap((IDClkQ0) iDClkQ0.endpoint(), iDClkQ0.typeAsUpperBound() == U080F.CLOSED).descendingMap().values().iterator());
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(IDClkQ0 iDClkQ0, boolean z10, IDClkQ0 iDClkQ1, boolean z11) {
            return q1ORKN(SUkpKn2.range(iDClkQ0, U080F.forBoolean(z10), iDClkQ1, U080F.forBoolean(z11)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public SUkpKn2 get(Object obj) {
            if (obj instanceof IDClkQ0) {
                try {
                    IDClkQ0 iDClkQ0 = (IDClkQ0) obj;
                    if (this.njNibPNp.contains(iDClkQ0) && iDClkQ0.compareTo(this.vo5p9AUA.lowerBound) >= 0 && iDClkQ0.compareTo(this.vo5p9AUA.upperBound) < 0) {
                        if (iDClkQ0.equals(this.vo5p9AUA.lowerBound)) {
                            SUkpKn2 sUkpKn2 = (SUkpKn2) IWF8xU2q.oyaOvpOs(this.gmzPK.floorEntry(iDClkQ0));
                            if (sUkpKn2 != null && sUkpKn2.upperBound.compareTo(this.vo5p9AUA.lowerBound) > 0) {
                                return sUkpKn2.intersection(this.vo5p9AUA);
                            }
                        } else {
                            SUkpKn2 sUkpKn3 = (SUkpKn2) this.gmzPK.get(iDClkQ0);
                            if (sUkpKn3 != null) {
                                return sUkpKn3.intersection(this.vo5p9AUA);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return DfHk7.bsO5Vo(eszJ2B0a());
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(IDClkQ0 iDClkQ0, boolean z10) {
            return q1ORKN(SUkpKn2.downTo(iDClkQ0, U080F.forBoolean(z10)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(IDClkQ0 iDClkQ0, boolean z10) {
            return q1ORKN(SUkpKn2.upTo(iDClkQ0, U080F.forBoolean(z10)));
        }

        public W7Cnq5(SUkpKn2 sUkpKn2, SUkpKn2 sUkpKn3, NavigableMap navigableMap) {
            this.njNibPNp = (SUkpKn2) com.google.common.base.O5Z56VT6.uYRSwDm(sUkpKn2);
            this.vo5p9AUA = (SUkpKn2) com.google.common.base.O5Z56VT6.uYRSwDm(sUkpKn3);
            this.gmzPK = (NavigableMap) com.google.common.base.O5Z56VT6.uYRSwDm(navigableMap);
            this.zYD7SXW6 = new N1vNRFSd(navigableMap);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends T7aDR {
        private final SUkpKn2 restriction;

        /* JADX WARN: Illegal instructions before constructor call */
        public XbU7b(SUkpKn2 sUkpKn2) {
            super(new W7Cnq5(SUkpKn2.all(), sUkpKn2, T7aDR.this.rangesByLowerBound));
            this.restriction = sUkpKn2;
        }

        @Override // com.google.common.collect.T7aDR, com.google.common.collect.JQAVH
        public void add(SUkpKn2 sUkpKn2) {
            com.google.common.base.O5Z56VT6.qLLw0g(this.restriction.encloses(sUkpKn2), "Cannot add range %s to subRangeSet(%s)", sUkpKn2, this.restriction);
            T7aDR.this.add(sUkpKn2);
        }

        @Override // com.google.common.collect.T7aDR, com.google.common.collect.JQAVH
        public void clear() {
            T7aDR.this.remove(this.restriction);
        }

        @Override // com.google.common.collect.T7aDR, com.google.common.collect.JQAVH
        public boolean contains(Comparable<?> comparable) {
            return this.restriction.contains(comparable) && T7aDR.this.contains(comparable);
        }

        @Override // com.google.common.collect.T7aDR, com.google.common.collect.JQAVH, com.google.common.collect.AM305
        public boolean encloses(SUkpKn2 sUkpKn2) {
            SUkpKn2 sUkpKn2RangeEnclosing;
            return (this.restriction.isEmpty() || !this.restriction.encloses(sUkpKn2) || (sUkpKn2RangeEnclosing = T7aDR.this.rangeEnclosing(sUkpKn2)) == null || sUkpKn2RangeEnclosing.intersection(this.restriction).isEmpty()) ? false : true;
        }

        @Override // com.google.common.collect.T7aDR, com.google.common.collect.JQAVH
        public SUkpKn2 rangeContaining(Comparable<?> comparable) {
            SUkpKn2 sUkpKn2RangeContaining;
            if (this.restriction.contains(comparable) && (sUkpKn2RangeContaining = T7aDR.this.rangeContaining(comparable)) != null) {
                return sUkpKn2RangeContaining.intersection(this.restriction);
            }
            return null;
        }

        @Override // com.google.common.collect.T7aDR, com.google.common.collect.JQAVH
        public void remove(SUkpKn2 sUkpKn2) {
            if (sUkpKn2.isConnected(this.restriction)) {
                T7aDR.this.remove(sUkpKn2.intersection(this.restriction));
            }
        }

        @Override // com.google.common.collect.T7aDR
        public AM305 subRangeSet(SUkpKn2 sUkpKn2) {
            if (sUkpKn2.encloses(this.restriction)) {
                return this;
            }
            return sUkpKn2.isConnected(this.restriction) ? new XbU7b(this.restriction.intersection(sUkpKn2)) : LV4CzgpJ.of();
        }
    }

    public static <C extends Comparable<?>> T7aDR create() {
        return new T7aDR(new TreeMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SUkpKn2 rangeEnclosing(SUkpKn2 sUkpKn2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(sUkpKn2);
        Map.Entry<IDClkQ0, SUkpKn2> entryFloorEntry = this.rangesByLowerBound.floorEntry(sUkpKn2.lowerBound);
        if (entryFloorEntry == null || !entryFloorEntry.getValue().encloses(sUkpKn2)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    private void replaceRangeWithSameLowerBound(SUkpKn2 sUkpKn2) {
        if (sUkpKn2.isEmpty()) {
            this.rangesByLowerBound.remove(sUkpKn2.lowerBound);
        } else {
            this.rangesByLowerBound.put(sUkpKn2.lowerBound, sUkpKn2);
        }
    }

    @Override // com.google.common.collect.JQAVH
    public void add(SUkpKn2 sUkpKn2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(sUkpKn2);
        if (sUkpKn2.isEmpty()) {
            return;
        }
        IDClkQ0 iDClkQ0 = sUkpKn2.lowerBound;
        IDClkQ0 iDClkQ1 = sUkpKn2.upperBound;
        Map.Entry<IDClkQ0, SUkpKn2> entryLowerEntry = this.rangesByLowerBound.lowerEntry(iDClkQ0);
        if (entryLowerEntry != null) {
            SUkpKn2 value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo(iDClkQ0) >= 0) {
                if (value.upperBound.compareTo(iDClkQ1) >= 0) {
                    iDClkQ1 = value.upperBound;
                }
                iDClkQ0 = value.lowerBound;
            }
        }
        Map.Entry<IDClkQ0, SUkpKn2> entryFloorEntry = this.rangesByLowerBound.floorEntry(iDClkQ1);
        if (entryFloorEntry != null) {
            SUkpKn2 value2 = entryFloorEntry.getValue();
            if (value2.upperBound.compareTo(iDClkQ1) >= 0) {
                iDClkQ1 = value2.upperBound;
            }
        }
        this.rangesByLowerBound.subMap(iDClkQ0, iDClkQ1).clear();
        replaceRangeWithSameLowerBound(SUkpKn2.create(iDClkQ0, iDClkQ1));
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ void addAll(AM305 am305) {
        super.addAll(am305);
    }

    public Set<SUkpKn2> asDescendingSetOfRanges() {
        Set<SUkpKn2> set = this.asDescendingSetOfRanges;
        if (set != null) {
            return set;
        }
        AAnYcst aAnYcst = new AAnYcst(this.rangesByLowerBound.descendingMap().values());
        this.asDescendingSetOfRanges = aAnYcst;
        return aAnYcst;
    }

    @Override // com.google.common.collect.AM305
    public Set<SUkpKn2> asRanges() {
        Set<SUkpKn2> set = this.asRanges;
        if (set != null) {
            return set;
        }
        AAnYcst aAnYcst = new AAnYcst(this.rangesByLowerBound.values());
        this.asRanges = aAnYcst;
        return aAnYcst;
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.AM305
    public AM305 complement() {
        AM305 am305 = this.complement;
        if (am305 != null) {
            return am305;
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.complement = rfq3aa8;
        return rfq3aa8;
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    @Override // com.google.common.collect.JQAVH, com.google.common.collect.AM305
    public boolean encloses(SUkpKn2 sUkpKn2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(sUkpKn2);
        Map.Entry<IDClkQ0, SUkpKn2> entryFloorEntry = this.rangesByLowerBound.floorEntry(sUkpKn2.lowerBound);
        return entryFloorEntry != null && entryFloorEntry.getValue().encloses(sUkpKn2);
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ boolean enclosesAll(AM305 am305) {
        return super.enclosesAll(am305);
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public boolean intersects(SUkpKn2 sUkpKn2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(sUkpKn2);
        Map.Entry<IDClkQ0, SUkpKn2> entryCeilingEntry = this.rangesByLowerBound.ceilingEntry(sUkpKn2.lowerBound);
        if (entryCeilingEntry != null && entryCeilingEntry.getValue().isConnected(sUkpKn2) && !entryCeilingEntry.getValue().intersection(sUkpKn2).isEmpty()) {
            return true;
        }
        Map.Entry<IDClkQ0, SUkpKn2> entryLowerEntry = this.rangesByLowerBound.lowerEntry(sUkpKn2.lowerBound);
        return (entryLowerEntry == null || !entryLowerEntry.getValue().isConnected(sUkpKn2) || entryLowerEntry.getValue().intersection(sUkpKn2).isEmpty()) ? false : true;
    }

    @Override // com.google.common.collect.JQAVH, com.google.common.collect.AM305
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.JQAVH
    public SUkpKn2 rangeContaining(Comparable<?> comparable) {
        com.google.common.base.O5Z56VT6.uYRSwDm(comparable);
        Map.Entry<IDClkQ0, SUkpKn2> entryFloorEntry = this.rangesByLowerBound.floorEntry(IDClkQ0.belowValue(comparable));
        if (entryFloorEntry == null || !entryFloorEntry.getValue().contains(comparable)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    @Override // com.google.common.collect.JQAVH
    public void remove(SUkpKn2 sUkpKn2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(sUkpKn2);
        if (sUkpKn2.isEmpty()) {
            return;
        }
        Map.Entry<IDClkQ0, SUkpKn2> entryLowerEntry = this.rangesByLowerBound.lowerEntry(sUkpKn2.lowerBound);
        if (entryLowerEntry != null) {
            SUkpKn2 value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo(sUkpKn2.lowerBound) >= 0) {
                if (sUkpKn2.hasUpperBound() && value.upperBound.compareTo(sUkpKn2.upperBound) >= 0) {
                    replaceRangeWithSameLowerBound(SUkpKn2.create(sUkpKn2.upperBound, value.upperBound));
                }
                replaceRangeWithSameLowerBound(SUkpKn2.create(value.lowerBound, sUkpKn2.lowerBound));
            }
        }
        Map.Entry<IDClkQ0, SUkpKn2> entryFloorEntry = this.rangesByLowerBound.floorEntry(sUkpKn2.upperBound);
        if (entryFloorEntry != null) {
            SUkpKn2 value2 = entryFloorEntry.getValue();
            if (sUkpKn2.hasUpperBound() && value2.upperBound.compareTo(sUkpKn2.upperBound) >= 0) {
                replaceRangeWithSameLowerBound(SUkpKn2.create(sUkpKn2.upperBound, value2.upperBound));
            }
        }
        this.rangesByLowerBound.subMap(sUkpKn2.lowerBound, sUkpKn2.upperBound).clear();
    }

    @Override // com.google.common.collect.JQAVH, com.google.common.collect.AM305
    public /* bridge */ /* synthetic */ void removeAll(AM305 am305) {
        super.removeAll(am305);
    }

    public SUkpKn2 span() {
        Map.Entry<IDClkQ0, SUkpKn2> entryFirstEntry = this.rangesByLowerBound.firstEntry();
        Map.Entry<IDClkQ0, SUkpKn2> entryLastEntry = this.rangesByLowerBound.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return SUkpKn2.create(entryFirstEntry.getValue().lowerBound, entryLastEntry.getValue().upperBound);
    }

    public AM305 subRangeSet(SUkpKn2 sUkpKn2) {
        return sUkpKn2.equals(SUkpKn2.all()) ? this : new XbU7b(sUkpKn2);
    }

    private T7aDR(NavigableMap<IDClkQ0, SUkpKn2> navigableMap) {
        this.rangesByLowerBound = navigableMap;
    }

    public static <C extends Comparable<?>> T7aDR create(AM305 am305) {
        T7aDR t7aDRCreate = create();
        t7aDRCreate.addAll(am305);
        return t7aDRCreate;
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ void addAll(Iterable iterable) {
        super.addAll(iterable);
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    @Override // com.google.common.collect.JQAVH
    public /* bridge */ /* synthetic */ void removeAll(Iterable iterable) {
        super.removeAll(iterable);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends HicDZW {
        public final NavigableMap njNibPNp;
        public final SUkpKn2 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends com.google.common.collect.AAnYcst {
            public final /* synthetic */ EmRtIy gmzPK;
            public final /* synthetic */ N1vNRFSd zYD7SXW6;

            public AAnYcst(N1vNRFSd n1vNRFSd, EmRtIy emRtIy) {
                this.gmzPK = emRtIy;
                this.zYD7SXW6 = n1vNRFSd;
            }

            @Override // com.google.common.collect.AAnYcst
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public Map.Entry eszJ2B0a() {
                if (!this.gmzPK.hasNext()) {
                    return (Map.Entry) aXYSYCVY();
                }
                SUkpKn2 sUkpKn2 = (SUkpKn2) this.gmzPK.next();
                return this.zYD7SXW6.vo5p9AUA.lowerBound.isLessThan(sUkpKn2.upperBound) ? IWF8xU2q.ivfTYNl(sUkpKn2.upperBound, sUkpKn2) : (Map.Entry) aXYSYCVY();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends com.google.common.collect.AAnYcst {
            public final /* synthetic */ Iterator gmzPK;
            public final /* synthetic */ N1vNRFSd zYD7SXW6;

            public MY3jR(N1vNRFSd n1vNRFSd, Iterator it2) {
                this.gmzPK = it2;
                this.zYD7SXW6 = n1vNRFSd;
            }

            @Override // com.google.common.collect.AAnYcst
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public Map.Entry eszJ2B0a() {
                if (!this.gmzPK.hasNext()) {
                    return (Map.Entry) aXYSYCVY();
                }
                SUkpKn2 sUkpKn2 = (SUkpKn2) this.gmzPK.next();
                return this.zYD7SXW6.vo5p9AUA.upperBound.isLessThan(sUkpKn2.upperBound) ? (Map.Entry) aXYSYCVY() : IWF8xU2q.ivfTYNl(sUkpKn2.upperBound, sUkpKn2);
            }
        }

        public N1vNRFSd(NavigableMap navigableMap) {
            this.njNibPNp = navigableMap;
            this.vo5p9AUA = SUkpKn2.all();
        }

        private NavigableMap qLLw0g(SUkpKn2 sUkpKn2) {
            return sUkpKn2.isConnected(this.vo5p9AUA) ? new N1vNRFSd(this.njNibPNp, sUkpKn2.intersection(this.vo5p9AUA)) : S9Hj6Bxi.of();
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return TYys0Y.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // com.google.common.collect.IWF8xU2q.XbU7b
        public Iterator eszJ2B0a() {
            Map.Entry entryLowerEntry;
            Iterator it2;
            if (this.vo5p9AUA.hasLowerBound() && (entryLowerEntry = this.njNibPNp.lowerEntry((IDClkQ0) this.vo5p9AUA.lowerEndpoint())) != null) {
                it2 = this.vo5p9AUA.lowerBound.isLessThan(((SUkpKn2) entryLowerEntry.getValue()).upperBound) ? this.njNibPNp.tailMap((IDClkQ0) entryLowerEntry.getKey(), true).values().iterator() : this.njNibPNp.tailMap((IDClkQ0) this.vo5p9AUA.lowerEndpoint(), true).values().iterator();
            } else {
                it2 = this.njNibPNp.values().iterator();
            }
            return new MY3jR(this, it2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            if (this.vo5p9AUA.equals(SUkpKn2.all())) {
                return this.njNibPNp.isEmpty();
            }
            return !eszJ2B0a().hasNext();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public SUkpKn2 get(Object obj) {
            Map.Entry entryLowerEntry;
            if (obj instanceof IDClkQ0) {
                try {
                    IDClkQ0 iDClkQ0 = (IDClkQ0) obj;
                    if (this.vo5p9AUA.contains(iDClkQ0) && (entryLowerEntry = this.njNibPNp.lowerEntry(iDClkQ0)) != null && ((SUkpKn2) entryLowerEntry.getValue()).upperBound.equals(iDClkQ0)) {
                        return (SUkpKn2) entryLowerEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // com.google.common.collect.HicDZW
        public Iterator osx7Pl0E() {
            EmRtIy emRtIyMTWLV = DfHk7.mTWLV((this.vo5p9AUA.hasUpperBound() ? this.njNibPNp.headMap((IDClkQ0) this.vo5p9AUA.upperEndpoint(), false).descendingMap().values() : this.njNibPNp.descendingMap().values()).iterator());
            if (emRtIyMTWLV.hasNext() && this.vo5p9AUA.upperBound.isLessThan(((SUkpKn2) emRtIyMTWLV.peek()).upperBound)) {
                emRtIyMTWLV.next();
            }
            return new AAnYcst(this, emRtIyMTWLV);
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(IDClkQ0 iDClkQ0, boolean z10) {
            return qLLw0g(SUkpKn2.downTo(iDClkQ0, U080F.forBoolean(z10)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(IDClkQ0 iDClkQ0, boolean z10) {
            return qLLw0g(SUkpKn2.upTo(iDClkQ0, U080F.forBoolean(z10)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.vo5p9AUA.equals(SUkpKn2.all()) ? this.njNibPNp.size() : DfHk7.bsO5Vo(eszJ2B0a());
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(IDClkQ0 iDClkQ0, boolean z10, IDClkQ0 iDClkQ1, boolean z11) {
            return qLLw0g(SUkpKn2.range(iDClkQ0, U080F.forBoolean(z10), iDClkQ1, U080F.forBoolean(z11)));
        }

        public N1vNRFSd(NavigableMap navigableMap, SUkpKn2 sUkpKn2) {
            this.njNibPNp = navigableMap;
            this.vo5p9AUA = sUkpKn2;
        }
    }

    public static <C extends Comparable<?>> T7aDR create(Iterable<SUkpKn2> iterable) {
        T7aDR t7aDRCreate = create();
        t7aDRCreate.addAll(iterable);
        return t7aDRCreate;
    }
}
