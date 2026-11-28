package net.one97.paytm.deeplink;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.paytmbank.upgradeKyc.activity.KYCNavigationActivity;
import com.paytmbank.upgradeKyc.utils.KycSharedPrefs;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.replacement.CJRReplacementReason;
import net.one97.paytm.common.entity.shopping.CJROrderItemProduct;
import net.one97.paytm.common.entity.shopping.CJROrderItems;
import net.one97.paytm.common.entity.shopping.CJROrderList;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.dynamic.module.insurance.InsuranceInitActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class ZKBAd {
    public static final ZKBAd eszJ2B0a = new ZKBAd();

    public final Bundle aXYSYCVY(CJROrderSummary cJROrderSummary, Integer num) {
        ArrayList<CJROrderedCart> orderedCartList;
        if (num == null) {
            num = 0;
        }
        CJROrderedCart cJROrderedCart = (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null) ? null : orderedCartList.get(num.intValue());
        if (cJROrderedCart != null) {
            cJROrderedCart.setOrderId(cJROrderSummary != null ? cJROrderSummary.getId() : null);
        }
        if (cJROrderedCart == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("intent_extra_cst_order_item", cJROrderedCart);
        CJRReplacementReason cJRReplacementReason = new CJRReplacementReason();
        cJRReplacementReason.setParentIssueId(p497q7.SFMiYa.CST_RECENT_ORDERS);
        bundle.putSerializable("intent_extra_cst_order_reasons", cJRReplacementReason);
        return bundle;
    }

    public final void dUI84(Activity activity, Bundle bundle, String target) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(target, "target");
        if (bundle == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("isFromH5", true);
            bundle2.putString("target", target);
            zPJpxWz(activity, null, bundle2);
        }
        if (bundle != null) {
            bundle.putBoolean("isFromH5", true);
            bundle.putString("target", target);
            eszJ2B0a.zPJpxWz(activity, null, bundle);
        }
    }

    public final String eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String aadhaarNumber = KycSharedPrefs.INSTANCE.getAadhaarNumber(context);
        return aadhaarNumber == null ? "" : aadhaarNumber;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:88:0x0118 A[RETURN] */
    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String urlType = deepLinkData.getUrlType();
        if (urlType == null) {
            return false;
        }
        switch (urlType) {
            case "twowheelerinsh5":
                return true;
            case "fillnbuyreact":
                return true;
            case "healthh5ins":
                return true;
            case "twowheelerins":
                return true;
            case "fourwheelerins":
                return true;
            case "buypayinsurance":
                return true;
            case "fourwheelerinsh5":
                return true;
            case "posreviewbuy":
                return true;
            case "reviewandbuy":
                return true;
            case "cycleins":
                return true;
            case "lifeinsh5":
                return true;
            case "healthins":
                return true;
            case "posreviewbuyh5":
                return true;
            case "myins":
                return true;
            case "lifeins":
                return true;
            case "fillnbuyh5":
                return true;
            case "health1ins":
                return true;
            case "fillandbuyins":
                return true;
            case "fillnbuyins":
                return true;
            case "healthreactins":
                return true;
            case "bundle_buy":
                return true;
            case "myinsh5":
                return true;
            case "groupinsurance":
                return true;
            case "reviewandbuyh5":
                return true;
            case "insautopay":
                return true;
            case "brokinginsurance":
                return true;
            case "insurance_buy":
                return true;
            default:
                return false;
        }
    }

    public final Dialog ivfTYNl(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Dialog dialogYxejkub = p454op.MY3jR.yxejkub(activity);
        Intrinsics.checkNotNullExpressionValue(dialogYxejkub, "getWalletStyleProgressDialog(...)");
        return dialogYxejkub;
    }

    public final void oZ7qYn(Intent intent, CJRRechargePayment rechargePayment) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(rechargePayment, "rechargePayment");
        net.one97.paytm.recharge.common.utils.Qq2TyU2J.osx7Pl0E(rechargePayment, intent);
    }

    public final JmXmcSi osx7Pl0E(Context context, DeepLinkData deepLinkData, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        zPJpxWz(context, deepLinkData, bundle);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final JmXmcSi qLLw0g(Context context, Intent resultIntent) {
        Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
        if (resultIntent.hasExtra("insurance_paytmfirst_h5_flow")) {
            CJROrderItemProduct cJROrderItemProduct = new CJROrderItemProduct();
            cJROrderItemProduct.setmVerticalLabel(resultIntent.getStringExtra(p497q7.SFMiYa.DEEPLINK_CONTACTUS_ISSUE_VERTICAL_LABEL));
            ArrayList<CJROrderItems> arrayList = new ArrayList<>();
            CJROrderItems cJROrderItems = new CJROrderItems();
            cJROrderItems.setProduct(cJROrderItemProduct);
            arrayList.add(cJROrderItems);
            CJROrderList cJROrderList = new CJROrderList();
            cJROrderList.setOrderItems(arrayList);
            resultIntent.putExtra("recharge.os.history.item", cJROrderList);
        } else if (!resultIntent.hasExtra("recharge.os.history.item")) {
            String str = null;
            if (resultIntent.hasExtra(p497q7.SFMiYa.KEY_PRODUCT_NAME)) {
                str = StringsKt.equals$default(resultIntent.getStringExtra(p497q7.SFMiYa.KEY_PRODUCT_NAME), "broking", false, 2, null) ? "insurance-retail" : "Insurance";
            }
            CJROrderItemProduct cJROrderItemProduct2 = new CJROrderItemProduct();
            cJROrderItemProduct2.setmVerticalLabel(str);
            ArrayList<CJROrderItems> arrayList2 = new ArrayList<>();
            CJROrderItems cJROrderItems2 = new CJROrderItems();
            cJROrderItems2.setProduct(cJROrderItemProduct2);
            arrayList2.add(cJROrderItems2);
            CJROrderList cJROrderList2 = new CJROrderList();
            cJROrderList2.setOrderItems(arrayList2);
            resultIntent.putExtra("recharge.os.history.item", cJROrderList2);
        }
        if (context != null) {
            resultIntent.setClass(context, InsuranceInitActivity.class);
            resultIntent.putExtra("EXTRA_POST_PAYMENT_FLAG", true);
            context.startActivity(resultIntent);
            JmXmcSi.AAnYcst aAnYcst = JmXmcSi.AAnYcst.eszJ2B0a;
            if (aAnYcst != null) {
                return aAnYcst;
            }
        }
        return new JmXmcSi.MY3jR("InsuranceH5: context is null");
    }

    public final void rjljd6i(Context context, CJROrderSummary response, DuA2vx progressBarHandler, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(progressBarHandler, "progressBarHandler");
        Bundle bundleAXYSYCVY = aXYSYCVY(response, num);
        if (bundleAXYSYCVY != null) {
            progressBarHandler.show();
            AAnYcst.q1ORKN(context, bundleAXYSYCVY, progressBarHandler);
        }
    }

    public final Intent zDWsfFRp(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent(context, (Class<?>) KYCNavigationActivity.class);
    }

    public final void zPJpxWz(Context context, DeepLinkData deepLinkData, Bundle bundle) {
        Intent intent = new Intent();
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.setClass(context, InsuranceInitActivity.class);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("EXTRA_DEEP_LINK_BUNDLE", bundle);
        context.startActivity(intent);
    }
}
