package net.one97.storefront.widgets.component.apprating;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.B7egvu;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LytAppRatingStarV2Binding;
import net.one97.storefront.databinding.LytRedirectPlaystoreV2Binding;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.apprating.ui.AppRatingStarsV2View;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u001d"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/AppRatingV2ThemeHelper;", "", "<init>", "()V", "applyStarScreenTheme", "", "binding", "Lnet/one97/storefront/databinding/LytAppRatingStarV2Binding;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "applyPlayStoreScreenTheme", "Lnet/one97/storefront/databinding/LytRedirectPlaystoreV2Binding;", "updateBottomSheetBackgroundColor", "sheet", "Landroid/view/View;", "emptyStarDrawableRes", "", "context", "Landroid/content/Context;", "isDarkPaletteTheme", "", "applyDragHandleColor", "dragHandle", "applyCrossButtonColor", "crossButton", "applyPrimaryCtaButton", "ctaButton", "applyTextColors", "applyFeedbackInputTheme", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppRatingV2ThemeHelper {
    public static final int $stable = 0;
    public static final AppRatingV2ThemeHelper INSTANCE = new AppRatingV2ThemeHelper();

    private AppRatingV2ThemeHelper() {
    }

    private final void applyCrossButtonColor(View crossButton, CustomAction customAction) {
        Context context = crossButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        B7egvu.asrpyB(crossButton, ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.CROSS_BUTTON_COLOR, R.color.store_txt, null, customAction), false, 4, null)));
    }

    private final void applyDragHandleColor(View dragHandle, CustomAction customAction) {
        Context context = dragHandle.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        B7egvu.asrpyB(dragHandle, ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.TEXT_NEUTRAL_WEAK, R.color.color_CACACA, null, customAction), false, 4, null)));
    }

    private final void applyPrimaryCtaButton(View ctaButton, CustomAction customAction) {
        Context context = ctaButton.getContext();
        Intrinsics.checkNotNull(context);
        ctaButton.setBackground(WidgetUtil.INSTANCE.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.CTA_PRIMARY_STRONG, R.color.color_004299, null, customAction), false, 4, null), (96 & 4) != 0 ? 0 : context.getResources().getDimensionPixelSize(R.dimen.dimen_26dp), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
    }

    private final void applyTextColors(LytAppRatingStarV2Binding binding, CustomAction customAction) {
        AppCompatTextView txvSubHeader = binding.txvSubHeader;
        Intrinsics.checkNotNullExpressionValue(txvSubHeader, "txvSubHeader");
        SFPalette.TEXT text = SFPalette.TEXT.VIEW_TITLE_COLOR;
        int i10 = R.color.color_282828;
        SFPaletteUtility.setSfTextColor(txvSubHeader, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        AppCompatTextView txvTitle = binding.txvTitle;
        Intrinsics.checkNotNullExpressionValue(txvTitle, "txvTitle");
        SFPaletteUtility.setSfTextColor(txvTitle, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        AppCompatTextView txvSubtitle = binding.txvSubtitle;
        Intrinsics.checkNotNullExpressionValue(txvSubtitle, "txvSubtitle");
        SFPaletteUtility.setSfTextColor(txvSubtitle, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        AppCompatTextView btnSubmit = binding.btnSubmit;
        Intrinsics.checkNotNullExpressionValue(btnSubmit, "btnSubmit");
        SFPaletteUtility.setSfTextColor(btnSubmit, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, R.color.sf_white, null, customAction));
    }

    private final boolean isDarkPaletteTheme(Context context, CustomAction customAction) {
        SFArtifact sFArtifact;
        ISFCommunicationListener communicationListener;
        return CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction) && (sFArtifact = SFArtifact.getInstance()) != null && (communicationListener = sFArtifact.getCommunicationListener()) != null && communicationListener.isDarkThemeEnabled(SFArtifact.getInstance().getContext());
    }

    public final void applyPlayStoreScreenTheme(LytRedirectPlaystoreV2Binding binding, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        View dragHandle = binding.dragHandle;
        Intrinsics.checkNotNullExpressionValue(dragHandle, "dragHandle");
        applyDragHandleColor(dragHandle, customAction);
        SFBaseImageView imgCross = binding.imgCross;
        Intrinsics.checkNotNullExpressionValue(imgCross, "imgCross");
        applyCrossButtonColor(imgCross, customAction);
        AppCompatTextView txvTitle = binding.txvTitle;
        Intrinsics.checkNotNullExpressionValue(txvTitle, "txvTitle");
        SFPalette.TEXT text = SFPalette.TEXT.VIEW_TITLE_COLOR;
        int i10 = R.color.color_282828;
        SFPaletteUtility.setSfTextColor(txvTitle, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        AppCompatTextView txvSubtitle = binding.txvSubtitle;
        Intrinsics.checkNotNullExpressionValue(txvSubtitle, "txvSubtitle");
        SFPaletteUtility.setSfTextColor(txvSubtitle, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        AppCompatTextView rateUsButton = binding.rateUsButton;
        Intrinsics.checkNotNullExpressionValue(rateUsButton, "rateUsButton");
        applyPrimaryCtaButton(rateUsButton, customAction);
        AppCompatTextView rateUsButton2 = binding.rateUsButton;
        Intrinsics.checkNotNullExpressionValue(rateUsButton2, "rateUsButton");
        SFPaletteUtility.setSfTextColor(rateUsButton2, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, R.color.sf_white, null, customAction));
        binding.notNowButton.setBackground(null);
        AppCompatTextView notNowButton = binding.notNowButton;
        Intrinsics.checkNotNullExpressionValue(notNowButton, "notNowButton");
        SFPaletteUtility.setSfTextColor(notNowButton, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_COLOR, R.color.color_004299, null, customAction));
    }

    public final void applyStarScreenTheme(LytAppRatingStarV2Binding binding, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        AppRatingStarsV2View appRatingStarsV2View = binding.appRatingBar;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appRatingStarsV2View.applyTheme(isDarkPaletteTheme(context, customAction));
        View dragHandle = binding.dragHandle;
        Intrinsics.checkNotNullExpressionValue(dragHandle, "dragHandle");
        applyDragHandleColor(dragHandle, customAction);
        SFBaseImageView imgCross = binding.imgCross;
        Intrinsics.checkNotNullExpressionValue(imgCross, "imgCross");
        applyCrossButtonColor(imgCross, customAction);
        AppCompatTextView btnSubmit = binding.btnSubmit;
        Intrinsics.checkNotNullExpressionValue(btnSubmit, "btnSubmit");
        applyPrimaryCtaButton(btnSubmit, customAction);
        applyTextColors(binding, customAction);
        applyFeedbackInputTheme(binding, customAction);
    }

    public final int emptyStarDrawableRes(Context context, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isDarkPaletteTheme(context, customAction) ? R.drawable.sf_star_v2_empty_dark : R.drawable.sf_star_v2_empty_light;
    }

    public final void updateBottomSheetBackgroundColor(View sheet, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Context context = sheet.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.color_F5F5F5, null, customAction), false, 4, null);
        Drawable background = sheet.getBackground();
        if (!(background instanceof GradientDrawable)) {
            B7egvu.asrpyB(sheet, ColorStateList.valueOf(iResolveColor$default));
            return;
        }
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        gradientDrawable.mutate();
        gradientDrawable.setColor(iResolveColor$default);
    }

    private final void applyFeedbackInputTheme(LytAppRatingStarV2Binding binding, CustomAction customAction) {
        Drawable textCursorDrawable;
        Drawable drawableMutate;
        AppCompatEditText appCompatEditText = binding.etFeedback;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText, qYkcJkCHDCbfS.EXXCxV);
        Context context = appCompatEditText.getContext();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dimen_12dp);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.dimen_1dp);
        Intrinsics.checkNotNull(context);
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.BG_TRANSPARENT, R.color.transparent, null, customAction), false, 4, null);
        int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.POPUP_BORDER_COLOR, R.color.color_004299, null, customAction), false, 4, null);
        appCompatEditText.setBackground(WidgetUtil.INSTANCE.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : iResolveColor$default, (96 & 4) != 0 ? 0 : dimensionPixelSize, (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : iResolveColor$default2, (96 & 16) == 0 ? dimensionPixelSize2 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        SFPalette.TEXT text = SFPalette.TEXT.VIEW_SUBTITLE_COLOR;
        int i10 = R.color.color_7E7E7E;
        SFPaletteUtility.setSfTextColor(appCompatEditText, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        appCompatEditText.setHintTextColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(text, i10, null, customAction), false, 4, null));
        if (Build.VERSION.SDK_INT < 29 || (textCursorDrawable = appCompatEditText.getTextCursorDrawable()) == null || (drawableMutate = textCursorDrawable.mutate()) == null) {
            return;
        }
        drawableMutate.setTint(iResolveColor$default2);
    }
}
