package net.one97.paytm.flyout.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000e\u0010\tJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\rJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0011\u0010\tJ\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0015\u0010\tR\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0017¨\u0006\""}, d2 = {"Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutSharedViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/AfGFIA;", "", "q621agW", "()Landroidx/lifecycle/AfGFIA;", "isEnabled", "", "pRC4y", "(Z)V", "mdZSo", "isUpdated", "vY04b", "wsnPLH", "n40GqHTQ", "ueK9oLv", "()V", "hdY4U1I", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "appLockEnableLiveData", "vo5p9AUA", "imageUpdateLiveData", "gmzPK", "emailUpdateLiveData", "zYD7SXW6", "afterHomeSettleLiveData", "", "xINpNt2d", "tabSyncLiveData", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeftFlyoutSharedViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AfGFIA emailUpdateLiveData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AfGFIA appLockEnableLiveData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AfGFIA imageUpdateLiveData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AfGFIA tabSyncLiveData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AfGFIA afterHomeSettleLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeftFlyoutSharedViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.appLockEnableLiveData = new AfGFIA();
        this.imageUpdateLiveData = new AfGFIA();
        this.emailUpdateLiveData = new AfGFIA();
        this.afterHomeSettleLiveData = new AfGFIA();
        this.tabSyncLiveData = new AfGFIA();
    }

    /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
    public final AfGFIA getAfterHomeSettleLiveData() {
        return this.afterHomeSettleLiveData;
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final AfGFIA getImageUpdateLiveData() {
        return this.imageUpdateLiveData;
    }

    public final void n40GqHTQ(boolean isUpdated) {
        this.emailUpdateLiveData.setValue(Boolean.valueOf(isUpdated));
    }

    public final void pRC4y(boolean isEnabled) {
        this.appLockEnableLiveData.setValue(Boolean.valueOf(isEnabled));
    }

    /* JADX INFO: renamed from: q621agW, reason: from getter */
    public final AfGFIA getAppLockEnableLiveData() {
        return this.appLockEnableLiveData;
    }

    public final void ueK9oLv() {
        this.afterHomeSettleLiveData.setValue(Boolean.TRUE);
    }

    public final void vY04b(boolean isUpdated) {
        this.imageUpdateLiveData.setValue(Boolean.valueOf(isUpdated));
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final AfGFIA getEmailUpdateLiveData() {
        return this.emailUpdateLiveData;
    }
}
