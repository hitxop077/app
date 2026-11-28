package com.google.common.collect;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class DfHk7 {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends com.google.common.collect.AAnYcst {
        public final /* synthetic */ Iterator gmzPK;
        public final /* synthetic */ com.google.common.base.AXWzg4r zYD7SXW6;

        public AAnYcst(Iterator it2, com.google.common.base.AXWzg4r aXWzg4r) {
            this.gmzPK = it2;
            this.zYD7SXW6 = aXWzg4r;
        }

        @Override // com.google.common.collect.AAnYcst
        public Object eszJ2B0a() {
            while (this.gmzPK.hasNext()) {
                Object next = this.gmzPK.next();
                if (this.zYD7SXW6.apply(next)) {
                    return next;
                }
            }
            return aXYSYCVY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Acgsei {
        public final Object njNibPNp;
        public boolean vo5p9AUA;

        public GU39Hcg(Object obj) {
            this.njNibPNp = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.vo5p9AUA;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.vo5p9AUA) {
                throw new NoSuchElementException();
            }
            this.vo5p9AUA = true;
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends com.google.common.collect.MY3jR {
        public static final XlD7V zYD7SXW6 = new LNd998w(new Object[0], 0);
        public final Object[] gmzPK;

        public LNd998w(Object[] objArr, int i10) {
            super(objArr.length, i10);
            this.gmzPK = objArr;
        }

        @Override // com.google.common.collect.MY3jR
        public Object eszJ2B0a(int i10) {
            return this.gmzPK[i10];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Acgsei {
        public final /* synthetic */ Iterator njNibPNp;

        public MY3jR(Iterator it2) {
            this.njNibPNp = it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.njNibPNp.next();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd implements Iterator {
        public Iterator gmzPK;
        public Iterator njNibPNp;
        public Iterator vo5p9AUA = DfHk7.dUI84();
        public Deque zYD7SXW6;

        public N1vNRFSd(Iterator it2) {
            this.gmzPK = (Iterator) com.google.common.base.O5Z56VT6.uYRSwDm(it2);
        }

        public final Iterator eszJ2B0a() {
            while (true) {
                Iterator it2 = this.gmzPK;
                if (it2 != null && it2.hasNext()) {
                    return this.gmzPK;
                }
                Deque deque = this.zYD7SXW6;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.gmzPK = (Iterator) this.zYD7SXW6.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) com.google.common.base.O5Z56VT6.uYRSwDm(this.vo5p9AUA)).hasNext()) {
                Iterator itEszJ2B0a = eszJ2B0a();
                this.gmzPK = itEszJ2B0a;
                if (itEszJ2B0a == null) {
                    return false;
                }
                Iterator it2 = (Iterator) itEszJ2B0a.next();
                this.vo5p9AUA = it2;
                if (it2 instanceof N1vNRFSd) {
                    N1vNRFSd n1vNRFSd = (N1vNRFSd) it2;
                    this.vo5p9AUA = n1vNRFSd.vo5p9AUA;
                    if (this.zYD7SXW6 == null) {
                        this.zYD7SXW6 = new ArrayDeque();
                    }
                    this.zYD7SXW6.addFirst(this.gmzPK);
                    if (n1vNRFSd.zYD7SXW6 != null) {
                        while (!n1vNRFSd.zYD7SXW6.isEmpty()) {
                            this.zYD7SXW6.addFirst((Iterator) n1vNRFSd.zYD7SXW6.removeLast());
                        }
                    }
                    this.gmzPK = n1vNRFSd.gmzPK;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator it2 = this.vo5p9AUA;
            this.njNibPNp = it2;
            return it2.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator it2 = this.njNibPNp;
            if (it2 == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it2.remove();
            this.njNibPNp = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends JYfojWs {
        public final /* synthetic */ com.google.common.base.GU39Hcg vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Iterator it2, com.google.common.base.GU39Hcg gU39Hcg) {
            super(it2);
            this.vo5p9AUA = gU39Hcg;
        }

        @Override // com.google.common.collect.JYfojWs
        public Object eszJ2B0a(Object obj) {
            return this.vo5p9AUA.apply(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 implements EmRtIy {
        public Object gmzPK;
        public final Iterator njNibPNp;
        public boolean vo5p9AUA;

        public W7Cnq5(Iterator it2) {
            this.njNibPNp = (Iterator) com.google.common.base.O5Z56VT6.uYRSwDm(it2);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA || this.njNibPNp.hasNext();
        }

        @Override // com.google.common.collect.EmRtIy, java.util.Iterator
        public Object next() {
            if (!this.vo5p9AUA) {
                return this.njNibPNp.next();
            }
            Object objEszJ2B0a = PUGL0nwi.eszJ2B0a(this.gmzPK);
            this.vo5p9AUA = false;
            this.gmzPK = null;
            return objEszJ2B0a;
        }

        @Override // com.google.common.collect.EmRtIy
        public Object peek() {
            if (!this.vo5p9AUA) {
                this.gmzPK = this.njNibPNp.next();
                this.vo5p9AUA = true;
            }
            return PUGL0nwi.eszJ2B0a(this.gmzPK);
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.O5Z56VT6.oyaOvpOs(!this.vo5p9AUA, "Can't remove after you've peeked at next");
            this.njNibPNp.remove();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum XbU7b implements Iterator {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            Wg91SLQ.ivfTYNl(false);
        }
    }

    public static boolean aXYSYCVY(Iterator it2, com.google.common.base.AXWzg4r aXWzg4r) {
        return yxejkub(it2, aXWzg4r) != -1;
    }

    public static int bsO5Vo(Iterator it2) {
        long j10 = 0;
        while (it2.hasNext()) {
            it2.next();
            j10++;
        }
        return com.google.common.primitives.LNd998w.rjljd6i(j10);
    }

    public static Iterator c1pvtY(Iterator it2, com.google.common.base.GU39Hcg gU39Hcg) {
        com.google.common.base.O5Z56VT6.uYRSwDm(gU39Hcg);
        return new RFQ3AA8(it2, gU39Hcg);
    }

    public static Acgsei dUI84() {
        return oZ7qYn();
    }

    public static Acgsei eImdmIyv(Iterator it2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(it2);
        return it2 instanceof Acgsei ? (Acgsei) it2 : new MY3jR(it2);
    }

    public static void eLbhX59K(Iterator it2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(it2);
        while (it2.hasNext()) {
            it2.next();
            it2.remove();
        }
    }

    public static boolean eszJ2B0a(Collection collection, Iterator it2) {
        com.google.common.base.O5Z56VT6.uYRSwDm(collection);
        com.google.common.base.O5Z56VT6.uYRSwDm(it2);
        boolean zAdd = false;
        while (it2.hasNext()) {
            zAdd |= collection.add(it2.next());
        }
        return zAdd;
    }

    public static boolean ivfTYNl(Iterator it2, Object obj) {
        if (obj == null) {
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it2.hasNext()) {
            if (obj.equals(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean jAM6dcNA(Iterator it2, Collection collection) {
        com.google.common.base.O5Z56VT6.uYRSwDm(collection);
        boolean z10 = false;
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static EmRtIy mTWLV(Iterator it2) {
        return it2 instanceof W7Cnq5 ? (W7Cnq5) it2 : new W7Cnq5(it2);
    }

    public static Acgsei n84TFkA9(Object obj) {
        return new GU39Hcg(obj);
    }

    public static XlD7V oZ7qYn() {
        return LNd998w.zYD7SXW6;
    }

    public static boolean osx7Pl0E(Iterator it2, Iterator it3) {
        while (it2.hasNext()) {
            if (!it3.hasNext() || !com.google.common.base.VVpVRy.eszJ2B0a(it2.next(), it3.next())) {
                return false;
            }
        }
        return !it3.hasNext();
    }

    public static boolean oyaOvpOs(Iterator it2, Collection collection) {
        com.google.common.base.O5Z56VT6.uYRSwDm(collection);
        boolean z10 = false;
        while (it2.hasNext()) {
            if (!collection.contains(it2.next())) {
                it2.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static Object q1ORKN(Iterator it2) {
        Object next;
        do {
            next = it2.next();
        } while (it2.hasNext());
        return next;
    }

    public static Object qLLw0g(Iterator it2, com.google.common.base.AXWzg4r aXWzg4r) {
        com.google.common.base.O5Z56VT6.uYRSwDm(it2);
        com.google.common.base.O5Z56VT6.uYRSwDm(aXWzg4r);
        while (it2.hasNext()) {
            Object next = it2.next();
            if (aXWzg4r.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    public static Object rJCQt16(Iterator it2) {
        if (!it2.hasNext()) {
            return null;
        }
        Object next = it2.next();
        it2.remove();
        return next;
    }

    public static Iterator rjljd6i() {
        return XbU7b.INSTANCE;
    }

    public static boolean rtsRj(Iterator it2, com.google.common.base.AXWzg4r aXWzg4r) {
        com.google.common.base.O5Z56VT6.uYRSwDm(aXWzg4r);
        boolean z10 = false;
        while (it2.hasNext()) {
            if (aXWzg4r.apply(it2.next())) {
                it2.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static String sMxPLer(Iterator it2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        boolean z10 = true;
        while (it2.hasNext()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(it2.next());
            z10 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }

    public static Object uTIfLNK0(Iterator it2, Object obj) {
        return it2.hasNext() ? it2.next() : obj;
    }

    public static Object uYRSwDm(Iterator it2) {
        Object next = it2.next();
        if (!it2.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("expected one element but was: <");
        sb2.append(next);
        for (int i10 = 0; i10 < 4 && it2.hasNext(); i10++) {
            sb2.append(", ");
            sb2.append(it2.next());
        }
        if (it2.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append(Typography.greater);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static int yxejkub(Iterator it2, com.google.common.base.AXWzg4r aXWzg4r) {
        com.google.common.base.O5Z56VT6.yxejkub(aXWzg4r, "predicate");
        int i10 = 0;
        while (it2.hasNext()) {
            if (aXWzg4r.apply(it2.next())) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static Iterator zDWsfFRp(Iterator it2) {
        return new N1vNRFSd(it2);
    }

    public static Acgsei zPJpxWz(Iterator it2, com.google.common.base.AXWzg4r aXWzg4r) {
        com.google.common.base.O5Z56VT6.uYRSwDm(it2);
        com.google.common.base.O5Z56VT6.uYRSwDm(aXWzg4r);
        return new AAnYcst(it2, aXWzg4r);
    }
}
