package net.one97.paytm.flyout.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.view.viewmodel.SingleEventLiveData;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\fJ\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b0\u0012¢\u0006\u0004\b\u001d\u0010\u0015J!\u0010 \u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b \u0010!J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\r¢\u0006\u0004\b\"\u0010\u000fJ\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\fJ\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060%¢\u0006\u0004\b&\u0010'J\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b(\u0010\u0015J\u0015\u0010)\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\fJ\u0015\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b-\u0010\u0015R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R,\u00105\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b0\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u001c0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010/R\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00102R\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00102R\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00102R\u0016\u0010@\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "pRC4y", "()Z", "value", "", "t6NhO2", "(Z)V", "Landroidx/lifecycle/AfGFIA;", "q621agW", "()Landroidx/lifecycle/AfGFIA;", "flag", "vZ7b2", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "", "wsnPLH", "()Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "id", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "hk3cm", "(ILnet/one97/storefront/widgets/callback/CustomAction;)V", "Lkotlin/Pair;", "", "n40GqHTQ", "screenName", "verticalName", "bbHLTg0", "(Ljava/lang/String;Ljava/lang/String;)V", "vY04b", "isFlyoutOpen", "pYrsb", "Landroidx/lifecycle/ZKBAd;", "mdZSo", "()Landroidx/lifecycle/ZKBAd;", "hdY4U1I", "i8UtiT", "color", "znIff", "(I)V", "ueK9oLv", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "fetchRefreshResponseLiveData", "vo5p9AUA", "Lnet/one97/storefront/view/viewmodel/SingleEventLiveData;", "flyoutItemClickLiveData", "gmzPK", "pulseParamsLiveData", "zYD7SXW6", "updateStorefrontUiVersion", "xINpNt2d", "isFlyoutOpenLiveData", "fdmP9GD", "backButtonLiveData", "vskcqLTQ", "statusBarColorLiveData", "pz7TsV", "Z", "isTabVisible", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeftFlyoutViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public SingleEventLiveData backButtonLiveData;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public SingleEventLiveData pulseParamsLiveData;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AfGFIA fetchRefreshResponseLiveData;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isTabVisible;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public SingleEventLiveData flyoutItemClickLiveData;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public SingleEventLiveData statusBarColorLiveData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public SingleEventLiveData isFlyoutOpenLiveData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AfGFIA updateStorefrontUiVersion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeftFlyoutViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.fetchRefreshResponseLiveData = new AfGFIA();
        this.flyoutItemClickLiveData = new SingleEventLiveData();
        this.pulseParamsLiveData = new SingleEventLiveData();
        this.updateStorefrontUiVersion = new AfGFIA();
        this.isFlyoutOpenLiveData = new SingleEventLiveData();
        this.backButtonLiveData = new SingleEventLiveData();
        this.statusBarColorLiveData = new SingleEventLiveData();
        this.isTabVisible = true;
    }

    public static /* synthetic */ void p5ixf7A(LeftFlyoutViewModel leftFlyoutViewModel, int i10, CustomAction customAction, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            customAction = null;
        }
        leftFlyoutViewModel.hk3cm(i10, customAction);
    }

    public final void bbHLTg0(String screenName, String verticalName) {
        this.pulseParamsLiveData.setValue(new Pair(screenName, verticalName));
    }

    /* JADX INFO: renamed from: hdY4U1I, reason: from getter */
    public final SingleEventLiveData getBackButtonLiveData() {
        return this.backButtonLiveData;
    }

    public final void hk3cm(int id2, CustomAction customAction) {
        ISFContainerDataProvider isfContainerDataProvider;
        ITooltipManager tooltipManager;
        if (customAction != null && (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) != null && (tooltipManager = isfContainerDataProvider.getTooltipManager()) != null) {
            tooltipManager.resetWalkthroughFromVertical();
        }
        this.flyoutItemClickLiveData.setValue(Integer.valueOf(id2));
    }

    public final void i8UtiT(boolean flag) {
        this.backButtonLiveData.setValue(Boolean.valueOf(flag));
    }

    public final ZKBAd mdZSo() {
        return this.isFlyoutOpenLiveData;
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final SingleEventLiveData getPulseParamsLiveData() {
        return this.pulseParamsLiveData;
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final boolean getIsTabVisible() {
        return this.isTabVisible;
    }

    public final void pYrsb(boolean isFlyoutOpen) {
        this.isFlyoutOpenLiveData.setValue(Boolean.valueOf(isFlyoutOpen));
    }

    /* JADX INFO: renamed from: q621agW, reason: from getter */
    public final AfGFIA getFetchRefreshResponseLiveData() {
        return this.fetchRefreshResponseLiveData;
    }

    public final void t6NhO2(boolean value) {
        this.isTabVisible = value;
    }

    /* JADX INFO: renamed from: ueK9oLv, reason: from getter */
    public final SingleEventLiveData getStatusBarColorLiveData() {
        return this.statusBarColorLiveData;
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final AfGFIA getUpdateStorefrontUiVersion() {
        return this.updateStorefrontUiVersion;
    }

    public final void vZ7b2(boolean flag) {
        this.fetchRefreshResponseLiveData.setValue(Boolean.valueOf(flag));
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final SingleEventLiveData getFlyoutItemClickLiveData() {
        return this.flyoutItemClickLiveData;
    }

    public final void znIff(int color) {
        this.statusBarColorLiveData.setValue(Integer.valueOf(color));
    }
}
