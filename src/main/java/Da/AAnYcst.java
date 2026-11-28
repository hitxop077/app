package Da;

import Ia.Gyx10a;
import java.util.AbstractList;
import java.util.RandomAccess;
import p269io.netty.util.internal.Lx1jI;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends AbstractList implements RandomAccess {
    public static final RFQ3AA8 fdmP9GD = new MY3jR();
    public static final Gyx10a vskcqLTQ = new C0029AAnYcst();
    public int gmzPK;
    public final RFQ3AA8 njNibPNp;
    public int vo5p9AUA;
    public boolean xINpNt2d;
    public Object[] zYD7SXW6;

    /* JADX INFO: renamed from: Da.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0029AAnYcst extends Gyx10a {
        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public LNd998w ivfTYNl() {
            return new LNd998w(16);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RFQ3AA8 {
        public final int aXYSYCVY;
        public int eLbhX59K;
        public final AAnYcst[] eszJ2B0a;
        public int zDWsfFRp;

        public LNd998w(int i10) {
            this.eszJ2B0a = new AAnYcst[Lx1jI.eLbhX59K(i10)];
            int i11 = 0;
            while (true) {
                AAnYcst[] aAnYcstArr = this.eszJ2B0a;
                if (i11 >= aAnYcstArr.length) {
                    this.zDWsfFRp = aAnYcstArr.length;
                    this.eLbhX59K = aAnYcstArr.length;
                    this.aXYSYCVY = aAnYcstArr.length - 1;
                    return;
                }
                aAnYcstArr[i11] = new AAnYcst(this, 16, null);
                i11++;
            }
        }

        public AAnYcst aXYSYCVY() {
            int i10 = this.zDWsfFRp;
            if (i10 == 0) {
                return new AAnYcst(AAnYcst.fdmP9GD, 4, null);
            }
            this.zDWsfFRp = i10 - 1;
            int i11 = (this.eLbhX59K - 1) & this.aXYSYCVY;
            AAnYcst aAnYcst = this.eszJ2B0a[i11];
            this.eLbhX59K = i11;
            return aAnYcst;
        }

        @Override // Da.AAnYcst.RFQ3AA8
        public void eszJ2B0a(AAnYcst aAnYcst) {
            int i10 = this.eLbhX59K;
            this.eszJ2B0a[i10] = aAnYcst;
            this.eLbhX59K = this.aXYSYCVY & (i10 + 1);
            this.zDWsfFRp++;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void eszJ2B0a(AAnYcst aAnYcst);
    }

    public /* synthetic */ AAnYcst(RFQ3AA8 rfq3aa8, int i10, MY3jR mY3jR) {
        this(rfq3aa8, i10);
    }

    public static AAnYcst q1ORKN() {
        return ((LNd998w) vskcqLTQ.aXYSYCVY()).aXYSYCVY();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        VVpVRy.eLbhX59K(obj, "element");
        try {
            dUI84(this.vo5p9AUA, obj);
        } catch (IndexOutOfBoundsException unused) {
            zDWsfFRp();
            dUI84(this.vo5p9AUA, obj);
        }
        this.vo5p9AUA++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.gmzPK = Math.max(this.gmzPK, this.vo5p9AUA);
        this.vo5p9AUA = 0;
    }

    public final void dUI84(int i10, Object obj) {
        this.zYD7SXW6[i10] = obj;
        this.xINpNt2d = true;
    }

    public final void eLbhX59K(int i10) {
        if (i10 < this.vo5p9AUA) {
            return;
        }
        throw new IndexOutOfBoundsException("expected: index < (" + this.vo5p9AUA + "),but actual is (" + this.vo5p9AUA + ")");
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        eLbhX59K(i10);
        return this.zYD7SXW6[i10];
    }

    public Object ivfTYNl(int i10) {
        return this.zYD7SXW6[i10];
    }

    public boolean qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        eLbhX59K(i10);
        Object[] objArr = this.zYD7SXW6;
        Object obj = objArr[i10];
        int i11 = (this.vo5p9AUA - i10) - 1;
        if (i11 > 0) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, i11);
        }
        Object[] objArr2 = this.zYD7SXW6;
        int i12 = this.vo5p9AUA - 1;
        this.vo5p9AUA = i12;
        objArr2[i12] = null;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        VVpVRy.eLbhX59K(obj, "element");
        eLbhX59K(i10);
        Object obj2 = this.zYD7SXW6[i10];
        dUI84(i10, obj);
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.vo5p9AUA;
    }

    public void yxejkub() {
        int iMax = Math.max(this.gmzPK, this.vo5p9AUA);
        for (int i10 = 0; i10 < iMax; i10++) {
            this.zYD7SXW6[i10] = null;
        }
        this.vo5p9AUA = 0;
        this.gmzPK = 0;
        this.xINpNt2d = false;
        this.njNibPNp.eszJ2B0a(this);
    }

    public final void zDWsfFRp() {
        Object[] objArr = this.zYD7SXW6;
        int length = objArr.length << 1;
        if (length < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        this.zYD7SXW6 = objArr2;
    }

    public AAnYcst(RFQ3AA8 rfq3aa8, int i10) {
        this.njNibPNp = rfq3aa8;
        this.zYD7SXW6 = new Object[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        VVpVRy.eLbhX59K(obj, "element");
        eLbhX59K(i10);
        if (this.vo5p9AUA == this.zYD7SXW6.length) {
            zDWsfFRp();
        }
        int i11 = this.vo5p9AUA;
        if (i10 != i11) {
            Object[] objArr = this.zYD7SXW6;
            System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
        }
        dUI84(i10, obj);
        this.vo5p9AUA++;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements RFQ3AA8 {
        @Override // Da.AAnYcst.RFQ3AA8
        public void eszJ2B0a(AAnYcst aAnYcst) {
        }
    }
}
