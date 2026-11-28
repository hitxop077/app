package net.one97.storefront.widgets.component.apprating.fragment;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.B7egvu;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.databinding.LytAppRatingEntryV3Binding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.apprating.bottomsheet.AppRatingV3Dialog;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel;
import net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModelFactory;
import net.one97.storefront.widgets.component.utils.AppRatingUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0012\u0010\u0018\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0002J\b\u0010\u001a\u001a\u00020\u0011H\u0002J\b\u0010\u001b\u001a\u00020\u0011H\u0002J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/fragment/AppRatingEntryV3Fragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "binding", "Lnet/one97/storefront/databinding/LytAppRatingEntryV3Binding;", "viewModel", "Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", SFConstants.VIEW, "applyCopy", "applyTheme", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "applyPrimaryCta", "applySecondaryCta", "loadHeroImage", "wireCtas", "wireCloseButton", "onPrimaryCtaTapped", "onSecondaryCtaTapped", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppRatingEntryV3Fragment extends Fragment {
    public static final int $stable = 8;
    private LytAppRatingEntryV3Binding binding;
    private RatingViewModel viewModel;

    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e0  */
    private final void applyCopy() {
        String ratingTitle;
        String ratingSubTitle;
        String string;
        String string2;
        List<Item> items;
        String string3 = getString(R.string.app_rating_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R.string.app_rating_subtitle);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        RatingViewModel ratingViewModel = this.viewModel;
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding = null;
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
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding2 = this.binding;
        if (lytAppRatingEntryV3Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding2 = null;
        }
        AppCompatTextView appCompatTextView = lytAppRatingEntryV3Binding2.txvTitle;
        if (ratingTitle == null) {
            RatingViewModel ratingViewModel2 = this.viewModel;
            if (ratingViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel2 = null;
            }
            ratingTitle = ratingViewModel2.getRatingTitle(string3);
        }
        appCompatTextView.setText(ratingTitle);
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding3 = this.binding;
        if (lytAppRatingEntryV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding3 = null;
        }
        AppCompatTextView appCompatTextView2 = lytAppRatingEntryV3Binding3.txvSubtitle;
        if (ratingSubTitle == null) {
            RatingViewModel ratingViewModel3 = this.viewModel;
            if (ratingViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel3 = null;
            }
            ratingSubTitle = ratingViewModel3.getRatingSubTitle(string4);
        }
        appCompatTextView2.setText(ratingSubTitle);
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding4 = this.binding;
        if (lytAppRatingEntryV3Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding4 = null;
        }
        AppCompatTextView txvTitle = lytAppRatingEntryV3Binding4.txvTitle;
        Intrinsics.checkNotNullExpressionValue(txvTitle, "txvTitle");
        appRatingUtils.ellipsizeVisibleText(txvTitle);
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding5 = this.binding;
        if (lytAppRatingEntryV3Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding5 = null;
        }
        AppCompatTextView txvSubtitle = lytAppRatingEntryV3Binding5.txvSubtitle;
        Intrinsics.checkNotNullExpressionValue(txvSubtitle, "txvSubtitle");
        appRatingUtils.ellipsizeVisibleText(txvSubtitle);
        if (item == null || (string = item.getmName()) == null) {
            string = getString(R.string.jr_app_rating_v3_primary_cta_default);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                string = getString(R.string.jr_app_rating_v3_primary_cta_default);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        if (item == null || (string2 = item.getmSubname()) == null) {
            string2 = getString(R.string.jr_app_rating_v3_secondary_cta_default);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        } else {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 == null) {
                string2 = getString(R.string.jr_app_rating_v3_secondary_cta_default);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
        }
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding6 = this.binding;
        if (lytAppRatingEntryV3Binding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding6 = null;
        }
        lytAppRatingEntryV3Binding6.btnPrimaryCta.setText(string);
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding7 = this.binding;
        if (lytAppRatingEntryV3Binding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lytAppRatingEntryV3Binding = lytAppRatingEntryV3Binding7;
        }
        lytAppRatingEntryV3Binding.btnSecondaryCta.setText(string2);
    }

    private final void applyPrimaryCta(CustomAction customAction) {
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding = this.binding;
        if (lytAppRatingEntryV3Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding = null;
        }
        Context context = lytAppRatingEntryV3Binding.btnPrimaryCta.getContext();
        Intrinsics.checkNotNull(context);
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.CTA_PRIMARY_STRONG, R.color.color_004299, null, customAction), false, 4, null);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dimen_26dp);
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding2 = this.binding;
        if (lytAppRatingEntryV3Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding2 = null;
        }
        lytAppRatingEntryV3Binding2.btnPrimaryCta.setBackground(WidgetUtil.INSTANCE.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : iResolveColor$default, (96 & 4) != 0 ? 0 : dimensionPixelSize, (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding3 = this.binding;
        if (lytAppRatingEntryV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding3 = null;
        }
        AppCompatTextView btnPrimaryCta = lytAppRatingEntryV3Binding3.btnPrimaryCta;
        Intrinsics.checkNotNullExpressionValue(btnPrimaryCta, "btnPrimaryCta");
        SFPaletteUtility.setSfTextColor(btnPrimaryCta, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.CTA_TEXT_UNIVERSAL_LIGHT, R.color.sf_white, null, customAction));
    }

    private final void applySecondaryCta(CustomAction customAction) {
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding = this.binding;
        if (lytAppRatingEntryV3Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding = null;
        }
        Context context = lytAppRatingEntryV3Binding.btnSecondaryCta.getContext();
        Intrinsics.checkNotNull(context);
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.CTA_2_BG_COLOR, R.color.color_ECF2F8, null, customAction), false, 4, null);
        int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.CTA_2_BORDER_COLOR, R.color.color_D8E7F7, null, customAction), false, 4, null);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dimen_26dp);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.dimen_1dp);
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding2 = this.binding;
        if (lytAppRatingEntryV3Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding2 = null;
        }
        lytAppRatingEntryV3Binding2.btnSecondaryCta.setBackground(WidgetUtil.INSTANCE.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : iResolveColor$default, (96 & 4) != 0 ? 0 : dimensionPixelSize, (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : iResolveColor$default2, (96 & 16) == 0 ? dimensionPixelSize2 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding3 = this.binding;
        if (lytAppRatingEntryV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding3 = null;
        }
        AppCompatTextView btnSecondaryCta = lytAppRatingEntryV3Binding3.btnSecondaryCta;
        Intrinsics.checkNotNullExpressionValue(btnSecondaryCta, "btnSecondaryCta");
        SFPaletteUtility.setSfTextColor(btnSecondaryCta, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.HEADER_CTA_TEXT_COLOR, R.color.color_1576DB, null, customAction));
    }

    private final void applyTheme(CustomAction customAction) {
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding = this.binding;
        if (lytAppRatingEntryV3Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding = null;
        }
        Context context = lytAppRatingEntryV3Binding.getRoot().getContext();
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding2 = this.binding;
        if (lytAppRatingEntryV3Binding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding2 = null;
        }
        android.view.View view = lytAppRatingEntryV3Binding2.dragHandle;
        Intrinsics.checkNotNull(context);
        B7egvu.asrpyB(view, ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.TEXT_NEUTRAL_WEAK, R.color.color_CACACA, null, customAction), false, 4, null)));
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding3 = this.binding;
        if (lytAppRatingEntryV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding3 = null;
        }
        B7egvu.asrpyB(lytAppRatingEntryV3Binding3.imgCross, ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.CROSS_BUTTON_COLOR, R.color.store_txt, null, customAction), false, 4, null)));
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding4 = this.binding;
        if (lytAppRatingEntryV3Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding4 = null;
        }
        AppCompatTextView txvTitle = lytAppRatingEntryV3Binding4.txvTitle;
        Intrinsics.checkNotNullExpressionValue(txvTitle, "txvTitle");
        SFPalette.TEXT text = SFPalette.TEXT.VIEW_TITLE_COLOR;
        int i10 = R.color.color_282828;
        SFPaletteUtility.setSfTextColor(txvTitle, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding5 = this.binding;
        if (lytAppRatingEntryV3Binding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding5 = null;
        }
        AppCompatTextView txvSubtitle = lytAppRatingEntryV3Binding5.txvSubtitle;
        Intrinsics.checkNotNullExpressionValue(txvSubtitle, "txvSubtitle");
        SFPaletteUtility.setSfTextColor(txvSubtitle, SFPaletteUtility.createSfTextColor(text, i10, null, customAction));
        applyPrimaryCta(customAction);
        applySecondaryCta(customAction);
    }

    private final void loadHeroImage() {
        String verticalName;
        RatingViewModel ratingViewModel = this.viewModel;
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding = null;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        String imageUrl = ratingViewModel.getImageUrl(RatingViewModel.KEY_APP_RATING_IMAGE_URL);
        if (StringUtils.isEmpty(imageUrl)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding2 = this.binding;
                if (lytAppRatingEntryV3Binding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    lytAppRatingEntryV3Binding = lytAppRatingEntryV3Binding2;
                }
                ImageUtility.loadDrawableAsync(lytAppRatingEntryV3Binding.imgHero, activity, R.drawable.sf_rating_default_image);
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
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding3 = this.binding;
        if (lytAppRatingEntryV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lytAppRatingEntryV3Binding = lytAppRatingEntryV3Binding3;
        }
        imageUtility.loadImageWithCustomPlaceHolder(lytAppRatingEntryV3Binding.imgHero, imageUrl, false, Integer.valueOf(R.drawable.sf_rating_default_image), getActivity(), str, new B7.RFQ3AA8() { // from class: net.one97.storefront.widgets.component.apprating.fragment.AppRatingEntryV3Fragment.loadHeroImage.2
            @Override // B7.RFQ3AA8
            public void onError(Exception exception) {
                FragmentActivity activity2 = AppRatingEntryV3Fragment.this.getActivity();
                if (activity2 != null) {
                    LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding4 = AppRatingEntryV3Fragment.this.binding;
                    if (lytAppRatingEntryV3Binding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        lytAppRatingEntryV3Binding4 = null;
                    }
                    ImageUtility.loadDrawableAsync(lytAppRatingEntryV3Binding4.imgHero, activity2, R.drawable.sf_rating_default_image);
                }
            }

            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable resource, B7.LNd998w dataSource) {
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPrimaryCtaTapped() {
        FragmentActivity activity;
        String mUrl;
        String str;
        List<Item> items;
        if (this.viewModel == null || (activity = getActivity()) == null) {
            return;
        }
        Fragment parentFragment = getParentFragment();
        RatingViewModel ratingViewModel = null;
        AppRatingV3Dialog appRatingV3Dialog = parentFragment instanceof AppRatingV3Dialog ? (AppRatingV3Dialog) parentFragment : null;
        if (appRatingV3Dialog != null) {
            appRatingV3Dialog.onPrimaryCtaHandled();
        }
        RatingViewModel ratingViewModel2 = this.viewModel;
        if (ratingViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel2 = null;
        }
        if (ratingViewModel2.isShowInAppRatingEnabled()) {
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
            appRatingUtils.fireInAppRatingPopupCTAClickEvent(mVertical, mVerticalKey, mTransactionDetail, ratingViewModel6.getMView());
            RatingViewModel ratingViewModel7 = this.viewModel;
            if (ratingViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel7 = null;
            }
            appRatingUtils.fireRatingDeeplink(activity, ratingViewModel7.getInAppRatingDeeplink(), null);
        } else {
            AppRatingUtils appRatingUtils2 = AppRatingUtils.INSTANCE;
            RatingViewModel ratingViewModel8 = this.viewModel;
            if (ratingViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel8 = null;
            }
            String mVertical2 = ratingViewModel8.getMVertical();
            RatingViewModel ratingViewModel9 = this.viewModel;
            if (ratingViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel9 = null;
            }
            String mVerticalKey2 = ratingViewModel9.getMVerticalKey();
            RatingViewModel ratingViewModel10 = this.viewModel;
            if (ratingViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel10 = null;
            }
            String mTransactionDetail2 = ratingViewModel10.getMTransactionDetail();
            RatingViewModel ratingViewModel11 = this.viewModel;
            if (ratingViewModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel11 = null;
            }
            appRatingUtils2.firePlaystorePopupCTAClickEvent(mVertical2, mVerticalKey2, mTransactionDetail2, ratingViewModel11.getMView());
            RatingViewModel ratingViewModel12 = this.viewModel;
            if (ratingViewModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                ratingViewModel12 = null;
            }
            View mView = ratingViewModel12.getMView();
            Item item = (mView == null || (items = mView.getItems()) == null) ? null : (Item) CollectionsKt.firstOrNull((List) items);
            if (item == null || (mUrl = item.getMUrl()) == null || mUrl.length() <= 0) {
                mUrl = null;
            }
            if (item == null || (str = item.getmUrlType()) == null || str.length() <= 0) {
                str = null;
            }
            appRatingUtils2.fireRatingDeeplink(activity, mUrl, str);
        }
        RatingViewModel ratingViewModel13 = this.viewModel;
        if (ratingViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            ratingViewModel = ratingViewModel13;
        }
        ratingViewModel.getDimissPopup().setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSecondaryCtaTapped() {
        RatingViewModel ratingViewModel = this.viewModel;
        if (ratingViewModel == null) {
            return;
        }
        AppRatingUtils appRatingUtils = AppRatingUtils.INSTANCE;
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        String mVertical = ratingViewModel.getMVertical();
        RatingViewModel ratingViewModel2 = this.viewModel;
        if (ratingViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel2 = null;
        }
        String mVerticalKey = ratingViewModel2.getMVerticalKey();
        RatingViewModel ratingViewModel3 = this.viewModel;
        if (ratingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel3 = null;
        }
        String mTransactionDetail = ratingViewModel3.getMTransactionDetail();
        RatingViewModel ratingViewModel4 = this.viewModel;
        if (ratingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel4 = null;
        }
        appRatingUtils.fireRatingFeedbackCtaClickEvent(mVertical, mVerticalKey, mTransactionDetail, ratingViewModel4.getMView());
        Fragment parentFragment = getParentFragment();
        AppRatingV3Dialog appRatingV3Dialog = parentFragment instanceof AppRatingV3Dialog ? (AppRatingV3Dialog) parentFragment : null;
        if (appRatingV3Dialog != null) {
            appRatingV3Dialog.showFeedback();
        }
    }

    private final void wireCloseButton() {
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding = this.binding;
        if (lytAppRatingEntryV3Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding = null;
        }
        lytAppRatingEntryV3Binding.imgCross.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.fragment.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                AppRatingEntryV3Fragment.wireCloseButton$lambda$7(this.njNibPNp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wireCloseButton$lambda$7(AppRatingEntryV3Fragment appRatingEntryV3Fragment, android.view.View view) {
        RatingViewModel ratingViewModel = appRatingEntryV3Fragment.viewModel;
        if (ratingViewModel == null) {
            return;
        }
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        ratingViewModel.getDimissPopup().setValue(Boolean.TRUE);
    }

    private final void wireCtas() {
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding = this.binding;
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding2 = null;
        if (lytAppRatingEntryV3Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3Binding = null;
        }
        lytAppRatingEntryV3Binding.btnPrimaryCta.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.fragment.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                this.njNibPNp.onPrimaryCtaTapped();
            }
        });
        LytAppRatingEntryV3Binding lytAppRatingEntryV3Binding3 = this.binding;
        if (lytAppRatingEntryV3Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lytAppRatingEntryV3Binding2 = lytAppRatingEntryV3Binding3;
        }
        lytAppRatingEntryV3Binding2.btnSecondaryCta.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.fragment.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                this.njNibPNp.onSecondaryCtaTapped();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public android.view.View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LytAppRatingEntryV3Binding lytAppRatingEntryV3BindingInflate = LytAppRatingEntryV3Binding.inflate(inflater, container, false);
        this.binding = lytAppRatingEntryV3BindingInflate;
        if (lytAppRatingEntryV3BindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lytAppRatingEntryV3BindingInflate = null;
        }
        android.view.View root = lytAppRatingEntryV3BindingInflate.getRoot();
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
        if (ratingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ratingViewModel = null;
        }
        applyTheme(ratingViewModel.getCustomAction());
        loadHeroImage();
        wireCtas();
        wireCloseButton();
    }
}
