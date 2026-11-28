package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import net.one97.paytm.design.v3.components.PaytmButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class EbdConfirmBottomSheetBinding extends androidx.databinding.VI3TfJlk {
    public final TextView bankAccountNumberLabel;
    public final TextView bankAccountNumberValue;
    public final TextView bankNameLabel;
    public final TextView bankNameValue;
    public final TextView bankVerifiedNameLabel;
    public final TextView bankVerifiedNameValue;
    public final ImageView closeButton;
    public final ConstraintLayout contentParent;
    public final TextView editBtn;
    public final Group ifscGroup;
    public final TextView ifscLabel;
    public final TextView ifscValue;
    public final NestedScrollView nsvParent;
    public final PaytmButtonV3 proceedButton;
    public final TextView title;

    public EbdConfirmBottomSheetBinding(Object obj, View view, int i10, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, ImageView imageView, ConstraintLayout constraintLayout, TextView textView7, Group group, TextView textView8, TextView textView9, NestedScrollView nestedScrollView, PaytmButtonV3 paytmButtonV3, TextView textView10) {
        super(obj, view, i10);
        this.bankAccountNumberLabel = textView;
        this.bankAccountNumberValue = textView2;
        this.bankNameLabel = textView3;
        this.bankNameValue = textView4;
        this.bankVerifiedNameLabel = textView5;
        this.bankVerifiedNameValue = textView6;
        this.closeButton = imageView;
        this.contentParent = constraintLayout;
        this.editBtn = textView7;
        this.ifscGroup = group;
        this.ifscLabel = textView8;
        this.ifscValue = textView9;
        this.nsvParent = nestedScrollView;
        this.proceedButton = paytmButtonV3;
        this.title = textView10;
    }

    public static EbdConfirmBottomSheetBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static EbdConfirmBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static EbdConfirmBottomSheetBinding bind(View view, Object obj) {
        return (EbdConfirmBottomSheetBinding) androidx.databinding.VI3TfJlk.bind(obj, view, p760z3.VVpVRy.ebd_confirm_bottom_sheet);
    }

    @Deprecated
    public static EbdConfirmBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (EbdConfirmBottomSheetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.ebd_confirm_bottom_sheet, viewGroup, z10, obj);
    }

    public static EbdConfirmBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static EbdConfirmBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EbdConfirmBottomSheetBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.ebd_confirm_bottom_sheet, null, false, obj);
    }
}
