package Em;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.fastscan.ScanConfigStore;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final boolean eszJ2B0a(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!Lx1jI.xtQACAHT(data)) {
            aXYSYCVY("Check 1: Failed (Not a UPI deep link)");
            return false;
        }
        String queryParameter = Uri.parse(data).getQueryParameter("pa");
        if (queryParameter == null) {
            return false;
        }
        if (StringsKt.endsWith$default(queryParameter, SDKConstants.AT_PAYTM, false, 2, (Object) null)) {
            aXYSYCVY("Check 2: Passed (" + data + ")");
            return true;
        }
        if (ScanConfigStore.INSTANCE.getPriorityQrPayeeRegex().matches(queryParameter)) {
            aXYSYCVY("Check 3: Passed (" + data + ")");
            return true;
        }
        aXYSYCVY("Check 3: Failed (" + data + ")");
        return false;
    }

    public final void aXYSYCVY(String str) {
    }
}
