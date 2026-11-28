package net.one97.paytm.moneytransfer.eas.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas.viewmodel.PTLViewModel;
import p349lb.MY3jR;
import p349lb.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR(\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/viewmodel/PTLViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "", "njNibPNp", "Ljava/util/List;", "lastTxnSeriesForAnalytics", "vo5p9AUA", "Ljava/lang/String;", "selectedBankName", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "gmzPK", "Ljava/util/concurrent/ConcurrentHashMap;", "instrumentPtlRuleKeyMap", "Llb/MY3jR;", "zYD7SXW6", "Llb/MY3jR;", "mutex", "Landroidx/lifecycle/AfGFIA;", "xINpNt2d", "Landroidx/lifecycle/AfGFIA;", "fireEventLiveData", "fdmP9GD", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PTLViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final ConcurrentHashMap instrumentPtlRuleKeyMap;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final List lastTxnSeriesForAnalytics;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String selectedBankName;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final AfGFIA fireEventLiveData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final MY3jR mutex;
    public static final int vskcqLTQ = 8;
    public static final String pz7TsV = "PTLViewModel";
    public static final Lazy dNE3s = LazyKt.lazy(new Function0() { // from class: df.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PTLViewModel.vY04b();
        }
    });
    public static final Lazy i2VlO = LazyKt.lazy(new Function0() { // from class: df.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PTLViewModel.vZ7b2();
        }
    });
    public static final Lazy zigsCJW = LazyKt.lazy(new Function0() { // from class: df.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PTLViewModel.ueK9oLv();
        }
    });
    public static final Lazy ca3iT = LazyKt.lazy(new Function0() { // from class: df.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PTLViewModel.n40GqHTQ();
        }
    });
    public static final Lazy bBHqyf = LazyKt.lazy(new Function0() { // from class: df.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PTLViewModel.i8UtiT();
        }
    });

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PTLViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.lastTxnSeriesForAnalytics = new ArrayList();
        this.selectedBankName = "";
        this.instrumentPtlRuleKeyMap = new ConcurrentHashMap();
        this.mutex = W7Cnq5.aXYSYCVY(false, 1, null);
        this.fireEventLiveData = new AfGFIA();
    }

    public static final String i8UtiT() {
        return "TXN_ERROR_CODE_SERIES";
    }

    public static final String n40GqHTQ() {
        return "LAST_TXN_AMOUNT";
    }

    public static final String ueK9oLv() {
        return "RULES_MATCHED";
    }

    public static final String vY04b() {
        return "RULE_ERROR_CODE_SERIES";
    }

    public static final String vZ7b2() {
        return "USER_ENTERED_AMOUNT";
    }
}
