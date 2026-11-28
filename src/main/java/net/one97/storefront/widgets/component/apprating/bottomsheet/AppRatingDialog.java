package net.one97.storefront.widgets.component.apprating.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGTMConstants;
import net.one97.storefront.widgets.component.apprating.AppRatingV2ThemeHelper;
import net.one97.storefront.widgets.component.apprating.fragment.AppRatingStarFragmentV2;
import net.one97.storefront.widgets.component.apprating.fragment.RedirectToPlayStoreV2Fragment;
import net.one97.storefront.widgets.component.apprating.fragment.ThankYouFragment;
import net.one97.storefront.widgets.component.apprating.fragment.ThankYouFragmentV2;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;
import net.one97.storefront.widgets.component.model.RatingData;
import net.one97.storefront.widgets.component.model.RatingL1;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010+\u001a\u00020\nH\u0000¢\u0006\u0004\b)\u0010*J\r\u0010,\u001a\u00020\u0004¢\u0006\u0004\b,\u0010\u0003J\u0017\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u001b\u00103\u001a\u00020\u00042\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000401¢\u0006\u0004\b3\u00104R\u001e\u00106\u001a\n 5*\u0004\u0018\u00010\u00170\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00108\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082D¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00107R\u0018\u0010>\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00107R\u0018\u0010?\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00107R\u0016\u0010@\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010<R\u0018\u0010H\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00107R\u0018\u0010I\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u00107R\u0016\u0010J\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u00109R\u0018\u0010K\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00107R\u0016\u0010L\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010F¨\u0006N"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/bottomsheet/AppRatingDialog;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "", "initViewModel", "initUI", "observeData", "", "ratingSelected", "", "shouldOpenIssueCategoryFragment", "(I)Z", "displayOldRatingWidget", "(I)V", "fireInAppRatingAndDismiss", "updatePrefTimestampForRating5", "updatePrefTimestampForBelow5", "updatePreferenceTimestampForNotRated", "showThankyou", "dismissDelayed", "Landroidx/fragment/app/Fragment;", "fragment", "", Item.KEY_TAG, "changeFragment", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "hideKeyboardIfVisible$storefront_release", "()Z", "hideKeyboardIfVisible", "initComponents", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function0;", "t", "process", "(Lkotlin/jvm/functions/Function0;)V", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Ljava/lang/String;", "PLAY_STORE_REDIRECT_THRESHOLD", "I", "", "TIMEOUT_THRESHOLD_DEFAULT", "J", "mVertical", "mVerticalKey", "mTransactionDetail", "mRootView", "Landroid/view/View;", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "viewModel", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "enableQuestionaire", "Z", "thankYouExpireTime", SFConstants.RATING_API_URL, "mPlayStoreImageUrl", "mPlayStoreRedirectThresholdRating", "openPlayStoreDeeplink", "popUpInteracted", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppRatingDialog extends com.google.android.material.bottomsheet.RFQ3AA8 {
    private String mPlayStoreImageUrl;
    private View mRootView;
    private String mTransactionDetail;
    private String mVertical;
    private String mVerticalKey;
    private String openPlayStoreDeeplink;
    private boolean popUpInteracted;
    private String ratingApiUrl;
    private long thankYouExpireTime;
    private RatingViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private String TAG = AppRatingDialog.class.getSimpleName();
    private final int PLAY_STORE_REDIRECT_THRESHOLD = 5;
    private final long TIMEOUT_THRESHOLD_DEFAULT = 2;
    private boolean enableQuestionaire = true;
    private int mPlayStoreRedirectThresholdRating = 5;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¨\u0006\r"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/bottomsheet/AppRatingDialog$Companion;", "", "<init>", "()V", "hideKeyboardIfActive", "", "dialog", "Landroid/app/Dialog;", "imm", "Landroid/view/inputmethod/InputMethodManager;", "isImeVisible", "rootView", "Landroid/view/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean hideKeyboardIfActive(Dialog dialog, InputMethodManager imm) {
            Window window;
            View decorView;
            if (dialog == null || imm == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null || !isImeVisible(decorView)) {
                return false;
            }
            imm.hideSoftInputFromWindow(decorView.getWindowToken(), 0);
            return true;
        }

        @JvmStatic
        public final boolean isImeVisible(View rootView) {
            HTDmd hTDmdZ3luKc;
            return (rootView == null || (hTDmdZ3luKc = B7egvu.z3luKc(rootView)) == null || !hTDmdZ3luKc.jAM6dcNA(HTDmd.VI3TfJlk.eLbhX59K())) ? false : true;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingDialog$updatePrefTimestampForBelow5$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingDialog$updatePrefTimestampForBelow5$1", f = "AppRatingDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppRatingDialog.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p497q7.Lx1jI.qIyFhFZs(AppRatingDialog.this.getContext(), p497q7.SFMiYa.APP_RATING_5_STAR_TIMESTAMP, 0L);
            p497q7.Lx1jI.qIyFhFZs(AppRatingDialog.this.getContext(), p497q7.SFMiYa.APP_RATING_LESS_THAN_5_STAR_TIMESTAMP, System.currentTimeMillis());
            p497q7.Lx1jI.qIyFhFZs(AppRatingDialog.this.getContext(), p497q7.SFMiYa.APP_RATING_NOT_NOW_TIMESTAMP, 0L);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingDialog$updatePrefTimestampForRating5$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingDialog$updatePrefTimestampForRating5$1", f = "AppRatingDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28161 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public C28161(Continuation<? super C28161> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppRatingDialog.this.new C28161(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p497q7.Lx1jI.qIyFhFZs(AppRatingDialog.this.getContext(), p497q7.SFMiYa.APP_RATING_5_STAR_TIMESTAMP, System.currentTimeMillis());
            p497q7.Lx1jI.qIyFhFZs(AppRatingDialog.this.getContext(), p497q7.SFMiYa.APP_RATING_LESS_THAN_5_STAR_TIMESTAMP, 0L);
            p497q7.Lx1jI.qIyFhFZs(AppRatingDialog.this.getContext(), p497q7.SFMiYa.APP_RATING_NOT_NOW_TIMESTAMP, 0L);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C28161) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingDialog$updatePreferenceTimestampForNotRated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingDialog$updatePreferenceTimestampForNotRated$1", f = "AppRatingDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28171 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public C28171(Continuation<? super C28171> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppRatingDialog.this.new C28171(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p497q7.Lx1jI.qIyFhFZs(AppRatingDialog.this.getContext(), p497q7.SFMiYa.APP_RATING_NOT_NOW_TIMESTAMP, System.currentTimeMillis());
            p497q7.Lx1jI.qIyFhFZs(AppRatingDialog.this.getContext(), p497q7.SFMiYa.APP_RATING_5_STAR_TIMESTAMP, 0L);
            p497q7.Lx1jI.qIyFhFZs(AppRatingDialog.this.getContext(), p497q7.SFMiYa.APP_RATING_LESS_THAN_5_STAR_TIMESTAMP, 0L);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C28171) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void changeFragment(Fragment fragment, String tag) {
        UvR31Td uvR31TdRtsRj = getChildFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        if (fragment instanceof AppRatingIssueCategoryL2Fragment) {
            uvR31TdRtsRj.sMxPLer(R.anim.sf_fade_in, R.anim.sf_fade_out);
        }
        uvR31TdRtsRj.oyaOvpOs(R.id.app_rating_frame, fragment).qLLw0g();
    }

    private final void dismissDelayed() {
        long j10 = this.thankYouExpireTime;
        long j11 = this.TIMEOUT_THRESHOLD_DEFAULT;
        if (j10 > j11) {
            j10 = j11;
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                AppRatingDialog.dismissDelayed$lambda$20(this.njNibPNp);
            }
        }, TimeUnit.SECONDS.toMillis(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismissDelayed$lambda$20(AppRatingDialog appRatingDialog) {
        if (appRatingDialog.isAdded()) {
            appRatingDialog.dismissAllowingStateLoss();
        }
    }

    private final void displayOldRatingWidget(int ratingSelected) {
        if (ratingSelected < this.mPlayStoreRedirectThresholdRating) {
            showThankyou();
            return;
        }
        RatingViewModel ratingViewModel = this.viewModel;
        RatingViewModel ratingViewModel2 = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        if (ratingViewModel.isShowInAppRatingEnabled()) {
            fireInAppRatingAndDismiss();
            return;
        }
        RatingViewModel ratingViewModel3 = this.viewModel;
        if (ratingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            ratingViewModel2 = ratingViewModel3;
        }
        Fragment redirectToPlayStoreV2Fragment = ratingViewModel2.isV2ExperimentEnabled() ? new RedirectToPlayStoreV2Fragment() : new RedirectToPlayStoreFragment();
        Bundle bundle = new Bundle();
        bundle.putString("vertical", this.mVertical);
        bundle.putString(SFConstants.INTENT_PARAM_VERTICAL_KEY, this.mVerticalKey);
        bundle.putString("transaction_detail", this.mTransactionDetail);
        bundle.putString(SFConstants.PLAYSTORE_IMAGE_URL, this.mPlayStoreImageUrl);
        bundle.putString(SFGTMConstants.OPEN_PLAY_STORE_DEEPLINK, this.openPlayStoreDeeplink);
        redirectToPlayStoreV2Fragment.setArguments(bundle);
        changeFragment(redirectToPlayStoreV2Fragment, "redirect");
    }

    private final void fireInAppRatingAndDismiss() {
        RatingViewModel ratingViewModel = this.viewModel;
        RatingViewModel ratingViewModel2 = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        String inAppRatingDeeplink = ratingViewModel.getInAppRatingDeeplink();
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        appRatingUtils.fireRatingDeeplink(getActivity(), inAppRatingDeeplink, null);
        String str = this.mVertical;
        String str2 = this.mVerticalKey;
        String str3 = this.mTransactionDetail;
        RatingViewModel ratingViewModel3 = this.viewModel;
        if (ratingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel3 = null;
        }
        appRatingUtils.firePlaystorePopupCTAClickEvent(str, str2, str3, ratingViewModel3.getMView());
        RatingViewModel ratingViewModel4 = this.viewModel;
        if (ratingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            ratingViewModel2 = ratingViewModel4;
        }
        ratingViewModel2.getDimissPopup().setValue(Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean hideKeyboardIfActive(Dialog dialog, InputMethodManager inputMethodManager) {
        return INSTANCE.hideKeyboardIfActive(dialog, inputMethodManager);
    }

    private final void initUI() {
        RatingViewModel ratingViewModel = this.viewModel;
        View view = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        final int iConsumeInlineRatingRedirectRating = ratingViewModel.consumeInlineRatingRedirectRating();
        if (iConsumeInlineRatingRedirectRating < this.mPlayStoreRedirectThresholdRating) {
            RatingViewModel ratingViewModel2 = this.viewModel;
            if (ratingViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel2 = null;
            }
            changeFragment(ratingViewModel2.isV2ExperimentEnabled() ? new AppRatingStarFragmentV2() : new AppRatingStarFragment(), SFConstants.APP_RATING_FRAGMENT_TAG);
        }
        if (iConsumeInlineRatingRedirectRating >= this.mPlayStoreRedirectThresholdRating) {
            View view2 = this.mRootView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            } else {
                view = view2;
            }
            view.post(new Runnable() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AppRatingDialog.initUI$lambda$3(this.njNibPNp, iConsumeInlineRatingRedirectRating);
                }
            });
        }
        final Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.LNd998w
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                    return AppRatingDialog.initUI$lambda$5$lambda$4(this.njNibPNp, dialog, dialogInterface, i10, keyEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$3(AppRatingDialog appRatingDialog, int i10) {
        RatingViewModel ratingViewModel = appRatingDialog.viewModel;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        ratingViewModel.getRating().setValue(Float.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initUI$lambda$5$lambda$4(AppRatingDialog appRatingDialog, Dialog dialog, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 == 3) {
            if (keyEvent.getAction() != 1) {
                return false;
            }
            dialog.dismiss();
            return true;
        }
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        if (appRatingDialog.hideKeyboardIfVisible$storefront_release()) {
            return true;
        }
        dialog.dismiss();
        return true;
    }

    private final void initViewModel() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.viewModel = (RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
        }
    }

    @JvmStatic
    public static final boolean isImeVisible(View view) {
        return INSTANCE.isImeVisible(view);
    }

    private final void observeData() {
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            RatingViewModel ratingViewModel = this.viewModel;
            RatingViewModel ratingViewModel2 = null;
            if (ratingViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel = null;
            }
            ratingViewModel.getUserRating().observe(activity, new RNKsLmd() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.GU39Hcg
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AppRatingDialog.observeData$lambda$19$lambda$11(this.njNibPNp, activity, (Float) obj);
                }
            });
            RatingViewModel ratingViewModel3 = this.viewModel;
            if (ratingViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel3 = null;
            }
            ratingViewModel3.getIsClosing().observe(activity, new RNKsLmd() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.HicDZW
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AppRatingDialog.observeData$lambda$19$lambda$13(this.njNibPNp, (Boolean) obj);
                }
            });
            RatingViewModel ratingViewModel4 = this.viewModel;
            if (ratingViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel4 = null;
            }
            ratingViewModel4.getDimissPopup().observe(activity, new RNKsLmd() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.JQAVH
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AppRatingDialog.observeData$lambda$19$lambda$15(this.njNibPNp, (Boolean) obj);
                }
            });
            RatingViewModel ratingViewModel5 = this.viewModel;
            if (ratingViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel5 = null;
            }
            ratingViewModel5.isSubmittingForm().observe(activity, new RNKsLmd() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.Lx1jI
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AppRatingDialog.observeData$lambda$19$lambda$17(this.njNibPNp, (Boolean) obj);
                }
            });
            String str = this.ratingApiUrl;
            if (str != null) {
                RatingViewModel ratingViewModel6 = this.viewModel;
                if (ratingViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    ratingViewModel2 = ratingViewModel6;
                }
                ratingViewModel2.fetchData(str, activity);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeData$lambda$19$lambda$11(final AppRatingDialog appRatingDialog, final FragmentActivity fragmentActivity, final Float f10) {
        if (f10 == null) {
            return;
        }
        appRatingDialog.popUpInteracted = true;
        appRatingDialog.process(new Function0() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppRatingDialog.observeData$lambda$19$lambda$11$lambda$10(f10, appRatingDialog, fragmentActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeData$lambda$19$lambda$11$lambda$10(Float f10, AppRatingDialog appRatingDialog, FragmentActivity fragmentActivity) {
        RatingL1 ratingL1;
        List<RatingL1> list;
        int iCeil = (int) Math.ceil(f10.floatValue());
        if (iCeil >= appRatingDialog.mPlayStoreRedirectThresholdRating) {
            appRatingDialog.updatePrefTimestampForRating5();
        } else {
            appRatingDialog.updatePrefTimestampForBelow5();
        }
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        String str = appRatingDialog.mVertical;
        String str2 = appRatingDialog.mVerticalKey;
        String str3 = appRatingDialog.mTransactionDetail;
        RatingViewModel ratingViewModel = appRatingDialog.viewModel;
        RatingViewModel ratingViewModel2 = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        net.one97.storefront.modal.sfcommon.View mView = ratingViewModel.getMView();
        RatingViewModel ratingViewModel3 = appRatingDialog.viewModel;
        if (ratingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel3 = null;
        }
        appRatingUtils.fireUserRatingSelectionEvent(str, str2, iCeil, str3, mView, ratingViewModel3.getFeedbackComment());
        RatingViewModel ratingViewModel4 = appRatingDialog.viewModel;
        if (ratingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel4 = null;
        }
        ratingViewModel4.setFeedbackComment(null);
        if (fragmentActivity != null) {
            appRatingUtils.saveUserRating(iCeil, fragmentActivity);
        }
        appRatingDialog.shouldOpenIssueCategoryFragment(iCeil);
        RatingViewModel ratingViewModel5 = appRatingDialog.viewModel;
        if (ratingViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel5 = null;
        }
        if (!ratingViewModel5.isV2ExperimentEnabled() && appRatingDialog.enableQuestionaire && appRatingDialog.shouldOpenIssueCategoryFragment(iCeil)) {
            RatingViewModel ratingViewModel6 = appRatingDialog.viewModel;
            if (ratingViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel6 = null;
            }
            RatingData ratingData = ratingViewModel6.getRatingData();
            if (ratingData != null && (list = ratingData.getList()) != null) {
                boolean z10 = true;
                ratingL1 = null;
                for (RatingL1 ratingL2 : list) {
                    ratingL2.getKey();
                    Objects.toString(ratingL1);
                    String str4 = appRatingDialog.mVerticalKey;
                    if (str4 != null) {
                        String lowerCase = str4.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (lowerCase.equals(ratingL2.getKey())) {
                            RatingViewModel ratingViewModel7 = appRatingDialog.viewModel;
                            if (ratingViewModel7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                ratingViewModel7 = null;
                            }
                            ratingViewModel7.getSelectedL1().setValue(ratingL2);
                            z10 = false;
                            ratingL1 = ratingL2;
                        }
                    }
                    if (!z10) {
                        break;
                    }
                }
            } else {
                ratingL1 = null;
            }
            Objects.toString(ratingL1);
            if (ratingL1 != null) {
                AppRatingUtils appRatingUtils2 = AppRatingUtils.INSTANCE;
                String str5 = appRatingDialog.mVertical;
                String str6 = appRatingDialog.mVerticalKey;
                String str7 = appRatingDialog.mTransactionDetail;
                RatingViewModel ratingViewModel8 = appRatingDialog.viewModel;
                if (ratingViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    ratingViewModel2 = ratingViewModel8;
                }
                appRatingUtils2.fireFeedbackImpressionEvent(str5, str6, iCeil, str7, ratingViewModel2.getMView());
                appRatingDialog.changeFragment(new AppRatingIssueCategoryL2Fragment(), "AppRatingIssueCategoryL2Fragment");
            } else {
                appRatingDialog.showThankyou();
            }
        } else {
            appRatingDialog.displayOldRatingWidget(iCeil);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeData$lambda$19$lambda$13(final AppRatingDialog appRatingDialog, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            appRatingDialog.process(new Function0() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.Bv3FS
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppRatingDialog.observeData$lambda$19$lambda$13$lambda$12(this.njNibPNp);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeData$lambda$19$lambda$13$lambda$12(AppRatingDialog appRatingDialog) {
        appRatingDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeData$lambda$19$lambda$15(final AppRatingDialog appRatingDialog, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            appRatingDialog.process(new Function0() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppRatingDialog.observeData$lambda$19$lambda$15$lambda$14(this.njNibPNp);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeData$lambda$19$lambda$15$lambda$14(AppRatingDialog appRatingDialog) {
        appRatingDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeData$lambda$19$lambda$17(final AppRatingDialog appRatingDialog, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            appRatingDialog.process(new Function0() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppRatingDialog.observeData$lambda$19$lambda$17$lambda$16(this.njNibPNp);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeData$lambda$19$lambda$17$lambda$16(AppRatingDialog appRatingDialog) {
        RatingViewModel ratingViewModel = appRatingDialog.viewModel;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        appRatingDialog.changeFragment(ratingViewModel.isV2ExperimentEnabled() ? new ThankYouFragmentV2() : new ThankYouFragment(), SFConstants.THANK_YOU_FRAGMENT_TAG);
        appRatingDialog.dismissDelayed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$1(Dialog dialog, AppRatingDialog appRatingDialog, DialogInterface dialogInterface) {
        View viewFindViewById = ((BottomSheetDialog) dialog).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById == null) {
            return;
        }
        AppRatingV2ThemeHelper appRatingV2ThemeHelper = AppRatingV2ThemeHelper.INSTANCE;
        RatingViewModel ratingViewModel = appRatingDialog.viewModel;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        appRatingV2ThemeHelper.updateBottomSheetBackgroundColor(viewFindViewById, ratingViewModel.getCustomAction());
        viewFindViewById.getLayoutParams().height = -2;
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        bottomSheetBehaviorFrom.setFitToContents(true);
        bottomSheetBehaviorFrom.setSkipCollapsed(true);
        bottomSheetBehaviorFrom.setState(3);
        viewFindViewById.requestLayout();
    }

    private final boolean shouldOpenIssueCategoryFragment(int ratingSelected) {
        return ratingSelected < this.mPlayStoreRedirectThresholdRating;
    }

    private final void showThankyou() {
        RatingViewModel ratingViewModel = this.viewModel;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        changeFragment(ratingViewModel.isV2ExperimentEnabled() ? new ThankYouFragmentV2() : new ThankYouFragment(), SFConstants.THANK_YOU_FRAGMENT_TAG);
        dismissDelayed();
    }

    private final void updatePrefTimestampForBelow5() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AnonymousClass1(null), 3, null);
    }

    private final void updatePrefTimestampForRating5() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C28161(null), 3, null);
    }

    private final void updatePreferenceTimestampForNotRated() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C28171(null), 3, null);
    }

    public final boolean hideKeyboardIfVisible$storefront_release() {
        Companion companion = INSTANCE;
        Dialog dialog = getDialog();
        Context context = getContext();
        return companion.hideKeyboardIfActive(dialog, context != null ? (InputMethodManager) context.getSystemService(InputMethodManager.class) : null);
    }

    public final void initComponents() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.enableQuestionaire = arguments.getBoolean("displayQuestionaireWidget", true);
            this.thankYouExpireTime = arguments.getLong("thankYouExpireTime", this.TIMEOUT_THRESHOLD_DEFAULT);
            this.mVertical = arguments.getString("vertical", "");
            this.mVerticalKey = arguments.getString(SFConstants.INTENT_PARAM_VERTICAL_KEY, "");
            this.mTransactionDetail = arguments.getString("transaction_detail");
            this.ratingApiUrl = arguments.getString(SFConstants.RATING_API_URL, "");
            this.mPlayStoreRedirectThresholdRating = arguments.getInt(SFConstants.PLAY_STORE_REDIRECT_THRESHOLD, this.PLAY_STORE_REDIRECT_THRESHOLD);
            this.mPlayStoreImageUrl = arguments.getString(SFConstants.PLAYSTORE_IMAGE_URL, "");
            this.openPlayStoreDeeplink = arguments.getString(SFGTMConstants.OPEN_PLAY_STORE_DEEPLINK, "");
        }
        RatingViewModel ratingViewModel = this.viewModel;
        if (ratingViewModel != null) {
            RatingViewModel ratingViewModel2 = null;
            if (ratingViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel = null;
            }
            ratingViewModel.setMVertical(this.mVertical);
            RatingViewModel ratingViewModel3 = this.viewModel;
            if (ratingViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel3 = null;
            }
            ratingViewModel3.setMVerticalKey(this.mVerticalKey);
            RatingViewModel ratingViewModel4 = this.viewModel;
            if (ratingViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                ratingViewModel2 = ratingViewModel4;
            }
            ratingViewModel2.setMTransactionDetail(this.mTransactionDetail);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initViewModel();
        RatingViewModel ratingViewModel = this.viewModel;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        if (ratingViewModel.isV2ExperimentEnabled()) {
            setStyle(0, R.style.AppRatingBottomSheetV2);
        } else {
            setStyle(0, R.style.AppRatingBottomSheet);
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (dialogOnCreateDialog instanceof BottomSheetDialog) {
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
            bottomSheetDialog.getBehavior().setSkipCollapsed(true);
            bottomSheetDialog.getBehavior().setState(3);
            RatingViewModel ratingViewModel = this.viewModel;
            if (ratingViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel = null;
            }
            if (ratingViewModel.isV2ExperimentEnabled()) {
                dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.RFQ3AA8
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        AppRatingDialog.onCreateDialog$lambda$1(dialogOnCreateDialog, this, dialogInterface);
                    }
                });
            }
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mRootView = inflater.inflate(R.layout.app_rating_main, container, false);
        initComponents();
        observeData();
        initUI();
        View view = this.mRootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        RatingViewModel ratingViewModel = this.viewModel;
        if (ratingViewModel != null) {
            RatingViewModel ratingViewModel2 = null;
            if (ratingViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel = null;
            }
            ratingViewModel.setPopupShown(false);
            RatingViewModel ratingViewModel3 = this.viewModel;
            if (ratingViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel3 = null;
            }
            Function1<Boolean, Unit> function1ConsumeInlineRatingDismissListener = ratingViewModel3.consumeInlineRatingDismissListener();
            RatingViewModel ratingViewModel4 = this.viewModel;
            if (ratingViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel4 = null;
            }
            boolean inlineRatingSubmitCommitted = ratingViewModel4.getInlineRatingSubmitCommitted();
            RatingViewModel ratingViewModel5 = this.viewModel;
            if (ratingViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                ratingViewModel2 = ratingViewModel5;
            }
            ratingViewModel2.setInlineRatingSubmitCommitted(false);
            if (function1ConsumeInlineRatingDismissListener != null) {
                function1ConsumeInlineRatingDismissListener.invoke(Boolean.valueOf(inlineRatingSubmitCommitted));
            }
        }
        if (this.popUpInteracted) {
            return;
        }
        updatePreferenceTimestampForNotRated();
    }

    public final void process(Function0<Unit> t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        FragmentActivity activity = getActivity();
        if (!isAdded() || isDetached() || activity == null || activity.isFinishing()) {
            return;
        }
        t10.invoke();
    }
}
