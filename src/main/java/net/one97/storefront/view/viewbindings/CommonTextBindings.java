package net.one97.storefront.view.viewbindings;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import fc6oya3h.RFQ3AA8;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CommonTextBindings {
    private static final float DEFAULT_CTA_TEXT_SIZE = 12.0f;

    private CommonTextBindings() {
    }

    private static void applyFilterPillTextColor(TextView textView, CustomAction customAction, Boolean bool, String str) {
        try {
            if ("v2".equals(SFUtils.getStorefrontUIType(customAction))) {
                ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), str);
            }
            boolean zEquals = Boolean.TRUE.equals(bool);
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(zEquals ? SFPalette.TEXT.FILTER_PILL_APPLIED_TEXT_COLOR : SFPalette.TEXT.FILTER_PILL_TEXT_COLOR, zEquals ? R.color.sf_white : R.color.color_7E7E7E, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void filterPillTitleText(TextView textView, CustomAction customAction, Boolean bool) {
        applyFilterPillTextColor(textView, customAction, bool, SFConstants.INTER_MEDIUM);
    }

    public static void filterPillValueText(TextView textView, CustomAction customAction, Boolean bool) {
        applyFilterPillTextColor(textView, customAction, bool, SFConstants.INTER_REGULAR);
    }

    public static void setCtaTextTheme(TextView textView, CustomAction customAction) {
        try {
            if (!"v2".equals(SFUtils.getStorefrontUIType(customAction))) {
                textView.setTextColor(RFQ3AA8.eLbhX59K(textView.getContext(), R.color.cta_color_regular));
            } else {
                textView.setTextColor(RFQ3AA8.eLbhX59K(textView.getContext(), R.color.cta_color_regular));
                ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_SEMIBOLD);
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setHeaderTextTheme(TextView textView, CustomAction customAction) {
        try {
            if ("v2".equals(SFUtils.getStorefrontUIType(customAction))) {
                ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_SEMIBOLD);
            }
            SFPaletteUtility.setSfTextColor(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.header_color_regular, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setItemTextThemeRevampGrp(TextView textView, CustomAction customAction) {
        try {
            ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
            SFPaletteUtility.setSfTextColor(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, "v2".equals(SFUtils.getStorefrontUIType(customAction)) ? R.color.title_color_regular : R.color.color_414244, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setLabelData(TextView textView, Item item) {
        if (item == null || item.getLayout() == null) {
            textView.setVisibility(8);
            return;
        }
        Item.LayoutData layout = item.getLayout();
        if (TextUtils.isEmpty(layout.getmLabel())) {
            textView.setVisibility(8);
        } else {
            textView.setText(layout.getmLabel());
            textView.setVisibility(0);
        }
        textView.setBackground(CommonViewBindings.getRoundedDrawable(SFSColorUtils.getParsedColor(layout.getLabelBgColor(), textView.getContext(), R.color.color_FFE03F), textView.getContext()));
        textView.setTextColor(SFSColorUtils.getParsedColor(layout.getLabelColor(), textView.getContext(), R.color.color_101010));
    }

    public static void setMetaTitleTextColor(TextView textView, String str) {
        textView.setTextColor(SFSColorUtils.getParsedColor(str, textView.getContext(), R.color.color_101010));
    }

    public static void setSfHighlightText(TextView textView, CharSequence charSequence, String str) {
        if (charSequence == null) {
            charSequence = str;
        }
        textView.setText(charSequence);
    }

    public static void setSubtitleTextTheme(TextView textView, CustomAction customAction) {
        try {
            if ("v2".equals(SFUtils.getStorefrontUIType(customAction))) {
                ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_REGULAR);
            }
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.subtitle_color_regular, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setSubtitleTextThemeWithoutFontChange(TextView textView, CustomAction customAction) {
        try {
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.subtitle_color_regular, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setTagData(TextView textView, Item item) {
        if (item == null || item.getLayout() == null) {
            return;
        }
        Item.LayoutData layout = item.getLayout();
        if (TextUtils.isEmpty(layout.getmLabel())) {
            textView.setVisibility(8);
        } else {
            textView.setText(layout.getmLabel());
            textView.setVisibility(0);
        }
        textView.setBackground(CommonViewBindings.getRoundedDrawable(SFSColorUtils.getParsedColor(layout.getLabelBgColor(), textView.getContext(), R.color.light_green), textView.getContext()));
        textView.setTextColor(SFSColorUtils.getParsedColor(layout.getLabelColor(), textView.getContext(), R.color.green_text_color));
    }

    public static void setTagDataListBig(TextView textView, Item item) {
        if (item == null || item.getLayout() == null) {
            return;
        }
        Item.LayoutData layout = item.getLayout();
        if (TextUtils.isEmpty(layout.getmLabel()) || ViewHolderFactory.TYPE_PORTRAIT_3XN.equalsIgnoreCase(item.getParentType())) {
            textView.setVisibility(8);
        } else {
            textView.setText(layout.getmLabel());
            textView.setVisibility(0);
        }
        textView.setBackground(CommonViewBindings.getRoundedDrawable(SFSColorUtils.getParsedColor(layout.getLabelBgColor(), textView.getContext(), R.color.transparent_bg), textView.getContext()));
        textView.setTextColor(SFSColorUtils.getParsedColor(layout.getLabelColor(), textView.getContext(), R.color.sf_new_white));
    }

    public static void setTextBgAndColor(TextView textView, String str, String str2) {
        textView.setBackgroundTintList(ColorStateList.valueOf(SFSColorUtils.getParsedColor(str, textView.getContext(), R.color.white)));
        textView.setTextColor(SFSColorUtils.getParsedColor(str2, textView.getContext(), R.color.black));
    }

    public static void setTextColor(TextView textView, String str) {
        textView.setTextColor(SFSColorUtils.getParsedColor(CommonViewBindings.getColor(str), textView.getContext(), RFQ3AA8.eLbhX59K(textView.getContext(), R.color.sf_black)));
    }

    public static void setTextColorWithItem(TextView textView, String str, CustomAction customAction, int i10, int i11) {
        try {
            int iELbhX59K = RFQ3AA8.eLbhX59K(textView.getContext(), R.color.color_text_101010);
            if (i10 == 0) {
                i10 = iELbhX59K;
            }
            if (str != null && !str.isEmpty()) {
                i10 = SFSColorUtils.getParsedColor(str, textView.getContext(), i10);
            }
            textView.setTextColor(i10);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setTextSize(TextView textView, String str, float f10, boolean z10) {
        if (textView != null) {
            int i10 = z10 ? 2 : 1;
            try {
                if (!StringUtils.isEmpty(str)) {
                    f10 = Integer.parseInt(str);
                } else if (f10 == 0.0f) {
                    f10 = 12.0f;
                }
                textView.setTextSize(i10, f10);
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
    }

    public static void setTitleTextTheme(TextView textView, CustomAction customAction) {
        try {
            if ("v2".equals(SFUtils.getStorefrontUIType(customAction))) {
                ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
            }
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.title_color_regular, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    public static void setTitleTextThemeRevamp(TextView textView, CustomAction customAction) throws Throwable {
        Integer numValueOf;
        Integer num = null;
        try {
            try {
                if ("v2".equals(SFUtils.getStorefrontUIType(customAction))) {
                    numValueOf = Integer.valueOf(R.color.title_color_regular);
                    try {
                        ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
                    } catch (Exception e10) {
                        e = e10;
                        LogUtils.printStackTrace(e);
                        if (numValueOf != null) {
                            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, numValueOf.intValue(), null, customAction));
                            return;
                        }
                        return;
                    }
                } else {
                    ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_SEMIBOLD);
                    numValueOf = Integer.valueOf(R.color.title_color_regular_revamp);
                }
                SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, numValueOf.intValue(), null, customAction));
            } catch (Exception e11) {
                e = e11;
                numValueOf = null;
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, num.intValue(), null, customAction));
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, num.intValue(), null, customAction));
            }
            throw th;
        }
    }

    public static void setTitleTextThemeWithBETextColor(TextView textView, CustomAction customAction, String str, boolean z10, boolean z11, boolean z12) {
        try {
            if (!TextUtils.isEmpty(str)) {
                SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.transparent, str, customAction));
                if (z12) {
                    return;
                }
                ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_MEDIUM);
                return;
            }
            if (z10) {
                if (z11) {
                    CommonViewBindings.setSubtitleTextThemeWithTitleColor(textView, customAction);
                    return;
                } else {
                    setSubtitleTextTheme(textView, customAction);
                    return;
                }
            }
            if (z12) {
                CommonViewBindings.setTitleTextThemeWithSemiBold(textView, customAction);
            } else {
                setTitleTextTheme(textView, customAction);
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setTitleTextThemeWithBETextColor1(TextView textView, CustomAction customAction, String str, boolean z10, boolean z11, boolean z12, Item item) {
        Item.LayoutData layoutData;
        try {
            if (TextUtils.isEmpty(str)) {
                if (SFConstants.P2P_REMINDER.equalsIgnoreCase(item.getDataType()) && (layoutData = item.mLayout) != null && !TextUtils.isEmpty(layoutData.getNameTextColor())) {
                    str = item.mLayout.getNameTextColor();
                } else if (item.getLayout() != null && !TextUtils.isEmpty(item.getLayout().getTextColor())) {
                    str = item.getLayout().getTextColor();
                }
            }
            setTitleTextThemeWithBETextColor(textView, customAction, str, z10, z11, z12);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setTitleTextThemeWithoutFontChange(TextView textView, CustomAction customAction) {
        try {
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.title_color_regular, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setViewTabTextColor(TextView textView, View view, CustomAction customAction) {
        int i10 = R.color.blue;
        int i11 = R.color.color_8A101010;
        if (view != null && view.getProperties() != null && !TextUtils.isEmpty(view.getProperties().getTabName())) {
            textView.setTextColor(RFQ3AA8.eLbhX59K(textView.getContext(), i11));
        } else if (view == null || view.getViewTab() == null || view.getViewTab().getTextColour() == null) {
            textView.setTextColor(RFQ3AA8.eLbhX59K(textView.getContext(), i10));
        } else {
            textView.setTextColor(SFSColorUtils.getParsedColor(view.getViewTab().getTextColour(), textView.getContext(), i10));
        }
    }

    public static void setViewTabTextSize(TextView textView, View view) {
        if (view == null || view.getViewTab() == null || TextUtils.isEmpty(view.getViewTab().getLabel()) || !TextUtils.isEmpty(view.getViewTab().getUrl())) {
            textView.setTextSize(1, 10.0f);
            ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_SEMIBOLD);
            textView.setForeground(RFQ3AA8.osx7Pl0E(textView.getContext(), R.drawable.sf_item_list_ripple_13dp_radius));
        } else {
            textView.setTextSize(1, 10.0f);
            ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_REGULAR);
            textView.setForeground(null);
        }
    }

    public static void settextColor(TextView textView, String str) {
        if (str != null) {
            try {
                textView.setTextColor(SFSColorUtils.getParsedColor(str, textView.getContext(), R.color.sf_black));
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
    }

    public static void tabbed1FilterSearchText(TextView textView, CustomAction customAction) {
        try {
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.title_color_regular, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbed1FilterTitleTheme(TextView textView, CustomAction customAction) {
        try {
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbed1FilterValueText(TextView textView, CustomAction customAction) {
        try {
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbed1TextColor(TabLayout tabLayout, CustomAction customAction) {
        try {
            Context context = tabLayout.getContext();
            SFPalette.TEXT text = SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR;
            int i10 = R.color.color_282828;
            tabLayout.setTabTextColors(SFPaletteUtility.resolveColor(context, SFPaletteUtility.createSfTextColor(text, i10, null, customAction)), SFPaletteUtility.resolveColor(tabLayout.getContext(), SFPaletteUtility.createSfTextColor(text, i10, null, customAction)));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbed1V1TitleTheme(TextView textView, CustomAction customAction) {
        try {
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void tabbedDiscountedView(TextView textView, CustomAction customAction) {
        try {
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.POSITIVE_STRONG_TEXT_COLOR, R.color.tabbed_discounted_color, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }
}
