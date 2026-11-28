package net.one97.storefront.view.viewbindings;

import Yc.W7Cnq5;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import fc6oya3h.RFQ3AA8;
import kotlin.Pair;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RecoWidgetViewBindings {
    private RecoWidgetViewBindings() {
    }

    public static void setCTABGColor(TextView textView, Item item) {
        int i10 = R.color.transparent;
        int i11 = R.color.color_00b9f5;
        int iELbhX59K = RFQ3AA8.eLbhX59K(textView.getContext(), i10);
        int iELbhX59K2 = RFQ3AA8.eLbhX59K(textView.getContext(), i11);
        if (item != null && item.getCta() != null) {
            if (!TextUtils.isEmpty(item.getCta().getBgColor())) {
                iELbhX59K = SFSColorUtils.getParsedColor(item.getCta().getBgColor(), textView.getContext(), i10);
            }
            if (!TextUtils.isEmpty(item.getCta().getBorderColor())) {
                iELbhX59K2 = SFSColorUtils.getParsedColor(item.getCta().getBorderColor(), textView.getContext(), i11);
            }
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(1, iELbhX59K2);
        gradientDrawable.setColor(iELbhX59K);
        gradientDrawable.setCornerRadius(LNd998w.osx7Pl0E(100));
        textView.setBackground(gradientDrawable);
    }

    public static void setCircularImage(ImageView imageView, String str, Context context, String str2, int i10, CustomAction customAction) {
        if (context == null) {
            context = imageView.getContext();
        }
        Context context2 = context;
        if (ImageUtility.isActivitydestroyed(context2) || TextUtils.isEmpty(str)) {
            return;
        }
        ImageUtility.loadImageAsync(imageView, context2, str, str2, i10, (customAction == null || customAction.getIsfContainerDataProvider() == null || customAction.getIsfContainerDataProvider().getMetaDetails() == null) ? null : customAction.getIsfContainerDataProvider().getMetaDetails());
    }

    public static void setDismissalSubtitleColor(TextView textView, String str) {
        int iELbhX59K = RFQ3AA8.eLbhX59K(textView.getContext(), R.color.color_506D85);
        try {
            iELbhX59K = Color.parseColor(CommonViewBindings.getColor(str));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
        textView.setTextColor(iELbhX59K);
    }

    public static void setDrawableTintColor(ImageView imageView, String str) {
        int iELbhX59K = RFQ3AA8.eLbhX59K(imageView.getContext(), R.color.color_00B8F5);
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    try {
                        iELbhX59K = Color.parseColor(CommonViewBindings.getColor(str));
                    } catch (Exception e10) {
                        LogUtils.printStackTrace(e10);
                    }
                    imageView.setColorFilter(iELbhX59K, PorterDuff.Mode.SRC_IN);
                }
            } finally {
                imageView.setColorFilter(iELbhX59K, PorterDuff.Mode.SRC_IN);
            }
        }
    }

    public static void setItemBG(ViewGroup viewGroup, Item item, Context context, CustomAction customAction) {
        String borderColor;
        int i10 = R.color.widget_bg_color_regular;
        int i11 = R.color.transparent;
        String str = null;
        if (item == null || item.getLayout() == null) {
            borderColor = null;
        } else {
            String bgColor = !TextUtils.isEmpty(item.getLayout().getBgColor()) ? item.getLayout().getBgColor() : null;
            borderColor = TextUtils.isEmpty(item.getLayout().getBorderColor()) ? null : item.getLayout().getBorderColor();
            str = bgColor;
        }
        int iResolveColor = SFPaletteUtility.resolveColor(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.VIEW_BG_COLOR, i10, str, customAction));
        int iResolveColor2 = SFPaletteUtility.resolveColor(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.VIEW_BORDER, i11, borderColor, customAction));
        int widgetCornerRadius = (int) HomeRevampV3.getWidgetCornerRadius(customAction, LNd998w.osx7Pl0E(12));
        if (ViewHolderFactory.TYPE_CAROUSEL_ICON_4X.equalsIgnoreCase(item.getParentType())) {
            widgetCornerRadius = LNd998w.osx7Pl0E(12);
        }
        viewGroup.setBackground(WidgetUtil.INSTANCE.getCustomBackground(context, iResolveColor, widgetCornerRadius, iResolveColor2, 1, null, null));
    }

    public static void setReccoLabelTextBackground(TextView textView, String str, CustomAction customAction, int i10, int i11) {
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadii(new float[]{LNd998w.osx7Pl0E(12), LNd998w.osx7Pl0E(12), 0.0f, 0.0f, LNd998w.osx7Pl0E(4), LNd998w.osx7Pl0E(4), 0.0f, 0.0f});
            if (str != null && !str.isEmpty()) {
                i10 = SFSColorUtils.getParsedColor(str, textView.getContext(), i10);
            }
            gradientDrawable.setColor(i10);
            textView.setBackground(gradientDrawable);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public static void setSubtitleColor(TextView textView, String str, int i10, int i11, boolean z10, CustomAction customAction, boolean z11) {
        if (str != null && !str.isEmpty()) {
            try {
                i10 = Color.parseColor(CommonViewBindings.getColor(str));
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            }
        }
        if (z10) {
            Drawable background = textView.getBackground();
            if (background instanceof GradientDrawable) {
                background.clearColorFilter();
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                gradientDrawable.setStroke(1, i10);
                if (z11) {
                    gradientDrawable.setColor(RFQ3AA8.eLbhX59K(textView.getContext(), R.color.white));
                }
            }
            textView.setBackground(background);
        }
        textView.setTextColor(i10);
    }

    public static void setTitleColor(TextView textView, View view) {
        Resources resources;
        int i10;
        if (view != null) {
            if (ViewHolderFactory.TYPE_CAROUSEL_TOI.equalsIgnoreCase(view.getType())) {
                resources = textView.getResources();
                i10 = R.color.color_1D2F54;
            } else {
                resources = textView.getResources();
                i10 = R.color.black;
            }
            textView.setTextColor(resources.getColor(i10));
        }
    }

    public static void setTitleSize(TextView textView, View view) {
        if (view != null) {
            textView.setTextSize("carousel-2".equalsIgnoreCase(view.getType()) ? 1 : 2, ViewHolderFactory.TYPE_CAROUSEL_TOI.equalsIgnoreCase(view.getType()) ? 16.0f : 18.0f);
        }
    }

    public static void setUserInital(TextView textView, String str, Context context, String str2) {
        textView.setText(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        Drawable background = textView.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(SFSColorUtils.getParsedColor(str2, context));
        }
    }

    public static void setUserInitalBG(TextView textView, String str, Context context) {
        if (str == null || str.isEmpty()) {
            return;
        }
        textView.setText(str);
        Pair pairELbhX59K = W7Cnq5.eLbhX59K(str);
        String str2 = !TextUtils.isEmpty((CharSequence) pairELbhX59K.component1()) ? (String) pairELbhX59K.component1() : "";
        Drawable background = textView.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(SFSColorUtils.getParsedColor(str2, context));
        }
        textView.setTextColor(SFSColorUtils.getParsedColor((String) pairELbhX59K.component2(), context));
    }

    public static void setUserInital(ViewGroup viewGroup, Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        Drawable background = viewGroup.getBackground();
        if (background instanceof GradientDrawable) {
            int parsedColor = SFSColorUtils.getParsedColor(str, context);
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            gradientDrawable.setColor(parsedColor);
            gradientDrawable.setStroke((int) Utils.dp2px(1.0f), parsedColor);
        }
    }
}
