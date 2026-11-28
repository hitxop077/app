package vg4mw;

import aa9a0.HicDZW;
import aa9a0.NUIvmoc;
import android.graphics.drawable.Drawable;
import coil3.JmXmcSi;
import coil3.SFMiYa;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public final HicDZW aXYSYCVY;
    public final int eLbhX59K;
    public final XbU7b eszJ2B0a;
    public final boolean zDWsfFRp;

    public RFQ3AA8(XbU7b xbU7b, HicDZW hicDZW, int i10, boolean z10) {
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = hicDZW;
        this.eLbhX59K = i10;
        this.zDWsfFRp = z10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    @Override // vg4mw.N1vNRFSd
    public void eszJ2B0a() {
        Drawable drawableAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        SFMiYa sFMiYaSgXstV = this.aXYSYCVY.sgXstV();
        Drawable drawableEszJ2B0a = sFMiYaSgXstV != null ? JmXmcSi.eszJ2B0a(sFMiYaSgXstV, this.eszJ2B0a.getView().getResources()) : null;
        bk1xwvoq.N1vNRFSd n1vNRFSdSMxPLer = this.aXYSYCVY.getRequest().sMxPLer();
        int i10 = this.eLbhX59K;
        HicDZW hicDZW = this.aXYSYCVY;
        AAnYcst aAnYcst = new AAnYcst(drawableAXYSYCVY, drawableEszJ2B0a, n1vNRFSdSMxPLer, i10, ((hicDZW instanceof NUIvmoc) && ((NUIvmoc) hicDZW).aXYSYCVY()) ? false : true, this.zDWsfFRp);
        HicDZW hicDZW2 = this.aXYSYCVY;
        if (hicDZW2 instanceof NUIvmoc) {
            this.eszJ2B0a.eLbhX59K(JmXmcSi.eLbhX59K(aAnYcst));
        } else {
            if (!(hicDZW2 instanceof aa9a0.N1vNRFSd)) {
                throw new NoWhenBranchMatchedException();
            }
            this.eszJ2B0a.zDWsfFRp(JmXmcSi.eLbhX59K(aAnYcst));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements N1vNRFSd.MY3jR {
        public final int eLbhX59K;
        public final boolean zDWsfFRp;

        public MY3jR(int i10, boolean z10) {
            this.eLbhX59K = i10;
            this.zDWsfFRp = z10;
            if (i10 <= 0) {
                throw new IllegalArgumentException("durationMillis must be > 0.");
            }
        }

        @Override // vg4mw.N1vNRFSd.MY3jR
        public N1vNRFSd eszJ2B0a(XbU7b xbU7b, HicDZW hicDZW) {
            if (hicDZW instanceof NUIvmoc) {
                return ((NUIvmoc) hicDZW).eszJ2B0a() == coil3.decode.XbU7b.MEMORY_CACHE ? N1vNRFSd.MY3jR.aXYSYCVY.eszJ2B0a(xbU7b, hicDZW) : new RFQ3AA8(xbU7b, hicDZW, this.eLbhX59K, this.zDWsfFRp);
            }
            return N1vNRFSd.MY3jR.aXYSYCVY.eszJ2B0a(xbU7b, hicDZW);
        }

        public /* synthetic */ MY3jR(int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 200 : i10, (i11 & 2) != 0 ? false : z10);
        }
    }
}
