package net.one97.paytm.upi.transaction.deeplink;

import Vn.Eu8HaRy;
import Vn.GlDZha1l;
import Vn.ZbNvtLI;
import android.app.Application;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.cllibsdk.analytics.AnalyticsBaseViewModel;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJI\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/upi/transaction/deeplink/IntentAnalyticsViewModel;", "Lnet/one97/paytm/cllibsdk/analytics/AnalyticsBaseViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "", "failureErrorCode", "payeeVPA", "pspName", "", "hdY4U1I", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "isFailure", "paymentMode", "paymentCategory", "status", "statusCode", "isReqSent", "intErrorCode", "wsnPLH", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "q621agW", "(Ljava/lang/String;)V", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IntentAnalyticsViewModel extends AnalyticsBaseViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntentAnalyticsViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
    }

    public final void hdY4U1I(String failureErrorCode, String payeeVPA, String pspName) {
        new AnalyticsEventBuilder("transaction status is failed and user clicks on back to merchant CTA").action(ZbNvtLI.eszJ2B0a.lWM5n()).category(getCategory()).screenName(GlDZha1l.eszJ2B0a.oqgjooY()).label(2, pspName).label(4, failureErrorCode).value(payeeVPA).logMoneyTransferEvent(getContext());
    }

    public final void q621agW(String pspName) {
        new AnalyticsEventBuilder("transaction status is failed and user clicks on okay").action(ZbNvtLI.eszJ2B0a.t8XH8()).category(Eu8HaRy.eszJ2B0a.egsKh()).label(2, pspName).screenName(GlDZha1l.eszJ2B0a.oqgjooY()).logMoneyTransferEvent(getContext());
    }

    public final void wsnPLH(boolean isFailure, String paymentMode, String paymentCategory, String status, String statusCode, boolean isReqSent, String intErrorCode) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        getEventBuilder("debit api errored out").action(isFailure ? ZbNvtLI.eszJ2B0a.wes11E() : ZbNvtLI.eszJ2B0a.wvlgD()).screenName(GlDZha1l.eszJ2B0a.oqgjooY()).category(Eu8HaRy.eszJ2B0a.egsKh()).label(1, paymentMode).label(2, SDKConstants.P2M).label(3, status).label(4, statusCode).label(5, String.valueOf(isReqSent)).label(6, intErrorCode).logMoneyTransferEvent(getContext());
    }
}
