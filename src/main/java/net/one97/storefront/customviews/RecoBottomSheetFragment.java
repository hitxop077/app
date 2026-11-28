package net.one97.storefront.customviews;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.RecoBottomSheetBinding;
import net.one97.storefront.modal.reco.DismissRecoAction;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.RecoDismissalAdapter;
import net.one97.storefront.view.viewmodel.EventObserver;
import net.one97.storefront.view.viewmodel.RecodismissalViewModel;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0019\u0010&\u001a\n %*\u0004\u0018\u00010$0$*\u00020#¢\u0006\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010\r¨\u0006H"}, d2 = {"Lnet/one97/storefront/customviews/RecoBottomSheetFragment;", "Lsd/W7Cnq5;", "<init>", "()V", "", "showErrorBanner", "", "instant", "dismissErrorBanner", "(Z)V", "Lnet/one97/storefront/customviews/RecoBottomSheetFragment$OnDismissActionListener;", "callback", "setOnDismissActionListener", "(Lnet/one97/storefront/customviews/RecoBottomSheetFragment$OnDismissActionListener;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onPause", "onDestroyView", "Landroidx/databinding/VI3TfJlk;", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "getContext", "(Landroidx/databinding/VI3TfJlk;)Landroid/content/Context;", "Lnet/one97/storefront/databinding/RecoBottomSheetBinding;", "mBinder", "Lnet/one97/storefront/databinding/RecoBottomSheetBinding;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "", "itemPosition", "I", "Lnet/one97/storefront/view/viewmodel/RecodismissalViewModel;", "recoDismissalViewModel", "Lnet/one97/storefront/view/viewmodel/RecodismissalViewModel;", "Lnet/one97/storefront/utils/SFConstants$RECCO_BOTTOM_ON_DISMISS;", "dismissDueTo", "Lnet/one97/storefront/utils/SFConstants$RECCO_BOTTOM_ON_DISMISS;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Lnet/one97/storefront/view/adapter/RecoDismissalAdapter;", "adapter", "Lnet/one97/storefront/view/adapter/RecoDismissalAdapter;", "Landroid/os/Handler;", "errorBannerDismissHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "errorBannerDismissRunnable", "Ljava/lang/Runnable;", "Lnet/one97/storefront/customviews/RecoBottomSheetFragment$OnDismissActionListener;", "getCallback$storefront_release", "()Lnet/one97/storefront/customviews/RecoBottomSheetFragment$OnDismissActionListener;", "setCallback$storefront_release", "OnDismissActionListener", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoBottomSheetFragment extends p562sd.W7Cnq5 {
    public static final int $stable = 8;
    private RecoDismissalAdapter adapter;
    private OnDismissActionListener callback;
    private CustomAction customAction;
    private Handler errorBannerDismissHandler;
    private Runnable errorBannerDismissRunnable;
    private Item item;
    private RecoBottomSheetBinding mBinder;
    private RecodismissalViewModel recoDismissalViewModel;
    private int itemPosition = -1;
    private SFConstants.RECCO_BOTTOM_ON_DISMISS dismissDueTo = SFConstants.RECCO_BOTTOM_ON_DISMISS.OUTSIDE_CLICK;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lnet/one97/storefront/customviews/RecoBottomSheetFragment$OnDismissActionListener;", "", "onActionPressed", "", "pos", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnDismissActionListener {
        void onActionPressed(int pos);
    }

    private final void dismissErrorBanner(boolean instant) {
        RecoBottomSheetBinding recoBottomSheetBinding = this.mBinder;
        if (recoBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding = null;
        }
        final ConstraintLayout errorBannerContainer = recoBottomSheetBinding.errorBannerContainer;
        Intrinsics.checkNotNullExpressionValue(errorBannerContainer, "errorBannerContainer");
        if (errorBannerContainer.getVisibility() == 8) {
            return;
        }
        Runnable runnable = this.errorBannerDismissRunnable;
        if (runnable != null) {
            Handler handler = this.errorBannerDismissHandler;
            if (handler != null) {
                handler.removeCallbacks(runnable);
            }
            this.errorBannerDismissRunnable = null;
        }
        if (instant) {
            errorBannerContainer.clearAnimation();
            errorBannerContainer.setVisibility(8);
        } else {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(requireContext(), R.anim.reco_error_slide_out);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: net.one97.storefront.customviews.RecoBottomSheetFragment.dismissErrorBanner.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    errorBannerContainer.setVisibility(8);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            errorBannerContainer.startAnimation(animationLoadAnimation);
        }
    }

    public static /* synthetic */ void dismissErrorBanner$default(RecoBottomSheetFragment recoBottomSheetFragment, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        recoBottomSheetFragment.dismissErrorBanner(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(RecoBottomSheetFragment recoBottomSheetFragment, View view) {
        recoBottomSheetFragment.dismissDueTo = SFConstants.RECCO_BOTTOM_ON_DISMISS.USER_CANCEL_CLICK;
        recoBottomSheetFragment.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(RecoBottomSheetFragment recoBottomSheetFragment, DismissRecoAction action, int i10) {
        Intrinsics.checkNotNullParameter(action, "action");
        RecodismissalViewModel recodismissalViewModel = recoBottomSheetFragment.recoDismissalViewModel;
        Item item = null;
        if (recodismissalViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recoDismissalViewModel");
            recodismissalViewModel = null;
        }
        Integer num = (Integer) recodismissalViewModel.getLoadingPosition().getValue();
        if (num == null || num.intValue() != -1) {
            return Unit.INSTANCE;
        }
        recoBottomSheetFragment.dismissErrorBanner(true);
        RecodismissalViewModel recodismissalViewModel2 = recoBottomSheetFragment.recoDismissalViewModel;
        if (recodismissalViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recoDismissalViewModel");
            recodismissalViewModel2 = null;
        }
        Item item2 = recoBottomSheetFragment.item;
        if (item2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TooltipItemAddressModel.TYPE_ITEM);
        } else {
            item = item2;
        }
        recodismissalViewModel2.onDismissActionClicked(action, i10, item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(RecoBottomSheetFragment recoBottomSheetFragment, Integer num) {
        boolean z10 = num == null || num.intValue() != -1;
        RecoDismissalAdapter recoDismissalAdapter = recoBottomSheetFragment.adapter;
        if (recoDismissalAdapter != null) {
            Intrinsics.checkNotNull(num);
            recoDismissalAdapter.updateLoadingState(num.intValue(), z10);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("cancellable ");
        sb2.append(!z10);
        LogUtils.d("RecoBottomSheetFragment", sb2.toString());
        recoBottomSheetFragment.setCancelable(!z10);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(RecoBottomSheetFragment recoBottomSheetFragment, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            recoBottomSheetFragment.showErrorBanner();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$5(RecoBottomSheetFragment recoBottomSheetFragment, Boolean bool) {
        OnDismissActionListener onDismissActionListener = recoBottomSheetFragment.callback;
        if (onDismissActionListener != null) {
            onDismissActionListener.onActionPressed(recoBottomSheetFragment.itemPosition);
        }
        recoBottomSheetFragment.dismissDueTo = SFConstants.RECCO_BOTTOM_ON_DISMISS.DISMISS_ACTION_ITEM_CLICK;
        recoBottomSheetFragment.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6(RecoBottomSheetFragment recoBottomSheetFragment, Item item) {
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(recoBottomSheetFragment.getActivity(), item);
        return Unit.INSTANCE;
    }

    private final void showErrorBanner() {
        Handler handler;
        RecoBottomSheetBinding recoBottomSheetBinding = this.mBinder;
        if (recoBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding = null;
        }
        ConstraintLayout constraintLayout = recoBottomSheetBinding.errorBannerContainer;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Intrinsics.checkNotNull(constraintLayout);
        widgetUtil.updateContainerBackground(constraintLayout, SFPaletteUtility.createSfBgColor(SFPalette.BG.BG_NEGATIVE_WEAK, R.color.red, null, this.customAction), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.BORDER_TRANSPARENT, R.color.transparent, null, this.customAction), (Integer) null);
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "apply(...)");
        RecoBottomSheetBinding recoBottomSheetBinding2 = this.mBinder;
        if (recoBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding2 = null;
        }
        TextView textView = recoBottomSheetBinding2.errorMessage;
        RecoBottomSheetBinding recoBottomSheetBinding3 = this.mBinder;
        if (recoBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding3 = null;
        }
        Context context = getContext(recoBottomSheetBinding3);
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.RECCO_ERROR_MESSAGE, R.color.white, null, this.customAction), false, 4, null));
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        RecoBottomSheetBinding recoBottomSheetBinding4 = this.mBinder;
        if (recoBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding4 = null;
        }
        TextView errorMessage = recoBottomSheetBinding4.errorMessage;
        Intrinsics.checkNotNullExpressionValue(errorMessage, "errorMessage");
        RecoBottomSheetBinding recoBottomSheetBinding5 = this.mBinder;
        if (recoBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding5 = null;
        }
        companion.setCustomFont(errorMessage, getContext(recoBottomSheetBinding5), SFConstants.INTER_SEMIBOLD);
        if (constraintLayout.getVisibility() == 0) {
            dismissErrorBanner$default(this, false, 1, null);
        }
        Runnable runnable = this.errorBannerDismissRunnable;
        if (runnable != null && (handler = this.errorBannerDismissHandler) != null) {
            handler.removeCallbacks(runnable);
        }
        constraintLayout.setVisibility(0);
        constraintLayout.startAnimation(AnimationUtils.loadAnimation(requireContext(), R.anim.reco_error_slide_in));
        this.errorBannerDismissHandler = new Handler(Looper.getMainLooper());
        Runnable runnable2 = new Runnable() { // from class: net.one97.storefront.customviews.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                RecoBottomSheetFragment.dismissErrorBanner$default(this.njNibPNp, false, 1, null);
            }
        };
        this.errorBannerDismissRunnable = runnable2;
        Handler handler2 = this.errorBannerDismissHandler;
        if (handler2 != null) {
            Intrinsics.checkNotNull(runnable2);
            handler2.postDelayed(runnable2, 2000L);
        }
    }

    /* JADX INFO: renamed from: getCallback$storefront_release, reason: from getter */
    public final OnDismissActionListener getCallback() {
        return this.callback;
    }

    public final Context getContext(androidx.databinding.VI3TfJlk vI3TfJlk) {
        Intrinsics.checkNotNullParameter(vI3TfJlk, "<this>");
        return vI3TfJlk.getRoot().getContext();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        RecodismissalViewModel recodismissalViewModel = this.recoDismissalViewModel;
        if (recodismissalViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recoDismissalViewModel");
            recodismissalViewModel = null;
        }
        Integer num = (Integer) recodismissalViewModel.getLoadingPosition().getValue();
        if (num == null || num.intValue() != -1) {
            LogUtils.d("RecoBottomSheetFragment", "Not dismissing recco since api in progress");
        } else {
            this.dismissDueTo = SFConstants.RECCO_BOTTOM_ON_DISMISS.OUTSIDE_CLICK;
            super.onCancel(dialog);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(2, R.style.RecoBottomSheetDialog);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.recoDismissalViewModel = (RecodismissalViewModel) new KpPYc30(this).eszJ2B0a(RecodismissalViewModel.class);
        RecoBottomSheetBinding recoBottomSheetBinding = (RecoBottomSheetBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.reco_bottom_sheet, container, true);
        this.mBinder = recoBottomSheetBinding;
        if (recoBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding = null;
        }
        return recoBottomSheetBinding.getRoot();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        dismissErrorBanner$default(this, false, 1, null);
        Handler handler = this.errorBannerDismissHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.errorBannerDismissHandler = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Item item;
        Item item2;
        Item item3;
        Item item4;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        RecodismissalViewModel recodismissalViewModel = this.recoDismissalViewModel;
        if (recodismissalViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recoDismissalViewModel");
            recodismissalViewModel = null;
        }
        Integer num = (Integer) recodismissalViewModel.getLoadingPosition().getValue();
        if ((num == null || num.intValue() != -1) && this.dismissDueTo != SFConstants.RECCO_BOTTOM_ON_DISMISS.USER_CANCEL_CLICK) {
            LogUtils.d("RecoBottomSheetFragment", "Preventing dismiss during API progress - queued dismiss blocked");
            return;
        }
        SFConstants.RECCO_BOTTOM_ON_DISMISS recco_bottom_on_dismiss = this.dismissDueTo;
        if (recco_bottom_on_dismiss == SFConstants.RECCO_BOTTOM_ON_DISMISS.OUTSIDE_CLICK && (item3 = this.item) != null) {
            RecoUtils.Companion companion = RecoUtils.INSTANCE;
            if (item3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(TooltipItemAddressModel.TYPE_ITEM);
                item4 = null;
            } else {
                item4 = item3;
            }
            RecoUtils.Companion.fireCustomActionEvent$default(companion, SFConstants.DISMISSAL_SHEET_TAP_OUTSIDE, SFConstants.BOTTOM_SHEET_TAP_OUTSIDE, null, item4, null, 16, null);
        } else if (recco_bottom_on_dismiss == SFConstants.RECCO_BOTTOM_ON_DISMISS.USER_CANCEL_CLICK && (item = this.item) != null) {
            RecoUtils.Companion companion2 = RecoUtils.INSTANCE;
            if (item == null) {
                Intrinsics.throwUninitializedPropertyAccessException(TooltipItemAddressModel.TYPE_ITEM);
                item2 = null;
            } else {
                item2 = item;
            }
            RecoUtils.Companion.fireCustomActionEvent$default(companion2, SFConstants.MENU_OPTION_CANCEL, "Cancel", null, item2, null, 16, null);
        }
        LogUtils.d("RecoBottomSheetFragment", "Dismissing");
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        if (isVisible()) {
            this.dismissDueTo = SFConstants.RECCO_BOTTOM_ON_DISMISS.ON_PAUSE;
            dismiss();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecoBottomSheetBinding recoBottomSheetBinding = this.mBinder;
        RecodismissalViewModel recodismissalViewModel = null;
        if (recoBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding = null;
        }
        recoBottomSheetBinding.recoDismissCancel.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.customviews.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RecoBottomSheetFragment.onViewCreated$lambda$0(this.njNibPNp, view2);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(SFConstants.RECO_DISMISSAL_VIEW);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.Item");
            this.item = (Item) serializable;
            this.itemPosition = arguments.getInt(SFConstants.RECO_POSITION);
            this.customAction = new CustomAction.Builder().setISFContainerDataProvider(new RecoBottomSheetFragment$onViewCreated$2$1(arguments.getBoolean("is_dark", false))).build();
        }
        RecoBottomSheetBinding recoBottomSheetBinding2 = this.mBinder;
        if (recoBottomSheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding2 = null;
        }
        TextView recoDismissCancel = recoBottomSheetBinding2.recoDismissCancel;
        Intrinsics.checkNotNullExpressionValue(recoDismissCancel, "recoDismissCancel");
        SFPaletteUtility.setSfTextColor(recoDismissCancel, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.title_color_regular, null, this.customAction));
        RecoBottomSheetBinding recoBottomSheetBinding3 = this.mBinder;
        if (recoBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding3 = null;
        }
        TextView recoDismissCancel2 = recoBottomSheetBinding3.recoDismissCancel;
        Intrinsics.checkNotNullExpressionValue(recoDismissCancel2, "recoDismissCancel");
        SFPalette.BG bg2 = SFPalette.BG.BOTTOMSHEET_BG_COLOR;
        int i10 = R.color.sf_new_white;
        SFPaletteUtility.setSfBgColor(recoDismissCancel2, SFPaletteUtility.createSfBgColor(bg2, i10, null, this.customAction));
        RecoBottomSheetBinding recoBottomSheetBinding4 = this.mBinder;
        if (recoBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding4 = null;
        }
        RecyclerView rvDismissActions = recoBottomSheetBinding4.rvDismissActions;
        Intrinsics.checkNotNullExpressionValue(rvDismissActions, "rvDismissActions");
        SFPaletteUtility.setSfBgColor(rvDismissActions, SFPaletteUtility.createSfBgColor(bg2, i10, null, this.customAction));
        RecoBottomSheetBinding recoBottomSheetBinding5 = this.mBinder;
        if (recoBottomSheetBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding5 = null;
        }
        TextView textView = recoBottomSheetBinding5.recoDismissCancel;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setForeground(widgetUtil.setCustomForeground(contextRequireContext, null, this.customAction));
        if (this.item == null || -1 == this.itemPosition) {
            this.dismissDueTo = SFConstants.RECCO_BOTTOM_ON_DISMISS.NEGATIVE_INDEX_CANCEL;
            dismiss();
        }
        RecodismissalViewModel recodismissalViewModel2 = this.recoDismissalViewModel;
        if (recodismissalViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recoDismissalViewModel");
            recodismissalViewModel2 = null;
        }
        Item item = this.item;
        if (item == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TooltipItemAddressModel.TYPE_ITEM);
            item = null;
        }
        recodismissalViewModel2.setCurrentItem(item);
        RecodismissalViewModel recodismissalViewModel3 = this.recoDismissalViewModel;
        if (recodismissalViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recoDismissalViewModel");
            recodismissalViewModel3 = null;
        }
        ArrayList<DismissRecoAction> dismissActions = recodismissalViewModel3.getDismissActions();
        if (dismissActions.isEmpty()) {
            this.dismissDueTo = SFConstants.RECCO_BOTTOM_ON_DISMISS.NEGATIVE_INDEX_CANCEL;
            dismiss();
            return;
        }
        RecoBottomSheetBinding recoBottomSheetBinding6 = this.mBinder;
        if (recoBottomSheetBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding6 = null;
        }
        Item item2 = this.item;
        if (item2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TooltipItemAddressModel.TYPE_ITEM);
            item2 = null;
        }
        recoBottomSheetBinding6.setItem(item2);
        Item item3 = this.item;
        if (item3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TooltipItemAddressModel.TYPE_ITEM);
            item3 = null;
        }
        this.adapter = new RecoDismissalAdapter(dismissActions, item3, this.customAction, new Function2() { // from class: net.one97.storefront.customviews.JQAVH
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecoBottomSheetFragment.onViewCreated$lambda$2(this.njNibPNp, (DismissRecoAction) obj, ((Integer) obj2).intValue());
            }
        });
        RecoBottomSheetBinding recoBottomSheetBinding7 = this.mBinder;
        if (recoBottomSheetBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding7 = null;
        }
        recoBottomSheetBinding7.rvDismissActions.setLayoutManager(new LinearLayoutManager(getActivity()));
        RecoBottomSheetBinding recoBottomSheetBinding8 = this.mBinder;
        if (recoBottomSheetBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding8 = null;
        }
        recoBottomSheetBinding8.rvDismissActions.setAdapter(this.adapter);
        RecoBottomSheetBinding recoBottomSheetBinding9 = this.mBinder;
        if (recoBottomSheetBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinder");
            recoBottomSheetBinding9 = null;
        }
        recoBottomSheetBinding9.executePendingBindings();
        RecodismissalViewModel recodismissalViewModel4 = this.recoDismissalViewModel;
        if (recodismissalViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recoDismissalViewModel");
            recodismissalViewModel4 = null;
        }
        recodismissalViewModel4.getLoadingPosition().observe(getViewLifecycleOwner(), new RecoBottomSheetFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.storefront.customviews.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecoBottomSheetFragment.onViewCreated$lambda$3(this.njNibPNp, (Integer) obj);
            }
        }));
        RecodismissalViewModel recodismissalViewModel5 = this.recoDismissalViewModel;
        if (recodismissalViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recoDismissalViewModel");
            recodismissalViewModel5 = null;
        }
        recodismissalViewModel5.getApiResult().observe(getViewLifecycleOwner(), new RecoBottomSheetFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.storefront.customviews.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecoBottomSheetFragment.onViewCreated$lambda$4(this.njNibPNp, (Boolean) obj);
            }
        }));
        RecodismissalViewModel recodismissalViewModel6 = this.recoDismissalViewModel;
        if (recodismissalViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recoDismissalViewModel");
            recodismissalViewModel6 = null;
        }
        recodismissalViewModel6.getCloseBottomSheet().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: net.one97.storefront.customviews.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecoBottomSheetFragment.onViewCreated$lambda$5(this.njNibPNp, (Boolean) obj);
            }
        }));
        RecodismissalViewModel recodismissalViewModel7 = this.recoDismissalViewModel;
        if (recodismissalViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recoDismissalViewModel");
        } else {
            recodismissalViewModel = recodismissalViewModel7;
        }
        recodismissalViewModel.getFireDeepLink().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: net.one97.storefront.customviews.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecoBottomSheetFragment.onViewCreated$lambda$6(this.njNibPNp, (Item) obj);
            }
        }));
    }

    public final void setCallback$storefront_release(OnDismissActionListener onDismissActionListener) {
        this.callback = onDismissActionListener;
    }

    public final void setOnDismissActionListener(OnDismissActionListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }
}
