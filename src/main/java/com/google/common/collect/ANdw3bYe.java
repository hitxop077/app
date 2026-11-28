package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ANdw3bYe extends EzDLb implements QwG7ExJ {
    private static final long serialVersionUID = 912559;
    private transient UhFXwfhx asList;
    private transient GAJbYy entrySet;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends Wl27nX2.AAnYcst {
        public boolean aXYSYCVY;
        public boolean eLbhX59K;
        public XHtY1tQ eszJ2B0a;

        public AAnYcst() {
            this(4);
        }

        public static XHtY1tQ uTIfLNK0(Iterable iterable) {
            if (iterable instanceof Jgaqro) {
                return ((Jgaqro) iterable).contents;
            }
            if (iterable instanceof N1vNRFSd) {
                return ((N1vNRFSd) iterable).backingMap;
            }
            return null;
        }

        @Override // com.google.common.collect.Wl27nX2.AAnYcst
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public AAnYcst eszJ2B0a(Object obj) {
            return qLLw0g(obj, 1);
        }

        public AAnYcst oZ7qYn(Object... objArr) {
            super.aXYSYCVY(objArr);
            return this;
        }

        @Override // com.google.common.collect.Wl27nX2.AAnYcst
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public ANdw3bYe ivfTYNl() {
            Objects.requireNonNull(this.eszJ2B0a);
            if (this.eszJ2B0a.wtGiK9b() == 0) {
                return ANdw3bYe.of();
            }
            if (this.eLbhX59K) {
                this.eszJ2B0a = new XHtY1tQ(this.eszJ2B0a);
                this.eLbhX59K = false;
            }
            this.aXYSYCVY = true;
            return new Jgaqro(this.eszJ2B0a);
        }

        public AAnYcst qLLw0g(Object obj, int i10) {
            Objects.requireNonNull(this.eszJ2B0a);
            if (i10 == 0) {
                return this;
            }
            if (this.aXYSYCVY) {
                this.eszJ2B0a = new XHtY1tQ(this.eszJ2B0a);
                this.eLbhX59K = false;
            }
            this.aXYSYCVY = false;
            com.google.common.base.O5Z56VT6.uYRSwDm(obj);
            XHtY1tQ xHtY1tQ = this.eszJ2B0a;
            xHtY1tQ.n84TFkA9(obj, i10 + xHtY1tQ.osx7Pl0E(obj));
            return this;
        }

        public AAnYcst rjljd6i(Iterable iterable) {
            Objects.requireNonNull(this.eszJ2B0a);
            if (!(iterable instanceof QwG7ExJ)) {
                super.eLbhX59K(iterable);
                return this;
            }
            QwG7ExJ qwG7ExJ = (QwG7ExJ) iterable;
            XHtY1tQ xHtY1tQUTIfLNK0 = uTIfLNK0(qwG7ExJ);
            if (xHtY1tQUTIfLNK0 != null) {
                XHtY1tQ xHtY1tQ = this.eszJ2B0a;
                xHtY1tQ.zDWsfFRp(Math.max(xHtY1tQ.wtGiK9b(), xHtY1tQUTIfLNK0.wtGiK9b()));
                for (int iIvfTYNl = xHtY1tQUTIfLNK0.ivfTYNl(); iIvfTYNl >= 0; iIvfTYNl = xHtY1tQUTIfLNK0.rtsRj(iIvfTYNl)) {
                    qLLw0g(xHtY1tQUTIfLNK0.rjljd6i(iIvfTYNl), xHtY1tQUTIfLNK0.qLLw0g(iIvfTYNl));
                }
            } else {
                Set setEntrySet = qwG7ExJ.entrySet();
                XHtY1tQ xHtY1tQ2 = this.eszJ2B0a;
                xHtY1tQ2.zDWsfFRp(Math.max(xHtY1tQ2.wtGiK9b(), setEntrySet.size()));
                for (QwG7ExJ.MY3jR mY3jR : qwG7ExJ.entrySet()) {
                    qLLw0g(mY3jR.getElement(), mY3jR.getCount());
                }
            }
            return this;
        }

        public AAnYcst zPJpxWz(Iterator it2) {
            super.zDWsfFRp(it2);
            return this;
        }

        public AAnYcst(int i10) {
            this.aXYSYCVY = false;
            this.eLbhX59K = false;
            this.eszJ2B0a = XHtY1tQ.eLbhX59K(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements Serializable {
        final ANdw3bYe multiset;

        public LNd998w(ANdw3bYe aNdw3bYe) {
            this.multiset = aNdw3bYe;
        }

        public Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Acgsei {
        public final /* synthetic */ Iterator gmzPK;
        public int njNibPNp;
        public Object vo5p9AUA;
        public final /* synthetic */ ANdw3bYe zYD7SXW6;

        public MY3jR(ANdw3bYe aNdw3bYe, Iterator it2) {
            this.gmzPK = it2;
            this.zYD7SXW6 = aNdw3bYe;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp > 0 || this.gmzPK.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.njNibPNp <= 0) {
                QwG7ExJ.MY3jR mY3jR = (QwG7ExJ.MY3jR) this.gmzPK.next();
                this.vo5p9AUA = mY3jR.getElement();
                this.njNibPNp = mY3jR.getCount();
            }
            this.njNibPNp--;
            Object obj = this.vo5p9AUA;
            Objects.requireNonNull(obj);
            return obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends SvaBAkIt {
        private static final long serialVersionUID = 0;

        private RFQ3AA8() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public boolean contains(Object obj) {
            if (obj instanceof QwG7ExJ.MY3jR) {
                QwG7ExJ.MY3jR mY3jR = (QwG7ExJ.MY3jR) obj;
                if (mY3jR.getCount() > 0 && ANdw3bYe.this.count(mY3jR.getElement()) == mY3jR.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.GAJbYy, java.util.Collection, java.util.Set
        public int hashCode() {
            return ANdw3bYe.this.hashCode();
        }

        @Override // com.google.common.collect.Wl27nX2
        public boolean isPartialView() {
            return ANdw3bYe.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ANdw3bYe.this.elementSet().size();
        }

        @Override // com.google.common.collect.SvaBAkIt, com.google.common.collect.GAJbYy, com.google.common.collect.Wl27nX2
        public Object writeReplace() {
            return new LNd998w(ANdw3bYe.this);
        }

        public /* synthetic */ RFQ3AA8(ANdw3bYe aNdw3bYe, MY3jR mY3jR) {
            this();
        }

        @Override // com.google.common.collect.SvaBAkIt
        public QwG7ExJ.MY3jR get(int i10) {
            return ANdw3bYe.this.getEntry(i10);
        }
    }

    public static /* synthetic */ int aXYSYCVY(Object obj) {
        return 1;
    }

    public static <E> AAnYcst builder() {
        return new AAnYcst();
    }

    private static <E> ANdw3bYe copyFromElements(E... eArr) {
        return new AAnYcst().oZ7qYn(eArr).ivfTYNl();
    }

    public static <E> ANdw3bYe copyFromEntries(Collection<? extends QwG7ExJ.MY3jR> collection) {
        AAnYcst aAnYcst = new AAnYcst(collection.size());
        for (QwG7ExJ.MY3jR mY3jR : collection) {
            aAnYcst.qLLw0g(mY3jR.getElement(), mY3jR.getCount());
        }
        return aAnYcst.ivfTYNl();
    }

    public static <E> ANdw3bYe copyOf(E[] eArr) {
        return copyFromElements(eArr);
    }

    private GAJbYy createEntrySet() {
        return isEmpty() ? GAJbYy.of() : new RFQ3AA8(this, null);
    }

    public static <E> ANdw3bYe of() {
        return Jgaqro.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> Collector<E, ?, ANdw3bYe> toImmutableMultiset() {
        return AjKBk.c1pvtY(Function.identity(), new ToIntFunction() { // from class: com.google.common.collect.ArqY6z
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ANdw3bYe.aXYSYCVY(obj);
            }
        });
    }

    @Override // com.google.common.collect.QwG7ExJ
    @Deprecated
    public final int add(Object obj, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Wl27nX2
    public UhFXwfhx asList() {
        UhFXwfhx uhFXwfhx = this.asList;
        if (uhFXwfhx != null) {
            return uhFXwfhx;
        }
        UhFXwfhx uhFXwfhxAsList = super.asList();
        this.asList = uhFXwfhxAsList;
        return uhFXwfhxAsList;
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.Wl27nX2
    public int copyIntoArray(Object[] objArr, int i10) {
        Acgsei it2 = entrySet().iterator();
        while (it2.hasNext()) {
            QwG7ExJ.MY3jR mY3jR = (QwG7ExJ.MY3jR) it2.next();
            Arrays.fill(objArr, i10, mY3jR.getCount() + i10, mY3jR.getElement());
            i10 += mY3jR.getCount();
        }
        return i10;
    }

    @Override // com.google.common.collect.QwG7ExJ
    public abstract /* synthetic */ int count(Object obj);

    @Override // com.google.common.collect.QwG7ExJ
    public abstract GAJbYy elementSet();

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return JyjRhy.zDWsfFRp(this, obj);
    }

    public abstract QwG7ExJ.MY3jR getEntry(int i10);

    @Override // java.util.Collection
    public int hashCode() {
        return NrgHOGN.zDWsfFRp(entrySet());
    }

    @Override // com.google.common.collect.QwG7ExJ
    @Deprecated
    public final int remove(Object obj, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.QwG7ExJ
    @Deprecated
    public final int setCount(Object obj, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.Wl27nX2
    public abstract Object writeReplace();

    public static <E> ANdw3bYe copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof ANdw3bYe) {
            ANdw3bYe aNdw3bYe = (ANdw3bYe) iterable;
            if (!aNdw3bYe.isPartialView()) {
                return aNdw3bYe;
            }
        }
        AAnYcst aAnYcst = new AAnYcst(JyjRhy.osx7Pl0E(iterable));
        aAnYcst.rjljd6i(iterable);
        return aAnYcst.ivfTYNl();
    }

    public static <E> ANdw3bYe of(E e10) {
        return copyFromElements(e10);
    }

    public static <T, E> Collector<T, ?, ANdw3bYe> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return AjKBk.c1pvtY(function, toIntFunction);
    }

    @Override // com.google.common.collect.QwG7ExJ
    public GAJbYy entrySet() {
        GAJbYy gAJbYy = this.entrySet;
        if (gAJbYy != null) {
            return gAJbYy;
        }
        GAJbYy gAJbYyCreateEntrySet = createEntrySet();
        this.entrySet = gAJbYyCreateEntrySet;
        return gAJbYyCreateEntrySet;
    }

    @Override // com.google.common.collect.Wl27nX2, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Acgsei iterator() {
        return new MY3jR(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.QwG7ExJ
    @Deprecated
    public final boolean setCount(Object obj, int i10, int i11) {
        throw new UnsupportedOperationException();
    }

    public static <E> ANdw3bYe of(E e10, E e11) {
        return copyFromElements(e10, e11);
    }

    public static <E> ANdw3bYe of(E e10, E e11, E e12) {
        return copyFromElements(e10, e11, e12);
    }

    public static <E> ANdw3bYe of(E e10, E e11, E e12, E e13) {
        return copyFromElements(e10, e11, e12, e13);
    }

    public static <E> ANdw3bYe of(E e10, E e11, E e12, E e13, E e14) {
        return copyFromElements(e10, e11, e12, e13, e14);
    }

    public static <E> ANdw3bYe of(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        return new AAnYcst().eszJ2B0a(e10).eszJ2B0a(e11).eszJ2B0a(e12).eszJ2B0a(e13).eszJ2B0a(e14).eszJ2B0a(e15).oZ7qYn(eArr).ivfTYNl();
    }

    public static <E> ANdw3bYe copyOf(Iterator<? extends E> it2) {
        return new AAnYcst().zPJpxWz(it2).ivfTYNl();
    }
}
