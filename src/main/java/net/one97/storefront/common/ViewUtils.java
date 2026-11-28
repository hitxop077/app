package net.one97.storefront.common;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.paytm.utility.imagelib.VVpVRy;
import net.one97.storefront.R;
import net.one97.storefront.customviews.HSVariantBottomSheetFragment;
import net.one97.storefront.customviews.VSVariantBottomSheetFragment;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ViewUtils {
    private ViewUtils() {
    }

    public static int convertDpToPixel(float f10, Context context) {
        float f11;
        if (context != null) {
            f11 = context.getResources().getDisplayMetrics().densityDpi / 160.0f;
        } else {
            try {
                f11 = Resources.getSystem().getDisplayMetrics().density;
            } catch (Exception e10) {
                LogUtils.e("ViewUtils", "Unexpected exception", e10);
                return 0;
            }
        }
        return (int) (f10 * f11);
    }

    public static boolean isGridTypeLarge(String str) {
        return !TextUtils.isEmpty(str) && str.toUpperCase().startsWith("LARGE");
    }

    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo activeNetworkInfo;
        return (context == null || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    public static void loadImage(String str, ImageView imageView, int i10) {
        if (ImageUtility.isActivitydestroyed(imageView)) {
            return;
        }
        VVpVRy.zPJpxWz(imageView.getContext()).pIeOLUO0(str).aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oFBLnx7(imageView);
    }

    public static void performVariantClick(FragmentManager fragmentManager, String str, String str2, boolean z10, CJRGridProduct cJRGridProduct) {
        Bundle bundle = new Bundle();
        bundle.putString("parent_id", cJRGridProduct.getParentId());
        bundle.putString("product_id", cJRGridProduct.getProductID());
        bundle.putString("item_id", cJRGridProduct.getItemID());
        bundle.putString(SFConstants.RENDER_URL, str2);
        bundle.putString(SFConstants.GRID_URL, str);
        bundle.putString(SFConstants.VARIANT_LABEL, StringUtils.getVariantLabel(cJRGridProduct));
        if (cJRGridProduct.getAddToCart() == 0 || !z10) {
            HSVariantBottomSheetFragment hSVariantBottomSheetFragment = new HSVariantBottomSheetFragment();
            hSVariantBottomSheetFragment.setArguments(bundle);
            hSVariantBottomSheetFragment.setCancelable(true);
            hSVariantBottomSheetFragment.show(fragmentManager, hSVariantBottomSheetFragment.getTag());
            return;
        }
        VSVariantBottomSheetFragment vSVariantBottomSheetFragment = new VSVariantBottomSheetFragment();
        vSVariantBottomSheetFragment.setArguments(bundle);
        vSVariantBottomSheetFragment.setCancelable(true);
        vSVariantBottomSheetFragment.show(fragmentManager, vSVariantBottomSheetFragment.getTag());
    }

    public static void setPromoText(TextView textView, CJRGridProduct cJRGridProduct) {
        String offerV1Text = StringUtils.getOfferV1Text(cJRGridProduct);
        String offerV1Subtext = StringUtils.getOfferV1Subtext(cJRGridProduct);
        boolean zIsOfferV1SingleRedemptionType = StringUtils.isOfferV1SingleRedemptionType(cJRGridProduct);
        String str = offerV1Text + " " + offerV1Subtext;
        SpannableString spannableString = new SpannableString(str);
        if (!TextUtils.isEmpty(offerV1Text)) {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(zIsOfferV1SingleRedemptionType ? -65536 : -16711936);
            int iIndexOf = str.indexOf(offerV1Text);
            spannableString.setSpan(foregroundColorSpan, iIndexOf, offerV1Text.length() + iIndexOf, 33);
            spannableString.setSpan(new StyleSpan(1), iIndexOf, offerV1Text.length() + iIndexOf, 33);
        }
        if (!TextUtils.isEmpty(offerV1Subtext)) {
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(textView.getContext().getResources().getColor(R.color.sf_label1));
            int length = offerV1Text.length() + 1;
            spannableString.setSpan(foregroundColorSpan2, length, offerV1Subtext.length() + length, 33);
        }
        textView.setText(spannableString);
    }

    public static void loadImage(String str, ImageView imageView, Drawable drawable, Context context) {
        if (ImageUtility.isActivitydestroyed(context)) {
            return;
        }
        VVpVRy.zPJpxWz(context).pIeOLUO0(str).aB0u11(drawable).zPJpxWz(drawable).oFBLnx7(imageView);
    }
}
