package net.one97.paytm.recharge;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XR9Xco {
    public static boolean aXYSYCVY;
    public static final XR9Xco eszJ2B0a = new XR9Xco();
    public static final int eLbhX59K = 8;

    public static final void aXYSYCVY() {
        Pl.XbU7b.eszJ2B0a.osx7Pl0E(new CJRJarvisCommonComponentImpl());
    }

    public final void eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aXYSYCVY) {
            return;
        }
        try {
            p624ud.RFQ3AA8 rfq3aa8 = p624ud.RFQ3AA8.eszJ2B0a;
            rfq3aa8.eszJ2B0a(p497q7.SFMiYa.PAYTYPE_DONATION, new N1vNRFSd(context, p497q7.SFMiYa.PAYTYPE_DONATION));
            rfq3aa8.eszJ2B0a("Fastag", new N1vNRFSd(context, "Fastag"));
            rfq3aa8.eszJ2B0a("OTTSubscription", new N1vNRFSd(context, "OTTSubscription"));
            rfq3aa8.eszJ2B0a("H5Automatic", new N1vNRFSd(context, "H5Automatic"));
            aXYSYCVY = true;
        } catch (Exception unused) {
            aXYSYCVY = false;
            p481pm.AAnYcst.eszJ2B0a.dUI84("RechargeAndUtilityDeepLinkHandler -> handleDeepLink -> URL_TYPE_DONATION -> H5DataProvider not initialized.");
        }
    }
}
