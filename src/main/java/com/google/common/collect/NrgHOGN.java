package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NrgHOGN {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends XbU7b {
        public final /* synthetic */ Set njNibPNp;
        public final /* synthetic */ Set vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends com.google.common.collect.AAnYcst {
            public final /* synthetic */ AAnYcst fdmP9GD;
            public final Iterator gmzPK;
            public final /* synthetic */ Set xINpNt2d;
            public final /* synthetic */ Set zYD7SXW6;

            public MY3jR(AAnYcst aAnYcst, Set set, Set set2) {
                this.zYD7SXW6 = set;
                this.xINpNt2d = set2;
                this.fdmP9GD = aAnYcst;
                this.gmzPK = set.iterator();
            }

            @Override // com.google.common.collect.AAnYcst
            public Object eszJ2B0a() {
                while (this.gmzPK.hasNext()) {
                    Object next = this.gmzPK.next();
                    if (this.xINpNt2d.contains(next)) {
                        return next;
                    }
                }
                return aXYSYCVY();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Set set, Set set2) {
            super(null);
            this.njNibPNp = set;
            this.vo5p9AUA = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Acgsei iterator() {
            return new MY3jR(this, this.njNibPNp, this.vo5p9AUA);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.njNibPNp.contains(obj) && this.vo5p9AUA.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return this.njNibPNp.containsAll(collection) && this.vo5p9AUA.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.vo5p9AUA, this.njNibPNp);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it2 = this.njNibPNp.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                if (this.vo5p9AUA.contains(it2.next())) {
                    i10++;
                }
            }
            return i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends RFQ3AA8 implements SortedSet {
        public LNd998w(SortedSet sortedSet, com.google.common.base.AXWzg4r aXWzg4r) {
            super(sortedSet, aXWzg4r);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return ((SortedSet) this.njNibPNp).comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return DfHk7.qLLw0g(this.njNibPNp.iterator(), this.vo5p9AUA);
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return new LNd998w(((SortedSet) this.njNibPNp).headSet(obj), this.vo5p9AUA);
        }

        @Override // java.util.SortedSet
        public Object last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.njNibPNp;
            while (true) {
                Object objLast = sortedSetHeadSet.last();
                if (this.vo5p9AUA.apply(objLast)) {
                    return objLast;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return new LNd998w(((SortedSet) this.njNibPNp).subSet(obj, obj2), this.vo5p9AUA);
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return new LNd998w(((SortedSet) this.njNibPNp).tailSet(obj), this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends XbU7b {
        public final /* synthetic */ Set njNibPNp;
        public final /* synthetic */ Set vo5p9AUA;

        /* JADX INFO: renamed from: com.google.common.collect.NrgHOGN$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0872MY3jR extends com.google.common.collect.AAnYcst {
            public final /* synthetic */ Set fdmP9GD;
            public final Iterator gmzPK;
            public final /* synthetic */ MY3jR vskcqLTQ;
            public final /* synthetic */ Set xINpNt2d;
            public final Iterator zYD7SXW6;

            public C0872MY3jR(MY3jR mY3jR, Set set, Set set2) {
                this.xINpNt2d = set;
                this.fdmP9GD = set2;
                this.vskcqLTQ = mY3jR;
                this.gmzPK = set.iterator();
                this.zYD7SXW6 = set2.iterator();
            }

            @Override // com.google.common.collect.AAnYcst
            public Object eszJ2B0a() {
                if (this.gmzPK.hasNext()) {
                    return this.gmzPK.next();
                }
                while (this.zYD7SXW6.hasNext()) {
                    Object next = this.zYD7SXW6.next();
                    if (!this.xINpNt2d.contains(next)) {
                        return next;
                    }
                }
                return aXYSYCVY();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Set set, Set set2) {
            super(null);
            this.njNibPNp = set;
            this.vo5p9AUA = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: aXYSYCVY */
        public Acgsei iterator() {
            return new C0872MY3jR(this, this.njNibPNp, this.vo5p9AUA);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.njNibPNp.contains(obj) || this.vo5p9AUA.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.njNibPNp.isEmpty() && this.vo5p9AUA.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.njNibPNp.size();
            Iterator it2 = this.vo5p9AUA.iterator();
            while (it2.hasNext()) {
                if (!this.njNibPNp.contains(it2.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd extends AbstractSet {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return NrgHOGN.rjljd6i(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return super.retainAll((Collection) com.google.common.base.O5Z56VT6.uYRSwDm(collection));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends ZIAa4n.MY3jR implements Set {
        public RFQ3AA8(Set set, com.google.common.base.AXWzg4r aXWzg4r) {
            super(set, aXWzg4r);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return NrgHOGN.eszJ2B0a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return NrgHOGN.zDWsfFRp(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b extends AbstractSet {
        public /* synthetic */ XbU7b(MY3jR mY3jR) {
            this();
        }

        /* JADX INFO: renamed from: aXYSYCVY */
        public abstract Acgsei iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        public XbU7b() {
        }
    }

    public static Set aXYSYCVY(Set set, com.google.common.base.AXWzg4r aXWzg4r) {
        if (set instanceof SortedSet) {
            return eLbhX59K((SortedSet) set, aXWzg4r);
        }
        if (!(set instanceof RFQ3AA8)) {
            return new RFQ3AA8((Set) com.google.common.base.O5Z56VT6.uYRSwDm(set), (com.google.common.base.AXWzg4r) com.google.common.base.O5Z56VT6.uYRSwDm(aXWzg4r));
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) set;
        return new RFQ3AA8((Set) rfq3aa8.njNibPNp, com.google.common.base.JmXmcSi.aXYSYCVY(rfq3aa8.vo5p9AUA, aXWzg4r));
    }

    public static HashSet dUI84(int i10) {
        return new HashSet(IWF8xU2q.eszJ2B0a(i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SortedSet eLbhX59K(SortedSet sortedSet, com.google.common.base.AXWzg4r aXWzg4r) {
        if (!(sortedSet instanceof RFQ3AA8)) {
            return new LNd998w((SortedSet) com.google.common.base.O5Z56VT6.uYRSwDm(sortedSet), (com.google.common.base.AXWzg4r) com.google.common.base.O5Z56VT6.uYRSwDm(aXWzg4r));
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) sortedSet;
        return new LNd998w((SortedSet) rfq3aa8.njNibPNp, com.google.common.base.JmXmcSi.aXYSYCVY(rfq3aa8.vo5p9AUA, aXWzg4r));
    }

    public static boolean eszJ2B0a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static Set oZ7qYn() {
        return Collections.newSetFromMap(IWF8xU2q.qLLw0g());
    }

    public static HashSet osx7Pl0E() {
        return new HashSet();
    }

    public static NavigableSet q1ORKN(NavigableSet navigableSet) {
        return ((navigableSet instanceof Wl27nX2) || (navigableSet instanceof W7Cnq5)) ? navigableSet : new W7Cnq5(navigableSet);
    }

    public static XbU7b qLLw0g(Set set, Set set2) {
        com.google.common.base.O5Z56VT6.yxejkub(set, "set1");
        com.google.common.base.O5Z56VT6.yxejkub(set2, "set2");
        return new MY3jR(set, set2);
    }

    public static boolean rjljd6i(Set set, Collection collection) {
        com.google.common.base.O5Z56VT6.uYRSwDm(collection);
        if (collection instanceof QwG7ExJ) {
            collection = ((QwG7ExJ) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? zPJpxWz(set, collection.iterator()) : DfHk7.jAM6dcNA(set.iterator(), collection);
    }

    public static int zDWsfFRp(Set set) {
        Iterator it2 = set.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            i10 = ~(~(i10 + (next != null ? next.hashCode() : 0)));
        }
        return i10;
    }

    public static boolean zPJpxWz(Set set, Iterator it2) {
        boolean zRemove = false;
        while (it2.hasNext()) {
            zRemove |= set.remove(it2.next());
        }
        return zRemove;
    }

    public static XbU7b ivfTYNl(Set set, Set set2) {
        com.google.common.base.O5Z56VT6.yxejkub(set, YiyAhAFssd.uOBCvAI);
        com.google.common.base.O5Z56VT6.yxejkub(set2, "set2");
        return new AAnYcst(set, set2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends MkXy0K3 implements NavigableSet, Serializable {
        private static final long serialVersionUID = 0;
        private final NavigableSet<Object> delegate;
        private transient W7Cnq5 descendingSet;
        private final SortedSet<Object> unmodifiableDelegate;

        public W7Cnq5(NavigableSet<Object> navigableSet) {
            this.delegate = (NavigableSet) com.google.common.base.O5Z56VT6.uYRSwDm(navigableSet);
            this.unmodifiableDelegate = Collections.unmodifiableSortedSet(navigableSet);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return this.delegate.ceiling(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator<Object> descendingIterator() {
            return DfHk7.eImdmIyv(this.delegate.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> descendingSet() {
            W7Cnq5 w7Cnq5 = this.descendingSet;
            if (w7Cnq5 != null) {
                return w7Cnq5;
            }
            W7Cnq5 w7Cnq6 = new W7Cnq5(this.delegate.descendingSet());
            this.descendingSet = w7Cnq6;
            w7Cnq6.descendingSet = this;
            return w7Cnq6;
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return this.delegate.floor(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> headSet(Object obj, boolean z10) {
            return NrgHOGN.q1ORKN(this.delegate.headSet(obj, z10));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return this.delegate.higher(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return this.delegate.lower(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> subSet(Object obj, boolean z10, Object obj2, boolean z11) {
            return NrgHOGN.q1ORKN(this.delegate.subSet(obj, z10, obj2, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<Object> tailSet(Object obj, boolean z10) {
            return NrgHOGN.q1ORKN(this.delegate.tailSet(obj, z10));
        }

        @Override // com.google.common.collect.F2eIDhA8, com.google.common.collect.FOuNY, com.google.common.collect.XaeRKn
        public SortedSet<Object> delegate() {
            return this.unmodifiableDelegate;
        }
    }
}
