package p254i8;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ItX6BnZf extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        Intrinsics.checkNotNullParameter(telephonyDisplayInfo, "telephonyDisplayInfo");
        telephonyDisplayInfo.getNetworkType();
        int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        if (overrideNetworkType == 3) {
            EY5bX.eszJ2B0a = true;
            Intrinsics.checkNotNullParameter("NR_NSA", "<set-?>");
            EY5bX.aXYSYCVY = "NR_NSA";
        } else if (overrideNetworkType == 4) {
            EY5bX.eszJ2B0a = true;
            Intrinsics.checkNotNullParameter("NR_NSA_MMWAVE", "<set-?>");
            EY5bX.aXYSYCVY = "NR_NSA_MMWAVE";
        } else if (overrideNetworkType != 5) {
            EY5bX.eszJ2B0a = false;
            Intrinsics.checkNotNullParameter("", "<set-?>");
            EY5bX.aXYSYCVY = "";
        } else {
            EY5bX.eszJ2B0a = true;
            String str = aOrlEQzSQza.bKfx;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            EY5bX.aXYSYCVY = str;
        }
        boolean z10 = EY5bX.eszJ2B0a;
        boolean z11 = EY5bX.eszJ2B0a;
    }
}
