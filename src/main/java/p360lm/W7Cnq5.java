package p360lm;

import Ml.JQAVH;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderItemProduct;
import net.one97.paytm.common.entity.shopping.CJROrderItems;
import net.one97.paytm.common.entity.shopping.CJROrderList;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJRRefund;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.paytm.recharge.common.utils.ItX6BnZf;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import org.json.JSONException;
import org.json.JSONObject;
import p298jm.HicDZW;
import p329km.Bv3FS;
import p329km.LNd998w;
import p329km.Lx1jI;
import p329km.RFQ3AA8;
import p329km.XbU7b;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class W7Cnq5 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static int aXYSYCVY = 500;
    public static final int eLbhX59K = SFMiYa.ERROR_CODE_409;
    public static final int zDWsfFRp = 2;
    public static final HashMap ivfTYNl = new HashMap(1);
    public static final String osx7Pl0E = "username";
    public static final String dUI84 = "upiId";
    public static final String oZ7qYn = "maskedAccountNumber";
    public static final String rjljd6i = "subscribe_info";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                CJRTransactionDetails cJRTransactionDetails = (CJRTransactionDetails) obj2;
                boolean z10 = true;
                Boolean boolValueOf = Boolean.valueOf(StringsKt.equals(cJRTransactionDetails.getPayment_mode(), "Paytm Wallet", true) || StringsKt.equals("BALANCE", cJRTransactionDetails.getPayMethod(), true));
                CJRTransactionDetails cJRTransactionDetails2 = (CJRTransactionDetails) obj;
                if (!StringsKt.equals(cJRTransactionDetails2.getPayment_mode(), "Paytm Wallet", true) && !StringsKt.equals("BALANCE", cJRTransactionDetails2.getPayMethod(), true)) {
                    z10 = false;
                }
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z10));
            }
        }

        /* JADX INFO: renamed from: lm.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public enum EnumC1550MY3jR {
            MY_PAYMENTS;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<EnumC1550MY3jR> getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void yxejkub(MY3jR mY3jR, String str, Context context, CJROrderSummary cJROrderSummary, boolean z10, JQAVH jqavh, Object obj, String str2, LNd998w lNd998w, int i10, Object obj2) {
            String str3;
            LNd998w lNd998wZDWsfFRp;
            if ((i10 & 128) != 0) {
                str3 = str2;
                lNd998wZDWsfFRp = LNd998w.xnFvJEz.zDWsfFRp(context, z10, str3);
            } else {
                str3 = str2;
                lNd998wZDWsfFRp = lNd998w;
            }
            mY3jR.uYRSwDm(str, context, cJROrderSummary, z10, jqavh, obj, str3, lNd998wZDWsfFRp);
        }

        public final int aXYSYCVY() {
            return W7Cnq5.aXYSYCVY;
        }

        public final void bsO5Vo(Activity activity, String categoryId, CJROrderSummary dataModel) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            Intent intentPutExtra = new Intent(activity, (Class<?>) AJRechargeOrderSummaryActivity.class).putExtra("Order_summary", dataModel);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            Bundle extras = activity.getIntent().getExtras();
            if (extras != null) {
                intentPutExtra.putExtras(extras);
            }
            intentPutExtra.addFlags(536870912);
            activity.startActivity(intentPutExtra);
        }

        public final String dUI84() {
            return W7Cnq5.rjljd6i;
        }

        public final long eLbhX59K(CJROrderList orderList) {
            Intrinsics.checkNotNullParameter(orderList, "orderList");
            try {
                String categoryId = orderList.getOrderItems().get(0).getmFulFillmentReq().getCategoryId();
                if (!TextUtils.isEmpty(categoryId)) {
                    Intrinsics.checkNotNull(categoryId);
                    return Long.parseLong(categoryId);
                }
                String category_id = orderList.getOrderItems().get(0).getProduct().getCategory_id();
                Intrinsics.checkNotNullExpressionValue(category_id, "getCategory_id(...)");
                return Long.parseLong(category_id);
            } catch (Exception e10) {
                e10.getMessage();
                CJRRechargeUtilities.INSTANCE.debugLog("Unable to getCategoryId : " + e10.getMessage());
                return -1L;
            }
        }

        public final String eszJ2B0a(String str) {
            return p481pm.AAnYcst.eszJ2B0a.eLbhX59K(str);
        }

        public final int ivfTYNl() {
            return W7Cnq5.zDWsfFRp;
        }

        public final String jAM6dcNA(JSONObject jsonObject, String key) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            Intrinsics.checkNotNullParameter(key, "key");
            String strOptString = "";
            try {
                strOptString = jsonObject.optString(key, "");
                if (TextUtils.isEmpty(strOptString)) {
                    Iterator<String> itKeys = jsonObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                        JSONObject jSONObject = jsonObject.getJSONObject(next);
                        Intrinsics.checkNotNull(jSONObject);
                        strOptString = jAM6dcNA(jSONObject, key);
                    }
                }
            } catch (Exception unused) {
            }
            return strOptString;
        }

        public final String mTWLV(int i10) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("product_id", SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY);
                jSONObject.put("in_status", String.valueOf(i10));
            } catch (JSONException e10) {
                e10.getMessage();
                CJRRechargeUtilities.INSTANCE.debugLog("Unable to create getV2DefaultPostActionsAPIBody");
            }
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final void n84TFkA9(CJRRefund refund) {
            Intrinsics.checkNotNullParameter(refund, "refund");
            ArrayList<CJRTransactionDetails> transactionDetails = refund.getTransactionDetails();
            Intrinsics.checkNotNull(transactionDetails);
            List listSortedWith = CollectionsKt.sortedWith(transactionDetails, new AAnYcst());
            refund.getTransactionDetails().clear();
            refund.getTransactionDetails().addAll(listSortedWith);
        }

        public final String oZ7qYn() {
            return W7Cnq5.dUI84;
        }

        public final String osx7Pl0E() {
            return W7Cnq5.oZ7qYn;
        }

        public final boolean oyaOvpOs(Activity activity, CJROrderSummary dataModel) {
            String vertical;
            Intent intent;
            Bundle extras;
            Intent intent2;
            Bundle extras2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            cJRRechargeUtilities.debugLog("handleOnResponse: activity:" + activity.getLocalClassName() + " order:" + dataModel.getId());
            ItX6BnZf.eszJ2B0a.zPJpxWz(dataModel);
            try {
                CJROrderSummaryProductDetail productDetail = dataModel.getOrderedCartList().get(0).getProductDetail();
                if (productDetail == null || (vertical = productDetail.getVertical()) == null) {
                    vertical = "";
                }
                String str = vertical;
                long verticalId = productDetail != null ? productDetail.getVerticalId() : 0L;
                long id2 = productDetail != null ? productDetail.getId() : 0L;
                long categoryId = productDetail != null ? productDetail.getCategoryId() : 0L;
                Intent intent3 = activity.getIntent();
                if (((intent3 == null || (extras2 = intent3.getExtras()) == null) ? null : extras2.getString("order_id", null)) == null && (intent2 = activity.getIntent()) != null) {
                    intent2.putExtra("order_id", dataModel.getId());
                }
                Intent intent4 = activity.getIntent();
                if (((intent4 == null || (extras = intent4.getExtras()) == null) ? null : extras.getString("From", null)) == null && (intent = activity.getIntent()) != null) {
                    intent.putExtra("From", "Order_history");
                }
                if (!net.one97.paytm.recharge.common.utils.JQAVH.rjljd6i(activity, String.valueOf(categoryId)) && !GTMLoader.eszJ2B0a.rE2D9ww(activity).contains(Long.valueOf(id2))) {
                    CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
                    if (!companion.mK94T(activity, String.valueOf(categoryId), id2)) {
                        if (companion.n84TFkA9(activity, dataModel, id2, verticalId, str)) {
                            return true;
                        }
                        if (StringsKt.equals(SFMiYa.FS_NAME_BUS_TICKETS, str, true)) {
                            Intent intent5 = new Intent();
                            intent5.putExtra("order_id", dataModel.getId());
                            cJRRechargeUtilities.startBCLLSuccessBookingActivity(activity, intent5, false);
                            return true;
                        }
                        if (StringsKt.equals(SFMiYa.FS_NAME_TOURIST_BUS_PASS, str, true)) {
                            cJRRechargeUtilities.openHoHoPaymentSuccessActivity(activity, dataModel.getId());
                            return true;
                        }
                        ItX6BnZf.eszJ2B0a.zPJpxWz(null);
                        return false;
                    }
                }
                try {
                    bsO5Vo(activity, String.valueOf(categoryId), dataModel);
                    return true;
                } catch (Exception e10) {
                    e = e10;
                    p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
                    aAnYcst.dUI84("Unable to load order " + dataModel.getId() + " in recharge vertical -> redirected to legacy");
                    aAnYcst.oZ7qYn(e);
                    ItX6BnZf.eszJ2B0a.zPJpxWz(null);
                    return false;
                }
            } catch (Exception e11) {
                e = e11;
            }
        }

        public final long q1ORKN(CJROrderList cJROrderList) {
            CJROrderItems cJROrderItems;
            if (cJROrderList == null || cJROrderList.getOrderItems() == null || cJROrderList.getOrderItems().size() <= 0 || (cJROrderItems = cJROrderList.getOrderItems().get(0)) == null || cJROrderItems.getProduct() == null) {
                return -1L;
            }
            return cJROrderItems.getProduct().getProductId();
        }

        public final HashMap qLLw0g() {
            return W7Cnq5.ivfTYNl;
        }

        public final String rJCQt16(int i10, long j10, String itemStatus) {
            Intrinsics.checkNotNullParameter(itemStatus, "itemStatus");
            String str = "version_identifier=" + i10 + "&category_id=" + j10 + "&fulfillment_status=" + itemStatus;
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        public final String rjljd6i() {
            return W7Cnq5.osx7Pl0E;
        }

        public final long rtsRj(CJROrderList orderList) {
            Intrinsics.checkNotNullParameter(orderList, "orderList");
            try {
                CJROrderItemProduct product = orderList.getOrderItems().get(0).getProduct();
                String verticalLabel = product.getVerticalLabel();
                long verticalId = product.getVerticalId();
                if (StringsKt.equals("Insurance", verticalLabel, true)) {
                    Iterator<CJROrderItems> it2 = orderList.getOrderItems().iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        CJROrderItems next = it2.next();
                        String verticalLabel2 = next.getProduct().getVerticalLabel();
                        long verticalId2 = next.getProduct().getVerticalId();
                        if (!StringsKt.equals("Insurance", verticalLabel2, true)) {
                            return verticalId2;
                        }
                    }
                }
                return verticalId;
            } catch (Exception e10) {
                e10.getMessage();
                CJRRechargeUtilities.INSTANCE.debugLog("Unable to getVerticalId : " + e10.getMessage());
                return -1L;
            }
        }

        public final SpannableString uTIfLNK0(String postActionMsg, String paymentReferenceNo) {
            int iIndexOf$default;
            Intrinsics.checkNotNullParameter(postActionMsg, "postActionMsg");
            Intrinsics.checkNotNullParameter(paymentReferenceNo, "paymentReferenceNo");
            SpannableString spannableString = new SpannableString(postActionMsg);
            if (!TextUtils.isEmpty(paymentReferenceNo) && StringsKt.contains$default((CharSequence) postActionMsg, (CharSequence) paymentReferenceNo, false, 2, (Object) null) && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) postActionMsg, paymentReferenceNo, 0, false, 6, (Object) null)) != -1) {
                spannableString.setSpan(new StyleSpan(1), iIndexOf$default, paymentReferenceNo.length() + iIndexOf$default, 33);
            }
            return spannableString;
        }

        public final void uYRSwDm(String tag, Context context, CJROrderSummary orderSummary, boolean z10, JQAVH responseListener, Object obj, String screenName, LNd998w lNd998w) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
            Intrinsics.checkNotNullParameter(responseListener, "responseListener");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            if (lNd998w != null) {
                lNd998w.oZ7qYn(tag, "POST", GTMLoader.eszJ2B0a.dhljW(), mTWLV(orderSummary.getOrderStatus()), responseListener, new CJROSActionResponseV2(), obj);
            }
        }

        public final int zPJpxWz() {
            return W7Cnq5.eLbhX59K;
        }

        public MY3jR() {
        }

        public final HicDZW zDWsfFRp(Context context, String categoryId, long j10, long j11) {
            Intrinsics.checkNotNullParameter(context, lkIInf.OzFnWHy);
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
            if (companion.sMxPLer(categoryId)) {
                return companion.rjljd6i(context, j11);
            }
            if (!net.one97.paytm.recharge.common.utils.JQAVH.rjljd6i(context, categoryId)) {
                return new LNd998w(new XbU7b(), new GU39Hcg(context), null, 4, null);
            }
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            if (gTMLoader.k1RnCK1W().contains(Long.valueOf(Long.parseLong(categoryId)))) {
                return new p329km.AAnYcst(new XbU7b(), new GU39Hcg(context));
            }
            if (gTMLoader.asrpyB().contains(Long.valueOf(Long.parseLong(categoryId)))) {
                return new p329km.MY3jR(new XbU7b(), new GU39Hcg(context));
            }
            if (gTMLoader.u4hrVG5i().contains(Long.valueOf(Long.parseLong(categoryId)))) {
                return new p329km.JQAVH(new XbU7b(), new GU39Hcg(context));
            }
            if (gTMLoader.nZaGFW().contains(Long.valueOf(Long.parseLong(categoryId)))) {
                return new LNd998w(new XbU7b(), new GU39Hcg(context), null, 4, null);
            }
            if (gTMLoader.gGesuy64().contains(Long.valueOf(j11))) {
                return new Bv3FS(new XbU7b(), new GU39Hcg(context));
            }
            if (gTMLoader.pIeOLUO0().contains(Long.valueOf(Long.parseLong(categoryId)))) {
                return new RFQ3AA8(new XbU7b(), new GU39Hcg(context));
            }
            if (gTMLoader.oG3PNj().contains(categoryId)) {
                return new Lx1jI(new XbU7b(), new GU39Hcg(context));
            }
            if (gTMLoader.aB0u11().contains(categoryId)) {
                return new LNd998w(new XbU7b(), new GU39Hcg(context), EnumC1550MY3jR.MY_PAYMENTS);
            }
            return new LNd998w(new XbU7b(), new GU39Hcg(context), null, 4, null);
        }
    }
}
