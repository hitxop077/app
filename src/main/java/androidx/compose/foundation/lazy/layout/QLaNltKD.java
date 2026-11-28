package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD implements LNd998w {
    public int aXYSYCVY;
    public LNd998w.MY3jR eLbhX59K;
    public final androidx.compose.runtime.collection.AAnYcst eszJ2B0a = new androidx.compose.runtime.collection.AAnYcst(new LNd998w.MY3jR[16], 0);

    @Override // androidx.compose.foundation.lazy.layout.LNd998w
    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void eLbhX59K(int i10, Object obj) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("size should be >=0, but was " + i10).toString());
        }
        if (i10 == 0) {
            return;
        }
        LNd998w.MY3jR mY3jR = new LNd998w.MY3jR(aXYSYCVY(), i10, obj);
        this.aXYSYCVY = aXYSYCVY() + i10;
        this.eszJ2B0a.eLbhX59K(mY3jR);
    }

    @Override // androidx.compose.foundation.lazy.layout.LNd998w
    public void eszJ2B0a(int i10, int i11, Function1 function1) {
        zDWsfFRp(i10);
        zDWsfFRp(i11);
        if (i11 < i10) {
            throw new IllegalArgumentException(("toIndex (" + i11 + ") should be not smaller than fromIndex (" + i10 + ')').toString());
        }
        int iAXYSYCVY = N1vNRFSd.aXYSYCVY(this.eszJ2B0a, i10);
        int iAXYSYCVY2 = ((LNd998w.MY3jR) this.eszJ2B0a.oyaOvpOs()[iAXYSYCVY]).aXYSYCVY();
        while (iAXYSYCVY2 <= i11) {
            LNd998w.MY3jR mY3jR = (LNd998w.MY3jR) this.eszJ2B0a.oyaOvpOs()[iAXYSYCVY];
            function1.invoke(mY3jR);
            iAXYSYCVY2 += mY3jR.eszJ2B0a();
            iAXYSYCVY++;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.LNd998w
    public LNd998w.MY3jR get(int i10) {
        zDWsfFRp(i10);
        return osx7Pl0E(i10);
    }

    public final boolean ivfTYNl(LNd998w.MY3jR mY3jR, int i10) {
        return i10 < mY3jR.aXYSYCVY() + mY3jR.eszJ2B0a() && mY3jR.aXYSYCVY() <= i10;
    }

    public final LNd998w.MY3jR osx7Pl0E(int i10) {
        LNd998w.MY3jR mY3jR = this.eLbhX59K;
        if (mY3jR != null && ivfTYNl(mY3jR, i10)) {
            return mY3jR;
        }
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        LNd998w.MY3jR mY3jR2 = (LNd998w.MY3jR) aAnYcst.oyaOvpOs()[N1vNRFSd.aXYSYCVY(aAnYcst, i10)];
        this.eLbhX59K = mY3jR2;
        return mY3jR2;
    }

    public final void zDWsfFRp(int i10) {
        if (i10 < 0 || i10 >= aXYSYCVY()) {
            throw new IndexOutOfBoundsException("Index " + i10 + ", size " + aXYSYCVY());
        }
    }
}
