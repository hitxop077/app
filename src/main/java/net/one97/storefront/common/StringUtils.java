package net.one97.storefront.common;

import android.text.TextUtils;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class StringUtils {
    private StringUtils() {
    }

    public static String formatIndianNumber(String str) {
        String withCommas;
        String str2 = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String strTrim = str.trim();
            if (strTrim.startsWith(ku.XbU7b.ANY_NON_NULL_MARKER)) {
                strTrim = strTrim.substring(1);
                str2 = ku.XbU7b.ANY_NON_NULL_MARKER;
            } else if (strTrim.startsWith(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                strTrim = strTrim.substring(1);
            } else {
                str2 = "";
            }
            double dAbs = Math.abs(Double.parseDouble(strTrim));
            if (dAbs == 0.0d) {
                return "0";
            }
            if (dAbs >= 1.0E9d) {
                withCommas = formatWithOneDecimal(dAbs / 1.0E9d) + "B";
            } else if (dAbs >= 1.0E7d) {
                withCommas = formatWithOneDecimal(dAbs / 1.0E7d) + "Cr";
            } else if (dAbs >= 100000.0d) {
                withCommas = formatWithOneDecimal(dAbs / 100000.0d) + "L";
            } else {
                withCommas = formatWithCommas(String.valueOf((long) dAbs));
            }
            return str2 + withCommas;
        } catch (NumberFormatException unused) {
            LogUtils.e("formatIndianNumber", "Invalid number format: " + str);
            return str;
        }
    }

    private static String formatWithCommas(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (int i11 = length - 1; i11 >= 0; i11--) {
            if (i10 == 3) {
                sb2.insert(0, ",");
                i10 = 0;
            }
            sb2.insert(0, str.charAt(i11));
            i10++;
        }
        return sb2.toString();
    }

    private static String formatWithOneDecimal(double d10) {
        double dRound = Math.round(d10 * 10.0d) / 10.0d;
        long j10 = (long) dRound;
        return dRound == ((double) j10) ? String.valueOf(j10) : String.format(Locale.US, "%.1f", Double.valueOf(dRound));
    }

    public static String getDescription(CJRGridProduct cJRGridProduct) {
        try {
            return cJRGridProduct.getAttribute().getDescription();
        } catch (NullPointerException unused) {
            return "";
        }
    }

    public static String getDiscountPerc(String str) {
        return Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE;
    }

    public static String getFormattedDiscount(String str) {
        int i10 = 0;
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    i10 = (int) Double.parseDouble(str);
                }
            } catch (Exception e10) {
                LogUtils.e("FormattedDiscount", "EXCEPTION == " + e10.getMessage());
            }
        }
        return i10 > 0 ? String.valueOf(i10) : "";
    }

    public static String getFormattedDiscountForOfferPrice(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    return String.valueOf((int) Double.parseDouble(str));
                }
            } catch (Exception e10) {
                LogUtils.e("FormattedDiscount", "EXCEPTION in offer price== " + e10.getMessage());
            }
        }
        return "";
    }

    public static String getOfferText(String str) {
        return str + "% Off";
    }

    public static String getOfferV1Subtext(Item item) {
        try {
            return item.getPromoData().get(0).getOfferV1().getmSubtext();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    public static String getOfferV1Text(CJRGridProduct cJRGridProduct) {
        return (cJRGridProduct == null || cJRGridProduct.getPromoData() == null || cJRGridProduct.getPromoData().isEmpty() || cJRGridProduct.getPromoData().get(0) == null || cJRGridProduct.getPromoData().get(0).getOfferV1() == null) ? "" : cJRGridProduct.getPromoData().get(0).getOfferV1().getmText();
    }

    public static String getPointsOrActualPrice(String str, String str2) {
        return TextUtils.isEmpty(str) ? getRupeesFormat(str2) : getRupeesFormat(str);
    }

    public static String getRupeesFormat(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(new Locale("en", "in"));
        currencyInstance.setMaximumFractionDigits(0);
        try {
            return currencyInstance.format((int) Float.parseFloat(str));
        } catch (Exception e10) {
            LogUtils.e("StringUtils", "Error formatting rupees amount: " + str, e10);
            return currencyInstance.format(0L);
        }
    }

    public static String getVariantLabel(CJRGridProduct cJRGridProduct) {
        try {
            return cJRGridProduct.getVariant().getDimensions().get(0).getLabel();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    public static boolean hasOfferV1(CJRGridProduct cJRGridProduct) {
        try {
            return !TextUtils.isEmpty(cJRGridProduct.getPromoData().get(0).getOfferV1().getmText());
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return false;
        }
    }

    public static boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean isList(String str) {
        return ViewHolderFactory.getGridSpan(str) == 1;
    }

    public static boolean isNonVegFood(CJRGridProduct.Attribute attribute) {
        return attribute != null && SFConstants.NON_VEG.equalsIgnoreCase(attribute.getVegNonveg());
    }

    public static boolean isOfferV1SingleRedemptionType(Item item) {
        try {
            return SFConstants.SINGLE_REDEMPTION.equalsIgnoreCase(item.getPromoData().get(0).getOfferV1().getmType());
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return false;
        }
    }

    public static String join(List<String> list, String str) {
        return TextUtils.join(str, list);
    }

    public static String toQuery(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (i10 == 0) {
                sb2.append(String.format("?%1$s=%2$s", entry.getKey(), entry.getValue()));
            } else {
                sb2.append(String.format("&%1$s=%2$s", entry.getKey(), entry.getValue()));
            }
            i10++;
        }
        return sb2.toString();
    }

    public static boolean isOfferV1SingleRedemptionType(CJRGridProduct cJRGridProduct) {
        if (cJRGridProduct == null || cJRGridProduct.getPromoData() == null || cJRGridProduct.getPromoData().isEmpty() || cJRGridProduct.getPromoData().get(0) == null || cJRGridProduct.getPromoData().get(0).getOfferV1() == null) {
            return false;
        }
        return SFConstants.SINGLE_REDEMPTION.equalsIgnoreCase(cJRGridProduct.getPromoData().get(0).getOfferV1().getmType());
    }

    public static String getOfferV1Subtext(CJRGridProduct cJRGridProduct) {
        if (cJRGridProduct != null && cJRGridProduct.getPromoData() != null && !cJRGridProduct.getPromoData().isEmpty() && cJRGridProduct.getPromoData().get(0) != null && cJRGridProduct.getPromoData().get(0).getOfferV1() != null) {
            return cJRGridProduct.getPromoData().get(0).getOfferV1().getmSubtext();
        }
        return "";
    }

    public static String getOfferV1Text(Item item) {
        try {
            return item.getPromoData().get(0).getOfferV1().getmText();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }
}
