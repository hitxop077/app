package net.one97.paytm.nativesdk.orflow;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.storefront.modal.sfcommon.Item;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\b'\u0018\u0000 42\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H&¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010\"J\u0015\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020 ¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0003R\"\u0010)\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010$\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010/\u001a\u0004\b0\u0010\"\"\u0004\b1\u0010&R\u0011\u00103\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b2\u0010\"¨\u00065"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "", "getLayoutId", "()I", "initView", "addBottomSheetBehaviour", "", "isHideable", "()Z", "isBottomSheetCancelable", "saveActivityFromFinish", "dismiss", "(Z)V", SDKConstants.INTENT_ACTION_ENABLE_UI_INTERATION, SDKConstants.INTENT_ACTION_DISABLE_UI_INTERATION, "mView", "Landroid/view/View;", "getMView", "()Landroid/view/View;", "setMView", "(Landroid/view/View;)V", "Z", "getSaveActivityFromFinish", "setSaveActivityFromFinish", "getIsmViewInitialed", "ismViewInitialed", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseBottomSheetDialogFragment extends W7Cnq5 {
    private static final String TAG = "BaseBottomSheetDialogFragment";
    public View mView;
    private boolean saveActivityFromFinish;
    public static final int $stable = 8;

    public void addBottomSheetBehaviour() {
        Object parent = getMView().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        view.setBackgroundColor(RFQ3AA8.eLbhX59K(context, R.color.transparent));
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        if (behavior == null || !(behavior instanceof BottomSheetBehavior)) {
            return;
        }
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) behavior;
        bottomSheetBehavior.setHideable(isHideable());
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
        bottomSheetBehavior.setPeekHeight(DeviceInfoUtils.getScreenHeight(activity));
        bottomSheetBehavior.setState(3);
        bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.W7Cnq5() { // from class: net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment.addBottomSheetBehaviour.1
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (newState == 5) {
                    BaseBottomSheetDialogFragment.this.dismissAllowingStateLoss();
                }
            }
        });
    }

    public final void dismiss(boolean saveActivityFromFinish) {
        this.saveActivityFromFinish = saveActivityFromFinish;
        dismissAllowingStateLoss();
    }

    public final boolean getIsmViewInitialed() {
        return this.mView != null;
    }

    public abstract int getLayoutId();

    public final View getMView() {
        View view = this.mView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public final boolean getSaveActivityFromFinish() {
        return this.saveActivityFromFinish;
    }

    public abstract void initView();

    public boolean isBottomSheetCancelable() {
        return true;
    }

    public boolean isHideable() {
        return true;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        addBottomSheetBehaviour();
        initView();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(SdkThemeUtils.wrapWithTheme(context));
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.DialogStyle);
        setCancelable(isBottomSheetCancelable());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setMView(inflater.inflate(getLayoutId(), container, false));
        return getMView();
    }

    public final void setMView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mView = view;
    }

    public final void setSaveActivityFromFinish(boolean z10) {
        this.saveActivityFromFinish = z10;
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            UvR31Td uvR31TdRtsRj = manager.rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.ivfTYNl(this, tag);
            uvR31TdRtsRj.qLLw0g();
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public void disableUiInteraction() {
    }

    public void enableUiInteraction() {
    }
}
