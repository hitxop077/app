package net.one97.storefront.widgets.component.apprating.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGTMConstants;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.apprating.AppRatingV2ThemeHelper;
import net.one97.storefront.widgets.component.apprating.fragment.AppRatingEntryV3Fragment;
import net.one97.storefront.widgets.component.apprating.fragment.AppRatingFeedbackV3Fragment;
import net.one97.storefront.widgets.component.apprating.fragment.ThankYouFragmentV2;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u0003J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\u0003R\u0014\u0010+\u001a\u00020*8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00101\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010,R\u0018\u00107\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010.R\u0018\u00108\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010.R\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010:¨\u0006="}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/bottomsheet/AppRatingV3Dialog;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "", "initViewModel", "readArguments", "wireBackHandling", "safeDismiss", "", "hideKeyboardIfVisible", "()Z", "observeSharedState", "showEntry", "showThankYouWithV3Spacing", "Landroidx/fragment/app/Fragment;", "fragment", "", Item.KEY_TAG, "changeFragment", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "dismissDelayed", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "showFeedback", "onPrimaryCtaHandled", "", "TIMEOUT_THRESHOLD_DEFAULT", "J", "mVertical", "Ljava/lang/String;", "mVerticalKey", "mTransactionDetail", "mRootView", "Landroid/view/View;", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "viewModel", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "thankYouExpireTime", SFConstants.RATING_API_URL, "openPlayStoreDeeplink", "popupInteracted", "Z", "ratingOutcomeSaved", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppRatingV3Dialog extends com.google.android.material.bottomsheet.RFQ3AA8 {
    public static final String TAG_ENTRY = "AppRatingEntryV3Fragment";
    public static final String TAG_FEEDBACK = "AppRatingFeedbackV3Fragment";
    private final long TIMEOUT_THRESHOLD_DEFAULT = 2;
    private View mRootView;
    private String mTransactionDetail;
    private String mVertical;
    private String mVerticalKey;
    private String openPlayStoreDeeplink;
    private boolean popupInteracted;
    private String ratingApiUrl;
    private boolean ratingOutcomeSaved;
    private long thankYouExpireTime;
    private RatingViewModel viewModel;
    public static final int $stable = 8;
    private static final String TAG = AppRatingV3Dialog.class.getSimpleName();

    /* JADX INFO: renamed from: net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingV3Dialog$onDismiss$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingV3Dialog$onDismiss$1", f = "AppRatingV3Dialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $appContext;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$appContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AppRatingUtils.INSTANCE.saveNotNowRatingTimestamp(this.$appContext);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingV3Dialog$onPrimaryCtaHandled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingV3Dialog$onPrimaryCtaHandled$1", f = "AppRatingV3Dialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28181 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $appContext;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28181(Context context, Continuation<? super C28181> continuation) {
            super(2, continuation);
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28181(this.$appContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
            appRatingUtils.saveFiveStarRatingTimestamp(this.$appContext);
            appRatingUtils.saveUserRating(5, this.$appContext);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C28181) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void changeFragment(Fragment fragment, String tag) {
        try {
            getChildFragmentManager().rtsRj().n84TFkA9(R.id.app_rating_frame, fragment, tag).qLLw0g();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final void dismissDelayed() {
        long j10 = this.thankYouExpireTime;
        long j11 = this.TIMEOUT_THRESHOLD_DEFAULT;
        if (j10 > j11) {
            j10 = j11;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.safeDismiss();
            }
        }, TimeUnit.SECONDS.toMillis(j10));
    }

    private final boolean hideKeyboardIfVisible() {
        Context context = getContext();
        return AppRatingDialog.INSTANCE.hideKeyboardIfActive(getDialog(), context != null ? (InputMethodManager) context.getSystemService(InputMethodManager.class) : null);
    }

    private final void initViewModel() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.viewModel = (RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
        }
    }

    private final void observeSharedState() {
        final FragmentActivity activity;
        if (this.viewModel == null || (activity = getActivity()) == null) {
            return;
        }
        RatingViewModel ratingViewModel = this.viewModel;
        RatingViewModel ratingViewModel2 = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        ratingViewModel.getDimissPopup().observe(activity, new RNKsLmd() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.AXWzg4r
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AppRatingV3Dialog.observeSharedState$lambda$8(this.njNibPNp, (Boolean) obj);
            }
        });
        RatingViewModel ratingViewModel3 = this.viewModel;
        if (ratingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel3 = null;
        }
        ratingViewModel3.getIsClosing().observe(activity, new RNKsLmd() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.JmXmcSi
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AppRatingV3Dialog.observeSharedState$lambda$9(this.njNibPNp, (Boolean) obj);
            }
        });
        RatingViewModel ratingViewModel4 = this.viewModel;
        if (ratingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            ratingViewModel2 = ratingViewModel4;
        }
        ratingViewModel2.isSubmittingForm().observe(activity, new RNKsLmd() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.Jg4Z0Io9
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AppRatingV3Dialog.observeSharedState$lambda$10(this.njNibPNp, activity, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeSharedState$lambda$10(AppRatingV3Dialog appRatingV3Dialog, FragmentActivity fragmentActivity, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && appRatingV3Dialog.isAdded()) {
            appRatingV3Dialog.ratingOutcomeSaved = true;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AppRatingV3Dialog$observeSharedState$3$1(fragmentActivity.getApplicationContext(), null), 3, null);
            appRatingV3Dialog.showThankYouWithV3Spacing();
            appRatingV3Dialog.dismissDelayed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeSharedState$lambda$8(AppRatingV3Dialog appRatingV3Dialog, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && appRatingV3Dialog.isAdded()) {
            appRatingV3Dialog.safeDismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeSharedState$lambda$9(AppRatingV3Dialog appRatingV3Dialog, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && appRatingV3Dialog.isAdded()) {
            appRatingV3Dialog.safeDismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$1(Dialog dialog, AppRatingV3Dialog appRatingV3Dialog, DialogInterface dialogInterface) {
        View viewFindViewById = ((BottomSheetDialog) dialog).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById == null) {
            return;
        }
        RatingViewModel ratingViewModel = appRatingV3Dialog.viewModel;
        CustomAction customAction = null;
        if (ratingViewModel != null) {
            if (ratingViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel = null;
            }
            customAction = ratingViewModel.getCustomAction();
        }
        AppRatingV2ThemeHelper.INSTANCE.updateBottomSheetBackgroundColor(viewFindViewById, customAction);
        viewFindViewById.getLayoutParams().height = -2;
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        bottomSheetBehaviorFrom.setFitToContents(true);
        bottomSheetBehaviorFrom.setSkipCollapsed(true);
        bottomSheetBehaviorFrom.setState(3);
        viewFindViewById.requestLayout();
    }

    private final void readArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.thankYouExpireTime = arguments.getLong("thankYouExpireTime", this.TIMEOUT_THRESHOLD_DEFAULT);
            this.mVertical = arguments.getString("vertical", "");
            this.mVerticalKey = arguments.getString(SFConstants.INTENT_PARAM_VERTICAL_KEY, "");
            this.mTransactionDetail = arguments.getString("transaction_detail");
            this.ratingApiUrl = arguments.getString(SFConstants.RATING_API_URL, "");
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void safeDismiss() {
        try {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final void showEntry() {
        this.popupInteracted = false;
        changeFragment(new AppRatingEntryV3Fragment(), TAG_ENTRY);
    }

    private final void showThankYouWithV3Spacing() {
        final ThankYouFragmentV2 thankYouFragmentV2 = new ThankYouFragmentV2();
        getChildFragmentManager().qTUhfZ(new FragmentManager.Bv3FS() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingV3Dialog.showThankYouWithV3Spacing.1
            @Override // androidx.fragment.app.FragmentManager.Bv3FS
            public void onFragmentViewCreated(FragmentManager fm2, Fragment f10, View v10, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(fm2, "fm");
                Intrinsics.checkNotNullParameter(f10, "f");
                Intrinsics.checkNotNullParameter(v10, "v");
                if (f10 != thankYouFragmentV2) {
                    return;
                }
                fm2.t6NhO2(this);
                TextView textView = (TextView) v10.findViewById(R.id.txv_title);
                if (textView != null) {
                    AppRatingV3Dialog appRatingV3Dialog = this;
                    textView.setTextSize(0, appRatingV3Dialog.getResources().getDimension(R.dimen.dimen_24dp));
                    androidx.core.widget.Lx1jI.uTIfLNK0(textView, appRatingV3Dialog.getResources().getDimensionPixelSize(R.dimen.dimen_30dp));
                }
                View viewFindViewById = v10.findViewById(R.id.txv_subtitle);
                if (viewFindViewById != null) {
                    AppRatingV3Dialog appRatingV3Dialog2 = this;
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = appRatingV3Dialog2.getResources().getDimensionPixelSize(R.dimen.dimen_12dp);
                        viewFindViewById.setLayoutParams(layoutParams2);
                    }
                }
                v10.setPadding(v10.getPaddingLeft(), v10.getPaddingTop(), v10.getPaddingRight(), this.getResources().getDimensionPixelSize(R.dimen.dimen_28dp));
            }
        }, false);
        getChildFragmentManager().rtsRj().n84TFkA9(R.id.app_rating_frame, thankYouFragmentV2, SFConstants.THANK_YOU_FRAGMENT_TAG).qLLw0g();
    }

    private final void wireBackHandling() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.O5Z56VT6
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                    return AppRatingV3Dialog.wireBackHandling$lambda$7(this.njNibPNp, dialogInterface, i10, keyEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wireBackHandling$lambda$7(AppRatingV3Dialog appRatingV3Dialog, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1) {
            return false;
        }
        if (i10 == 3) {
            appRatingV3Dialog.safeDismiss();
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        if (appRatingV3Dialog.hideKeyboardIfVisible()) {
            return true;
        }
        appRatingV3Dialog.safeDismiss();
        return true;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initViewModel();
        setStyle(0, R.style.AppRatingBottomSheetV2);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (dialogOnCreateDialog instanceof BottomSheetDialog) {
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
            bottomSheetDialog.getBehavior().setSkipCollapsed(true);
            bottomSheetDialog.getBehavior().setState(3);
            dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.storefront.widgets.component.apprating.bottomsheet.NUIvmoc
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    AppRatingV3Dialog.onCreateDialog$lambda$1(dialogOnCreateDialog, this, dialogInterface);
                }
            });
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.mRootView = inflater.inflate(R.layout.app_rating_main, container, false);
        if (this.viewModel == null) {
            dismissAllowingStateLoss();
            View view = this.mRootView;
            if (view != null) {
                return view;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            return null;
        }
        readArguments();
        observeSharedState();
        showEntry();
        wireBackHandling();
        FragmentActivity activity = getActivity();
        if (activity != null && (str = this.ratingApiUrl) != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                RatingViewModel ratingViewModel = this.viewModel;
                if (ratingViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    ratingViewModel = null;
                }
                ratingViewModel.fetchData(str, activity);
            }
        }
        View view2 = this.mRootView;
        if (view2 != null) {
            return view2;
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
            if (ratingViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel = null;
            }
            ratingViewModel.setPopupShown(false);
            if (!this.popupInteracted) {
                AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
                String str = this.mVertical;
                String str2 = this.mVerticalKey;
                String str3 = this.mTransactionDetail;
                RatingViewModel ratingViewModel2 = this.viewModel;
                if (ratingViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    ratingViewModel2 = null;
                }
                appRatingUtils.fireRatingCrossClickedEvent(str, str2, str3, ratingViewModel2.getMView());
            }
        }
        Context context = getContext();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if (this.ratingOutcomeSaved || applicationContext == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AnonymousClass1(applicationContext, null), 3, null);
    }

    public final void onPrimaryCtaHandled() {
        Context applicationContext;
        this.popupInteracted = true;
        this.ratingOutcomeSaved = true;
        Context context = getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C28181(applicationContext, null), 3, null);
    }

    public final void showFeedback() {
        this.popupInteracted = true;
        changeFragment(new AppRatingFeedbackV3Fragment(), TAG_FEEDBACK);
    }
}
