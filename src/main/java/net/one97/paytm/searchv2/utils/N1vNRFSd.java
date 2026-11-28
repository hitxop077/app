package net.one97.paytm.searchv2.utils;

import Oa.zP.COsHXoE;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.FileUtils;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final View eLbhX59K(Context context) {
        if (context == null) {
            return null;
        }
        String strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "search_money_transfer_widget_json");
        if (strOZ7qYn != null && strOZ7qYn.length() != 0) {
            try {
                View view = (View) SFGsonUtils.getPojoFromJsonWithoutCoroutine$default(SFGsonUtils.INSTANCE, strOZ7qYn, View.class, false, 4, null);
                if (view != null) {
                    return view;
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        try {
            return (View) FileUtils.readFromAsset(context, "search_money_transfer_widget.json", View.class);
        } catch (Exception e11) {
            e11.getMessage();
            return null;
        }
    }

    public final HomeResponse eszJ2B0a(Context context, String url, SFContainer sFContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        HomeResponse homeResponseBsO5Vo = new net.one97.paytm.homepage.utils.Lx1jI(0, url, "").bsO5Vo(url, context, true, sFContainer);
        if (homeResponseBsO5Vo != null) {
            net.one97.paytm.homepage.utils.Lx1jI.MY3jR.osx7Pl0E(net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl, " volley cache", false, 2, null);
            return homeResponseBsO5Vo;
        }
        net.one97.paytm.homepage.utils.Lx1jI.MY3jR.osx7Pl0E(net.one97.paytm.homepage.utils.Lx1jI.ivfTYNl, " no cache", false, 2, null);
        return null;
    }

    public final String zDWsfFRp(Context context) {
        String strOZ7qYn = context != null ? p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "search_widget_url") : "";
        return (strOZ7qYn == null || strOZ7qYn.length() == 0) ? "https://storefront.paytm.com/v2/h/search-screen" : strOZ7qYn;
    }

    public final String aXYSYCVY(Context context) {
        String strOZ7qYn;
        String str = COsHXoE.GNcEHgjCsU;
        if (context != null) {
            String strOZ7qYn2 = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "no_search_result_url");
            strOZ7qYn = (strOZ7qYn2 == null || strOZ7qYn2.length() == 0) ? str : p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(context, "no_search_result_url");
        } else {
            strOZ7qYn = "";
        }
        return (strOZ7qYn == null || strOZ7qYn.length() == 0) ? str : strOZ7qYn;
    }
}
