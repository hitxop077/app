package p140eh;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.metadata.RFQ3AA8;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public final RFQ3AA8 aXYSYCVY;
    public final GTMLoader eszJ2B0a;

    public MY3jR(GTMLoader gtm, RFQ3AA8 metadata) {
        Intrinsics.checkNotNullParameter(gtm, "gtm");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.eszJ2B0a = gtm;
        this.aXYSYCVY = metadata;
    }

    public String aXYSYCVY() {
        String strQ1ORKN = this.aXYSYCVY.q1ORKN("tagSummaryApiUrl");
        if (strQ1ORKN == null) {
            strQ1ORKN = this.eszJ2B0a.k3b39g5();
        }
        return strQ1ORKN + "?pthVersion=103";
    }

    public String eLbhX59K() {
        String strQ1ORKN = this.aXYSYCVY.q1ORKN("userTagsSummaryApiUrl");
        if (strQ1ORKN == null) {
            strQ1ORKN = this.eszJ2B0a.egsKh();
        }
        return strQ1ORKN + "?pthVersion=103";
    }

    public String eszJ2B0a(String str) {
        String strYxejkub;
        if (str == null || (strYxejkub = this.aXYSYCVY.yxejkub(str)) == null) {
            strYxejkub = this.eszJ2B0a.m8rcW6() + "/filter";
        }
        return strYxejkub + "?pthVersion=103";
    }

    public String zDWsfFRp() {
        return this.eszJ2B0a.ceTXybVl() + "?pthVersion=103";
    }
}
