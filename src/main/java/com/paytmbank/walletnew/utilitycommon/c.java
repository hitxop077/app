package com.paytmbank.walletnew.utilitycommon;

import Oa.zP.COsHXoE;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.VI3TfJlk;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.Wgo6ZTRg;
import com.paytmbank.walletnew.coreModel.PBRechargeCart;
import java.lang.reflect.InvocationTargetException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.wallet.FeeDetailsBreakupList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class c {
    public static final c eszJ2B0a = new c();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"com/paytmbank/walletnew/utilitycommon/c$a", "Lcom/google/gson/reflect/TypeToken;", "", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends TypeToken<Object> {
    }

    public final void bsO5Vo(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }
    }

    public final void c1pvtY(Context context) {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_AUTOMATIC_ADD_MONEY_DEEPLINK);
        if (stringfromGTM == null) {
            stringfromGTM = "paytmmp://cash_wallet?featuretype=add_money&tab=automatic_add_money";
        }
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        Intrinsics.checkNotNull(context);
        addMoneyListener.handleDeepLink(context, stringfromGTM, null);
    }

    public final String dUI84(String str, String str2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            return new SimpleDateFormat(str2).format(simpleDateFormat.parse(str));
        } catch (ParseException e10) {
            e10.printStackTrace();
            return str;
        }
    }

    public final boolean eImdmIyv() {
        return false;
    }

    public final String eLbhX59K(Context context, List feeDetailsBreakupLists) {
        Intrinsics.checkNotNullParameter(feeDetailsBreakupLists, "feeDetailsBreakupLists");
        if (context == null) {
            return "";
        }
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = 0.0d;
        double dDoubleValue3 = 0.0d;
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                FeeDetailsBreakupList feeDetailsBreakupList = (FeeDetailsBreakupList) feeDetailsBreakupLists.get(i10);
                if (i10 == 0) {
                    dDoubleValue = feeDetailsBreakupList.getSlabEndIndex().doubleValue();
                    dDoubleValue2 = feeDetailsBreakupList.getSlabFeePercentage().doubleValue();
                } else {
                    dDoubleValue3 = feeDetailsBreakupList.getSlabFeePercentage().doubleValue();
                }
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
                return "";
            } catch (Exception e11) {
                e11.printStackTrace();
                return "";
            }
        }
        String string = context.getString(KOcix7AQ.p2b_slab_charge_text, String.valueOf(dDoubleValue2), String.valueOf(dDoubleValue), String.valueOf(dDoubleValue3), String.valueOf(dDoubleValue));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String eTQUrp(String walletLimit) {
        Intrinsics.checkNotNullParameter(walletLimit, "walletLimit");
        try {
            DecimalFormat decimalFormat = new DecimalFormat("##,###");
            Double dValueOf = Double.valueOf(walletLimit);
            Intrinsics.checkNotNullExpressionValue(dValueOf, "valueOf(...)");
            return decimalFormat.format(dValueOf.doubleValue());
        } catch (Exception e10) {
            e10.printStackTrace();
            return walletLimit;
        }
    }

    public final int eszJ2B0a(int i10) {
        return (int) (i10 / Resources.getSystem().getDisplayMetrics().density);
    }

    public final String ivfTYNl(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Lx1jI.fk0tr(str, StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null) ? "##,##,##,##,###.00" : "##,##,##,##,###.##");
        } catch (Exception e10) {
            e10.printStackTrace();
            return str;
        }
    }

    public final boolean jAM6dcNA(PBRechargeCart pBRechargeCart, Context context, String str) {
        CJRCart cart;
        CJRCart cart2;
        Intrinsics.checkNotNullParameter(context, "context");
        String error = null;
        ArrayList<CJRCartProduct> cartItems = (pBRechargeCart == null || (cart2 = pBRechargeCart.getCart()) == null) ? null : cart2.getCartItems();
        if (cartItems != null && cartItems.size() > 0) {
            Iterator<CJRCartProduct> it2 = cartItems.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                CJRCartProduct next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                CJRCartProduct cJRCartProduct = next;
                if (cJRCartProduct.getError() != null) {
                    String errorCode = cJRCartProduct.getErrorCode();
                    Intrinsics.checkNotNullExpressionValue(errorCode, "getErrorCode(...)");
                    if (!TextUtils.isEmpty(errorCode) && (StringsKt.equals("CT_CP_4001", errorCode, true) || StringsKt.equals("CT_CP_4010", errorCode, true))) {
                        Lx1jI.iu8f9oI(context, context.getResources().getString(KOcix7AQ.title_msg_for_deals), context.getResources().getString(KOcix7AQ.error_msg_for_deals));
                        return true;
                    }
                    String errorTitle = cJRCartProduct.getErrorTitle();
                    Intrinsics.checkNotNullExpressionValue(errorTitle, "getErrorTitle(...)");
                    int length = errorTitle.length() - 1;
                    int i10 = 0;
                    boolean z10 = false;
                    while (i10 <= length) {
                        boolean z11 = Intrinsics.compare((int) errorTitle.charAt(!z10 ? i10 : length), 32) <= 0;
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
                    if (errorTitle.subSequence(i10, length + 1).toString().length() > 0) {
                        Lx1jI.iu8f9oI(context, errorTitle, cJRCartProduct.getError());
                    } else {
                        Lx1jI.iu8f9oI(context, str, cJRCartProduct.getError());
                    }
                    return true;
                }
            }
        }
        if (pBRechargeCart != null && (cart = pBRechargeCart.getCart()) != null) {
            error = cart.getError();
        }
        if (error == null) {
            return false;
        }
        if (pBRechargeCart == null || pBRechargeCart.getCart() == null) {
            Lx1jI.iu8f9oI(context, context.getResources().getString(KOcix7AQ.network_error_heading), context.getResources().getString(KOcix7AQ.network_error_message));
        } else {
            String errorTitle2 = pBRechargeCart.getCart().getErrorTitle();
            if (errorTitle2 != null) {
                int length2 = errorTitle2.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = Intrinsics.compare((int) errorTitle2.charAt(!z12 ? i11 : length2), 32) <= 0;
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
                if (errorTitle2.subSequence(i11, length2 + 1).toString().length() > 0) {
                    str = errorTitle2;
                }
            }
            Lx1jI.iu8f9oI(context, str, pBRechargeCart.getCart().getError());
        }
        return true;
    }

    public final String mK94T(String accountNo) {
        Intrinsics.checkNotNullParameter(accountNo, "accountNo");
        if (!TextUtils.isEmpty(accountNo)) {
            try {
                String strSubstring = accountNo.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = accountNo.substring(4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                return strSubstring + " XX " + strSubstring2;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return "";
    }

    public final boolean mTWLV(AppCompatActivity appCompatActivity) {
        return appCompatActivity != null && appCompatActivity.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.RESUMED);
    }

    public final void n84TFkA9(Context context) {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AAM_SUMMARY_VIEW_DETAILS, "paytmmp://mini-app?aId=6195710ba5cb4f33827ababc67f1de5c&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZmVhdHVyZXR5cGU9Y29tbW9uX21pbmkmb3Blbl9zY3JlZW49YWFtJmZlYXR1cmV0eXBlPWFkZF9tb25leSZ0YWI9YXV0b21hdGljX2FkZF9tb25leSZwdWxzZV9zb3VyY2U9cG9zdF90eG5fYm90dG9tX3NoZWV0In0=");
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        Intrinsics.checkNotNull(context);
        addMoneyListener.checkDeepLinking(context, stringfromGTM);
    }

    public final int nyeBEo(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (StringsKt.equals(str, "VISA", true)) {
            return VxC6IxVA.visa_logo_addmoney;
        }
        if (StringsKt.equals(str, "MAESTRO", true)) {
            return VxC6IxVA.maestro_icon_addmoney;
        }
        if (StringsKt.equals(str, "Master", true)) {
            return VxC6IxVA.ic_mastercard_logo_addmoney;
        }
        if (StringsKt.equals(str, "Amex", true)) {
            return VxC6IxVA.amex_addmoney;
        }
        if (StringsKt.equals(str, "RUPAY", true)) {
            return VxC6IxVA.rupay_addmoney;
        }
        if (StringsKt.equals(str, "Diners", true)) {
            return VxC6IxVA.diners_addmoney;
        }
        return 0;
    }

    public final String oZ7qYn(String bankName, String accountNumber, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        String strOsx7Pl0E = !TextUtils.isEmpty(accountNumber) ? osx7Pl0E(accountNumber, i10, i11) : "";
        if (wtGiK9b(bankName)) {
            return strOsx7Pl0E;
        }
        return bankName + " " + strOsx7Pl0E;
    }

    public final String osx7Pl0E(String number, int i10, int i11) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (TextUtils.isEmpty(number) || number.length() <= 4) {
            return number;
        }
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            sb2.append("X");
            i12++;
            if (i11 != 0 && i12 == i11) {
                sb2.append(" ");
                i12 = 0;
            }
        }
        String strSubstring = number.substring(number.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        String string = sb2.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final void oyaOvpOs() {
        Class[] clsArr = new Class[0];
        try {
            Class<?> cls = Class.forName(Wgo6ZTRg.eszJ2B0a.eLbhX59K());
            cls.getDeclaredMethod("init", (Class[]) Arrays.copyOf(clsArr, 0)).invoke(cls.newInstance(), null);
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (InstantiationException e12) {
            e12.printStackTrace();
            e12.printStackTrace();
        } catch (NoSuchMethodException e13) {
            e13.printStackTrace();
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
        }
    }

    public final void q1ORKN(Activity activity, PBNetworkCustomError pBNetworkCustomError, String str, Bundle bundle, Boolean bool, boolean z10, boolean z11) {
        int i10;
        if (activity != null) {
            try {
                if (activity.isFinishing() || pBNetworkCustomError == null) {
                    return;
                }
                if (pBNetworkCustomError.getMessage() == null || (!StringsKt.equals$default(pBNetworkCustomError.getMessage(), "401", false, 2, null) && !StringsKt.equals$default(pBNetworkCustomError.getMessage(), "410", false, 2, null) && !StringsKt.equals$default(pBNetworkCustomError.getMessage(), "403", false, 2, null))) {
                    if (pBNetworkCustomError.getStatusCode() != 410 && pBNetworkCustomError.getStatusCode() != 401 && pBNetworkCustomError.getStatusCode() != 403) {
                        PBNetworkResponse pBNetworkResponse = pBNetworkCustomError.networkResponse;
                        if (pBNetworkResponse != null && ((i10 = pBNetworkResponse.statusCode) == 401 || i10 == 403 || i10 == 410)) {
                            AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().showSessionTimeoutAlert(activity, str, bundle, pBNetworkCustomError, Boolean.valueOf(z10), Boolean.valueOf(z11));
                            return;
                        }
                        if (pBNetworkCustomError.getMessage() != null) {
                            IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
                            Intrinsics.checkNotNull(bool);
                            if (!addMoneyListener.reportError(activity, pBNetworkCustomError, bool.booleanValue())) {
                                if (pBNetworkCustomError.getMessage() == null || !StringsKt.equals$default(pBNetworkCustomError.getMessage(), "parsing_error", false, 2, null)) {
                                    String string = activity.getResources().getString(KOcix7AQ.network_error_message);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    Lx1jI.iu8f9oI(activity, activity.getResources().getString(KOcix7AQ.network_error_heading), string);
                                    return;
                                } else {
                                    String url = pBNetworkCustomError.getUrl();
                                    int i11 = pBNetworkCustomError.networkResponse.statusCode;
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(i11);
                                    Lx1jI.dalcauvV(activity, url, sb2.toString());
                                    return;
                                }
                            }
                        }
                        if (pBNetworkCustomError.getAlertMessage() == null || pBNetworkCustomError.getAlertTitle() == null) {
                            Lx1jI.iu8f9oI(activity, activity.getResources().getString(KOcix7AQ.network_error_heading), activity.getResources().getString(KOcix7AQ.some_went_wrong));
                            return;
                        } else {
                            Lx1jI.iu8f9oI(activity, pBNetworkCustomError.getAlertTitle(), pBNetworkCustomError.getAlertMessage());
                            return;
                        }
                    }
                    AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().showSessionTimeoutAlert(activity, str, bundle, pBNetworkCustomError, Boolean.valueOf(z10), Boolean.valueOf(z11));
                    return;
                }
                AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().showSessionTimeoutAlert(activity, str, bundle, pBNetworkCustomError, Boolean.valueOf(z10), Boolean.valueOf(z11));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public final void qLLw0g(Activity activity, PBNetworkCustomError pBNetworkCustomError, String str, Bundle bundle, Boolean bool) {
        q1ORKN(activity, pBNetworkCustomError, str, bundle, bool, true, false);
    }

    public final boolean rJCQt16(Fragment fragment) {
        return fragment != null && fragment.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.RESUMED);
    }

    public final HashMap rjljd6i(String mid, String orderId, String paymentMode, String txnToken, String accessToken) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(txnToken, "txnToken");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        HashMap map = new HashMap();
        map.put("mid", mid);
        map.put("orderId", orderId);
        map.put("channelId", "WAP");
        map.put("txnToken", txnToken);
        map.put("paymentMode", paymentMode);
        map.put("mpin", accessToken);
        return map;
    }

    public final String rtsRj(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            return new SimpleDateFormat(SDKConstants.PAYMENT_SUCCESS_TIME_FORMAT_WITH_YEAR).format(simpleDateFormat.parse(str));
        } catch (ParseException e10) {
            e10.printStackTrace();
            return str;
        }
    }

    public final String sMxPLer(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            Date date = simpleDateFormat.parse(str);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(1, 10);
            return new SimpleDateFormat("dd MMM yyyy").format(calendar.getTime());
        } catch (ParseException e10) {
            e10.printStackTrace();
            return str;
        }
    }

    public final void uTIfLNK0(Context context) {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_POST_TXN_SET_UP_AUTOMATIC_ADD_MONEY_DEEP_LINK, "paytmmp://mini-app?aId=6195710ba5cb4f33827ababc67f1de5c&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZmVhdHVyZXR5cGU9Y29tbW9uX21pbmkmb3Blbl9zY3JlZW49YWFtJmZlYXR1cmV0eXBlPWFkZF9tb25leSZ0YWI9YXV0b21hdGljX2FkZF9tb25leSZwdWxzZV9zb3VyY2U9cG9zdF90eG5fYm90dG9tX3NoZWV0In0=");
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        Intrinsics.checkNotNull(context);
        addMoneyListener.checkDeepLinking(context, stringfromGTM);
    }

    public final void uYRSwDm(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    public final boolean wtGiK9b(String str) {
        return TextUtils.isEmpty(str) || StringsKt.equals(SFMiYa.ORDER_SUMMARY_STATUS_NULL, str, true);
    }

    public final boolean yxejkub() {
        PBCommonNetworkCall.VerticalId passCodeVerticalID = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getPassCodeVerticalID();
        if (passCodeVerticalID != null) {
            return (passCodeVerticalID == PBCommonNetworkCall.VerticalId.PB_CONTACT_DISCOVERY || passCodeVerticalID == PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER) ? false : true;
        }
        return true;
    }

    public final String zDWsfFRp(Object obj) {
        String json = new Gson().toJson(obj, new a().getType());
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final HashMap zPJpxWz(String str, String txnToken, String mid, String orderId, String paymentMode, String cardInfo, String storeInstrument) {
        Intrinsics.checkNotNullParameter(txnToken, "txnToken");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(storeInstrument, "storeInstrument");
        HashMap map = new HashMap();
        map.put("mid", mid);
        map.put("orderId", orderId);
        map.put("channelId", "WAP");
        if (str != null) {
            map.put("authMode", str);
        }
        map.put("txnToken", txnToken);
        map.put("paymentMode", paymentMode);
        map.put("cardInfo", cardInfo);
        map.put("storeInstrument", storeInstrument);
        return map;
    }

    public final String aXYSYCVY(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(str) && str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 2144) {
                if (iHashCode != 2175) {
                    if (iHashCode != 2484) {
                        if (iHashCode != 84238) {
                            if (iHashCode == 499571735 && str.equals(AddMoneyConstants.KEY_LOYALTY_POINTS)) {
                                return AddMoneyConstants.KEY_LOYALTY_POINTS;
                            }
                        } else if (str.equals("UPI")) {
                            return "UPI";
                        }
                    } else if (str.equals("NB")) {
                        String string = context.getString(KOcix7AQ.net_banking);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }
                } else if (str.equals("DC")) {
                    String string2 = context.getString(KOcix7AQ.debit_card);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
            } else if (str.equals(COsHXoE.DrpsNTjv)) {
                String string3 = context.getString(KOcix7AQ.credit_card);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
        }
        return "";
    }
}
