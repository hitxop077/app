package net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.stepone;

import Je.GU39Hcg;
import Je.JQAVH;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ku.XbU7b;
import net.one97.paytm.moneytransfer.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final JQAVH eszJ2B0a;

    public MY3jR(JQAVH resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.eszJ2B0a = resourceProvider;
    }

    public final List eszJ2B0a(String str, String str2, String str3) {
        if (str != null) {
            if ((!StringsKt.isBlank(str) ? str : null) != null) {
                String strEszJ2B0a = this.eszJ2B0a.eszJ2B0a(XR9Xco.amount, new Object[0]);
                JQAVH jqavh = this.eszJ2B0a;
                int i10 = XR9Xco.rupees_with_amount;
                List listListOf = CollectionsKt.listOf((Object[]) new p291jf.MY3jR[]{new p291jf.MY3jR(strEszJ2B0a, jqavh.eszJ2B0a(i10, str2)), new p291jf.MY3jR(this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_payment_gateway_fee, new Object[0]), XbU7b.ANY_NON_NULL_MARKER + this.eszJ2B0a.eszJ2B0a(i10, GU39Hcg.uTIfLNK0(str)))});
                if (listListOf != null) {
                    return listListOf;
                }
            }
        }
        return null;
    }
}
