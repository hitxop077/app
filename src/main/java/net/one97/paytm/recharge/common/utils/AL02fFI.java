package net.one97.paytm.recharge.common.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRBillDetails;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrder;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;
import net.one97.paytm.recharge.model.rechargeutility.CJRBrowsePlanProductList;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p497q7.IJQvNt;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AL02fFI {
    public static long aXYSYCVY = 156705;
    public static long dUI84 = 64739;
    public static long eLbhX59K = 101975;
    public static String eszJ2B0a = "net.one97.paytm.recharge.common.utils.AL02fFI";
    public static long ivfTYNl = 78640;
    public static long oZ7qYn = 37217;
    public static long osx7Pl0E = 68869;
    public static HashMap rjljd6i = null;
    public static long zDWsfFRp = 26;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ClickableSpan {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Activity njNibPNp;
        public final /* synthetic */ URLSpan vo5p9AUA;

        public AAnYcst(Activity activity, URLSpan uRLSpan, String str) {
            this.njNibPNp = activity;
            this.vo5p9AUA = uRLSpan;
            this.gmzPK = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Activity activity = this.njNibPNp;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            Intent intent = new Intent(this.njNibPNp, (Class<?>) Ql.MY3jR.eszJ2B0a.osx7Pl0E());
            intent.putExtra("url", this.vo5p9AUA.getURL());
            intent.putExtra("title", this.gmzPK);
            intent.putExtra("From", p497q7.SFMiYa.URL_TYPE_ELECTRICITY);
            this.njNibPNp.startActivity(intent);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        POSTPAID,
        PREPAID
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnClickListener {
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ Nl.MY3jR vo5p9AUA;

        public MY3jR(Context context, Ml.W7Cnq5 w7Cnq5, Nl.MY3jR mY3jR) {
            this.njNibPNp = context;
            this.vo5p9AUA = mY3jR;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            if (p497q7.Lx1jI.eGN7m5(this.njNibPNp)) {
                Nl.LNd998w.aXYSYCVY(this.vo5p9AUA);
            } else {
                AL02fFI.ydGaB1bU(this.vo5p9AUA, this.njNibPNp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        ORDER_SUMMARY,
        COUPONS,
        RECHARGE_PAYMENT
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[LNd998w.POSTPAID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[LNd998w.PREPAID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[N1vNRFSd.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[N1vNRFSd.ORDER_SUMMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[N1vNRFSd.RECHARGE_PAYMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void aNB31q(Nl.MY3jR mY3jR, Context context, DialogInterface.OnCancelListener onCancelListener, Ml.W7Cnq5 w7Cnq5) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(context.getResources().getString(net.one97.paytm.recharge.Gyx10a.no_connection));
        builder.setMessage(context.getResources().getString(net.one97.paytm.recharge.Gyx10a.no_internet));
        builder.setPositiveButton(context.getResources().getString(net.one97.paytm.recharge.Gyx10a.network_retry_yes), new MY3jR(context, w7Cnq5, mY3jR));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        builder.show();
    }

    public static String aXYSYCVY(String str) {
        StringBuilder sb2 = new StringBuilder();
        Uri uri = Uri.parse(str);
        sb2.append(str);
        if (uri != null) {
            try {
                if (uri.getQueryParameter("platform_info") == null) {
                    if (uri.getQuery() != null) {
                        sb2.append("&");
                    } else {
                        sb2.append("?");
                    }
                    sb2.append("platform_info=v1");
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return sb2.toString();
    }

    public static String bsO5Vo(String str) {
        Date dateRJCQt16 = p497q7.Lx1jI.rJCQt16(str, "yyyy-MM-dd", null);
        int iKOOHmYh = p497q7.Lx1jI.kOOHmYh(dateRJCQt16);
        return IJQvNt.eszJ2B0a(String.valueOf(iKOOHmYh), p497q7.Lx1jI.oqgjooY(iKOOHmYh), " ", p497q7.Lx1jI.ixFdeR(dateRJCQt16, 2));
    }

    public static String c1pvtY(String str, boolean z10) {
        return p481pm.AAnYcst.eszJ2B0a.mTWLV(str, z10, -1, true);
    }

    public static void ceTXybVl(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = context.getString(net.one97.paytm.recharge.Gyx10a.imps_api_error_msg);
        }
        String str3 = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        ZQB7k.eszJ2B0a.z3luKc(context, p451om.N1vNRFSd.UNDEFINED, p451om.MY3jR.OS_INSTANT_REFUND, str2, str3);
    }

    public static void d3penA(CJRFrequentOrder cJRFrequentOrder, Context context) {
        String strEszJ2B0a = QLaNltKD.eszJ2B0a(cJRFrequentOrder.getFrequentOrderProduct().getCategory_id(), cJRFrequentOrder.getProductID(), cJRFrequentOrder.getRechargeNumber(), cJRFrequentOrder.getRechargeNumber2());
        if (TextUtils.isEmpty(strEszJ2B0a)) {
            return;
        }
        CJRRechargeUtilities.INSTANCE.checkDeepLinking(context, strEszJ2B0a);
    }

    public static String eImdmIyv(Context context, String str, String str2, String str3, CJRCartProduct cJRCartProduct, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("recharge_number", str);
                jSONObject3.put("product_id", str2);
                jSONObject3.put("amount", str3);
                jSONObject2.put("custId", p497q7.Lx1jI.mdZSo(context));
                jSONObject2.put("rechargeInfo", jSONObject3);
                jSONObject2.put("productInfo", jSONObject);
                return jSONObject2.toString();
            } catch (Exception e10) {
                z3luKc(e10.getMessage());
                return jSONObject2.toString();
            }
        } catch (Throwable th2) {
            jSONObject2.toString();
            throw th2;
        }
    }

    public static HashMap eLbhX59K(Intent intent, String str) {
        if (intent != null) {
            intent.putExtra(p497q7.SFMiYa.REDIRECT_TO_SCREEN, str);
            intent.putExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_RECHARGE, true);
            return null;
        }
        HashMap map = new HashMap();
        map.put(p497q7.SFMiYa.REDIRECT_TO_SCREEN, str);
        map.put(p497q7.SFMiYa.INTENT_EXTRA_IS_RECHARGE, Boolean.TRUE);
        return map;
    }

    public static Class eTQUrp(Context context, N1vNRFSd n1vNRFSd, CJRRechargeCart cJRRechargeCart) {
        long jLongValue;
        String categoryIdForGTM = "";
        try {
            CJRCartProduct cJRCartProduct = cJRRechargeCart.getCart().getCartItems().get(0);
            jLongValue = Long.valueOf(cJRCartProduct.getProductId()).longValue();
            try {
                Map<String, String> configurationList = cJRCartProduct.getConfigurationList();
                categoryIdForGTM = (configurationList == null || !configurationList.containsKey(Qq2TyU2J.aXYSYCVY)) ? cJRCartProduct.getCategoryIdForGTM() : configurationList.get(Qq2TyU2J.aXYSYCVY);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            jLongValue = 0;
        }
        if (!ivfTYNl(context, categoryIdForGTM) && !GTMLoader.eszJ2B0a.rE2D9ww(context).contains(Long.valueOf(jLongValue)) && !CJRMetroUtils.eszJ2B0a.mK94T(context, categoryIdForGTM, jLongValue)) {
            return null;
        }
        int i10 = RFQ3AA8.eszJ2B0a[n1vNRFSd.ordinal()];
        if (i10 == 1) {
            return AJRechargeOrderSummaryActivity.class;
        }
        if (i10 != 2) {
            return null;
        }
        return Ql.MY3jR.eszJ2B0a.ivfTYNl();
    }

    public static void egsKh(Activity activity, SpannableStringBuilder spannableStringBuilder, URLSpan uRLSpan) {
        try {
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            spannableStringBuilder.setSpan(new AAnYcst(activity, uRLSpan, spannableStringBuilder.toString().substring(spanStart, spanEnd)), spanStart, spanEnd, spannableStringBuilder.getSpanFlags(uRLSpan));
            spannableStringBuilder.removeSpan(uRLSpan);
        } catch (Exception unused) {
        }
    }

    public static String eszJ2B0a(String str, String str2) {
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        boolean zOyaOvpOs = ZQB7k.oyaOvpOs(cJRRechargeUtilities.getApplicationContext(), str);
        StringBuilder sb2 = new StringBuilder();
        Uri uri = Uri.parse(str2);
        sb2.append(str2);
        if (zOyaOvpOs && uri != null) {
            if (uri.getQuery() != null) {
                sb2.append("&");
            } else {
                sb2.append("?");
            }
            sb2.append("payment_info=1");
            sb2.append("&native_withdraw=1");
            if (GTMLoader.eszJ2B0a.oZuW0(cJRRechargeUtilities.getApplicationContext(), str)) {
                sb2.append("&fetch_balance=1");
            }
            sb2.append("&platform_info=v1");
        }
        return sb2.toString();
    }

    public static HashMap f4bPf(Context context) {
        HashMap map = rjljd6i;
        if (map == null || map.isEmpty()) {
            HashMap map2 = new HashMap();
            rjljd6i = map2;
            if (context != null) {
                map2.put("cod", new wodoxfe.N1vNRFSd("Cash On Delivery", context.getResources().getString(net.one97.paytm.recharge.Gyx10a.pay_mode_cod)));
                wodoxfe.N1vNRFSd n1vNRFSd = new wodoxfe.N1vNRFSd("Credit Card", context.getResources().getString(net.one97.paytm.recharge.Gyx10a.pay_mode_credit_card));
                rjljd6i.put("cc", n1vNRFSd);
                rjljd6i.put("credit_card", n1vNRFSd);
                wodoxfe.N1vNRFSd n1vNRFSd2 = new wodoxfe.N1vNRFSd("Debit Card", context.getResources().getString(net.one97.paytm.recharge.Gyx10a.pay_mode_debit_card));
                rjljd6i.put("dc", n1vNRFSd2);
                rjljd6i.put(Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_DEBIT_CARD, n1vNRFSd2);
                wodoxfe.N1vNRFSd n1vNRFSd3 = new wodoxfe.N1vNRFSd(SDKConstants.NET_BANKING, context.getResources().getString(net.one97.paytm.recharge.Gyx10a.pay_mode_net_banking));
                rjljd6i.put("nb", n1vNRFSd3);
                rjljd6i.put(SDKConstants.UPI_NET_BANKING, n1vNRFSd3);
                rjljd6i.put("escrow", new wodoxfe.N1vNRFSd("ESCROW", context.getResources().getString(net.one97.paytm.recharge.Gyx10a.pay_mode_esc)));
                rjljd6i.put(ScanNPayPaymentsConstants.EMI, new wodoxfe.N1vNRFSd("EMI", context.getResources().getString(net.one97.paytm.recharge.Gyx10a.pay_mode_emi)));
                rjljd6i.put("upi", new wodoxfe.N1vNRFSd("UPI", context.getResources().getString(net.one97.paytm.recharge.Gyx10a.pay_mode_upi)));
                wodoxfe.N1vNRFSd n1vNRFSd4 = new wodoxfe.N1vNRFSd("Paytm Wallet", context.getResources().getString(net.one97.paytm.recharge.Gyx10a.pay_mode_wallet));
                rjljd6i.put(p497q7.SFMiYa.PPIAbrr, n1vNRFSd4);
                rjljd6i.put("paytm cash", n1vNRFSd4);
                rjljd6i.put(SFConstants.UPI_LITE_BALANCE, n1vNRFSd4);
                rjljd6i.put("paytm_digital_credit", new wodoxfe.N1vNRFSd("Paytm Postpaid", context.getResources().getString(net.one97.paytm.recharge.Gyx10a.pay_mode_postpaid)));
            }
        }
        return rjljd6i;
    }

    public static void fIz14cTt(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    public static void fk0tr(Bundle bundle, boolean z10, Activity activity) {
        if (activity == null) {
            return;
        }
        new CJRHomePageItem().setUrl(CWlPQz9u.eLbhX59K(activity.getApplicationContext()).bsO5Vo("home_url", "", true));
        Intent intentELbhX59K = Ql.MY3jR.eszJ2B0a.eLbhX59K(activity);
        if (bundle != null) {
            intentELbhX59K.putExtra(p497q7.SFMiYa.EXTRA_INTENT_LOAD_BANNER_FROM_ORDERSUMMARY, bundle);
        }
        intentELbhX59K.addFlags(67108864);
        intentELbhX59K.addFlags(268435456);
        intentELbhX59K.setFlags(536870912);
        intentELbhX59K.putExtra(p497q7.SFMiYa.CLEAR_MOBILE_DATA, true);
        intentELbhX59K.putExtra("resultant fragment type", p497q7.SFMiYa.URL_TYPE_MAIN);
        activity.startActivity(intentELbhX59K);
        if (z10) {
            activity.finish();
        }
    }

    public static boolean gA0EO(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }

    public static CJRBillDetails hOK23P5(CJRBillDetails cJRBillDetails, Context context) {
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        if (!gTMLoader.zgyCN88q().booleanValue()) {
            return null;
        }
        if (context != null) {
            if (cJRBillDetails.getAmount().doubleValue() <= gTMLoader.yiLiUsMh()) {
                return null;
            }
        }
        if (!TextUtils.isEmpty(cJRBillDetails.getDueDate())) {
            int iRtsRj = rtsRj(cJRBillDetails.getDueDate());
            if (iRtsRj + 3 >= 0 || iRtsRj == -1000) {
                cJRBillDetails.setDaysDiff(iRtsRj);
                return cJRBillDetails;
            }
        }
        if (TextUtils.isEmpty(cJRBillDetails.getExpiry()) || TextUtils.isEmpty(cJRBillDetails.getPlan())) {
            return null;
        }
        cJRBillDetails.setDaysDiff(rtsRj(cJRBillDetails.getExpiry()));
        return cJRBillDetails;
    }

    public static boolean ivfTYNl(Context context, String str) {
        if (context == null) {
            return false;
        }
        for (String str2 : str.split("/")) {
            if (JQAVH.rjljd6i(context, str2)) {
                return true;
            }
        }
        return false;
    }

    public static int jAM6dcNA(String str, String str2) {
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return Color.parseColor(str2);
        }
    }

    public static boolean jdF33N(Context context) {
        try {
            int iRJCQt16 = CWlPQz9u.eLbhX59K(context.getApplicationContext()).rJCQt16("recharge.prefs.lang", -1, false);
            if (iRJCQt16 != -1) {
                return iRJCQt16 != p497q7.BgOcqi.aXYSYCVY();
            }
            m7KrVcu(context);
            return true;
        } catch (Exception unused) {
        }
    }

    public static void m7KrVcu(Context context) {
        try {
            CWlPQz9u.eLbhX59K(context.getApplicationContext()).eTQUrp("recharge.prefs.lang", p497q7.BgOcqi.aXYSYCVY(), false);
        } catch (Exception unused) {
        }
    }

    public static HashMap mK94T(Context context) {
        return f4bPf(context);
    }

    public static String mTWLV(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?");
        return (iIndexOf == -1 || str.lastIndexOf(47) >= iIndexOf) ? str.substring(str.lastIndexOf(47) + 1, str.length()) : str.substring(str.lastIndexOf(47) + 1, iIndexOf);
    }

    public static String myMyVU(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return str.indexOf(".") < 0 ? str : str.replaceAll("0*$", "").replaceAll("\\.$", "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static String n84TFkA9(Double d10) {
        return d10.doubleValue() <= ((double) Math.round(d10.doubleValue())) ? String.valueOf(Math.round(d10.doubleValue())) : String.valueOf(Math.round(d10.doubleValue() + 1.0d));
    }

    public static boolean nyeBEo(String str, Context context) {
        return dUI84(str, p497q7.Lx1jI.aNB31q(context));
    }

    public static float oZ7qYn(float f10) {
        return Math.round(f10 * (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0f));
    }

    public static boolean osx7Pl0E(String str, String str2) {
        String[] strArrSplit = str2.split("\\.");
        String[] strArrSplit2 = str.split("\\.");
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        for (int i10 = 0; i10 < iMax; i10++) {
            if (i10 == strArrSplit2.length) {
                return Integer.parseInt(strArrSplit[i10]) <= 0;
            }
            if (i10 == strArrSplit.length) {
                return true;
            }
            if (i10 >= 2) {
                int iPow = Integer.parseInt(strArrSplit2[i10]);
                int iPow2 = Integer.parseInt(strArrSplit[i10]);
                int i11 = 0;
                for (int i12 = iPow; i12 > 0; i12 /= 10) {
                    i11++;
                }
                int i13 = 0;
                for (int i14 = iPow2; i14 > 0; i14 /= 10) {
                    i13++;
                }
                if (i11 > i13) {
                    iPow2 = (int) (((double) iPow2) * Math.pow(10.0d, i11 - i13));
                } else if (i13 > i11) {
                    iPow = (int) (((double) iPow) * Math.pow(10.0d, i13 - i11));
                }
                if (iPow2 > iPow) {
                    return false;
                }
            } else {
                if (Integer.parseInt(strArrSplit[i10]) > Integer.parseInt(strArrSplit2[i10])) {
                    return false;
                }
                if (Integer.parseInt(strArrSplit[i10]) < Integer.parseInt(strArrSplit2[i10])) {
                    return true;
                }
            }
        }
        return true;
    }

    public static long oyaOvpOs(long j10) {
        if (j10 == 5) {
            return 17L;
        }
        if (j10 == 9) {
            return 21L;
        }
        if (j10 == 6) {
            return 18L;
        }
        if (j10 == 7) {
            return 19L;
        }
        if (j10 == 11) {
            return 23L;
        }
        return j10;
    }

    public static String q1ORKN(CharSequence charSequence) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (Character.isDigit(charSequence.charAt(i11)) || charSequence.charAt(i11) == 'X') {
                if (i10 % 4 == 0 && i10 > 0) {
                    sb2.append("  ");
                }
                sb2.append(charSequence.charAt(i11));
                i10++;
            }
        }
        return sb2.toString();
    }

    public static String qLLw0g(CharSequence charSequence) {
        String string = charSequence.toString();
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (int i11 = 0; i11 < string.length(); i11++) {
            if (Character.isDigit(string.charAt(i11)) || string.charAt(i11) == 'X') {
                if (i10 > 0 && (i10 == 4 || i10 == 10)) {
                    sb2.append("  ");
                }
                sb2.append(string.charAt(i11));
                i10++;
            }
        }
        return sb2.toString();
    }

    public static String rJCQt16(String str) {
        str.getClass();
        switch (str) {
            case "5":
            case "17":
                return "mobile_prepaid";
            case "6":
            case "18":
                return "DTH";
            case "7":
            case "19":
                return p497q7.SFMiYa.URL_TYPE_DATACARD_PREPAID_1;
            case "9":
            case "21":
                return "mobile_postpaid";
            case "11":
            case "23":
                return p497q7.SFMiYa.URL_TYPE_DATACARD_POSTPAID_1;
            case "26":
                return "Electricity";
            case "68869":
                return Ac.RFQ3AA8.GTM_VERTICAL_WATER;
            case "75505":
                return "Landline_Broadband";
            case "78640":
                return "gas_pipeline";
            case "107730":
                return "Municipal Payments";
            case "166690":
                return "book_cylinder";
            default:
                return null;
        }
    }

    public static int rjljd6i(Date date, Date date2) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(date2);
            calendar2.set(11, 0);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            return (int) TimeUnit.DAYS.convert(calendar2.getTimeInMillis() - calendar.getTimeInMillis(), TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            z3luKc(e10.getMessage());
            return -1000;
        }
    }

    public static CJRBillDetails rrOpSI(CJRBillDetails cJRBillDetails, Context context) {
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        if (!gTMLoader.zgyCN88q().booleanValue()) {
            return null;
        }
        if (context != null) {
            if (cJRBillDetails.getAmount().doubleValue() <= gTMLoader.yiLiUsMh()) {
                return null;
            }
        }
        if (!TextUtils.isEmpty(cJRBillDetails.getDueDate())) {
            int iRtsRj = rtsRj(cJRBillDetails.getDueDate());
            if (iRtsRj + 3 >= 0) {
                cJRBillDetails.setDaysDiff(iRtsRj);
                return cJRBillDetails;
            }
        }
        if (TextUtils.isEmpty(cJRBillDetails.getExpiry())) {
            return null;
        }
        cJRBillDetails.setDaysDiff(rtsRj(cJRBillDetails.getExpiry()));
        return cJRBillDetails;
    }

    public static int rtsRj(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        if (str != null) {
            try {
                simpleDateFormat.setLenient(false);
                date = simpleDateFormat.parse(str);
            } catch (ParseException e10) {
                z3luKc(e10.getMessage());
            }
        }
        if (date == null) {
            return -1000;
        }
        return rjljd6i(new Date(System.currentTimeMillis()), date);
    }

    public static SpannableStringBuilder sMxPLer(Context context, CJRBrowsePlanProductList cJRBrowsePlanProductList) {
        if (context == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        if (!TextUtils.isEmpty(cJRBrowsePlanProductList.getParsedDataValue())) {
            spannableStringBuilder.append((CharSequence) context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_selected_plan_data)).append((CharSequence) ": ").append((CharSequence) cJRBrowsePlanProductList.getData()).append((CharSequence) "   •   ");
        }
        if (!TextUtils.isEmpty(cJRBrowsePlanProductList.getParsedTalktime())) {
            spannableStringBuilder.append((CharSequence) context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_selected_plan_talktime)).append((CharSequence) ": ").append((CharSequence) cJRBrowsePlanProductList.getTalktime()).append((CharSequence) "   •   ");
        }
        if (!TextUtils.isEmpty(cJRBrowsePlanProductList.getParsedSms())) {
            spannableStringBuilder.append((CharSequence) context.getString(net.one97.paytm.recharge.Gyx10a.sms)).append((CharSequence) ": ").append((CharSequence) cJRBrowsePlanProductList.getSms()).append((CharSequence) "   •   ");
        }
        if (!TextUtils.isEmpty(cJRBrowsePlanProductList.getParsedDescription())) {
            spannableStringBuilder.append((CharSequence) cJRBrowsePlanProductList.getDescription());
        }
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            try {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.recharge.JQAVH.color_222222)), 0, spannableStringBuilder.length(), 33);
                String string = spannableStringBuilder.toString();
                for (int iIndexOf = string.indexOf("   •   ", 0); iIndexOf > -1 && iIndexOf < spannableStringBuilder.length(); iIndexOf = string.indexOf("   •   ", iIndexOf + 1)) {
                    int i10 = iIndexOf + 7;
                    spannableStringBuilder.setSpan(new StyleSpan(1), iIndexOf, i10, 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.recharge.JQAVH.color_8f969c)), iIndexOf, i10, 33);
                }
            } catch (Exception unused) {
            }
        }
        return spannableStringBuilder;
    }

    public static void sVizei(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }
    }

    public static void sgXstV(int i10, View view) {
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    public static String uTIfLNK0(Context context, String str, CJRBillDetails cJRBillDetails, LNd998w lNd998w) {
        int daysDiff = cJRBillDetails.getDaysDiff();
        if (TextUtils.isEmpty(str)) {
            str = context.getResources().getString(net.one97.paytm.recharge.Gyx10a.bill_payment);
        }
        try {
            if (daysDiff >= 0) {
                if (daysDiff == 0) {
                    int i10 = RFQ3AA8.aXYSYCVY[lNd998w.ordinal()];
                    if (i10 == 1) {
                        return context.getResources().getString(net.one97.paytm.recharge.Gyx10a.bill_reminder_text_2_, str, context.getString(net.one97.paytm.recharge.Gyx10a.today_re));
                    }
                    if (i10 == 2) {
                        return context.getResources().getString(net.one97.paytm.recharge.Gyx10a.bill_remainder_text_prepaid_2_view_all, cJRBillDetails.getAmount() + "", context.getString(net.one97.paytm.recharge.Gyx10a.today_re));
                    }
                } else if (daysDiff == 1) {
                    int i11 = RFQ3AA8.aXYSYCVY[lNd998w.ordinal()];
                    if (i11 == 1) {
                        return context.getResources().getString(net.one97.paytm.recharge.Gyx10a.bill_reminder_text_2_, str, context.getString(net.one97.paytm.recharge.Gyx10a.tomorrow));
                    }
                    if (i11 == 2) {
                        return context.getResources().getString(net.one97.paytm.recharge.Gyx10a.bill_remainder_text_prepaid_2_view_all, cJRBillDetails.getAmount() + "", context.getString(net.one97.paytm.recharge.Gyx10a.tomorrow));
                    }
                } else {
                    int i12 = RFQ3AA8.aXYSYCVY[lNd998w.ordinal()];
                    if (i12 == 1) {
                        return context.getResources().getString(net.one97.paytm.recharge.Gyx10a.bill_reminder_text_1_, str, bsO5Vo(cJRBillDetails.getDueDate()));
                    }
                    if (i12 == 2) {
                        String strBsO5Vo = bsO5Vo(cJRBillDetails.getExpiry());
                        return context.getResources().getString(net.one97.paytm.recharge.Gyx10a.bill_remainder_text_prepaid_1_view_all, cJRBillDetails.getAmount() + "", strBsO5Vo);
                    }
                }
            } else if (daysDiff < 0) {
                int i13 = RFQ3AA8.aXYSYCVY[lNd998w.ordinal()];
                if (i13 == 1) {
                    return context.getResources().getString(net.one97.paytm.recharge.Gyx10a.bill_reminder_text_0_, str);
                }
                if (i13 == 2) {
                    return context.getResources().getString(net.one97.paytm.recharge.Gyx10a.bill_remainder_text_prepaid_0_view_all, cJRBillDetails.getAmount() + "");
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
        return "";
    }

    public static int uYRSwDm(String str) {
        if (str.length() > 1) {
            if (str.substring(0, 1).equalsIgnoreCase("4")) {
                return 1;
            }
            if ("51,52,53,54,55,".contains(str.substring(0, 2) + ",")) {
                return 2;
            }
            if ("34,37,".contains(str.substring(0, 2) + ",")) {
                return 4;
            }
            if (str.substring(0, 1).equalsIgnoreCase("6")) {
                return 3;
            }
            if ("30,36,38,39".contains(str.substring(0, 2) + ",")) {
                return 5;
            }
        }
        return 0;
    }

    public static boolean wtGiK9b(String str, Context context) {
        return osx7Pl0E(str, p497q7.Lx1jI.aNB31q(context));
    }

    public static void ydGaB1bU(Nl.MY3jR mY3jR, Context context) {
        aNB31q(mY3jR, context, null, null);
    }

    public static int yxejkub(int i10) {
        if (i10 == 21 || i10 == 5 || i10 == 9) {
            return 17;
        }
        if (i10 == 23 || i10 == 7 || i10 == 11) {
            return 19;
        }
        if (i10 == 6) {
            return 18;
        }
        if (i10 == 13) {
            return 78640;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    public static Intent zDWsfFRp(Intent intent, N1vNRFSd n1vNRFSd, CJRRechargeCart cJRRechargeCart, Context context) {
        long jLongValue;
        String categoryIdForGTM;
        try {
            CJRCartProduct cJRCartProduct = cJRRechargeCart.getCart().getCartItems().get(0);
            jLongValue = Long.valueOf(cJRCartProduct.getProductId()).longValue();
            try {
                Map<String, String> configurationList = cJRCartProduct.getConfigurationList();
                categoryIdForGTM = (configurationList == null || !configurationList.containsKey(Qq2TyU2J.aXYSYCVY)) ? cJRCartProduct.getCategoryIdForGTM() : configurationList.get(Qq2TyU2J.aXYSYCVY);
            } catch (Exception unused) {
                categoryIdForGTM = "";
            }
        } catch (Exception unused2) {
            jLongValue = 0;
        }
        if (!ivfTYNl(context, categoryIdForGTM) && !GTMLoader.eszJ2B0a.rE2D9ww(context).contains(Long.valueOf(jLongValue))) {
            if (CJRMetroUtils.eszJ2B0a.mK94T(context, categoryIdForGTM != null ? categoryIdForGTM : "", jLongValue)) {
                if (RFQ3AA8.eszJ2B0a[n1vNRFSd.ordinal()] == 1) {
                    eLbhX59K(intent, AJRechargeOrderSummaryActivity.class.getName());
                    return intent;
                }
            }
        } else if (RFQ3AA8.eszJ2B0a[n1vNRFSd.ordinal()] == 1) {
            eLbhX59K(intent, AJRechargeOrderSummaryActivity.class.getName());
            return intent;
        }
        return intent;
    }

    public static String zPJpxWz(String str) {
        if (str == null || str.trim().equalsIgnoreCase("")) {
            return "";
        }
        try {
            DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.ENGLISH);
            decimalFormat.applyPattern("##,##,##,##,###.##");
            return decimalFormat.format(Float.parseFloat(str));
        } catch (Exception unused) {
            return new DecimalFormat("##,##,##,##,###.##").format(Float.parseFloat(str));
        }
    }

    public static boolean dUI84(String str, String str2) {
        String str3 = pJAFbdR.LCmq;
        String[] strArrSplit = str2.split(str3);
        String[] strArrSplit2 = str.split(str3);
        int length = strArrSplit.length > strArrSplit2.length ? strArrSplit.length : strArrSplit2.length;
        for (int i10 = 0; i10 < length && i10 != strArrSplit2.length; i10++) {
            if (i10 == strArrSplit.length) {
                return Integer.valueOf(strArrSplit2[i10]).intValue() <= 0;
            }
            if (i10 >= 2) {
                int iIntValue = Integer.valueOf(strArrSplit2[i10]).intValue();
                int iIntValue2 = Integer.valueOf(strArrSplit[i10]).intValue();
                int i11 = 0;
                for (int i12 = iIntValue; i12 > 0; i12 /= 10) {
                    i11++;
                }
                int i13 = 0;
                for (int i14 = iIntValue2; i14 > 0; i14 /= 10) {
                    i13++;
                }
                if (i11 > i13) {
                    iIntValue2 = (int) (((double) iIntValue2) * Math.pow(10.0d, i11 - i13));
                } else if (i13 > i11) {
                    iIntValue = (int) (((double) iIntValue) * Math.pow(10.0d, i13 - i11));
                }
                if (iIntValue2 < iIntValue) {
                    return false;
                }
            } else {
                if (Integer.valueOf(strArrSplit[i10]).intValue() < Integer.valueOf(strArrSplit2[i10]).intValue()) {
                    return false;
                }
                if (Integer.valueOf(strArrSplit[i10]).intValue() > Integer.valueOf(strArrSplit2[i10]).intValue()) {
                    return true;
                }
            }
        }
        return true;
    }

    public static void z3luKc(String str) {
    }
}
