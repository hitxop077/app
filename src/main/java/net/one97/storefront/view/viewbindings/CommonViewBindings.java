package net.one97.storefront.view.viewbindings;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.RFQ3AA8;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CommonViewBindings {
    private CommonViewBindings() {
    }

    public static String getColor(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("#")) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return "#" + str;
    }

    public static String getRatio(String str) {
        str.getClass();
        switch (str) {
            case "thin-small":
                return "343:50";
            case "banner-2_0":
                return "2:1";
            case "grid-portrait-3xn":
                return "100:130";
            case "portrait-3xn":
                return "412:480";
            case "h1-full-banner":
                return "375:460";
            case "h1-banner":
                return "16:10";
            case "thin-banner":
                return "36:10";
            default:
                return "3:1";
        }
    }

    public static GradientDrawable getRoundedDrawable(int i10, Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i10);
        gradientDrawable.setCornerRadius(ViewUtils.convertDpToPixel(4.0f, context));
        return gradientDrawable;
    }

    public static void setAccessibilityItemContentDescription(View view, Item item, String str, String str2) {
        CommonAccessibilityBindings.setAccessibilityItemContentDescription(view, item, str, str2);
    }

    public static void setAllChildrenDimensionRatio(ConstraintLayout constraintLayout, String str) {
        if (constraintLayout != null) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            rfq3aa8.mTWLV(constraintLayout);
            for (int i10 = 0; i10 < constraintLayout.getChildCount(); i10++) {
                View childAt = constraintLayout.getChildAt(i10);
                if (childAt != null) {
                    rfq3aa8.gOqrBax(childAt.getId(), getRatio(str));
                }
            }
            rfq3aa8.rjljd6i(constraintLayout);
        }
    }

    public static void setBackGroundColorForView(TextView textView, String str, CustomAction customAction) {
        CommonColorBindings.setBackGroundColorForView(textView, str, customAction);
    }

    public static void setBannerContentDescription(ImageView imageView, Integer num, Item item) {
        CommonAccessibilityBindings.setBannerContentDescription(imageView, num, item);
    }

    public static void setBannerDimensionRatio(ConstraintLayout constraintLayout, String str) {
        CommonLayoutBindings.setBannerDimensionRatio(constraintLayout, str);
    }

    public static void setBannerMargins(View view, String str, String str2) {
        CommonLayoutBindings.setBannerMargins(view, str, str2);
    }

    public static void setGradientBg(View view, net.one97.storefront.modal.sfcommon.View view2) {
        CommonColorBindings.setGradientBg(view, view2);
    }

    public static void setGradientView(View view, int[] iArr) {
        if (iArr != null) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
            gradientDrawable.setShape(0);
            view.setBackground(gradientDrawable);
        }
    }

    public static void setHeaderBackground(View view, net.one97.storefront.modal.sfcommon.View view2) {
        CommonColorBindings.setHeaderBackground(view, view2);
    }

    public static void setItemContentDescription(View view, Item item, int i10, boolean z10) {
        CommonAccessibilityBindings.setItemContentDescription(view, item, i10, z10);
    }

    public static Boolean setScrollerVisibility(SeekBar seekBar, net.one97.storefront.modal.sfcommon.View view, CustomAction customAction) {
        return CommonLayoutBindings.setScrollerVisibility(seekBar, view, customAction);
    }

    public static void setStrokeAndBgColor(ViewGroup viewGroup, Item item, int i10, int i11) {
        setStrokeAndBgColor(viewGroup, item, i10, i11, 2);
    }

    public static void setSubtitleTextTheme(TextView textView, CustomAction customAction) {
        CommonTextBindings.setSubtitleTextTheme(textView, customAction);
    }

    public static void setSubtitleTextThemeWithTitleColor(TextView textView, CustomAction customAction) {
        try {
            if ("v2".equals(SFUtils.getStorefrontUIType(customAction))) {
                ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_REGULAR);
            }
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.header_color_regular, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setTitleTextTheme(TextView textView, CustomAction customAction) {
        CommonTextBindings.setTitleTextTheme(textView, customAction);
    }

    public static void setTitleTextThemeWithSemiBold(TextView textView, CustomAction customAction) {
        try {
            if ("v2".equals(SFUtils.getStorefrontUIType(customAction))) {
                ExtensionUtils.INSTANCE.setCustomFont(textView, textView.getContext(), SFConstants.INTER_SEMIBOLD);
            }
            SFPaletteUtility.setSfTextColorOnDataBinding(textView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.title_color_regular, null, customAction));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setTitleTextThemeWithoutFontChange(TextView textView, CustomAction customAction) {
        CommonTextBindings.setTitleTextThemeWithoutFontChange(textView, customAction);
    }

    public static void setTitleViewContentDescription(View view, String str) {
        CommonAccessibilityBindings.setTitleViewContentDescription(view, str);
    }

    public static void setViewSwitcherImage(ImageView imageView, String str, String str2, Drawable drawable, CustomAction customAction) {
        CommonLayoutBindings.setViewSwitcherImage(imageView, str, str2, drawable, customAction);
    }

    public static void stopRowAndColumnCallouts(RecyclerView recyclerView) {
        CommonAccessibilityBindings.stopRowAndColumnCallouts(recyclerView);
    }

    public static void tabLayoutIndicatorColor(TabLayout tabLayout, CustomAction customAction) {
        CommonColorBindings.tabLayoutIndicatorColor(tabLayout, customAction);
    }

    public static void tabbed1FilterBackground(View view, CustomAction customAction) {
        CommonColorBindings.tabbed1FilterBackground(view, customAction);
    }

    public static void tabbedSortClose(ImageView imageView, CustomAction customAction) {
        CommonColorBindings.tabbedSortClose(imageView, customAction);
    }

    public static void setStrokeAndBgColor(ViewGroup viewGroup, Item item, int i10, int i11, int i12) {
        int i13 = R.color.sf_smart_button_border_color;
        int i14 = R.color.sf_new_white;
        if (i10 == 0) {
            i10 = i13;
        }
        if (i11 == 0) {
            i11 = i14;
        }
        if (item == null || item.getLayout() == null) {
            WidgetUtil.INSTANCE.updateContainerBackground(viewGroup, fc6oya3h.RFQ3AA8.eLbhX59K(viewGroup.getContext(), i10), fc6oya3h.RFQ3AA8.eLbhX59K(viewGroup.getContext(), i11), i12);
        } else {
            WidgetUtil.INSTANCE.updateContainerBackground(viewGroup, SFSColorUtils.getParsedColor(item.getLayout().getBorderColor(), viewGroup.getContext(), i10), SFSColorUtils.getParsedColor(item.getLayout().getBgColor(), viewGroup.getContext(), i11), i12);
        }
    }
}
