package net.one97.paytm.profilecard.viewmodel;

import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\nJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/profilecard/viewmodel/ProfileCardViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "q621agW", "()Z", "value", "", "pRC4y", "(Z)V", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "wsnPLH", "()Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "flag", "n40GqHTQ", "", "hdY4U1I", "url", "mdZSo", "(Ljava/lang/String;)V", "njNibPNp", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "retryLiveData", "vo5p9AUA", "imageLoadLiveData", "gmzPK", "Z", "isTabVisible", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileCardViewModel extends Q5YIo {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public SingleEventLiveData retryLiveData = new SingleEventLiveData();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public SingleEventLiveData imageLoadLiveData = new SingleEventLiveData();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isTabVisible = true;

    /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
    public final SingleEventLiveData getImageLoadLiveData() {
        return this.imageLoadLiveData;
    }

    public final void mdZSo(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.imageLoadLiveData.setValue(url);
    }

    public final void n40GqHTQ(boolean flag) {
        this.retryLiveData.setValue(Boolean.valueOf(flag));
    }

    public final void pRC4y(boolean value) {
        this.isTabVisible = value;
    }

    /* JADX INFO: renamed from: q621agW, reason: from getter */
    public final boolean getIsTabVisible() {
        return this.isTabVisible;
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final SingleEventLiveData getRetryLiveData() {
        return this.retryLiveData;
    }
}
