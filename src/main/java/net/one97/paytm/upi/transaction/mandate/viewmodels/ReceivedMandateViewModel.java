package net.one97.paytm.upi.transaction.mandate.viewmodels;

import Ho.AAnYcst;
import Rn.MY3jR;
import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.transaction.mandate.utils.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001c\u0010\u000e\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR&\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/viewmodels/ReceivedMandateViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "njNibPNp", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "LHo/AAnYcst;", "kotlin.jvm.PlatformType", "vo5p9AUA", "LHo/AAnYcst;", "upiMandateRepository", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/upi/transaction/mandate/utils/GU39Hcg;", "", "", "gmzPK", "Landroidx/lifecycle/AfGFIA;", "_receivedMandateLiveData", "Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "zYD7SXW6", "Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "_commandLiveData", "", "xINpNt2d", "Z", "showBanner", "fdmP9GD", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReceivedMandateViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AfGFIA _receivedMandateLiveData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Application app;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AAnYcst upiMandateRepository;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean showBanner;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final JQAVH _commandLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReceivedMandateViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.app = app2;
        this.upiMandateRepository = MY3jR.aXYSYCVY(getApplication());
        this._receivedMandateLiveData = new AfGFIA();
        this._commandLiveData = new JQAVH();
        this.showBanner = true;
    }
}
