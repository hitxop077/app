package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.app.Activity;
import java.util.ArrayList;
import net.one97.paytm.common.entity.replacement.CJRReplacementReason;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.helper.IJRCSTProgressBarHandler;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class WeexPostOrderUtils {
    private static IJRCSTProgressBarHandler getCSTProgressHandler(final Activity activity) {
        return new IJRCSTProgressBarHandler() { // from class: net.one97.paytm.dynamic.module.mall.communicator.util.WeexPostOrderUtils.1
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.IJRCSTProgressBarHandler
            public void hide() {
                CJRAppUtility.removeProgressDialog();
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.IJRCSTProgressBarHandler
            public void show() {
                CJRAppUtility.showProgressDialog(activity, "Please wait...");
            }
        };
    }

    private static CJROrderedCart getOrderedCart(ArrayList<CJROrderedCart> arrayList, int i10) {
        if (isArrayListValid(arrayList, i10)) {
            return arrayList.get(i10);
        }
        return null;
    }

    private static boolean isArrayListValid(ArrayList arrayList, int i10) {
        return arrayList != null && arrayList.size() > i10;
    }

    public static void openContactUs(CJROrderSummary cJROrderSummary, int i10, Activity activity, IJRCSTProgressBarHandler iJRCSTProgressBarHandler) {
        String json;
        if (cJROrderSummary != null) {
            CJROrderedCart orderedCart = getOrderedCart(cJROrderSummary.getOrderedCartList(), i10);
            if (orderedCart != null) {
                orderedCart.setOrderId(cJROrderSummary.getId());
            }
            json = JsonSerializer.toJson(orderedCart);
        } else {
            json = "";
        }
        if (iJRCSTProgressBarHandler == null) {
            iJRCSTProgressBarHandler = getCSTProgressHandler(activity);
        }
        CJRReplacementReason cJRReplacementReason = new CJRReplacementReason();
        cJRReplacementReason.setParentIssueId(SFMiYa.CST_RECENT_ORDERS);
        JarvisHelper.openContactUs(activity, json, JsonSerializer.toJson(cJRReplacementReason), iJRCSTProgressBarHandler);
    }
}
