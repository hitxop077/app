package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTRecentlyUsedIrctcIdItemBinding extends VI3TfJlk {
    public final EditText etEnterExistingIrctcId;
    public final ImageView ivClearEditText;
    public final RadioButton rbIrctcId;
    public final TextView tvErrorMessage;
    public final TextView tvForgotPassword;
    public final TextView tvIrctcId;
    public final TextView tvIrctcIdMonthlyCount;
    public final View vwHorizontal;

    public PreTRecentlyUsedIrctcIdItemBinding(Object obj, View view, int i10, EditText editText, ImageView imageView, RadioButton radioButton, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view2) {
        super(obj, view, i10);
        this.etEnterExistingIrctcId = editText;
        this.ivClearEditText = imageView;
        this.rbIrctcId = radioButton;
        this.tvErrorMessage = textView;
        this.tvForgotPassword = textView2;
        this.tvIrctcId = textView3;
        this.tvIrctcIdMonthlyCount = textView4;
        this.vwHorizontal = view2;
    }

    public static PreTRecentlyUsedIrctcIdItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTRecentlyUsedIrctcIdItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTRecentlyUsedIrctcIdItemBinding bind(View view, Object obj) {
        return (PreTRecentlyUsedIrctcIdItemBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_recently_used_irctc_id_item);
    }

    @Deprecated
    public static PreTRecentlyUsedIrctcIdItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTRecentlyUsedIrctcIdItemBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_recently_used_irctc_id_item, viewGroup, z10, obj);
    }

    public static PreTRecentlyUsedIrctcIdItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTRecentlyUsedIrctcIdItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTRecentlyUsedIrctcIdItemBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_recently_used_irctc_id_item, null, false, obj);
    }
}
