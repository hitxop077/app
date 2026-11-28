package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTConfirmIrctcDetailsBottomsheetLayoutBinding extends VI3TfJlk {
    public final Button btnProceed;
    public final PreTRecentlyUsedIrctcIdItemBinding clEnterExistingIrctcId;
    public final Group groupViewMoreOrLess;
    public final ImageView ivClose;
    public final ImageView ivCreateNewIrctcAccount;
    public final ImageView ivViewMoreOrLess;
    public final RecyclerView rvRecentlyUsedIrctcIds;
    public final TextView tvBody;
    public final TextView tvCreateNewIrctcAccount;
    public final TextView tvForgotIrctcUserId;
    public final TextView tvSelectFromRecentlyUsedIrctcIds;
    public final TextView tvTitle;
    public final TextView tvViewMoreOrLess;
    public final View vwCreateNewIrctcAccount;
    public final View vwViewMoreOrLess;

    public PreTConfirmIrctcDetailsBottomsheetLayoutBinding(Object obj, View view, int i10, Button button, PreTRecentlyUsedIrctcIdItemBinding preTRecentlyUsedIrctcIdItemBinding, Group group, ImageView imageView, ImageView imageView2, ImageView imageView3, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view2, View view3) {
        super(obj, view, i10);
        this.btnProceed = button;
        this.clEnterExistingIrctcId = preTRecentlyUsedIrctcIdItemBinding;
        this.groupViewMoreOrLess = group;
        this.ivClose = imageView;
        this.ivCreateNewIrctcAccount = imageView2;
        this.ivViewMoreOrLess = imageView3;
        this.rvRecentlyUsedIrctcIds = recyclerView;
        this.tvBody = textView;
        this.tvCreateNewIrctcAccount = textView2;
        this.tvForgotIrctcUserId = textView3;
        this.tvSelectFromRecentlyUsedIrctcIds = textView4;
        this.tvTitle = textView5;
        this.tvViewMoreOrLess = textView6;
        this.vwCreateNewIrctcAccount = view2;
        this.vwViewMoreOrLess = view3;
    }

    public static PreTConfirmIrctcDetailsBottomsheetLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTConfirmIrctcDetailsBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTConfirmIrctcDetailsBottomsheetLayoutBinding bind(View view, Object obj) {
        return (PreTConfirmIrctcDetailsBottomsheetLayoutBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_confirm_irctc_details_bottomsheet_layout);
    }

    @Deprecated
    public static PreTConfirmIrctcDetailsBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTConfirmIrctcDetailsBottomsheetLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_confirm_irctc_details_bottomsheet_layout, viewGroup, z10, obj);
    }

    public static PreTConfirmIrctcDetailsBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTConfirmIrctcDetailsBottomsheetLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTConfirmIrctcDetailsBottomsheetLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_confirm_irctc_details_bottomsheet_layout, null, false, obj);
    }
}
