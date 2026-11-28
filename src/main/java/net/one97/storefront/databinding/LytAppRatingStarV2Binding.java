package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.widgets.component.apprating.ui.AppRatingStarsV2View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytAppRatingStarV2Binding extends VI3TfJlk {
    public final AppRatingStarsV2View appRatingBar;
    public final AppCompatTextView btnSubmit;
    public final View dragHandle;
    public final AppCompatEditText etFeedback;
    public final SFBaseImageView imgCross;
    public final SFBaseImageView imgStar;
    public final ConstraintLayout ratingStarContent;
    public final NestedScrollView ratingStarScroll;
    public final AppCompatTextView txvSubHeader;
    public final AppCompatTextView txvSubtitle;
    public final AppCompatTextView txvTitle;

    public LytAppRatingStarV2Binding(Object obj, View view, int i10, AppRatingStarsV2View appRatingStarsV2View, AppCompatTextView appCompatTextView, View view2, AppCompatEditText appCompatEditText, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, ConstraintLayout constraintLayout, NestedScrollView nestedScrollView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        super(obj, view, i10);
        this.appRatingBar = appRatingStarsV2View;
        this.btnSubmit = appCompatTextView;
        this.dragHandle = view2;
        this.etFeedback = appCompatEditText;
        this.imgCross = sFBaseImageView;
        this.imgStar = sFBaseImageView2;
        this.ratingStarContent = constraintLayout;
        this.ratingStarScroll = nestedScrollView;
        this.txvSubHeader = appCompatTextView2;
        this.txvSubtitle = appCompatTextView3;
        this.txvTitle = appCompatTextView4;
    }

    public static LytAppRatingStarV2Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytAppRatingStarV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytAppRatingStarV2Binding bind(View view, Object obj) {
        return (LytAppRatingStarV2Binding) VI3TfJlk.bind(obj, view, R.layout.lyt_app_rating_star_v2);
    }

    @Deprecated
    public static LytAppRatingStarV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytAppRatingStarV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_app_rating_star_v2, viewGroup, z10, obj);
    }

    public static LytAppRatingStarV2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytAppRatingStarV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytAppRatingStarV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_app_rating_star_v2, null, false, obj);
    }
}
