package net.one97.storefront.view.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.BottomSheetFragmentBinding;
import net.one97.storefront.listeners.IFragmentProvider;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.PreFetchedSfFragment;
import net.one97.storefront.view.fragment.SFBaseFragment;
import net.one97.storefront.view.viewmodel.SFSliderBaseViewModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0003J\u0019\u0010\"\u001a\u00020!2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003J!\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lnet/one97/storefront/view/activity/CustomBottomSheetDialog;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "", "applyEntryAnimation", "Landroid/view/View;", "bottomSheet", "", "percent", "setupFullHeight", "(Landroid/view/View;Ljava/lang/String;)V", "outSideView", "Landroid/widget/FrameLayout;", "container", "setupUiForPreFetchedResponse", "(Landroid/view/View;Landroid/widget/FrameLayout;)V", "setObserver", "setCloseButtonObserver", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$W7Cnq5;", "getBottomSheetBehaviourCallback", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior$W7Cnq5;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onPause", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onStart", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lnet/one97/storefront/databinding/BottomSheetFragmentBinding;", "binding", "Lnet/one97/storefront/databinding/BottomSheetFragmentBinding;", "Landroid/view/ViewGroup;", "screenName", "Ljava/lang/String;", "", "isAnimationDisabled", "Z", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomBottomSheetDialog extends com.google.android.material.bottomsheet.RFQ3AA8 {
    private static final float SLIDER_VERTICAL_OFFSET;
    public static final String TAG = "CustomBottomSheetDialog";
    private BottomSheetFragmentBinding binding;
    private ViewGroup bottomSheet;
    private boolean isAnimationDisabled;
    private String screenName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/activity/CustomBottomSheetDialog$Companion;", "", "<init>", "()V", "SLIDER_VERTICAL_OFFSET", "", "getSLIDER_VERTICAL_OFFSET", "()F", RkpDetection.RKP_TAG, "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float getSLIDER_VERTICAL_OFFSET() {
            return CustomBottomSheetDialog.SLIDER_VERTICAL_OFFSET;
        }

        private Companion() {
        }
    }

    static {
        SLIDER_VERTICAL_OFFSET = Build.VERSION.SDK_INT < 35 ? 30.0f : 0.0f;
    }

    private final void applyEntryAnimation() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(R.style.SFSliderDialogAnimation);
    }

    private final BottomSheetBehavior.W7Cnq5 getBottomSheetBehaviourCallback() {
        return new BottomSheetBehavior.W7Cnq5() { // from class: net.one97.storefront.view.activity.CustomBottomSheetDialog.getBottomSheetBehaviourCallback.1
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (newState == 5) {
                    ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
                    Context context = CustomBottomSheetDialog.this.getContext();
                    String str = CustomBottomSheetDialog.this.screenName;
                    if (str == null) {
                        str = "default";
                    }
                    communicationListener.sendCustomGTMEvents(context, GAUtil.KEY_SF_SLIDER, GAUtil.KEY_SWIPE_DOWN_DISMISS, null, null, str, null);
                    androidx.lifecycle.IMpOqqn.eszJ2B0a(CustomBottomSheetDialog.this).eLbhX59K(new CustomBottomSheetDialog$getBottomSheetBehaviourCallback$1$onStateChanged$1(CustomBottomSheetDialog.this, null));
                    FragmentActivity activity = CustomBottomSheetDialog.this.getActivity();
                    if (activity != null) {
                        ((SFSliderActivity) activity).finish();
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(CustomBottomSheetDialog customBottomSheetDialog, View view) {
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        Context context = customBottomSheetDialog.getContext();
        String str = customBottomSheetDialog.screenName;
        if (str == null) {
            str = "default";
        }
        communicationListener.sendCustomGTMEvents(context, GAUtil.KEY_SF_SLIDER, "cross_button_dismiss", null, null, str, null);
        customBottomSheetDialog.dismiss();
        FragmentActivity activity = customBottomSheetDialog.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.storefront.view.activity.SFSliderActivity");
        ((SFSliderActivity) activity).finish();
    }

    private final void setCloseButtonObserver() {
        FragmentActivity activity = getActivity();
        if (activity == null || getDialog() == null) {
            return;
        }
        ((SFSliderBaseViewModel) new KpPYc30(activity).eszJ2B0a(SFSliderBaseViewModel.class)).getCrossButtonLiveData().observe(getViewLifecycleOwner(), new SFSliderActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.storefront.view.activity.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomBottomSheetDialog.setCloseButtonObserver$lambda$11$lambda$10$lambda$9(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setCloseButtonObserver$lambda$11$lambda$10$lambda$9(CustomBottomSheetDialog customBottomSheetDialog, Boolean bool) {
        if (bool != null && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            customBottomSheetDialog.dismiss();
            FragmentActivity activity = customBottomSheetDialog.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.storefront.view.activity.SFSliderActivity");
            ((SFSliderActivity) activity).finish();
        }
        return Unit.INSTANCE;
    }

    private final void setObserver() {
        FragmentActivity activity = getActivity();
        if (activity == null || getDialog() == null) {
            return;
        }
        ((SFSliderBaseViewModel) new KpPYc30(activity).eszJ2B0a(SFSliderBaseViewModel.class)).getHeaderLiveData().observe(getViewLifecycleOwner(), new SFSliderActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.storefront.view.activity.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomBottomSheetDialog.setObserver$lambda$7$lambda$6$lambda$5(this.njNibPNp, (net.one97.storefront.modal.sfcommon.View) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setObserver$lambda$7$lambda$6$lambda$5(CustomBottomSheetDialog customBottomSheetDialog, net.one97.storefront.modal.sfcommon.View view) {
        List<Item> items;
        BottomSheetFragmentBinding bottomSheetFragmentBinding = customBottomSheetDialog.binding;
        BottomSheetFragmentBinding bottomSheetFragmentBinding2 = null;
        if (bottomSheetFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bottomSheetFragmentBinding = null;
        }
        bottomSheetFragmentBinding.setHeaderWidget(view);
        BottomSheetFragmentBinding bottomSheetFragmentBinding3 = customBottomSheetDialog.binding;
        if (bottomSheetFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bottomSheetFragmentBinding3 = null;
        }
        bottomSheetFragmentBinding3.setHeaderWidgetItem((view == null || (items = view.getItems()) == null) ? null : (Item) CollectionsKt.getOrNull(items, 0));
        BottomSheetFragmentBinding bottomSheetFragmentBinding4 = customBottomSheetDialog.binding;
        if (bottomSheetFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            bottomSheetFragmentBinding2 = bottomSheetFragmentBinding4;
        }
        bottomSheetFragmentBinding2.executePendingBindings();
        return Unit.INSTANCE;
    }

    private final void setupFullHeight(View bottomSheet, String percent) {
        ViewParent parent = bottomSheet.getParent();
        if (parent instanceof CoordinatorLayout) {
            ViewGroup.LayoutParams layoutParams = ((CoordinatorLayout) parent).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).gravity = 80;
        }
        Integer intOrNull = StringsKt.toIntOrNull(percent);
        bottomSheet.getLayoutParams().height = (int) (((intOrNull != null ? intOrNull.intValue() : 100) / 100.0f) * (requireActivity().getResources().getDisplayMetrics().heightPixels - ViewUtils.convertDpToPixel(SLIDER_VERTICAL_OFFSET, requireContext())));
    }

    private final void setupUiForPreFetchedResponse(View outSideView, FrameLayout container) {
        outSideView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.activity.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismiss();
            }
        });
        BottomSheetFragmentBinding bottomSheetFragmentBinding = this.binding;
        if (bottomSheetFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bottomSheetFragmentBinding = null;
        }
        bottomSheetFragmentBinding.divider.setVisibility(4);
        int iConvertDpToPixel = requireActivity().getResources().getDisplayMetrics().heightPixels - ViewUtils.convertDpToPixel(SLIDER_VERTICAL_OFFSET, requireContext());
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.yiLiUsMh = iConvertDpToPixel;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
        container.setLayoutParams(layoutParams);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        applyEntryAnimation();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final Context contextRequireContext = requireContext();
        final int theme = getTheme();
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(contextRequireContext, theme) { // from class: net.one97.storefront.view.activity.CustomBottomSheetDialog$onCreateDialog$dialog$1
            @Override // androidx.activity.Gyx10a, android.app.Dialog
            public void onBackPressed() {
                Fragment fragmentIQPti = this.this$0.getChildFragmentManager().iQPti(SFBaseFragment.TAG);
                if (fragmentIQPti instanceof SFBaseFragment) {
                    if (!((SFBaseFragment) fragmentIQPti).onBackPressSFSupported()) {
                        LogUtils.d(CustomBottomSheetDialog.TAG, "vertical true");
                        return;
                    }
                    LogUtils.d(CustomBottomSheetDialog.TAG, "sf true");
                    super.onBackPressed();
                    dismiss();
                    FragmentActivity activity = this.this$0.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.storefront.view.activity.SFSliderActivity");
                    ((SFSliderActivity) activity).finish();
                }
            }
        };
        bottomSheetDialog.setCancelable(false);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ISFCommunicationListener communicationListener;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = (BottomSheetFragmentBinding) DataBindingUtils.getViewBindingFromView(container, inflater.inflate(R.layout.bottom_sheet_fragment, container, false));
        Context context = getContext();
        BottomSheetFragmentBinding bottomSheetFragmentBinding = null;
        if (context != null) {
            SFArtifact sFArtifact = SFArtifact.getInstance();
            Boolean boolValueOf = (sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) ? null : Boolean.valueOf(communicationListener.isDarkThemeEnabled(context));
            BottomSheetFragmentBinding bottomSheetFragmentBinding2 = this.binding;
            if (bottomSheetFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bottomSheetFragmentBinding2 = null;
            }
            SFSliderActivityKt.applySfSliderHeaderPalette(bottomSheetFragmentBinding2, context, SFSliderActivityKt.sfSliderHeaderCustomAction(boolValueOf != null ? boolValueOf.booleanValue() : false));
        }
        if (Build.VERSION.SDK_INT == 35) {
            BottomSheetFragmentBinding bottomSheetFragmentBinding3 = this.binding;
            if (bottomSheetFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                bottomSheetFragmentBinding3 = null;
            }
            bottomSheetFragmentBinding3.bottomBarTransparentOverlay.setVisibility(0);
        }
        BottomSheetFragmentBinding bottomSheetFragmentBinding4 = this.binding;
        if (bottomSheetFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            bottomSheetFragmentBinding = bottomSheetFragmentBinding4;
        }
        View root = bottomSheetFragmentBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.storefront.view.activity.SFSliderActivity");
        ((SFSliderActivity) activity).finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        Window window;
        super.onPause();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(R.style.SFSliderDialogAnimation2);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        FragmentActivity activity;
        FragmentActivity activity2;
        String string;
        Uri uri;
        try {
            super.onStart();
            if (this.bottomSheet != null || (activity = getActivity()) == null || activity.isFinishing() || (activity2 = getActivity()) == null || activity2.isDestroyed()) {
                return;
            }
            Dialog dialog = getDialog();
            String queryParameter = null;
            queryParameter = null;
            queryParameter = null;
            ViewGroup viewGroup = dialog != null ? (ViewGroup) dialog.findViewById(R.id.design_bottom_sheet) : null;
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
            this.bottomSheet = viewGroup;
            if (viewGroup != null) {
                viewGroup.setBackgroundTintList(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(viewGroup.getContext(), R.color.sf_transparent)));
            }
            ViewGroup viewGroup2 = this.bottomSheet;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundColor(0);
            }
            Bundle arguments = getArguments();
            if ((arguments != null ? arguments.getSerializable(SFConstants.PRE_FETCHED_RESPONSE) : null) != null) {
                Dialog dialog2 = getDialog();
                View viewFindViewById = dialog2 != null ? dialog2.findViewById(R.id.touch_outside) : null;
                Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.View");
                Dialog dialog3 = getDialog();
                FrameLayout frameLayout = dialog3 != null ? (FrameLayout) dialog3.findViewById(R.id.content_frame) : null;
                Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type android.widget.FrameLayout");
                setupUiForPreFetchedResponse(viewFindViewById, frameLayout);
            } else {
                Bundle arguments2 = getArguments();
                if (arguments2 != null && (string = arguments2.getString("deeplink")) != null && (uri = Uri.parse(string)) != null) {
                    queryParameter = uri.getQueryParameter("height");
                }
                if (queryParameter == null) {
                    queryParameter = "";
                }
                ViewGroup viewGroup3 = this.bottomSheet;
                Intrinsics.checkNotNull(viewGroup3);
                setupFullHeight(viewGroup3, queryParameter);
            }
            ViewGroup viewGroup4 = this.bottomSheet;
            Intrinsics.checkNotNull(viewGroup4);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewGroup4);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setFitToContents(true);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.addBottomSheetCallback(getBottomSheetBehaviourCallback());
            Dialog dialog4 = getDialog();
            if (dialog4 != null) {
                dialog4.show();
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        SFBaseFragment sFFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        BottomSheetFragmentBinding bottomSheetFragmentBinding = null;
        String string = arguments != null ? arguments.getString("deeplink") : null;
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable(SFConstants.PRE_FETCHED_RESPONSE) : null;
        if (string != null && string.length() != 0) {
            this.screenName = Uri.parse(string).getQueryParameter("screen");
        }
        if (serializable != null) {
            sFFragment = new PreFetchedSfFragment();
        } else {
            IFragmentProvider sliderFragmentProvider = SFArtifact.getInstance().getCommunicationListener().getSliderFragmentProvider(this.screenName);
            sFFragment = sliderFragmentProvider != null ? sliderFragmentProvider.getSFFragment() : null;
        }
        if (sFFragment != null) {
            Bundle arguments3 = sFFragment.getArguments();
            if (arguments3 == null) {
                arguments3 = new Bundle();
            }
            arguments3.putString("deeplink", string);
            arguments3.putSerializable(SFConstants.PRE_FETCHED_RESPONSE, serializable);
            sFFragment.setArguments(arguments3);
            getChildFragmentManager().rtsRj().n84TFkA9(R.id.content_frame, sFFragment, SFBaseFragment.TAG).zPJpxWz();
        }
        if (sFFragment != null && sFFragment.isHeaderSFSupported()) {
            setObserver();
        }
        setCloseButtonObserver();
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        Context context = getContext();
        String str = this.screenName;
        if (str == null) {
            str = "default";
        }
        communicationListener.sendCustomGTMEvents(context, GAUtil.KEY_SF_SLIDER, GAUtil.KEY_SLIDER_OPENED, null, null, str, null);
        BottomSheetFragmentBinding bottomSheetFragmentBinding2 = this.binding;
        if (bottomSheetFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            bottomSheetFragmentBinding = bottomSheetFragmentBinding2;
        }
        bottomSheetFragmentBinding.sliderCross.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.activity.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CustomBottomSheetDialog.onViewCreated$lambda$4(this.njNibPNp, view2);
            }
        });
    }
}
