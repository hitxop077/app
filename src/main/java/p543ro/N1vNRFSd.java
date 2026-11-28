package p543ro;

import android.content.Context;
import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.CollectRequestSource;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.CollectRequestType;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.MTRequestMoneyDetails;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyActionListener;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyActionModel;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyError;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyListener;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.pluginupi.common.model.H8UuVVi;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.network.LNd998w;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.upi.transaction.common.models.W7Cnq5;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd implements LksRT6 {
    public static MTRequestMoneyDetails fdmP9GD;
    public static RequestMoneyActionListener gmzPK;
    public static final N1vNRFSd njNibPNp = new N1vNRFSd();
    public static Context pz7TsV;
    public static RequestMoneyListener vo5p9AUA;
    public static CollectRequestSource vskcqLTQ;
    public static boolean xINpNt2d;
    public static CJRCommonNetworkCall zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p270ip.MY3jR.InterfaceC1457MY3jR {
        public final /* synthetic */ CollectRequestType aXYSYCVY;
        public final /* synthetic */ QChIE25g eszJ2B0a;

        public AAnYcst(QChIE25g qChIE25g, CollectRequestType collectRequestType) {
            this.eszJ2B0a = qChIE25g;
            this.aXYSYCVY = collectRequestType;
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            N1vNRFSd n1vNRFSd = N1vNRFSd.njNibPNp;
            RequestMoneyActionListener requestMoneyActionListenerZPJpxWz = n1vNRFSd.zPJpxWz();
            if (requestMoneyActionListenerZPJpxWz != null) {
                requestMoneyActionListenerZPJpxWz.hideLoading();
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) response;
            if (!aAnYcst.isSuccess()) {
                RequestMoneyActionListener requestMoneyActionListenerZPJpxWz2 = n1vNRFSd.zPJpxWz();
                if (requestMoneyActionListenerZPJpxWz2 != null) {
                    RequestMoneyError requestMoneyError = RequestMoneyError.OTHER;
                    String message = aAnYcst.getMessage();
                    Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
                    requestMoneyActionListenerZPJpxWz2.onError(requestMoneyError, message, this.aXYSYCVY);
                    return;
                }
                return;
            }
            String response2 = aAnYcst.getResponse();
            if (!StringsKt.equals("0", response2, true) && !StringsKt.equals("ZA", response2, true)) {
                RequestMoneyActionListener requestMoneyActionListenerZPJpxWz3 = n1vNRFSd.zPJpxWz();
                if (requestMoneyActionListenerZPJpxWz3 != null) {
                    RequestMoneyError requestMoneyError2 = RequestMoneyError.OTHER;
                    String message2 = aAnYcst.getMessage();
                    Intrinsics.checkNotNullExpressionValue(message2, "getMessage(...)");
                    requestMoneyActionListenerZPJpxWz3.onError(requestMoneyError2, message2, this.aXYSYCVY);
                    return;
                }
                return;
            }
            RequestMoneyActionListener requestMoneyActionListenerZPJpxWz4 = n1vNRFSd.zPJpxWz();
            if (requestMoneyActionListenerZPJpxWz4 != null) {
                String amount = this.eszJ2B0a.getAmount();
                Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
                String txnId = this.eszJ2B0a.getTxnId();
                Intrinsics.checkNotNullExpressionValue(txnId, "getTxnId(...)");
                requestMoneyActionListenerZPJpxWz4.onSuccess(new MTSDKPostPaymentResponse("", "", amount, "SUCCESS", System.currentTimeMillis(), null, null, null, this.eszJ2B0a.getNote(), txnId, null, null, null, null, false, null, null, null, false, null, null, 2096352, null));
            }
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
            Intrinsics.checkNotNullParameter(error, "error");
            N1vNRFSd n1vNRFSd = N1vNRFSd.njNibPNp;
            RequestMoneyActionListener requestMoneyActionListenerZPJpxWz = n1vNRFSd.zPJpxWz();
            if (requestMoneyActionListenerZPJpxWz != null) {
                requestMoneyActionListenerZPJpxWz.hideLoading();
            }
            if (StringsKt.equals("401", error.getMessage(), true) || StringsKt.equals("410", error.getMessage(), true)) {
                RequestMoneyActionListener requestMoneyActionListenerZPJpxWz2 = n1vNRFSd.zPJpxWz();
                if (requestMoneyActionListenerZPJpxWz2 != null) {
                    requestMoneyActionListenerZPJpxWz2.onError(RequestMoneyError.ERROR_401, "", this.aXYSYCVY);
                    return;
                }
                return;
            }
            RequestMoneyActionListener requestMoneyActionListenerZPJpxWz3 = n1vNRFSd.zPJpxWz();
            if (requestMoneyActionListenerZPJpxWz3 != null) {
                RequestMoneyError requestMoneyError = RequestMoneyError.OTHER;
                String alertMessage = error.getAlertMessage();
                requestMoneyActionListenerZPJpxWz3.onError(requestMoneyError, alertMessage != null ? alertMessage : "", this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[CollectRequestType.values().length];
            try {
                iArr[CollectRequestType.PAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CollectRequestType.DECLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CollectRequestType.MARK_AS_SPAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements ip.MY3jR.RFQ3AA8 {
        public final /* synthetic */ CollectRequestType aXYSYCVY;
        public final /* synthetic */ QChIE25g eszJ2B0a;

        public RFQ3AA8(QChIE25g qChIE25g, CollectRequestType collectRequestType) {
            this.eszJ2B0a = qChIE25g;
            this.aXYSYCVY = collectRequestType;
        }

        @Override // ip.MY3jR.RFQ3AA8
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            N1vNRFSd n1vNRFSd = N1vNRFSd.njNibPNp;
            RequestMoneyActionListener requestMoneyActionListenerZPJpxWz = n1vNRFSd.zPJpxWz();
            if (requestMoneyActionListenerZPJpxWz != null) {
                requestMoneyActionListenerZPJpxWz.hideLoading();
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) response;
            if (!aAnYcst.isSuccess()) {
                RequestMoneyActionListener requestMoneyActionListenerZPJpxWz2 = n1vNRFSd.zPJpxWz();
                if (requestMoneyActionListenerZPJpxWz2 != null) {
                    RequestMoneyError requestMoneyError = RequestMoneyError.OTHER;
                    String message = aAnYcst.getMessage();
                    Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
                    requestMoneyActionListenerZPJpxWz2.onError(requestMoneyError, message, this.aXYSYCVY);
                    return;
                }
                return;
            }
            String response2 = aAnYcst.getResponse();
            if (!StringsKt.equals("0", response2, true) && !StringsKt.equals("ZA", response2, true)) {
                RequestMoneyActionListener requestMoneyActionListenerZPJpxWz3 = n1vNRFSd.zPJpxWz();
                if (requestMoneyActionListenerZPJpxWz3 != null) {
                    RequestMoneyError requestMoneyError2 = RequestMoneyError.OTHER;
                    String message2 = aAnYcst.getMessage();
                    Intrinsics.checkNotNullExpressionValue(message2, "getMessage(...)");
                    requestMoneyActionListenerZPJpxWz3.onError(requestMoneyError2, message2, this.aXYSYCVY);
                    return;
                }
                return;
            }
            RequestMoneyActionListener requestMoneyActionListenerZPJpxWz4 = n1vNRFSd.zPJpxWz();
            if (requestMoneyActionListenerZPJpxWz4 != null) {
                String amount = this.eszJ2B0a.getAmount();
                Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
                String txnId = this.eszJ2B0a.getTxnId();
                Intrinsics.checkNotNullExpressionValue(txnId, "getTxnId(...)");
                requestMoneyActionListenerZPJpxWz4.onSuccess(new MTSDKPostPaymentResponse("", "", amount, "SUCCESS", System.currentTimeMillis(), null, null, null, this.eszJ2B0a.getNote(), txnId, null, null, null, null, false, null, null, null, false, null, null, 2096352, null));
            }
        }

        @Override // ip.MY3jR.RFQ3AA8
        public void onError(VolleyError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            N1vNRFSd n1vNRFSd = N1vNRFSd.njNibPNp;
            RequestMoneyActionListener requestMoneyActionListenerZPJpxWz = n1vNRFSd.zPJpxWz();
            if (requestMoneyActionListenerZPJpxWz != null) {
                requestMoneyActionListenerZPJpxWz.hideLoading();
            }
            if (StringsKt.equals("401", error.getMessage(), true) || StringsKt.equals("410", error.getMessage(), true)) {
                RequestMoneyActionListener requestMoneyActionListenerZPJpxWz2 = n1vNRFSd.zPJpxWz();
                if (requestMoneyActionListenerZPJpxWz2 != null) {
                    requestMoneyActionListenerZPJpxWz2.onError(RequestMoneyError.ERROR_401, "", this.aXYSYCVY);
                    return;
                }
                return;
            }
            RequestMoneyActionListener requestMoneyActionListenerZPJpxWz3 = n1vNRFSd.zPJpxWz();
            if (requestMoneyActionListenerZPJpxWz3 != null) {
                requestMoneyActionListenerZPJpxWz3.onError(RequestMoneyError.OTHER, "", this.aXYSYCVY);
            }
        }
    }

    public static final void mTWLV(Context context, ip.MY3jR.RFQ3AA8 rfq3aa8, VolleyError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) error;
        n1vNRFSd.setAlertMessage("Time out Error");
        n1vNRFSd.setUrl(LNd998w.O5Z56VT6.eszJ2B0a(context));
        rfq3aa8.onError(n1vNRFSd);
    }

    public static final void oZ7qYn(Context context, CollectRequestSource collectRequestSource, IJRPaytmDataModel iJRPaytmDataModel) {
        RequestMoneyListener requestMoneyListener = vo5p9AUA;
        if (requestMoneyListener != null) {
            requestMoneyListener.hideLoading();
        }
        if (!(iJRPaytmDataModel instanceof W7Cnq5)) {
            RequestMoneyListener requestMoneyListener2 = vo5p9AUA;
            if (requestMoneyListener2 != null) {
                requestMoneyListener2.onError(RequestMoneyError.NO_UPI_COMBINATION, "");
                return;
            }
            return;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) iJRPaytmDataModel;
        if (w7Cnq5.getGlobalError() != null && w7Cnq5.getGlobalError().getErrorList() != null && w7Cnq5.getGlobalError().getErrorList().size() > 0) {
            RequestMoneyListener requestMoneyListener3 = vo5p9AUA;
            if (requestMoneyListener3 != null) {
                RequestMoneyError requestMoneyError = RequestMoneyError.OTHER;
                String message = w7Cnq5.getGlobalError().getErrorList().get(0).getMessage();
                Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
                requestMoneyListener3.onError(requestMoneyError, message);
                return;
            }
            return;
        }
        if (w7Cnq5.getPaymentOptionList() == null || w7Cnq5.getPaymentOptionList().size() <= 0) {
            RequestMoneyListener requestMoneyListener4 = vo5p9AUA;
            if (requestMoneyListener4 != null) {
                requestMoneyListener4.onError(RequestMoneyError.NO_UPI_COMBINATION, "");
                return;
            }
            return;
        }
        for (W7Cnq5.N1vNRFSd n1vNRFSd : w7Cnq5.getPaymentOptionList()) {
            if (n1vNRFSd != null && n1vNRFSd.getDestinationPayment() != null && n1vNRFSd.getDestinationPayment().getPaymentType() != null && StringsKt.equals(n1vNRFSd.getDestinationPayment().getPaymentType(), "UPI", true)) {
                String displayName = n1vNRFSd.getDestinationPayment().getDisplayName();
                String vpaId = n1vNRFSd.getDestinationPayment().getVpaId();
                N1vNRFSd n1vNRFSd2 = njNibPNp;
                Intrinsics.checkNotNull(vpaId);
                n1vNRFSd2.rtsRj(context, displayName, vpaId, collectRequestSource);
                return;
            }
        }
        RequestMoneyListener requestMoneyListener5 = vo5p9AUA;
        if (requestMoneyListener5 != null) {
            requestMoneyListener5.onError(RequestMoneyError.NO_UPI_COMBINATION, "");
        }
    }

    public static final void rjljd6i(VolleyError volleyError) {
        RequestMoneyListener requestMoneyListener = vo5p9AUA;
        if (requestMoneyListener != null) {
            requestMoneyListener.hideLoading();
        }
        if ((volleyError != null ? volleyError.networkResponse : null) == null || !Gyx10a.ydGaB1bU(String.valueOf(volleyError.networkResponse.statusCode))) {
            RequestMoneyListener requestMoneyListener2 = vo5p9AUA;
            if (requestMoneyListener2 != null) {
                requestMoneyListener2.onError(RequestMoneyError.OTHER, "");
                return;
            }
            return;
        }
        RequestMoneyListener requestMoneyListener3 = vo5p9AUA;
        if (requestMoneyListener3 != null) {
            requestMoneyListener3.onError(RequestMoneyError.ERROR_401, "");
        }
    }

    public static final void yxejkub(ip.MY3jR.RFQ3AA8 rfq3aa8, Context context, IJRPaytmDataModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
        H8UuVVi h8UuVVi = (H8UuVVi) response;
        if (!StringsKt.equals(h8UuVVi.getStatus(), "FAILURE", true)) {
            rfq3aa8.eszJ2B0a(h8UuVVi);
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(h8UuVVi.getRespMessage());
        n1vNRFSd.setUrl(LNd998w.O5Z56VT6.eszJ2B0a(context));
        n1vNRFSd.setmErrorCode(h8UuVVi.getRespCode());
        rfq3aa8.onError(n1vNRFSd);
    }

    public final void dUI84(final Context context, String str, final CollectRequestSource collectRequestSource) {
        RequestMoneyListener requestMoneyListener = vo5p9AUA;
        if (requestMoneyListener != null) {
            requestMoneyListener.showLoading();
        }
        CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.GET;
        String strMTWLV = VVpVRy.mTWLV(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(strMTWLV, "getConsolidatePaymentInstUrl(...)");
        HicDZW.rjljd6i(HicDZW.eszJ2B0a, context, new U080F(methodType, strMTWLV, new W7Cnq5(), null, (HashMap) VVpVRy.yxejkub(context, str), null, new Response.Listener() { // from class: ro.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                N1vNRFSd.oZ7qYn(context, collectRequestSource, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: ro.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                N1vNRFSd.rjljd6i(volleyError);
            }
        }, null, 256, null), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 896, null);
    }

    public final void jAM6dcNA(Context context, QChIE25g qChIE25g, CollectRequestType collectRequestType) {
        RequestMoneyActionListener requestMoneyActionListener = gmzPK;
        if (requestMoneyActionListener != null) {
            requestMoneyActionListener.showLoading();
        }
        CollectPaymentModelClass collectPaymentModelClassAsrpyB = new CollectPaymentModelClass().asrpyB(qChIE25g);
        collectPaymentModelClassAsrpyB.jwHWK(true);
        net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().jNLC3lHE(context, collectPaymentModelClassAsrpyB);
        RequestMoneyActionListener requestMoneyActionListener2 = gmzPK;
        if (requestMoneyActionListener2 != null) {
            requestMoneyActionListener2.hideLoading();
        }
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_DESTROY)
    public final void onDestroy() {
        CJRCommonNetworkCall cJRCommonNetworkCall = zYD7SXW6;
        if (cJRCommonNetworkCall != null) {
            cJRCommonNetworkCall.cancelRequest();
        }
        pz7TsV = null;
        vo5p9AUA = null;
        gmzPK = null;
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_RESUME)
    public final void onResume() {
        if (xINpNt2d) {
            xINpNt2d = false;
            Context context = pz7TsV;
            if (context != null) {
                N1vNRFSd n1vNRFSd = njNibPNp;
                if (n1vNRFSd.uTIfLNK0(context)) {
                    MTRequestMoneyDetails mTRequestMoneyDetails = fdmP9GD;
                    CollectRequestSource collectRequestSource = null;
                    if (mTRequestMoneyDetails == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("reqMoneyDetails");
                        mTRequestMoneyDetails = null;
                    }
                    String mobileNumber = mTRequestMoneyDetails.getMobileNumber();
                    Intrinsics.checkNotNull(mobileNumber);
                    CollectRequestSource collectRequestSource2 = vskcqLTQ;
                    if (collectRequestSource2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("source");
                    } else {
                        collectRequestSource = collectRequestSource2;
                    }
                    n1vNRFSd.dUI84(context, mobileNumber, collectRequestSource);
                }
            }
        }
    }

    public final void osx7Pl0E(Context context, QChIE25g qChIE25g, CollectRequestType collectRequestType) {
        RequestMoneyActionListener requestMoneyActionListener = gmzPK;
        if (requestMoneyActionListener != null) {
            requestMoneyActionListener.showLoading();
        }
        Rn.MY3jR.eLbhX59K(context).rjljd6i(new AAnYcst(qChIE25g, collectRequestType), "", "", qChIE25g.getPayeeVa(), qChIE25g.getPayerVa(), qChIE25g.getAmount(), qChIE25g.getNote(), qChIE25g.getAmount(), qChIE25g.getTxnId(), "R", PaymentBankConstants.EXTRA_ALL_SLFD, "", qChIE25g.getPayerDefaultAccRefId(), qChIE25g.getPayerPspName());
    }

    public final void q1ORKN(RkdvoZ lifecycleOwner, Context context, RequestMoneyActionModel requestMoneyActionModel, CollectRequestSource source, CollectRequestType requestType, RequestMoneyActionListener listener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestMoneyActionModel, "requestMoneyActionModel");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        lifecycleOwner.getLifecycle().eszJ2B0a(this);
        QChIE25g qChIE25gQLLw0g = qLLw0g(requestMoneyActionModel);
        gmzPK = listener;
        vskcqLTQ = source;
        pz7TsV = context;
        CJRCommonNetworkCall cJRCommonNetworkCall = zYD7SXW6;
        if (cJRCommonNetworkCall != null) {
            cJRCommonNetworkCall.cancelRequest();
        }
        int i10 = MY3jR.eszJ2B0a[requestType.ordinal()];
        if (i10 == 1) {
            jAM6dcNA(context, qChIE25gQLLw0g, requestType);
        } else if (i10 == 2) {
            osx7Pl0E(context, qChIE25gQLLw0g, requestType);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            rJCQt16(context, qChIE25gQLLw0g, requestType);
        }
    }

    public final QChIE25g qLLw0g(RequestMoneyActionModel requestMoneyActionModel) {
        QChIE25g qChIE25g = new QChIE25g();
        qChIE25g.setPayeeName(requestMoneyActionModel.getPayeeName());
        qChIE25g.setPayeeVa(requestMoneyActionModel.getPayeeVa());
        qChIE25g.setAmount(requestMoneyActionModel.getAmount());
        qChIE25g.setTxnId(requestMoneyActionModel.getTxnId());
        qChIE25g.setNote(requestMoneyActionModel.getNote());
        qChIE25g.setPayerVa(requestMoneyActionModel.getPayerVA());
        return qChIE25g;
    }

    public final void rJCQt16(Context context, QChIE25g qChIE25g, CollectRequestType collectRequestType) {
        RequestMoneyActionListener requestMoneyActionListener = gmzPK;
        if (requestMoneyActionListener != null) {
            requestMoneyActionListener.showLoading();
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(qChIE25g, collectRequestType);
        String payeeVa = qChIE25g.getPayeeVa();
        Intrinsics.checkNotNullExpressionValue(payeeVa, "getPayeeVa(...)");
        String payerVa = qChIE25g.getPayerVa();
        Intrinsics.checkNotNullExpressionValue(payerVa, "getPayerVa(...)");
        String payeeName = qChIE25g.getPayeeName();
        Intrinsics.checkNotNullExpressionValue(payeeName, "getPayeeName(...)");
        String txnId = qChIE25g.getTxnId();
        Intrinsics.checkNotNullExpressionValue(txnId, "getTxnId(...)");
        uYRSwDm(context, rfq3aa8, "", payeeVa, payerVa, payeeName, PaymentBankConstants.EXTRA_ALL_SLFD, "", txnId, true);
    }

    public final boolean uTIfLNK0(Context context) {
        return Vj.MY3jR.rjljd6i(context, Vj.MY3jR.aXYSYCVY(context, null)).rjljd6i();
    }

    public final void uYRSwDm(final Context context, final ip.MY3jR.RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10) {
        if (Gyx10a.sVizei(context)) {
            new HashMap().put("screen_name", str6);
            CJRCommonNetworkCall.MethodType methodType = CJRCommonNetworkCall.MethodType.POST;
            String strAXYSYCVY = LNd998w.Bv3FS.aXYSYCVY();
            H8UuVVi h8UuVVi = new H8UuVVi();
            Map mapIvfTYNl = LNd998w.ivfTYNl(context);
            Intrinsics.checkNotNull(mapIvfTYNl, "null cannot be cast to non-null type java.util.HashMap<kotlin.String?, kotlin.String?>");
            HicDZW.rjljd6i(HicDZW.eszJ2B0a, context, new U080F(methodType, strAXYSYCVY, h8UuVVi, null, (HashMap) mapIvfTYNl, Gyx10a.eszJ2B0a.nyeBEo(LNd998w.O5Z56VT6.aXYSYCVY(context, str5, str2, str3, str4, str7, z10)), new Response.Listener() { // from class: ro.RFQ3AA8
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    N1vNRFSd.yxejkub(rfq3aa8, context, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: ro.LNd998w
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    N1vNRFSd.mTWLV(context, rfq3aa8, volleyError);
                }
            }, str), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, false, null, null, 896, null);
        }
    }

    public final RequestMoneyActionListener zPJpxWz() {
        return gmzPK;
    }

    public final void rtsRj(Context context, String str, String str2, CollectRequestSource collectRequestSource) {
    }
}
