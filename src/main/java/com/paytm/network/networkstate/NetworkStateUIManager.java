package com.paytm.network.networkstate;

import android.R;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.O5Z56VT6;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.network.NetworkState;
import com.paytm.network.speed.InternetSpeed11;
import com.paytm.network.utils.CJRAppUtility;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.NetworkStateUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001b\u0010\u000fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u0004\u0018\u00010 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0016\u0010$\u001a\u0004\u0018\u00010 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/paytm/network/networkstate/NetworkStateUIManager;", "Landroidx/lifecycle/LksRT6;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "showNoInternet", "showSlowInternet", "", "defaultUI", "", "initialDelay", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;ZZIJ)V", "", "showBackOnlineBanner", "()V", "Lcom/paytm/network/networkstate/NetworkStateBanner;", SFConstants.BANNER_TYPE, "handleBanner", "(Lcom/paytm/network/networkstate/NetworkStateBanner;)V", "showNoNetBanner", "showSlowNetBanner", "hideAllBanners", "onStart", "onResume", "onPause", "onStop", "onDestroy", "Landroidx/appcompat/app/AppCompatActivity;", "Z", "I", "J", "", RkpDetection.RKP_TAG, "Ljava/lang/String;", "fullClassName", "simpleClassName", "Landroid/view/ViewGroup;", "rootView", "Landroid/view/ViewGroup;", "slowNetBanner", "Lcom/paytm/network/networkstate/NetworkStateBanner;", "noNetBanner", "Landroidx/lifecycle/RNKsLmd;", "Lcom/paytm/network/NetworkState;", "networkChangeObserver", "Landroidx/lifecycle/RNKsLmd;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkStateUIManager implements LksRT6 {
    private final String TAG;
    private AppCompatActivity activity;
    private int defaultUI;
    private final String fullClassName;
    private long initialDelay;
    private final RNKsLmd networkChangeObserver;
    private NetworkStateBanner noNetBanner;
    private ViewGroup rootView;
    private boolean showNoInternet;
    private boolean showSlowInternet;
    private final String simpleClassName;
    private NetworkStateBanner slowNetBanner;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkState.values().length];
            try {
                iArr[NetworkState.EXCELLENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkState.GOOD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkState.MODERATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkState.POOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NetworkState.NO_INTERNET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NetworkStateUIManager(AppCompatActivity appCompatActivity, boolean z10, boolean z11, int i10, long j10) {
        View viewFindViewById;
        this.activity = appCompatActivity;
        this.showNoInternet = z10;
        this.showSlowInternet = z11;
        this.defaultUI = i10;
        this.initialDelay = j10;
        this.TAG = "NetworkState : NetworkStateUIManager";
        this.fullClassName = appCompatActivity != null ? appCompatActivity.getClass().getName() : null;
        AppCompatActivity appCompatActivity2 = this.activity;
        String simpleName = appCompatActivity2 != null ? appCompatActivity2.getClass().getSimpleName() : null;
        this.simpleClassName = simpleName;
        AppCompatActivity appCompatActivity3 = this.activity;
        this.rootView = (ViewGroup) ((appCompatActivity3 == null || (viewFindViewById = appCompatActivity3.findViewById(R.id.content)) == null) ? null : viewFindViewById.getRootView());
        this.showNoInternet = NetworkModule.isEnableNetworkBanner();
        this.showSlowInternet = false;
        this.defaultUI = NetworkModule.isOldNwBnr();
        this.initialDelay = NetworkModule.getNwSTBNRTime();
        AppCompatActivity appCompatActivity4 = this.activity;
        if (!CJRAppUtility.isNetworkAvailable(appCompatActivity4 != null ? appCompatActivity4.getApplicationContext() : null)) {
            InternetSpeed11.INSTANCE.getNETWORK_STATE().setValue(NetworkState.NO_INTERNET);
            NetworkStateUtils.INSTANCE.setAppLaunchedInNoInternet(true);
        }
        NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
        if (networkStateUtils.getHomeScreenPaused()) {
            networkStateUtils.setCurrentScreenName(simpleName == null ? "" : simpleName);
        }
        RNKsLmd rNKsLmd = new RNKsLmd() { // from class: com.paytm.network.networkstate.JQAVH
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                NetworkStateUIManager.networkChangeObserver$lambda$0(this.njNibPNp, (NetworkState) obj);
            }
        };
        this.networkChangeObserver = rNKsLmd;
        AppCompatActivity appCompatActivity5 = this.activity;
        if (appCompatActivity5 == null || !appCompatActivity5.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.STARTED)) {
            return;
        }
        InternetSpeed11.INSTANCE.getNETWORK_STATE().observeForever(rNKsLmd);
    }

    private final void handleBanner(final NetworkStateBanner banner) {
        if (banner != null) {
            banner.cancelDelayHandler();
        }
        if (banner != null) {
            banner.getRedBannerDisplayFinish();
        }
        if (banner != null) {
            if (!banner.isVisible()) {
                banner = null;
            }
            if (banner != null) {
                if (banner.getRedBannerDisplayFinish()) {
                    banner.showBackOnlineUI();
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.paytm.network.networkstate.Lx1jI
                        @Override // java.lang.Runnable
                        public final void run() {
                            banner.showBackOnlineUI();
                        }
                    }, 2500L);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideAllBanners() {
        NetworkStateBanner networkStateBanner = this.slowNetBanner;
        if (networkStateBanner != null) {
            networkStateBanner.hide();
        }
        NetworkStateBanner networkStateBanner2 = this.noNetBanner;
        if (networkStateBanner2 != null) {
            networkStateBanner2.hide();
        }
        NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
        networkStateUtils.setBannerVisible(false);
        networkStateUtils.setVisibleNWBnrType(-100);
        networkStateUtils.setOkClicked(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void networkChangeObserver$lambda$0(NetworkStateUIManager networkStateUIManager, NetworkState it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        int i10 = WhenMappings.$EnumSwitchMapping$0[it2.ordinal()];
        if (i10 == 1 || i10 == 2) {
            String str = networkStateUIManager.TAG;
            return;
        }
        if (i10 == 3 || i10 == 4) {
            networkStateUIManager.showSlowNetBanner();
            return;
        }
        if (i10 == 5) {
            networkStateUIManager.showNoNetBanner();
            return;
        }
        int i11 = networkStateUIManager.defaultUI;
        if (i11 >= 1 || i11 == -1 || i11 == -2) {
            networkStateUIManager.showBackOnlineBanner();
        } else {
            networkStateUIManager.hideAllBanners();
        }
    }

    private final void showBackOnlineBanner() {
        handleBanner(this.noNetBanner);
        handleBanner(this.slowNetBanner);
    }

    private final void showNoNetBanner() {
        ViewGroup viewGroup;
        NetworkStateUtils.INSTANCE.getBannerVisible();
        if (this.showNoInternet) {
            NetworkStateBanner networkStateBanner = this.noNetBanner;
            if (networkStateBanner != null) {
                networkStateBanner.enableDelayHandler();
            }
            if (this.noNetBanner == null && (viewGroup = this.rootView) != null) {
                this.noNetBanner = new NetworkStateBanner(viewGroup, BannerType.NO_INTERNET, this.simpleClassName, this.defaultUI, this.initialDelay);
            }
            NetworkStateBanner networkStateBanner2 = this.slowNetBanner;
            if (networkStateBanner2 != null) {
                networkStateBanner2.hide();
            }
            NetworkStateBanner networkStateBanner3 = this.noNetBanner;
            if (networkStateBanner3 == null || networkStateBanner3.isVisible()) {
                return;
            }
            NetworkStateBanner networkStateBanner4 = this.noNetBanner;
            if (networkStateBanner4 != null) {
                networkStateBanner4.show();
            }
            NetworkModule.getErrorListner().onLowInternet(NetworkStateConstants.ERROR_FLOW_NAME, NetworkStateConstants.ERROR_MSG_NO_NETWORK, this.simpleClassName);
        }
    }

    private final void showSlowNetBanner() {
        NetworkStateBanner networkStateBanner;
        O5Z56VT6 o5z56vt6EszJ2B0a;
        ViewGroup viewGroup;
        NetworkStateBanner networkStateBanner2 = this.noNetBanner;
        if (networkStateBanner2 != null) {
            networkStateBanner2.hide();
        }
        if (this.showSlowInternet) {
            if (this.slowNetBanner == null && (viewGroup = this.rootView) != null) {
                this.slowNetBanner = new NetworkStateBanner(viewGroup, BannerType.SLOW_INTERNET, this.simpleClassName, this.defaultUI, this.initialDelay);
            }
            if (CollectionsKt.contains(NetworkStateUIManagerKt.getSlowNetUIShownScreens(), this.fullClassName) || (networkStateBanner = this.slowNetBanner) == null || networkStateBanner.isVisible()) {
                return;
            }
            NetworkStateBanner networkStateBanner3 = this.slowNetBanner;
            if (networkStateBanner3 != null) {
                networkStateBanner3.show();
            }
            AppCompatActivity appCompatActivity = this.activity;
            if (appCompatActivity != null && (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(appCompatActivity)) != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new NetworkStateUIManager$showSlowNetBanner$2$1(this, null), 3, null);
            }
            NetworkModule.getErrorListner().onLowInternet(NetworkStateConstants.ERROR_FLOW_NAME, NetworkStateConstants.ERROR_MSG_LOW_NETWORK, this.simpleClassName);
            String str = this.fullClassName;
            if (str != null) {
                NetworkStateUIManagerKt.getSlowNetUIShownScreens().add(str);
            }
        }
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_DESTROY)
    public final void onDestroy() {
        NetworkStateBanner networkStateBanner = this.slowNetBanner;
        if (networkStateBanner != null) {
            networkStateBanner.cancel();
        }
        NetworkStateBanner networkStateBanner2 = this.noNetBanner;
        if (networkStateBanner2 != null) {
            networkStateBanner2.cancel();
        }
        this.activity = null;
        this.rootView = null;
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_PAUSE)
    public final void onPause() {
        NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
        Map<String, Boolean> activityStateMap = networkStateUtils.getActivityStateMap();
        String str = this.simpleClassName;
        if (str == null) {
            str = "";
        }
        activityStateMap.put(str, Boolean.TRUE);
        if ("AJRMainActivity".equals(this.simpleClassName)) {
            networkStateUtils.setHomeScreenPaused(true);
        }
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_RESUME)
    public final void onResume() {
        NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
        Map<String, Boolean> activityStateMap = networkStateUtils.getActivityStateMap();
        String str = this.simpleClassName;
        if (str == null) {
            str = "";
        }
        activityStateMap.put(str, Boolean.FALSE);
        if ("AJRMainActivity".equals(this.simpleClassName)) {
            networkStateUtils.setHomeScreenPaused(false);
            networkStateUtils.setCurrentScreenName("");
        }
        NetworkStateBanner networkStateBanner = this.noNetBanner;
        if (networkStateBanner != null) {
            networkStateBanner.collapseBannerIfOKPressed();
        }
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_START)
    public final void onStart() {
        InternetSpeed11.INSTANCE.getNETWORK_STATE().observeForever(this.networkChangeObserver);
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_STOP)
    public final void onStop() {
        InternetSpeed11.INSTANCE.getNETWORK_STATE().removeObserver(this.networkChangeObserver);
        NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
        if (networkStateUtils.getBannerVisible()) {
            return;
        }
        networkStateUtils.getActivityStateMap().clear();
    }

    public /* synthetic */ NetworkStateUIManager(AppCompatActivity appCompatActivity, boolean z10, boolean z11, int i10, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(appCompatActivity, (i11 & 2) != 0 ? true : z10, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? 0 : i10, (i11 & 16) != 0 ? SFMiYa.ANIM_VIEWPAGER_DELAY : j10);
    }
}
