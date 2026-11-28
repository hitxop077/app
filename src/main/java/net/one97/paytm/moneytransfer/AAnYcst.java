package net.one97.paytm.moneytransfer;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.PDDeeplinkHandler;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.moneytransfer.eas.view.activity.MTEnterAmountActivity;
import net.one97.paytm.moneytransfer.toself.view.ToSelfActivity;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static MPCChatSourceTracker aXYSYCVY = new MPCChatSourceTracker("deeplink", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.emptyMap(), null, 8, null);
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY(Context context, DeepLinkData deepLinkData, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (zDWsfFRp(context, deepLinkData)) {
            return;
        }
        Intent intentAXYSYCVY = MTEnterAmountActivity.Companion.aXYSYCVY(MTEnterAmountActivity.INSTANCE, context, null, net.one97.paytm.upi.transaction.common.models.GU39Hcg.RFQ3AA8.INSTANCE, aXYSYCVY, null, 16, null);
        intentAXYSYCVY.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intentAXYSYCVY.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        intentAXYSYCVY.setFlags(536870912);
        intentAXYSYCVY.addFlags(268435456);
        context.startActivity(intentAXYSYCVY);
    }

    public final IntentPaymentModelClass dUI84(DeepLinkData deepLinkData, boolean z10) {
        Uri mDeepLinkUri;
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (deepLinkData.getIsInternal() || !z10 || (mDeepLinkUri = deepLinkData.getMDeepLinkUri()) == null) {
            return null;
        }
        IntentPaymentModelClass intentPaymentModelClass = new IntentPaymentModelClass();
        boolean z11 = false;
        intentPaymentModelClass.wzitIAJ8(false);
        IntentPaymentModelClass.pGHyP(intentPaymentModelClass, deepLinkData.getMBundle(), null, 2, null);
        IntentPaymentModelClass intentPaymentModelClassCNOKsX = intentPaymentModelClass.cNOKsX(mDeepLinkUri);
        String queryParameter = mDeepLinkUri.getQueryParameter("account");
        String queryParameter2 = mDeepLinkUri.getQueryParameter("ifsc");
        InstrumentData instrumentData = intentPaymentModelClassCNOKsX.getInstrumentData();
        if (instrumentData != null) {
            instrumentData.c1pvtY(queryParameter);
            instrumentData.nyeBEo(queryParameter2);
            instrumentData.mK94T(mDeepLinkUri.getQueryParameter("bank_name"));
        }
        InstrumentData instrumentData2 = intentPaymentModelClassCNOKsX.getInstrumentData();
        String receiverVPA = instrumentData2 != null ? instrumentData2.getReceiverVPA() : null;
        boolean z12 = receiverVPA == null || StringsKt.isBlank(receiverVPA);
        if (queryParameter != null && !StringsKt.isBlank(queryParameter) && queryParameter2 != null && !StringsKt.isBlank(queryParameter2)) {
            z11 = true;
        }
        if (!z12 || z11) {
            return intentPaymentModelClassCNOKsX;
        }
        return null;
    }

    public final net.one97.paytm.deeplink.JmXmcSi eLbhX59K(Context context, DeepLinkData deepLinkData) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri != null && (queryParameter = mDeepLinkUri.getQueryParameter("source")) != null) {
            aXYSYCVY = new MPCChatSourceTracker(queryParameter, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.emptyMap(), null, 8, null);
        }
        if (StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer", true)) {
            Ee.AAnYcst.eszJ2B0a.rjljd6i();
            aXYSYCVY(context, deepLinkData, true);
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_to_contact", true)) {
            Ee.AAnYcst.eszJ2B0a.rjljd6i();
            aXYSYCVY(context, deepLinkData, true);
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (p078cf.GU39Hcg.eszJ2B0a.jAM6dcNA(deepLinkData.getMDeepLinkUrl(), deepLinkData)) {
            Ee.AAnYcst.eszJ2B0a.rjljd6i();
            aXYSYCVY(context, deepLinkData, true);
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_bankaccount", true)) {
            PDDeeplinkHandler.eszJ2B0a.rtsRj(context, deepLinkData);
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_enter_bankaccount", true)) {
            aXYSYCVY(context, deepLinkData, false);
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_self", true)) {
            ivfTYNl(context, deepLinkData);
            return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (!StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_check_balance", true)) {
            return new net.one97.paytm.deeplink.JmXmcSi.MY3jR("MT was not able to handle deeplink");
        }
        aXYSYCVY(context, deepLinkData, false);
        return net.one97.paytm.deeplink.JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals(deepLinkData.getUrlType(), "cash_wallet", true) && StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_enter_bankaccount", true)) {
            return false;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "cash_wallet", false, 2, null) && StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer", true)) {
            return true;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "cash_wallet", false, 2, null) && StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_to_contact", true)) {
            return true;
        }
        if ((StringsKt.equals$default(deepLinkData.getUrlType(), "cash_wallet", false, 2, null) && StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_bankaccount", true)) || p078cf.GU39Hcg.eszJ2B0a.jAM6dcNA(deepLinkData.getMDeepLinkUrl(), deepLinkData)) {
            return true;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "cash_wallet", false, 2, null) && StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_self", true)) {
            return true;
        }
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "cash_wallet", false, 2, null) && StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_check_balance", true)) {
            return true;
        }
        return StringsKt.equals$default(deepLinkData.getUrlType(), "cash_wallet", false, 2, null) && StringsKt.equals(deepLinkData.getMFeatureType(), "money_transfer_invite", true);
    }

    public final void ivfTYNl(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intent intent = new Intent(context, (Class<?>) ToSelfActivity.class);
        deepLinkData.setMFeatureType("money_transfer_self");
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        context.startActivity(intent);
    }

    public final boolean osx7Pl0E() {
        return GTMLoader.pGHyP().mK94T("mt_cash_wallet_intent_initiation_mode_enabled_tpap", false);
    }

    public final boolean zDWsfFRp(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        IntentPaymentModelClass intentPaymentModelClassDUI84 = dUI84(deepLinkData, osx7Pl0E());
        if (intentPaymentModelClassDUI84 == null) {
            return false;
        }
        Intent intentEszJ2B0a = net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a.eszJ2B0a(context, net.one97.paytm.upi.transaction.common.models.GU39Hcg.N1vNRFSd.INSTANCE, aXYSYCVY, intentPaymentModelClassDUI84);
        intentEszJ2B0a.setFlags(536870912);
        intentEszJ2B0a.addFlags(268435456);
        context.startActivity(intentEszJ2B0a);
        return true;
    }
}
