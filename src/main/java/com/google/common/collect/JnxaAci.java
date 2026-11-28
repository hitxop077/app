package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JnxaAci {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends EfnyevO {
        public final /* synthetic */ com.google.common.base.GU39Hcg gmzPK;
        public final /* synthetic */ Iterable vo5p9AUA;

        public AAnYcst(Iterable iterable, com.google.common.base.GU39Hcg gU39Hcg) {
            this.vo5p9AUA = iterable;
            this.gmzPK = gU39Hcg;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return DfHk7.c1pvtY(this.vo5p9AUA.iterator(), this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends EfnyevO {
        public final /* synthetic */ com.google.common.base.AXWzg4r gmzPK;
        public final /* synthetic */ Iterable vo5p9AUA;

        public MY3jR(Iterable iterable, com.google.common.base.AXWzg4r aXWzg4r) {
            this.vo5p9AUA = iterable;
            this.gmzPK = aXWzg4r;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return DfHk7.zPJpxWz(this.vo5p9AUA.iterator(), this.gmzPK);
        }
    }

    public static boolean aXYSYCVY(Iterable iterable, com.google.common.base.AXWzg4r aXWzg4r) {
        return DfHk7.aXYSYCVY(iterable.iterator(), aXWzg4r);
    }

    public static Object dUI84(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return DfHk7.q1ORKN(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return oZ7qYn(list);
    }

    public static Collection eLbhX59K(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : XVd5q.zPJpxWz(iterable.iterator());
    }

    public static boolean eszJ2B0a(Collection collection, Iterable iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : DfHk7.eszJ2B0a(collection, ((Iterable) com.google.common.base.O5Z56VT6.uYRSwDm(iterable)).iterator());
    }

    public static Iterable ivfTYNl(Iterable iterable, com.google.common.base.AXWzg4r aXWzg4r) {
        com.google.common.base.O5Z56VT6.uYRSwDm(iterable);
        com.google.common.base.O5Z56VT6.uYRSwDm(aXWzg4r);
        return new MY3jR(iterable, aXWzg4r);
    }

    public static String mTWLV(Iterable iterable) {
        return DfHk7.sMxPLer(iterable.iterator());
    }

    public static Object oZ7qYn(List list) {
        return list.get(list.size() - 1);
    }

    public static Object osx7Pl0E(Iterable iterable, Object obj) {
        return DfHk7.uTIfLNK0(iterable.iterator(), obj);
    }

    public static boolean q1ORKN(List list, com.google.common.base.AXWzg4r aXWzg4r) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < list.size()) {
            Object obj = list.get(i10);
            if (!aXWzg4r.apply(obj)) {
                if (i10 > i11) {
                    try {
                        list.set(i11, obj);
                    } catch (IllegalArgumentException unused) {
                        uTIfLNK0(list, aXWzg4r, i11, i10);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        uTIfLNK0(list, aXWzg4r, i11, i10);
                        return true;
                    }
                }
                i11++;
            }
            i10++;
        }
        list.subList(i11, list.size()).clear();
        return i10 != i11;
    }

    public static boolean qLLw0g(Iterable iterable, com.google.common.base.AXWzg4r aXWzg4r) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? q1ORKN((List) iterable, (com.google.common.base.AXWzg4r) com.google.common.base.O5Z56VT6.uYRSwDm(aXWzg4r)) : DfHk7.rtsRj(iterable.iterator(), aXWzg4r);
    }

    public static Iterable rJCQt16(Iterable iterable, com.google.common.base.GU39Hcg gU39Hcg) {
        com.google.common.base.O5Z56VT6.uYRSwDm(iterable);
        com.google.common.base.O5Z56VT6.uYRSwDm(gU39Hcg);
        return new AAnYcst(iterable, gU39Hcg);
    }

    public static Object rjljd6i(Iterable iterable) {
        return DfHk7.uYRSwDm(iterable.iterator());
    }

    public static void uTIfLNK0(List list, com.google.common.base.AXWzg4r aXWzg4r, int i10, int i11) {
        for (int size = list.size() - 1; size > i11; size--) {
            if (aXWzg4r.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            list.remove(i12);
        }
    }

    public static Object[] uYRSwDm(Iterable iterable) {
        return eLbhX59K(iterable).toArray();
    }

    public static Object[] yxejkub(Iterable iterable, Object[] objArr) {
        return eLbhX59K(iterable).toArray(objArr);
    }

    public static Iterable zDWsfFRp(Iterable iterable, Iterable iterable2) {
        return EfnyevO.aXYSYCVY(iterable, iterable2);
    }

    public static boolean zPJpxWz(Iterable iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }
}
