package net.one97.storefront.widgets.component.apprating.fragment;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.RatingBar;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.databinding.LytAppRatingStarV2Binding;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.apprating.AppRatingV2ThemeHelper;
import net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingStarFragment;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J!\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J!\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/fragment/AppRatingStarFragmentV2;", "Lnet/one97/storefront/widgets/component/apprating/bottomsheet/AppRatingStarFragment;", "<init>", "()V", "", "restoreFeedbackKeyboardIfNeeded", "setupFeedbackKeyboardScroll", "Landroid/view/View;", "scrollView", "Landroidx/core/view/HTDmd;", "insets", "applyImeScrollViewport", "(Landroid/view/View;Landroidx/core/view/HTDmd;)V", "scrollSubmitIntoView", "onSubmitClicked", "applyFeedbackInputTextColor", "applyFeedbackInputCharacterLimit", "applyDefaultRatingCopy", "", "it", "changeUIForRating", "(Ljava/lang/Float;)V", "rating", "updateFeedbackInputVisibility", "hideFeedbackKeyboard", "updateHeroImageTopMargin", "updateContentBottomInset", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroidx/databinding/VI3TfJlk;", "getViewBindingForFragment", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroidx/databinding/VI3TfJlk;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "onRatingChanged", "(F)V", "Landroid/widget/RatingBar;", "getRatingBar", "()Landroid/widget/RatingBar;", "getCrossButton", "()Landroid/view/View;", "", "feedbackKeyboardWasActive", "Z", "Lnet/one97/storefront/databinding/LytAppRatingStarV2Binding;", "binding", "Lnet/one97/storefront/databinding/LytAppRatingStarV2Binding;", "getBinding", "()Lnet/one97/storefront/databinding/LytAppRatingStarV2Binding;", "setBinding", "(Lnet/one97/storefront/databinding/LytAppRatingStarV2Binding;)V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppRatingStarFragmentV2 extends AppRatingStarFragment {
    public static final int FEEDBACK_MAX_LENGTH = 200;
    public LytAppRatingStarV2Binding binding;
    private boolean feedbackKeyboardWasActive;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/fragment/AppRatingStarFragmentV2$Companion;", "", "<init>", "()V", "FEEDBACK_MAX_LENGTH", "", "shouldShowFeedbackInput", "", "rating", "", "(Ljava/lang/Float;)Z", "shouldRestoreFeedbackKeyboardOnResume", "feedbackVisible", "feedbackKeyboardWasActive", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean shouldRestoreFeedbackKeyboardOnResume(boolean feedbackVisible, boolean feedbackKeyboardWasActive) {
            return feedbackVisible && feedbackKeyboardWasActive;
        }

        public final boolean shouldShowFeedbackInput(Float rating) {
            int iCeil = rating != null ? (int) Math.ceil(rating.floatValue()) : 0;
            return 1 <= iCeil && iCeil < 5;
        }

        private Companion() {
        }
    }

    private final void applyDefaultRatingCopy() {
        AppCompatTextView appCompatTextView = getBinding().txvSubHeader;
        RatingViewModel ratingViewModel = getRatingViewModel();
        String string = getString(R.string.jr_app_rating_sub_header_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        appCompatTextView.setText(ratingViewModel.getRatingSubHeaderTitle(string));
        AppCompatTextView appCompatTextView2 = getBinding().txvTitle;
        RatingViewModel ratingViewModel2 = getRatingViewModel();
        String string2 = getString(R.string.app_rating_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        appCompatTextView2.setText(ratingViewModel2.getRatingTitle(string2));
        AppCompatTextView appCompatTextView3 = getBinding().txvSubtitle;
        RatingViewModel ratingViewModel3 = getRatingViewModel();
        String string3 = getString(R.string.app_rating_subtitle);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        appCompatTextView3.setText(ratingViewModel3.getRatingSubTitle(string3));
    }

    private final void applyFeedbackInputCharacterLimit() {
        getBinding().etFeedback.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(200)});
    }

    private final void applyFeedbackInputTextColor() {
        AppCompatEditText etFeedback = getBinding().etFeedback;
        Intrinsics.checkNotNullExpressionValue(etFeedback, "etFeedback");
        SFPaletteUtility.setSfTextColor(etFeedback, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_282828, null, getRatingViewModel().getCustomAction()));
    }

    private final void applyImeScrollViewport(View scrollView, HTDmd insets) {
        ViewGroup.LayoutParams layoutParams;
        if (isAdded() && (layoutParams = scrollView.getLayoutParams()) != null) {
            int i10 = insets.osx7Pl0E(HTDmd.VI3TfJlk.eLbhX59K()).zDWsfFRp;
            if (i10 <= 0) {
                layoutParams.height = -2;
                scrollView.setLayoutParams(layoutParams);
                scrollView.requestLayout();
                return;
            }
            int[] iArr = new int[2];
            scrollView.getLocationOnScreen(iArr);
            int i11 = (scrollView.getResources().getDisplayMetrics().heightPixels - i10) - iArr[1];
            if (i11 > 0) {
                layoutParams.height = i11;
                scrollView.setLayoutParams(layoutParams);
                scrollView.requestLayout();
                scrollView.post(new Runnable() { // from class: net.one97.storefront.widgets.component.apprating.fragment.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.scrollSubmitIntoView();
                    }
                });
            }
        }
    }

    private final void changeUIForRating(Float it2) {
        String imageUrl;
        String verticalName;
        getBinding().txvSubtitle.setVisibility(8);
        getBinding().btnSubmit.setVisibility(0);
        updateFeedbackInputVisibility(it2);
        if (Intrinsics.areEqual(it2, 0.0f)) {
            getBinding().txvSubHeader.setVisibility(0);
            getBinding().txvSubtitle.setVisibility(0);
            getBinding().btnSubmit.setVisibility(8);
            applyDefaultRatingCopy();
            imageUrl = getRatingViewModel().getImageUrl(RatingViewModel.KEY_APP_RATING_IMAGE_URL);
        } else if (Intrinsics.areEqual(it2, 1.0f)) {
            getBinding().txvSubHeader.setVisibility(8);
            getBinding().txvTitle.setText(getString(R.string.app_rating_one_star));
            imageUrl = getRatingViewModel().getImageUrl(RatingViewModel.KEY_ONE_STAR_IMAGE_URL);
        } else if (Intrinsics.areEqual(it2, 2.0f)) {
            getBinding().txvSubHeader.setVisibility(8);
            getBinding().txvTitle.setText(getString(R.string.app_rating_two_star));
            imageUrl = getRatingViewModel().getImageUrl(RatingViewModel.KEY_TWO_STAR_IMAGE_URL);
        } else if (Intrinsics.areEqual(it2, 3.0f)) {
            getBinding().txvSubHeader.setVisibility(8);
            getBinding().txvTitle.setText(getString(R.string.app_rating_three_star));
            imageUrl = getRatingViewModel().getImageUrl(RatingViewModel.KEY_THREE_STAR_IMAGE_URL);
        } else if (Intrinsics.areEqual(it2, 4.0f)) {
            getBinding().txvSubHeader.setVisibility(8);
            getBinding().txvTitle.setText(getString(R.string.app_rating_four_star));
            imageUrl = getRatingViewModel().getImageUrl(RatingViewModel.KEY_FOUR_STAR_IMAGE_URL);
        } else if (Intrinsics.areEqual(it2, 5.0f)) {
            getBinding().txvSubHeader.setVisibility(8);
            getBinding().txvTitle.setText(getString(R.string.app_rating_five_star));
            imageUrl = getRatingViewModel().getImageUrl(RatingViewModel.KEY_FIVE_STAR_IMAGE_URL);
        } else {
            imageUrl = "";
        }
        String str = imageUrl;
        updateContentBottomInset(it2);
        updateHeroImageTopMargin(it2);
        if (StringUtils.isEmpty(str)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ImageUtility.loadDrawableAsync(getBinding().imgStar, activity, R.drawable.sf_rating_default_image);
                return;
            }
            return;
        }
        ImageUtility imageUtility = ImageUtility.getInstance();
        SFBaseImageView sFBaseImageView = getBinding().imgStar;
        Integer numValueOf = Integer.valueOf(R.drawable.sf_rating_default_image);
        FragmentActivity activity2 = getActivity();
        net.one97.storefront.modal.sfcommon.View mView = getRatingViewModel().getMView();
        if (mView == null || (verticalName = mView.getVerticalName()) == null) {
            verticalName = SFConstants.DEFAULT_VERTICAL_NAME_RATING;
        }
        imageUtility.loadImageWithCustomPlaceHolder(sFBaseImageView, str, false, numValueOf, activity2, verticalName, new B7.RFQ3AA8() { // from class: net.one97.storefront.widgets.component.apprating.fragment.AppRatingStarFragmentV2.changeUIForRating.1
            @Override // B7.RFQ3AA8
            public void onError(Exception exception) {
                FragmentActivity activity3 = AppRatingStarFragmentV2.this.getActivity();
                if (activity3 != null) {
                    ImageUtility.loadDrawableAsync(AppRatingStarFragmentV2.this.getBinding().imgStar, activity3, R.drawable.sf_rating_default_image);
                }
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
            }
        }, null);
    }

    private final void hideFeedbackKeyboard() {
        IBinder windowToken;
        View currentFocus;
        this.feedbackKeyboardWasActive = false;
        getBinding().etFeedback.clearFocus();
        getBinding().ratingStarScroll.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) requireContext().getSystemService(InputMethodManager.class);
        if (inputMethodManager == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        if ((activity == null || (currentFocus = activity.getCurrentFocus()) == null || (windowToken = currentFocus.getWindowToken()) == null) && (windowToken = getBinding().etFeedback.getWindowToken()) == null) {
            View view = getView();
            windowToken = view != null ? view.getWindowToken() : null;
        }
        if (windowToken != null) {
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSubmitClicked() {
        Editable text;
        String string;
        String string2;
        String strTake;
        getRatingViewModel().setInlineRatingSubmitCommitted(true);
        float rating = getBinding().appRatingBar.getRating();
        RatingViewModel ratingViewModel = getRatingViewModel();
        String str = null;
        if (INSTANCE.shouldShowFeedbackInput(Float.valueOf(rating)) && (text = getBinding().etFeedback.getText()) != null && (string = text.toString()) != null && (string2 = StringsKt.trim((CharSequence) string).toString()) != null && (strTake = StringsKt.take(string2, 200)) != null && strTake.length() > 0) {
            str = strTake;
        }
        ratingViewModel.setFeedbackComment(str);
        super.onRatingChanged(rating);
    }

    private final void restoreFeedbackKeyboardIfNeeded() {
        if (this.binding == null || !isAdded()) {
            return;
        }
        Companion companion = INSTANCE;
        AppCompatEditText etFeedback = getBinding().etFeedback;
        Intrinsics.checkNotNullExpressionValue(etFeedback, "etFeedback");
        if (companion.shouldRestoreFeedbackKeyboardOnResume(etFeedback.getVisibility() == 0, this.feedbackKeyboardWasActive)) {
            getBinding().etFeedback.post(new Runnable() { // from class: net.one97.storefront.widgets.component.apprating.fragment.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    AppRatingStarFragmentV2.restoreFeedbackKeyboardIfNeeded$lambda$2(this.njNibPNp);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scrollSubmitIntoView() {
        int bottom;
        if (isAdded()) {
            NestedScrollView ratingStarScroll = getBinding().ratingStarScroll;
            Intrinsics.checkNotNullExpressionValue(ratingStarScroll, "ratingStarScroll");
            AppCompatTextView btnSubmit = getBinding().btnSubmit;
            Intrinsics.checkNotNullExpressionValue(btnSubmit, "btnSubmit");
            if (btnSubmit.getVisibility() != 0 || (bottom = (btnSubmit.getBottom() - ratingStarScroll.getHeight()) + ratingStarScroll.getPaddingBottom()) <= 0) {
                return;
            }
            ratingStarScroll.m7KrVcu(0, bottom);
        }
    }

    private final void setupFeedbackKeyboardScroll() {
        B7egvu.oG3PNj(getBinding().ratingStarScroll, new RNKsLmd() { // from class: net.one97.storefront.widgets.component.apprating.fragment.XbU7b
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return AppRatingStarFragmentV2.setupFeedbackKeyboardScroll$lambda$3(this.njNibPNp, view, hTDmd);
            }
        });
        B7egvu.e13FQ6(getBinding().ratingStarScroll);
        getBinding().etFeedback.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.storefront.widgets.component.apprating.fragment.W7Cnq5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                AppRatingStarFragmentV2.setupFeedbackKeyboardScroll$lambda$5(this.njNibPNp, view, z10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HTDmd setupFeedbackKeyboardScroll$lambda$3(AppRatingStarFragmentV2 appRatingStarFragmentV2, View scrollView, HTDmd insets) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(insets, "insets");
        appRatingStarFragmentV2.applyImeScrollViewport(scrollView, insets);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupFeedbackKeyboardScroll$lambda$5(final AppRatingStarFragmentV2 appRatingStarFragmentV2, View view, boolean z10) {
        if (z10) {
            appRatingStarFragmentV2.feedbackKeyboardWasActive = true;
            appRatingStarFragmentV2.getBinding().ratingStarScroll.post(new Runnable() { // from class: net.one97.storefront.widgets.component.apprating.fragment.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.scrollSubmitIntoView();
                }
            });
        }
    }

    private final void updateContentBottomInset(Float rating) {
        getBinding().ratingStarContent.setPadding(getBinding().ratingStarContent.getPaddingLeft(), getBinding().ratingStarContent.getPaddingTop(), getBinding().ratingStarContent.getPaddingRight(), (rating == null || Intrinsics.areEqual(rating, 0.0f)) ? getResources().getDimensionPixelSize(R.dimen.dimen_50dp) : getResources().getDimensionPixelSize(R.dimen.dimen_28dp));
    }

    private final void updateFeedbackInputVisibility(Float rating) {
        boolean zShouldShowFeedbackInput = INSTANCE.shouldShowFeedbackInput(rating);
        if (!zShouldShowFeedbackInput) {
            hideFeedbackKeyboard();
        }
        AppCompatEditText etFeedback = getBinding().etFeedback;
        Intrinsics.checkNotNullExpressionValue(etFeedback, "etFeedback");
        etFeedback.setVisibility(zShouldShowFeedbackInput ? 0 : 8);
    }

    private final void updateHeroImageTopMargin(Float rating) {
        ViewGroup.LayoutParams layoutParams = getBinding().imgStar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        boolean z10 = rating == null || Intrinsics.areEqual(rating, 0.0f);
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = getResources().getDimensionPixelSize(z10 ? R.dimen.dimen_20dp : R.dimen.dimen_44dp);
        if (z10) {
            layoutParams2.zPJpxWz = getBinding().txvSubHeader.getId();
        } else {
            layoutParams2.zPJpxWz = getBinding().dragHandle.getId();
        }
        layoutParams2.rjljd6i = -1;
        getBinding().imgStar.setLayoutParams(layoutParams2);
    }

    public final LytAppRatingStarV2Binding getBinding() {
        LytAppRatingStarV2Binding lytAppRatingStarV2Binding = this.binding;
        if (lytAppRatingStarV2Binding != null) {
            return lytAppRatingStarV2Binding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingStarFragment
    public View getCrossButton() {
        return getBinding().imgCross;
    }

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingStarFragment
    public RatingBar getRatingBar() {
        return getBinding().appRatingBar.getHiddenRatingBar();
    }

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingStarFragment
    public VI3TfJlk getViewBindingForFragment(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setBinding(LytAppRatingStarV2Binding.inflate(inflater, container, false));
        return getBinding();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (this.binding != null) {
            B7egvu.oG3PNj(getBinding().ratingStarScroll, null);
        }
        this.feedbackKeyboardWasActive = false;
        super.onDestroyView();
    }

    @Override // net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingStarFragment
    public void onRatingChanged(float rating) {
        changeUIForRating(Float.valueOf(rating));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        restoreFeedbackKeyboardIfNeeded();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AppRatingV2ThemeHelper.INSTANCE.applyStarScreenTheme(getBinding(), getRatingViewModel().getCustomAction());
        applyFeedbackInputTextColor();
        applyFeedbackInputCharacterLimit();
        getBinding().appRatingBar.setRating(0.0f);
        float fConsumeInitialRating = getRatingViewModel().consumeInitialRating();
        getBinding().appRatingBar.setRating(fConsumeInitialRating);
        applyDefaultRatingCopy();
        getBinding().btnSubmit.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.fragment.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.onSubmitClicked();
            }
        });
        setupFeedbackKeyboardScroll();
        changeUIForRating(Float.valueOf(fConsumeInitialRating));
    }

    public final void setBinding(LytAppRatingStarV2Binding lytAppRatingStarV2Binding) {
        Intrinsics.checkNotNullParameter(lytAppRatingStarV2Binding, "<set-?>");
        this.binding = lytAppRatingStarV2Binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restoreFeedbackKeyboardIfNeeded$lambda$2(final AppRatingStarFragmentV2 appRatingStarFragmentV2) {
        if (appRatingStarFragmentV2.isAdded() && appRatingStarFragmentV2.binding != null) {
            AppCompatEditText appCompatEditText = appRatingStarFragmentV2.getBinding().etFeedback;
            Intrinsics.checkNotNullExpressionValue(appCompatEditText, HKdYpEQOaC.BSxpBX);
            if (appCompatEditText.getVisibility() == 0) {
                appRatingStarFragmentV2.getBinding().etFeedback.requestFocus();
                InputMethodManager inputMethodManager = (InputMethodManager) appRatingStarFragmentV2.requireContext().getSystemService(InputMethodManager.class);
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(appRatingStarFragmentV2.getBinding().etFeedback, 1);
                    appRatingStarFragmentV2.getBinding().ratingStarScroll.post(new Runnable() { // from class: net.one97.storefront.widgets.component.apprating.fragment.GU39Hcg
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.scrollSubmitIntoView();
                        }
                    });
                }
            }
        }
    }
}
