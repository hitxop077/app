package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytAppRatingEntryV3Binding extends VI3TfJlk {
    public final AppCompatTextView btnPrimaryCta;
    public final AppCompatTextView btnSecondaryCta;
    public final View dragHandle;
    public final ConstraintLayout entryContent;
    public final NestedScrollView entryScroll;
    public final SFBaseImageView imgCross;
    public final SFBaseImageView imgHero;
    public final AppCompatTextView txvSubtitle;
    public final AppCompatTextView txvTitle;

    public LytAppRatingEntryV3Binding(Object obj, View view, int i10, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, View view2, ConstraintLayout constraintLayout, NestedScrollView nestedScrollView, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        super(obj, view, i10);
        this.btnPrimaryCta = appCompatTextView;
        this.btnSecondaryCta = appCompatTextView2;
        this.dragHandle = view2;
        this.entryContent = constraintLayout;
        this.entryScroll = nestedScrollView;
        this.imgCross = sFBaseImageView;
        this.imgHero = sFBaseImageView2;
        this.txvSubtitle = appCompatTextView3;
        this.txvTitle = appCompatTextView4;
    }

    public static LytAppRatingEntryV3Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytAppRatingEntryV3Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytAppRatingEntryV3Binding bind(View view, Object obj) {
        return (LytAppRatingEntryV3Binding) VI3TfJlk.bind(obj, view, R.layout.lyt_app_rating_entry_v3);
    }

    @Deprecated
    public static LytAppRatingEntryV3Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytAppRatingEntryV3Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_app_rating_entry_v3, viewGroup, z10, obj);
    }

    public static LytAppRatingEntryV3Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytAppRatingEntryV3Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytAppRatingEntryV3Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_app_rating_entry_v3, null, false, obj);
    }
}
