package com.travel.train.databinding;

import F9.XbU7b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.travel.train.view.CustomBannerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PreTActivityTravelEmbedWebViewLayoutBinding extends VI3TfJlk {
    public final ConstraintLayout clAutofillIrctcPassword;
    public final ConstraintLayout clUserDetails;
    public final CustomBannerView customBanner;
    public final FrameLayout flWebviewContent;
    public final Group groupTrainIrctcDetails;
    public final PreTToolbarTravelLayoutBinding includeTravelToolbar;
    public final ImageView ivAutofillIrctcPassword;
    public final ImageView ivRightArrow;
    public final TextView tvAutofillIrctcPassword;
    public final TextView tvForgetIrctcId;
    public final TextView tvGenerateNewPassword;
    public final View vwHorizontal;

    public PreTActivityTravelEmbedWebViewLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CustomBannerView customBannerView, FrameLayout frameLayout, Group group, PreTToolbarTravelLayoutBinding preTToolbarTravelLayoutBinding, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, View view2) {
        super(obj, view, i10);
        this.clAutofillIrctcPassword = constraintLayout;
        this.clUserDetails = constraintLayout2;
        this.customBanner = customBannerView;
        this.flWebviewContent = frameLayout;
        this.groupTrainIrctcDetails = group;
        this.includeTravelToolbar = preTToolbarTravelLayoutBinding;
        this.ivAutofillIrctcPassword = imageView;
        this.ivRightArrow = imageView2;
        this.tvAutofillIrctcPassword = textView;
        this.tvForgetIrctcId = textView2;
        this.tvGenerateNewPassword = textView3;
        this.vwHorizontal = view2;
    }

    public static PreTActivityTravelEmbedWebViewLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static PreTActivityTravelEmbedWebViewLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static PreTActivityTravelEmbedWebViewLayoutBinding bind(View view, Object obj) {
        return (PreTActivityTravelEmbedWebViewLayoutBinding) VI3TfJlk.bind(obj, view, XbU7b.pre_t_activity_travel_embed_web_view_layout);
    }

    @Deprecated
    public static PreTActivityTravelEmbedWebViewLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (PreTActivityTravelEmbedWebViewLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_activity_travel_embed_web_view_layout, viewGroup, z10, obj);
    }

    public static PreTActivityTravelEmbedWebViewLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static PreTActivityTravelEmbedWebViewLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PreTActivityTravelEmbedWebViewLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, XbU7b.pre_t_activity_travel_embed_web_view_layout, null, false, obj);
    }
}
