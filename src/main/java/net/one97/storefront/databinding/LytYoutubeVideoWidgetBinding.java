package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytYoutubeVideoWidgetBinding extends VI3TfJlk {
    public final SFBaseImageView ivNoInternet;
    public final SFBaseImageView ivPlaceHolder;
    public final TextView tvNoInternet;
    public final TextView tvRetryBtn;
    public final View vNoInternet;
    public final ConstraintLayout youtubeRoot;
    public final Gyx10a youtubeWebviewStub;

    public LytYoutubeVideoWidgetBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, TextView textView, TextView textView2, View view2, ConstraintLayout constraintLayout, Gyx10a gyx10a) {
        super(obj, view, i10);
        this.ivNoInternet = sFBaseImageView;
        this.ivPlaceHolder = sFBaseImageView2;
        this.tvNoInternet = textView;
        this.tvRetryBtn = textView2;
        this.vNoInternet = view2;
        this.youtubeRoot = constraintLayout;
        this.youtubeWebviewStub = gyx10a;
    }

    public static LytYoutubeVideoWidgetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytYoutubeVideoWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytYoutubeVideoWidgetBinding bind(View view, Object obj) {
        return (LytYoutubeVideoWidgetBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_youtube_video_widget);
    }

    @Deprecated
    public static LytYoutubeVideoWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytYoutubeVideoWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_youtube_video_widget, viewGroup, z10, obj);
    }

    public static LytYoutubeVideoWidgetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytYoutubeVideoWidgetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytYoutubeVideoWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_youtube_video_widget, null, false, obj);
    }
}
