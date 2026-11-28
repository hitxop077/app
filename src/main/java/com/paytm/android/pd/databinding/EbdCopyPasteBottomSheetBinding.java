package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import com.paytm.android.ebd.ui.EBDTextInputEditText;
import com.paytm.android.ebd.ui.EBDTextInputLayout;
import com.paytm.android.ebd.viewmodel.EBDViewModel;
import net.one97.paytm.design.v3.components.PaytmButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class EbdCopyPasteBottomSheetBinding extends androidx.databinding.VI3TfJlk {
    public final ImageView closeButton;
    protected EBDViewModel mViewModel;
    public final TextView message;
    public final PaytmButtonV3 pasteButton;
    public final PaytmButtonV3 proceedButton;
    public final EBDTextInputEditText ptietCopyPaste;
    public final EBDTextInputLayout ptilCopyPaste;
    public final TextView title;
    public final Barrier titleBarrier;
    public final TextView tvErrorMsg;

    public EbdCopyPasteBottomSheetBinding(Object obj, View view, int i10, ImageView imageView, TextView textView, PaytmButtonV3 paytmButtonV3, PaytmButtonV3 paytmButtonV4, EBDTextInputEditText eBDTextInputEditText, EBDTextInputLayout eBDTextInputLayout, TextView textView2, Barrier barrier, TextView textView3) {
        super(obj, view, i10);
        this.closeButton = imageView;
        this.message = textView;
        this.pasteButton = paytmButtonV3;
        this.proceedButton = paytmButtonV4;
        this.ptietCopyPaste = eBDTextInputEditText;
        this.ptilCopyPaste = eBDTextInputLayout;
        this.title = textView2;
        this.titleBarrier = barrier;
        this.tvErrorMsg = textView3;
    }

    public static EbdCopyPasteBottomSheetBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static EbdCopyPasteBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public EBDViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(EBDViewModel eBDViewModel);

    @Deprecated
    public static EbdCopyPasteBottomSheetBinding bind(View view, Object obj) {
        return (EbdCopyPasteBottomSheetBinding) androidx.databinding.VI3TfJlk.bind(obj, view, p760z3.VVpVRy.ebd_copy_paste_bottom_sheet);
    }

    @Deprecated
    public static EbdCopyPasteBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (EbdCopyPasteBottomSheetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.ebd_copy_paste_bottom_sheet, viewGroup, z10, obj);
    }

    public static EbdCopyPasteBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static EbdCopyPasteBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EbdCopyPasteBottomSheetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.ebd_copy_paste_bottom_sheet, null, false, obj);
    }
}
