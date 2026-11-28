package net.one97.storefront.widgets.component.apprating.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.databinding.LytAppRatingStarV2Binding;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.apprating.AppRatingV2ThemeHelper;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/fragment/ThankYouFragmentV2;", "Lnet/one97/storefront/widgets/component/apprating/fragment/ThankYouFragment;", "<init>", "()V", "binding", "Lnet/one97/storefront/databinding/LytAppRatingStarV2Binding;", "ratingViewModel", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initUI", "", "applyThankYouLayout", "loadThankYouImage", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThankYouFragmentV2 extends ThankYouFragment {
    public static final int $stable = 8;
    private LytAppRatingStarV2Binding binding;
    private RatingViewModel ratingViewModel;

    private final void applyThankYouLayout() {
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding = this.binding;
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding2 = null;
        if (lytAppRatingStarV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding = null;
        }
        lytAppRatingStarV2Binding.txvSubHeader.setVisibility(8);
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding3 = this.binding;
        if (lytAppRatingStarV2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding3 = null;
        }
        lytAppRatingStarV2Binding3.appRatingBar.setVisibility(8);
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding4 = this.binding;
        if (lytAppRatingStarV2Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding4 = null;
        }
        lytAppRatingStarV2Binding4.btnSubmit.setVisibility(8);
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding5 = this.binding;
        if (lytAppRatingStarV2Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding5 = null;
        }
        lytAppRatingStarV2Binding5.txvSubtitle.setVisibility(0);
        int i10 = (int) (108 * getResources().getDisplayMetrics().density);
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding6 = this.binding;
        if (lytAppRatingStarV2Binding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding6 = null;
        }
        SFBaseImageView sFBaseImageView = lytAppRatingStarV2Binding6.imgStar;
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding7 = this.binding;
        if (lytAppRatingStarV2Binding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding7 = null;
        }
        ViewGroup.LayoutParams layoutParams = lytAppRatingStarV2Binding7.imgStar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = i10;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = i10;
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding8 = this.binding;
        if (lytAppRatingStarV2Binding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding8 = null;
        }
        layoutParams2.zPJpxWz = lytAppRatingStarV2Binding8.dragHandle.getId();
        layoutParams2.rjljd6i = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = getResources().getDimensionPixelSize(R.dimen.dimen_44dp);
        sFBaseImageView.setLayoutParams(layoutParams2);
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding9 = this.binding;
        if (lytAppRatingStarV2Binding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding9 = null;
        }
        lytAppRatingStarV2Binding9.txvTitle.setTextSize(0, getResources().getDimension(R.dimen.dimen_20dp));
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding10 = this.binding;
        if (lytAppRatingStarV2Binding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding10 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = lytAppRatingStarV2Binding10.txvTitle.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams3)).topMargin = getResources().getDimensionPixelSize(R.dimen.dimen_16dp);
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding11 = this.binding;
        if (lytAppRatingStarV2Binding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding11 = null;
        }
        ViewGroup.LayoutParams layoutParams4 = lytAppRatingStarV2Binding11.txvSubtitle.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams4)).topMargin = getResources().getDimensionPixelSize(R.dimen.dimen_6dp);
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding12 = this.binding;
        if (lytAppRatingStarV2Binding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding12 = null;
        }
        View root = lytAppRatingStarV2Binding12.getRoot();
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding13 = this.binding;
        if (lytAppRatingStarV2Binding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding13 = null;
        }
        int paddingLeft = lytAppRatingStarV2Binding13.getRoot().getPaddingLeft();
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding14 = this.binding;
        if (lytAppRatingStarV2Binding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2Binding14 = null;
        }
        int paddingTop = lytAppRatingStarV2Binding14.getRoot().getPaddingTop();
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding15 = this.binding;
        if (lytAppRatingStarV2Binding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lytAppRatingStarV2Binding2 = lytAppRatingStarV2Binding15;
        }
        root.setPadding(paddingLeft, paddingTop, lytAppRatingStarV2Binding2.getRoot().getPaddingRight(), getResources().getDimensionPixelSize(R.dimen.dimen_50dp));
    }

    @Override // net.one97.storefront.widgets.component.apprating.fragment.ThankYouFragment
    public void initUI() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.ratingViewModel = (RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
            applyThankYouLayout();
            LytAppRatingStarV2Binding lytAppRatingStarV2Binding = this.binding;
            LytAppRatingStarV2Binding lytAppRatingStarV2Binding2 = null;
            if (lytAppRatingStarV2Binding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                lytAppRatingStarV2Binding = null;
            }
            AppCompatTextView appCompatTextView = lytAppRatingStarV2Binding.txvTitle;
            RatingViewModel ratingViewModel = this.ratingViewModel;
            if (ratingViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
                ratingViewModel = null;
            }
            String string = getString(R.string.report_review_success);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            appCompatTextView.setText(ratingViewModel.getThankYouTitle(string));
            LytAppRatingStarV2Binding lytAppRatingStarV2Binding3 = this.binding;
            if (lytAppRatingStarV2Binding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                lytAppRatingStarV2Binding3 = null;
            }
            AppCompatTextView appCompatTextView2 = lytAppRatingStarV2Binding3.txvSubtitle;
            RatingViewModel ratingViewModel2 = this.ratingViewModel;
            if (ratingViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
                ratingViewModel2 = null;
            }
            String string2 = getString(R.string.jr_app_rating_playstore_subtitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            appCompatTextView2.setText(ratingViewModel2.getThankYouSubTitle(string2));
            AppRatingV2ThemeHelper appRatingV2ThemeHelper = AppRatingV2ThemeHelper.INSTANCE;
            LytAppRatingStarV2Binding lytAppRatingStarV2Binding4 = this.binding;
            if (lytAppRatingStarV2Binding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                lytAppRatingStarV2Binding4 = null;
            }
            RatingViewModel ratingViewModel3 = this.ratingViewModel;
            if (ratingViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ratingViewModel");
                ratingViewModel3 = null;
            }
            appRatingV2ThemeHelper.applyStarScreenTheme(lytAppRatingStarV2Binding4, ratingViewModel3.getCustomAction());
            LytAppRatingStarV2Binding lytAppRatingStarV2Binding5 = this.binding;
            if (lytAppRatingStarV2Binding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                lytAppRatingStarV2Binding2 = lytAppRatingStarV2Binding5;
            }
            lytAppRatingStarV2Binding2.imgCross.setVisibility(8);
            loadThankYouImage();
        }
    }

    @Override // net.one97.storefront.widgets.component.apprating.fragment.ThankYouFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LytAppRatingStarV2Binding lytAppRatingStarV2BindingInflate = LytAppRatingStarV2Binding.inflate(inflater, container, false);
        this.binding = lytAppRatingStarV2BindingInflate;
        if (lytAppRatingStarV2BindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingStarV2BindingInflate = null;
        }
        return lytAppRatingStarV2BindingInflate.getRoot();
    }

    private final void loadThankYouImage() {
        String verticalName;
        RatingViewModel ratingViewModel = this.ratingViewModel;
        String str = unxpZGuGQEiNMG.FCGMAgGzOpanyiN;
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            ratingViewModel = null;
        }
        String imageUrl = ratingViewModel.getImageUrl(RatingViewModel.KEY_THANKYOU_IMAGE_URL);
        if (imageUrl.length() <= 0) {
            imageUrl = null;
        }
        String str2 = SFConstants.DEFAULT_VERTICAL_NAME_RATING;
        if (imageUrl != null) {
            RatingViewModel ratingViewModel2 = this.ratingViewModel;
            if (ratingViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
                ratingViewModel2 = null;
            }
            net.one97.storefront.modal.sfcommon.View mView = ratingViewModel2.getMView();
            if (mView != null && (verticalName = mView.getVerticalName()) != null) {
                str2 = verticalName;
            }
        } else {
            imageUrl = "";
        }
        String str3 = imageUrl;
        String str4 = str2;
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding2 = this.binding;
        if (lytAppRatingStarV2Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lytAppRatingStarV2Binding = lytAppRatingStarV2Binding2;
        }
        ImageUtility.loadImageAsync(lytAppRatingStarV2Binding.imgStar, getActivity(), str3, str4, R.drawable.sf_rating_default_image, (MetaDetails) null);
    }
}
