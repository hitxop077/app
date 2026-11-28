package net.one97.storefront.view.viewbindings;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import fc6oya3h.RFQ3AA8;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.SFIFrameWebview;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CommonColorBindings {
    private CommonColorBindings() {
    }

    public static void filterItemBg(View view, CustomAction customAction, Boolean bool) {
        try {
            float f10 = view.getResources().getDisplayMetrics().density;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(96.0f * f10);
            if (Boolean.TRUE.equals(bool)) {
                gradientDrawable.setColor(SFPaletteUtility.resolveColor(view.getContext(), SFPaletteUtility.createSfBgColor(SFPalette.BG.BG_ICON_PRIMARY_STRONG, R.color.color_004299, null, customAction)));
            } else {
                int iResolveColor = SFPaletteUtility.resolveColor(view.getContext(), SFPaletteUtility.createSfBgColor(SFPalette.BG.BG_TRANSPARENT, R.color.transparent, null, customAction));
                int iResolveColor2 = SFPaletteUtility.resolveColor(view.getContext(), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.color_EBEBEB, null, customAction));
                gradientDrawable.setColor(iResolveColor);
                gradientDrawable.setStroke((int) f10, iResolveColor2);
            }
            view.setBackground(gradientDrawable);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void filterSearchIconTint(ImageView imageView, CustomAction customAction) {
        try {
            Drawable background = imageView.getBackground();
            if (background == null) {
                return;
            }
            int iResolveColor = SFPaletteUtility.resolveColor(imageView.getContext(), SFPaletteUtility.createSfBgColor(SFPalette.BG.SEARCH_ICON_COLOR, R.color.subtitle_color_regular, null, customAction));
            Drawable drawableMutate = background.mutate();
            drawableMutate.setColorFilter(iResolveColor, PorterDuff.Mode.SRC_IN);
            imageView.setBackground(drawableMutate);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void filterSelectionBarColor(View view, CustomAction customAction) {
        try {
            int iResolveColor = SFPaletteUtility.resolveColor(view.getContext(), SFPaletteUtility.createSfBgColor(SFPalette.BG.CTA_PRIMARY_STRONG, R.color.color_004299, null, customAction));
            Drawable background = view.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background.mutate()).setColor(iResolveColor);
            } else if (background != null) {
                Drawable drawableMutate = background.mutate();
                drawableMutate.setColorFilter(iResolveColor, PorterDuff.Mode.SRC_IN);
                view.setBackground(drawableMutate);
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setBackGroundColor(ViewGroup viewGroup, net.one97.storefront.modal.sfcommon.View view) {
        Resources resources = viewGroup.getResources();
        int i10 = R.color.transparent;
        resources.getColor(i10);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        int[] gradientColorArray = WidgetUtil.getGradientColorArray(view, viewGroup.getContext());
        if (gradientColorArray != null) {
            viewGroup.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, gradientColorArray));
        } else if (view == null || view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getBgColor())) {
            viewGroup.setBackgroundColor(viewGroup.getResources().getColor(i10));
        } else {
            viewGroup.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getBgColor(), viewGroup.getContext(), viewGroup.getResources().getColor(i10)));
        }
    }

    public static void setBackGroundColorForView(TextView textView, String str, CustomAction customAction) {
        if (str == null || str.isEmpty()) {
            textView.setBackgroundColor(RFQ3AA8.eLbhX59K(textView.getContext(), R.color.color_F0BF44));
        } else {
            textView.setBackgroundColor(SFSColorUtils.getParsedColor(str, textView.getContext()));
        }
    }

    public static void setColorBgTheme(ViewGroup viewGroup, String str, int i10, int i11, CustomAction customAction) {
        if (i10 == 0) {
            try {
                i10 = R.color.sf_white;
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return;
            }
        }
        viewGroup.getBackground().setColorFilter(SFPaletteUtility.resolveColor(viewGroup.getContext(), SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, i10, str, customAction)), PorterDuff.Mode.SRC_IN);
    }

    public static void setColorBgWithDefault(ViewGroup viewGroup, String str, CustomAction customAction) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            viewGroup.getBackground().setColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setColorbg(ViewGroup viewGroup, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            viewGroup.getBackground().setColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setDarkForegroundWithUrlAction(View view, String str, CustomAction customAction) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        view.setForeground(RFQ3AA8.osx7Pl0E(view.getContext(), R.drawable.sf_item_list_ripple));
    }

    public static void setDescriptionBgColor(View view, String str, String str2, boolean z10, String str3, String str4) {
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(SFSColorUtils.getParsedColor(str4, view.getContext(), R.color.black));
        }
        int parsedColor = SFSColorUtils.getParsedColor(str2, view.getContext(), R.color.transparent);
        int parsedColor2 = z10 ? SFSColorUtils.getParsedColor(str3, view.getContext(), R.color.color_E3F6EC) : SFSColorUtils.getParsedColor(str, view.getContext(), R.color.white);
        if (view.getBackground() instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
            gradientDrawable.setColor(parsedColor2);
            gradientDrawable.setStroke(z10 ? 2 : 0, parsedColor);
        } else if (view.getBackground() instanceof LayerDrawable) {
            ((LayerDrawable) view.getBackground()).findDrawableByLayerId(R.id.bg_color_ll).setTint(parsedColor2);
        } else {
            view.setBackgroundTintList(ColorStateList.valueOf(parsedColor2));
        }
    }

    public static void setDividerTheme(View view, CustomAction customAction) {
        try {
            view.setBackgroundColor(SFPaletteUtility.resolveColor(view.getContext(), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.color_EBEBEB, null, customAction)));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setGradientBg(View view, net.one97.storefront.modal.sfcommon.View view2) {
        if (view2 == null || view2.getmMetaLayout() == null) {
            view.setBackground(RFQ3AA8.osx7Pl0E(view.getContext(), R.drawable.sf_level_up_bg));
        } else {
            setGradientView(view, WidgetUtil.getGradientColorArray(view2, view.getContext()), null, view2.getmMetaLayout());
        }
    }

    private static void setGradientView(View view, int[] iArr, String str, MetaLayout metaLayout) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        float fConvertDpToPixel = ViewUtils.convertDpToPixel(SFConstants.DIMEN_8_F.floatValue(), view.getContext());
        if (iArr != null) {
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        } else if (str == null || str.isEmpty()) {
            gradientDrawable.setColor(SFSColorUtils.getParsedColor(metaLayout != null ? metaLayout.getBgColor() : null, view.getContext(), R.color.white));
        } else {
            gradientDrawable.setColor(SFSColorUtils.getParsedColor(str, view.getContext(), R.color.white));
        }
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(fConvertDpToPixel);
        int parsedColor = R.color.color_CFBCB9;
        if (metaLayout != null && metaLayout.getmBoundaryColor() != null && !metaLayout.getmBoundaryColor().isEmpty()) {
            parsedColor = SFSColorUtils.getParsedColor(metaLayout.getmBoundaryColor(), view.getContext(), R.color.transparent);
        }
        gradientDrawable.setStroke(2, parsedColor);
        view.setBackground(gradientDrawable);
    }

    public static void setHeaderBackground(View view, net.one97.storefront.modal.sfcommon.View view2) {
        String headerBgColor = SFConstants.SF_WHITE_COLOR_CONSTANT;
        if (view2 == null || view2.getmMetaLayout() == null) {
            setGradientView(view, null, SFConstants.SF_WHITE_COLOR_CONSTANT, null);
            return;
        }
        if (!TextUtils.isEmpty(view2.getmMetaLayout().getHeaderBgColor())) {
            headerBgColor = view2.getmMetaLayout().getHeaderBgColor();
        }
        setGradientView(view, null, headerBgColor, view2.getmMetaLayout());
    }

    public static void setHeaderBackgroundColor(View view, net.one97.storefront.modal.sfcommon.View view2, CustomAction customAction) {
        String headerBgColor = (view2 == null || view2.getmMetaLayout() == null || TextUtils.isEmpty(view2.getmMetaLayout().getHeaderBgColor())) ? null : view2.getmMetaLayout().getHeaderBgColor();
        Drawable background = view.getBackground();
        if (background != null) {
            ((GradientDrawable) background.mutate()).setColor(SFSColorUtils.getParsedColor(headerBgColor, view.getContext(), R.color.title_header_color_regular));
        }
    }

    public static void setStrokeAndBgColor(ViewGroup viewGroup, Item item) {
        if (item == null || item.getLayout() == null) {
            WidgetUtil.INSTANCE.updateContainerBackground(viewGroup, RFQ3AA8.eLbhX59K(viewGroup.getContext(), R.color.sf_smart_button_border_color), RFQ3AA8.eLbhX59K(viewGroup.getContext(), R.color.sf_new_white), 2);
        } else {
            WidgetUtil.INSTANCE.updateContainerBackground(viewGroup, !"v2".equalsIgnoreCase(item.getStorefrontUiType()) ? SFSColorUtils.getParsedColor(item.getLayout().getBorderColor(), viewGroup.getContext(), R.color.sf_smart_button_border_color) : 0, SFSColorUtils.getParsedColor(item.getLayout().getBgColor(), viewGroup.getContext(), R.color.sf_new_white), 2);
        }
    }

    public static void setStrokeAndBgColorFor3xn(ViewGroup viewGroup, Item item) {
        if (item == null || item.getLayout() == null) {
            WidgetUtil.INSTANCE.updateContainerBackground(viewGroup, RFQ3AA8.eLbhX59K(viewGroup.getContext(), R.color.color_35C9F3), RFQ3AA8.eLbhX59K(viewGroup.getContext(), R.color.color_E0F5FD), 2);
        } else {
            WidgetUtil.INSTANCE.updateContainerBackground(viewGroup, SFSColorUtils.getParsedColor(item.getLayout().getBorderColor(), viewGroup.getContext(), R.color.color_35C9F3), SFSColorUtils.getParsedColor(item.getLayout().getBgColor(), viewGroup.getContext(), R.color.color_E0F5FD), 2);
        }
    }

    public static void setTextBackground(TextView textView, String str, CustomAction customAction, int i10, int i11) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    i10 = SFPaletteUtility.resolveColor(textView.getContext(), SFPaletteUtility.createSfBgColorXML(SFPalette.BG.CTA_BG_COLOR, i10, str, customAction));
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return;
            }
        }
        textView.getBackground().setColorFilter(i10, PorterDuff.Mode.SRC_IN);
    }

    public static void setV3Foreground(View view, SFItemRVViewHolder sFItemRVViewHolder, Item item) {
        if (sFItemRVViewHolder == null || sFItemRVViewHolder.getmCustomAction() == null || sFItemRVViewHolder.getmCustomAction().getIsfContainerDataProvider() == null || !sFItemRVViewHolder.getmCustomAction().getIsfContainerDataProvider().isHomeExperimentEnabled()) {
            view.setForeground(RFQ3AA8.osx7Pl0E(view.getContext(), R.drawable.sf_item_list_ripple));
        } else {
            view.setForeground(WidgetUtil.INSTANCE.setCustomForeground(view.getContext(), Integer.valueOf(HomeRevampV3.getBannerCornerRadius(sFItemRVViewHolder, item)), sFItemRVViewHolder.getmCustomAction()));
        }
    }

    public static void setWebViewCornerRadius(SFIFrameWebview sFIFrameWebview, Integer num) {
        if (num != null) {
            try {
                if (num.intValue() > 0) {
                    sFIFrameWebview.setCornerRadius(num.intValue());
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
    }

    public static void tabLayoutIndicatorColor(TabLayout tabLayout, CustomAction customAction) {
        try {
            tabLayout.setSelectedTabIndicatorColor(SFPaletteUtility.resolveColor(tabLayout.getContext(), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.TAB_INDICATOR_COLOR, R.color.color_1576DB, null, customAction)));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbed1FilterBackground(View view, CustomAction customAction) {
        try {
            SFPaletteUtility.setSfBgColor(view, SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.color_F5F5F5, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbed1FilterFooterBackground(View view, CustomAction customAction) {
        try {
            SFPaletteUtility.setSfBgColor(view, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, R.color.sf_white, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbed1FilterRailDivider(View view, CustomAction customAction) {
        try {
            view.setBackgroundColor(SFPaletteUtility.resolveColor(view.getContext(), SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.color_F5F5F5, null, customAction)));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbed1FilterValueDivider(View view, CustomAction customAction) {
        try {
            view.setBackgroundColor(SFPaletteUtility.resolveColor(view.getContext(), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.color_EBEBEB, null, customAction)));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbed1WidgetBackground(View view, CustomAction customAction) {
        try {
            SFPaletteUtility.setSfBgColor(view, SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.color_F5F5F5, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbedDivider(View view, CustomAction customAction) {
        try {
            view.setBackgroundColor(SFPaletteUtility.resolveColor(view.getContext(), SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.color_EBEBEB, null, customAction)));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbedSortClose(ImageView imageView, CustomAction customAction) {
        try {
            imageView.setBackgroundResource(CustomActionHelper.INSTANCE.isDarkModeEnabled(customAction) ? R.drawable.tabbed1_dark_sort_dismiss : R.drawable.tabbed1_light_sort_dismiss);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void updateDarkForeground(View view, CustomAction customAction) {
        if (view != null) {
            try {
                if (view.getForeground() == null) {
                    view.setForeground(RFQ3AA8.osx7Pl0E(view.getContext(), R.drawable.sf_item_list_ripple));
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
    }

    public static void updateDarkModeForeground(View view, CustomAction customAction) {
        try {
            view.setForeground(WidgetUtil.INSTANCE.setCustomForeground(view.getContext(), Integer.valueOf(LNd998w.osx7Pl0E(0)), customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setColorbg(TextView textView, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            textView.getBackground().setColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setHeaderBackgroundColor(View view, net.one97.storefront.modal.sfcommon.View view2) {
        String headerBgColor = (view2 == null || view2.getmMetaLayout() == null || TextUtils.isEmpty(view2.getmMetaLayout().getHeaderBgColor())) ? null : view2.getmMetaLayout().getHeaderBgColor();
        Drawable background = view.getBackground();
        if (background != null) {
            ((GradientDrawable) background.mutate()).setColor(SFSColorUtils.getParsedColor(headerBgColor, view.getContext(), R.color.transparent));
        }
    }

    public static void setDarkForeground(View view, CustomAction customAction) {
    }

    public static void setTransparentBGForDark(ViewGroup viewGroup, CustomAction customAction) {
    }
}
