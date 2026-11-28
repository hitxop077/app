package net.one97.paytm.nativesdk.Utils;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.ClosedRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J\u0019\u0010\t\u001a\u00020\u00072\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007H\u0007J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0007J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0017\u0010\u0015\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0007H\u0007J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0017\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u001fJ\u0012\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0005H\u0007J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u0012\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070(*\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/AmountFormatUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "parseDouble", "", "str", "safeDouble", "value", "(Ljava/lang/Double;)D", "parseInt", "", "getDoubleFormaAmount", "amount", "formatNumber", "number", "priceWithDecimal", "price", "priceWithoutComma", "priceToString", "(Ljava/lang/Double;)Ljava/lang/String;", "checkIfDecimalValue", "", "priceDouble", "getFormattedAmount", "formatAmount", "priceWithTrailing0Decimal", "isDoubleContainsZero", "d", "(Ljava/lang/Double;)Z", "appendRupeeSign", "payText", "findSum", "createSmallDecimalSpannable", "Landroid/text/SpannableString;", "text", "isWholeNumber", "rangeExclusive", "Lkotlin/ranges/ClosedRange;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmountFormatUtils {
    public static final int $stable = 0;
    public static final AmountFormatUtils INSTANCE = new AmountFormatUtils();
    private static final String TAG = "AmountFormatUtils";

    private AmountFormatUtils() {
    }

    @JvmStatic
    public static final String appendRupeeSign(String payText) {
        if (!TextUtils.isEmpty(payText)) {
            Intrinsics.checkNotNull(payText);
            if (StringsKt.contains$default((CharSequence) payText, (CharSequence) SDKConstants.Amount_KEY, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) payText, (CharSequence) "₹", false, 2, (Object) null)) {
                return StringsKt.replace$default(payText, SDKConstants.Amount_KEY, "₹ %s", false, 4, (Object) null);
            }
        }
        return payText == null ? "" : payText;
    }

    @JvmStatic
    public static final boolean checkIfDecimalValue(double priceDouble) {
        return ((int) Math.ceil(priceDouble)) == ((int) Math.floor(priceDouble));
    }

    @JvmStatic
    public static final SpannableString createSmallDecimalSpannable(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SpannableString spannableString = new SpannableString(text);
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) text, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default >= 0 && iLastIndexOf$default < text.length() - 1) {
            int i10 = iLastIndexOf$default + 1;
            int i11 = i10;
            while (i11 < text.length() && Character.isDigit(text.charAt(i11))) {
                i11++;
            }
            if (i11 > i10) {
                spannableString.setSpan(new RelativeSizeSpan(0.7f), iLastIndexOf$default, i11, 33);
            }
        }
        return spannableString;
    }

    @JvmStatic
    public static final String findSum(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += Integer.parseInt(String.valueOf(str.charAt(i11)));
        }
        return String.valueOf(i10);
    }

    @JvmStatic
    public static final String formatNumber(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        return number;
    }

    @JvmStatic
    public static final String getDoubleFormaAmount(double amount) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ENGLISH, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(amount)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static final String getFormattedAmount(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        String strReplace = new Regex("^\\s+").replace(StringsKt.trim((CharSequence) new Regex("[₹, ]").replace(amount, "")).toString(), "");
        try {
            if (strReplace.length() > 0) {
                return StringsKt.contains$default((CharSequence) strReplace, (CharSequence) ".", false, 2, (Object) null) ? INSTANCE.priceWithTrailing0Decimal(Double.parseDouble(strReplace)) : priceWithDecimal(Double.parseDouble(strReplace));
            }
        } catch (NumberFormatException e10) {
            LogUtility.e(TAG, e10.getMessage());
        }
        return "";
    }

    @JvmStatic
    public static final boolean isDoubleContainsZero(Double d10) {
        return d10 != null && d10.doubleValue() % 1.0d == 0.0d;
    }

    private final boolean isWholeNumber(double d10) {
        return ((int) Math.ceil(d10)) == ((int) Math.floor(d10));
    }

    @JvmStatic
    public static final double parseDouble(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        Intrinsics.checkNotNull(str);
        try {
            return Double.parseDouble(StringsKt.replace$default(str, ",", "", false, 4, (Object) null));
        } catch (NumberFormatException unused) {
            return 0.0d;
        }
    }

    @JvmStatic
    public static final int parseInt(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNull(str);
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return 0;
        }
    }

    @JvmStatic
    public static final String priceToString(Double price) {
        if (price == null) {
            return "";
        }
        String strPriceWithDecimal = priceWithDecimal(price.doubleValue());
        if (price.doubleValue() >= 1.0d || price.doubleValue() <= 0.0d) {
            return strPriceWithDecimal;
        }
        return "0" + strPriceWithDecimal;
    }

    @JvmStatic
    public static final String priceWithDecimal(String price) {
        DecimalFormat decimalFormat;
        try {
            Intrinsics.checkNotNull(price);
            double d10 = Double.parseDouble(price);
            AmountFormatUtils amountFormatUtils = INSTANCE;
            if (amountFormatUtils.rangeExclusive(0.0d).contains(Double.valueOf(d10))) {
                decimalFormat = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.US));
            } else {
                decimalFormat = amountFormatUtils.isWholeNumber(d10) ? new DecimalFormat("##,##,##,##,###", new DecimalFormatSymbols(Locale.US)) : new DecimalFormat("##,##,##,##,###.00", new DecimalFormatSymbols(Locale.US));
            }
            String str = decimalFormat.format(d10);
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception unused) {
            return price == null ? lqJkkIVotwJU.qBGzQrOGzfo : price;
        }
    }

    private final String priceWithTrailing0Decimal(double price) {
        String str = new DecimalFormat("##,##,##,##,##0.00").format(price);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static final String priceWithoutComma(double price) {
        DecimalFormat decimalFormat;
        try {
            AmountFormatUtils amountFormatUtils = INSTANCE;
            if (amountFormatUtils.rangeExclusive(0.0d).contains(Double.valueOf(price))) {
                decimalFormat = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.US));
            } else {
                decimalFormat = amountFormatUtils.isWholeNumber(price) ? new DecimalFormat("#", new DecimalFormatSymbols(Locale.US)) : new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US));
            }
            String str = decimalFormat.format(price);
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception unused) {
            return String.valueOf(price);
        }
    }

    private final ClosedRange<Double> rangeExclusive(double d10) {
        return new ClosedRange<Double>() { // from class: net.one97.paytm.nativesdk.Utils.AmountFormatUtils.rangeExclusive.1
            public boolean contains(double value) {
                return value > 0.0d && value < 1.0d;
            }

            @Override // kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
            public boolean isEmpty() {
                return ClosedRange.DefaultImpls.isEmpty(this);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
            public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
                return contains(((Number) comparable).doubleValue());
            }

            @Override // kotlin.ranges.ClosedRange
            public Double getEndInclusive() {
                return Double.valueOf(1.0d);
            }

            @Override // kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
            public Double getStart() {
                return Double.valueOf(0.0d);
            }
        };
    }

    @JvmStatic
    public static final double safeDouble(Double value) {
        if (value != null) {
            return value.doubleValue();
        }
        return 0.0d;
    }

    @JvmStatic
    public static final String formatAmount(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            if (StringsKt.contains$default((CharSequence) amount, (CharSequence) lqJkkIVotwJU.LVZXQ, false, 2, (Object) null)) {
                double d10 = parseDouble(amount);
                if (isDoubleContainsZero(Double.valueOf(d10))) {
                    String.valueOf((long) d10);
                }
            }
        } catch (Exception unused) {
        }
        return getFormattedAmount(amount);
    }

    @JvmStatic
    public static final String priceWithDecimal(double price) {
        DecimalFormat decimalFormat;
        try {
            AmountFormatUtils amountFormatUtils = INSTANCE;
            if (amountFormatUtils.rangeExclusive(0.0d).contains(Double.valueOf(price))) {
                decimalFormat = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.US));
            } else {
                decimalFormat = amountFormatUtils.isWholeNumber(price) ? new DecimalFormat("##,##,##,##,###", new DecimalFormatSymbols(Locale.US)) : new DecimalFormat("##,##,##,##,###.00", new DecimalFormatSymbols(Locale.US));
            }
            String str = decimalFormat.format(price);
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception unused) {
            return String.valueOf(price);
        }
    }
}
