package net.one97.storefront.utils;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SmartGroupGridUtil {
    private SmartGroupGridUtil() {
    }

    public static String getFirstLetter(Item item) {
        return !TextUtils.isEmpty(item.getmName()) ? String.valueOf(item.getmName().charAt(0)) : "";
    }

    public static GradientDrawable setDrawableColor(int i10, Context context) {
        GradientDrawable gradientDrawable = (GradientDrawable) z6zhp7pd.GU39Hcg.ivfTYNl(context.getResources(), R.drawable.sfs_groud_grid_bg, context.getTheme());
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    public static GradientDrawable setPopUpBgColor(int i10, Context context) {
        GradientDrawable gradientDrawable = (GradientDrawable) z6zhp7pd.GU39Hcg.ivfTYNl(context.getResources(), R.drawable.sfs_popup_bg_white, context.getTheme());
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }
}
