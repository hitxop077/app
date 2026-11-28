package Im;

import android.util.Size;
import kotlin.NoWhenBranchMatchedException;
import net.one97.paytm.scanner.fastscan.ScanConfigStore;
import net.one97.paytm.scanner.utils.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements M6.MY3jR, p011a7.MY3jR {
    public static final Size aXYSYCVY = null;
    public static final Size eLbhX59K;
    public static final MY3jR eszJ2B0a;
    public static final M6.MY3jR.AAnYcst ivfTYNl = null;
    public static final M6.MY3jR.RFQ3AA8 zDWsfFRp;

    static {
        MY3jR mY3jR = new MY3jR();
        eszJ2B0a = mY3jR;
        eLbhX59K = ScanConfigStore.INSTANCE.getResolutionOptimization() ? mY3jR.osx7Pl0E() : mY3jR.ivfTYNl();
        zDWsfFRp = mY3jR.oZ7qYn();
    }

    @Override // M6.MY3jR, p011a7.MY3jR
    public Size aXYSYCVY() {
        return eLbhX59K;
    }

    public final float dUI84() {
        M6.MY3jR.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
        if (aAnYcstZDWsfFRp instanceof M6.MY3jR.AAnYcst.C0118MY3jR) {
            return ((M6.MY3jR.AAnYcst.C0118MY3jR) zDWsfFRp()).eszJ2B0a();
        }
        if (aAnYcstZDWsfFRp == null) {
            return 0.0f;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // M6.MY3jR
    public Size eLbhX59K() {
        return aXYSYCVY;
    }

    @Override // M6.MY3jR, p011a7.MY3jR
    public M6.MY3jR.RFQ3AA8 eszJ2B0a() {
        return zDWsfFRp;
    }

    public final Size ivfTYNl() {
        return H8UuVVi.aXYSYCVY() ? new Size(1080, 1440) : new Size(1440, 1080);
    }

    public final M6.MY3jR.RFQ3AA8 oZ7qYn() {
        return H8UuVVi.aXYSYCVY() ? new M6.MY3jR.RFQ3AA8.C0120MY3jR(1.5f) : new M6.MY3jR.RFQ3AA8.C0120MY3jR(ScanConfigStore.INSTANCE.getScanosaurConfig().getZoom());
    }

    public final Size osx7Pl0E() {
        return p763z6.AAnYcst.Provider.eszJ2B0a() != p763z6.AAnYcst.LOW ? new Size(1920, 1080) : new Size(1280, 720);
    }

    @Override // M6.MY3jR
    public M6.MY3jR.AAnYcst zDWsfFRp() {
        return ivfTYNl;
    }
}
