package net.one97.paytm.moneytransfer.collect.viewmodel;

import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.app.Application;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.cllibsdk.analytics.AnalyticsBaseViewModel;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"¨\u0006&"}, d2 = {"Lnet/one97/paytm/moneytransfer/collect/viewmodel/RequestBlockedAnalyticsVM;", "Lnet/one97/paytm/cllibsdk/analytics/AnalyticsBaseViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "", "hdY4U1I", "()I", "", PaytmDbTables$EventLogColumns.COLUMN_TIME, "", "i8UtiT", "(J)V", "vY04b", "q621agW", "()V", "usersCount", "wsnPLH", "(I)V", "mdZSo", "", "refreshSuccess", "ueK9oLv", "(Z)V", "", "unblockedPayeeVPA", "pspName", "pRC4y", "(Ljava/lang/String;Ljava/lang/String;)V", "unblockSuccess", "n40GqHTQ", "(ZLjava/lang/String;)V", "njNibPNp", "J", "refreshRenderStartTime", "vo5p9AUA", "refreshRenderEndTime", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestBlockedAnalyticsVM extends AnalyticsBaseViewModel {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public long refreshRenderStartTime;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public long refreshRenderEndTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestBlockedAnalyticsVM(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
    }

    private final int hdY4U1I() {
        return (int) ((this.refreshRenderStartTime - this.refreshRenderEndTime) / ((long) 1000));
    }

    public final void i8UtiT(long time) {
        if (this.refreshRenderStartTime == 0) {
            this.refreshRenderStartTime = time;
        }
    }

    public final void mdZSo() {
        getEventBuilder("user clicks on refresh").category(getCategory()).action(ZbNvtLI.eszJ2B0a.z7TeL()).value(getTimeRange(hdY4U1I())).screenName(getScreenName()).logMoneyTransferEvent(getContext());
    }

    public final void n40GqHTQ(boolean unblockSuccess, String pspName) {
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("user gets the status of unblock").action(ZbNvtLI.eszJ2B0a.qDCNjkJ()).category(getCategory()).screenName(getScreenName()).label(1, unblockSuccess ? PYiNAdIe.eszJ2B0a.vAKHjpr() : PYiNAdIe.eszJ2B0a.na06KTua()).label(2, pspName).logMoneyTransferEvent(getContext());
    }

    public final void pRC4y(String unblockedPayeeVPA, String pspName) {
        Intrinsics.checkNotNullParameter(unblockedPayeeVPA, "unblockedPayeeVPA");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        getEventBuilder("clicks on unblock").action(ZbNvtLI.eszJ2B0a.rYNpbJ()).category(getCategory()).screenName(getScreenName()).label(6, unblockedPayeeVPA).label(2, pspName).logMoneyTransferEvent(getContext());
    }

    public final void q621agW() {
        this.refreshRenderStartTime = 0L;
        this.refreshRenderEndTime = 0L;
    }

    public final void ueK9oLv(boolean refreshSuccess) {
        getEventBuilder("user gets the status of refresh").action(ZbNvtLI.eszJ2B0a.knMGM4()).category(getCategory()).screenName(getScreenName()).label(1, refreshSuccess ? "refresh_success" : "refresh_failed").logMoneyTransferEvent(getContext());
    }

    public final void vY04b(long time) {
        if (this.refreshRenderEndTime == 0) {
            this.refreshRenderEndTime = time;
        }
    }

    public final void wsnPLH(int usersCount) {
        getEventBuilder("blocked users list shown").category(getCategory()).action(ZbNvtLI.eszJ2B0a.nY59h()).screenName(getScreenName()).value(String.valueOf(usersCount)).label(6, getPayeeVPA()).logMoneyTransferEvent(getContext());
    }
}
