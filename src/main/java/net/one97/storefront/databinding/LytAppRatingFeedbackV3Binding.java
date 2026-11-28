package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytAppRatingFeedbackV3Binding extends VI3TfJlk {
    public final AppCompatTextView btnSubmit;
    public final View dragHandle;
    public final AppCompatEditText etFeedback;
    public final ConstraintLayout feedbackContent;
    public final LinearLayout feedbackErrorRow;
    public final NestedScrollView feedbackScroll;
    public final SFBaseImageView imgCross;
    public final AppCompatImageView imgFeedbackError;
    public final SFBaseImageView imgHero;
    public final AppCompatTextView txvFeedbackError;
    public final AppCompatTextView txvSubtitle;
    public final AppCompatTextView txvTitle;

    public LytAppRatingFeedbackV3Binding(Object obj, View view, int i10, AppCompatTextView appCompatTextView, View view2, AppCompatEditText appCompatEditText, ConstraintLayout constraintLayout, LinearLayout linearLayout, NestedScrollView nestedScrollView, SFBaseImageView sFBaseImageView, AppCompatImageView appCompatImageView, SFBaseImageView sFBaseImageView2, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        super(obj, view, i10);
        this.btnSubmit = appCompatTextView;
        this.dragHandle = view2;
        this.etFeedback = appCompatEditText;
        this.feedbackContent = constraintLayout;
        this.feedbackErrorRow = linearLayout;
        this.feedbackScroll = nestedScrollView;
        this.imgCross = sFBaseImageView;
        this.imgFeedbackError = appCompatImageView;
        this.imgHero = sFBaseImageView2;
        this.txvFeedbackError = appCompatTextView2;
        this.txvSubtitle = appCompatTextView3;
        this.txvTitle = appCompatTextView4;
    }

    public static LytAppRatingFeedbackV3Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytAppRatingFeedbackV3Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytAppRatingFeedbackV3Binding bind(View view, Object obj) {
        return (LytAppRatingFeedbackV3Binding) VI3TfJlk.bind(obj, view, R.layout.lyt_app_rating_feedback_v3);
    }

    @Deprecated
    public static LytAppRatingFeedbackV3Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytAppRatingFeedbackV3Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_app_rating_feedback_v3, viewGroup, z10, obj);
    }

    public static LytAppRatingFeedbackV3Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytAppRatingFeedbackV3Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytAppRatingFeedbackV3Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_app_rating_feedback_v3, null, false, obj);
    }
}
