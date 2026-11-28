package W3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public com.paytm.android.pd.scanner.usecase.XbU7b aXYSYCVY = com.paytm.android.pd.scanner.usecase.XbU7b.GRANT_PERMISSION;
    public boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public com.paytm.android.pd.scanner.usecase.XbU7b zDWsfFRp;

    public AAnYcst(boolean z10) {
        this.eszJ2B0a = z10;
    }

    public final com.paytm.android.pd.scanner.usecase.XbU7b aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final MY3jR dUI84() {
        return new MY3jR(com.paytm.android.pd.scanner.usecase.N1vNRFSd.ALLOW, eszJ2B0a(), false, 4, null);
    }

    public final void eLbhX59K() {
        if (this.eszJ2B0a) {
            this.aXYSYCVY = com.paytm.android.pd.scanner.usecase.XbU7b.GRANT_PERMISSION;
        }
    }

    public final com.paytm.android.pd.scanner.usecase.XbU7b eszJ2B0a() {
        if (!this.eLbhX59K && this.zDWsfFRp == this.aXYSYCVY) {
            return null;
        }
        this.eLbhX59K = false;
        com.paytm.android.pd.scanner.usecase.XbU7b xbU7b = this.aXYSYCVY;
        this.zDWsfFRp = xbU7b;
        return xbU7b;
    }

    public final MY3jR ivfTYNl() {
        zDWsfFRp();
        return new MY3jR(null, eszJ2B0a(), false, 5, null);
    }

    public final MY3jR oZ7qYn() {
        zDWsfFRp();
        return new MY3jR(com.paytm.android.pd.scanner.usecase.N1vNRFSd.DENY_AND_DONT_ASK_AGAIN, eszJ2B0a(), false, 4, null);
    }

    public final MY3jR osx7Pl0E(boolean z10, boolean z11) {
        if (!z11) {
            eLbhX59K();
            return new MY3jR(null, eszJ2B0a(), true, 1, null);
        }
        if (!z10) {
            return new MY3jR(null, null, false, 7, null);
        }
        eLbhX59K();
        return new MY3jR(com.paytm.android.pd.scanner.usecase.N1vNRFSd.DENY, eszJ2B0a(), false, 4, null);
    }

    public final boolean qLLw0g(com.paytm.utility.permission.Bv3FS state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.eszJ2B0a) {
            this.aXYSYCVY = RFQ3AA8.aXYSYCVY(state) ? com.paytm.android.pd.scanner.usecase.XbU7b.OPEN_SETTINGS : com.paytm.android.pd.scanner.usecase.XbU7b.GRANT_PERMISSION;
        }
        return RFQ3AA8.eszJ2B0a(state);
    }

    public final MY3jR rjljd6i() {
        return new MY3jR(null, eszJ2B0a(), false, 5, null);
    }

    public final void zDWsfFRp() {
        if (this.eszJ2B0a) {
            this.aXYSYCVY = com.paytm.android.pd.scanner.usecase.XbU7b.OPEN_SETTINGS;
        }
    }

    public final void zPJpxWz(boolean z10) {
        if (z10) {
            this.eLbhX59K = true;
            this.zDWsfFRp = null;
        }
    }
}
