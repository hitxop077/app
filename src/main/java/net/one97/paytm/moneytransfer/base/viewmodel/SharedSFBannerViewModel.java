package net.one97.paytm.moneytransfer.base.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/moneytransfer/base/viewmodel/SharedSFBannerViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", CJRConstants.APP, "<init>", "(Landroid/app/Application;)V", "", "isShown", "", "q621agW", "(Z)V", "Landroidx/lifecycle/AfGFIA;", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "bannerShownLivedata", "Landroidx/lifecycle/ZKBAd;", "vo5p9AUA", "Landroidx/lifecycle/ZKBAd;", "hdY4U1I", "()Landroidx/lifecycle/ZKBAd;", "isBannerShown", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SharedSFBannerViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final AfGFIA bannerShownLivedata;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final ZKBAd isBannerShown;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedSFBannerViewModel(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        AfGFIA afGFIA = new AfGFIA();
        this.bannerShownLivedata = afGFIA;
        this.isBannerShown = afGFIA;
    }

    /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
    public final ZKBAd getIsBannerShown() {
        return this.isBannerShown;
    }

    public final void q621agW(boolean isShown) {
        this.bannerShownLivedata.postValue(Boolean.valueOf(isShown));
    }
}
