package Nm;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.SUkpKn2;
import net.one97.paytm.scannpay.R;
import net.one97.paytm.scannpay.databinding.WWebLoginDialogBinding;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"LNm/N1vNRFSd;", "Lnet/one97/paytm/design/element/SUkpKn2;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "onCreateDialog", "(Landroid/os/Bundle;)Lcom/google/android/material/bottomsheet/BottomSheetDialog;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/View$OnClickListener;", "listener", "tGEOvI2", "(Landroid/view/View$OnClickListener;)V", "Landroid/content/DialogInterface$OnDismissListener;", "zECWbFJ", "(Landroid/content/DialogInterface$OnDismissListener;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onDestroyView", "", "dxmdhl6", "()I", "Lnet/one97/paytm/scannpay/databinding/WWebLoginDialogBinding;", "njNibPNp", "Lnet/one97/paytm/scannpay/databinding/WWebLoginDialogBinding;", "binding", "vo5p9AUA", "Landroid/view/View$OnClickListener;", "mOnProceedClickListener", "gmzPK", "Landroid/content/DialogInterface$OnDismissListener;", "mOnDismissListener", "zYD7SXW6", "MY3jR", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends SUkpKn2 {

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public DialogInterface.OnDismissListener mOnDismissListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public WWebLoginDialogBinding binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public View.OnClickListener mOnProceedClickListener;

    /* JADX INFO: renamed from: Nm.N1vNRFSd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd aXYSYCVY(FragmentManager fragmentManager, View.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener) {
            return eszJ2B0a(new N1vNRFSd(), fragmentManager, onClickListener, onDismissListener);
        }

        public final N1vNRFSd eszJ2B0a(N1vNRFSd dialog, FragmentManager fragmentManager, View.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            if (fragmentManager == null) {
                return null;
            }
            dialog.tGEOvI2(onClickListener);
            dialog.zECWbFJ(onDismissListener);
            dialog.show(fragmentManager, "WebLoginAlertDialog");
            return dialog;
        }

        public Companion() {
        }
    }

    public static final void oBgel(N1vNRFSd n1vNRFSd, View view) {
        n1vNRFSd.dismiss();
    }

    public static final void oXxpXY(N1vNRFSd n1vNRFSd, View view) {
        View.OnClickListener onClickListener = n1vNRFSd.mOnProceedClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public final int dxmdhl6() {
        return Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0() ? R.style.Theme_Paytm_Ultra_NoActionBar : R.style.Theme_Paytm_Light_NoActionBar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        WWebLoginDialogBinding wWebLoginDialogBindingInflate = WWebLoginDialogBinding.inflate(inflater.cloneInContext(new ContextThemeWrapper(inflater.getContext(), dxmdhl6())), container, false);
        this.binding = wWebLoginDialogBindingInflate;
        LinearLayout root = wWebLoginDialogBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.mOnProceedClickListener = null;
        this.mOnDismissListener = null;
        this.binding = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        PaytmButton paytmButton;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        WWebLoginDialogBinding wWebLoginDialogBinding = this.binding;
        if (wWebLoginDialogBinding != null && (paytmButton = wWebLoginDialogBinding.wCustomDialogBtnPositive) != null) {
            paytmButton.setOnClickListener(new View.OnClickListener() { // from class: Nm.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    N1vNRFSd.oXxpXY(this.njNibPNp, view2);
                }
            });
        }
        view.findViewById(R.id.w_custom_dialog_close).setOnClickListener(new View.OnClickListener() { // from class: Nm.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                N1vNRFSd.oBgel(this.njNibPNp, view2);
            }
        });
    }

    public final void tGEOvI2(View.OnClickListener listener) {
        this.mOnProceedClickListener = listener;
    }

    public final void zECWbFJ(DialogInterface.OnDismissListener listener) {
        this.mOnDismissListener = listener;
    }

    @Override // net.one97.paytm.design.element.SUkpKn2, com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public BottomSheetDialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        bottomSheetDialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return bottomSheetDialogOnCreateDialog;
    }
}
