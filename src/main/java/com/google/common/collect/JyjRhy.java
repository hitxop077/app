package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JyjRhy {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst extends NrgHOGN.N1vNRFSd {
        public abstract QwG7ExJ aXYSYCVY();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            aXYSYCVY().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return aXYSYCVY().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return aXYSYCVY().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return aXYSYCVY().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return aXYSYCVY().remove(obj, IntCompanionObject.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return aXYSYCVY().entrySet().size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends MY3jR implements Serializable {
        private static final long serialVersionUID = 0;
        private final int count;
        private final Object element;

        public LNd998w(Object obj, int i10) {
            this.element = obj;
            this.count = i10;
            Wg91SLQ.aXYSYCVY(i10, "count");
        }

        @Override // com.google.common.collect.QwG7ExJ.MY3jR
        public final int getCount() {
            return this.count;
        }

        @Override // com.google.common.collect.QwG7ExJ.MY3jR
        public final Object getElement() {
            return this.element;
        }

        public LNd998w nextInBucket() {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR implements QwG7ExJ.MY3jR {
        public boolean equals(Object obj) {
            if (obj instanceof QwG7ExJ.MY3jR) {
                QwG7ExJ.MY3jR mY3jR = (QwG7ExJ.MY3jR) obj;
                if (getCount() == mY3jR.getCount() && com.google.common.base.VVpVRy.eszJ2B0a(getElement(), mY3jR.getElement())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Object element = getElement();
            return (element == null ? 0 : element.hashCode()) ^ getCount();
        }

        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Iterator {
        public boolean fdmP9GD;
        public QwG7ExJ.MY3jR gmzPK;
        public final QwG7ExJ njNibPNp;
        public final Iterator vo5p9AUA;
        public int xINpNt2d;
        public int zYD7SXW6;

        public N1vNRFSd(QwG7ExJ qwG7ExJ, Iterator it2) {
            this.njNibPNp = qwG7ExJ;
            this.vo5p9AUA = it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.zYD7SXW6 > 0 || this.vo5p9AUA.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.zYD7SXW6 == 0) {
                QwG7ExJ.MY3jR mY3jR = (QwG7ExJ.MY3jR) this.vo5p9AUA.next();
                this.gmzPK = mY3jR;
                int count = mY3jR.getCount();
                this.zYD7SXW6 = count;
                this.xINpNt2d = count;
            }
            this.zYD7SXW6--;
            this.fdmP9GD = true;
            QwG7ExJ.MY3jR mY3jR2 = this.gmzPK;
            Objects.requireNonNull(mY3jR2);
            return mY3jR2.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            Wg91SLQ.ivfTYNl(this.fdmP9GD);
            if (this.xINpNt2d == 1) {
                this.vo5p9AUA.remove();
            } else {
                QwG7ExJ qwG7ExJ = this.njNibPNp;
                QwG7ExJ.MY3jR mY3jR = this.gmzPK;
                Objects.requireNonNull(mY3jR);
                qwG7ExJ.remove(mY3jR.getElement());
            }
            this.xINpNt2d--;
            this.fdmP9GD = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 extends NrgHOGN.N1vNRFSd {
        public abstract QwG7ExJ aXYSYCVY();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            aXYSYCVY().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof QwG7ExJ.MY3jR) {
                QwG7ExJ.MY3jR mY3jR = (QwG7ExJ.MY3jR) obj;
                if (mY3jR.getCount() > 0 && aXYSYCVY().count(mY3jR.getElement()) == mY3jR.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof QwG7ExJ.MY3jR) {
                QwG7ExJ.MY3jR mY3jR = (QwG7ExJ.MY3jR) obj;
                Object element = mY3jR.getElement();
                int count = mY3jR.getCount();
                if (count != 0) {
                    return aXYSYCVY().setCount(element, count, 0);
                }
            }
            return false;
        }
    }

    public static boolean aXYSYCVY(QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2) {
        if (qwG7ExJ2 instanceof com.google.common.collect.N1vNRFSd) {
            return eszJ2B0a(qwG7ExJ, (com.google.common.collect.N1vNRFSd) qwG7ExJ2);
        }
        if (qwG7ExJ2.isEmpty()) {
            return false;
        }
        for (QwG7ExJ.MY3jR mY3jR : qwG7ExJ2.entrySet()) {
            qwG7ExJ.add(mY3jR.getElement(), mY3jR.getCount());
        }
        return true;
    }

    public static Iterator dUI84(QwG7ExJ qwG7ExJ) {
        return new N1vNRFSd(qwG7ExJ, qwG7ExJ.entrySet().iterator());
    }

    public static boolean eLbhX59K(QwG7ExJ qwG7ExJ, Collection collection) {
        com.google.common.base.O5Z56VT6.uYRSwDm(qwG7ExJ);
        com.google.common.base.O5Z56VT6.uYRSwDm(collection);
        if (collection instanceof QwG7ExJ) {
            return aXYSYCVY(qwG7ExJ, (QwG7ExJ) collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        return DfHk7.eszJ2B0a(qwG7ExJ, collection.iterator());
    }

    public static boolean eszJ2B0a(QwG7ExJ qwG7ExJ, com.google.common.collect.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd.isEmpty()) {
            return false;
        }
        n1vNRFSd.addTo(qwG7ExJ);
        return true;
    }

    public static QwG7ExJ.MY3jR ivfTYNl(Object obj, int i10) {
        return new LNd998w(obj, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean oZ7qYn(QwG7ExJ qwG7ExJ, Collection collection) {
        if (collection instanceof QwG7ExJ) {
            collection = ((QwG7ExJ) collection).elementSet();
        }
        return qwG7ExJ.elementSet().removeAll(collection);
    }

    public static int osx7Pl0E(Iterable iterable) {
        if (iterable instanceof QwG7ExJ) {
            return ((QwG7ExJ) iterable).elementSet().size();
        }
        return 11;
    }

    public static boolean qLLw0g(QwG7ExJ qwG7ExJ, Object obj, int i10, int i11) {
        Wg91SLQ.aXYSYCVY(i10, "oldCount");
        Wg91SLQ.aXYSYCVY(i11, "newCount");
        if (qwG7ExJ.count(obj) != i10) {
            return false;
        }
        qwG7ExJ.setCount(obj, i11);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean rjljd6i(QwG7ExJ qwG7ExJ, Collection collection) {
        com.google.common.base.O5Z56VT6.uYRSwDm(collection);
        if (collection instanceof QwG7ExJ) {
            collection = ((QwG7ExJ) collection).elementSet();
        }
        return qwG7ExJ.elementSet().retainAll(collection);
    }

    public static boolean zDWsfFRp(QwG7ExJ qwG7ExJ, Object obj) {
        if (obj == qwG7ExJ) {
            return true;
        }
        if (obj instanceof QwG7ExJ) {
            QwG7ExJ qwG7ExJ2 = (QwG7ExJ) obj;
            if (qwG7ExJ.size() == qwG7ExJ2.size() && qwG7ExJ.entrySet().size() == qwG7ExJ2.entrySet().size()) {
                for (QwG7ExJ.MY3jR mY3jR : qwG7ExJ2.entrySet()) {
                    if (qwG7ExJ.count(mY3jR.getElement()) != mY3jR.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static int zPJpxWz(QwG7ExJ qwG7ExJ, Object obj, int i10) {
        Wg91SLQ.aXYSYCVY(i10, "count");
        int iCount = qwG7ExJ.count(obj);
        int i11 = i10 - iCount;
        if (i11 > 0) {
            qwG7ExJ.add(obj, i11);
            return iCount;
        }
        if (i11 < 0) {
            qwG7ExJ.remove(obj, -i11);
        }
        return iCount;
    }
}
