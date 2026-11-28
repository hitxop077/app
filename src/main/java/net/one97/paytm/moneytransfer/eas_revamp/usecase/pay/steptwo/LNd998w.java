package net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.steptwo;

import Je.JQAVH;
import Vn.PYiNAdIe;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.pluginupi.common.utils.ZnYtB8l;
import p291jf.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public final Context aXYSYCVY;
    public final JQAVH eszJ2B0a;

    public LNd998w(JQAVH resourceProvider, Context context) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = resourceProvider;
        this.aXYSYCVY = context;
    }

    public final boolean aXYSYCVY(String str) {
        return ZnYtB8l.eszJ2B0a.uTIfLNK0(this.aXYSYCVY, str);
    }

    public final boolean eLbhX59K(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return !StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null).isEmpty();
    }

    public final O5Z56VT6 eszJ2B0a(String str, boolean z10, String str2, boolean z11, boolean z12, boolean z13) {
        if (z12) {
            return new O5Z56VT6(false, true, this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_international_consent, new Object[0]), z13, true, null, 32, null);
        }
        if (aXYSYCVY(str)) {
            return new O5Z56VT6(true, z10, this.eszJ2B0a.eszJ2B0a(XR9Xco.upi_create_extra_upi_message, new Object[0]), true, false, PYiNAdIe.eszJ2B0a.f7zGF8Sm());
        }
        if (eLbhX59K(str2)) {
            return new O5Z56VT6(true, z11, this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_other_psp_onboard, new Object[0]), true, false, PYiNAdIe.eszJ2B0a.gpoRWI());
        }
        return null;
    }
}
