package p563se;

import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.PNhZ1c;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    public static final void osx7Pl0E(String str, String str2, long j10) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("localisation_keys_fetch_time");
        n1vNRFSd.pIeOLUO0(str);
        n1vNRFSd.cNOKsX(str2);
        n1vNRFSd.tF6en9aP(j10);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public static final void zDWsfFRp(String str, String str2, Exception exc) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("localisation");
        n1vNRFSd.pIeOLUO0(str);
        n1vNRFSd.cNOKsX(str2);
        n1vNRFSd.pfHToxF(exc.getMessage());
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public final void eLbhX59K(final String keyName, final String lang, final Exception exception) {
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (FtRxP0tp.dUI84()) {
            PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: se.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    SFMiYa.zDWsfFRp(keyName, lang, exception);
                }
            });
        }
    }

    public final void ivfTYNl(final String keyName, final long j10, final String lang) {
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        Intrinsics.checkNotNullParameter(lang, "lang");
        if (RangesKt.random(new IntRange(0, 1000), Random.INSTANCE) % 10 == 0) {
            PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: se.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    SFMiYa.osx7Pl0E(keyName, lang, j10);
                }
            });
        }
    }
}
