package net.one97.paytm.pluginupi.mapperhome.repository.helper;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import p688wj.Lx1jI;
import p688wj.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public static /* synthetic */ void aXYSYCVY(MY3jR mY3jR, Context context, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "quick_mapper_interstitial_native";
        }
        mY3jR.eszJ2B0a(context, str, str2);
    }

    public final void eszJ2B0a(Context context, String extras, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, context, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, screenName, p688wj.N1vNRFSd.SUCCESS, new Lx1jI("upi_mapper", extras), null, 64, null);
    }
}
