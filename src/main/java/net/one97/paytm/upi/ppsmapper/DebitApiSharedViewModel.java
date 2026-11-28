package net.one97.paytm.upi.ppsmapper;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/upi/ppsmapper/DebitApiSharedViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "njNibPNp", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "setApp", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/pluginupi/common/model/transaction/CWlPQz9u;", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "_checkstatusResponse", "Landroidx/lifecycle/ZKBAd;", "gmzPK", "Landroidx/lifecycle/ZKBAd;", "getCheckstatusResponse", "()Landroidx/lifecycle/ZKBAd;", "checkstatusResponse", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebitApiSharedViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final ZKBAd checkstatusResponse;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Application app;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AfGFIA _checkstatusResponse;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebitApiSharedViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.app = app2;
        AfGFIA afGFIA = new AfGFIA();
        this._checkstatusResponse = afGFIA;
        this.checkstatusResponse = afGFIA;
    }
}
