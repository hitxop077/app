package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Insets;
import android.graphics.drawable.GradientDrawable;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.core.view.HTDmd;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.ErrorDesc;
import net.one97.paytm.recharge.model.ErrorInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ZQB7k {
    public static final ZQB7k eszJ2B0a = new ZQB7k();

    public static final void bsO5Vo(Context context, Map paramsMap) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("path", "/mysubscriptions");
        try {
            if (paramsMap.isEmpty()) {
                jSONObject.put("params", "");
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('?');
                for (Map.Entry entry : paramsMap.entrySet()) {
                    sb2.append(entry.getKey() + p497q7.SFMiYa.EQUAL_TO + entry.getValue() + "&");
                }
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                jSONObject.put("params", StringsKt.dropLast(string, 1));
            }
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            jSONObject.put("sparams", new JSONObject(gTMLoader.jdF33N()));
            String string2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            byte[] bytes = string2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            CJRRechargeUtilities.INSTANCE.launchDeeplink(context, "paytmmp://mini-app?aId=" + gTMLoader.nyeBEo() + "&data=" + strEncodeToString + "&url=" + gTMLoader.wtGiK9b(), new CJRHomePageItem());
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            e10.getMessage();
        }
    }

    public static final void c1pvtY(Context context, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            JSONObject jSONObject = new JSONObject();
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            jSONObject.put("path", gTMLoader.z3luKc() + "/" + j10);
            jSONObject.put("params", "?type=CART");
            jSONObject.put("sparams", new JSONObject(gTMLoader.jdF33N()));
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            CJRRechargeUtilities.INSTANCE.launchDeeplink(context, "paytmmp://mini-app?aId=" + gTMLoader.fk0tr() + "&data=" + strEncodeToString + "&url=" + gTMLoader.wtGiK9b(), new CJRHomePageItem());
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            e10.getMessage();
        }
    }

    public static /* synthetic */ void d3penA(ZQB7k zQB7k, Context context, p451om.N1vNRFSd n1vNRFSd, p451om.MY3jR mY3jR, String str, String str2, boolean z10, String str3, String str4, String str5, p451om.AAnYcst aAnYcst, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            n1vNRFSd = p451om.N1vNRFSd.UNDEFINED;
        }
        zQB7k.egsKh(context, n1vNRFSd, (i10 & 4) != 0 ? null : mY3jR, (i10 & 8) != 0 ? p497q7.SFMiYa.UTILITY_HIDE_TITLE : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? false : z10, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : aAnYcst, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z11);
    }

    public static final GradientDrawable dUI84(float f10, Integer num, int i10, int i11) {
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(f10);
            if (num != null) {
                gradientDrawable.setColor(ColorStateList.valueOf(num.intValue()));
            }
            gradientDrawable.setStroke(p497q7.Lx1jI.bsO5Vo(i11), i10);
            return gradientDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ void f4bPf(ZQB7k zQB7k, Context context, p451om.N1vNRFSd n1vNRFSd, p451om.MY3jR mY3jR, String str, String str2, boolean z10, String str3, String str4, String str5, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            n1vNRFSd = p451om.N1vNRFSd.UNDEFINED;
        }
        p451om.N1vNRFSd n1vNRFSd2 = n1vNRFSd;
        p451om.MY3jR mY3jR2 = (i10 & 4) != 0 ? null : mY3jR;
        if ((i10 & 8) != 0) {
            str = p497q7.SFMiYa.UTILITY_HIDE_TITLE;
        }
        zQB7k.ceTXybVl(context, n1vNRFSd2, mY3jR2, str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? false : z10, (i10 & 64) != 0 ? null : str3, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? null : str5, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z11);
    }

    public static final void fk0tr(String categoryId, String location, Context context) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(context, "context");
        CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        String strBsO5Vo = aAnYcstAXYSYCVY.bsO5Vo(categoryId, "", true);
        if (Intrinsics.areEqual(strBsO5Vo, "") || !StringsKt.equals(strBsO5Vo, location, true)) {
            aAnYcstAXYSYCVY.wtGiK9b(categoryId, location, true);
        }
    }

    public static final boolean jAM6dcNA(Context context) {
        try {
            Object objFromJson = new Gson().fromJson(GTMLoader.eszJ2B0a.osx7Pl0E(), (Class<Object>) HashMap.class);
            HashMap map = objFromJson instanceof HashMap ? (HashMap) objFromJson : null;
            return map != null && AL02fFI.nyeBEo((String) map.get("ru_show_bank_offer"), context);
        } catch (Exception e10) {
            e10.getMessage();
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            aAnYcstRtsRj.jAM6dcNA("Show Bank Offer Param Key is not coming");
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.q1ORKN("UI_DISTORT");
            }
            eszJ2B0a.eImdmIyv(aAnYcstRtsRj, e10);
            return false;
        }
    }

    public static final Unit mK94T(Throwable th2, p451om.AAnYcst aAnYcst) {
        String className;
        ArrayList arrayList = new ArrayList();
        String message = th2.getMessage();
        if (message == null) {
            message = "";
        }
        arrayList.add("Message: " + message);
        StackTraceElement[] stackTrace = th2.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (arrayList.size() < 3 && (className = stackTraceElement.getClassName()) != null && StringsKt.startsWith$default(className, "net.one97.paytm.recharge", false, 2, (Object) null)) {
                    arrayList.add(stackTraceElement.toString());
                }
            }
        }
        p451om.LNd998w lNd998wRjljd6i = aAnYcst.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.rtsRj(arrayList);
        }
        try {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            Context applicationContext = cJRRechargeUtilities.getApplicationContext();
            if (applicationContext != null) {
                cJRRechargeUtilities.sendEventToPaytmAnalytics(aAnYcst, applicationContext);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    public static final boolean mTWLV(Context context, String str, CJRRechargeCart cJRRechargeCart, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            str = "";
        }
        return (uYRSwDm(context, str, cJRRechargeCart) || z10) && cJRRechargeCart != null && cJRRechargeCart.getCart() != null && cJRRechargeCart.getCart().isConvFeeFlow();
    }

    public static final Unit myMyVU(boolean z10, p451om.N1vNRFSd n1vNRFSd, String str, String str2, String str3, String str4, p451om.MY3jR mY3jR, Context context) {
        if (!z10) {
            try {
                p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
                p451om.XbU7b xbU7bYxejkub = aAnYcstRtsRj.yxejkub();
                if (xbU7bYxejkub == null) {
                    xbU7bYxejkub = p451om.XbU7b.RECHARGES;
                }
                aAnYcstRtsRj.mK94T(xbU7bYxejkub);
                aAnYcstRtsRj.rtsRj(n1vNRFSd);
                aAnYcstRtsRj.eImdmIyv(CJRCommonNetworkCall.UserFacing.USER_FACING);
                aAnYcstRtsRj.jAM6dcNA(str);
                if (str2 == null) {
                    str2 = aAnYcstRtsRj.ivfTYNl();
                }
                aAnYcstRtsRj.mTWLV(str2);
                if (str3 == null) {
                    str3 = aAnYcstRtsRj.q1ORKN();
                }
                aAnYcstRtsRj.sMxPLer(str3);
                if (str4 == null) {
                    str4 = aAnYcstRtsRj.zPJpxWz();
                }
                aAnYcstRtsRj.bsO5Vo(str4);
                p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
                if (lNd998wRjljd6i != null) {
                    lNd998wRjljd6i.q1ORKN(n1vNRFSd != null ? n1vNRFSd.name() : null);
                }
                p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
                if (lNd998wRjljd6i2 != null) {
                    lNd998wRjljd6i2.zPJpxWz(mY3jR != null ? mY3jR.name() : null);
                }
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                cJRRechargeUtilities.sendEventToPaytmAnalytics(aAnYcstRtsRj, applicationContext);
            } catch (Exception unused) {
            }
        }
        return Unit.INSTANCE;
    }

    public static final void n84TFkA9(Context context, String rechargeNumber) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("path", "/mysubscriptions");
        try {
            if (TextUtils.isEmpty(rechargeNumber)) {
                jSONObject.put("params", "");
            } else {
                jSONObject.put("params", "?recharge_number=" + rechargeNumber);
            }
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            jSONObject.put("sparams", new JSONObject(gTMLoader.jdF33N()));
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            CJRRechargeUtilities.INSTANCE.launchDeeplink(context, "paytmmp://mini-app?aId=" + gTMLoader.nyeBEo() + "&data=" + strEncodeToString + "&url=" + gTMLoader.wtGiK9b(), new CJRHomePageItem());
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            e10.getMessage();
        }
    }

    public static final Unit nyeBEo(p451om.AAnYcst aAnYcst) {
        try {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            Context applicationContext = cJRRechargeUtilities.getApplicationContext();
            if (applicationContext != null) {
                cJRRechargeUtilities.sendEventToPaytmAnalytics(aAnYcst, applicationContext);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    public static final String oZ7qYn(String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        if (TextUtils.isEmpty(cardNumber)) {
            return "";
        }
        int iUYRSwDm = AL02fFI.uYRSwDm(cardNumber);
        if (iUYRSwDm == 1 || iUYRSwDm == 2 || iUYRSwDm == 3) {
            String strQ1ORKN = AL02fFI.q1ORKN(cardNumber);
            Intrinsics.checkNotNullExpressionValue(strQ1ORKN, "formatTextVisaMasterCard_Extraspace(...)");
            return strQ1ORKN;
        }
        if (iUYRSwDm == 4) {
            if (!TextUtils.isEmpty(cardNumber) && cardNumber.length() > 6) {
                String strSubstring = cardNumber.substring(0, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = cardNumber.substring(cardNumber.length() - 4, cardNumber.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                cardNumber = strSubstring + "XXXXX" + strSubstring2;
            }
            String strQLLw0g = AL02fFI.qLLw0g(cardNumber);
            Intrinsics.checkNotNullExpressionValue(strQLLw0g, "formatTextAmEx_Extraspace(...)");
            return strQLLw0g;
        }
        if (iUYRSwDm != 5) {
            String strQ1ORKN2 = AL02fFI.q1ORKN(cardNumber);
            Intrinsics.checkNotNullExpressionValue(strQ1ORKN2, "formatTextVisaMasterCard_Extraspace(...)");
            return strQ1ORKN2;
        }
        if (!TextUtils.isEmpty(cardNumber) && cardNumber.length() > 6) {
            String strSubstring3 = cardNumber.substring(0, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String strSubstring4 = cardNumber.substring(cardNumber.length() - 4, cardNumber.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            cardNumber = strSubstring3 + "XXXX" + strSubstring4;
        }
        String strQLLw0g2 = AL02fFI.qLLw0g(cardNumber);
        Intrinsics.checkNotNullExpressionValue(strQLLw0g2, "formatTextAmEx_Extraspace(...)");
        return strQLLw0g2;
    }

    public static /* synthetic */ Bundle osx7Pl0E(ZQB7k zQB7k, Context context, CJRRechargeCart cJRRechargeCart, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return zQB7k.ivfTYNl(context, cJRRechargeCart, z10, z11);
    }

    public static final String q1ORKN(String categoryId, Context context) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(context, "context");
        CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.aXYSYCVY(applicationContext).bsO5Vo(categoryId, "", true);
        if (Intrinsics.areEqual(strBsO5Vo, "")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static final boolean rJCQt16(Context context) {
        try {
            Object objFromJson = new Gson().fromJson(GTMLoader.eszJ2B0a.gA0EO(), (Class<Object>) HashMap.class);
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            HashMap map = (HashMap) objFromJson;
            if (map.containsKey("h5_automatic")) {
                AL02fFI.nyeBEo((String) map.get("h5_automatic"), context);
                return true;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return true;
    }

    public static final Unit sgXstV(p451om.AAnYcst aAnYcst, String str, boolean z10, Context context) {
        StringBuilder sbOsx7Pl0E;
        try {
            String strDUI84 = aAnYcst.dUI84();
            if (strDUI84 != null) {
                str = strDUI84;
            }
            aAnYcst.jAM6dcNA(str);
            p451om.LNd998w lNd998wRjljd6i = aAnYcst.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.qLLw0g("");
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcst.rjljd6i();
            if (lNd998wRjljd6i2 != null && (sbOsx7Pl0E = lNd998wRjljd6i2.osx7Pl0E()) != null) {
                StringsKt.clear(sbOsx7Pl0E);
            }
            if (!z10) {
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                cJRRechargeUtilities.sendEventToPaytmAnalytics(aAnYcst, applicationContext);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    public static final boolean uTIfLNK0(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap mapMyMyVU = GTMLoader.eszJ2B0a.myMyVU();
        if (mapMyMyVU == null || !mapMyMyVU.containsKey(str)) {
            return false;
        }
        return AL02fFI.nyeBEo((String) mapMyMyVU.get(str), context);
    }

    public static final boolean uYRSwDm(Context context, String categoryId, CJRRechargeCart cJRRechargeCart) {
        CJRCart cart;
        JsonObject paymentInfo;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        return (!oyaOvpOs(context, categoryId) || cJRRechargeCart == null || (cart = cJRRechargeCart.getCart()) == null || (paymentInfo = cart.getPaymentInfo()) == null || (jsonElement = paymentInfo.get(p497q7.SFMiYa.URL_NATIVE_WITHDRAW_KEY)) == null || jsonElement.getAsInt() != 1) ? false : true;
    }

    public static final boolean yxejkub(Context context, String categoryId, CJRRechargeCart cJRRechargeCart, boolean z10) {
        CJRCart cart;
        JsonObject paymentInfo;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        if (oyaOvpOs(context, categoryId)) {
            return !(cJRRechargeCart == null || (cart = cJRRechargeCart.getCart()) == null || (paymentInfo = cart.getPaymentInfo()) == null || (jsonElement = paymentInfo.get(p497q7.SFMiYa.URL_NATIVE_WITHDRAW_KEY)) == null || jsonElement.getAsInt() != 1) || z10;
        }
        return false;
    }

    public final void ceTXybVl(final Context context, final p451om.N1vNRFSd n1vNRFSd, final p451om.MY3jR mY3jR, String str, final String str2, boolean z10, final String str3, final String str4, final String str5, final boolean z11) {
        if (context != null) {
            if (n1vNRFSd == p451om.N1vNRFSd.PARSING) {
                p497q7.Lx1jI.dalcauvV(context, str, str2);
            } else {
                p497q7.Lx1jI.gSaZIdj(context, str, str2, z10);
            }
            new p481pm.N1vNRFSd(new Function0() { // from class: net.one97.paytm.recharge.common.utils.ECK8f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ZQB7k.myMyVU(z11, n1vNRFSd, str2, str3, str4, str5, mY3jR, context);
                }
            }).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public final void eImdmIyv(final p451om.AAnYcst hawkeyeModel, final Throwable e10) {
        Intrinsics.checkNotNullParameter(hawkeyeModel, "hawkeyeModel");
        Intrinsics.checkNotNullParameter(e10, "e");
        new p481pm.N1vNRFSd(new Function0() { // from class: net.one97.paytm.recharge.common.utils.ZTkvew3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZQB7k.mK94T(e10, hawkeyeModel);
            }
        }).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public final void eTQUrp(final p451om.AAnYcst hawkeyeModel) {
        Intrinsics.checkNotNullParameter(hawkeyeModel, "hawkeyeModel");
        new p481pm.N1vNRFSd(new Function0() { // from class: net.one97.paytm.recharge.common.utils.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ZQB7k.nyeBEo(hawkeyeModel);
            }
        }).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public final void egsKh(final Context context, p451om.N1vNRFSd n1vNRFSd, p451om.MY3jR mY3jR, String str, final String str2, boolean z10, String str3, String str4, String str5, final p451om.AAnYcst aAnYcst, final boolean z11) {
        if (context != null) {
            if (aAnYcst == null) {
                ceTXybVl(context, n1vNRFSd, mY3jR, str, str2, z10, str3, str4, str5, z11);
                return;
            }
            if (n1vNRFSd == p451om.N1vNRFSd.PARSING) {
                p497q7.Lx1jI.dalcauvV(context, str, str2);
            } else {
                p497q7.Lx1jI.gSaZIdj(context, str, str2, z10);
            }
            new p481pm.N1vNRFSd(new Function0() { // from class: net.one97.paytm.recharge.common.utils.FsJiNjAN
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ZQB7k.sgXstV(aAnYcst, str2, z11, context);
                }
            }).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public final void gA0EO(CJRRechargeCart rechargeCart) {
        Intrinsics.checkNotNullParameter(rechargeCart, "rechargeCart");
        CJRCart cart = rechargeCart.getCart();
        JsonObject paymentInstruments = cart != null ? cart.getPaymentInstruments() : null;
        PaytmSDK.parseAndSetInstruments(paymentInstruments != null ? paymentInstruments.toString() : null);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x025d  */
    /* JADX WARN: Code duplicated, block: B:154:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:199:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8 A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:22:0x0088, B:24:0x0093, B:26:0x0099, B:28:0x009f, B:30:0x00a7, B:32:0x00ad, B:34:0x00b3, B:35:0x00b8, B:37:0x00be, B:39:0x00cf, B:40:0x00d8, B:42:0x012a, B:44:0x0134, B:49:0x0142, B:57:0x0158, B:60:0x015e, B:61:0x0161, B:68:0x017c, B:73:0x018d, B:75:0x0193, B:76:0x0197, B:65:0x0173), top: B:191:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:22:0x0088, B:24:0x0093, B:26:0x0099, B:28:0x009f, B:30:0x00a7, B:32:0x00ad, B:34:0x00b3, B:35:0x00b8, B:37:0x00be, B:39:0x00cf, B:40:0x00d8, B:42:0x012a, B:44:0x0134, B:49:0x0142, B:57:0x0158, B:60:0x015e, B:61:0x0161, B:68:0x017c, B:73:0x018d, B:75:0x0193, B:76:0x0197, B:65:0x0173), top: B:191:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:22:0x0088, B:24:0x0093, B:26:0x0099, B:28:0x009f, B:30:0x00a7, B:32:0x00ad, B:34:0x00b3, B:35:0x00b8, B:37:0x00be, B:39:0x00cf, B:40:0x00d8, B:42:0x012a, B:44:0x0134, B:49:0x0142, B:57:0x0158, B:60:0x015e, B:61:0x0161, B:68:0x017c, B:73:0x018d, B:75:0x0193, B:76:0x0197, B:65:0x0173), top: B:191:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x012a A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:22:0x0088, B:24:0x0093, B:26:0x0099, B:28:0x009f, B:30:0x00a7, B:32:0x00ad, B:34:0x00b3, B:35:0x00b8, B:37:0x00be, B:39:0x00cf, B:40:0x00d8, B:42:0x012a, B:44:0x0134, B:49:0x0142, B:57:0x0158, B:60:0x015e, B:61:0x0161, B:68:0x017c, B:73:0x018d, B:75:0x0193, B:76:0x0197, B:65:0x0173), top: B:191:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0134 A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:22:0x0088, B:24:0x0093, B:26:0x0099, B:28:0x009f, B:30:0x00a7, B:32:0x00ad, B:34:0x00b3, B:35:0x00b8, B:37:0x00be, B:39:0x00cf, B:40:0x00d8, B:42:0x012a, B:44:0x0134, B:49:0x0142, B:57:0x0158, B:60:0x015e, B:61:0x0161, B:68:0x017c, B:73:0x018d, B:75:0x0193, B:76:0x0197, B:65:0x0173), top: B:191:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x013f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0141  */
    /* JADX WARN: Code duplicated, block: B:51:0x014e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0150  */
    /* JADX WARN: Code duplicated, block: B:54:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0155  */
    /* JADX WARN: Code duplicated, block: B:57:0x0158 A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:22:0x0088, B:24:0x0093, B:26:0x0099, B:28:0x009f, B:30:0x00a7, B:32:0x00ad, B:34:0x00b3, B:35:0x00b8, B:37:0x00be, B:39:0x00cf, B:40:0x00d8, B:42:0x012a, B:44:0x0134, B:49:0x0142, B:57:0x0158, B:60:0x015e, B:61:0x0161, B:68:0x017c, B:73:0x018d, B:75:0x0193, B:76:0x0197, B:65:0x0173), top: B:191:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x015e A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:22:0x0088, B:24:0x0093, B:26:0x0099, B:28:0x009f, B:30:0x00a7, B:32:0x00ad, B:34:0x00b3, B:35:0x00b8, B:37:0x00be, B:39:0x00cf, B:40:0x00d8, B:42:0x012a, B:44:0x0134, B:49:0x0142, B:57:0x0158, B:60:0x015e, B:61:0x0161, B:68:0x017c, B:73:0x018d, B:75:0x0193, B:76:0x0197, B:65:0x0173), top: B:191:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0170  */
    /* JADX WARN: Code duplicated, block: B:64:0x0171  */
    /* JADX WARN: Code duplicated, block: B:65:0x0173 A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:22:0x0088, B:24:0x0093, B:26:0x0099, B:28:0x009f, B:30:0x00a7, B:32:0x00ad, B:34:0x00b3, B:35:0x00b8, B:37:0x00be, B:39:0x00cf, B:40:0x00d8, B:42:0x012a, B:44:0x0134, B:49:0x0142, B:57:0x0158, B:60:0x015e, B:61:0x0161, B:68:0x017c, B:73:0x018d, B:75:0x0193, B:76:0x0197, B:65:0x0173), top: B:191:0x0088 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x017b  */
    /* JADX WARN: Code duplicated, block: B:73:0x018d A[Catch: Exception -> 0x01ac, TRY_ENTER, TryCatch #0 {Exception -> 0x01ac, blocks: (B:22:0x0088, B:24:0x0093, B:26:0x0099, B:28:0x009f, B:30:0x00a7, B:32:0x00ad, B:34:0x00b3, B:35:0x00b8, B:37:0x00be, B:39:0x00cf, B:40:0x00d8, B:42:0x012a, B:44:0x0134, B:49:0x0142, B:57:0x0158, B:60:0x015e, B:61:0x0161, B:68:0x017c, B:73:0x018d, B:75:0x0193, B:76:0x0197, B:65:0x0173), top: B:191:0x0088 }] */
    public final Bundle ivfTYNl(Context context, CJRRechargeCart cJRRechargeCart, boolean z10, boolean z11) {
        boolean z12;
        String string;
        String promoFailureText;
        String string2;
        String string3;
        String string4;
        String string5;
        ErrorInfo errorInfo;
        JSONObject jSONObject;
        ErrorDesc errorDesc;
        String errorTitle;
        String errorInfo2;
        JSONObject jSONObject2;
        int length;
        int i10;
        boolean z13;
        int i11;
        boolean z14;
        Bundle bundle = new Bundle();
        if ((cJRRechargeCart != null ? cJRRechargeCart.getCart() : null) != null) {
            ArrayList<CJRCartProduct> cartItems = cJRRechargeCart.getCart().getCartItems();
            String errorInfo3 = cJRRechargeCart.getCart().getErrorInfo();
            String str = "";
            if (errorInfo3 != null && !StringsKt.isBlank(errorInfo3)) {
                bundle.putString("extra.show.error.info", cJRRechargeCart.getCart().getErrorInfo());
                try {
                    Object objFromJson = new Gson().fromJson(cJRRechargeCart.getCart().getErrorInfo(), (Class<Object>) ErrorInfo.class);
                    Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type net.one97.paytm.recharge.model.ErrorInfo");
                    errorInfo = (ErrorInfo) objFromJson;
                } catch (Exception unused) {
                    errorInfo = null;
                }
                if (errorInfo != null) {
                    try {
                        String json = new Gson().toJson(cJRRechargeCart.getCart().getCartItems().get(0).getMetaDataResponse());
                        jSONObject = json != null ? new JSONObject(json) : null;
                    } catch (Exception unused2) {
                    }
                    try {
                        bundle.putString("extra.error.category.message.code", errorInfo.getErrorMessageCategoryCode());
                        if (jSONObject != null && jSONObject.has("doNotBlockOnValidate") && jSONObject.getInt("doNotBlockOnValidate") == 1) {
                            ErrorDesc errorDesc2 = errorInfo.getErrorDesc();
                            if ("Action_ProceedOnValidationBlock".equals(errorDesc2 != null ? errorDesc2.getButtonAction() : null)) {
                                bundle.putBoolean("extra.has.error", false);
                            } else if (errorInfo.getErrorDesc() != null) {
                                errorDesc = errorInfo.getErrorDesc();
                                Intrinsics.checkNotNull(errorDesc);
                                if (net.one97.paytm.nativesdk.ExtensionsKt.isNotNullNotEmpty(errorDesc.getCtaList())) {
                                    bundle.putSerializable("extra.error.ctaList", errorDesc.getCtaList());
                                }
                                bundle.putString("extra.error.title", errorDesc.getHeading());
                                bundle.putString("extra.error.msg", errorDesc.getMessage());
                                bundle.putString("extra.error.code", cJRRechargeCart.getCart().getErrorCode());
                                bundle.putString("extra.error.action.btn.label", errorDesc.getButtonText());
                                bundle.putString("extra.error.action.btn", errorDesc.getButtonAction());
                                bundle.putInt("extra.error.message.code", errorInfo.getErrorCode());
                                bundle.putBoolean("extra.show.error.info.dialog", true);
                                bundle.putBoolean("extra.has.error", true);
                                Boolean isDismissible = errorDesc.getIsDismissible();
                                Intrinsics.checkNotNullExpressionValue(isDismissible, "getIsDismissible(...)");
                                bundle.putBoolean("extra.error.dialog.dismissible", isDismissible.booleanValue());
                            } else if (z10) {
                                errorTitle = cJRRechargeCart.getCart().getErrorTitle();
                                if (errorTitle != null) {
                                    length = errorTitle.length() - 1;
                                    i10 = 0;
                                    z13 = false;
                                    while (i10 <= length) {
                                        if (z13) {
                                            i11 = length;
                                        } else {
                                            i11 = i10;
                                        }
                                        if (Intrinsics.compare((int) errorTitle.charAt(i11), 32) <= 0) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z13) {
                                            if (!z14) {
                                                break;
                                                break;
                                            }
                                            length--;
                                        } else if (z14) {
                                            i10++;
                                        } else {
                                            z13 = true;
                                        }
                                    }
                                    if (errorTitle.subSequence(i10, length + 1).toString().length() <= 0) {
                                        if (context != null) {
                                            errorTitle = "";
                                        } else {
                                            errorTitle = "";
                                        }
                                    }
                                } else if (context != null) {
                                    errorTitle = "";
                                } else {
                                    errorTitle = "";
                                }
                                errorInfo2 = cJRRechargeCart.getCart().getErrorInfo();
                                jSONObject2 = new JSONObject(errorInfo2);
                                if (jSONObject2 != null) {
                                    errorInfo2 = jSONObject2.optString("message");
                                }
                                bundle.putString("extra.error.title", errorTitle);
                                bundle.putString("extra.error.msg", errorInfo2);
                                bundle.putString("extra.error.code", cJRRechargeCart.getCart().getErrorCode());
                                bundle.putBoolean("extra.has.error", true);
                            }
                        } else if (errorInfo.getErrorDesc() != null) {
                            errorDesc = errorInfo.getErrorDesc();
                            Intrinsics.checkNotNull(errorDesc);
                            if (net.one97.paytm.nativesdk.ExtensionsKt.isNotNullNotEmpty(errorDesc.getCtaList())) {
                                bundle.putSerializable("extra.error.ctaList", errorDesc.getCtaList());
                            }
                            bundle.putString("extra.error.title", errorDesc.getHeading());
                            bundle.putString("extra.error.msg", errorDesc.getMessage());
                            bundle.putString("extra.error.code", cJRRechargeCart.getCart().getErrorCode());
                            bundle.putString("extra.error.action.btn.label", errorDesc.getButtonText());
                            bundle.putString("extra.error.action.btn", errorDesc.getButtonAction());
                            bundle.putInt("extra.error.message.code", errorInfo.getErrorCode());
                            bundle.putBoolean("extra.show.error.info.dialog", true);
                            bundle.putBoolean("extra.has.error", true);
                            Boolean isDismissible2 = errorDesc.getIsDismissible();
                            Intrinsics.checkNotNullExpressionValue(isDismissible2, "getIsDismissible(...)");
                            bundle.putBoolean("extra.error.dialog.dismissible", isDismissible2.booleanValue());
                        } else if (z10) {
                            errorTitle = cJRRechargeCart.getCart().getErrorTitle();
                            if (errorTitle != null) {
                                length = errorTitle.length() - 1;
                                i10 = 0;
                                z13 = false;
                                while (i10 <= length) {
                                    if (z13) {
                                        i11 = i10;
                                    } else {
                                        i11 = length;
                                    }
                                    if (Intrinsics.compare((int) errorTitle.charAt(i11), 32) <= 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z13) {
                                        if (z14) {
                                            z13 = true;
                                        } else {
                                            i10++;
                                        }
                                    } else {
                                        if (!z14) {
                                            break;
                                        }
                                        length--;
                                    }
                                }
                                if (errorTitle.subSequence(i10, length + 1).toString().length() <= 0) {
                                    if (context != null || (errorTitle = context.getString(net.one97.paytm.recharge.Gyx10a.unable_to_proceed)) == null) {
                                        errorTitle = "";
                                    }
                                }
                            } else if (context != null) {
                                errorTitle = "";
                            } else {
                                errorTitle = "";
                            }
                            errorInfo2 = cJRRechargeCart.getCart().getErrorInfo();
                            try {
                                jSONObject2 = new JSONObject(errorInfo2);
                            } catch (Exception unused3) {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 != null && jSONObject2.has("message")) {
                                errorInfo2 = jSONObject2.optString("message");
                            }
                            bundle.putString("extra.error.title", errorTitle);
                            bundle.putString("extra.error.msg", errorInfo2);
                            bundle.putString("extra.error.code", cJRRechargeCart.getCart().getErrorCode());
                            bundle.putBoolean("extra.has.error", true);
                        }
                        return bundle;
                    } catch (Exception unused4) {
                    }
                } else if (z10) {
                    errorTitle = cJRRechargeCart.getCart().getErrorTitle();
                    if (errorTitle != null) {
                        length = errorTitle.length() - 1;
                        i10 = 0;
                        z13 = false;
                        while (i10 <= length) {
                            if (z13) {
                                i11 = i10;
                            } else {
                                i11 = length;
                            }
                            if (Intrinsics.compare((int) errorTitle.charAt(i11), 32) <= 0) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (z13) {
                                if (z14) {
                                    z13 = true;
                                } else {
                                    i10++;
                                }
                            } else {
                                if (!z14) {
                                    break;
                                    break;
                                }
                                length--;
                            }
                        }
                        if (errorTitle.subSequence(i10, length + 1).toString().length() <= 0) {
                            if (context != null) {
                                errorTitle = "";
                            } else {
                                errorTitle = "";
                            }
                        }
                    } else if (context != null) {
                        errorTitle = "";
                    } else {
                        errorTitle = "";
                    }
                    errorInfo2 = cJRRechargeCart.getCart().getErrorInfo();
                    jSONObject2 = new JSONObject(errorInfo2);
                    if (jSONObject2 != null) {
                        errorInfo2 = jSONObject2.optString("message");
                    }
                    bundle.putString("extra.error.title", errorTitle);
                    bundle.putString("extra.error.msg", errorInfo2);
                    bundle.putString("extra.error.code", cJRRechargeCart.getCart().getErrorCode());
                    bundle.putBoolean("extra.has.error", true);
                    return bundle;
                }
            }
            if (cartItems != null && (!cartItems.isEmpty())) {
                Iterator<CJRCartProduct> it2 = cartItems.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    CJRCartProduct next = it2.next();
                    if (next.getError() != null) {
                        if (!TextUtils.isEmpty(next.getError()) && (StringsKt.equals("CT_CP_4001", next.getError(), true) || StringsKt.equals("CT_CP_4010", next.getError(), true))) {
                            if (context == null || (string4 = context.getString(net.one97.paytm.recharge.Gyx10a.title_msg_for_deals)) == null) {
                                string4 = "";
                            }
                            if (context != null && (string5 = context.getString(net.one97.paytm.recharge.Gyx10a.error_msg_for_deals)) != null) {
                                str = string5;
                            }
                            bundle.putString("extra.error.title", string4);
                            bundle.putString("extra.error.msg", str);
                            bundle.putString("extra.error.code", next.getError());
                            bundle.putBoolean("extra.has.error", true);
                            return bundle;
                        }
                        String errorTitle2 = next.getErrorTitle();
                        if (errorTitle2 != null) {
                            int length2 = errorTitle2.length() - 1;
                            int i12 = 0;
                            boolean z15 = false;
                            while (i12 <= length2) {
                                boolean z16 = Intrinsics.compare((int) errorTitle2.charAt(!z15 ? i12 : length2), 32) <= 0;
                                if (z15) {
                                    if (!z16) {
                                        break;
                                    }
                                    length2--;
                                } else if (z16) {
                                    i12++;
                                } else {
                                    z15 = true;
                                }
                            }
                            if (errorTitle2.subSequence(i12, length2 + 1).toString().length() > 0) {
                                str = errorTitle2;
                            } else if (context != null && (string3 = context.getString(net.one97.paytm.recharge.Gyx10a.unable_to_proceed)) != null) {
                                str = string3;
                            }
                        } else if (context != null) {
                            str = string3;
                        }
                        bundle.putString("extra.error.title", str);
                        bundle.putString("extra.error.msg", next.getError());
                        bundle.putString("extra.error.code", next.getErrorCode());
                        bundle.putBoolean("extra.has.error", true);
                        return bundle;
                    }
                }
            }
            if (cJRRechargeCart.getCart().getError() != null) {
                String errorTitle3 = cJRRechargeCart.getCart().getErrorTitle();
                if (errorTitle3 != null) {
                    int length3 = errorTitle3.length() - 1;
                    int i13 = 0;
                    boolean z17 = false;
                    while (i13 <= length3) {
                        boolean z18 = Intrinsics.compare((int) errorTitle3.charAt(!z17 ? i13 : length3), 32) <= 0;
                        if (z17) {
                            if (!z18) {
                                break;
                            }
                            length3--;
                        } else if (z18) {
                            i13++;
                        } else {
                            z17 = true;
                        }
                    }
                    if (errorTitle3.subSequence(i13, length3 + 1).toString().length() > 0) {
                        str = errorTitle3;
                    } else if (context != null && (string2 = context.getString(net.one97.paytm.recharge.Gyx10a.unable_to_proceed)) != null) {
                        str = string2;
                    }
                } else if (context != null) {
                    str = string2;
                }
                bundle.putString("extra.error.title", str);
                bundle.putString("extra.error.msg", cJRRechargeCart.getCart().getError());
                bundle.putString("extra.error.code", cJRRechargeCart.getCart().getErrorCode());
                bundle.putBoolean("extra.has.error", true);
                return bundle;
            }
            if (z11) {
                CJRCart cart = cJRRechargeCart.getCart();
                if ((cart != null ? cart.getPromoFailureText() : null) != null) {
                    CJRCart cart2 = cJRRechargeCart.getCart();
                    if (StringsKt.equals(cart2 != null ? cart2.getPromoStatus() : null, "failure", true)) {
                        if (context == null || (string = context.getString(net.one97.paytm.recharge.Gyx10a.msg_invalid_recharge_promo_code)) == null) {
                            string = "";
                        }
                        bundle.putString("extra.error.title", string);
                        CJRCart cart3 = cJRRechargeCart.getCart();
                        if (cart3 != null && (promoFailureText = cart3.getPromoFailureText()) != null) {
                            str = promoFailureText;
                        }
                        bundle.putString("extra.error.msg", str);
                        bundle.putBoolean("extra.has.error", true);
                        return bundle;
                    }
                }
            }
            z12 = false;
        } else {
            z12 = false;
        }
        bundle.putBoolean("extra.has.error", z12);
        return bundle;
    }

    public final void jdF33N(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), i10);
    }

    public final int qLLw0g(View view, Context context) {
        WindowInsets rootWindowInsets;
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numValueOf = null;
        if (Build.VERSION.SDK_INT >= 35) {
            Insets insets = (view == null || (rootWindowInsets = view.getRootWindowInsets()) == null) ? null : rootWindowInsets.getInsets(HTDmd.VI3TfJlk.oZ7qYn() | HTDmd.VI3TfJlk.aXYSYCVY());
            CJRRechargeUtilities.INSTANCE.debugLog("modifyToolbar: Insets - " + (insets != null ? insets.top : 0) + " & " + (insets != null ? insets.bottom : 0) + " & " + (insets != null ? insets.left : 0) + " & " + (insets != null ? insets.right : 0));
            if (insets != null) {
                numValueOf = Integer.valueOf(insets.top);
            }
        }
        return numValueOf != null ? numValueOf.intValue() : p497q7.Lx1jI.vBYu1(context);
    }

    public final String rjljd6i(JSONObject jsonCart) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonCart, "jsonCart");
        JSONArray jSONArrayOptJSONArray = jsonCart.optJSONArray("cart_items");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                JSONObject jSONObject = (JSONObject) (jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.opt("configuration") : null);
                if (jSONObject != null && jSONObject.opt(Qq2TyU2J.aXYSYCVY) != null) {
                    Object obj = jSONObject.get(Qq2TyU2J.aXYSYCVY);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    return (String) obj;
                }
            }
        }
        return null;
    }

    public final boolean rtsRj(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return StringsKt.equals(q7.SFMiYa.RFQ3AA8.RESELLER.toString(), p497q7.Lx1jI.eS7gMnr(context), true);
    }

    public final void wtGiK9b(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i10;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void z3luKc(Context context, p451om.N1vNRFSd n1vNRFSd, p451om.MY3jR mY3jR, String str, String str2) {
        f4bPf(this, context, n1vNRFSd, mY3jR, str, str2, false, null, null, null, false, ConstantsKt.MINIMUM_BLOCK_SIZE, null);
    }

    public final AXWzg4r zPJpxWz() {
        return null;
    }

    public static final boolean oyaOvpOs(Context context, String str) {
        try {
            Object objFromJson = new Gson().fromJson(GTMLoader.eszJ2B0a.rCZ0V(), (Class<Object>) HashMap.class);
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            HashMap map = (HashMap) objFromJson;
            if (StringsKt.equals("release", vCeOCsg.DFhArQByKxYUWx, true)) {
                map.put("131865", "8.13.4");
            }
            return !TextUtils.isEmpty(str) && map.containsKey(str) && AL02fFI.nyeBEo((String) map.get(str), context);
        } catch (Exception e10) {
            e10.getMessage();
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            aAnYcstRtsRj.jAM6dcNA(lLImZ.JHSb);
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.q1ORKN("UI_DISTORT");
            }
            eszJ2B0a.eImdmIyv(aAnYcstRtsRj, e10);
            return false;
        }
    }

    public static final void sMxPLer(Context context, String rechargeNumber, String productId, String operator, String brandImage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(brandImage, "brandImage");
        CJRRechargeUtilities.INSTANCE.launchDeeplink(context, "paytmmp://automatic-h5?url=" + GTMLoader.eszJ2B0a.egsKh() + "&recharge_number=" + rechargeNumber + zkhTrzmEWKTQ.xPjeDCdOhVid + productId + "&operator_display_label=" + operator + "&brandImage=" + brandImage, new CJRHomePageItem());
    }
}
