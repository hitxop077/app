package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTNewUserIrctcDetailsBottomsheetLayoutBinding extends VI3TfJlk {
    public final Button btnProceed;
    public final PreTIrctcUserIdEditTextLayoutBinding includeIrctcUserIdEditTextLayout;
    public final ImageView ivClose;
    public final ImageView ivIrctcIcon;
    public final TextView tvCreateNewIrctcAccount;
    public final TextView tvDescription;
    public final TextView tvTitle;

    public PreTNewUserIrctcDetailsBottomsheetLayoutBinding(Object obj, View view, int i10, Button button, PreTIrctcUserIdEditTextLayoutBinding preTIrctcUserIdEditTextLayoutBinding, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.btnProceed = button;
        this.includeIrctcUserIdEditTextLayout = preTIrctcUserIdEditTextLayoutBinding;
        this.ivClose = imageView;
        this.ivIrctcIcon = imageView2;
        this.tvCreateNewIrctcAccount = textView;
        this.tvDescription = textView2;
        this.tvTitle = textView3;
    }

    public static PreTNewUserIrctcDetailsBottomsheetLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTNewUserIrctcDetailsBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTNewUserIrctcDetailsBottomsheetLayoutBinding bind(View view, Object obj) {
        return (PreTNewUserIrctcDetailsBottomsheetLayoutBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_new_user_irctc_details_bottomsheet_layout);
    }

    @Deprecated
    public static PreTNewUserIrctcDetailsBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTNewUserIrctcDetailsBottomsheetLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_new_user_irctc_details_bottomsheet_layout, viewGroup, z10, obj);
    }

    public static PreTNewUserIrctcDetailsBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTNewUserIrctcDetailsBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTNewUserIrctcDetailsBottomsheetLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_new_user_irctc_details_bottomsheet_layout, null, false, obj);
    }
}
