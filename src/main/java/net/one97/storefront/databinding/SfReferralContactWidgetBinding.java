package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFReferralContactWidgetVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfReferralContactWidgetBinding extends VI3TfJlk {
    public final View Icon0;
    public final View Icon1;
    public final View Icon2;
    public final ConstraintLayout accLlParent;
    public final RecyclerView accRvThinBanner;
    public final TextView accessButton;
    public final LottieAnimationView accessButtonLottie;
    public final ConstraintLayout clIcons;
    public final SFBaseImageView ctaImage;
    public final SFRobotoTextView ctaLabel;
    public final View ctaView;
    public final View dividerBottom;
    public final View dividerTop;
    protected CustomAction mCustomAction;
    protected SFReferralContactWidgetVH mHandle;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final SFRobotoTextView subtitle;
    public final SFBaseImageView viewBg;
    public final SFRobotoTextView viewName;

    public SfReferralContactWidgetBinding(Object obj, View view, int i10, View view2, View view3, View view4, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout2, SFBaseImageView sFBaseImageView, SFRobotoTextView sFRobotoTextView, View view5, View view6, View view7, SFRobotoTextView sFRobotoTextView2, SFBaseImageView sFBaseImageView2, SFRobotoTextView sFRobotoTextView3) {
        super(obj, view, i10);
        this.Icon0 = view2;
        this.Icon1 = view3;
        this.Icon2 = view4;
        this.accLlParent = constraintLayout;
        this.accRvThinBanner = recyclerView;
        this.accessButton = textView;
        this.accessButtonLottie = lottieAnimationView;
        this.clIcons = constraintLayout2;
        this.ctaImage = sFBaseImageView;
        this.ctaLabel = sFRobotoTextView;
        this.ctaView = view5;
        this.dividerBottom = view6;
        this.dividerTop = view7;
        this.subtitle = sFRobotoTextView2;
        this.viewBg = sFBaseImageView2;
        this.viewName = sFRobotoTextView3;
    }

    public static SfReferralContactWidgetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfReferralContactWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public CustomAction getCustomAction() {
        return this.mCustomAction;
    }

    public SFReferralContactWidgetVH getHandle() {
        return this.mHandle;
    }

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setCustomAction(CustomAction customAction);

    public abstract void setHandle(SFReferralContactWidgetVH sFReferralContactWidgetVH);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static SfReferralContactWidgetBinding bind(View view, Object obj) {
        return (SfReferralContactWidgetBinding) VI3TfJlk.bind(obj, view, R.layout.sf_referral_contact_widget);
    }

    @Deprecated
    public static SfReferralContactWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfReferralContactWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_referral_contact_widget, viewGroup, z10, obj);
    }

    public static SfReferralContactWidgetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfReferralContactWidgetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfReferralContactWidgetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_referral_contact_widget, null, false, obj);
    }
}
