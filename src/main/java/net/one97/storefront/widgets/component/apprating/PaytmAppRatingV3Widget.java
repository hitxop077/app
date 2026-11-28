package net.one97.storefront.widgets.component.apprating;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGTMConstants;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingV3Dialog;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 T2\u00020\u0001:\u0001TB_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u001b2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u00020\u001b2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J%\u00103\u001a\u00020\u001b2\u0014\u00102\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u000201\u0018\u000100H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001bH\u0016¢\u0006\u0004\b5\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b:\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010AR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010>\u001a\u0004\bB\u0010@R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\bC\u0010@R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\bG\u0010=R\u0016\u0010H\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010>R\u0016\u0010I\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010>R\u0018\u0010J\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010>R\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/PaytmAppRatingV3Widget;", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lnet/one97/storefront/widgets/component/apprating/RATING_WIDGET_TYPE;", "type", "", "thankYouExpireTime", "", SFConstants.RATING_API_URL, "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "googlePlayStoreRatingDeeplink", "googlePlayStoreDeeplink", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "renderDelayMs", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/storefront/widgets/component/apprating/RATING_WIDGET_TYPE;JLjava/lang/String;Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/widgets/callback/CustomAction;J)V", "resolveDisplayType", "()Lnet/one97/storefront/widgets/component/apprating/RATING_WIDGET_TYPE;", "key", "gtmLong", "(Ljava/lang/String;)J", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "viewModel", "Lkotlin/Function0;", "", "onFire", "scheduleDelayedShow", "(Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;Lkotlin/jvm/functions/Function0;)V", "", "removeObserver", "cancelPendingShow", "(Z)V", "clearRenderDelayObserver", "()V", "resolvedType", "displayForType", "(Lnet/one97/storefront/widgets/component/apprating/RATING_WIDGET_TYPE;Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "showV3Dialog", "(Landroidx/fragment/app/FragmentManager;)V", "Lnet/one97/storefront/widgets/blueprints/SFWidget$DismissListener;", "dismissListener", "setOnDismissListener", "(Lnet/one97/storefront/widgets/blueprints/SFWidget$DismissListener;)V", "Ljava/util/HashMap;", "", "queryMap", "showWidget", "(Ljava/util/HashMap;)V", "dismissWidget", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "Lnet/one97/storefront/widgets/component/apprating/RATING_WIDGET_TYPE;", "getType", "J", "getThankYouExpireTime", "()J", "Ljava/lang/String;", "getRatingApiUrl", "()Ljava/lang/String;", "Lnet/one97/storefront/modal/sfcommon/View;", "getGooglePlayStoreRatingDeeplink", "getGooglePlayStoreDeeplink", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "getRenderDelayMs", "vertical", "mVerticalKey", "transactionDetail", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "pendingShowRunnable", "Ljava/lang/Runnable;", "Landroidx/lifecycle/N1vNRFSd;", "renderDelayLifecycleObserver", "Landroidx/lifecycle/N1vNRFSd;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmAppRatingV3Widget implements SFWidget {
    private final FragmentActivity activity;
    private final CustomAction customAction;
    private final String googlePlayStoreDeeplink;
    private final String googlePlayStoreRatingDeeplink;
    private String mVerticalKey;
    private final Handler mainHandler;
    private Runnable pendingShowRunnable;
    private final String ratingApiUrl;
    private androidx.lifecycle.N1vNRFSd renderDelayLifecycleObserver;
    private final long renderDelayMs;
    private final long thankYouExpireTime;
    private String transactionDetail;
    private final RATING_WIDGET_TYPE type;
    private String vertical;
    private final View view;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = "PaytmAppRatingV3Widget";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/PaytmAppRatingV3Widget$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "promoteNestedProperties", "", "properties", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void promoteNestedProperties(SFJsonObject properties) {
            if (properties == null) {
                return;
            }
            if (!properties.containsKey(RatingViewModel.KEY_SHOW_IN_APP_RATING)) {
                SFJsonObject jsonObject = properties.getJsonObject("display_config");
                boolean booleanWithDefValue = true;
                if (jsonObject != null && jsonObject.containsKey(RatingViewModel.KEY_SHOW_IN_APP_RATING)) {
                    booleanWithDefValue = jsonObject.getBooleanWithDefValue(RatingViewModel.KEY_SHOW_IN_APP_RATING, true);
                }
                properties.put(RatingViewModel.KEY_SHOW_IN_APP_RATING, Boolean.valueOf(booleanWithDefValue));
            }
            SFJsonObject jsonObject2 = properties.getJsonObject("display_config");
            if (jsonObject2 == null || properties.containsKey(SFConstants.KEY_RENDER_DELAY) || !jsonObject2.containsKey(SFConstants.KEY_RENDER_DELAY)) {
                return;
            }
            properties.put(SFConstants.KEY_RENDER_DELAY, Integer.valueOf(jsonObject2.getInt(SFConstants.KEY_RENDER_DELAY)));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RATING_WIDGET_TYPE.values().length];
            try {
                iArr[RATING_WIDGET_TYPE.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RATING_WIDGET_TYPE.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PaytmAppRatingV3Widget(FragmentActivity activity, RATING_WIDGET_TYPE type, long j10, String ratingApiUrl, View view, String str, String str2, CustomAction customAction, long j11) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ratingApiUrl, "ratingApiUrl");
        this.activity = activity;
        this.type = type;
        this.thankYouExpireTime = j10;
        this.ratingApiUrl = ratingApiUrl;
        this.view = view;
        this.googlePlayStoreRatingDeeplink = str;
        this.googlePlayStoreDeeplink = str2;
        this.customAction = customAction;
        this.renderDelayMs = j11;
        this.vertical = "";
        this.mVerticalKey = "";
        this.mainHandler = new Handler(Looper.getMainLooper());
        RatingViewModel ratingViewModel = (RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
        ratingViewModel.setMView(view);
        ratingViewModel.setCustomAction(customAction);
    }

    private final void cancelPendingShow(boolean removeObserver) {
        Runnable runnable = this.pendingShowRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.pendingShowRunnable = null;
        if (removeObserver) {
            clearRenderDelayObserver();
        }
    }

    public static /* synthetic */ void cancelPendingShow$default(PaytmAppRatingV3Widget paytmAppRatingV3Widget, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        paytmAppRatingV3Widget.cancelPendingShow(z10);
    }

    private final void clearRenderDelayObserver() {
        androidx.lifecycle.N1vNRFSd n1vNRFSd = this.renderDelayLifecycleObserver;
        if (n1vNRFSd != null) {
            this.activity.getLifecycle().zDWsfFRp(n1vNRFSd);
        }
        this.renderDelayLifecycleObserver = null;
    }

    private final void displayForType(RATING_WIDGET_TYPE resolvedType, RatingViewModel viewModel) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[resolvedType.ordinal()];
        if (i10 == 1) {
            if (TextUtils.isEmpty(this.googlePlayStoreRatingDeeplink)) {
                viewModel.setPopupShown(true);
                PaytmAppRatingWidget.INSTANCE.displayGooglePopup(this.activity, this.vertical, this.mVerticalKey, this.transactionDetail, this.view);
                return;
            } else {
                viewModel.setPopupShown(true);
                AppRatingUtils.INSTANCE.fireRatingDeeplink(this.activity, this.googlePlayStoreRatingDeeplink, null);
                return;
            }
        }
        if (i10 != 2) {
            return;
        }
        viewModel.resetForNewDialogSession();
        viewModel.setPopupShown(true);
        FragmentManager supportFragmentManager = this.activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        showV3Dialog(supportFragmentManager);
    }

    private final long gtmLong(String key) {
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        if (communicationListener != null) {
            return communicationListener.getGTMLong(key, 0L);
        }
        return 0L;
    }

    @JvmStatic
    public static final void promoteNestedProperties(SFJsonObject sFJsonObject) {
        INSTANCE.promoteNestedProperties(sFJsonObject);
    }

    private final RATING_WIDGET_TYPE resolveDisplayType() {
        if (this.renderDelayMs <= 0 || this.view == null) {
            return this.type;
        }
        Context applicationContext = this.activity.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        if (RatingEligibilityResolver.shouldOpenGooglePopup(applicationContext, this.view)) {
            return RATING_WIDGET_TYPE.GOOGLE;
        }
        return RatingEligibilityResolver.shouldDisplayPaytmRatingWidget(this.view, applicationContext, gtmLong("app_rating_5_star_time_gap"), gtmLong("app_rating_less_than_5_star_time_gap"), gtmLong("app_rating_not_now_time_gap"), gtmLong(SFGTMConstants.KEY_APP_RATING_VIEWED_TIME_GAP)) ? RATING_WIDGET_TYPE.CUSTOM : RATING_WIDGET_TYPE.NONE;
    }

    private final void scheduleDelayedShow(final RatingViewModel viewModel, final Function0<Unit> onFire) {
        cancelPendingShow(false);
        androidx.lifecycle.N1vNRFSd n1vNRFSd = new androidx.lifecycle.N1vNRFSd() { // from class: net.one97.storefront.widgets.component.apprating.PaytmAppRatingV3Widget$scheduleDelayedShow$observer$1
            @Override // androidx.lifecycle.N1vNRFSd
            public /* bridge */ /* synthetic */ void onCreate(RkdvoZ rkdvoZ) {
                super.onCreate(rkdvoZ);
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public void onDestroy(RkdvoZ owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                PaytmAppRatingV3Widget.cancelPendingShow$default(this.this$0, false, 1, null);
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public void onPause(RkdvoZ owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                PaytmAppRatingV3Widget.cancelPendingShow$default(this.this$0, false, 1, null);
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public /* bridge */ /* synthetic */ void onResume(RkdvoZ rkdvoZ) {
                super.onResume(rkdvoZ);
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public /* bridge */ /* synthetic */ void onStart(RkdvoZ rkdvoZ) {
                super.onStart(rkdvoZ);
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public /* bridge */ /* synthetic */ void onStop(RkdvoZ rkdvoZ) {
                super.onStop(rkdvoZ);
            }
        };
        this.renderDelayLifecycleObserver = n1vNRFSd;
        this.activity.getLifecycle().eszJ2B0a(n1vNRFSd);
        Runnable runnable = new Runnable() { // from class: net.one97.storefront.widgets.component.apprating.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                PaytmAppRatingV3Widget.scheduleDelayedShow$lambda$4(this.njNibPNp, viewModel, onFire);
            }
        };
        this.pendingShowRunnable = runnable;
        this.mainHandler.postDelayed(runnable, this.renderDelayMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleDelayedShow$lambda$4(PaytmAppRatingV3Widget paytmAppRatingV3Widget, RatingViewModel ratingViewModel, Function0 function0) {
        paytmAppRatingV3Widget.clearRenderDelayObserver();
        paytmAppRatingV3Widget.pendingShowRunnable = null;
        if (paytmAppRatingV3Widget.activity.isFinishing() || paytmAppRatingV3Widget.activity.isDestroyed() || !paytmAppRatingV3Widget.activity.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.RESUMED) || ratingViewModel.getIsPopupShown()) {
            return;
        }
        function0.invoke();
    }

    private final void showV3Dialog(FragmentManager fragmentManager) {
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        Context applicationContext = this.activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        appRatingUtils.saveLastCustomLaunchTimestamp(applicationContext, System.currentTimeMillis());
        AppRatingV3Dialog appRatingV3Dialog = new AppRatingV3Dialog();
        Bundle bundle = new Bundle();
        bundle.putLong("thankYouExpireTime", this.thankYouExpireTime);
        bundle.putString("vertical", this.vertical);
        bundle.putString(SFConstants.INTENT_PARAM_VERTICAL_KEY, this.mVerticalKey);
        String str = this.transactionDetail;
        if (str != null) {
            bundle.putString("transaction_detail", str);
        }
        bundle.putString(SFConstants.RATING_API_URL, this.ratingApiUrl);
        String str2 = this.googlePlayStoreDeeplink;
        if (str2 != null) {
            bundle.putString(SFGTMConstants.OPEN_PLAY_STORE_DEEPLINK, str2);
        }
        appRatingV3Dialog.setArguments(bundle);
        if (ImageUtility.isActivitydestroyed(this.activity)) {
            return;
        }
        try {
            appRatingV3Dialog.show(fragmentManager, SFConstants.TAG_RATING);
            appRatingUtils.fireCustomWidgetImpressionEvent(this.vertical, this.mVerticalKey, this.transactionDetail, this.view);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showWidget$lambda$3(PaytmAppRatingV3Widget paytmAppRatingV3Widget, RatingViewModel ratingViewModel) {
        paytmAppRatingV3Widget.displayForType(paytmAppRatingV3Widget.resolveDisplayType(), ratingViewModel);
        return Unit.INSTANCE;
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void dismissWidget() {
        cancelPendingShow$default(this, false, 1, null);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final String getGooglePlayStoreDeeplink() {
        return this.googlePlayStoreDeeplink;
    }

    public final String getGooglePlayStoreRatingDeeplink() {
        return this.googlePlayStoreRatingDeeplink;
    }

    public final String getRatingApiUrl() {
        return this.ratingApiUrl;
    }

    public final long getRenderDelayMs() {
        return this.renderDelayMs;
    }

    public final long getThankYouExpireTime() {
        return this.thankYouExpireTime;
    }

    public final RATING_WIDGET_TYPE getType() {
        return this.type;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void showWidget(HashMap<String, Object> queryMap) {
        View view;
        final RatingViewModel ratingViewModel = (RatingViewModel) new KpPYc30(this.activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
        ratingViewModel.setCustomAction(this.customAction);
        if (this.activity.isFinishing() || this.activity.isDestroyed() || ratingViewModel.getIsPopupShown()) {
            this.activity.isFinishing();
            this.activity.isDestroyed();
            ratingViewModel.getIsPopupShown();
            return;
        }
        Object obj = queryMap != null ? queryMap.get("vertical") : null;
        String verticalName = obj instanceof String ? (String) obj : null;
        if (verticalName == null) {
            view = this.view;
            if (view != null) {
                verticalName = view.getVerticalName();
            } else {
                verticalName = null;
            }
            if (verticalName == null) {
                verticalName = "";
            }
        } else {
            if (verticalName.length() <= 0) {
                verticalName = null;
            }
            if (verticalName == null) {
                view = this.view;
                if (view != null) {
                    verticalName = view.getVerticalName();
                } else {
                    verticalName = null;
                }
                if (verticalName == null) {
                    verticalName = "";
                }
            }
        }
        this.vertical = verticalName;
        Object obj2 = queryMap != null ? queryMap.get(SFConstants.INTENT_PARAM_VERTICAL_KEY) : null;
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            str = this.vertical;
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                str = this.vertical;
            }
        }
        this.mVerticalKey = str;
        Object obj3 = queryMap != null ? queryMap.get("transaction_detail") : null;
        if (obj3 instanceof Map) {
            Object objWrap = JSONObject.wrap(obj3);
            this.transactionDetail = objWrap != null ? objWrap.toString() : null;
        }
        if (TextUtils.isEmpty(this.vertical)) {
            return;
        }
        Companion companion = INSTANCE;
        View view2 = this.view;
        companion.promoteNestedProperties(view2 != null ? view2.getPropertiesMap() : null);
        AppRatingUtils.INSTANCE.fireOrderSuccessEvent(this.vertical, this.mVerticalKey, this.transactionDetail, this.view);
        if (this.renderDelayMs > 0) {
            scheduleDelayedShow(ratingViewModel, new Function0() { // from class: net.one97.storefront.widgets.component.apprating.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PaytmAppRatingV3Widget.showWidget$lambda$3(this.njNibPNp, ratingViewModel);
                }
            });
        } else {
            displayForType(this.type, ratingViewModel);
        }
    }

    public /* synthetic */ PaytmAppRatingV3Widget(FragmentActivity fragmentActivity, RATING_WIDGET_TYPE rating_widget_type, long j10, String str, View view, String str2, String str3, CustomAction customAction, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, rating_widget_type, j10, str, view, (i10 & 32) != 0 ? "" : str2, (i10 & 64) != 0 ? "" : str3, (i10 & 128) != 0 ? null : customAction, (i10 & 256) != 0 ? 0L : j11);
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
    }
}
