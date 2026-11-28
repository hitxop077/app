package net.one97.paytm.recharge.common.utils;

import android.app.Activity;
import android.content.Intent;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final Class aXYSYCVY(Activity activity, CJRRechargeCart cJRRechargeCart) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Class clsETQUrp = AL02fFI.eTQUrp(activity, AL02fFI.N1vNRFSd.ORDER_SUMMARY, cJRRechargeCart);
        return clsETQUrp == null ? Ql.MY3jR.eszJ2B0a.zDWsfFRp() : clsETQUrp;
    }

    public final void dUI84(Activity activity, CJRRechargePayment cJRRechargePayment, CJRRechargeCart cJRRechargeCart, Map map, Class cls, HashMap map2, Object obj) {
        ArrayList arrayListEszJ2B0a;
        CJRCartProduct cJRCartProduct;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (cJRRechargePayment == null || cJRRechargeCart == null || cJRRechargePayment.getOrderId() == null) {
            if (obj instanceof p451om.AAnYcst) {
                ZQB7k.eszJ2B0a.eTQUrp((p451om.AAnYcst) obj);
                return;
            }
            return;
        }
        if (cls == null) {
            cls = aXYSYCVY(activity, cJRRechargeCart);
        }
        Intent intent = new Intent(activity, (Class<?>) cls);
        AL02fFI.N1vNRFSd n1vNRFSd = AL02fFI.N1vNRFSd.ORDER_SUMMARY;
        AL02fFI.zDWsfFRp(intent, n1vNRFSd, cJRRechargeCart, activity);
        intent.putExtra("From", "Payment");
        intent.putExtra("order_id", cJRRechargePayment.getOrderId());
        intent.putExtra("price", cJRRechargeCart.getCart().getOrderTotal());
        CJRCart cart = cJRRechargeCart.getCart();
        String lastItemInCategoryMap = null;
        if (cart != null) {
            cart.setPaymentInstruments(null);
        }
        CJRCart cart2 = cJRRechargeCart.getCart();
        if (cart2 != null) {
            cart2.setPaymentInfo(null);
        }
        CJRCart cart3 = cJRRechargeCart.getCart();
        if (cart3 != null) {
            cart3.setVerticalFeeDisplayModel(null);
        }
        intent.putExtra(p497q7.SFMiYa.INTENT_CART, cJRRechargeCart);
        intent.putExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, false);
        if (map2 == null || map2.isEmpty()) {
            AL02fFI.zDWsfFRp(intent, n1vNRFSd, cJRRechargeCart, activity);
        } else {
            Set<Map.Entry> setEntrySet = map2.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            for (Map.Entry entry : setEntrySet) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    String str = (String) entry.getKey();
                    Object value2 = entry.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.String");
                    intent.putExtra(str, (String) value2);
                } else if (value instanceof Boolean) {
                    String str2 = (String) entry.getKey();
                    Object value3 = entry.getValue();
                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Boolean");
                    intent.putExtra(str2, ((Boolean) value3).booleanValue());
                }
            }
        }
        if (map != null && !map.isEmpty()) {
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra(p497q7.SFMiYa.RECHARGE_GA_DATA_FOR_SUMMARY, (Serializable) map);
        }
        activity.startActivity(intent);
        try {
            String strR5PETn = GTMLoader.eszJ2B0a.r5PETn();
            MY3jR mY3jR = eszJ2B0a;
            if (mY3jR.eszJ2B0a(cJRRechargeCart) == null || (arrayListEszJ2B0a = mY3jR.eszJ2B0a(cJRRechargeCart)) == null || !(!arrayListEszJ2B0a.isEmpty())) {
                return;
            }
            String strZDWsfFRp = mY3jR.zDWsfFRp(cJRRechargeCart);
            ArrayList arrayListEszJ2B0a2 = mY3jR.eszJ2B0a(cJRRechargeCart);
            if (arrayListEszJ2B0a2 != null && (cJRCartProduct = (CJRCartProduct) arrayListEszJ2B0a2.get(0)) != null) {
                lastItemInCategoryMap = cJRCartProduct.getLastItemInCategoryMap();
            }
            String str3 = lastItemInCategoryMap;
            if (strZDWsfFRp != null) {
                if (strR5PETn != null) {
                    Ql.AAnYcst.eszJ2B0a.qLLw0g(strZDWsfFRp, true, activity, strR5PETn, str3);
                }
            } else if (strR5PETn != null) {
                Ql.AAnYcst.eszJ2B0a.qLLw0g("Default", true, activity, strR5PETn, str3);
            }
        } catch (Throwable unused) {
        }
    }

    public final Class eLbhX59K(Activity activity, CJRRechargeCart cJRRechargeCart) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Class clsETQUrp = AL02fFI.eTQUrp(activity, AL02fFI.N1vNRFSd.RECHARGE_PAYMENT, cJRRechargeCart);
        return clsETQUrp == null ? Ql.MY3jR.eszJ2B0a.ivfTYNl() : clsETQUrp;
    }

    public final ArrayList eszJ2B0a(CJRRechargeCart cJRRechargeCart) {
        CJRCart cart;
        if (cJRRechargeCart == null || (cart = cJRRechargeCart.getCart()) == null) {
            return null;
        }
        return cart.getCartItems();
    }

    public final void ivfTYNl(Activity activity, String categoryWiseVerticalName, CJRRechargeCart cJRRechargeCart, Class cls, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, JSONObject jSONObject, String str8, Boolean bool2, Boolean bool3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(categoryWiseVerticalName, "categoryWiseVerticalName");
        throw new IllegalAccessError("Coupons Activity has been removed.");
    }

    public final void oZ7qYn(Activity activity, String categoryName, CJRRechargeCart cJRRechargeCart, CJRRechargePayment cJRRechargePayment, Map map, Class cls, Map map2, Object obj, boolean z10, boolean z11) {
        StringBuilder sbOsx7Pl0E;
        CJRCart cart;
        CJRCart cart2;
        CJRCart cart3;
        ArrayList<CJRCartProduct> cartItems;
        CJRCartProduct cJRCartProduct;
        Map<String, String> configurationList;
        CJRCart cart4;
        JsonObject paymentInfo;
        JsonElement jsonElement;
        ArrayList<CJRCartProduct> cartItems2;
        CJRCart cart5;
        CJRCart cart6;
        JsonObject verticalFeeDisplayModel;
        CJRCart cart7;
        CJRCart cart8;
        JsonObject paymentInfo2;
        JsonElement jsonElement2;
        CJRCart cart9;
        CJRCart cart10;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        p497q7.Lx1jI.cSLNcU("PG_TR", "Direct transaction");
        if ((cJRRechargeCart == null || (p481pm.AAnYcst.eszJ2B0a.uTIfLNK0(cJRRechargeCart.getCart().getFinalPrice()) <= 0.0d && cJRRechargePayment == null)) && (obj instanceof p451om.AAnYcst)) {
            p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
            p451om.LNd998w lNd998wRjljd6i = aAnYcst.rjljd6i();
            if (lNd998wRjljd6i != null && (sbOsx7Pl0E = lNd998wRjljd6i.osx7Pl0E()) != null) {
                sbOsx7Pl0E.append(" - In case of 100% discount Checkout response should not be null");
            }
            ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
        }
        String orderTotal = null;
        if (!z10) {
            if (p481pm.AAnYcst.eszJ2B0a.uTIfLNK0((cJRRechargeCart == null || (cart3 = cJRRechargeCart.getCart()) == null || (cartItems = cart3.getCartItems()) == null || (cJRCartProduct = cartItems.get(0)) == null || (configurationList = cJRCartProduct.getConfigurationList()) == null) ? null : configurationList.get("platform_fee")) > 0.0d) {
                if (cJRRechargeCart != null && (cart2 = cJRRechargeCart.getCart()) != null) {
                    CJRCart cart11 = cJRRechargeCart.getCart();
                    cart2.setOrderTotal(cart11 != null ? cart11.getmAggregatePrice() : null);
                }
            } else if (cJRRechargeCart != null && (cart = cJRRechargeCart.getCart()) != null) {
                CJRCart cart12 = cJRRechargeCart.getCart();
                cart.setOrderTotal(cart12 != null ? cart12.getFinalPrice() : null);
            }
        } else if (cJRRechargeCart != null && (cart10 = cJRRechargeCart.getCart()) != null) {
            CJRCart cart13 = cJRRechargeCart.getCart();
            cart10.setOrderTotal(cart13 != null ? cart13.getGrandTotalExcludingConvFee() : null);
        }
        new p360lm.GU39Hcg(activity).jdF33N(cJRRechargeCart, cJRRechargePayment);
        if (cJRRechargeCart != null && (cart9 = cJRRechargeCart.getCart()) != null) {
            cart9.setPaymentInstruments(null);
        }
        Intent intent = new Intent(activity, (Class<?>) (cls == null ? eLbhX59K(activity, cJRRechargeCart) : cls));
        if (cJRRechargePayment != null) {
            Qq2TyU2J.osx7Pl0E(cJRRechargePayment, intent);
        } else {
            Intrinsics.checkNotNull(intent.putExtra("nativeSdkEnabled", (cJRRechargeCart == null || (cart4 = cJRRechargeCart.getCart()) == null || (paymentInfo = cart4.getPaymentInfo()) == null || (jsonElement = paymentInfo.get(p497q7.SFMiYa.URL_NATIVE_WITHDRAW_KEY)) == null || jsonElement.getAsInt() != 1) ? false : true));
        }
        intent.putExtra("merchant_id", (cJRRechargeCart == null || (cart8 = cJRRechargeCart.getCart()) == null || (paymentInfo2 = cart8.getPaymentInfo()) == null || (jsonElement2 = paymentInfo2.get("mid")) == null) ? null : jsonElement2.getAsString());
        if (cJRRechargeCart != null && (cart7 = cJRRechargeCart.getCart()) != null) {
            cart7.setPaymentInfo(null);
        }
        JSONObject jSONObjectDUI84 = ItX6BnZf.eszJ2B0a.dUI84();
        AL02fFI.zDWsfFRp(intent, AL02fFI.N1vNRFSd.ORDER_SUMMARY, cJRRechargeCart, activity);
        if (jSONObjectDUI84 != null) {
            intent.putExtra("verify", jSONObjectDUI84.toString());
        }
        if (cJRRechargePayment != null) {
            intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
        }
        if (cJRRechargeCart != null && (cart6 = cJRRechargeCart.getCart()) != null && (verticalFeeDisplayModel = cart6.getVerticalFeeDisplayModel()) != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("verticalFeeDisplayModel", verticalFeeDisplayModel);
            jsonObject.addProperty("vertical_name", eszJ2B0a.zDWsfFRp(cJRRechargeCart));
            intent.putExtra("verticalAdditionalInfo", jsonObject.toString());
            cJRRechargeCart.getCart().setVerticalFeeDisplayModel(null);
        }
        if (cJRRechargeCart != null) {
            intent.putExtra(p497q7.SFMiYa.INTENT_CART, cJRRechargeCart);
        }
        intent.putExtra("IS_FROM_NEW_SCREEN", false);
        intent.putExtra(p497q7.SFMiYa.EXTRA_INTENT_STARTED_FROM_RECHARGE, true);
        intent.putExtra("vertical_name", categoryName);
        if (z10) {
            intent.putExtra(SDKConstants.IS_BANK_OFFER, true);
        }
        if (z11) {
            intent.putExtra(p497q7.SFMiYa.ENABLE_PAYTM_INVOKE, true);
            intent.putExtra("key_pay_and_subscribe_flow_enable", true);
            intent.putExtra("isOffusAppInvokeFlow", true);
        }
        if (map2 == null || map2.isEmpty()) {
            AL02fFI.zDWsfFRp(intent, AL02fFI.N1vNRFSd.RECHARGE_PAYMENT, cJRRechargeCart, activity);
        } else {
            for (Map.Entry entry : map2.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    String str = (String) entry.getKey();
                    Object value2 = entry.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.String");
                    intent.putExtra(str, (String) value2);
                } else if (value instanceof Boolean) {
                    String str2 = (String) entry.getKey();
                    Object value3 = entry.getValue();
                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Boolean");
                    intent.putExtra(str2, ((Boolean) value3).booleanValue());
                }
            }
        }
        if (cJRRechargeCart != null) {
            try {
                CJRCart cart14 = cJRRechargeCart.getCart();
                if (cart14 != null && (cartItems2 = cart14.getCartItems()) != null && (!cartItems2.isEmpty())) {
                    String strZDWsfFRp = zDWsfFRp(cJRRechargeCart);
                    CJRCart cart15 = cJRRechargeCart.getCart();
                    ArrayList<CJRCartProduct> cartItems3 = cart15 != null ? cart15.getCartItems() : null;
                    Intrinsics.checkNotNull(cartItems3);
                    String lastItemInCategoryMap = cartItems3.get(0).getLastItemInCategoryMap();
                    if (strZDWsfFRp != null) {
                        intent.putExtra("From", strZDWsfFRp);
                    } else {
                        intent.putExtra("From", "Default");
                    }
                    intent.putExtra("verticalLabel", strZDWsfFRp);
                    intent.putExtra("vertical_id", lastItemInCategoryMap);
                }
            } catch (Exception e10) {
                CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
            }
        }
        if (cJRRechargeCart != null && (cart5 = cJRRechargeCart.getCart()) != null) {
            orderTotal = cart5.getOrderTotal();
        }
        intent.putExtra("price", orderTotal);
        if (map != null && !map.isEmpty()) {
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra(p497q7.SFMiYa.RECHARGE_GA_DATA_FOR_SUMMARY, (Serializable) map);
        }
        activity.startActivity(intent);
    }

    public final String zDWsfFRp(CJRRechargeCart cJRRechargeCart) {
        CJRCartProduct cJRCartProduct;
        ArrayList arrayListEszJ2B0a = eszJ2B0a(cJRRechargeCart);
        if (arrayListEszJ2B0a == null || (cJRCartProduct = (CJRCartProduct) arrayListEszJ2B0a.get(0)) == null) {
            return null;
        }
        return cJRCartProduct.getVerticalLabel();
    }
}
