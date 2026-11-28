package Xk;

import android.content.Context;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.model.PostPaymentAnalyticsDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.view.activity.MandatePostPaymentActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static boolean aXYSYCVY;
    public static boolean eLbhX59K;
    public static TransactionStatus ivfTYNl;
    public static boolean zDWsfFRp;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static Function1 osx7Pl0E = new Function1() { // from class: Xk.AAnYcst
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RFQ3AA8.eLbhX59K((String) obj);
        }
    };
    public static final int dUI84 = 8;

    public static /* synthetic */ boolean dUI84(RFQ3AA8 rfq3aa8, Context context, String str, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst, Map map, Map map2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            map = MapsKt.emptyMap();
        }
        Map map3 = map;
        if ((i10 & 32) != 0) {
            map2 = MapsKt.emptyMap();
        }
        return rfq3aa8.osx7Pl0E(context, str, postPaymentTransactionUIDataModel, aAnYcst, map3, map2);
    }

    public static final AnalyticsEventBuilder eLbhX59K(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return new AnalyticsEventBuilder(it2);
    }

    public final String aXYSYCVY(long j10) {
        return j10 <= 0 ? "0" : String.valueOf(RangesKt.coerceAtLeast((System.currentTimeMillis() - j10) / 1000, 0L));
    }

    public final void ivfTYNl() {
        aXYSYCVY = false;
        eLbhX59K = false;
        zDWsfFRp = false;
        ivfTYNl = null;
    }

    public final void oZ7qYn(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) != TransactionStatus.PROCESSING) {
            return;
        }
        dUI84(this, context, "back_from_processing_screen", postPaymentTransactionUIDataModel, aAnYcst, MapsKt.mapOf(TuplesKt.to(6, aXYSYCVY(j10))), null, 32, null);
    }

    public final boolean osx7Pl0E(Context context, String eventAction, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst, Map extraLabels, Map extraEvents) {
        String eventCategory;
        PostPaymentAnalyticsDataModel analyticsDataModel;
        String mandateType;
        PostPaymentMandateInfoDataModel mandateInfo;
        String errorCode;
        String mandateSubType;
        PostPaymentMandateInfoDataModel mandateInfo2;
        String amountInInr;
        String pspName;
        TransactionStatus txnStatus;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(extraLabels, "extraLabels");
        Intrinsics.checkNotNullParameter(extraEvents, "extraEvents");
        if (!zDWsfFRp(context, postPaymentTransactionUIDataModel, aAnYcst)) {
            return false;
        }
        AnalyticsEventBuilder analyticsEventBuilderVerticalId = ((AnalyticsEventBuilder) osx7Pl0E.invoke("Mandate PPS pulse " + eventAction)).action(eventAction).screenName("mt_mandate_processing_screen").verticalId(PostPaymentConstants.INSTANCE.getVerticalName(postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getSource() : null));
        if (aAnYcst == null || (eventCategory = aAnYcst.zDWsfFRp()) == null) {
            eventCategory = (postPaymentTransactionUIDataModel == null || (analyticsDataModel = postPaymentTransactionUIDataModel.getAnalyticsDataModel()) == null) ? null : analyticsDataModel.getEventCategory();
        }
        if (eventCategory != null) {
            if (StringsKt.isBlank(eventCategory)) {
                eventCategory = null;
            }
            if (eventCategory != null) {
                analyticsEventBuilderVerticalId.category(eventCategory);
            }
        }
        String strRjljd6i = aAnYcst != null ? aAnYcst.rjljd6i() : null;
        if (strRjljd6i != null) {
            if (StringsKt.isBlank(strRjljd6i)) {
                strRjljd6i = null;
            }
            if (strRjljd6i != null) {
                analyticsEventBuilderVerticalId.label(1, strRjljd6i);
            }
        }
        if (aAnYcst == null || (mandateType = aAnYcst.osx7Pl0E()) == null) {
            mandateType = (postPaymentTransactionUIDataModel == null || (mandateInfo = postPaymentTransactionUIDataModel.getMandateInfo()) == null) ? null : mandateInfo.getMandateType();
        }
        if (mandateType != null) {
            if (StringsKt.isBlank(mandateType)) {
                mandateType = null;
            }
            if (mandateType != null) {
                analyticsEventBuilderVerticalId.label(2, mandateType);
            }
        }
        String strName = (postPaymentTransactionUIDataModel == null || (txnStatus = postPaymentTransactionUIDataModel.getTxnStatus()) == null) ? null : txnStatus.name();
        if (strName != null) {
            if (StringsKt.isBlank(strName)) {
                strName = null;
            }
            if (strName != null) {
                analyticsEventBuilderVerticalId.label(3, strName);
            }
        }
        if (aAnYcst == null || (errorCode = aAnYcst.eLbhX59K()) == null) {
            errorCode = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getErrorCode() : null;
        }
        if (errorCode != null) {
            if (StringsKt.isBlank(errorCode)) {
                errorCode = null;
            }
            if (errorCode != null) {
                analyticsEventBuilderVerticalId.label(4, errorCode);
            }
        }
        if (aAnYcst == null || (mandateSubType = aAnYcst.ivfTYNl()) == null) {
            mandateSubType = (postPaymentTransactionUIDataModel == null || (mandateInfo2 = postPaymentTransactionUIDataModel.getMandateInfo()) == null) ? null : mandateInfo2.getMandateSubType();
        }
        if (mandateSubType != null) {
            if (StringsKt.isBlank(mandateSubType)) {
                mandateSubType = null;
            }
            if (mandateSubType != null) {
                analyticsEventBuilderVerticalId.label(5, mandateSubType);
            }
        }
        String txnId = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnId() : null;
        if (txnId != null) {
            if (StringsKt.isBlank(txnId)) {
                txnId = null;
            }
            if (txnId != null) {
                analyticsEventBuilderVerticalId.label(9, txnId);
            }
        }
        for (Map.Entry entry : extraLabels.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            String str = (String) entry.getValue();
            if (str != null) {
                analyticsEventBuilderVerticalId.label(iIntValue, str);
            }
        }
        String strDUI84 = aAnYcst != null ? aAnYcst.dUI84() : null;
        if (strDUI84 != null) {
            if (StringsKt.isBlank(strDUI84)) {
                strDUI84 = null;
            }
            if (strDUI84 != null) {
                analyticsEventBuilderVerticalId.addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_1, strDUI84);
            }
        }
        if (aAnYcst == null || (amountInInr = aAnYcst.aXYSYCVY()) == null) {
            amountInInr = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getAmountInInr() : null;
        }
        if (amountInInr != null) {
            if (StringsKt.isBlank(amountInInr)) {
                amountInInr = null;
            }
            if (amountInInr != null) {
                analyticsEventBuilderVerticalId.addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_2, amountInInr);
            }
        }
        if (aAnYcst == null || (pspName = aAnYcst.oZ7qYn()) == null) {
            pspName = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getPspName() : null;
        }
        if (pspName != null) {
            String str2 = StringsKt.isBlank(pspName) ? null : pspName;
            if (str2 != null) {
                analyticsEventBuilderVerticalId.addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_3, str2);
            }
        }
        for (Map.Entry entry2 : extraEvents.entrySet()) {
            String str3 = (String) entry2.getKey();
            String str4 = (String) entry2.getValue();
            if (str4 != null) {
                analyticsEventBuilderVerticalId.addEvent(str3, str4);
            }
        }
        analyticsEventBuilderVerticalId.send(context);
        return true;
    }

    public final void q1ORKN(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!eLbhX59K && dUI84(this, context, "animation_displayed_with_timer", postPaymentTransactionUIDataModel, aAnYcst, null, null, 48, null)) {
            eLbhX59K = true;
        }
    }

    public final void qLLw0g(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (zDWsfFRp) {
            return;
        }
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.SUCCESS && dUI84(this, context, "green_success_screen", postPaymentTransactionUIDataModel, aAnYcst, null, MapsKt.mapOf(TuplesKt.to(SDKConstants.EVENT_KEY_EVENT_VALUE_4, aXYSYCVY(j10))), 16, null)) {
            zDWsfFRp = true;
        }
    }

    public final void rjljd6i(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst) {
        TransactionStatus txnStatus;
        Intrinsics.checkNotNullParameter(context, "context");
        if (postPaymentTransactionUIDataModel == null || (txnStatus = postPaymentTransactionUIDataModel.getTxnStatus()) == null || ivfTYNl == txnStatus || !dUI84(this, context, "PPS_displayed", postPaymentTransactionUIDataModel, aAnYcst, null, null, 48, null)) {
            return;
        }
        ivfTYNl = txnStatus;
    }

    public final boolean zDWsfFRp(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst) {
        if (context instanceof MandatePostPaymentActivity) {
            return true;
        }
        return ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getMandateProcessingConfig() : null) == null && aAnYcst == null) ? false : true;
    }

    public final void zPJpxWz(Context context, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, net.one97.paytm.postpaymentsdk.mandate.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!aXYSYCVY && dUI84(this, context, "processing_animation_open", postPaymentTransactionUIDataModel, aAnYcst, null, null, 48, null)) {
            aXYSYCVY = true;
        }
    }
}
