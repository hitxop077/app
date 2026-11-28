package net.one97.paytm.moneytransfer.eas_revamp.usecase.payeeinfo;

import Je.GU39Hcg;
import Je.JQAVH;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.eas_revamp.components.ComposeList;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import p291jf.Gyx10a;
import p291jf.NUIvmoc;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final JQAVH eszJ2B0a;

    public MY3jR(JQAVH resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.eszJ2B0a = resourceProvider;
    }

    public static final String aXYSYCVY(String str, String str2, boolean z10) {
        if (Lx1jI.nuVNgEgU(str)) {
            return eLbhX59K(z10, str);
        }
        if (StringsKt.equals(str, str2, true)) {
            return null;
        }
        return str;
    }

    public static final String eLbhX59K(boolean z10, String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return z10 ? UpiUtilsKT.eszJ2B0a.u4hrVG5i(str) : str;
    }

    public final Object eszJ2B0a(String str, String str2, String str3, boolean z10, String str4, ComposeList composeList, String str5, String str6, boolean z11, Continuation continuation) {
        String strDUI84;
        String strAXYSYCVY = aXYSYCVY(str3, str, z10);
        String strDUI85 = str2 != null ? ZKBAd.dUI84(str2) : null;
        if (!z11 || strDUI85 == null || StringsKt.isBlank(strDUI85)) {
            strDUI84 = str != null ? ZKBAd.dUI84(str) : null;
        } else {
            strDUI84 = strDUI85;
        }
        if (strDUI84 != null && !StringsKt.isBlank(strDUI84) && strDUI85 != null && !StringsKt.isBlank(strDUI85) && !GU39Hcg.eImdmIyv(strDUI84, strDUI85).booleanValue()) {
            Intrinsics.checkNotNull(strDUI84);
            return new Gyx10a(strDUI84, this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_revamp_banking_name_label, new Object[0]) + " " + strDUI85, str4, str5, ZTkvew3.egsKh(strDUI84), composeList, (!z11 || StringsKt.isBlank(strDUI85)) ? NUIvmoc.VERIFIED_AND_DIFFERENT_NAME : NUIvmoc.VERIFIED, true, z11, str6);
        }
        if (str2 != null && !StringsKt.isBlank(str2)) {
            Intrinsics.checkNotNull(strDUI85);
            return new Gyx10a(strDUI85, strAXYSYCVY, str4, str5, ZTkvew3.egsKh(strDUI85), composeList, NUIvmoc.VERIFIED, true, z11, str6);
        }
        if (str == null || StringsKt.isBlank(str)) {
            return new Gyx10a("", "", null, str5, null, composeList, NUIvmoc.NOT_VERIFIED, false, z11, str6);
        }
        Intrinsics.checkNotNull(strDUI84);
        return new Gyx10a(strDUI84, null, str4, str5, ZTkvew3.egsKh(strDUI84), composeList, NUIvmoc.NOT_VERIFIED, false, z11, str6);
    }
}
