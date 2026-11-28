package net.one97.paytm.recharge.common.utils;

import android.text.TextUtils;
import com.google.gson.Gson;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.shopping.CJRAddress;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.recharge.model.CJRCheckoutRequestModel;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class YcaGN {
    public static final YcaGN eszJ2B0a = new YcaGN();

    public static /* synthetic */ CJRCheckoutRequestModel eLbhX59K(YcaGN ycaGN, CJRRechargeCart cJRRechargeCart, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return ycaGN.aXYSYCVY(cJRRechargeCart, str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01be  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c6 A[Catch: Exception -> 0x01cc, TRY_LEAVE, TryCatch #0 {Exception -> 0x01cc, blocks: (B:102:0x01c0, B:104:0x01c6), top: B:114:0x01c0 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x013d A[Catch: Exception -> 0x00b4, TryCatch #2 {Exception -> 0x00b4, blocks: (B:18:0x0048, B:20:0x004e, B:22:0x0076, B:23:0x007e, B:25:0x0084, B:27:0x008c, B:29:0x0094, B:42:0x00bc, B:43:0x00c8, B:45:0x00d0, B:47:0x00da, B:49:0x00e0, B:51:0x00f3, B:53:0x00fe, B:54:0x0101, B:56:0x010c, B:58:0x011f, B:59:0x0129, B:61:0x0130, B:63:0x013d, B:65:0x0143, B:67:0x0149, B:69:0x014f, B:71:0x0155, B:72:0x0159, B:74:0x015f, B:76:0x0170, B:81:0x017e, B:77:0x0173, B:78:0x017a, B:82:0x0187, B:84:0x018d, B:86:0x0193, B:88:0x0199, B:90:0x019f, B:92:0x01a7, B:94:0x01ad, B:95:0x01b0, B:97:0x01b6), top: B:118:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x0149 A[Catch: Exception -> 0x00b4, TryCatch #2 {Exception -> 0x00b4, blocks: (B:18:0x0048, B:20:0x004e, B:22:0x0076, B:23:0x007e, B:25:0x0084, B:27:0x008c, B:29:0x0094, B:42:0x00bc, B:43:0x00c8, B:45:0x00d0, B:47:0x00da, B:49:0x00e0, B:51:0x00f3, B:53:0x00fe, B:54:0x0101, B:56:0x010c, B:58:0x011f, B:59:0x0129, B:61:0x0130, B:63:0x013d, B:65:0x0143, B:67:0x0149, B:69:0x014f, B:71:0x0155, B:72:0x0159, B:74:0x015f, B:76:0x0170, B:81:0x017e, B:77:0x0173, B:78:0x017a, B:82:0x0187, B:84:0x018d, B:86:0x0193, B:88:0x0199, B:90:0x019f, B:92:0x01a7, B:94:0x01ad, B:95:0x01b0, B:97:0x01b6), top: B:118:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x017b  */
    /* JADX WARN: Code duplicated, block: B:81:0x017e A[Catch: Exception -> 0x00b4, TryCatch #2 {Exception -> 0x00b4, blocks: (B:18:0x0048, B:20:0x004e, B:22:0x0076, B:23:0x007e, B:25:0x0084, B:27:0x008c, B:29:0x0094, B:42:0x00bc, B:43:0x00c8, B:45:0x00d0, B:47:0x00da, B:49:0x00e0, B:51:0x00f3, B:53:0x00fe, B:54:0x0101, B:56:0x010c, B:58:0x011f, B:59:0x0129, B:61:0x0130, B:63:0x013d, B:65:0x0143, B:67:0x0149, B:69:0x014f, B:71:0x0155, B:72:0x0159, B:74:0x015f, B:76:0x0170, B:81:0x017e, B:77:0x0173, B:78:0x017a, B:82:0x0187, B:84:0x018d, B:86:0x0193, B:88:0x0199, B:90:0x019f, B:92:0x01a7, B:94:0x01ad, B:95:0x01b0, B:97:0x01b6), top: B:118:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x018d A[Catch: Exception -> 0x00b4, TryCatch #2 {Exception -> 0x00b4, blocks: (B:18:0x0048, B:20:0x004e, B:22:0x0076, B:23:0x007e, B:25:0x0084, B:27:0x008c, B:29:0x0094, B:42:0x00bc, B:43:0x00c8, B:45:0x00d0, B:47:0x00da, B:49:0x00e0, B:51:0x00f3, B:53:0x00fe, B:54:0x0101, B:56:0x010c, B:58:0x011f, B:59:0x0129, B:61:0x0130, B:63:0x013d, B:65:0x0143, B:67:0x0149, B:69:0x014f, B:71:0x0155, B:72:0x0159, B:74:0x015f, B:76:0x0170, B:81:0x017e, B:77:0x0173, B:78:0x017a, B:82:0x0187, B:84:0x018d, B:86:0x0193, B:88:0x0199, B:90:0x019f, B:92:0x01a7, B:94:0x01ad, B:95:0x01b0, B:97:0x01b6), top: B:118:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0193 A[Catch: Exception -> 0x00b4, TryCatch #2 {Exception -> 0x00b4, blocks: (B:18:0x0048, B:20:0x004e, B:22:0x0076, B:23:0x007e, B:25:0x0084, B:27:0x008c, B:29:0x0094, B:42:0x00bc, B:43:0x00c8, B:45:0x00d0, B:47:0x00da, B:49:0x00e0, B:51:0x00f3, B:53:0x00fe, B:54:0x0101, B:56:0x010c, B:58:0x011f, B:59:0x0129, B:61:0x0130, B:63:0x013d, B:65:0x0143, B:67:0x0149, B:69:0x014f, B:71:0x0155, B:72:0x0159, B:74:0x015f, B:76:0x0170, B:81:0x017e, B:77:0x0173, B:78:0x017a, B:82:0x0187, B:84:0x018d, B:86:0x0193, B:88:0x0199, B:90:0x019f, B:92:0x01a7, B:94:0x01ad, B:95:0x01b0, B:97:0x01b6), top: B:118:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0198  */
    /* JADX WARN: Code duplicated, block: B:90:0x019f A[Catch: Exception -> 0x00b4, TryCatch #2 {Exception -> 0x00b4, blocks: (B:18:0x0048, B:20:0x004e, B:22:0x0076, B:23:0x007e, B:25:0x0084, B:27:0x008c, B:29:0x0094, B:42:0x00bc, B:43:0x00c8, B:45:0x00d0, B:47:0x00da, B:49:0x00e0, B:51:0x00f3, B:53:0x00fe, B:54:0x0101, B:56:0x010c, B:58:0x011f, B:59:0x0129, B:61:0x0130, B:63:0x013d, B:65:0x0143, B:67:0x0149, B:69:0x014f, B:71:0x0155, B:72:0x0159, B:74:0x015f, B:76:0x0170, B:81:0x017e, B:77:0x0173, B:78:0x017a, B:82:0x0187, B:84:0x018d, B:86:0x0193, B:88:0x0199, B:90:0x019f, B:92:0x01a7, B:94:0x01ad, B:95:0x01b0, B:97:0x01b6), top: B:118:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01a7 A[Catch: Exception -> 0x00b4, TryCatch #2 {Exception -> 0x00b4, blocks: (B:18:0x0048, B:20:0x004e, B:22:0x0076, B:23:0x007e, B:25:0x0084, B:27:0x008c, B:29:0x0094, B:42:0x00bc, B:43:0x00c8, B:45:0x00d0, B:47:0x00da, B:49:0x00e0, B:51:0x00f3, B:53:0x00fe, B:54:0x0101, B:56:0x010c, B:58:0x011f, B:59:0x0129, B:61:0x0130, B:63:0x013d, B:65:0x0143, B:67:0x0149, B:69:0x014f, B:71:0x0155, B:72:0x0159, B:74:0x015f, B:76:0x0170, B:81:0x017e, B:77:0x0173, B:78:0x017a, B:82:0x0187, B:84:0x018d, B:86:0x0193, B:88:0x0199, B:90:0x019f, B:92:0x01a7, B:94:0x01ad, B:95:0x01b0, B:97:0x01b6), top: B:118:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b6 A[Catch: Exception -> 0x00b4, TRY_LEAVE, TryCatch #2 {Exception -> 0x00b4, blocks: (B:18:0x0048, B:20:0x004e, B:22:0x0076, B:23:0x007e, B:25:0x0084, B:27:0x008c, B:29:0x0094, B:42:0x00bc, B:43:0x00c8, B:45:0x00d0, B:47:0x00da, B:49:0x00e0, B:51:0x00f3, B:53:0x00fe, B:54:0x0101, B:56:0x010c, B:58:0x011f, B:59:0x0129, B:61:0x0130, B:63:0x013d, B:65:0x0143, B:67:0x0149, B:69:0x014f, B:71:0x0155, B:72:0x0159, B:74:0x015f, B:76:0x0170, B:81:0x017e, B:77:0x0173, B:78:0x017a, B:82:0x0187, B:84:0x018d, B:86:0x0193, B:88:0x0199, B:90:0x019f, B:92:0x01a7, B:94:0x01ad, B:95:0x01b0, B:97:0x01b6), top: B:118:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01bb  */
    public final CJRCheckoutRequestModel aXYSYCVY(CJRRechargeCart rechargeCart, String str, String str2) throws UnsupportedEncodingException {
        String str3;
        String strEncode;
        String str4;
        CJRCart cart;
        String str5;
        CJRCart cart2;
        CJRAddress address;
        Object objEszJ2B0a;
        CJRCart cart3;
        String paymentMethod;
        CJRCart cart4;
        Object paymentMethod2;
        CJRCart cart5;
        CJRCartProduct cJRCartProduct;
        ArrayList<CJRCartProduct> cartItems;
        Object next;
        Intrinsics.checkNotNullParameter(rechargeCart, "rechargeCart");
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            CJRCart cart6 = rechargeCart.getCart();
            if (cart6 != null) {
                try {
                    ArrayList<CJRCartProduct> cartItems2 = cart6.getCartItems();
                    if (cartItems2 == null || !(!cartItems2.isEmpty())) {
                        str4 = null;
                        strEncode = null;
                    } else {
                        CJRCart cart7 = rechargeCart.getCart();
                        ArrayList<CJRCartProduct> cartItems3 = cart7 != null ? cart7.getCartItems() : null;
                        Intrinsics.checkNotNull(cartItems3);
                        Iterator<CJRCartProduct> it2 = cartItems3.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        str4 = null;
                        strEncode = null;
                        while (it2.hasNext()) {
                            try {
                                CJRCartProduct next2 = it2.next();
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("product_id", next2.getProductId());
                                jSONObject2.put("qty", next2.getQuantity());
                                Map<String, String> configurationList = next2.getConfigurationList();
                                JSONObject jSONObject3 = new JSONObject();
                                if (configurationList != null) {
                                    for (String str6 : configurationList.keySet()) {
                                        if (str6 != null && StringsKt.equals(str6, "recharge_number", true)) {
                                            String str7 = configurationList.get(str6);
                                            try {
                                                if (!TextUtils.isEmpty(str)) {
                                                    strEncode = URLEncoder.encode(str, "UTF-8");
                                                }
                                                str4 = str7;
                                            } catch (Exception e10) {
                                                e = e10;
                                                str3 = str7;
                                                e.getMessage();
                                                str4 = str3;
                                                return new CJRCheckoutRequestModel(jSONObject, str4, strEncode);
                                            }
                                        }
                                        jSONObject3.put(str6, String.valueOf(configurationList.get(str6)));
                                    }
                                }
                                if (!TextUtils.isEmpty(str2)) {
                                    jSONObject2.put("bank_promocode", str2);
                                }
                                if (next2.getMetaDataResponse() != null) {
                                    String json = new Gson().toJson(next2.getMetaDataResponse());
                                    if (!TextUtils.isEmpty(json) && new JSONObject(json).has("is_subscribe")) {
                                        jSONObject2.put("is_subscribe", true);
                                    }
                                }
                                jSONObject2.put("configuration", jSONObject3);
                                if (next2.getMetaDataResponse() != null) {
                                    String json2 = new Gson().toJson(next2.getMetaDataResponse());
                                    if (!TextUtils.isEmpty(json2)) {
                                        jSONObject2.put("meta_data", new JSONObject(json2));
                                    }
                                }
                                jSONArray.put(jSONObject2);
                            } catch (Exception e11) {
                                e = e11;
                                str3 = str4;
                                e.getMessage();
                                str4 = str3;
                                return new CJRCheckoutRequestModel(jSONObject, str4, strEncode);
                            }
                        }
                    }
                    jSONObject.put("cart_items", jSONArray);
                    cart = rechargeCart.getCart();
                    if (cart != null) {
                        str5 = cart.getmPromoStatus();
                    } else {
                        str5 = null;
                    }
                    if (StringsKt.equals("SUCCESS", str5, true)) {
                        cart5 = rechargeCart.getCart();
                        if (cart5 != null || (cartItems = cart5.getCartItems()) == null) {
                            cJRCartProduct = null;
                        } else {
                            Iterator<T> it3 = cartItems.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                }
                                next = it3.next();
                            } while (TextUtils.isEmpty(((CJRCartProduct) next).getPromoCode()));
                            cJRCartProduct = (CJRCartProduct) next;
                        }
                        if (cJRCartProduct != null) {
                            jSONObject.put("promocode", cJRCartProduct.getPromoCode());
                        }
                    }
                    if (rechargeCart.getCart() != null) {
                        cart3 = rechargeCart.getCart();
                        if (cart3 != null) {
                            paymentMethod = cart3.getPaymentMethod();
                        } else {
                            paymentMethod = null;
                        }
                        if (!TextUtils.isEmpty(paymentMethod)) {
                            cart4 = rechargeCart.getCart();
                            if (cart4 != null) {
                                paymentMethod2 = cart4.getPaymentMethod();
                            } else {
                                paymentMethod2 = null;
                            }
                            jSONObject.put(p497q7.SFMiYa.KEY_VALIDATION_PAYMENT_METHOD, paymentMethod2);
                        }
                    }
                    cart2 = rechargeCart.getCart();
                    if (cart2 != null) {
                        address = cart2.getAddress();
                    } else {
                        address = null;
                    }
                    if (address != null) {
                        try {
                            objEszJ2B0a = eszJ2B0a(address);
                            if (objEszJ2B0a != null) {
                                jSONObject.put("address", objEszJ2B0a);
                            }
                        } catch (Exception e12) {
                            e = e12;
                            str3 = str4;
                            e.getMessage();
                            str4 = str3;
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    str3 = null;
                    strEncode = null;
                }
            } else {
                str4 = null;
                strEncode = null;
                jSONObject.put("cart_items", jSONArray);
                cart = rechargeCart.getCart();
                if (cart != null) {
                    str5 = cart.getmPromoStatus();
                } else {
                    str5 = null;
                }
                if (StringsKt.equals("SUCCESS", str5, true)) {
                    cart5 = rechargeCart.getCart();
                    if (cart5 != null) {
                        cJRCartProduct = null;
                    } else {
                        cJRCartProduct = null;
                    }
                    if (cJRCartProduct != null) {
                        jSONObject.put("promocode", cJRCartProduct.getPromoCode());
                    }
                }
                if (rechargeCart.getCart() != null) {
                    cart3 = rechargeCart.getCart();
                    if (cart3 != null) {
                        paymentMethod = cart3.getPaymentMethod();
                    } else {
                        paymentMethod = null;
                    }
                    if (!TextUtils.isEmpty(paymentMethod)) {
                        cart4 = rechargeCart.getCart();
                        if (cart4 != null) {
                            paymentMethod2 = cart4.getPaymentMethod();
                        } else {
                            paymentMethod2 = null;
                        }
                        jSONObject.put(p497q7.SFMiYa.KEY_VALIDATION_PAYMENT_METHOD, paymentMethod2);
                    }
                }
                cart2 = rechargeCart.getCart();
                if (cart2 != null) {
                    address = cart2.getAddress();
                } else {
                    address = null;
                }
                if (address != null) {
                    objEszJ2B0a = eszJ2B0a(address);
                    if (objEszJ2B0a != null) {
                        jSONObject.put("address", objEszJ2B0a);
                    }
                }
            }
        } catch (Exception e14) {
            e = e14;
            str3 = null;
            strEncode = null;
        }
        return new CJRCheckoutRequestModel(jSONObject, str4, strEncode);
    }

    public final JSONObject eszJ2B0a(CJRAddress cJRAddress) {
        if (cJRAddress == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", cJRAddress.getName());
            jSONObject.put("city", cJRAddress.getCity());
            jSONObject.put("state", cJRAddress.getState());
            jSONObject.put(p497q7.SFMiYa.KEY_PIN, cJRAddress.getPin());
            jSONObject.put("mobile", cJRAddress.getMobile());
            jSONObject.put(p497q7.SFMiYa.KEY_ADDRESS_1, cJRAddress.getAddress1());
            jSONObject.put(p497q7.SFMiYa.KEY_ADDRESS_2, cJRAddress.getAddress2());
            return jSONObject;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final void ivfTYNl(CJRRechargeCart rechargeCart, CJRRechargeCart responseCart) {
        ArrayList<CJRCartProduct> cartItems;
        ArrayList<CJRCartProduct> cartItems2;
        CJRCartProduct cJRCartProduct;
        Object metaDataResponse;
        Intrinsics.checkNotNullParameter(rechargeCart, "rechargeCart");
        Intrinsics.checkNotNullParameter(responseCart, "responseCart");
        try {
            CJRCart cart = rechargeCart.getCart();
            if (cart == null || (cartItems = cart.getCartItems()) == null) {
                return;
            }
            int i10 = 0;
            for (Object obj : cartItems) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CJRCartProduct cJRCartProduct2 = (CJRCartProduct) obj;
                CJRCart cart2 = responseCart.getCart();
                if (cart2 != null && (cartItems2 = cart2.getCartItems()) != null && (cJRCartProduct = cartItems2.get(i10)) != null && (metaDataResponse = cJRCartProduct.getMetaDataResponse()) != null && cJRCartProduct2 != null) {
                    cJRCartProduct2.mMetaDataResponse = metaDataResponse;
                }
                i10 = i11;
            }
        } catch (Throwable unused) {
        }
    }

    public final void osx7Pl0E(JSONObject verifyJsonCart, CJRRechargeCart rechargeCart) {
        ArrayList<CJRCartProduct> cartItems;
        Set<Map.Entry<String, String>> setEntrySet;
        Intrinsics.checkNotNullParameter(verifyJsonCart, "verifyJsonCart");
        Intrinsics.checkNotNullParameter(rechargeCart, "rechargeCart");
        try {
            JSONArray jSONArrayOptJSONArray = verifyJsonCart.optJSONArray("cart_items");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            CJRCart cart = rechargeCart.getCart();
            if (cart != null && (cartItems = cart.getCartItems()) != null) {
                int i10 = 0;
                for (Object obj : cartItems) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    CJRCartProduct cJRCartProduct = (CJRCartProduct) obj;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("meta_data");
                    if (jSONObjectOptJSONObject2 == null) {
                        jSONObjectOptJSONObject2 = new JSONObject();
                    }
                    try {
                        String json = new Gson().toJson(cJRCartProduct.getMetaDataResponse());
                        if (JQAVH.aXYSYCVY(json)) {
                            JSONObject jSONObject = new JSONObject(json);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                jSONObjectOptJSONObject2.put(next, jSONObject.get(next));
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    jSONObjectOptJSONObject.put("meta_data", jSONObjectOptJSONObject2);
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("configuration");
                    if (jSONObjectOptJSONObject3 == null) {
                        jSONObjectOptJSONObject3 = new JSONObject();
                    }
                    Map<String, String> configurationList = cJRCartProduct.getConfigurationList();
                    if (configurationList != null && (setEntrySet = configurationList.entrySet()) != null) {
                        Iterator<T> it2 = setEntrySet.iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            jSONObjectOptJSONObject3.putOpt((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObjectOptJSONObject.put("configuration", jSONObjectOptJSONObject3);
                    jSONArrayOptJSONArray.put(i10, jSONObjectOptJSONObject);
                    i10 = i11;
                }
            }
            verifyJsonCart.put("cart_items", jSONArrayOptJSONArray);
        } catch (Throwable unused2) {
        }
    }

    public final void zDWsfFRp(CJRRechargeCart rechargeCart, CJRRechargeCart responseCart) {
        ArrayList<CJRCartProduct> cartItems;
        ArrayList<CJRCartProduct> cartItems2;
        CJRCartProduct cJRCartProduct;
        Map<String, String> configurationList;
        Map<String, String> configurationList2;
        Intrinsics.checkNotNullParameter(rechargeCart, "rechargeCart");
        Intrinsics.checkNotNullParameter(responseCart, "responseCart");
        try {
            CJRCart cart = rechargeCart.getCart();
            if (cart == null || (cartItems = cart.getCartItems()) == null) {
                return;
            }
            int i10 = 0;
            for (Object obj : cartItems) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CJRCartProduct cJRCartProduct2 = (CJRCartProduct) obj;
                CJRCart cart2 = responseCart.getCart();
                if (cart2 != null && (cartItems2 = cart2.getCartItems()) != null && (cJRCartProduct = cartItems2.get(i10)) != null && (configurationList = cJRCartProduct.getConfigurationList()) != null && cJRCartProduct2 != null && (configurationList2 = cJRCartProduct2.getConfigurationList()) != null) {
                    configurationList2.putAll(configurationList);
                }
                i10 = i11;
            }
        } catch (Throwable unused) {
        }
    }
}
