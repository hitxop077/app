package androidx.compose.ui.platform;

import androidx.compose.ui.graphics.IY86dI;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PI2oT3rO {
    public long aXYSYCVY;
    public String dUI84;
    public androidx.compose.ui.text.font.ZKBAd eLbhX59K;
    public long eszJ2B0a;
    public androidx.compose.ui.text.font.PGzD6265 ivfTYNl;
    public long oZ7qYn;
    public androidx.compose.ui.text.font.VI3TfJlk osx7Pl0E;
    public long q1ORKN;
    public yerx2.N1vNRFSd qLLw0g;
    public androidx.compose.ui.text.style.MY3jR rjljd6i;
    public androidx.compose.ui.text.style.Lx1jI uTIfLNK0;
    public IY86dI uYRSwDm;
    public androidx.compose.ui.text.font.IMpOqqn zDWsfFRp;
    public androidx.compose.ui.text.style.U080F zPJpxWz;

    public /* synthetic */ PI2oT3rO(long j10, long j11, androidx.compose.ui.text.font.ZKBAd zKBAd, androidx.compose.ui.text.font.IMpOqqn iMpOqqn, androidx.compose.ui.text.font.PGzD6265 pGzD6265, androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk, String str, long j12, androidx.compose.ui.text.style.MY3jR mY3jR, androidx.compose.ui.text.style.U080F u080f, yerx2.N1vNRFSd n1vNRFSd, long j13, androidx.compose.ui.text.style.Lx1jI lx1jI, IY86dI iY86dI, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, zKBAd, iMpOqqn, pGzD6265, vI3TfJlk, str, j12, mY3jR, u080f, n1vNRFSd, j13, lx1jI, iY86dI);
    }

    public final void aXYSYCVY(androidx.compose.ui.text.style.MY3jR mY3jR) {
        this.rjljd6i = mY3jR;
    }

    public final void dUI84(androidx.compose.ui.text.font.PGzD6265 pGzD6265) {
        this.ivfTYNl = pGzD6265;
    }

    public final void eLbhX59K(long j10) {
        this.eszJ2B0a = j10;
    }

    public final void eszJ2B0a(long j10) {
        this.q1ORKN = j10;
    }

    public final void ivfTYNl(long j10) {
        this.aXYSYCVY = j10;
    }

    public final void oZ7qYn(androidx.compose.ui.text.font.ZKBAd zKBAd) {
        this.eLbhX59K = zKBAd;
    }

    public final void osx7Pl0E(androidx.compose.ui.text.font.IMpOqqn iMpOqqn) {
        this.zDWsfFRp = iMpOqqn;
    }

    public final void q1ORKN(androidx.compose.ui.text.style.U080F u080f) {
        this.zPJpxWz = u080f;
    }

    public final void qLLw0g(androidx.compose.ui.text.style.Lx1jI lx1jI) {
        this.uTIfLNK0 = lx1jI;
    }

    public final void rjljd6i(long j10) {
        this.oZ7qYn = j10;
    }

    public final androidx.compose.ui.text.EY5bX uTIfLNK0() {
        return new androidx.compose.ui.text.EY5bX(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 49152, (DefaultConstructorMarker) null);
    }

    public final void zDWsfFRp(String str) {
        this.dUI84 = str;
    }

    public final void zPJpxWz(IY86dI iY86dI) {
        this.uYRSwDm = iY86dI;
    }

    public PI2oT3rO(long j10, long j11, androidx.compose.ui.text.font.ZKBAd zKBAd, androidx.compose.ui.text.font.IMpOqqn iMpOqqn, androidx.compose.ui.text.font.PGzD6265 pGzD6265, androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk, String str, long j12, androidx.compose.ui.text.style.MY3jR mY3jR, androidx.compose.ui.text.style.U080F u080f, yerx2.N1vNRFSd n1vNRFSd, long j13, androidx.compose.ui.text.style.Lx1jI lx1jI, IY86dI iY86dI) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = zKBAd;
        this.zDWsfFRp = iMpOqqn;
        this.ivfTYNl = pGzD6265;
        this.osx7Pl0E = vI3TfJlk;
        this.dUI84 = str;
        this.oZ7qYn = j12;
        this.rjljd6i = mY3jR;
        this.zPJpxWz = u080f;
        this.qLLw0g = n1vNRFSd;
        this.q1ORKN = j13;
        this.uTIfLNK0 = lx1jI;
        this.uYRSwDm = iY86dI;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PI2oT3rO(long j10, long j11, androidx.compose.ui.text.font.ZKBAd zKBAd, androidx.compose.ui.text.font.IMpOqqn iMpOqqn, androidx.compose.ui.text.font.PGzD6265 pGzD6265, androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk, String str, long j12, androidx.compose.ui.text.style.MY3jR mY3jR, androidx.compose.ui.text.style.U080F u080f, yerx2.N1vNRFSd n1vNRFSd, long j13, androidx.compose.ui.text.style.Lx1jI lx1jI, IY86dI iY86dI, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long jOsx7Pl0E = (i10 & 1) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E() : j10;
        long jEszJ2B0a = (i10 & 2) != 0 ? fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a() : j11;
        androidx.compose.ui.text.font.ZKBAd zKBAd2 = (i10 & 4) != 0 ? null : zKBAd;
        androidx.compose.ui.text.font.IMpOqqn iMpOqqn2 = (i10 & 8) != 0 ? null : iMpOqqn;
        androidx.compose.ui.text.font.PGzD6265 pGzD6266 = (i10 & 16) != 0 ? null : pGzD6265;
        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk2 = (i10 & 32) != 0 ? null : vI3TfJlk;
        String str2 = (i10 & 64) != 0 ? null : str;
        long jEszJ2B0a2 = (i10 & 128) != 0 ? fxz8mb.Jg4Z0Io9.aXYSYCVY.eszJ2B0a() : j12;
        androidx.compose.ui.text.style.MY3jR mY3jR2 = (i10 & 256) != 0 ? null : mY3jR;
        androidx.compose.ui.text.style.U080F u080f2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : u080f;
        yerx2.N1vNRFSd n1vNRFSd2 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : n1vNRFSd;
        long jOsx7Pl0E2 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E() : j13;
        androidx.compose.ui.text.font.IMpOqqn iMpOqqn3 = iMpOqqn2;
        androidx.compose.ui.text.font.PGzD6265 pGzD6267 = pGzD6266;
        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlk3 = vI3TfJlk2;
        String str3 = str2;
        long j14 = jEszJ2B0a2;
        androidx.compose.ui.text.style.MY3jR mY3jR3 = mY3jR2;
        androidx.compose.ui.text.style.U080F u080f3 = u080f2;
        yerx2.N1vNRFSd n1vNRFSd3 = n1vNRFSd2;
        long j15 = jOsx7Pl0E2;
        this(jOsx7Pl0E, jEszJ2B0a, zKBAd2, iMpOqqn3, pGzD6267, vI3TfJlk3, str3, j14, mY3jR3, u080f3, n1vNRFSd3, j15, (i10 & 4096) != 0 ? null : lx1jI, (i10 & 8192) != 0 ? null : iY86dI, null);
    }
}
