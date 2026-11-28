package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTIrctcUserIdEditTextLayoutBinding extends VI3TfJlk {
    public final ConstraintLayout clIrctcUserIdEditText;
    public final EditText etIrctcUserId;
    public final ImageView ivUserIcon;
    public final TextView tvErrorMessage;
    public final TextView tvForgotId;
    public final TextView tvHint;

    public PreTIrctcUserIdEditTextLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, EditText editText, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.clIrctcUserIdEditText = constraintLayout;
        this.etIrctcUserId = editText;
        this.ivUserIcon = imageView;
        this.tvErrorMessage = textView;
        this.tvForgotId = textView2;
        this.tvHint = textView3;
    }

    public static PreTIrctcUserIdEditTextLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTIrctcUserIdEditTextLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTIrctcUserIdEditTextLayoutBinding bind(View view, Object obj) {
        return (PreTIrctcUserIdEditTextLayoutBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_irctc_user_id_edit_text_layout);
    }

    @Deprecated
    public static PreTIrctcUserIdEditTextLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTIrctcUserIdEditTextLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_user_id_edit_text_layout, viewGroup, z10, obj);
    }

    public static PreTIrctcUserIdEditTextLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTIrctcUserIdEditTextLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTIrctcUserIdEditTextLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_irctc_user_id_edit_text_layout, null, false, obj);
    }
}
