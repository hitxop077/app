package net.one97.storefront.widgets.component.apprating;

import Ac.HicDZW;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.VVpVRy;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGTMConstants;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingDialog;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;
import net.one97.storefront.widgets.providers.RatingPaytmWidgetProvider;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0001^B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0015H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\u001b2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J%\u00106\u001a\u00020\u001b2\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u000204\u0018\u000103H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u001bH\u0016¢\u0006\u0004\b8\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010<\u001a\u0004\b=\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bB\u0010CR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010DR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010A\u001a\u0004\bE\u0010CR\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\r\u0010A\u001a\u0004\bF\u0010CR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010>\u001a\u0004\bJ\u0010@R\"\u0010K\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010A\u001a\u0004\bL\u0010C\"\u0004\bM\u0010NR\"\u0010O\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010A\u001a\u0004\bP\u0010C\"\u0004\bQ\u0010NR$\u0010R\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010A\u001a\u0004\bS\u0010C\"\u0004\bT\u0010NR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/PaytmAppRatingWidget;", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lnet/one97/storefront/widgets/component/apprating/RATING_WIDGET_TYPE;", "type", "", "thankYouExpireTime", "", SFConstants.RATING_API_URL, "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "googlePlayStoreRatingDeeplink", "googlePlayStoreDeeplink", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "renderDelayMs", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/storefront/widgets/component/apprating/RATING_WIDGET_TYPE;JLjava/lang/String;Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/widgets/callback/CustomAction;J)V", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "viewModel", "", "isShowingPopup", "(Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;)Z", "resolveDisplayType", "()Lnet/one97/storefront/widgets/component/apprating/RATING_WIDGET_TYPE;", "Lkotlin/Function0;", "", "onFire", "scheduleDelayedShow", "(Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;Lkotlin/jvm/functions/Function0;)V", "removeObserver", "cancelPendingShow", "(Z)V", "clearRenderDelayObserver", "()V", "resolvedType", "displayForType", "(Lnet/one97/storefront/widgets/component/apprating/RATING_WIDGET_TYPE;Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;)V", "isActivityResumed", "(Landroidx/fragment/app/FragmentActivity;)Z", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", Item.KEY_TAG, "displayQuestionaireWidget", "displayPaytmRatingWidget", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Z)V", "Lnet/one97/storefront/widgets/blueprints/SFWidget$DismissListener;", "dismissListener", "setOnDismissListener", "(Lnet/one97/storefront/widgets/blueprints/SFWidget$DismissListener;)V", "Ljava/util/HashMap;", "", "queryMap", "showWidget", "(Ljava/util/HashMap;)V", "dismissWidget", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "Lnet/one97/storefront/widgets/component/apprating/RATING_WIDGET_TYPE;", "getType", "J", "getThankYouExpireTime", "()J", "Ljava/lang/String;", "getRatingApiUrl", "()Ljava/lang/String;", "Lnet/one97/storefront/modal/sfcommon/View;", "getGooglePlayStoreRatingDeeplink", "getGooglePlayStoreDeeplink", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "getRenderDelayMs", "vertical", "getVertical", "setVertical", "(Ljava/lang/String;)V", "mVerticalKey", "getMVerticalKey", "setMVerticalKey", "transactionDetail", "getTransactionDetail", "setTransactionDetail", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "pendingShowRunnable", "Ljava/lang/Runnable;", "Landroidx/lifecycle/N1vNRFSd;", "renderDelayLifecycleObserver", "Landroidx/lifecycle/N1vNRFSd;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmAppRatingWidget implements SFWidget {
    private static final long THANK_YOU_DEFAULT_EXPIRE_TIME = 1000;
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
    private static final String TAG = PaytmAppRatingWidget.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132%\b\u0002\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0015H\u0007J\u0012\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J>\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/PaytmAppRatingWidget$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "THANK_YOU_DEFAULT_EXPIRE_TIME", "", "showFromInlineRating", "", "activity", "Landroidx/fragment/app/FragmentActivity;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "selectedRating", "", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "onSheetDismissed", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "submitted", "flattenNestedRatingImages", "properties", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "displayGooglePopup", "Landroid/app/Activity;", "vertical", "mVerticalKey", "transactionDetail", "isSuccessiveGooglePopupLaunch", "context", "Landroid/content/Context;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void displayGooglePopup$default(Companion companion, Activity activity, String str, String str2, String str3, View view, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = "";
            }
            if ((i10 & 4) != 0) {
                str2 = "";
            }
            if ((i10 & 8) != 0) {
                str3 = "";
            }
            companion.displayGooglePopup(activity, str, str2, str3, view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void displayGooglePopup$lambda$5(com.google.android.play.core.review.AAnYcst aAnYcst, Activity activity, Task req) {
            Intrinsics.checkNotNullParameter(req, "req");
            try {
                String unused = PaytmAppRatingWidget.TAG;
                req.jAM6dcNA();
                req.rJCQt16();
                Exception excUTIfLNK0 = req.uTIfLNK0();
                Object objUYRSwDm = req.uYRSwDm();
                Objects.toString(excUTIfLNK0);
                Objects.toString(objUYRSwDm);
                if (!req.jAM6dcNA()) {
                    String unused2 = PaytmAppRatingWidget.TAG;
                    req.toString();
                } else {
                    Task taskAXYSYCVY = aAnYcst.aXYSYCVY(activity, (ReviewInfo) req.uYRSwDm());
                    Intrinsics.checkNotNullExpressionValue(taskAXYSYCVY, "launchReviewFlow(...)");
                    Intrinsics.checkNotNull(taskAXYSYCVY.addOnCompleteListener(new OnCompleteListener() { // from class: net.one97.storefront.widgets.component.apprating.W7Cnq5
                        @Override // com.google.android.gms.tasks.OnCompleteListener
                        public final void onComplete(Task task) {
                            PaytmAppRatingWidget.Companion.displayGooglePopup$lambda$5$lambda$4(task);
                        }
                    }));
                }
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void displayGooglePopup$lambda$5$lambda$4(Task res) {
            Intrinsics.checkNotNullParameter(res, "res");
            String unused = PaytmAppRatingWidget.TAG;
            res.rJCQt16();
            res.jAM6dcNA();
            Objects.toString(res.uYRSwDm());
        }

        private final void flattenNestedRatingImages(SFJsonObject properties) {
            SFJsonObject jsonObject;
            if (properties == null || (jsonObject = properties.getJsonObject(RatingViewModel.KEY_IMAGES)) == null) {
                return;
            }
            for (String str : CollectionsKt.listOf((Object[]) new String[]{RatingViewModel.KEY_APP_RATING_IMAGE_URL, RatingViewModel.KEY_ONE_STAR_IMAGE_URL, RatingViewModel.KEY_TWO_STAR_IMAGE_URL, RatingViewModel.KEY_THREE_STAR_IMAGE_URL, RatingViewModel.KEY_FOUR_STAR_IMAGE_URL, RatingViewModel.KEY_FIVE_STAR_IMAGE_URL, RatingViewModel.KEY_THANKYOU_IMAGE_URL, RatingViewModel.KEY_REDIRECT_PLAYSTORE_IMAGE_URL})) {
                String string = properties.getString(str);
                if (string == null || string.length() == 0) {
                    String string2 = jsonObject.getString(str);
                    if (string2 != null) {
                        if (string2.length() <= 0) {
                            string2 = null;
                        }
                        if (string2 != null) {
                            properties.put(str, string2);
                        }
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void showFromInlineRating$default(Companion companion, FragmentActivity fragmentActivity, View view, int i10, CustomAction customAction, Function1 function1, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                customAction = null;
            }
            if ((i11 & 16) != 0) {
                function1 = null;
            }
            companion.showFromInlineRating(fragmentActivity, view, i10, customAction, function1);
        }

        @JvmStatic
        public final void displayGooglePopup(final Activity activity, String vertical, String mVerticalKey, String transactionDetail, View view) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
                appRatingUtils.fireGoogleWidgetTriggerEvent(vertical, mVerticalKey, transactionDetail, view);
                String unused = PaytmAppRatingWidget.TAG;
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                if (isSuccessiveGooglePopupLaunch(applicationContext)) {
                    String unused2 = PaytmAppRatingWidget.TAG;
                    return;
                }
                Context applicationContext2 = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                appRatingUtils.saveLastGoogleLaunchTimestamp(applicationContext2, System.currentTimeMillis());
                final com.google.android.play.core.review.AAnYcst aAnYcstEszJ2B0a = com.google.android.play.core.review.RFQ3AA8.eszJ2B0a(activity);
                Intrinsics.checkNotNullExpressionValue(aAnYcstEszJ2B0a, "create(...)");
                Task taskEszJ2B0a = aAnYcstEszJ2B0a.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(taskEszJ2B0a, "requestReviewFlow(...)");
                taskEszJ2B0a.addOnCompleteListener(new OnCompleteListener() { // from class: net.one97.storefront.widgets.component.apprating.XbU7b
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        PaytmAppRatingWidget.Companion.displayGooglePopup$lambda$5(aAnYcstEszJ2B0a, activity, task);
                    }
                });
                String unused3 = PaytmAppRatingWidget.TAG;
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
            }
        }

        public final boolean isSuccessiveGooglePopupLaunch(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return System.currentTimeMillis() - AppRatingUtils.INSTANCE.getLastGoogleLaunchTimestamp(context) < TimeUnit.SECONDS.toMillis(20L);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x00f4  */
        @JvmStatic
        public final void showFromInlineRating(FragmentActivity activity, View view, int selectedRating, CustomAction customAction, Function1<? super Boolean, Unit> onSheetDismissed) {
            String gTMUrl;
            String str;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(view, "view");
            if (activity.isFinishing() || activity.isDestroyed()) {
                String unused = PaytmAppRatingWidget.TAG;
                return;
            }
            RatingViewModel ratingViewModel = (RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
            ratingViewModel.setOnInlineRatingSheetDismissed(null);
            Fragment fragmentIQPti = activity.getSupportFragmentManager().iQPti(SFConstants.TAG_RATING);
            VVpVRy vVpVRy = fragmentIQPti instanceof VVpVRy ? (VVpVRy) fragmentIQPti : null;
            if (vVpVRy != null) {
                vVpVRy.dismissAllowingStateLoss();
            }
            activity.getSupportFragmentManager().qCP0O();
            ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
            long gTMLong = communicationListener != null ? communicationListener.getGTMLong("app_rating_thank_you_expire_time", 1000L) : 1000L;
            ISFCommunicationListener communicationListener2 = SFArtifact.getInstance().getCommunicationListener();
            if (communicationListener2 == null || (gTMUrl = communicationListener2.getGTMUrl(SFConstants.RATING_API_URL)) == null) {
                gTMUrl = "";
            }
            SFJsonObject propertiesMap = view.getPropertiesMap();
            flattenNestedRatingImages(propertiesMap);
            String string = propertiesMap != null ? propertiesMap.getString(SFGTMConstants.KEY_STORE_RATING_DEEPLINK) : null;
            if (string == null) {
                string = "";
            }
            String string2 = propertiesMap != null ? propertiesMap.getString(SFGTMConstants.KEY_STORE_DEEPLINK) : null;
            if (string2 == null) {
                string2 = "";
            }
            ratingViewModel.setMView(view);
            ratingViewModel.setCustomAction(customAction);
            ratingViewModel.resetForNewDialogSession();
            ISFCommunicationListener communicationListener3 = SFArtifact.getInstance().getCommunicationListener();
            if (selectedRating >= (communicationListener3 != null ? communicationListener3.getGTMInt(SFConstants.PLAY_STORE_REDIRECT_THRESHOLD, 5) : 5)) {
                ratingViewModel.setInlineRatingRedirectRating(selectedRating);
            } else {
                ratingViewModel.setInitialRating(selectedRating);
            }
            ratingViewModel.setOnInlineRatingSheetDismissed(onSheetDismissed);
            ratingViewModel.setPopupShown(false);
            PaytmAppRatingWidget paytmAppRatingWidget = new PaytmAppRatingWidget(activity, RATING_WIDGET_TYPE.CUSTOM, gTMLong, gTMUrl, view, string, string2, customAction, 0L, 256, null);
            HashMap<String, Object> map = new HashMap<>();
            String verticalName = view.getVerticalName();
            if (verticalName == null) {
                str = "Paytm";
            } else {
                str = verticalName.length() > 0 ? verticalName : null;
                if (str == null) {
                    str = "Paytm";
                }
            }
            map.put("vertical", str);
            map.put(SFConstants.INTENT_PARAM_VERTICAL_KEY, str);
            paytmAppRatingWidget.showWidget(map);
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

    public PaytmAppRatingWidget(FragmentActivity activity, RATING_WIDGET_TYPE type, long j10, String ratingApiUrl, View view, String str, String str2, CustomAction customAction, long j11) {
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

    public static /* synthetic */ void cancelPendingShow$default(PaytmAppRatingWidget paytmAppRatingWidget, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        paytmAppRatingWidget.cancelPendingShow(z10);
    }

    private final void clearRenderDelayObserver() {
        androidx.lifecycle.N1vNRFSd n1vNRFSd = this.renderDelayLifecycleObserver;
        if (n1vNRFSd != null) {
            this.activity.getLifecycle().zDWsfFRp(n1vNRFSd);
        }
        this.renderDelayLifecycleObserver = null;
    }

    private final void displayForType(RATING_WIDGET_TYPE resolvedType, RatingViewModel viewModel) {
        FragmentActivity fragmentActivity = this.activity;
        if (fragmentActivity != null) {
            int i10 = WhenMappings.$EnumSwitchMapping$0[resolvedType.ordinal()];
            if (i10 == 1) {
                if (TextUtils.isEmpty(this.googlePlayStoreRatingDeeplink)) {
                    viewModel.setPopupShown(true);
                    INSTANCE.displayGooglePopup(fragmentActivity, this.vertical, this.mVerticalKey, this.transactionDetail, this.view);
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
            AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
            Context applicationContext = fragmentActivity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            boolean zShouldDisplayQuestionaireWidget = appRatingUtils.shouldDisplayQuestionaireWidget(applicationContext);
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            displayPaytmRatingWidget(supportFragmentManager, SFConstants.TAG_RATING, zShouldDisplayQuestionaireWidget);
        }
    }

    @JvmStatic
    public static final void displayGooglePopup(Activity activity, String str, String str2, String str3, View view) {
        INSTANCE.displayGooglePopup(activity, str, str2, str3, view);
    }

    private final void displayPaytmRatingWidget(FragmentManager fragmentManager, String tag, boolean displayQuestionaireWidget) {
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        Context applicationContext = this.activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        appRatingUtils.saveLastCustomLaunchTimestamp(applicationContext, System.currentTimeMillis());
        AppRatingDialog appRatingDialog = new AppRatingDialog();
        Bundle bundle = new Bundle();
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        int gTMInt = communicationListener != null ? communicationListener.getGTMInt(SFConstants.PLAY_STORE_REDIRECT_THRESHOLD, 5) : 5;
        bundle.putBoolean("displayQuestionaireWidget", displayQuestionaireWidget);
        bundle.putLong("thankYouExpireTime", this.thankYouExpireTime);
        String str = this.vertical;
        if (str != null) {
            bundle.putString("vertical", str);
        }
        String str2 = this.mVerticalKey;
        if (str2 != null) {
            bundle.putString(SFConstants.INTENT_PARAM_VERTICAL_KEY, str2);
        }
        String str3 = this.transactionDetail;
        if (str3 != null) {
            bundle.putString("transaction_detail", str3);
        }
        String str4 = this.ratingApiUrl;
        if (str4 != null) {
            bundle.putString(SFConstants.RATING_API_URL, str4);
        }
        String str5 = this.googlePlayStoreDeeplink;
        if (str5 != null) {
            bundle.putString(SFGTMConstants.OPEN_PLAY_STORE_DEEPLINK, str5);
        }
        bundle.putInt(SFConstants.PLAY_STORE_REDIRECT_THRESHOLD, gTMInt);
        ISFCommunicationListener communicationListener2 = SFArtifact.getInstance().getCommunicationListener();
        String gTMUrl = communicationListener2 != null ? communicationListener2.getGTMUrl(SFConstants.PLAYSTORE_IMAGE_URL) : null;
        if (gTMUrl != null) {
            bundle.putString(SFConstants.PLAYSTORE_IMAGE_URL, gTMUrl);
        }
        appRatingDialog.setArguments(bundle);
        if (ImageUtility.isActivitydestroyed(this.activity)) {
            return;
        }
        try {
            appRatingDialog.show(fragmentManager, tag);
            appRatingUtils.fireCustomWidgetImpressionEvent(this.vertical, this.mVerticalKey, this.transactionDetail, this.view);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final boolean isActivityResumed(FragmentActivity activity) {
        return activity.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.RESUMED);
    }

    private final boolean isShowingPopup(RatingViewModel viewModel) {
        return viewModel.getIsPopupShown();
    }

    private final RATING_WIDGET_TYPE resolveDisplayType() {
        View view;
        if (this.renderDelayMs <= 0 || (view = this.view) == null) {
            return this.type;
        }
        RATING_WIDGET_TYPE rating_widget_typeResolveWidgetType = RatingPaytmWidgetProvider.resolveWidgetType(this.activity, view);
        Intrinsics.checkNotNull(rating_widget_typeResolveWidgetType);
        return rating_widget_typeResolveWidgetType;
    }

    private final void scheduleDelayedShow(final RatingViewModel viewModel, final Function0<Unit> onFire) {
        cancelPendingShow(false);
        androidx.lifecycle.N1vNRFSd n1vNRFSd = new androidx.lifecycle.N1vNRFSd() { // from class: net.one97.storefront.widgets.component.apprating.PaytmAppRatingWidget$scheduleDelayedShow$observer$1
            @Override // androidx.lifecycle.N1vNRFSd
            public /* bridge */ /* synthetic */ void onCreate(RkdvoZ rkdvoZ) {
                super.onCreate(rkdvoZ);
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public void onDestroy(RkdvoZ owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                String unused = PaytmAppRatingWidget.TAG;
                PaytmAppRatingWidget.cancelPendingShow$default(this.this$0, false, 1, null);
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public void onPause(RkdvoZ owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                String unused = PaytmAppRatingWidget.TAG;
                PaytmAppRatingWidget.cancelPendingShow$default(this.this$0, false, 1, null);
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
        Runnable runnable = new Runnable() { // from class: net.one97.storefront.widgets.component.apprating.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                PaytmAppRatingWidget.scheduleDelayedShow$lambda$2(this.njNibPNp, viewModel, onFire);
            }
        };
        this.pendingShowRunnable = runnable;
        this.mainHandler.postDelayed(runnable, this.renderDelayMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleDelayedShow$lambda$2(PaytmAppRatingWidget paytmAppRatingWidget, RatingViewModel ratingViewModel, Function0 function0) {
        paytmAppRatingWidget.clearRenderDelayObserver();
        paytmAppRatingWidget.pendingShowRunnable = null;
        if (paytmAppRatingWidget.activity.isFinishing() || paytmAppRatingWidget.activity.isDestroyed() || !paytmAppRatingWidget.isActivityResumed(paytmAppRatingWidget.activity) || paytmAppRatingWidget.isShowingPopup(ratingViewModel)) {
            return;
        }
        function0.invoke();
    }

    @JvmStatic
    public static final void showFromInlineRating(FragmentActivity fragmentActivity, View view, int i10, CustomAction customAction, Function1<? super Boolean, Unit> function1) {
        INSTANCE.showFromInlineRating(fragmentActivity, view, i10, customAction, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showWidget$lambda$1(PaytmAppRatingWidget paytmAppRatingWidget, RatingViewModel ratingViewModel) {
        paytmAppRatingWidget.displayForType(paytmAppRatingWidget.resolveDisplayType(), ratingViewModel);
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

    public final String getMVerticalKey() {
        return this.mVerticalKey;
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

    public final String getTransactionDetail() {
        return this.transactionDetail;
    }

    public final RATING_WIDGET_TYPE getType() {
        return this.type;
    }

    public final String getVertical() {
        return this.vertical;
    }

    public final void setMVerticalKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mVerticalKey = str;
    }

    public final void setTransactionDetail(String str) {
        this.transactionDetail = str;
    }

    public final void setVertical(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vertical = str;
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void showWidget(HashMap<String, Object> queryMap) {
        String verticalName;
        final RatingViewModel ratingViewModel = (RatingViewModel) new KpPYc30(this.activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
        ratingViewModel.setCustomAction(this.customAction);
        if (this.activity.isFinishing() || this.activity.isDestroyed() || isShowingPopup(ratingViewModel)) {
            this.activity.isFinishing();
            this.activity.isDestroyed();
            ratingViewModel.getIsPopupShown();
            return;
        }
        if (queryMap != null && queryMap.containsKey("vertical") && (queryMap.get("vertical") instanceof String)) {
            Object obj = queryMap.get("vertical");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            this.vertical = (String) obj;
        } else {
            View view = this.view;
            if (view == null || (verticalName = view.getVerticalName()) == null) {
                verticalName = "";
            }
            this.vertical = verticalName;
        }
        if (queryMap != null && queryMap.containsKey(SFConstants.INTENT_PARAM_VERTICAL_KEY) && (queryMap.get(SFConstants.INTENT_PARAM_VERTICAL_KEY) instanceof String)) {
            Object obj2 = queryMap.get(SFConstants.INTENT_PARAM_VERTICAL_KEY);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            this.mVerticalKey = (String) obj2;
        } else {
            this.mVerticalKey = this.vertical;
        }
        if (queryMap != null && queryMap.containsKey("transaction_detail") && (queryMap.get("transaction_detail") instanceof Map)) {
            Object objWrap = JSONObject.wrap(queryMap.get("transaction_detail"));
            this.transactionDetail = objWrap != null ? objWrap.toString() : null;
        }
        if (TextUtils.isEmpty(this.vertical)) {
            return;
        }
        AppRatingUtils.INSTANCE.fireOrderSuccessEvent(this.vertical, this.mVerticalKey, this.transactionDetail, this.view);
        if (this.renderDelayMs > 0) {
            scheduleDelayedShow(ratingViewModel, new Function0() { // from class: net.one97.storefront.widgets.component.apprating.LNd998w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PaytmAppRatingWidget.showWidget$lambda$1(this.njNibPNp, ratingViewModel);
                }
            });
        } else {
            displayForType(this.type, ratingViewModel);
        }
    }

    public /* synthetic */ PaytmAppRatingWidget(FragmentActivity fragmentActivity, RATING_WIDGET_TYPE rating_widget_type, long j10, String str, View view, String str2, String str3, CustomAction customAction, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, rating_widget_type, j10, str, view, (i10 & 32) != 0 ? "" : str2, (i10 & 64) != 0 ? "" : str3, (i10 & 128) != 0 ? null : customAction, (i10 & 256) != 0 ? 0L : j11);
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
    }
}
