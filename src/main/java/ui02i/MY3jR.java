package ui02i;

import android.content.Context;
import android.graphics.Color;
import g13xi.RFQ3AA8;
import qphrm.AAnYcst;
import xg1i86h.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public static final int osx7Pl0E = (int) Math.round(5.1000000000000005d);
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final boolean eszJ2B0a;
    public final float ivfTYNl;
    public final int zDWsfFRp;

    public MY3jR(Context context) {
        this(AAnYcst.aXYSYCVY(context, RFQ3AA8.elevationOverlayEnabled, false), rhrh7l5.MY3jR.aXYSYCVY(context, RFQ3AA8.elevationOverlayColor, 0), rhrh7l5.MY3jR.aXYSYCVY(context, RFQ3AA8.elevationOverlayAccentColor, 0), rhrh7l5.MY3jR.aXYSYCVY(context, RFQ3AA8.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    public int aXYSYCVY(int i10, float f10) {
        int i11;
        float fEszJ2B0a = eszJ2B0a(f10);
        int iAlpha = Color.alpha(i10);
        int iZPJpxWz = rhrh7l5.MY3jR.zPJpxWz(LNd998w.mTWLV(i10, 255), this.aXYSYCVY, fEszJ2B0a);
        if (fEszJ2B0a > 0.0f && (i11 = this.eLbhX59K) != 0) {
            iZPJpxWz = rhrh7l5.MY3jR.rjljd6i(iZPJpxWz, LNd998w.mTWLV(i11, osx7Pl0E));
        }
        return LNd998w.mTWLV(iZPJpxWz, iAlpha);
    }

    public int eLbhX59K(int i10, float f10) {
        return (this.eszJ2B0a && osx7Pl0E(i10)) ? aXYSYCVY(i10, f10) : i10;
    }

    public float eszJ2B0a(float f10) {
        float f11 = this.ivfTYNl;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public boolean ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E(int i10) {
        return LNd998w.mTWLV(i10, 255) == this.zDWsfFRp;
    }

    public int zDWsfFRp(float f10) {
        return eLbhX59K(this.zDWsfFRp, f10);
    }

    public MY3jR(boolean z10, int i10, int i11, int i12, float f10) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = f10;
    }
}
