package net.one97.paytm.cllibsdk.analytics;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u0004\u0018\u00010\bJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u0013\u001a\u00020\nJ\u0006\u0010\u0014\u001a\u00020\nJ\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/cllibsdk/analytics/AnalyticsBaseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "mContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "category", "", "screenName", "payeeVPA", "txnAmount", "getContext", "setCategory", "setScreenName", "setPayeeVPA", "setTxnAmount", "getCategory", "getScreenName", "getPayeeVPA", "getTxnAmount", "getEventBuilder", "Lnet/one97/paytm/cllibsdk/analytics/AnalyticsEventBuilder;", "eventDescription", "getTimeRange", PaytmDbTables$EventLogColumns.COLUMN_TIME, "", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AnalyticsBaseViewModel extends AndroidViewModel {
    private String category;
    private final WeakReference<Context> mContext;
    private String payeeVPA;
    private String screenName;
    private String txnAmount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsBaseViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.mContext = new WeakReference<>(getApplication().getApplicationContext());
    }

    public final String getCategory() {
        String str = this.category;
        return str == null ? "" : str;
    }

    public final Context getContext() {
        return this.mContext.get();
    }

    public final AnalyticsEventBuilder getEventBuilder(String eventDescription) {
        Intrinsics.checkNotNullParameter(eventDescription, "eventDescription");
        return new AnalyticsEventBuilder(eventDescription);
    }

    public final String getPayeeVPA() {
        String str = this.payeeVPA;
        return str == null ? "" : str;
    }

    public final String getScreenName() {
        String str = this.screenName;
        return str == null ? "" : str;
    }

    public final String getTimeRange(int time) {
        if (time >= 0 && time < 3) {
            return "0-2";
        }
        if (2 <= time && time < 5) {
            return "2-4";
        }
        if (4 <= time && time < 7) {
            return "4-6";
        }
        if (6 > time || time >= 9) {
            return (8 > time || time >= 11) ? "10+" : "8-10";
        }
        return "6-8";
    }

    public final String getTxnAmount() {
        String str = this.txnAmount;
        return str == null ? "" : str;
    }

    public final AnalyticsBaseViewModel setCategory(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.category = category;
        return this;
    }

    public final AnalyticsBaseViewModel setPayeeVPA(String payeeVPA) {
        Intrinsics.checkNotNullParameter(payeeVPA, "payeeVPA");
        this.payeeVPA = payeeVPA;
        return this;
    }

    public final AnalyticsBaseViewModel setScreenName(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.screenName = screenName;
        return this;
    }

    public final AnalyticsBaseViewModel setTxnAmount(String txnAmount) {
        Intrinsics.checkNotNullParameter(txnAmount, "txnAmount");
        this.txnAmount = txnAmount;
        return this;
    }
}
