package net.one97.paytm.moneytransfer.intent;

import Hj.AXWzg4r;
import Jf.O5Z56VT6;
import Jf.UjGBKKw;
import Qj.ZQB7k;
import Vn.GlDZha1l;
import Vn.ZbNvtLI;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.android.volley.NetworkResponse;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.postpayment.model.CheckStatusRequestModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.pluginupi.common.model.transaction.GMtmhHQ;
import net.one97.paytm.pluginupi.common.model.transaction.RNKsLmd;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.transaction.common.models.InstrumentMetaDetails;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import p289jd.PassbookEventFluxBankModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public InterfaceC1672MY3jR aXYSYCVY;
    public final O5Z56VT6 dUI84;
    public net.one97.paytm.pluginupi.common.model.AAnYcst eLbhX59K;
    public Bundle eszJ2B0a;
    public int ivfTYNl;
    public boolean oZ7qYn;
    public final Jf.AAnYcst osx7Pl0E;
    public boolean rjljd6i;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ Ref.ObjectRef eLbhX59K;

        public AAnYcst(Context context, Ref.ObjectRef objectRef) {
            this.aXYSYCVY = context;
            this.eLbhX59K = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa response) throws wndzh.MY3jR {
            InstrumentData instrumentData;
            PaymentInstrumentItem selectedSenderInstrument;
            Intrinsics.checkNotNullParameter(response, "response");
            MY3jR.this.eLbhX59K = (net.one97.paytm.pluginupi.common.model.AAnYcst) response;
            MY3jR mY3jR = MY3jR.this;
            MY3jR.bsO5Vo(mY3jR, mY3jR.eLbhX59K, this.aXYSYCVY, false, 4, null);
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = MY3jR.this.eLbhX59K;
            if (Intrinsics.areEqual(aAnYcst != null ? aAnYcst.getResponse() : null, "92")) {
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst2 = MY3jR.this.eLbhX59K;
            if (Intrinsics.areEqual(aAnYcst2 != null ? aAnYcst2.getResponse() : null, "91")) {
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst3 = MY3jR.this.eLbhX59K;
            if (Intrinsics.areEqual(aAnYcst3 != null ? aAnYcst3.getResponse() : null, "RB")) {
                return;
            }
            MY3jR mY3jR2 = MY3jR.this;
            Context context = this.aXYSYCVY;
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst4 = mY3jR2.eLbhX59K;
            mY3jR2.aNB31q(context, aAnYcst4 != null ? aAnYcst4.getResponse() : null, this.aXYSYCVY.getString(XR9Xco.mt_pps_offline_generic_message_failure), p289jd.Bv3FS.FAILURE, (PaymentBaseClass) this.eLbhX59K.element, If.MY3jR.COMMON_PAY);
            PaymentBaseClass paymentBaseClass = (PaymentBaseClass) this.eLbhX59K.element;
            String str = Intrinsics.areEqual((paymentBaseClass == null || (instrumentData = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getPaymentMode(), AXWzg4r.osx7Pl0E) ? "UPI_CC" : "UPI";
            InterfaceC1672MY3jR interfaceC1672MY3jRRJCQt16 = MY3jR.this.rJCQt16();
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst5 = MY3jR.this.eLbhX59K;
            interfaceC1672MY3jRRJCQt16.e6rmnLZn(true, "200", true, aAnYcst5 != null ? aAnYcst5.getResponse() : null, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) throws wndzh.MY3jR {
            InstrumentData instrumentData;
            PaymentInstrumentItem selectedSenderInstrument;
            Intrinsics.checkNotNullParameter(error, "error");
            PaymentBaseClass paymentBaseClass = (PaymentBaseClass) this.eLbhX59K.element;
            MY3jR.this.nyeBEo(this.aXYSYCVY, error, (PaymentBaseClass) this.eLbhX59K.element, If.MY3jR.COMMON_PAY, Intrinsics.areEqual((paymentBaseClass == null || (instrumentData = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getPaymentMode(), AXWzg4r.osx7Pl0E) ? "UPI_CC" : "UPI");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements He.MY3jR {
        public final /* synthetic */ He.LNd998w aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;

        public LNd998w(He.LNd998w lNd998w, Context context) {
            this.aXYSYCVY = lNd998w;
            this.eLbhX59K = context;
        }

        @Override // He.MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa response) throws wndzh.MY3jR {
            Intrinsics.checkNotNullParameter(response, "response");
            if (!(response instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                MY3jR.ceTXybVl(MY3jR.this, null, this.eLbhX59K, null, false, 8, null);
                return;
            }
            MY3jR.this.ivfTYNl = this.aXYSYCVY.jAM6dcNA();
            MY3jR.this.yxejkub(this.eLbhX59K, (net.one97.paytm.pluginupi.common.model.AAnYcst) response);
        }

        @Override // He.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) throws wndzh.MY3jR {
            Intrinsics.checkNotNullParameter(error, "error");
            if (!StringsKt.equals("UPI_POLLING_ERROR", error.getmErrorCode(), true)) {
                if (Jf.VI3TfJlk.ivfTYNl()) {
                    MY3jR.this.osx7Pl0E.wtGiK9b(error.getmErrorCode());
                }
                MY3jR.ceTXybVl(MY3jR.this, null, this.eLbhX59K, error, false, 8, null);
            } else {
                String str = Jf.VI3TfJlk.ivfTYNl() ? "sse_on" : "sse_off";
                ZbNvtLI zbNvtLI = ZbNvtLI.eszJ2B0a;
                new AnalyticsEventBuilder(zbNvtLI.jzFdqDgw()).action(zbNvtLI.jzFdqDgw()).category(MY3jR.this.myMyVU()).screenName(GlDZha1l.eszJ2B0a.gOqrBax()).verticalId("TPAP_UPI").label(1, String.valueOf(MY3jR.this.ivfTYNl)).label(2, str).logMoneyTransferEvent(this.eLbhX59K);
                if (Jf.VI3TfJlk.ivfTYNl()) {
                    MY3jR.this.osx7Pl0E.jdF33N();
                }
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.intent.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1672MY3jR {
        void e6rmnLZn(boolean z10, String str, boolean z11, String str2, String str3);

        void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd);

        void fxjjp3L();

        void iQJlO(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst);

        void mO2eijT(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst);

        void pVONR3(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst);

        void uGNMI(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ Ref.ObjectRef eLbhX59K;

        public RFQ3AA8(Context context, Ref.ObjectRef objectRef) {
            this.aXYSYCVY = context;
            this.eLbhX59K = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa response) throws wndzh.MY3jR {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                MY3jR.this.eLbhX59K = (net.one97.paytm.pluginupi.common.model.AAnYcst) response;
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = MY3jR.this.eLbhX59K;
                if (aAnYcst != null) {
                    aAnYcst.setUpiLite(true);
                }
                MY3jR mY3jR = MY3jR.this;
                MY3jR.bsO5Vo(mY3jR, mY3jR.eLbhX59K, this.aXYSYCVY, false, 4, null);
            } else {
                MY3jR.this.eLbhX59K = new net.one97.paytm.pluginupi.common.model.AAnYcst();
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst2 = MY3jR.this.eLbhX59K;
                if (aAnYcst2 != null) {
                    aAnYcst2.setUpiLite(true);
                }
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst3 = MY3jR.this.eLbhX59K;
                if (aAnYcst3 != null) {
                    aAnYcst3.setSuccess(false);
                }
                MY3jR mY3jR2 = MY3jR.this;
                MY3jR.bsO5Vo(mY3jR2, mY3jR2.eLbhX59K, this.aXYSYCVY, false, 4, null);
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst4 = MY3jR.this.eLbhX59K;
            if (Intrinsics.areEqual(aAnYcst4 != null ? aAnYcst4.getResponse() : null, "92")) {
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst5 = MY3jR.this.eLbhX59K;
            if (Intrinsics.areEqual(aAnYcst5 != null ? aAnYcst5.getResponse() : null, "91")) {
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst6 = MY3jR.this.eLbhX59K;
            if (Intrinsics.areEqual(aAnYcst6 != null ? aAnYcst6.getResponse() : null, "RB")) {
                return;
            }
            MY3jR mY3jR3 = MY3jR.this;
            Context context = this.aXYSYCVY;
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst7 = mY3jR3.eLbhX59K;
            String response2 = aAnYcst7 != null ? aAnYcst7.getResponse() : null;
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst8 = MY3jR.this.eLbhX59K;
            mY3jR3.aNB31q(context, response2, aAnYcst8 != null ? aAnYcst8.getMessage() : null, p289jd.Bv3FS.FAILURE, (PaymentBaseClass) this.eLbhX59K.element, If.MY3jR.COMMON_PAY);
            InterfaceC1672MY3jR interfaceC1672MY3jRRJCQt16 = MY3jR.this.rJCQt16();
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst9 = MY3jR.this.eLbhX59K;
            interfaceC1672MY3jRRJCQt16.e6rmnLZn(true, "200", true, aAnYcst9 != null ? aAnYcst9.getResponse() : null, "UPI_LITE");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) throws wndzh.MY3jR {
            Intrinsics.checkNotNullParameter(error, "error");
            MY3jR.this.nyeBEo(this.aXYSYCVY, error, (PaymentBaseClass) this.eLbhX59K.element, If.MY3jR.APP_PAY, "UPI_LITE");
        }
    }

    public MY3jR(Bundle bundle, InterfaceC1672MY3jR commonPayCallback, Jf.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(commonPayCallback, "commonPayCallback");
        this.eszJ2B0a = bundle;
        this.aXYSYCVY = commonPayCallback;
        this.zDWsfFRp = MY3jR.class.getSimpleName();
        aAnYcst = aAnYcst == null ? Jf.VI3TfJlk.dUI84() : aAnYcst;
        this.osx7Pl0E = aAnYcst;
        this.dUI84 = new O5Z56VT6(aAnYcst, null, 2, null);
    }

    public static /* synthetic */ void bsO5Vo(MY3jR mY3jR, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, Context context, boolean z10, int i10, Object obj) throws wndzh.MY3jR {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        mY3jR.n84TFkA9(aAnYcst, context, z10);
    }

    public static /* synthetic */ void ceTXybVl(MY3jR mY3jR, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, Context context, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, int i10, Object obj) throws wndzh.MY3jR {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        mY3jR.egsKh(aAnYcst, context, n1vNRFSd, z10);
    }

    public final void aNB31q(Context context, String str, String str2, p289jd.Bv3FS bv3FS, PaymentBaseClass paymentBaseClass, If.MY3jR mY3jR) throws wndzh.MY3jR {
        Hf.RFQ3AA8 rfq3aa8JAM6dcNA = jAM6dcNA(context, paymentBaseClass);
        if (rfq3aa8JAM6dcNA != null) {
            If.XbU7b.eszJ2B0a.rJCQt16(context, str, str2, bv3FS, rfq3aa8JAM6dcNA, System.currentTimeMillis(), mY3jR);
        }
    }

    public final boolean c1pvtY(PaymentBaseClass paymentBaseClass) {
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument;
        return StringsKt.equals((paymentBaseClass == null || (instrumentData = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE, true);
    }

    public final String d3penA(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        CWlPQz9u.MY3jR details;
        Object mobileAppData = aAnYcst != null ? aAnYcst.getMobileAppData() : null;
        CWlPQz9u cWlPQz9u = mobileAppData instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData : null;
        if (cWlPQz9u == null || (details = cWlPQz9u.getDetails()) == null) {
            return null;
        }
        return details.getStatus();
    }

    public final boolean eImdmIyv(String str, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        if (StringsKt.equals(str, "SUCCESS", true)) {
            return true;
        }
        return (str == null || StringsKt.isBlank(str)) && aAnYcst.isSuccess() && !mK94T(aAnYcst.getResponse());
    }

    public final void eTQUrp(Context context, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        String strSgXstV = sgXstV(aAnYcst);
        if (eImdmIyv(strSgXstV, aAnYcst)) {
            if (this.rjljd6i) {
                Jf.Gyx10a.aXYSYCVY(this.eszJ2B0a.getString("extra_key_deeplink_txn_id"), "Intent success UI already shown — ignoring duplicate SUCCESS (summary/full/check_status).");
                jdF33N();
                return;
            } else {
                this.rjljd6i = true;
                jdF33N();
                this.aXYSYCVY.mO2eijT(aAnYcst);
                return;
            }
        }
        if (StringsKt.equals(strSgXstV, "FAILURE", true) || !(aAnYcst.isSuccess() || mK94T(aAnYcst.getResponse()))) {
            if (this.rjljd6i) {
                return;
            }
            jdF33N();
            this.aXYSYCVY.pVONR3(aAnYcst);
            return;
        }
        if (StringsKt.equals(strSgXstV, "PENDING", true) || StringsKt.equals(strSgXstV, "DEEMED", true) || mK94T(aAnYcst.getResponse())) {
            if (this.rjljd6i) {
                return;
            }
            this.aXYSYCVY.iQJlO(aAnYcst);
            return;
        }
        if (aAnYcst.isSuccess()) {
            if (this.rjljd6i) {
                jdF33N();
                return;
            }
            this.rjljd6i = true;
            jdF33N();
            this.aXYSYCVY.mO2eijT(aAnYcst);
            return;
        }
        ZbNvtLI zbNvtLI = ZbNvtLI.eszJ2B0a;
        AnalyticsEventBuilder analyticsEventBuilderVerticalId = new AnalyticsEventBuilder(zbNvtLI.qkdRjZYW()).action(zbNvtLI.qkdRjZYW()).category(myMyVU()).screenName(GlDZha1l.eszJ2B0a.gOqrBax()).verticalId("TPAP_UPI");
        String response = aAnYcst.getResponse();
        if (response == null) {
            response = "";
        }
        AnalyticsEventBuilder analyticsEventBuilderLabel = analyticsEventBuilderVerticalId.label(1, response);
        if (strSgXstV == null) {
            strSgXstV = "";
        }
        analyticsEventBuilderLabel.label(2, strSgXstV).logMoneyTransferEvent(context);
        if (this.rjljd6i) {
            return;
        }
        jdF33N();
        this.aXYSYCVY.pVONR3(aAnYcst);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    public final void egsKh(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, Context context, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10) throws wndzh.MY3jR {
        String response;
        PaymentBaseClass paymentBaseClass;
        String message;
        Object next;
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst2 = this.eLbhX59K;
        if (aAnYcst2 == null || aAnYcst2 == null) {
            return;
        }
        if (aAnYcst == null) {
            if ((n1vNRFSd != null ? n1vNRFSd.networkResponse : null) != null) {
                response = String.valueOf(n1vNRFSd.networkResponse.statusCode);
            } else {
                Intrinsics.checkNotNull(aAnYcst2, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                response = aAnYcst2.getResponse();
            }
            String str = response;
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst3 = this.eLbhX59K;
            Intrinsics.checkNotNull(aAnYcst3, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
            if (Intrinsics.areEqual(aAnYcst3.getResponse(), "92") || Intrinsics.areEqual(aAnYcst3.getResponse(), "91") || Intrinsics.areEqual(aAnYcst3.getResponse(), "RB")) {
                this.aXYSYCVY.iQJlO(aAnYcst3);
                Parcelable parcelable = this.eszJ2B0a.getParcelable(PaymentBaseClass.class.getSimpleName());
                paymentBaseClass = parcelable instanceof PaymentBaseClass ? (PaymentBaseClass) parcelable : null;
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst4 = this.eLbhX59K;
                Intrinsics.checkNotNull(aAnYcst4, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                aNB31q(context, str, aAnYcst4.getMessage(), p289jd.Bv3FS.PENDING, paymentBaseClass, If.MY3jR.CHECK_STATUS);
                return;
            }
            return;
        }
        if (aAnYcst.getMobileAppData() instanceof CWlPQz9u) {
            Object mobileAppData = aAnYcst.getMobileAppData();
            Intrinsics.checkNotNull(mobileAppData, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.transaction.UpiPluginTransactionStatusModel");
            CWlPQz9u cWlPQz9u = (CWlPQz9u) mobileAppData;
            if (cWlPQz9u.getDetails() != null) {
                String status = cWlPQz9u.getDetails().getStatus();
                if (StringsKt.equals("SUCCESS", status, true)) {
                    this.eLbhX59K = aAnYcst;
                    Parcelable parcelable2 = this.eszJ2B0a.getParcelable(PaymentBaseClass.class.getSimpleName());
                    PaymentBaseClass paymentBaseClass2 = parcelable2 instanceof PaymentBaseClass ? (PaymentBaseClass) parcelable2 : null;
                    net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst5 = this.eLbhX59K;
                    Intrinsics.checkNotNull(aAnYcst5, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                    String response2 = aAnYcst5.getResponse();
                    net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst6 = this.eLbhX59K;
                    Intrinsics.checkNotNull(aAnYcst6, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                    aNB31q(context, response2, aAnYcst6.getMessage(), p289jd.Bv3FS.SUCCESS, paymentBaseClass2, If.MY3jR.CHECK_STATUS);
                } else if (StringsKt.equals("FAILURE", status, true)) {
                    net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst7 = this.eLbhX59K;
                    Intrinsics.checkNotNull(aAnYcst7, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                    aAnYcst7.setResponse(cWlPQz9u.getDetails().getRc());
                    net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst8 = this.eLbhX59K;
                    Intrinsics.checkNotNull(aAnYcst8, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                    aAnYcst8.setSuccess(false);
                    net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst9 = this.eLbhX59K;
                    Intrinsics.checkNotNull(aAnYcst9, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                    aAnYcst9.setRetryableTxn(aAnYcst.getRetryableTxn());
                    List<RNKsLmd> messageList = cWlPQz9u.getDetails().getMessageList();
                    if (messageList != null) {
                        Iterator<T> it2 = messageList.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!Intrinsics.areEqual(((RNKsLmd) next).getType(), SDKConstants.HYBRID_LEVEL_PRIMARY));
                        RNKsLmd rNKsLmd = (RNKsLmd) next;
                        if (rNKsLmd != null) {
                            message = rNKsLmd.getMessage();
                        } else {
                            message = null;
                        }
                    } else {
                        message = null;
                    }
                    if (TextUtils.isEmpty(message)) {
                        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst10 = this.eLbhX59K;
                        Intrinsics.checkNotNull(aAnYcst10, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                        aAnYcst10.setMessage(context.getResources().getString(XR9Xco.mt_default_failure_message_for_polling));
                    } else {
                        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst11 = this.eLbhX59K;
                        Intrinsics.checkNotNull(aAnYcst11, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                        aAnYcst11.setMessage(message);
                    }
                    try {
                        String strEgsKh = UpiGTMLoader.pv6OM().egsKh();
                        Intrinsics.checkNotNull(strEgsKh);
                        String rc2 = cWlPQz9u.getDetails().getRc();
                        Intrinsics.checkNotNullExpressionValue(rc2, "getRc(...)");
                        if (StringsKt.contains$default((CharSequence) strEgsKh, (CharSequence) rc2, false, 2, (Object) null)) {
                            ZTkvew3.zDWsfFRp(context);
                        }
                    } catch (Exception e10) {
                        ZKBAd.zDWsfFRp(e10);
                    }
                    Parcelable parcelable3 = this.eszJ2B0a.getParcelable(PaymentBaseClass.class.getSimpleName());
                    paymentBaseClass = parcelable3 instanceof PaymentBaseClass ? (PaymentBaseClass) parcelable3 : null;
                    net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst12 = this.eLbhX59K;
                    Intrinsics.checkNotNull(aAnYcst12, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                    String response3 = aAnYcst12.getResponse();
                    net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst13 = this.eLbhX59K;
                    Intrinsics.checkNotNull(aAnYcst13, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
                    aNB31q(context, response3, aAnYcst13.getMessage(), p289jd.Bv3FS.FAILURE, paymentBaseClass, If.MY3jR.CHECK_STATUS);
                }
            }
        }
        if (!z10) {
            n84TFkA9(this.eLbhX59K, context, false);
            return;
        }
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst14 = this.eLbhX59K;
        Intrinsics.checkNotNull(aAnYcst14, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.BaseUpiResponsePlugin");
        eTQUrp(context, aAnYcst14);
    }

    public final void eszJ2B0a(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.oZ7qYn && Jf.VI3TfJlk.ivfTYNl()) {
            p771zf.N1vNRFSd n1vNRFSdCeTXybVl = this.osx7Pl0E.ceTXybVl();
            if (!n1vNRFSdCeTXybVl.osx7Pl0E() || n1vNRFSdCeTXybVl.ivfTYNl()) {
                return;
            }
            this.osx7Pl0E.mK94T(reason);
        }
    }

    public final void f4bPf(Context context) {
        if (!this.oZ7qYn || !Jf.VI3TfJlk.ivfTYNl()) {
            String string = this.eszJ2B0a.getString("extra_key_deeplink_txn_id");
            UjGBKKw.zDWsfFRp(string, false, 0L, myMyVU(), 4, null);
            UjGBKKw.mTWLV(string, 0L, 2, null);
            return;
        }
        if (!this.osx7Pl0E.jAM6dcNA()) {
            this.osx7Pl0E.eTQUrp(this.eszJ2B0a.getString("extra_key_deeplink_txn_id"), myMyVU());
        }
        this.osx7Pl0E.c1pvtY();
        this.rjljd6i = false;
        this.ivfTYNl = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            He.LNd998w lNd998wEszJ2B0a = Ce.LNd998w.eszJ2B0a(context);
            lNd998wEszJ2B0a.n84TFkA9();
            lNd998wEszJ2B0a.uTIfLNK0();
            Result.m429constructorimpl(lNd998wEszJ2B0a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void fIz14cTt(Context context) throws wndzh.MY3jR {
        String string;
        if (c1pvtY(oyaOvpOs()) || (string = this.eszJ2B0a.getString("extra_key_deeplink_txn_id")) == null) {
            return;
        }
        if (!sMxPLer()) {
            ydGaB1bU(string);
        }
        if (!sMxPLer()) {
            Jf.Gyx10a.aXYSYCVY(string, "Cannot poll yet — debit response not ready after orchestration signal.");
        } else {
            Jf.Gyx10a.aXYSYCVY(string, "Orchestration requested first status check (intent flow).");
            sVizei(context, string, this.eLbhX59K);
        }
    }

    public final boolean fk0tr(String rawJson) {
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        if (!Jf.VI3TfJlk.ivfTYNl()) {
            Jf.U080F.qLLw0g("intent_sse_summary", false, "skip_sse_summary_orchestration", null, 8, null);
            Jf.Gyx10a.eszJ2B0a("Live payment updates are off — ignoring SSE summary.");
            return false;
        }
        if (StringsKt.isBlank(rawJson)) {
            Jf.Gyx10a.eszJ2B0a("SSE summary was empty — nothing to show.");
            return false;
        }
        UjGBKKw.c1pvtY(this.osx7Pl0E.zPJpxWz(), Jf.RNKsLmd.eszJ2B0a(rawJson, this.osx7Pl0E.zPJpxWz()));
        boolean zELbhX59K = this.dUI84.eLbhX59K(rawJson);
        Jf.Gyx10a.eszJ2B0a(zELbhX59K ? "SSE summary accepted by orchestration — see PPS_RENDER for UI apply." : "SSE summary held by orchestration — not painting PPS yet.");
        return zELbhX59K;
    }

    public final boolean gA0EO(String rawJson) {
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        if (!Jf.VI3TfJlk.ivfTYNl()) {
            Jf.U080F.qLLw0g("intent_sse_full", false, "skip_sse_full_orchestration", null, 8, null);
            Jf.Gyx10a.eszJ2B0a("Live payment updates are off — ignoring SSE full update.");
            return false;
        }
        if (StringsKt.isBlank(rawJson)) {
            Jf.Gyx10a.eszJ2B0a("SSE full-screen update was empty — nothing to show.");
            return false;
        }
        UjGBKKw.jAM6dcNA(this.osx7Pl0E.zPJpxWz());
        boolean zAXYSYCVY = this.dUI84.aXYSYCVY(rawJson);
        Jf.Gyx10a.eszJ2B0a(zAXYSYCVY ? "SSE full payload accepted by orchestration — see PPS_RENDER for UI apply." : "SSE full held by orchestration — not painting PPS (terminal locked, duplicate, or stale).");
        if (this.osx7Pl0E.rtsRj() && !this.osx7Pl0E.rJCQt16()) {
            jdF33N();
        }
        return zAXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0212 A[Catch: Exception -> 0x0219, TryCatch #2 {Exception -> 0x0219, blocks: (B:170:0x020c, B:172:0x0212, B:176:0x021d, B:169:0x0207, B:168:0x0202), top: B:191:0x0202 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x021b  */
    /* JADX WARN: Code duplicated, block: B:181:0x0240  */
    /* JADX WARN: Code duplicated, block: B:184:0x0252  */
    /* JADX WARN: Code duplicated, block: B:80:0x0103  */
    /* JADX WARN: Code duplicated, block: B:93:0x0128 A[PHI: r0
  0x0128: PHI (r0v89 java.lang.String) = (r0v62 java.lang.String), (r0v65 java.lang.String), (r0v68 java.lang.String), (r0v91 java.lang.String) binds: [B:122:0x0179, B:117:0x016c, B:104:0x014a, B:91:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x012b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Hf.RFQ3AA8 jAM6dcNA(Context context, PaymentBaseClass paymentBaseClass) throws wndzh.MY3jR {
        String message;
        String category;
        String str;
        String receiverVPA;
        String str2;
        String receiverBankName;
        String strUYRSwDm;
        String receiverIfsc;
        PassbookEventFluxBankModel passbookEventFluxBankModel;
        PaymentInstrumentItem selectedReceiverInstrument;
        PaymentData paymentData;
        String txnNote;
        PaymentInstrumentItem selectedSenderInstrument;
        String str3 = "";
        String receiverAccountNumber = null;
        rfq3aa8 = null;
        rfq3aa8 = null;
        Hf.RFQ3AA8 rfq3aa8 = null;
        if (paymentBaseClass == null) {
            return null;
        }
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        PaymentInstrumentItem selectedSenderInstrument2 = instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null;
        p289jd.VI3TfJlk vI3TfJlkQ1ORKN = selectedSenderInstrument2 != null ? If.XbU7b.eszJ2B0a.q1ORKN(selectedSenderInstrument2) : null;
        if (vI3TfJlkQ1ORKN == null) {
            return null;
        }
        try {
            ReceiverData receiverData = paymentBaseClass.getReceiverData();
            String strValueOf = String.valueOf(receiverData != null ? receiverData.getName() : null);
            ReceiverData receiverData2 = paymentBaseClass.getReceiverData();
            String phoneNumber = receiverData2 != null ? receiverData2.getPhoneNumber() : null;
            InstrumentData instrumentData2 = paymentBaseClass.getInstrumentData();
            String receiverVPA2 = instrumentData2 != null ? instrumentData2.getReceiverVPA() : null;
            String strDUI84 = ZKBAd.dUI84(ZTkvew3.sVizei(context));
            InstrumentData instrumentData3 = paymentBaseClass.getInstrumentData();
            String senderVPA = instrumentData3 != null ? instrumentData3.getSenderVPA() : null;
            PaymentData paymentData2 = paymentBaseClass.getPaymentData();
            String strValueOf2 = String.valueOf(paymentData2 != null ? paymentData2.getAmountInString() : null);
            PaymentData paymentData3 = paymentBaseClass.getPaymentData();
            String strValueOf3 = String.valueOf(paymentData3 != null ? paymentData3.getTxnId() : null);
            InstrumentData instrumentData4 = paymentBaseClass.getInstrumentData();
            String bankLogoUrl = (instrumentData4 == null || (selectedSenderInstrument = instrumentData4.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getBankLogoUrl();
            ReceiverData receiverData3 = paymentBaseClass.getReceiverData();
            String imageURL = receiverData3 != null ? receiverData3.getImageURL() : null;
            boolean zCeTXybVl = paymentBaseClass.ceTXybVl();
            InstrumentData instrumentData5 = paymentBaseClass.getInstrumentData();
            if (TextUtils.isEmpty(instrumentData5 != null ? instrumentData5.getReceiverMid() : null)) {
                InstrumentData instrumentData6 = paymentBaseClass.getInstrumentData();
                if (TextUtils.isEmpty(instrumentData6 != null ? instrumentData6.getReceiverCustId() : null)) {
                    InstrumentData instrumentData7 = paymentBaseClass.getInstrumentData();
                    String receiverAccountRefId = instrumentData7 != null ? instrumentData7.getReceiverAccountRefId() : null;
                    if (receiverAccountRefId == null || StringsKt.isBlank(receiverAccountRefId)) {
                        InstrumentData instrumentData8 = paymentBaseClass.getInstrumentData();
                        String receiverAccountNumber2 = instrumentData8 != null ? instrumentData8.getReceiverAccountNumber() : null;
                        if (receiverAccountNumber2 == null || StringsKt.isBlank(receiverAccountNumber2)) {
                            str = "VPA";
                        } else {
                            str = SDKConstants.TYPE_BANK;
                        }
                    } else {
                        str = SDKConstants.TYPE_BANK;
                    }
                } else {
                    str = "CUSTOMER";
                }
            } else {
                str = "MERCHANT";
            }
            String str4 = str;
            InstrumentData instrumentData9 = paymentBaseClass.getInstrumentData();
            if (TextUtils.isEmpty(instrumentData9 != null ? instrumentData9.getReceiverMid() : null)) {
                InstrumentData instrumentData10 = paymentBaseClass.getInstrumentData();
                if (TextUtils.isEmpty(instrumentData10 != null ? instrumentData10.getReceiverCustId() : null)) {
                    InstrumentData instrumentData11 = paymentBaseClass.getInstrumentData();
                    String receiverAccountRefId2 = instrumentData11 != null ? instrumentData11.getReceiverAccountRefId() : null;
                    if (receiverAccountRefId2 == null || StringsKt.isBlank(receiverAccountRefId2)) {
                        InstrumentData instrumentData12 = paymentBaseClass.getInstrumentData();
                        if (instrumentData12 == null || (receiverVPA = instrumentData12.getReceiverVPA()) == null) {
                            str2 = "";
                        } else {
                            str2 = receiverVPA;
                        }
                    } else {
                        InstrumentData instrumentData13 = paymentBaseClass.getInstrumentData();
                        if (instrumentData13 == null || (receiverVPA = instrumentData13.getReceiverAccountRefId()) == null) {
                            str2 = "";
                        } else {
                            str2 = receiverVPA;
                        }
                    }
                } else {
                    InstrumentData instrumentData14 = paymentBaseClass.getInstrumentData();
                    if (instrumentData14 == null || (receiverVPA = instrumentData14.getReceiverCustId()) == null) {
                        str2 = "";
                    } else {
                        str2 = receiverVPA;
                    }
                }
            } else {
                InstrumentData instrumentData15 = paymentBaseClass.getInstrumentData();
                if (instrumentData15 == null || (receiverVPA = instrumentData15.getReceiverMid()) == null) {
                    str2 = "";
                } else {
                    str2 = receiverVPA;
                }
            }
            try {
                if (!paymentBaseClass.ceTXybVl()) {
                    InstrumentData instrumentData16 = paymentBaseClass.getInstrumentData();
                    String receiverAccountRefId3 = instrumentData16 != null ? instrumentData16.getReceiverAccountRefId() : null;
                    if (receiverAccountRefId3 == null || StringsKt.isBlank(receiverAccountRefId3)) {
                        InstrumentData instrumentData17 = paymentBaseClass.getInstrumentData();
                        String receiverAccountNumber3 = instrumentData17 != null ? instrumentData17.getReceiverAccountNumber() : null;
                        if (receiverAccountNumber3 == null || StringsKt.isBlank(receiverAccountNumber3)) {
                            str3 = "";
                            rfq3aa8 = null;
                            passbookEventFluxBankModel = null;
                        }
                        paymentData = paymentBaseClass.getPaymentData();
                        if (paymentData != null) {
                            txnNote = paymentData.getTxnNote();
                        } else {
                            txnNote = rfq3aa8;
                        }
                        return new Hf.RFQ3AA8(strValueOf, phoneNumber, receiverVPA2, strDUI84, senderVPA, strValueOf2, strValueOf3, vI3TfJlkQ1ORKN, bankLogoUrl, imageURL, zCeTXybVl, str4, str2, passbookEventFluxBankModel, txnNote, null, false, 98304, null);
                    }
                }
                InstrumentData instrumentData18 = paymentBaseClass.getInstrumentData();
                if (instrumentData18 == null || (selectedReceiverInstrument = instrumentData18.getSelectedReceiverInstrument()) == null || (strUYRSwDm = selectedReceiverInstrument.getBankLogoUrl()) == null) {
                    InstrumentData instrumentData19 = paymentBaseClass.getInstrumentData();
                    if (instrumentData19 != null && (receiverIfsc = instrumentData19.getReceiverIfsc()) != null) {
                        str3 = receiverIfsc;
                    }
                    try {
                        strUYRSwDm = net.one97.paytm.pluginupi.common.utils.Gyx10a.uYRSwDm(context, str3);
                    } catch (Exception e10) {
                        e = e10;
                        ZKBAd.zDWsfFRp(e);
                        CLlibHawkeyeEventBuilder cLlibHawkeyeEventBuilder = new CLlibHawkeyeEventBuilder();
                        message = e.getMessage();
                        if (message == null) {
                            message = str3;
                        }
                        CLlibHawkeyeEventBuilder screenName = cLlibHawkeyeEventBuilder.setCustomMessage(message).setScreenName("MTEAS");
                        category = paymentBaseClass.getCategory();
                        if (category == null) {
                            category = str3;
                        }
                        screenName.setFlow(category).setVerticalId("TPAP_MONEYTRANSFER").pushHawkEyeEvent(context);
                        return rfq3aa8;
                    }
                } else {
                    str3 = "";
                }
                passbookEventFluxBankModel = new PassbookEventFluxBankModel(strUYRSwDm, receiverBankName, receiverAccountNumber);
                paymentData = paymentBaseClass.getPaymentData();
                if (paymentData != null) {
                    txnNote = paymentData.getTxnNote();
                } else {
                    txnNote = rfq3aa8;
                }
                return new Hf.RFQ3AA8(strValueOf, phoneNumber, receiverVPA2, strDUI84, senderVPA, strValueOf2, strValueOf3, vI3TfJlkQ1ORKN, bankLogoUrl, imageURL, zCeTXybVl, str4, str2, passbookEventFluxBankModel, txnNote, null, false, 98304, null);
            } catch (Exception e11) {
                e = e11;
                str3 = "";
                ZKBAd.zDWsfFRp(e);
                CLlibHawkeyeEventBuilder cLlibHawkeyeEventBuilder2 = new CLlibHawkeyeEventBuilder();
                message = e.getMessage();
                if (message == null) {
                    message = str3;
                }
                CLlibHawkeyeEventBuilder screenName2 = cLlibHawkeyeEventBuilder2.setCustomMessage(message).setScreenName("MTEAS");
                category = paymentBaseClass.getCategory();
                if (category == null) {
                    category = str3;
                }
                screenName2.setFlow(category).setVerticalId("TPAP_MONEYTRANSFER").pushHawkEyeEvent(context);
                return rfq3aa8;
            }
            InstrumentData instrumentData20 = paymentBaseClass.getInstrumentData();
            receiverBankName = instrumentData20 != null ? instrumentData20.getReceiverBankName() : null;
            InstrumentData instrumentData21 = paymentBaseClass.getInstrumentData();
            if (instrumentData21 != null) {
                receiverAccountNumber = instrumentData21.getReceiverAccountNumber();
            }
        } catch (Exception e12) {
            e = e12;
            str3 = "";
            rfq3aa8 = null;
        }
    }

    public final void jdF33N() {
        if (this.osx7Pl0E.rJCQt16()) {
            return;
        }
        this.ivfTYNl = 1;
        if (Jf.VI3TfJlk.ivfTYNl()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Ce.LNd998w.eszJ2B0a(SvaBAkIt.aXYSYCVY.eLbhX59K().getApplicationContext()).uTIfLNK0();
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    public final int m7KrVcu() {
        return this.ivfTYNl;
    }

    public final boolean mK94T(String str) {
        return Intrinsics.areEqual(str, "92") || Intrinsics.areEqual(str, "91") || StringsKt.equals(str, "RB", true);
    }

    public final String mTWLV() {
        PaymentData paymentData;
        PaymentBaseClass paymentBaseClassOyaOvpOs = oyaOvpOs();
        String string = this.eszJ2B0a.getString("amount");
        if (string == null) {
            string = (paymentBaseClassOyaOvpOs == null || (paymentData = paymentBaseClassOyaOvpOs.getPaymentData()) == null) ? null : paymentData.getAmountInString();
        }
        return p497q7.Lx1jI.gOqrBax(string);
    }

    public final String myMyVU() {
        p751yo.LNd998w tracker;
        Parcelable parcelable = this.eszJ2B0a.getParcelable(PaymentBaseClass.class.getSimpleName());
        PaymentBaseClass paymentBaseClass = parcelable instanceof PaymentBaseClass ? (PaymentBaseClass) parcelable : null;
        if (paymentBaseClass == null || (tracker = paymentBaseClass.getTracker()) == null) {
            return null;
        }
        return tracker.getCategory();
    }

    public final void n84TFkA9(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, Context context, boolean z10) throws wndzh.MY3jR {
        CWlPQz9u.MY3jR details;
        if (z10 && this.oZ7qYn && Jf.VI3TfJlk.ivfTYNl()) {
            this.osx7Pl0E.sMxPLer(aAnYcst != null ? aAnYcst.getResponse() : null);
            if (Intrinsics.areEqual(aAnYcst != null ? aAnYcst.getResponse() : null, "92")) {
                return;
            }
            if (Intrinsics.areEqual(aAnYcst != null ? aAnYcst.getResponse() : null, "91")) {
                return;
            }
            if (Intrinsics.areEqual(aAnYcst != null ? aAnYcst.getResponse() : null, "RB")) {
                return;
            }
        }
        Object mobileAppData = aAnYcst != null ? aAnYcst.getMobileAppData() : null;
        CWlPQz9u cWlPQz9u = mobileAppData instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData : null;
        if (((cWlPQz9u == null || (details = cWlPQz9u.getDetails()) == null) ? null : details.getArpc()) != null) {
            String TAG = this.zDWsfFRp;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            O0DWnU.zDWsfFRp(TAG, "ARPC ->  " + cWlPQz9u + ".details?.arpc");
        } else if (aAnYcst != null && aAnYcst.isUpiLite() && !aAnYcst.isSuccess()) {
            net.one97.paytm.pluginupi.common.utils.VVpVRy.rrOpSI(context, Boolean.TRUE);
        }
        if (!Intrinsics.areEqual(aAnYcst != null ? aAnYcst.getResponse() : null, "92")) {
            if (!Intrinsics.areEqual(aAnYcst != null ? aAnYcst.getResponse() : null, "91")) {
                if (!Intrinsics.areEqual(aAnYcst != null ? aAnYcst.getResponse() : null, "RB")) {
                    if (aAnYcst != null && aAnYcst.isUpiLite() && aAnYcst.isSuccess()) {
                        if (TextUtils.isEmpty(aAnYcst.getSeqNo())) {
                            return;
                        }
                        String seqNo = aAnYcst.getSeqNo();
                        Intrinsics.checkNotNullExpressionValue(seqNo, "getSeqNo(...)");
                        sVizei(context, seqNo, aAnYcst);
                        return;
                    }
                    if (aAnYcst == null || aAnYcst.isSuccess()) {
                        this.aXYSYCVY.mO2eijT(aAnYcst);
                        return;
                    } else {
                        this.aXYSYCVY.pVONR3(aAnYcst);
                        return;
                    }
                }
            }
        }
        String seqNo2 = aAnYcst.isPaytmOp() ? aAnYcst.getSeqNo() : this.eszJ2B0a.getString("extra_key_deeplink_txn_id");
        if (seqNo2 != null) {
            if (Jf.VI3TfJlk.ivfTYNl() && !c1pvtY(oyaOvpOs()) && this.osx7Pl0E.jAM6dcNA()) {
                return;
            }
            sVizei(context, seqNo2, aAnYcst);
        }
    }

    public final void nyeBEo(Context context, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, PaymentBaseClass paymentBaseClass, If.MY3jR mY3jR, String str) throws wndzh.MY3jR {
        If.MY3jR mY3jR2;
        p289jd.Bv3FS bv3FS;
        p289jd.Bv3FS bv3FS2;
        Context context2 = context;
        p289jd.Bv3FS bv3FS3 = p289jd.Bv3FS.SUCCESS;
        NetworkResponse networkResponse = n1vNRFSd.networkResponse;
        int i10 = networkResponse != null ? networkResponse.statusCode : -1;
        UhFXwfhx.MY3jR mY3jR3 = UhFXwfhx.pOWyalWZ;
        List listSplit$default = StringsKt.split$default((CharSequence) mY3jR3.q1ORKN().verQq(), new String[]{","}, false, 0, 6, (Object) null);
        if (Je.GU39Hcg.n84TFkA9(i10)) {
            ZbNvtLI zbNvtLI = ZbNvtLI.eszJ2B0a;
            new AnalyticsEventBuilder(zbNvtLI.zVmLcR()).action(zbNvtLI.zVmLcR()).category(myMyVU()).screenName(GlDZha1l.eszJ2B0a.gOqrBax()).verticalId("TPAP_UPI").label(1, String.valueOf(i10)).label(2, mY3jR.name()).label(3, str).logMoneyTransferEvent(context2);
            this.aXYSYCVY.fxjjp3L();
            return;
        }
        if (mY3jR3.q1ORKN().a3NdtE()) {
            p289jd.Bv3FS bv3FS4 = p289jd.Bv3FS.PENDING;
            this.aXYSYCVY.uGNMI(false);
            this.aXYSYCVY.iQJlO(null);
            mY3jR2 = mY3jR;
            bv3FS2 = bv3FS4;
        } else {
            if ((i10 == -1 && n1vNRFSd.isRequestSent()) || listSplit$default.contains(String.valueOf(i10))) {
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
                aAnYcst.setSuccess(true);
                aAnYcst.setCommonPayApi(true);
                aAnYcst.setResponse("92");
                aAnYcst.setMessage(context.getResources().getString(XR9Xco.mt_pps_offline_generic_message_pending));
                mY3jR2 = mY3jR;
                if (mY3jR2 == If.MY3jR.APP_PAY) {
                    aAnYcst.setUpiLite(true);
                }
                this.eLbhX59K = aAnYcst;
                bsO5Vo(this, aAnYcst, context, false, 4, null);
                context2 = context;
                CLlibHawkeyeEventBuilder flow = new CLlibHawkeyeEventBuilder().setCustomMessage("statusCode : " + i10 + " isRequestSent : " + n1vNRFSd.isRequestSent() + " isForceEnabled" + mY3jR3.q1ORKN().a3NdtE()).setScreenName(SDKConstants.PUSH_FROM_INTENT).setFlow("txn_error");
                String value = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value;
                Intrinsics.checkNotNullExpressionValue(value, "value");
                flow.setVerticalId(value).pushHawkEyeEvent(context2);
                bv3FS = p289jd.Bv3FS.PENDING;
            } else {
                mY3jR2 = mY3jR;
                if (this.oZ7qYn && Jf.VI3TfJlk.ivfTYNl()) {
                    this.osx7Pl0E.eImdmIyv("debit_api_error");
                }
                this.aXYSYCVY.uGNMI(false);
                this.aXYSYCVY.pVONR3(null);
                bv3FS = p289jd.Bv3FS.FAILURE;
                this.aXYSYCVY.e6rmnLZn(true, String.valueOf(i10), n1vNRFSd.isRequestSent(), null, str);
            }
            bv3FS2 = bv3FS;
        }
        aNB31q(context2, String.valueOf(i10), context2.getString(XR9Xco.mt_pps_offline_generic_message_failure), bv3FS2, paymentBaseClass, mY3jR2);
    }

    public final PaymentBaseClass oyaOvpOs() {
        Parcelable parcelable = this.eszJ2B0a.getParcelable(PaymentBaseClass.class.getSimpleName());
        if (parcelable instanceof PaymentBaseClass) {
            return (PaymentBaseClass) parcelable;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q1ORKN(Context context, String screenName) {
        String str;
        String str2;
        PaymentData paymentData;
        InstrumentData instrumentData;
        InstrumentData instrumentData2;
        PaymentInstrumentItem selectedSenderInstrument;
        Uri uriPwNLHN6;
        PaymentData paymentData2;
        ReceiverData receiverData;
        InstrumentData instrumentData3;
        String senderVPA;
        PaymentData paymentData3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.uGNMI(true);
        Parcelable parcelable = this.eszJ2B0a.getParcelable("lite_data_model");
        String purpose = null;
        UpiPluginUPILiteDataModel upiPluginUPILiteDataModel = parcelable instanceof UpiPluginUPILiteDataModel ? (UpiPluginUPILiteDataModel) parcelable : null;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Parcelable parcelable2 = this.eszJ2B0a.getParcelable(PaymentBaseClass.class.getSimpleName());
        objectRef.element = parcelable2 instanceof PaymentBaseClass ? (PaymentBaseClass) parcelable2 : 0;
        p143ek.Gyx10a gyx10aEszJ2B0a = p143ek.Gyx10a.oZ7qYn.eszJ2B0a(context);
        String string = this.eszJ2B0a.getString(p524r4.HicDZW.KEY_ACC_REF_ID);
        if (string == null || StringsKt.isBlank(string)) {
            this.aXYSYCVY.eszJ2B0a(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("Invalid data"));
            QChIE25g.zDWsfFRp().ivfTYNl().sMxPLer(context, "AccrefId is empty", screenName, SDKConstants.GA_LABEL_LITE_PAY_FLOW);
            return;
        }
        PaymentBaseClass paymentBaseClass = (PaymentBaseClass) objectRef.element;
        if (paymentBaseClass != null && (paymentData3 = paymentBaseClass.getPaymentData()) != null) {
            paymentData3.rrOpSI(this.eszJ2B0a.getString("extra_key_deeplink_txn_id"));
        }
        String string2 = this.eszJ2B0a.getString("extra_key_deeplink_txn_id");
        String string3 = this.eszJ2B0a.getString("amount");
        PaymentBaseClass paymentBaseClass2 = (PaymentBaseClass) objectRef.element;
        if (paymentBaseClass2 == null || (instrumentData3 = paymentBaseClass2.getInstrumentData()) == null || (senderVPA = instrumentData3.getSenderVPA()) == null) {
            str = null;
        } else {
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String lowerCase = senderVPA.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str = lowerCase;
        }
        String strEImdmIyv = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.eImdmIyv(context);
        String lrn = upiPluginUPILiteDataModel != null ? upiPluginUPILiteDataModel.getLrn() : null;
        String string4 = this.eszJ2B0a.getString("payee_name");
        String string5 = this.eszJ2B0a.getString(SDKConstants.NATIVESDK_PAYEE_VPA);
        if (string5 != null) {
            Locale ENGLISH2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH2, "ENGLISH");
            String lowerCase2 = string5.toLowerCase(ENGLISH2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            str2 = lowerCase2;
        } else {
            str2 = null;
        }
        PaymentBaseClass paymentBaseClass3 = (PaymentBaseClass) objectRef.element;
        String phoneNumber = (paymentBaseClass3 == null || (receiverData = paymentBaseClass3.getReceiverData()) == null) ? null : receiverData.getPhoneNumber();
        String arqc = upiPluginUPILiteDataModel != null ? upiPluginUPILiteDataModel.getArqc() : null;
        String string6 = this.eszJ2B0a.getString("global_address_type");
        String string7 = this.eszJ2B0a.getString("extra_key_comments");
        T t10 = objectRef.element;
        IntentPaymentModelClass intentPaymentModelClass = t10 instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) t10 : null;
        String initiationMode = intentPaymentModelClass != null ? intentPaymentModelClass.getInitiationMode() : null;
        PaymentBaseClass paymentBaseClass4 = (PaymentBaseClass) objectRef.element;
        String currency = (paymentBaseClass4 == null || (paymentData2 = paymentBaseClass4.getPaymentData()) == null) ? null : paymentData2.getCurrency();
        Serializable serializable = this.eszJ2B0a.getSerializable("key_entended_info");
        HashMap map = serializable instanceof HashMap ? (HashMap) serializable : null;
        String string8 = this.eszJ2B0a.getString("extra_key_ref_id");
        String string9 = this.eszJ2B0a.getString("extra_key_mcc");
        T t11 = objectRef.element;
        IntentPaymentModelClass intentPaymentModelClass2 = t11 instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) t11 : null;
        String string10 = (intentPaymentModelClass2 == null || (uriPwNLHN6 = intentPaymentModelClass2.pwNLHN6()) == null) ? null : uriPwNLHN6.toString();
        String string11 = this.eszJ2B0a.getString("extra_key_ref_url");
        String string12 = this.eszJ2B0a.getString("extra_key_upi_min_amount");
        Serializable serializable2 = this.eszJ2B0a.getSerializable("key_intent_params");
        GMtmhHQ gMtmhHQ = serializable2 instanceof GMtmhHQ ? (GMtmhHQ) serializable2 : null;
        boolean z10 = this.eszJ2B0a.getBoolean("isIntentRetryFlow", false);
        String string13 = this.eszJ2B0a.getString(p524r4.HicDZW.KEY_ACC_REF_ID);
        Intrinsics.checkNotNull(string13);
        T t12 = objectRef.element;
        IntentPaymentModelClass intentPaymentModelClass3 = t12 instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) t12 : null;
        Boolean onusFlow = intentPaymentModelClass3 != null ? intentPaymentModelClass3.getOnusFlow() : null;
        PaymentBaseClass paymentBaseClass5 = (PaymentBaseClass) objectRef.element;
        String pspName = (paymentBaseClass5 == null || (instrumentData2 = paymentBaseClass5.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData2.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getPspName();
        PaymentBaseClass paymentBaseClass6 = (PaymentBaseClass) objectRef.element;
        String receiverMid = (paymentBaseClass6 == null || (instrumentData = paymentBaseClass6.getInstrumentData()) == null) ? null : instrumentData.getReceiverMid();
        PaymentBaseClass paymentBaseClass7 = (PaymentBaseClass) objectRef.element;
        if (paymentBaseClass7 != null && (paymentData = paymentBaseClass7.getPaymentData()) != null) {
            purpose = paymentData.getPurpose();
        }
        UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin = new UpiPluginCommonPayRequestModelPlugin(string2, string13, null, null, str2, str, string3, string7, string4, string9, gMtmhHQ, null, string8, string11, string12, true, SDKConstants.GA_LABEL_LITE_PAY_FLOW, null, map, null, null, null, "ONLINE", strEImdmIyv, lrn, phoneNumber, null, arqc, null, null, initiationMode, string10, string6, currency, null, null, null, null, Boolean.valueOf(z10), null, null, null, null, null, onusFlow, pspName, false, null, false, purpose, receiverMid, null, null, 876218380, 1691580, null);
        this.oZ7qYn = true;
        f4bPf(context);
        gyx10aEszJ2B0a.htsFy(new RFQ3AA8(context, objectRef), upiPluginCommonPayRequestModelPlugin);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0225  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:96:0x020c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [T, net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass] */
    /* JADX WARN: Type inference failed for: r5v46 */
    public final void qLLw0g(Context context, String screenName) {
        String lowerCase;
        String lowerCase2;
        boolean z10;
        String str;
        boolean z11;
        PaymentBaseClass paymentBaseClass;
        String umn;
        UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin;
        AAnYcst aAnYcst;
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument;
        InstrumentMetaDetails metaDetails;
        InstrumentData instrumentData2;
        PaymentInstrumentItem selectedSenderInstrument2;
        Uri uriPwNLHN6;
        InstrumentData instrumentData3;
        InstrumentData instrumentData4;
        PaymentInstrumentItem selectedSenderInstrument3;
        PaymentData paymentData;
        PaymentData paymentData2;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.aXYSYCVY.uGNMI(true);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Parcelable parcelable = this.eszJ2B0a.getParcelable(PaymentBaseClass.class.getSimpleName());
        ?? r10 = parcelable instanceof PaymentBaseClass ? (PaymentBaseClass) parcelable : 0;
        objectRef.element = r10;
        boolean zC1pvtY = c1pvtY(r10);
        String str2 = SDKConstants.GA_LABEL_COMMON_PAY_FLOW;
        if (!zC1pvtY && ((string = this.eszJ2B0a.getString(p524r4.HicDZW.KEY_ACC_REF_ID)) == null || StringsKt.isBlank(string))) {
            this.aXYSYCVY.eszJ2B0a(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("Invalid data"));
            QChIE25g.zDWsfFRp().ivfTYNl().sMxPLer(context, "AccrefId is empty", screenName, SDKConstants.GA_LABEL_COMMON_PAY_FLOW);
            return;
        }
        ZQB7k zQB7kCn2fu = ZQB7k.cn2fu(context);
        PaymentBaseClass paymentBaseClass2 = (PaymentBaseClass) objectRef.element;
        if (paymentBaseClass2 != null && (paymentData2 = paymentBaseClass2.getPaymentData()) != null) {
            paymentData2.rrOpSI(this.eszJ2B0a.getString("extra_key_deeplink_txn_id"));
        }
        String string2 = this.eszJ2B0a.getString("extra_key_deeplink_txn_id");
        if (c1pvtY((PaymentBaseClass) objectRef.element)) {
            str2 = "CircleExecution";
        }
        String str3 = str2;
        String string3 = this.eszJ2B0a.getString("extra_key_mpin");
        PaymentBaseClass paymentBaseClass3 = (PaymentBaseClass) objectRef.element;
        String bioAuthCred = (paymentBaseClass3 == null || (paymentData = paymentBaseClass3.getPaymentData()) == null) ? null : paymentData.getBioAuthCred();
        String string4 = this.eszJ2B0a.getString(SDKConstants.NATIVESDK_PAYEE_VPA);
        if (string4 != null) {
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            lowerCase = string4.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        String string5 = this.eszJ2B0a.getString(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA);
        if (string5 != null) {
            Locale ENGLISH2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH2, "ENGLISH");
            lowerCase2 = string5.toLowerCase(ENGLISH2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        } else {
            lowerCase2 = null;
        }
        String string6 = this.eszJ2B0a.getString("amount");
        String string7 = this.eszJ2B0a.getString("extra_key_comments");
        String string8 = this.eszJ2B0a.getString("payee_name");
        String string9 = this.eszJ2B0a.getString("extra_key_mcc");
        String string10 = this.eszJ2B0a.getString("extra_key_ref_id");
        String string11 = this.eszJ2B0a.getString("extra_key_ref_url");
        String string12 = this.eszJ2B0a.getString("extra_key_upi_min_amount");
        Serializable serializable = this.eszJ2B0a.getSerializable("key_intent_params");
        GMtmhHQ gMtmhHQ = serializable instanceof GMtmhHQ ? (GMtmhHQ) serializable : null;
        HashMap map = (HashMap) this.eszJ2B0a.getSerializable("key_entended_info");
        boolean z12 = this.eszJ2B0a.getBoolean("isIntentRetryFlow", false);
        String string13 = this.eszJ2B0a.getString(p524r4.HicDZW.KEY_ACC_REF_ID);
        T t10 = objectRef.element;
        IntentPaymentModelClass intentPaymentModelClass = t10 instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) t10 : null;
        Boolean onusFlow = intentPaymentModelClass != null ? intentPaymentModelClass.getOnusFlow() : null;
        PaymentBaseClass paymentBaseClass4 = (PaymentBaseClass) objectRef.element;
        String pspName = (paymentBaseClass4 == null || (instrumentData4 = paymentBaseClass4.getInstrumentData()) == null || (selectedSenderInstrument3 = instrumentData4.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument3.getPspName();
        PaymentBaseClass paymentBaseClass5 = (PaymentBaseClass) objectRef.element;
        String receiverMid = (paymentBaseClass5 == null || (instrumentData3 = paymentBaseClass5.getInstrumentData()) == null) ? null : instrumentData3.getReceiverMid();
        T t11 = objectRef.element;
        IntentPaymentModelClass intentPaymentModelClass2 = t11 instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) t11 : null;
        String initiationMode = intentPaymentModelClass2 != null ? intentPaymentModelClass2.getInitiationMode() : null;
        T t12 = objectRef.element;
        IntentPaymentModelClass intentPaymentModelClass3 = t12 instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) t12 : null;
        String string14 = (intentPaymentModelClass3 == null || (uriPwNLHN6 = intentPaymentModelClass3.pwNLHN6()) == null) ? null : uriPwNLHN6.toString();
        String strN84TFkA9 = p078cf.GU39Hcg.eszJ2B0a.n84TFkA9((PaymentBaseClass) objectRef.element);
        PaymentBaseClass paymentBaseClass6 = (PaymentBaseClass) objectRef.element;
        if (paymentBaseClass6 != null && (instrumentData2 = paymentBaseClass6.getInstrumentData()) != null && (selectedSenderInstrument2 = instrumentData2.getSelectedSenderInstrument()) != null) {
            String paymentMode = selectedSenderInstrument2.getPaymentMode();
            z10 = z12;
            if (paymentMode != null) {
                str = string13;
                z11 = true;
                if (!StringsKt.equals(paymentMode, SDKConstants.KEY_UPI_CIRCLE, true)) {
                }
                String accountType = selectedSenderInstrument2 != null ? selectedSenderInstrument2.getAccountType() : null;
                paymentBaseClass = (PaymentBaseClass) objectRef.element;
                if (paymentBaseClass != null || (instrumentData = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null || (metaDetails = selectedSenderInstrument.getMetaDetails()) == null) {
                    umn = null;
                } else {
                    umn = metaDetails.getUmn();
                }
                upiPluginCommonPayRequestModelPlugin = new UpiPluginCommonPayRequestModelPlugin(string2, str, string3, bioAuthCred, lowerCase, lowerCase2, string6, string7, string8, string9, gMtmhHQ, null, string10, string11, string12, true, str3, screenName, map, umn, null, null, null, null, null, null, null, null, null, null, initiationMode, string14, null, null, null, null, null, null, Boolean.valueOf(z10), null, null, null, null, null, onusFlow, pspName, false, null, false, strN84TFkA9, receiverMid, null, accountType, 1072695296, 643007, null);
                aAnYcst = new AAnYcst(context, objectRef);
                if (c1pvtY((PaymentBaseClass) objectRef.element)) {
                    zQB7kCn2fu.bzHsCEa(aAnYcst, context, upiPluginCommonPayRequestModelPlugin);
                    return;
                }
                this.oZ7qYn = true;
                f4bPf(context);
                zQB7kCn2fu.kOOHmYh(aAnYcst, context, upiPluginCommonPayRequestModelPlugin);
            }
            str = string13;
            z11 = true;
            selectedSenderInstrument2 = null;
            if (selectedSenderInstrument2 != null) {
            }
            paymentBaseClass = (PaymentBaseClass) objectRef.element;
            if (paymentBaseClass != null) {
                umn = null;
            } else {
                umn = null;
            }
            upiPluginCommonPayRequestModelPlugin = new UpiPluginCommonPayRequestModelPlugin(string2, str, string3, bioAuthCred, lowerCase, lowerCase2, string6, string7, string8, string9, gMtmhHQ, null, string10, string11, string12, true, str3, screenName, map, umn, null, null, null, null, null, null, null, null, null, null, initiationMode, string14, null, null, null, null, null, null, Boolean.valueOf(z10), null, null, null, null, null, onusFlow, pspName, false, null, false, strN84TFkA9, receiverMid, null, accountType, 1072695296, 643007, null);
            aAnYcst = new AAnYcst(context, objectRef);
            if (c1pvtY((PaymentBaseClass) objectRef.element)) {
                zQB7kCn2fu.bzHsCEa(aAnYcst, context, upiPluginCommonPayRequestModelPlugin);
                return;
            }
            this.oZ7qYn = true;
            f4bPf(context);
            zQB7kCn2fu.kOOHmYh(aAnYcst, context, upiPluginCommonPayRequestModelPlugin);
        }
        z10 = z12;
        str = string13;
        z11 = true;
        paymentBaseClass = (PaymentBaseClass) objectRef.element;
        if (paymentBaseClass != null) {
            umn = null;
        } else {
            umn = null;
        }
        upiPluginCommonPayRequestModelPlugin = new UpiPluginCommonPayRequestModelPlugin(string2, str, string3, bioAuthCred, lowerCase, lowerCase2, string6, string7, string8, string9, gMtmhHQ, null, string10, string11, string12, true, str3, screenName, map, umn, null, null, null, null, null, null, null, null, null, null, initiationMode, string14, null, null, null, null, null, null, Boolean.valueOf(z10), null, null, null, null, null, onusFlow, pspName, false, null, false, strN84TFkA9, receiverMid, null, accountType, 1072695296, 643007, null);
        aAnYcst = new AAnYcst(context, objectRef);
        if (c1pvtY((PaymentBaseClass) objectRef.element)) {
            zQB7kCn2fu.bzHsCEa(aAnYcst, context, upiPluginCommonPayRequestModelPlugin);
            return;
        }
        this.oZ7qYn = true;
        f4bPf(context);
        zQB7kCn2fu.kOOHmYh(aAnYcst, context, upiPluginCommonPayRequestModelPlugin);
    }

    public final InterfaceC1672MY3jR rJCQt16() {
        return this.aXYSYCVY;
    }

    public final Jf.AAnYcst rtsRj() {
        return this.osx7Pl0E;
    }

    public final boolean sMxPLer() {
        String response;
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = this.eLbhX59K;
        if (aAnYcst == null || (response = aAnYcst.getResponse()) == null) {
            return false;
        }
        if (StringsKt.equals(response, "92", true) || StringsKt.equals(response, "91", true) || StringsKt.equals(response, "RB", true)) {
            return aAnYcst.isCommonPayApi() || aAnYcst.isUpiLite();
        }
        return false;
    }

    public final void sVizei(Context context, String str, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) throws wndzh.MY3jR {
        O0DWnU.aXYSYCVY("UpiCommonHelper", "checkUpiTransactionStatus txnId " + str);
        O0DWnU.eszJ2B0a("IntentPolling", "Polled " + this.ivfTYNl);
        if (!Jf.VI3TfJlk.ivfTYNl()) {
            Jf.U080F.zPJpxWz("intent_poll_start", false, "legacy_check_status_polling", str);
            UjGBKKw.rJCQt16(str);
        } else if (!this.osx7Pl0E.yiLiUsMh()) {
            if (this.osx7Pl0E.rtsRj()) {
                Jf.Gyx10a.aXYSYCVY(str, "Skipping check_status — payment already reached a final state.");
                return;
            } else {
                Jf.Gyx10a.aXYSYCVY(str, "Waiting for debit or live update before status check.");
                return;
            }
        }
        if (this.ivfTYNl > 0) {
            O0DWnU.eszJ2B0a("IntentPolling", "Polled Once");
            ceTXybVl(this, null, context, null, false, 8, null);
            return;
        }
        int iOZ7qYn = Jf.VI3TfJlk.oZ7qYn(0, this.osx7Pl0E.jAM6dcNA());
        if (iOZ7qYn > 0) {
            Jf.Gyx10a.aXYSYCVY(str, "First check_status delayed by GTM mt_sse_first_poll_delay_sec (" + (iOZ7qYn / 1000) + "s).");
        }
        boolean zC1pvtY = c1pvtY(oyaOvpOs());
        He.LNd998w lNd998wEszJ2B0a = Ce.LNd998w.eszJ2B0a(context);
        String strLOS5q = UpiGTMLoader.pv6OM().lOS5q(context);
        lNd998wEszJ2B0a.n84TFkA9();
        LNd998w lNd998w = new LNd998w(lNd998wEszJ2B0a, context);
        String str2 = zC1pvtY ? "UPI_CIRCLE" : null;
        String strMTWLV = zC1pvtY ? mTWLV() : null;
        String TAG = this.zDWsfFRp;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        lNd998wEszJ2B0a.zPJpxWz(lNd998w, new CheckStatusRequestModel(str2, str, zC1pvtY, strMTWLV, TAG, "CommonPayHelper", false, false, false, false, false, UpiGTMLoader.pv6OM().gmzPK(), UpiGTMLoader.pv6OM().pdXyh7Bq(), strLOS5q, iOZ7qYn, aAnYcst != null && aAnYcst.isUpiLite(), "CHECK_STATUS"));
    }

    public final String sgXstV(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        CWlPQz9u.MY3jR details;
        Object mobileAppData = aAnYcst.getMobileAppData();
        CWlPQz9u cWlPQz9u = mobileAppData instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData : null;
        if (cWlPQz9u == null || (details = cWlPQz9u.getDetails()) == null) {
            return null;
        }
        return details.getStatus();
    }

    public final void uTIfLNK0(Context context, net.one97.paytm.pluginupi.common.model.AAnYcst response) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!Jf.VI3TfJlk.ivfTYNl()) {
            ceTXybVl(this, response, context, null, false, 8, null);
            return;
        }
        if (this.eLbhX59K == null) {
            this.eLbhX59K = response;
        }
        egsKh(response, context, null, true);
    }

    public final void uYRSwDm(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str2 == null) {
            str2 = str == null ? "polling_error" : str;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(str2);
        n1vNRFSd.setmErrorCode(str);
        ceTXybVl(this, null, context, n1vNRFSd, false, 8, null);
    }

    public final void wtGiK9b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Jf.VI3TfJlk.ivfTYNl()) {
            fIz14cTt(context);
        }
    }

    public final void ydGaB1bU(String str) {
        if (sMxPLer()) {
            return;
        }
        Parcelable parcelable = this.eszJ2B0a.getParcelable("lite_data_model");
        boolean z10 = (parcelable instanceof UpiPluginUPILiteDataModel ? (UpiPluginUPILiteDataModel) parcelable : null) != null;
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
        aAnYcst.setResponse("92");
        aAnYcst.setSeqNo(str);
        aAnYcst.setSuccess(true);
        aAnYcst.setUpiLite(z10);
        aAnYcst.setCommonPayApi(!z10);
        this.eLbhX59K = aAnYcst;
        String TAG = this.zDWsfFRp;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        O0DWnU.eszJ2B0a(TAG, "IntentCommonPay seeded synthetic pending response=92 for SSE-before-debit (txnId=" + str + ")");
    }

    public final void yxejkub(Context context, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) throws wndzh.MY3jR {
        String strZPJpxWz = this.osx7Pl0E.zPJpxWz();
        if (strZPJpxWz == null) {
            strZPJpxWz = aAnYcst.getSeqNo();
        }
        String strD3penA = d3penA(aAnYcst);
        Integer numValueOf = Integer.valueOf(this.ivfTYNl);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        UjGBKKw.uTIfLNK0(strZPJpxWz, strD3penA, numValueOf);
        boolean zIvfTYNl = Jf.VI3TfJlk.ivfTYNl();
        if (!zIvfTYNl || c1pvtY(oyaOvpOs()) || !this.osx7Pl0E.jAM6dcNA()) {
            Jf.U080F.zPJpxWz("intent_poll_success", zIvfTYNl, "legacy_onUpiTransactionStatusResponse", aAnYcst.getSeqNo());
            ceTXybVl(this, aAnYcst, context, null, false, 8, null);
        } else if (Jf.AAnYcst.bzHsCEa(this.osx7Pl0E, aAnYcst, 0, 2, null) && this.osx7Pl0E.rtsRj() && !this.osx7Pl0E.rJCQt16()) {
            jdF33N();
        }
    }

    public final void z3luKc(Context context) {
        if (Jf.VI3TfJlk.ivfTYNl()) {
            Jf.Gyx10a.eszJ2B0a("SSE connection is ready — server can push payment updates.");
            this.osx7Pl0E.z3luKc();
        } else {
            Jf.U080F.qLLw0g("intent_sse_transport_ready", false, "skip_bridge_onSseReceived", null, 8, null);
            Jf.Gyx10a.eszJ2B0a("Live payment updates are off — ignoring SSE ready signal.");
        }
    }
}
