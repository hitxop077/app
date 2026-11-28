package net.one97.paytm.moneytransfer.collect.viewmodel;

import Vn.GlDZha1l;
import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.app.Application;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.cllibsdk.analytics.AnalyticsBaseViewModel;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\rJ\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\rJ\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0011J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0011J\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u0011J\u0015\u0010 \u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0011J\u001d\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010\u001eJ\u001f\u0010$\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b&\u0010\u0011J\u001d\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b(\u0010%J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\rJ\u0015\u0010*\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b*\u0010\u0011J\u0015\u0010+\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b+\u0010\u0011J\u0015\u0010,\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b,\u0010\u0011J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\rJ'\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u000e2\b\b\u0002\u0010!\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105¨\u00069"}, d2 = {"Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestAnalyticsVM;", "Lnet/one97/paytm/cllibsdk/analytics/AnalyticsBaseViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "", PaytmDbTables$EventLogColumns.COLUMN_TIME, "", "vtWRdB6", "(J)V", "lRish", "q621agW", "()V", "", "numberOfRequest", "t6NhO2", "(Ljava/lang/String;)V", "pRC4y", "i8UtiT", "", "refreshSuccess", "xaBTL6e", "(Z)V", "mdZSo", "pspName", "ueK9oLv", "n40GqHTQ", "declineSuccess", "zY0gbzI", "(ZLjava/lang/String;)V", "vY04b", "wsnPLH", "blockSuccess", "fxjjp3L", "source", "hk3cm", "(Ljava/lang/String;Ljava/lang/String;)V", "vZ7b2", "reason", "p5ixf7A", "bbHLTg0", "mO2eijT", "kHUok5hr", "znIff", "pYrsb", "option", "lAA5v0F", "(Ljava/lang/String;ZLjava/lang/String;)V", "", "hdY4U1I", "()I", "njNibPNp", "J", "refreshRenderStartTime", "vo5p9AUA", "refreshRenderEndTime", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentRequestAnalyticsVM extends AnalyticsBaseViewModel {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public long refreshRenderStartTime;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public long refreshRenderEndTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentRequestAnalyticsVM(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
    }

    public static /* synthetic */ void lLajV96G(PaymentRequestAnalyticsVM paymentRequestAnalyticsVM, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        paymentRequestAnalyticsVM.lAA5v0F(str, z10, str2);
    }

    public final void bbHLTg0() {
        getEventBuilder("request pop up appears on home screen").category(getCategory()).action(ZbNvtLI.eszJ2B0a.nY59h()).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void fxjjp3L(boolean blockSuccess, String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user gets the status of block user").action(ZbNvtLI.eszJ2B0a.dsbDt()).category(getCategory()).screenName(getScreenName()).label(2, pspName).label(1, blockSuccess ? PYiNAdIe.eszJ2B0a.iE4eZC6() : PYiNAdIe.eszJ2B0a.hMhx42()).logMoneyTransferEvent(getContext());
    }

    public final int hdY4U1I() {
        return (int) ((this.refreshRenderStartTime - this.refreshRenderEndTime) / ((long) 1000));
    }

    public final void hk3cm(String source, String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("bottomsheet opens after clicking on decline").category(getCategory()).action(ZbNvtLI.eszJ2B0a.nsbqqBZ()).screenName(getScreenName()).label(1, source).label(2, pspName).logMoneyTransferEvent(getContext());
    }

    public final void i8UtiT() {
        getEventBuilder("user clicks on refresh").category(getCategory()).action(ZbNvtLI.eszJ2B0a.z7TeL()).value(getTimeRange(hdY4U1I())).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void kHUok5hr(String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user declines payment").category(getCategory()).action(ZbNvtLI.eszJ2B0a.ixjriGg()).label(2, pspName).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void lAA5v0F(String option, boolean blockSuccess, String pspName) {
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        AnalyticsEventBuilder analyticsEventBuilderLabel = getEventBuilder("user selects decline, block or cancel").category(getCategory()).action(ZbNvtLI.eszJ2B0a.pRUK4fGj()).screenName(GlDZha1l.eszJ2B0a.hOK23P5()).label(1, option).label(2, pspName);
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        if (Intrinsics.areEqual(option, pYiNAdIe.jmqgT())) {
            analyticsEventBuilderLabel.label(2, blockSuccess ? pYiNAdIe.nOIUVv() : pYiNAdIe.hMhx42());
        }
        analyticsEventBuilderLabel.logMoneyTransferEvent(getContext());
    }

    public final void lRish(long time) {
        if (this.refreshRenderEndTime == 0) {
            this.refreshRenderEndTime = time;
        }
    }

    public final void mO2eijT(String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user clicks on pay in pop up").category(getCategory()).action(ZbNvtLI.eszJ2B0a.f9mKYivh()).label(6, getPayeeVPA()).label(2, pspName).value(getTxnAmount()).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void mdZSo() {
        getEventBuilder("user clicked on blocked users").category(getCategory()).action(ZbNvtLI.eszJ2B0a.ne1sMd()).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void n40GqHTQ(String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user clicked on decline payment").category(getCategory()).action(ZbNvtLI.eszJ2B0a.xAA2Jx()).label(2, pspName).value(getTxnAmount()).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void p5ixf7A(String reason, String pspName) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user selects reason for decline").category(getCategory()).action(ZbNvtLI.eszJ2B0a.glytO0()).label(1, reason).label(2, pspName).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void pRC4y() {
        getEventBuilder("user clicks on back arrow").category(getCategory()).action(ZbNvtLI.eszJ2B0a.fUfd7vJ2()).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void pYrsb() {
        getEventBuilder("merchant_block_bottomsheet bottomsheet opens").category(getCategory()).action(ZbNvtLI.eszJ2B0a.nY59h()).screenName(GlDZha1l.eszJ2B0a.hOK23P5()).logMoneyTransferEvent(getContext());
    }

    public final void q621agW() {
        this.refreshRenderStartTime = 0L;
        this.refreshRenderEndTime = 0L;
    }

    public final void t6NhO2(String numberOfRequest) {
        getEventBuilder("user lands on payment requests page").category(getCategory()).action(ZbNvtLI.eszJ2B0a.nY59h()).screenName(getScreenName()).value(numberOfRequest).label(6, getPayeeVPA()).logMoneyTransferEvent(getContext());
    }

    public final void ueK9oLv(String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user clicked on pay").category(getCategory()).action(ZbNvtLI.eszJ2B0a.f9mKYivh()).label(2, pspName).label(6, getPayeeVPA()).value(getTxnAmount()).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void vY04b(String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user clicks on the three dots menu").category(getCategory()).action(ZbNvtLI.eszJ2B0a.nyKK2WYF()).label(2, pspName).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void vZ7b2(String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user closes bottomsheet").category(getCategory()).action(ZbNvtLI.eszJ2B0a.lcRYGw()).label(2, pspName).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void vtWRdB6(long time) {
        if (this.refreshRenderStartTime == 0) {
            this.refreshRenderStartTime = time;
        }
    }

    public final void wsnPLH(String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user clicks on - block this user from dropdown").category(getCategory()).action(ZbNvtLI.eszJ2B0a.ief2ij4()).label(6, getPayeeVPA()).label(2, pspName).value(getTxnAmount()).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void xaBTL6e(boolean refreshSuccess) {
        getEventBuilder("user gets the status of refresh").action(ZbNvtLI.eszJ2B0a.knMGM4()).category(getCategory()).screenName(getScreenName()).label(1, refreshSuccess ? "refresh_success" : "refresh_failed").logMoneyTransferEvent(getContext());
    }

    public final void zY0gbzI(boolean declineSuccess, String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user gets the status of decline").action(ZbNvtLI.eszJ2B0a.vl34YdT()).category(getCategory()).screenName(getScreenName()).label(2, pspName).label(1, declineSuccess ? PYiNAdIe.eszJ2B0a.xc5ULU() : PYiNAdIe.eszJ2B0a.kFvPnlm()).logMoneyTransferEvent(getContext());
    }

    public final void znIff(String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user blocks merchant").category(getCategory()).action(ZbNvtLI.eszJ2B0a.matvl()).label(6, getPayeeVPA()).label(2, pspName).value(getTxnAmount()).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }
}
