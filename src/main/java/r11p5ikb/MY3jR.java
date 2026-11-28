package r11p5ikb;

import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.OKFkKs;
import fu36n3.VVpVRy;
import fxz8mb.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR implements H2DWl {
    public final AAnYcst aXYSYCVY;
    public final AAnYcst eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public final AAnYcst zDWsfFRp;

    public MY3jR(AAnYcst aAnYcst, AAnYcst aAnYcst2, AAnYcst aAnYcst3, AAnYcst aAnYcst4) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = aAnYcst2;
        this.eLbhX59K = aAnYcst3;
        this.zDWsfFRp = aAnYcst4;
    }

    public static /* synthetic */ MY3jR zDWsfFRp(MY3jR mY3jR, AAnYcst aAnYcst, AAnYcst aAnYcst2, AAnYcst aAnYcst3, AAnYcst aAnYcst4, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i10 & 1) != 0) {
            aAnYcst = mY3jR.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            aAnYcst2 = mY3jR.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            aAnYcst3 = mY3jR.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            aAnYcst4 = mY3jR.zDWsfFRp;
        }
        return mY3jR.eLbhX59K(aAnYcst, aAnYcst2, aAnYcst3, aAnYcst4);
    }

    public final MY3jR aXYSYCVY(AAnYcst aAnYcst) {
        return eLbhX59K(aAnYcst, aAnYcst, aAnYcst, aAnYcst);
    }

    public final AAnYcst dUI84() {
        return this.zDWsfFRp;
    }

    public abstract MY3jR eLbhX59K(AAnYcst aAnYcst, AAnYcst aAnYcst2, AAnYcst aAnYcst3, AAnYcst aAnYcst4);

    @Override // androidx.compose.ui.graphics.H2DWl
    public final OKFkKs eszJ2B0a(long j10, AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w) {
        float fEszJ2B0a = this.eszJ2B0a.eszJ2B0a(j10, lNd998w);
        float fEszJ2B0a2 = this.aXYSYCVY.eszJ2B0a(j10, lNd998w);
        float fEszJ2B0a3 = this.eLbhX59K.eszJ2B0a(j10, lNd998w);
        float fEszJ2B0a4 = this.zDWsfFRp.eszJ2B0a(j10, lNd998w);
        float fOZ7qYn = VVpVRy.oZ7qYn(j10);
        float f10 = fEszJ2B0a + fEszJ2B0a4;
        if (f10 > fOZ7qYn) {
            float f11 = fOZ7qYn / f10;
            fEszJ2B0a *= f11;
            fEszJ2B0a4 *= f11;
        }
        float f12 = fEszJ2B0a2 + fEszJ2B0a3;
        if (f12 > fOZ7qYn) {
            float f13 = fOZ7qYn / f12;
            fEszJ2B0a2 *= f13;
            fEszJ2B0a3 *= f13;
        }
        if (fEszJ2B0a >= 0.0f && fEszJ2B0a2 >= 0.0f && fEszJ2B0a3 >= 0.0f && fEszJ2B0a4 >= 0.0f) {
            return ivfTYNl(j10, fEszJ2B0a, fEszJ2B0a2, fEszJ2B0a3, fEszJ2B0a4, aXWzg4r);
        }
        throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fEszJ2B0a + ", topEnd = " + fEszJ2B0a2 + ", bottomEnd = " + fEszJ2B0a3 + ", bottomStart = " + fEszJ2B0a4 + ")!").toString());
    }

    public abstract OKFkKs ivfTYNl(long j10, float f10, float f11, float f12, float f13, AXWzg4r aXWzg4r);

    public final AAnYcst oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final AAnYcst osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final AAnYcst rjljd6i() {
        return this.eszJ2B0a;
    }
}
