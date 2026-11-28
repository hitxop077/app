package net.one97.paytm.common.entity;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartStatus;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRRechargeCart extends IJRPaytmDataModel implements IJRDataModel {
    public static final String KEY_GROUP_DISPLAY = "groupDisplay";
    public static final String KEY_GROUP_DISPLAY_KEY = "key";
    public static final String KEY_GROUP_DISPLAY_LABEl = "label";
    public static final String KEY_GROUP_DISPLAY_VALUES = "values";
    public static final String KEY_PAYMENT_INFO = "paymentInfo";
    public static final String KEY_PAYMENT_INSTRUMENT = "payment_instruments";
    public static final String KEY_VALIDATION_ACTIONS = "actions";
    public static final String KEY_VALIDATION_CART = "cart";
    public static final String KEY_VALIDATION_CART_ITEMS = "cart_items";
    public static final String KEY_VALIDATION_DISPLAY_VALUES = "displayValues";
    public static final String KEY_VALIDATION_SERVICE_OPTIONS = "service_options";
    private static final long serialVersionUID = 1;

    @SerializedName("cart")
    private CJRCart mCart;

    @SerializedName("status")
    private CJRCartStatus mCartStatus;

    private void readObject(ObjectInputStream objectInputStream) throws JsonSyntaxException, ClassNotFoundException, IOException {
        try {
            CJRRechargeCart cJRRechargeCart = (CJRRechargeCart) new Gson().fromJson((Reader) new BufferedReader(new InputStreamReader(objectInputStream, StandardCharsets.UTF_8)), CJRRechargeCart.class);
            this.mCartStatus = cJRRechargeCart.getCartStatus();
            this.mCart = cJRRechargeCart.getCart();
        } catch (Exception unused) {
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(objectOutputStream, StandardCharsets.UTF_8));
            new Gson().toJson(this, bufferedWriter);
            bufferedWriter.flush();
        } catch (Exception unused) {
        }
    }

    public CJRCart getCart() {
        return this.mCart;
    }

    public CJRCartStatus getCartStatus() {
        return this.mCartStatus;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        new CJRRechargeCart();
        CJRRechargeCart cJRRechargeCart = (CJRRechargeCart) gson.fromJson(str, CJRRechargeCart.class);
        cJRRechargeCart.setCartJsonResponse(str);
        return cJRRechargeCart;
    }

    public void setCartJsonResponse(String str) {
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONObject("cart").getJSONArray("cart_items");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (jSONArray.getJSONObject(i10).has("service_options")) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10).getJSONObject("service_options");
                    if (jSONObject.has("actions")) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("actions");
                        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
                            setGroupDisplayKeyArray(jSONObject2, i10);
                            if (jSONObject2.has("displayValues")) {
                                this.mCart.getCartItems().get(i10).setDisplayItemIndex(i11);
                                break;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void setGroupDisplayKeyArray(JSONObject jSONObject, int i10) {
        JSONArray jSONArray;
        try {
            JSONArray jSONArray2 = jSONObject.getJSONArray("groupDisplay");
            if (jSONArray2 != null) {
                for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
                    if (jSONObject2 != null && (jSONArray = jSONObject2.getJSONArray("values")) != null && jSONArray.length() > 0) {
                        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i12);
                            this.mCart.getCartItems().get(i10).getServiceOptions().getActions().get(0).getGroupDisplay().get(i11).addToMap(jSONObject3.optString("label"), jSONObject3.optJSONArray("key").toString());
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void setmCart(CJRCart cJRCart) {
        this.mCart = cJRCart;
    }
}
