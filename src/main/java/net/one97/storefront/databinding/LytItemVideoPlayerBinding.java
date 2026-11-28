package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytItemVideoPlayerBinding extends VI3TfJlk {
    public final CardView accCvParent;
    public final ConstraintLayout accRlParent;
    public final ImageButton bigPlayButton;
    public final Group exoControlGroup;
    public final ImageButton grpExoPlay;
    public final TextView grpTvCta;
    public final RelativeLayout grpTvCtaRl;
    public final SFBaseImageView ivMute;
    public final Guideline leftGuide;
    public final Guideline rightGuide;
    public final Gyx10a test;
    public final ProgressBar videoLoader;
    public final SFBaseImageView videoThumbnail;

    public LytItemVideoPlayerBinding(Object obj, View view, int i10, CardView cardView, ConstraintLayout constraintLayout, ImageButton imageButton, Group group, ImageButton imageButton2, TextView textView, RelativeLayout relativeLayout, SFBaseImageView sFBaseImageView, Guideline guideline, Guideline guideline2, Gyx10a gyx10a, ProgressBar progressBar, SFBaseImageView sFBaseImageView2) {
        super(obj, view, i10);
        this.accCvParent = cardView;
        this.accRlParent = constraintLayout;
        this.bigPlayButton = imageButton;
        this.exoControlGroup = group;
        this.grpExoPlay = imageButton2;
        this.grpTvCta = textView;
        this.grpTvCtaRl = relativeLayout;
        this.ivMute = sFBaseImageView;
        this.leftGuide = guideline;
        this.rightGuide = guideline2;
        this.test = gyx10a;
        this.videoLoader = progressBar;
        this.videoThumbnail = sFBaseImageView2;
    }

    public static LytItemVideoPlayerBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytItemVideoPlayerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytItemVideoPlayerBinding bind(View view, Object obj) {
        return (LytItemVideoPlayerBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_item_video_player);
    }

    @Deprecated
    public static LytItemVideoPlayerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytItemVideoPlayerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_item_video_player, viewGroup, z10, obj);
    }

    public static LytItemVideoPlayerBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytItemVideoPlayerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytItemVideoPlayerBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_item_video_player, null, false, obj);
    }
}
