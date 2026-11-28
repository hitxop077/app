package net.one97.storefront.widgets.component.apprating.fragment;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.B7egvu;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.databinding.LytAppRatingFeedbackV3Binding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u000eH\u0002J\b\u0010\"\u001a\u00020\u0018H\u0002J\b\u0010#\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/fragment/AppRatingFeedbackV3Fragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "binding", "Lnet/one97/storefront/databinding/LytAppRatingFeedbackV3Binding;", "viewModel", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "feedbackFieldFillColor", "", "feedbackFieldCornerRadiusPx", "feedbackErrorStrokeColor", "feedbackErrorStrokeWidthPx", "feedbackErrorVisible", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", SFConstants.VIEW, "applyCopy", "applyTheme", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "applyFeedbackFieldBackground", "showError", "setFeedbackErrorVisible", SFMiYa.WEEX_VIEW_VISIBLE_KEY, "loadHeroImage", "onSubmitClicked", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppRatingFeedbackV3Fragment extends Fragment {
    private static final int FEEDBACK_MAX_LENGTH = 200;
    private LytAppRatingFeedbackV3Binding binding;
    private int feedbackErrorStrokeColor;
    private int feedbackErrorStrokeWidthPx;
    private boolean feedbackErrorVisible;
    private int feedbackFieldCornerRadiusPx;
    private int feedbackFieldFillColor;
    private RatingViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/fragment/AppRatingFeedbackV3Fragment$Companion;", "", "<init>", "()V", "FEEDBACK_MAX_LENGTH", "", "hasFeedbackText", "", "text", "", "hasFeedbackText$storefront_release", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean hasFeedbackText$storefront_release(CharSequence text) {
            String string;
            String string2 = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
            return !(string2 == null || string2.length() == 0);
        }

        private Companion() {
        }
    }

    private final void applyCopy() {
        String ratingTitle;
        String ratingSubTitle;
        List<Item> items;
        RatingViewModel ratingViewModel = this.viewModel;
        RatingViewModel ratingViewModel2 = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        View mView = ratingViewModel.getMView();
        Item item = (mView == null || (items = mView.getItems()) == null) ? null : (Item) CollectionsKt.firstOrNull((List) items);
        if (item == null || (ratingTitle = item.getmTitle()) == null || ratingTitle.length() <= 0) {
            ratingTitle = null;
        }
        if (item == null || (ratingSubTitle = item.getItemSubtitle()) == null || ratingSubTitle.length() <= 0) {
            ratingSubTitle = null;
        }
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding = this.binding;
        if (lytAppRatingFeedbackV3Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding = null;
        }
        AppCompatTextView appCompatTextView = lytAppRatingFeedbackV3Binding.txvTitle;
        if (ratingTitle == null) {
            RatingViewModel ratingViewModel3 = this.viewModel;
            if (ratingViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel3 = null;
            }
            String string = getString(R.string.app_rating_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ratingTitle = ratingViewModel3.getRatingTitle(string);
        }
        appCompatTextView.setText(ratingTitle);
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding2 = this.binding;
        if (lytAppRatingFeedbackV3Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding2 = null;
        }
        AppCompatTextView appCompatTextView2 = lytAppRatingFeedbackV3Binding2.txvSubtitle;
        if (ratingSubTitle == null) {
            RatingViewModel ratingViewModel4 = this.viewModel;
            if (ratingViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel4 = null;
            }
            String string2 = getString(R.string.app_rating_subtitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ratingSubTitle = ratingViewModel4.getRatingSubTitle(string2);
        }
        appCompatTextView2.setText(ratingSubTitle);
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding3 = this.binding;
        if (lytAppRatingFeedbackV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding3 = null;
        }
        AppCompatTextView txvTitle = lytAppRatingFeedbackV3Binding3.txvTitle;
        Intrinsics.checkNotNullExpressionValue(txvTitle, "txvTitle");
        appRatingUtils.ellipsizeVisibleText(txvTitle);
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding4 = this.binding;
        if (lytAppRatingFeedbackV3Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding4 = null;
        }
        AppCompatTextView txvSubtitle = lytAppRatingFeedbackV3Binding4.txvSubtitle;
        Intrinsics.checkNotNullExpressionValue(txvSubtitle, "txvSubtitle");
        appRatingUtils.ellipsizeVisibleText(txvSubtitle);
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding5 = this.binding;
        if (lytAppRatingFeedbackV3Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding5 = null;
        }
        AppCompatTextView appCompatTextView3 = lytAppRatingFeedbackV3Binding5.txvFeedbackError;
        RatingViewModel ratingViewModel5 = this.viewModel;
        if (ratingViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            ratingViewModel2 = ratingViewModel5;
        }
        String string3 = getString(R.string.jr_app_rating_v3_feedback_empty_error);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        appCompatTextView3.setText(ratingViewModel2.getFeedbackErrorLabel(string3));
    }

    private final void applyFeedbackFieldBackground(boolean showError) {
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding = this.binding;
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding2 = null;
        if (lytAppRatingFeedbackV3Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding = null;
        }
        Context context = lytAppRatingFeedbackV3Binding.etFeedback.getContext();
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent);
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding3 = this.binding;
        if (lytAppRatingFeedbackV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lytAppRatingFeedbackV3Binding2 = lytAppRatingFeedbackV3Binding3;
        }
        AppCompatEditText appCompatEditText = lytAppRatingFeedbackV3Binding2.etFeedback;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Intrinsics.checkNotNull(context);
        int i10 = this.feedbackFieldFillColor;
        int i11 = this.feedbackFieldCornerRadiusPx;
        if (showError) {
            iELbhX59K = this.feedbackErrorStrokeColor;
        }
        appCompatEditText.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : i10, (96 & 4) != 0 ? 0 : i11, (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : iELbhX59K, (96 & 16) == 0 ? this.feedbackErrorStrokeWidthPx : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
    }

    private final void applyTheme(CustomAction customAction) {
        Drawable drawableMutate;
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding = this.binding;
        if (lytAppRatingFeedbackV3Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding = null;
        }
        Context context = lytAppRatingFeedbackV3Binding.getRoot().getContext();
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding2 = this.binding;
        if (lytAppRatingFeedbackV3Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding2 = null;
        }
        android.view.View view = lytAppRatingFeedbackV3Binding2.dragHandle;
        Intrinsics.checkNotNull(context);
        B7egvu.asrpyB(view, ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.TEXT_NEUTRAL_WEAK, R.color.color_CACACA, null, customAction), false, 4, null)));
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding3 = this.binding;
        if (lytAppRatingFeedbackV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding3 = null;
        }
        B7egvu.asrpyB(lytAppRatingFeedbackV3Binding3.imgCross, ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.CROSS_BUTTON_COLOR, R.color.store_txt, null, customAction), false, 4, null)));
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding4 = this.binding;
        if (lytAppRatingFeedbackV3Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding4 = null;
        }
        AppCompatTextView txvTitle = lytAppRatingFeedbackV3Binding4.txvTitle;
        Intrinsics.checkNotNullExpressionValue(txvTitle, "txvTitle");
        SFPalette.TEXT text = SFPalette.TEXT.VIEW_TITLE_COLOR;
        int i10 = R.color.color_282828;
        SFPaletteUtility.setSfTextColor(txvTitle, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding5 = this.binding;
        if (lytAppRatingFeedbackV3Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding5 = null;
        }
        AppCompatTextView txvSubtitle = lytAppRatingFeedbackV3Binding5.txvSubtitle;
        Intrinsics.checkNotNullExpressionValue(txvSubtitle, "txvSubtitle");
        SFPaletteUtility.setSfTextColor(txvSubtitle, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.BOTTOMSHEET_BG_COLOR, R.color.color_FFFFFF, null, customAction), false, 4, null);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dimen_20dp);
        this.feedbackFieldFillColor = iResolveColor$default;
        this.feedbackFieldCornerRadiusPx = dimensionPixelSize;
        SFPalette.BORDER border = SFPalette.BORDER.BORDER_NEGATIVE_STRONG;
        int i11 = R.color.color_E12E3A;
        this.feedbackErrorStrokeColor = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(border, i11, null, customAction), false, 4, null);
        this.feedbackErrorStrokeWidthPx = context.getResources().getDimensionPixelSize(R.dimen.dimen_1dp);
        applyFeedbackFieldBackground(false);
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding6 = this.binding;
        if (lytAppRatingFeedbackV3Binding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding6 = null;
        }
        AppCompatEditText etFeedback = lytAppRatingFeedbackV3Binding6.etFeedback;
        Intrinsics.checkNotNullExpressionValue(etFeedback, "etFeedback");
        SFPaletteUtility.setSfTextColor(etFeedback, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding7 = this.binding;
        if (lytAppRatingFeedbackV3Binding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding7 = null;
        }
        AppCompatEditText appCompatEditText = lytAppRatingFeedbackV3Binding7.etFeedback;
        SFPalette.TEXT text2 = SFPalette.TEXT.VIEW_SUBTITLE_COLOR;
        int i12 = R.color.color_7E7E7E;
        appCompatEditText.setHintTextColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(text2, i12, null, customAction), false, 4, null));
        if (Build.VERSION.SDK_INT >= 29) {
            int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(text2, i12, null, customAction), false, 4, null);
            LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding8 = this.binding;
            if (lytAppRatingFeedbackV3Binding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                lytAppRatingFeedbackV3Binding8 = null;
            }
            Drawable textCursorDrawable = lytAppRatingFeedbackV3Binding8.etFeedback.getTextCursorDrawable();
            if (textCursorDrawable != null && (drawableMutate = textCursorDrawable.mutate()) != null) {
                drawableMutate.setTint(iResolveColor$default2);
            }
        }
        int iResolveColor$default3 = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.CTA_PRIMARY_STRONG, R.color.color_004299, null, customAction), false, 4, null);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.dimen_26dp);
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding9 = this.binding;
        if (lytAppRatingFeedbackV3Binding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding9 = null;
        }
        lytAppRatingFeedbackV3Binding9.btnSubmit.setBackground(WidgetUtil.INSTANCE.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : iResolveColor$default3, (96 & 4) != 0 ? 0 : dimensionPixelSize2, (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding10 = this.binding;
        if (lytAppRatingFeedbackV3Binding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding10 = null;
        }
        AppCompatTextView btnSubmit = lytAppRatingFeedbackV3Binding10.btnSubmit;
        Intrinsics.checkNotNullExpressionValue(btnSubmit, "btnSubmit");
        SFPaletteUtility.setSfTextColor(btnSubmit, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, R.color.sf_white, null, customAction));
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding11 = this.binding;
        if (lytAppRatingFeedbackV3Binding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding11 = null;
        }
        AppCompatTextView txvFeedbackError = lytAppRatingFeedbackV3Binding11.txvFeedbackError;
        Intrinsics.checkNotNullExpressionValue(txvFeedbackError, "txvFeedbackError");
        SFPaletteUtility.setSfTextColor(txvFeedbackError, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.RECCO_ERROR_MESSAGE, i11, null, customAction));
    }

    private final void loadHeroImage() {
        String verticalName;
        RatingViewModel ratingViewModel = this.viewModel;
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        String imageUrl = ratingViewModel.getImageUrl(RatingViewModel.KEY_APP_RATING_IMAGE_URL);
        if (StringUtils.isEmpty(imageUrl)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding2 = this.binding;
                if (lytAppRatingFeedbackV3Binding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    lytAppRatingFeedbackV3Binding = lytAppRatingFeedbackV3Binding2;
                }
                ImageUtility.loadDrawableAsync(lytAppRatingFeedbackV3Binding.imgHero, activity, R.drawable.sf_rating_default_image);
                return;
            }
            return;
        }
        RatingViewModel ratingViewModel2 = this.viewModel;
        if (ratingViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel2 = null;
        }
        View mView = ratingViewModel2.getMView();
        if (mView == null || (verticalName = mView.getVerticalName()) == null) {
            verticalName = SFConstants.DEFAULT_VERTICAL_NAME_RATING;
        }
        String str = verticalName;
        ImageUtility imageUtility = ImageUtility.getInstance();
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding3 = this.binding;
        if (lytAppRatingFeedbackV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lytAppRatingFeedbackV3Binding = lytAppRatingFeedbackV3Binding3;
        }
        imageUtility.loadImageWithCustomPlaceHolder(lytAppRatingFeedbackV3Binding.imgHero, imageUrl, false, Integer.valueOf(R.drawable.sf_rating_default_image), getActivity(), str, new B7.RFQ3AA8() { // from class: net.one97.storefront.widgets.component.apprating.fragment.AppRatingFeedbackV3Fragment.loadHeroImage.2
            @Override // B7.RFQ3AA8
            public void onError(Exception exception) {
                FragmentActivity activity2 = AppRatingFeedbackV3Fragment.this.getActivity();
                if (activity2 != null) {
                    LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding4 = AppRatingFeedbackV3Fragment.this.binding;
                    if (lytAppRatingFeedbackV3Binding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        lytAppRatingFeedbackV3Binding4 = null;
                    }
                    ImageUtility.loadDrawableAsync(lytAppRatingFeedbackV3Binding4.imgHero, activity2, R.drawable.sf_rating_default_image);
                }
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSubmitClicked() {
        String string;
        String string2;
        String strTake;
        if (this.viewModel == null) {
            return;
        }
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding = this.binding;
        RatingViewModel ratingViewModel = null;
        if (lytAppRatingFeedbackV3Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding = null;
        }
        Editable text = lytAppRatingFeedbackV3Binding.etFeedback.getText();
        if (!INSTANCE.hasFeedbackText$storefront_release(text)) {
            setFeedbackErrorVisible(true);
            return;
        }
        String str = (text == null || (string = text.toString()) == null || (string2 = StringsKt.trim((CharSequence) string).toString()) == null || (strTake = StringsKt.take(string2, 200)) == null || strTake.length() <= 0) ? null : strTake;
        RatingViewModel ratingViewModel2 = this.viewModel;
        if (ratingViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel2 = null;
        }
        ratingViewModel2.setFeedbackComment(str);
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        RatingViewModel ratingViewModel3 = this.viewModel;
        if (ratingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel3 = null;
        }
        String mVertical = ratingViewModel3.getMVertical();
        RatingViewModel ratingViewModel4 = this.viewModel;
        if (ratingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel4 = null;
        }
        String mVerticalKey = ratingViewModel4.getMVerticalKey();
        RatingViewModel ratingViewModel5 = this.viewModel;
        if (ratingViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel5 = null;
        }
        String mTransactionDetail = ratingViewModel5.getMTransactionDetail();
        RatingViewModel ratingViewModel6 = this.viewModel;
        if (ratingViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel6 = null;
        }
        appRatingUtils.fireUserRatingSelectionEvent(mVertical, mVerticalKey, 0, mTransactionDetail, ratingViewModel6.getMView(), str);
        RatingViewModel ratingViewModel7 = this.viewModel;
        if (ratingViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel7 = null;
        }
        ratingViewModel7.setFeedbackComment(null);
        RatingViewModel ratingViewModel8 = this.viewModel;
        if (ratingViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            ratingViewModel = ratingViewModel8;
        }
        ratingViewModel.getIsFormSubmit().setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(AppRatingFeedbackV3Fragment appRatingFeedbackV3Fragment, android.view.View view) {
        RatingViewModel ratingViewModel = appRatingFeedbackV3Fragment.viewModel;
        if (ratingViewModel == null) {
            return;
        }
        RatingViewModel ratingViewModel2 = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        ratingViewModel.getDimissPopup().setValue(Boolean.TRUE);
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        RatingViewModel ratingViewModel3 = appRatingFeedbackV3Fragment.viewModel;
        if (ratingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel3 = null;
        }
        String mVertical = ratingViewModel3.getMVertical();
        RatingViewModel ratingViewModel4 = appRatingFeedbackV3Fragment.viewModel;
        if (ratingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel4 = null;
        }
        String mVerticalKey = ratingViewModel4.getMVerticalKey();
        RatingViewModel ratingViewModel5 = appRatingFeedbackV3Fragment.viewModel;
        if (ratingViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel5 = null;
        }
        String mTransactionDetail = ratingViewModel5.getMTransactionDetail();
        RatingViewModel ratingViewModel6 = appRatingFeedbackV3Fragment.viewModel;
        if (ratingViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            ratingViewModel2 = ratingViewModel6;
        }
        appRatingUtils.fireRatingCrossClickedEvent(mVertical, mVerticalKey, mTransactionDetail, ratingViewModel2.getMView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFeedbackErrorVisible(boolean visible) {
        if (this.feedbackErrorVisible == visible) {
            return;
        }
        this.feedbackErrorVisible = visible;
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding = this.binding;
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding2 = null;
        if (lytAppRatingFeedbackV3Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding = null;
        }
        lytAppRatingFeedbackV3Binding.feedbackErrorRow.setVisibility(visible ? 0 : 8);
        applyFeedbackFieldBackground(visible);
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding3 = this.binding;
        if (lytAppRatingFeedbackV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding3 = null;
        }
        lytAppRatingFeedbackV3Binding3.feedbackContent.requestLayout();
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding4 = this.binding;
        if (lytAppRatingFeedbackV3Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lytAppRatingFeedbackV3Binding2 = lytAppRatingFeedbackV3Binding4;
        }
        lytAppRatingFeedbackV3Binding2.getRoot().requestLayout();
    }

    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3BindingInflate = LytAppRatingFeedbackV3Binding.inflate(inflater, container, false);
        this.binding = lytAppRatingFeedbackV3BindingInflate;
        if (lytAppRatingFeedbackV3BindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3BindingInflate = null;
        }
        android.view.View root = lytAppRatingFeedbackV3BindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.viewModel = (RatingViewModel) new KpPYc30(activity, new RatingViewModelFactory()).eszJ2B0a(RatingViewModel.class);
        applyCopy();
        RatingViewModel ratingViewModel = this.viewModel;
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        applyTheme(ratingViewModel.getCustomAction());
        loadHeroImage();
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding2 = this.binding;
        if (lytAppRatingFeedbackV3Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding2 = null;
        }
        lytAppRatingFeedbackV3Binding2.etFeedback.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(200)});
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding3 = this.binding;
        if (lytAppRatingFeedbackV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding3 = null;
        }
        AppCompatEditText etFeedback = lytAppRatingFeedbackV3Binding3.etFeedback;
        Intrinsics.checkNotNullExpressionValue(etFeedback, "etFeedback");
        etFeedback.addTextChangedListener(new TextWatcher() { // from class: net.one97.storefront.widgets.component.apprating.fragment.AppRatingFeedbackV3Fragment$onViewCreated$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s10) {
                if (this.this$0.feedbackErrorVisible && AppRatingFeedbackV3Fragment.INSTANCE.hasFeedbackText$storefront_release(s10)) {
                    this.this$0.setFeedbackErrorVisible(false);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding4 = this.binding;
        if (lytAppRatingFeedbackV3Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingFeedbackV3Binding4 = null;
        }
        lytAppRatingFeedbackV3Binding4.btnSubmit.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.fragment.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                this.njNibPNp.onSubmitClicked();
            }
        });
        LytAppRatingFeedbackV3Binding lytAppRatingFeedbackV3Binding5 = this.binding;
        if (lytAppRatingFeedbackV3Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lytAppRatingFeedbackV3Binding = lytAppRatingFeedbackV3Binding5;
        }
        lytAppRatingFeedbackV3Binding.imgCross.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.fragment.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                AppRatingFeedbackV3Fragment.onViewCreated$lambda$2(this.njNibPNp, view2);
            }
        });
    }
}
