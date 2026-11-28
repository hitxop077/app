package net.one97.storefront.widgets.component.customviews;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.activity.FloatingInterstitialActivity;
import net.one97.storefront.view.activity.FloatingInterstitialLottieLoader;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.component.interstitial.InterstitialRenderDelay;
import net.one97.storefront.widgets.component.interstitial.InterstitialUniqueness;
import net.one97.storefront.widgets.viewmodel.InterStitialSharedViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFISView implements SFWidget {
    private FragmentActivity activity;
    private volatile boolean delayElapsed;
    private Intent intent;
    private final InterstitialRenderDelay interstitialRenderDelay;
    private volatile boolean preloadSucceeded;
    private final long renderDelayMs;
    private final Class<? extends Activity> targetActivityClass;

    public SFISView(FragmentActivity fragmentActivity, Class<? extends Activity> cls) {
        this(fragmentActivity, cls, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelPendingDelayedShow() {
        if (this.renderDelayMs > 0) {
            this.interstitialRenderDelay.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Item getItem() {
        if (this.intent.getSerializableExtra(SFConstants.ISV_AD_ITEM) instanceof Item) {
            return (Item) this.intent.getSerializableExtra(SFConstants.ISV_AD_ITEM);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preloadFloatingLottieAndShow$0(FragmentActivity fragmentActivity, com.airbnb.lottie.HicDZW hicDZW, String str) {
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        if (hicDZW == null) {
            onLottiePreloadFailed();
        } else {
            FloatingInterstitialLottieLoader.storePreload(str, hicDZW);
            onPreloadSucceeded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preloadFloatingLottieAndShow$1(FragmentActivity fragmentActivity) {
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        onLottiePreloadFailed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preloadFloatingLottieAndShow$2(Context context, final String str, final FragmentActivity fragmentActivity) {
        try {
            final com.airbnb.lottie.HicDZW hicDZWFetchCompositionSync = FloatingInterstitialLottieLoader.fetchCompositionSync(context, str);
            fragmentActivity.runOnUiThread(new Runnable() { // from class: net.one97.storefront.widgets.component.customviews.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$preloadFloatingLottieAndShow$0(fragmentActivity, hicDZWFetchCompositionSync, str);
                }
            });
        } catch (Throwable unused) {
            fragmentActivity.runOnUiThread(new Runnable() { // from class: net.one97.storefront.widgets.component.customviews.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$preloadFloatingLottieAndShow$1(fragmentActivity);
                }
            });
        }
    }

    private void launchInterstitialActivity() {
        SFUtils.INSTANCE.launchWhenResumed(this.activity, new Function0<Unit>() { // from class: net.one97.storefront.widgets.component.customviews.SFISView.2
            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                if (ImageUtility.isActivitydestroyed(SFISView.this.activity)) {
                    SFUtils.INSTANCE.fireCustomEventForSFPopup(SFISView.this.getItem(), SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.ACTIVITY_DESTROYED);
                    return null;
                }
                SFISView sFISView = SFISView.this;
                sFISView.setItemId(sFISView.activity, SFISView.this.intent.getSerializableExtra(SFConstants.ISV_AD_ITEM));
                if (SFISView.this.shouldBindLaunchHost()) {
                    FloatingInterstitialActivity.setLaunchHost(SFISView.this.activity);
                }
                SFISView.this.activity.startActivity(SFISView.this.intent);
                FragmentActivity fragmentActivity = SFISView.this.activity;
                int i10 = R.anim.sf_fade_in;
                fragmentActivity.overridePendingTransition(i10, i10);
                return null;
            }
        });
    }

    private void onLottiePreloadFailed() {
        cancelPendingDelayedShow();
        SFUtils sFUtils = SFUtils.INSTANCE;
        sFUtils.logEventToHawkeye(getItem(), "Failure Reason : Lottie download failed");
        sFUtils.fireCustomEventForSFPopup(getItem(), SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.IMAGE_LOADING_FAILED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRenderDelayElapsed() {
        this.delayElapsed = true;
        tryLaunchAfterDelayAndPreload();
    }

    private void preloadFloatingLottieAndShow() {
        final FragmentActivity fragmentActivity = this.activity;
        if (fragmentActivity == null) {
            return;
        }
        final String strResolveLottieUrl = resolveLottieUrl();
        final Context applicationContext = fragmentActivity.getApplicationContext();
        new Thread(new Runnable() { // from class: net.one97.storefront.widgets.component.customviews.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$preloadFloatingLottieAndShow$2(applicationContext, strResolveLottieUrl, fragmentActivity);
            }
        }).start();
    }

    private void preloadImageAndShow() {
        VVpVRy.zPJpxWz(this.activity).pIeOLUO0(this.intent.getStringExtra(SFConstants.ISV_IMG_URL)).gbFHS2(null, new B7.RFQ3AA8() { // from class: net.one97.storefront.widgets.component.customviews.SFISView.1
            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
                SFISView.this.cancelPendingDelayedShow();
                SFUtils sFUtils = SFUtils.INSTANCE;
                sFUtils.logEventToHawkeye(SFISView.this.getItem(), "Failure Reason : Image download failed");
                sFUtils.fireCustomEventForSFPopup(SFISView.this.getItem(), SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.IMAGE_LOADING_FAILED);
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                SFISView.this.onPreloadSucceeded();
            }
        });
    }

    private String resolveLottieUrl() {
        String stringExtra = this.intent.getStringExtra(SFConstants.ISV_LOTTIE_URL);
        if (!TextUtils.isEmpty(stringExtra)) {
            return stringExtra;
        }
        Item item = getItem();
        if (item != null) {
            return item.getVideoUrl();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldBindLaunchHost() {
        Class<? extends Activity> cls;
        return (this.intent == null || this.activity == null || (cls = this.targetActivityClass) == null || !FloatingInterstitialActivity.class.equals(cls) || this.intent.getBooleanExtra(SFConstants.ALLOW_INTERACTION, true)) ? false : true;
    }

    private boolean shouldPreloadFloatingLottie() {
        if (this.targetActivityClass != FloatingInterstitialActivity.class) {
            return false;
        }
        return !TextUtils.isEmpty(resolveLottieUrl());
    }

    private void tryLaunchAfterDelayAndPreload() {
        FragmentActivity fragmentActivity;
        if (this.interstitialRenderDelay.getCancelled() || !this.delayElapsed || !this.preloadSucceeded || (fragmentActivity = this.activity) == null || fragmentActivity.isFinishing() || this.activity.isDestroyed()) {
            return;
        }
        Item item = getItem();
        if (!InterstitialUniqueness.isUniqueWidget(this.activity, item != null ? item.getmId() : null)) {
            this.interstitialRenderDelay.cancel();
        } else {
            this.interstitialRenderDelay.complete();
            launchInterstitialActivity();
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void dismissWidget() {
        cancelPendingDelayedShow();
        Class<? extends Activity> cls = this.targetActivityClass;
        if (cls == null || this.activity == null || !FloatingInterstitialActivity.class.equals(cls)) {
            return;
        }
        FloatingInterstitialActivity.dismissForHost(this.activity);
    }

    public void onPreloadSucceeded() {
        if (this.interstitialRenderDelay.getCancelled()) {
            return;
        }
        if (this.renderDelayMs <= 0) {
            launchInterstitialActivity();
        } else {
            this.preloadSucceeded = true;
            tryLaunchAfterDelayAndPreload();
        }
    }

    public void putExtra(String str, Serializable serializable) {
        Intent intent = this.intent;
        if (intent != null) {
            intent.putExtra(str, serializable);
        }
    }

    public void putIntExtra(String str, int i10) {
        Intent intent = this.intent;
        if (intent != null) {
            intent.putExtra(str, i10);
        }
    }

    public void putStringExtra(String str, String str2) {
        Intent intent = this.intent;
        if (intent != null) {
            intent.putExtra(str, str2);
        }
    }

    public void setItemId(FragmentActivity fragmentActivity, Serializable serializable) {
        ((InterStitialSharedViewModel) new KpPYc30(fragmentActivity).eszJ2B0a(InterStitialSharedViewModel.class)).setItemId(serializable instanceof Item ? ((Item) serializable).getmId() : null);
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void showWidget(HashMap<String, Object> map) {
        FragmentActivity fragmentActivity = this.activity;
        if (fragmentActivity == null) {
            SFUtils sFUtils = SFUtils.INSTANCE;
            sFUtils.logEventToHawkeye(getItem(), "Failure Reason :Activity is null");
            sFUtils.fireCustomEventForSFPopup(getItem(), SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, "activity_null");
        } else {
            if (fragmentActivity.isFinishing() || this.activity.isDestroyed()) {
                SFUtils sFUtils2 = SFUtils.INSTANCE;
                sFUtils2.logEventToHawkeye(getItem(), "Failure Reason :Parent Activity is destroyed or finishing");
                sFUtils2.fireCustomEventForSFPopup(getItem(), SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.ACTIVITY_DESTROYED);
                return;
            }
            if (this.renderDelayMs > 0) {
                if (this.interstitialRenderDelay.getPending()) {
                    return;
                }
                this.delayElapsed = false;
                this.preloadSucceeded = false;
                if (!this.interstitialRenderDelay.schedule(this.activity, this.renderDelayMs, new Runnable() { // from class: net.one97.storefront.widgets.component.customviews.N1vNRFSd
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.onRenderDelayElapsed();
                    }
                })) {
                    return;
                }
            }
            startPreload();
        }
    }

    public void startPreload() {
        if (shouldPreloadFloatingLottie()) {
            preloadFloatingLottieAndShow();
        } else {
            preloadImageAndShow();
        }
    }

    public SFISView(FragmentActivity fragmentActivity, Class<? extends Activity> cls, long j10) {
        this.interstitialRenderDelay = new InterstitialRenderDelay();
        this.activity = fragmentActivity;
        this.targetActivityClass = cls;
        this.renderDelayMs = j10;
        this.intent = new Intent(fragmentActivity, cls);
    }

    public void putExtra(String str, boolean z10) {
        Intent intent = this.intent;
        if (intent != null) {
            intent.putExtra(str, z10);
        }
    }

    public void putExtra(String str, double d10) {
        Intent intent = this.intent;
        if (intent != null) {
            intent.putExtra(str, d10);
        }
    }

    public SFISView() {
        this.interstitialRenderDelay = new InterstitialRenderDelay();
        this.targetActivityClass = null;
        this.renderDelayMs = 0L;
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
    }
}
