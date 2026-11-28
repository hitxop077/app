package Je;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Base64;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.CJRNetworkConstants;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.one97.paytm.moneytransfer.NUIvmoc;
import net.one97.paytm.moneytransfer.SFMiYa;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.eas.model.EasSurfaceErrors;
import net.one97.paytm.moneytransfer.eas.model.ErrorOnEasGTM;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.scanner.utils.ScanPayDeeplinkConstants;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class GU39Hcg {
    public static int[] aXYSYCVY = {Color.parseColor("#62ccb3"), Color.parseColor("#6c7cff"), Color.parseColor("#ffa400"), Color.parseColor("#b069ec"), Color.parseColor("#40cdd8"), Color.parseColor("#c46277"), Color.parseColor("#f2c110"), Color.parseColor("#f36bb4"), Color.parseColor("#3ab6f4"), Color.parseColor("#a6b7be")};
    public static int eszJ2B0a = 2;

    public static boolean aXYSYCVY(Boolean bool, String str, Double d10) {
        return bool != null && d10 != null && bool.booleanValue() && d10.doubleValue() > LNd998w.eszJ2B0a(str);
    }

    public static boolean bsO5Vo(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("paytmmp://") || str.startsWith("http") || str.startsWith("www");
    }

    public static boolean c1pvtY(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (bsO5Vo(str)) {
            return true;
        }
        if (z10 && Ae.AAnYcst.eLbhX59K.contains(str)) {
            return false;
        }
        return Ae.AAnYcst.aXYSYCVY.contains(str);
    }

    public static String dUI84(String str) {
        return new DecimalFormat("##,##,##,##,###", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
    }

    public static Boolean eImdmIyv(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? Boolean.FALSE : Boolean.valueOf(str.trim().replace(" ", "").equalsIgnoreCase(str2.trim().replace(" ", "")));
    }

    public static void eLbhX59K(Context context) {
        C6.AAnYcst aAnYcstAXYSYCVY = XbU7b.aXYSYCVY(context.getApplicationContext());
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_common_token", true);
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_token_creation_time", true);
    }

    public static void eTQUrp(int i10, Fragment fragment, String str, FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        int i11 = SFMiYa.money_transfer_fade_in;
        int i12 = SFMiYa.money_transfer_fade_out;
        uvR31TdRtsRj.c1pvtY(i11, i12, i11, i12).aXYSYCVY(i10, fragment).oZ7qYn(str).zPJpxWz();
    }

    public static String fk0tr(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (String str2 : str.split(" ")) {
            if (!str2.isEmpty()) {
                sb2.append(Character.toUpperCase(str2.charAt(0)));
                sb2.append(str2.substring(1).toLowerCase());
            }
            if (sb2.length() != str.length()) {
                sb2.append(" ");
            }
        }
        return sb2.toString();
    }

    public static void gA0EO(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        Qq2TyU2J.aXYSYCVY(activity, "mt_p2p_new_v99", "mpin_no_internet_popup_shown", "", "", "", "/mt_p2p_enter_amt_screen", "TPAP_UPI");
        Lc.N1vNRFSd.dUI84(activity, activity.getString(XR9Xco.mt_no_network_title), activity.getString(XR9Xco.mt_no_network_desc));
        new Lc.N1vNRFSd();
        Lc.N1vNRFSd.osx7Pl0E(new Lc.N1vNRFSd.AAnYcst() { // from class: Je.W7Cnq5
            @Override // Lc.N1vNRFSd.AAnYcst
            public final void onOkClick() {
                Qq2TyU2J.aXYSYCVY(activity, "mt_p2p_new_v99", "mpin_no_internet_popup_cta_clicked", "", "", "", "/mt_p2p_enter_amt_screen", "TPAP_UPI");
            }
        });
    }

    public static Boolean ivfTYNl(String str, String str2) {
        if (str == null || str2 == null) {
            return Boolean.FALSE;
        }
        try {
            ErrorOnEasGTM errorOnEasGTM = (ErrorOnEasGTM) new Gson().fromJson(str, ErrorOnEasGTM.class);
            if (errorOnEasGTM != null && errorOnEasGTM.getEasSurfaceErrors() != null) {
                Iterator<EasSurfaceErrors> it2 = errorOnEasGTM.getEasSurfaceErrors().iterator();
                while (it2.hasNext()) {
                    if (Objects.equals(it2.next().getErrorCode(), str2)) {
                        return Boolean.TRUE;
                    }
                }
            }
            return Boolean.FALSE;
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return Boolean.FALSE;
        }
    }

    public static Xe.RFQ3AA8 jAM6dcNA(Activity activity, Xe.AAnYcst aAnYcst, String str, String str2, String str3, HashMap map, Xe.N1vNRFSd n1vNRFSd) {
        String stringfromGTM = SvaBAkIt.dUI84().getStringfromGTM(ScanPayGtmKeys.KEY_WALLET_CLIENT_ID);
        String stringfromGTM2 = SvaBAkIt.dUI84().getStringfromGTM(ScanPayGtmKeys.KEY_WALLET_SECRET_KEY);
        String strMdZSo = p497q7.Lx1jI.mdZSo(activity.getApplicationContext());
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        String strMTWLV = mTWLV(stringfromGTM, stringfromGTM2, strMdZSo);
        int i10 = XR9Xco.two_fa_wallet_title_p2p;
        Xe.N1vNRFSd n1vNRFSd2 = Xe.N1vNRFSd.P2M;
        int i11 = n1vNRFSd == n1vNRFSd2 ? XR9Xco.two_fa_wallet_description_p2m : XR9Xco.two_fa_wallet_description_p2p;
        String str4 = n1vNRFSd == n1vNRFSd2 ? ScanPayDeeplinkConstants.FT_CASHIER_SHEET : "/mt_p2p_enter_amt_screen";
        String str5 = n1vNRFSd == n1vNRFSd2 ? "wallet_p2m" : "wallet_p2p";
        return new Xe.RFQ3AA8(SDKConstants.WALLET_SCOPE_BANK_AUTH, stringfromGTM, strZDWsfFRp, strMTWLV, str5, 1701, aAnYcst, true, new Xe.LNd998w(activity.getString(i10, str2, str), activity.getString(i11), true, true), new Xe.MY3jR(str5, str4, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.name()), str3, map);
    }

    public static void jdF33N(ImageView imageView, String str, Context context, String str2) {
        if (!TextUtils.isEmpty(str) && str.contains("ICIC")) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, NUIvmoc.icici_bank_logo));
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("UPI")) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, NUIvmoc.ic_bhim));
            return;
        }
        if (URLUtil.isValidUrl(str)) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(imageView.getContext()).bJd1xA("TPAP_MONEYTRANSFER", str2).pIeOLUO0(str);
            int i10 = NUIvmoc.ic_mt_default_bank;
            c1237MY3jRPIeOLUO0.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oFBLnx7(imageView);
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO1 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(imageView.getContext()).bJd1xA("TPAP_MONEYTRANSFER", str2).pIeOLUO0(Gyx10a.uYRSwDm(context.getApplicationContext(), str));
            int i11 = NUIvmoc.ic_mt_default_bank;
            c1237MY3jRPIeOLUO1.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)).oFBLnx7(imageView);
        }
    }

    public static void mK94T(int i10, Fragment fragment, FragmentManager fragmentManager) {
        if (fragmentManager == null || fragment.isAdded()) {
            return;
        }
        UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        int i11 = SFMiYa.money_transfer_fade_in;
        int i12 = SFMiYa.money_transfer_fade_out;
        uvR31TdRtsRj.c1pvtY(i11, i12, i11, i12).aXYSYCVY(i10, fragment).zPJpxWz();
    }

    public static String mTWLV(String str, String str2, String str3) {
        String strRJCQt16;
        HashMap map = new HashMap();
        map.put("typ", "JWT");
        map.put("alg", "HS256");
        HashMap map2 = new HashMap();
        map2.put(p497q7.SFMiYa.CUSTOMER_ID_KEY, str3);
        map2.put("client-id", str);
        map2.put("iss", "bos");
        try {
            strRJCQt16 = rJCQt16(map, map2, "", str2);
        } catch (Exception e10) {
            e10.getMessage();
            strRJCQt16 = null;
        }
        return strRJCQt16 != null ? strRJCQt16 : "";
    }

    public static boolean n84TFkA9(int i10) {
        return i10 == 401 || i10 == 403 || i10 == 410;
    }

    public static void nyeBEo(Context context) {
        Ce.LNd998w.eszJ2B0a(context).qLLw0g();
        N1vNRFSd.eszJ2B0a.eszJ2B0a(context);
        Vj.MY3jR.rjljd6i(context, Vj.MY3jR.aXYSYCVY(context, null)).dUI84();
    }

    public static Calendar oZ7qYn(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Calcutta"));
            simpleDateFormat.parse(str);
            return simpleDateFormat.getCalendar();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }

    public static String osx7Pl0E(String str) {
        if (str.equals(".")) {
            return ".";
        }
        return new DecimalFormat("##,##,##,##,###." + q1ORKN(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
    }

    public static void oyaOvpOs(Activity activity) {
        InputMethodManager inputMethodManager;
        if (activity == null || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null || activity.getCurrentFocus() == null || activity.getCurrentFocus().getWindowToken() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 2);
    }

    public static String q1ORKN(String str) {
        int length = (str.length() - 1) - str.indexOf(".");
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < length && i10 < eszJ2B0a; i10++) {
            sb2.append("0");
        }
        return sb2.toString();
    }

    public static String qLLw0g() {
        return "pcVersion=7.3";
    }

    public static String rJCQt16(Map map, Map map2, String str, String str2) {
        String json;
        Gson gson = new Gson();
        String json2 = map != null ? gson.toJson(map) : "";
        if (map2 != null) {
            if (!TextUtils.isEmpty(str)) {
                map2.put("iss", str);
            }
            json = gson.toJson(map2);
        } else {
            json = "";
        }
        String strReplaceAll = (Base64.encodeToString(json2.getBytes(), 1) + "." + Base64.encodeToString(json.getBytes(), 1)).replaceAll("\n", "").replaceAll("\r", "");
        return (strReplaceAll + "." + Base64.encodeToString(rtsRj(strReplaceAll, str2), 9)).replaceAll("\n", "").replaceAll("\r", "");
    }

    public static int[] rjljd6i() {
        return aXYSYCVY;
    }

    public static byte[] rtsRj(String str, String str2) throws SignatureException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKeySpec);
            return mac.doFinal(str.getBytes(StandardCharsets.US_ASCII));
        } catch (InvalidKeyException unused) {
            throw new SignatureException("error building signature, invalid key HmacSHA256");
        } catch (NoSuchAlgorithmException unused2) {
            throw new SignatureException("error building signature, no such algorithm in device HmacSHA256");
        }
    }

    public static boolean sMxPLer(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return Double.parseDouble(str) > 0.0d;
        } catch (NumberFormatException unused) {
        }
    }

    public static String uTIfLNK0(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strReplaceAll = str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
        try {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                return (!strReplaceAll.contains(".") || strReplaceAll.equals(CJRNetworkConstants.LOCATION_DEFAULT_VALUE) || Math.floor(Double.parseDouble(strReplaceAll)) == Double.parseDouble(strReplaceAll)) ? dUI84(strReplaceAll) : osx7Pl0E(strReplaceAll);
            }
        } catch (NumberFormatException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return "";
    }

    public static String uYRSwDm(String str) {
        eszJ2B0a = 4;
        String strDUI84 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strReplaceAll = str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
        try {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                strDUI84 = (!strReplaceAll.contains(".") || strReplaceAll.equals(CJRNetworkConstants.LOCATION_DEFAULT_VALUE) || Math.floor(Double.parseDouble(strReplaceAll)) == Double.parseDouble(strReplaceAll)) ? dUI84(strReplaceAll) : osx7Pl0E(strReplaceAll);
            }
        } catch (NumberFormatException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        eszJ2B0a = 2;
        return strDUI84;
    }

    public static String wtGiK9b(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (str.charAt(str.length() - 1) == '.') {
            return str;
        }
        return str + ".";
    }

    public static String yxejkub(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strReplaceAll = str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
        try {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                return (!strReplaceAll.contains(".") || strReplaceAll.equals(CJRNetworkConstants.LOCATION_DEFAULT_VALUE)) ? dUI84(strReplaceAll) : osx7Pl0E(strReplaceAll);
            }
        } catch (NumberFormatException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return "";
    }

    public static void zDWsfFRp(Activity activity, String str, String str2) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            ((ClipboardManager) activity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str, str2));
        } catch (Exception e10) {
            ZKBAd.ivfTYNl(e10);
        }
    }

    public static String zPJpxWz(int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return String.format("#%s", Integer.toHexString(i10));
        } catch (Exception e10) {
            O0DWnU.aXYSYCVY("Color format exception", e10.getLocalizedMessage());
            return null;
        }
    }
}
