package com.paytmmoney.lite.mod;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmmoney.lite.mod.databinding.PmDialogLatoutBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0003J!\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/paytmmoney/lite/mod/DialogFragment;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onResume", "", "getTheme", "()I", "Lcom/paytmmoney/lite/mod/databinding/PmDialogLatoutBinding;", "_binding", "Lcom/paytmmoney/lite/mod/databinding/PmDialogLatoutBinding;", "getBinding", "()Lcom/paytmmoney/lite/mod/databinding/PmDialogLatoutBinding;", "binding", "Factory", "TransactionProcess", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DialogFragment extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private PmDialogLatoutBinding _binding;

    /* JADX INFO: renamed from: com.paytmmoney.lite.mod.DialogFragment$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/paytmmoney/lite/mod/DialogFragment$Factory;", "", "()V", "newInstance", "Lcom/paytmmoney/lite/mod/DialogFragment;", "args", "Landroid/os/Bundle;", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final DialogFragment newInstance(Bundle args) {
            DialogFragment dialogFragment = new DialogFragment();
            dialogFragment.setArguments(args);
            return dialogFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/paytmmoney/lite/mod/DialogFragment$TransactionProcess;", "", "stopTransactionClicked", "", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface TransactionProcess {
        void stopTransactionClicked();
    }

    private final PmDialogLatoutBinding getBinding() {
        PmDialogLatoutBinding pmDialogLatoutBinding = this._binding;
        Intrinsics.checkNotNull(pmDialogLatoutBinding);
        return pmDialogLatoutBinding;
    }

    @JvmStatic
    public static final DialogFragment newInstance(Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$2(DialogFragment this$0, DialogInterface dialogInterface) {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        final FrameLayout frameLayout = bottomSheetDialog != null ? (FrameLayout) bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet) : null;
        if (frameLayout == null || (bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout)) == null) {
            return;
        }
        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.W7Cnq5() { // from class: com.paytmmoney.lite.mod.DialogFragment$onCreateDialog$1$1$1$1
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
            public void onSlide(View p10, float p11) {
                Intrinsics.checkNotNullParameter(p10, "p0");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
            public void onStateChanged(View p10, int newState) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                if (newState == 1) {
                    BottomSheetBehavior.from(frameLayout).setState(3);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(DialogFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(DialogFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaytmMoneyManager.INSTANCE.sendPulseEvent(this$0.getContext(), "Paytm_stocks_cancel_dialog", "pg_webview", "cancel_payment_selected", "", "", "");
        fc6oya3h.XbU7b activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.paytmmoney.lite.mod.DialogFragment.TransactionProcess");
        ((TransactionProcess) activity).stopTransactionClicked();
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        View view = getView();
        Object parent = view != null ? view.getParent() : null;
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setBackgroundColor(0);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ssvz6b3.MY3jR.aXYSYCVY(context);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setCanceledOnTouchOutside(true);
        bottomSheetDialog.setCancelable(true);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytmmoney.lite.mod.RFQ3AA8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                DialogFragment.onCreateDialog$lambda$2(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = PmDialogLatoutBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ssvz6b3.MY3jR.aXYSYCVY(activity);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().buttonNo.setOnClickListener(new View.OnClickListener() { // from class: com.paytmmoney.lite.mod.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DialogFragment.onViewCreated$lambda$3(this.njNibPNp, view2);
            }
        });
        getBinding().buttonYes.setOnClickListener(new View.OnClickListener() { // from class: com.paytmmoney.lite.mod.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DialogFragment.onViewCreated$lambda$4(this.njNibPNp, view2);
            }
        });
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        PaytmMoneyManager.INSTANCE.sendPulseEvent(getContext(), "Paytm_stocks_cancel_dialog", "pg_webview", "cancel_payment_dialog_shown", "", "", "");
        try {
            UvR31Td uvR31TdRtsRj = manager.rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.ivfTYNl(this, tag);
            uvR31TdRtsRj.qLLw0g();
        } catch (IllegalStateException e10) {
            e10.getMessage();
        }
    }
}
