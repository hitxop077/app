package com.paytmbank.bankmt;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class KPH7ZX6 {
    public static final KPH7ZX6 eszJ2B0a = new KPH7ZX6();
    public static int[] aXYSYCVY = {Color.parseColor("#62ccb3"), Color.parseColor("#6c7cff"), Color.parseColor("#ffa400"), Color.parseColor("#b069ec"), Color.parseColor("#40cdd8"), Color.parseColor("#c46277"), Color.parseColor("#f2c110"), Color.parseColor("#f36bb4"), Color.parseColor("#3ab6f4"), Color.parseColor("#a6b7be")};

    public static final void osx7Pl0E(Activity activity, View view) {
        try {
            Object systemService = activity.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(view, 1);
            activity.getWindow().setSoftInputMode(20);
        } catch (Exception unused) {
        }
    }

    public final String aXYSYCVY(String input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        String strReplace$default = StringsKt.replace$default(input, ku.XbU7b.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        int length = strReplace$default.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = strReplace$default.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        if (string.length() == 12 && StringsKt.startsWith$default(string, "91", false, 2, (Object) null)) {
            string = string.substring(2);
            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        } else if (string.length() == 11 && StringsKt.startsWith$default(string, "0", false, 2, (Object) null)) {
            string = string.substring(1);
            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        }
        if (string.length() == 10 && CollectionsKt.listOf((Object[]) new Character[]{'6', '7', '8', '9'}).contains(Character.valueOf(string.charAt(0)))) {
            return string;
        }
        return null;
    }

    public final boolean bsO5Vo(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            return !TextUtils.isEmpty(amount) && 1.0d == Double.parseDouble(amount);
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final boolean c1pvtY(String mAmountDeeplink) {
        Intrinsics.checkNotNullParameter(mAmountDeeplink, "mAmountDeeplink");
        if (TextUtils.isEmpty(mAmountDeeplink)) {
            return false;
        }
        try {
            return Double.parseDouble(mAmountDeeplink) > 0.0d;
        } catch (NumberFormatException unused) {
        }
    }

    public final void dUI84(final View editText, final Activity activity) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        if (editText.isEnabled()) {
            editText.requestFocus();
            if (activity != null) {
                editText.postDelayed(new Runnable() { // from class: com.paytmbank.bankmt.LV4CzgpJ
                    @Override // java.lang.Runnable
                    public final void run() {
                        KPH7ZX6.osx7Pl0E(activity, editText);
                    }
                }, 300L);
            }
        }
    }

    public final String eLbhX59K(String[] nameArray, String start, String end, int i10, int i11) {
        Intrinsics.checkNotNullParameter(nameArray, "nameArray");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        int length = nameArray.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (Character.isLetter(nameArray[i12].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i11 != i12 && start.length() == 0)) {
                start = String.valueOf(nameArray[i12].charAt(0));
                i10 = i12;
            }
            int i13 = (length - i12) - 1;
            if (Character.isLetter(nameArray[i13].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i10 != i13 && end.length() == 0)) {
                end = String.valueOf(nameArray[i13].charAt(0));
                i11 = i13;
            }
            if (start.length() != 0 && end.length() != 0) {
                return start + end;
            }
        }
        if (start.length() == 0) {
            return end.length() == 0 ? "" : end;
        }
        return start;
    }

    public final String eszJ2B0a(int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("#%s", Arrays.copyOf(new Object[]{Integer.toHexString(i10)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            return null;
        }
    }

    public final void ivfTYNl(int i10, Fragment fragment, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragmentManager == null || fragment.isAdded()) {
            return;
        }
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        int i11 = O0DWnU.bank_mt_money_transfer_fade_in;
        int i12 = O0DWnU.bank_mt_money_transfer_fade_out;
        uvR31TdRtsRj.c1pvtY(i11, i12, i11, i12).aXYSYCVY(i10, fragment).zPJpxWz();
    }

    public final String jAM6dcNA(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strReplace = new Regex("[₹, ]").replace(str, "");
        int length = strReplace.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) strReplace.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String strReplace2 = new Regex("^\\s+").replace(strReplace.subSequence(i10, length + 1).toString(), "");
        try {
            if (!TextUtils.isEmpty(strReplace2)) {
                if (StringsKt.contains$default((CharSequence) strReplace2, (CharSequence) ".", false, 2, (Object) null) && !Intrinsics.areEqual(strReplace2, CJRNetworkConstants.LOCATION_DEFAULT_VALUE) && Math.floor(Double.parseDouble(strReplace2)) != Double.parseDouble(strReplace2)) {
                    return eszJ2B0a.yxejkub(strReplace2);
                }
                return eszJ2B0a.mTWLV(strReplace2);
            }
        } catch (NumberFormatException unused) {
        }
        return "";
    }

    public final String mTWLV(String str) {
        String str2 = new DecimalFormat("##,##,##,##,###", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final double n84TFkA9(String str) {
        int i10;
        if (str == null || StringsKt.isBlank(str)) {
            return 0.0d;
        }
        String string = StringsKt.trim((CharSequence) str).toString();
        String string2 = null;
        String strOsx7Pl0E = string != null ? F2eIDhA8.eszJ2B0a.osx7Pl0E(string) : null;
        if (strOsx7Pl0E != null && eszJ2B0a.sMxPLer(strOsx7Pl0E)) {
            return Double.parseDouble(strOsx7Pl0E);
        }
        if (strOsx7Pl0E != null) {
            try {
                int length = strOsx7Pl0E.length();
                int i11 = 0;
                while (true) {
                    i10 = -1;
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    }
                    if (Character.isDigit(strOsx7Pl0E.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
                int length2 = strOsx7Pl0E.length() - 1;
                if (length2 >= 0) {
                    while (true) {
                        int i12 = length2 - 1;
                        if (Character.isDigit(strOsx7Pl0E.charAt(length2))) {
                            i10 = length2;
                            break;
                        }
                        if (i12 < 0) {
                            break;
                        }
                        length2 = i12;
                    }
                }
                String strSubstring = strOsx7Pl0E.substring(i11, i10 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (strSubstring != null) {
                    StringBuilder sb2 = new StringBuilder();
                    int length3 = strSubstring.length();
                    for (int i13 = 0; i13 < length3; i13++) {
                        char cCharAt = strSubstring.charAt(i13);
                        if (Character.isDigit(cCharAt) || cCharAt == '.') {
                            sb2.append(cCharAt);
                        }
                    }
                    string2 = sb2.toString();
                }
            } catch (Exception unused) {
                return 0.0d;
            }
        }
        if (string2 == null || StringsKt.isBlank(string2) || !eszJ2B0a.sMxPLer(string2)) {
            return 0.0d;
        }
        return Double.parseDouble(string2);
    }

    public final void oZ7qYn(TextView payTV, String amount) {
        Intrinsics.checkNotNullParameter(payTV, "payTV");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Context context = payTV.getContext();
        if (TextUtils.isEmpty(amount) || !c1pvtY(rJCQt16(amount))) {
            payTV.setText("Proceed Securely");
            payTV.setCompoundDrawablesWithIntrinsicBounds(YcaGN.bank_mt_ic_security_shield_cta, 0, 0, 0);
        } else {
            payTV.setText(context.getString(Kuh1mAB7.bank_mt_pay_securely, jAM6dcNA(amount)));
            payTV.setCompoundDrawablesWithIntrinsicBounds(YcaGN.bank_mt_ic_security_shield_filled, 0, 0, 0);
        }
    }

    public final String oyaOvpOs(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 < str.length() - 1) {
                char cCharAt = str.charAt(i10);
                char cCharAt2 = str.charAt(i10 + 1);
                if (cCharAt != '%' || ((cCharAt2 < 'A' || cCharAt2 > 'Z') && (cCharAt2 < 'a' || cCharAt2 > 'z'))) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append(" ");
                }
            } else {
                sb2.append(str.charAt(i10));
            }
        }
        return sb2.toString();
    }

    public final boolean q1ORKN(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String string = str.subSequence(i10, length + 1).toString();
        String strReplace$default = string != null ? StringsKt.replace$default(string, " ", "", false, 4, (Object) null) : null;
        int length2 = str2.length() - 1;
        int i11 = 0;
        boolean z12 = false;
        while (i11 <= length2) {
            boolean z13 = Intrinsics.compare((int) str2.charAt(!z12 ? i11 : length2), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length2--;
            } else if (z13) {
                i11++;
            } else {
                z12 = true;
            }
        }
        String string2 = str2.subSequence(i11, length2 + 1).toString();
        return StringsKt.equals(strReplace$default, string2 != null ? StringsKt.replace$default(string2, " ", "", false, 4, (Object) null) : null, true);
    }

    public final boolean qLLw0g(String amount, double d10, double d11) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            if (TextUtils.isEmpty(amount)) {
                return false;
            }
            double d12 = Double.parseDouble(amount);
            if (d11 <= 0.0d) {
                return true;
            }
            return d12 >= d10 && d12 <= d11;
        } catch (NumberFormatException e10) {
            BankPpsExtensions.INSTANCE.printStackTraceIfDebug(e10);
            return false;
        }
    }

    public final String rJCQt16(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        String strReplace = new Regex("[₹, ]").replace(str, "");
        int length = strReplace.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) strReplace.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex("^\\s+").replace(strReplace.subSequence(i10, length + 1).toString(), "");
    }

    public final void rjljd6i(String str, ImageView imageView, String str2, String str3, B7.RFQ3AA8 imageLoadingListener) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(imageLoadingListener, "imageLoadingListener");
        if (TextUtils.isEmpty(str)) {
            imageLoadingListener.onError(new Exception());
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).bJd1xA(str2, str3), str, null, 2, null).oZ7qYn().gbFHS2(imageView, imageLoadingListener);
    }

    /* JADX WARN: Code duplicated, block: B:143:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7 A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7 A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:60:0x010e A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0114  */
    /* JADX WARN: Code duplicated, block: B:65:0x011f A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:70:0x014b A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0151 A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0166  */
    /* JADX WARN: Code duplicated, block: B:78:0x0168  */
    /* JADX WARN: Code duplicated, block: B:81:0x0173  */
    /* JADX WARN: Code duplicated, block: B:82:0x0175  */
    /* JADX WARN: Code duplicated, block: B:89:0x0182 A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00c7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x00ec, please report this as an issue */
    public final String rtsRj(String str) {
        List listEmptyList;
        String str2;
        int i10;
        String str3;
        String str4;
        int i11;
        int i12;
        String str5;
        int i13;
        String str6;
        String strELbhX59K;
        int length;
        int i14;
        boolean z10;
        int i15;
        boolean z11;
        String strValueOf = "";
        if (str == null || str.length() == 0) {
            return "";
        }
        int length2 = str.length() - 1;
        int i16 = 0;
        boolean z12 = false;
        while (i16 <= length2) {
            boolean z13 = Intrinsics.compare((int) str.charAt(!z12 ? i16 : length2), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length2--;
            } else if (z13) {
                i16++;
            } else {
                z12 = true;
            }
        }
        String string = str.subSequence(i16, length2 + 1).toString();
        List<String> listSplit = new Regex("\\s+").split(string, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        int length3 = strArr.length;
        if (length3 == 1) {
            try {
                if (strArr[0].length() != 0) {
                    strValueOf = String.valueOf(strArr[0].charAt(0));
                } else if (length3 >= 2) {
                    str2 = strArr[0];
                    i10 = length3 - 1;
                    str3 = strArr[i10];
                    if (str2.length() != 0 && str3.length() != 0) {
                        if (Character.isLetter(str2.charAt(0))) {
                            str4 = "" + str2.charAt(0);
                            i12 = 0;
                            i11 = -1;
                        } else {
                            str4 = "";
                            i11 = -1;
                            i12 = -1;
                        }
                        str5 = str4;
                        if (Character.isLetter(str3.charAt(0))) {
                            strValueOf = str4 + str3.charAt(0);
                            str6 = strValueOf;
                            i13 = i10;
                        } else {
                            i13 = i11;
                            str6 = "";
                            strValueOf = str4;
                        }
                        if (str5.length() != 0) {
                            if (str6.length() == 0) {
                            }
                        }
                        strELbhX59K = eLbhX59K(strArr, str5, str6, i12, i13);
                        if (strELbhX59K.length() == 0) {
                            strValueOf = strELbhX59K;
                        } else if (!Character.isDigit(str2.charAt(0)) && Character.isDigit(str3.charAt(0))) {
                            char cCharAt = str2.charAt(0);
                            char cCharAt2 = str3.charAt(0);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(cCharAt);
                            sb2.append(cCharAt2);
                            strValueOf = sb2.toString();
                        } else if (strValueOf.length() == 0) {
                            strValueOf = String.valueOf(str2.charAt(0));
                        }
                        length = strValueOf.length() - 1;
                        i14 = 0;
                        z10 = false;
                        while (i14 <= length) {
                            if (z10) {
                                i15 = length;
                            } else {
                                i15 = i14;
                            }
                            if (Intrinsics.compare((int) strValueOf.charAt(i15), 32) <= 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z10) {
                                if (!z11) {
                                    break;
                                }
                                length--;
                            } else if (z11) {
                                i14++;
                            } else {
                                z10 = true;
                            }
                        }
                        String string2 = strValueOf.subSequence(i14, length + 1).toString();
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        String upperCase = string2.toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        return upperCase;
                    }
                }
            } catch (Exception unused) {
                String strValueOf2 = String.valueOf(string.charAt(0));
                int length4 = strValueOf2.length() - 1;
                int i17 = 0;
                boolean z14 = false;
                while (i17 <= length4) {
                    boolean z15 = Intrinsics.compare((int) strValueOf2.charAt(!z14 ? i17 : length4), 32) <= 0;
                    if (z14) {
                        if (!z15) {
                            break;
                        }
                        length4--;
                    } else if (z15) {
                        i17++;
                    } else {
                        z14 = true;
                    }
                }
                String string3 = strValueOf2.subSequence(i17, length4 + 1).toString();
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String upperCase2 = string3.toUpperCase(locale2);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                return upperCase2;
            }
        } else if (length3 >= 2) {
            str2 = strArr[0];
            i10 = length3 - 1;
            str3 = strArr[i10];
            if (str2.length() != 0) {
                if (Character.isLetter(str2.charAt(0))) {
                    str4 = "" + str2.charAt(0);
                    i12 = 0;
                    i11 = -1;
                } else {
                    str4 = "";
                    i11 = -1;
                    i12 = -1;
                }
                str5 = str4;
                if (Character.isLetter(str3.charAt(0))) {
                    strValueOf = str4 + str3.charAt(0);
                    str6 = strValueOf;
                    i13 = i10;
                } else {
                    i13 = i11;
                    str6 = "";
                    strValueOf = str4;
                }
                if (str5.length() != 0) {
                    if (str6.length() == 0) {
                    }
                }
                strELbhX59K = eLbhX59K(strArr, str5, str6, i12, i13);
                if (strELbhX59K.length() == 0) {
                    strValueOf = strELbhX59K;
                } else if (!Character.isDigit(str2.charAt(0))) {
                    if (strValueOf.length() == 0) {
                        strValueOf = String.valueOf(str2.charAt(0));
                    }
                } else if (strValueOf.length() == 0) {
                    strValueOf = String.valueOf(str2.charAt(0));
                }
                length = strValueOf.length() - 1;
                i14 = 0;
                z10 = false;
                while (i14 <= length) {
                    if (z10) {
                        i15 = i14;
                    } else {
                        i15 = length;
                    }
                    if (Intrinsics.compare((int) strValueOf.charAt(i15), 32) <= 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        if (z11) {
                            z10 = true;
                        } else {
                            i14++;
                        }
                    } else {
                        if (!z11) {
                            break;
                            break;
                        }
                        length--;
                    }
                }
                String string4 = strValueOf.subSequence(i14, length + 1).toString();
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                String upperCase3 = string4.toUpperCase(locale3);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                return upperCase3;
            }
        }
        int length5 = strValueOf.length() - 1;
        int i18 = 0;
        boolean z16 = false;
        while (i18 <= length5) {
            boolean z17 = Intrinsics.compare((int) strValueOf.charAt(!z16 ? i18 : length5), 32) <= 0;
            if (z16) {
                if (!z17) {
                    break;
                }
                length5--;
            } else if (z17) {
                i18++;
            } else {
                z16 = true;
            }
        }
        String string5 = strValueOf.subSequence(i18, length5 + 1).toString();
        Locale locale4 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
        String upperCase4 = string5.toUpperCase(locale4);
        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
        return upperCase4;
    }

    public final boolean sMxPLer(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            return Double.compare(Double.parseDouble(amount), 0.0d) > 0;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final boolean uTIfLNK0(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
        if (!TextUtils.isEmpty(deepLinkData.getMDeepLinkUrl())) {
            Uri uriBuild = Uri.parse(mDeepLinkUrl).buildUpon().build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            if (!TextUtils.isEmpty(uriBuild.getQueryParameter("pyPh"))) {
                return true;
            }
        }
        return false;
    }

    public final int[] uYRSwDm() {
        return aXYSYCVY;
    }

    public final String yxejkub(String str) {
        if (Intrinsics.areEqual(str, ".")) {
            return ".";
        }
        String str2 = new DecimalFormat("##,##,##,##,###." + NUIvmoc.osx7Pl0E(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final void zDWsfFRp(int i10, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            window.addFlags(Integer.MIN_VALUE);
            decorView.setSystemUiVisibility(8192);
            window.setStatusBarColor(i10);
        }
    }

    public final boolean zPJpxWz(String str, double d10) {
        Double doubleOrNull = str != null ? StringsKt.toDoubleOrNull(str) : null;
        return doubleOrNull == null || doubleOrNull.doubleValue() < d10;
    }
}
