package net.one97.paytm.utils;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.paytm.network.utils.NetworkModule;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final String aXYSYCVY = "AdIdUtils : GAID :";

    public static final String aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CPitRVD.eszJ2B0a.eszJ2B0a(context).bsO5Vo(p497q7.SFMiYa.KEY_ADVERTISING_ID, null, false);
    }

    public static final void eszJ2B0a(Context context) {
        AdvertisingIdClient.MY3jR mY3jREszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (p497q7.LNd998w.htsFy(context)) {
                try {
                    try {
                        mY3jREszJ2B0a = AdvertisingIdClient.eszJ2B0a(context);
                    } catch (IOException e10) {
                        e10.getMessage();
                        mY3jREszJ2B0a = null;
                    } catch (uchv3v.W7Cnq5 e11) {
                        e11.getMessage();
                        mY3jREszJ2B0a = null;
                    }
                } catch (uchv3v.GU39Hcg e12) {
                    e12.getMessage();
                    mY3jREszJ2B0a = null;
                }
                if (mY3jREszJ2B0a == null || mY3jREszJ2B0a.eszJ2B0a() == null) {
                    return;
                }
                String strEszJ2B0a = mY3jREszJ2B0a.eszJ2B0a();
                NetworkModule.setGaid(strEszJ2B0a);
                CPitRVD.eszJ2B0a.eszJ2B0a(context).wtGiK9b(p497q7.SFMiYa.KEY_ADVERTISING_ID, strEszJ2B0a, false);
            }
        } catch (Exception e13) {
            e13.getMessage();
        }
    }
}
