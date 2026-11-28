package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class SfDeeplinkFragmentBinding extends VI3TfJlk {
    public final LinearLayout accFloatingNavContainer;
    public final ConstraintLayout deeplinkFragmentContainer;
    public final ImageView ivBack;
    public final AppCompatImageView ivTitleImage;
    public final View noNetworkLayout;
    public final ProgressBar pbLoading;
    public final RecyclerView rvSfWidgets;
    public final TextView tvTitle;
    public final View viewActionBar;

    public SfDeeplinkFragmentBinding(Object obj, View view, int i10, LinearLayout linearLayout, ConstraintLayout constraintLayout, ImageView imageView, AppCompatImageView appCompatImageView, View view2, ProgressBar progressBar, RecyclerView recyclerView, TextView textView, View view3) {
        super(obj, view, i10);
        this.accFloatingNavContainer = linearLayout;
        this.deeplinkFragmentContainer = constraintLayout;
        this.ivBack = imageView;
        this.ivTitleImage = appCompatImageView;
        this.noNetworkLayout = view2;
        this.pbLoading = progressBar;
        this.rvSfWidgets = recyclerView;
        this.tvTitle = textView;
        this.viewActionBar = view3;
    }

    public static SfDeeplinkFragmentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfDeeplinkFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SfDeeplinkFragmentBinding bind(View view, Object obj) {
        return (SfDeeplinkFragmentBinding) VI3TfJlk.bind(obj, view, GU39Hcg.sf_deeplink_fragment);
    }

    @Deprecated
    public static SfDeeplinkFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfDeeplinkFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.sf_deeplink_fragment, viewGroup, z10, obj);
    }

    public static SfDeeplinkFragmentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfDeeplinkFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfDeeplinkFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.sf_deeplink_fragment, null, false, obj);
    }
}
