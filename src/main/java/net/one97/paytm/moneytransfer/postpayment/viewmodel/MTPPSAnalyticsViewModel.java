package net.one97.paytm.moneytransfer.postpayment.viewmodel;

import Ae.AAnYcst;
import Jf.UjGBKKw;
import Vn.Bak36;
import Vn.GlDZha1l;
import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.app.Application;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.analytics.AnalyticsBaseViewModel;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import p524r4.HicDZW;
import wndzh.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b2\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0019J'\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJU\u0010&\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b&\u0010'J3\u0010(\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010%\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b(\u0010)JW\u0010*\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\b2\b\u0010%\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b*\u0010'JE\u0010,\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010%\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b,\u0010-JM\u0010/\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010%\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b/\u00100JC\u00101\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b1\u0010-J\r\u00102\u001a\u00020\b¢\u0006\u0004\b2\u00103JS\u00108\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\r2\b\u00106\u001a\u0004\u0018\u00010\b2\b\u00107\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\b¢\u0006\u0004\b;\u0010<J+\u0010?\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\b2\b\u0010=\u001a\u0004\u0018\u00010\b2\b\u0010>\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b?\u0010\u001fJ=\u0010B\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\b2\b\u0010=\u001a\u0004\u0018\u00010\b2\b\u0010>\u001a\u0004\u0018\u00010\b2\b\u0010@\u001a\u0004\u0018\u00010\b2\u0006\u0010A\u001a\u00020\r¢\u0006\u0004\bB\u0010CJc\u0010M\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020\b2\u0006\u0010G\u001a\u00020\b2\u0006\u0010H\u001a\u00020\r2\b\u0010I\u001a\u0004\u0018\u00010\b2\u0006\u0010J\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010D2\b\u0010L\u001a\u0004\u0018\u00010D¢\u0006\u0004\bM\u0010NJ1\u0010R\u001a\u00020\u00112\"\u0010Q\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0Oj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`P¢\u0006\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lnet/one97/paytm/moneytransfer/postpayment/viewmodel/MTPPSAnalyticsViewModel;", "Lnet/one97/paytm/cllibsdk/analytics/AnalyticsBaseViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;", "instrumentType", "", "hdY4U1I", "(Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;)Ljava/lang/String;", "txStatus", "txnTime", "", "isFailure", "errorCode", "correlationTxnId", "", "pYrsb", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "success", "selectedBank", "kHUok5hr", "(ZLjava/lang/String;)V", "n40GqHTQ", "()V", "bbHLTg0", "message", "screenName", "flow", "mdZSo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "paymentMode", "paymentCategory", "status", ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE, "pspName", "txnId", "znIff", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "p5ixf7A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "vZ7b2", "source", "i8UtiT", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "label5", "mO2eijT", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "zY0gbzI", "q621agW", "()Ljava/lang/String;", "statusCode", "isReqSent", "intErrorCode", "msg", "ueK9oLv", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "api", "fxjjp3L", "(Ljava/lang/String;)V", HicDZW.KEY_TXN_CATEGORY, "labelErrorCode", "hk3cm", "deeplink", "isPredefinedFlow", "vY04b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "pollCount", "userBucket", "strategy", "chatFaster", "apiStatus", "fallback", "timeTakenMs", "improvement", "wsnPLH", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "data", "t6NhO2", "(Ljava/util/HashMap;)V", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MTPPSAnalyticsViewModel extends AnalyticsBaseViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MTPPSAnalyticsViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
    }

    public static /* synthetic */ void pRC4y(MTPPSAnalyticsViewModel mTPPSAnalyticsViewModel, String str, String str2, String str3, int i10, Object obj) throws MY3jR {
        if ((i10 & 2) != 0) {
            str2 = GlDZha1l.eszJ2B0a.akPTh9t();
        }
        mTPPSAnalyticsViewModel.mdZSo(str, str2, str3);
    }

    public final void bbHLTg0() {
        getEventBuilder("sendScreenNameGA").screenName(getScreenName()).category(getCategory()).verticalId(q621agW()).send(getContext());
    }

    public final void fxjjp3L(String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        getEventBuilder("debit api hit").action(ZbNvtLI.eszJ2B0a.n2ENTW()).screenName(getScreenName()).verticalId(q621agW()).category(getCategory()).label(1, api).logMoneyTransferEvent(getContext());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String hdY4U1I(PaymentInstrumentItem instrumentType) {
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        String strOoeq5BJc = pYiNAdIe.ooeq5BJc();
        if (instrumentType == null) {
            return strOoeq5BJc;
        }
        String paymentType = instrumentType.getPaymentType();
        if (paymentType != null) {
            switch (paymentType.hashCode()) {
                case -1455030556:
                    if (paymentType.equals("UPI_NEW_INSTRUMENT_ADDITION")) {
                        return Intrinsics.areEqual(instrumentType.getAccountType(), "CREDIT") ? pYiNAdIe.bfpHpoJ8() : pYiNAdIe.wdKERGIE();
                    }
                    break;
                case -770941420:
                    if (paymentType.equals("UPI_RE_REGISTRATION")) {
                        return pYiNAdIe.mD4QhS();
                    }
                    break;
                case 84238:
                    if (paymentType.equals("UPI")) {
                        if (Intrinsics.areEqual(instrumentType.getPaymentMode(), "UPI_CC")) {
                            return pYiNAdIe.oW2zFm();
                        }
                        return Intrinsics.areEqual(instrumentType.getPaymentMode(), "UPI_LITE") ? pYiNAdIe.dzJzh() : "";
                    }
                    break;
                case 407411180:
                    if (paymentType.equals("UPI_ONBOARDING")) {
                        return pYiNAdIe.mNFYPs();
                    }
                    break;
            }
        }
        return pYiNAdIe.ooeq5BJc();
    }

    public final void hk3cm(String paymentMode, String txnCategory, String labelErrorCode) {
        getEventBuilder("Missing CTA").action(ZbNvtLI.eszJ2B0a.kV2yHPB()).screenName(getScreenName()).verticalId(q621agW()).category(getCategory()).label(1, paymentMode).label(2, txnCategory).label(5, labelErrorCode).logMoneyTransferEvent(getContext());
    }

    public final void i8UtiT(String paymentMode, String paymentCategory, String status, String source, String pspName, String txnId) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(status, "status");
        getEventBuilder("").action("pps_fallback_impression").screenName(getScreenName()).verticalId(q621agW()).category(getCategory()).label(1, paymentMode).label(2, paymentCategory).label(3, status).label(6, source).label(9, txnId).addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_3, pspName).send(getContext());
    }

    public final void kHUok5hr(boolean success, String selectedBank) {
        Intrinsics.checkNotNullParameter(selectedBank, "selectedBank");
        getEventBuilder("user clicks on check balance if txn fails due to insufficient funds").action(ZbNvtLI.eszJ2B0a.oHohqlH()).category(getCategory()).screenName(getScreenName()).label(1, success ? PYiNAdIe.eszJ2B0a.cU83J7() : PYiNAdIe.eszJ2B0a.rnzNQ()).label(2, selectedBank).label(6, getPayeeVPA()).value(getTxnAmount()).logMoneyTransferEvent(getContext());
    }

    public final void mO2eijT(String paymentMode, String paymentCategory, String status, String paymentType, String label5, String pspName, String txnId) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        getEventBuilder("Txn status terminal state").action("txn_status").screenName(getScreenName()).verticalId(q621agW()).category(getCategory()).label(1, paymentMode).label(2, paymentCategory).label(3, status).label(4, paymentType).label(5, label5).label(6, PostPaymentConstants.PPS_SOURCE_POSITION).label(9, txnId).addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_3, pspName).send(getContext());
    }

    public final void mdZSo(String message, String screenName, String flow) throws MY3jR {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        new CLlibHawkeyeEventBuilder().setCustomMessage(message).setScreenName(screenName).setFlow(flow).setVerticalId("TPAP_UPI").pushHawkEyeEvent(getContext());
    }

    public final void n40GqHTQ() {
        getEventBuilder("user clicks on Forgot PIN if txn fails due to wrong PIN").action(ZbNvtLI.eszJ2B0a.ir62bQQR()).category(getCategory()).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void p5ixf7A(String paymentMode, String paymentCategory, String pspName, String txnId) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        getEventBuilder("no internet").category(getCategory()).action("pps_no_internet_impression").screenName(getScreenName()).verticalId(q621agW()).label(1, paymentMode).label(2, paymentCategory).label(9, txnId).addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_3, pspName).send(getContext());
    }

    public final void pYrsb(String txStatus, String txnTime, boolean isFailure, String errorCode, String correlationTxnId) {
        Intrinsics.checkNotNullParameter(txStatus, "txStatus");
        Intrinsics.checkNotNullParameter(txnTime, "txnTime");
        AnalyticsEventBuilder analyticsEventBuilderLabel = getEventBuilder("payment confirmation screen opens").action(ZbNvtLI.eszJ2B0a.nY59h()).category(getCategory()).screenName(getScreenName()).label(1, txStatus).value(txnTime).label(6, getPayeeVPA());
        UjGBKKw.MY3jR mY3jRNyeBEo = UjGBKKw.nyeBEo(correlationTxnId);
        if (isFailure && errorCode != null) {
            if (StringsKt.isBlank(errorCode)) {
                errorCode = null;
            }
            if (errorCode != null) {
                analyticsEventBuilderLabel.label(2, errorCode);
            }
        }
        if (mY3jRNyeBEo != null) {
            analyticsEventBuilderLabel.label(3, mY3jRNyeBEo.eLbhX59K()).label(4, mY3jRNyeBEo.aXYSYCVY()).label(5, mY3jRNyeBEo.eszJ2B0a());
        }
        analyticsEventBuilderLabel.logMoneyTransferEvent(getContext());
    }

    public final String q621agW() {
        return "TPAP_UPI";
    }

    public final void t6NhO2(HashMap data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getEventBuilder("PollingResumed").action(ZbNvtLI.eszJ2B0a.wH5JEJI()).screenName(getScreenName()).verticalId(q621agW()).category(getCategory()).logMoneyTransferEvent(getContext());
    }

    public final void ueK9oLv(boolean isFailure, String paymentMode, String paymentCategory, String status, String statusCode, boolean isReqSent, String intErrorCode, String msg) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        getEventBuilder("debit api errored out").action(isFailure ? ZbNvtLI.eszJ2B0a.wes11E() : ZbNvtLI.eszJ2B0a.wvlgD()).screenName(getScreenName()).verticalId(q621agW()).category(getCategory()).label(1, paymentMode).label(2, paymentCategory).label(3, status).label(4, statusCode).label(5, String.valueOf(isReqSent)).label(6, intErrorCode).value(msg).logMoneyTransferEvent(getContext());
    }

    public final void vY04b(String paymentMode, String txnCategory, String labelErrorCode, String deeplink, boolean isPredefinedFlow) {
        String str;
        if (deeplink == null || deeplink.length() == 0) {
            str = "DEEPLINK_NULL_EMPTY";
        } else if (isPredefinedFlow && AAnYcst.eLbhX59K.contains(deeplink)) {
            str = "EXCLUDED_PREDEFINED_CTA";
        } else {
            str = AAnYcst.aXYSYCVY.contains(deeplink) ? "ACTION_NOT_SUPPORTED" : "";
        }
        getEventBuilder("Excluded CTA").action(ZbNvtLI.eszJ2B0a.zDYgPsj()).screenName(getScreenName()).verticalId(q621agW()).category(getCategory()).label(1, paymentMode).label(2, txnCategory).label(5, labelErrorCode).label(6, str).logMoneyTransferEvent(getContext());
    }

    public final void vZ7b2(String paymentMode, String paymentCategory, String status, String paymentType, String errorCode, String pspName, String screenName, String txnId) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        getEventBuilder("device locked").category(getCategory()).action("pps_device_lock").screenName(screenName).verticalId(q621agW()).label(1, paymentMode).label(2, paymentCategory).label(3, status).label(4, paymentType).label(5, errorCode).label(9, txnId).addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_3, pspName).send(getContext());
    }

    public final void wsnPLH(String status, String instrumentType, int pollCount, String userBucket, String strategy, boolean chatFaster, String apiStatus, boolean fallback, Integer timeTakenMs, Integer improvement) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(instrumentType, "instrumentType");
        Intrinsics.checkNotNullParameter(userBucket, "userBucket");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        AnalyticsEventBuilder analyticsEventBuilderValue = getEventBuilder("PPS PERF").action(ZbNvtLI.eszJ2B0a.dTBoa()).screenName(getScreenName()).verticalId(q621agW()).category(getCategory()).label(1, status).label(2, timeTakenMs != null ? timeTakenMs.toString() : null).label(3, userBucket).label(4, strategy).label(5, String.valueOf(pollCount)).label(6, apiStatus).value(improvement != null ? improvement.toString() : null);
        Bak36 bak36 = Bak36.eszJ2B0a;
        analyticsEventBuilderValue.addEvent(bak36.rtsRj(), String.valueOf(fallback)).addEvent(bak36.oyaOvpOs(), instrumentType).logMoneyTransferEvent(getContext());
    }

    public final void zY0gbzI(String paymentMode, String paymentCategory, String status, String paymentType, String label5, String pspName) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        getEventBuilder("user clicks on check balance").action(ZbNvtLI.eszJ2B0a.oHohqlH()).screenName(getScreenName()).verticalId(q621agW()).category(getCategory()).label(1, paymentMode).label(2, paymentCategory).label(3, status).label(4, paymentType).label(5, label5).addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_3, pspName).logMoneyTransferEvent(getContext());
    }

    public final void znIff(String paymentMode, String paymentCategory, String status, String paymentType, String errorCode, String pspName, String screenName, String txnId) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        getEventBuilder("screenshot taken").category(getCategory()).action("pps_screenshot_taken").screenName(screenName).verticalId(q621agW()).label(1, paymentMode).label(2, paymentCategory).label(3, status).label(4, paymentType).label(5, errorCode).label(9, txnId).addEvent(SDKConstants.EVENT_KEY_EVENT_VALUE_3, pspName).send(getContext());
    }
}
