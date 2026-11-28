package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.os.Bundle;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o0000O00 {
    public o00oO0o OooO00o;
    public Context OooO0O0;
    public String OooO0o;
    public o0OOO0o OooO0o0;
    public final HashMap OooO0OO = new HashMap();
    public JSONObject OooO0Oo = null;
    public final ExecutorService OooO0oO = Executors.newSingleThreadExecutor();

    public void OooO00o(final Context context, Bundle bundle) {
        try {
            this.OooO0O0 = context;
            o00oO0o o00oo0o = new o00oO0o(bundle, context);
            this.OooO00o = o00oo0o;
            o00oo0o.OooO00o(context);
            this.OooO0o0 = new o0OOO0o(context);
            this.OooO0o = this.OooO00o.OooOO0();
            if (this.OooO00o.OooOOO0()) {
                this.OooO0oO.submit(new Runnable() { // from class: hu.AXWzg4r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.OooO0O0(context);
                    }
                });
            } else {
                OooO00o("INVALID_REQUEST");
            }
        } catch (Exception e10) {
            o000Oo0.OooO0O0(e10);
            o000Oo0.OooO0O0("ERR_INIT");
            OooO00o("TECHNICAL_ERROR");
        }
    }

    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public final void OooO0O0(Context context) {
        boolean z10;
        boolean z11;
        boolean z12;
        try {
            boolean zBooleanValue = false;
            String string = this.OooO00o.OooO0OO().getJSONObject(0).getString("subtype");
            JSONObject jSONObjectOooO0O0 = this.OooO00o.OooO0O0();
            this.OooO0Oo = this.OooO00o.OooO();
            if (!string.equals("IDENTITY")) {
                if (string.equalsIgnoreCase("SIGNATURE")) {
                    o000O000 o000o000 = new o000O000(this.OooO0O0, this.OooO00o, Boolean.TRUE);
                    if (!o000o000.OooO00o(OooOOO.OooO0Oo)) {
                        OooO00o("INVALID_REQUEST");
                        return;
                    }
                    HashMap mapOooO0O0 = o000o000.OooO0O0();
                    if (!mapOooO0O0.isEmpty()) {
                        OooO00o(mapOooO0O0, "Lite");
                        return;
                    } else {
                        o000Oo0.OooO0O0("ERR_CB_SIG_UPI");
                        OooO00o("TECHNICAL_ERROR");
                        return;
                    }
                }
                return;
            }
            if (jSONObjectOooO0O0 != null) {
                z10 = Boolean.parseBoolean(jSONObjectOooO0O0.optString("enableUserAuth", SDKConstants.FALSE));
                z11 = Boolean.parseBoolean(jSONObjectOooO0O0.optString("enableOfflineTxn", SDKConstants.FALSE));
                z12 = Boolean.parseBoolean(jSONObjectOooO0O0.optString("cid", SDKConstants.FALSE));
            } else {
                z10 = true;
                z11 = true;
                z12 = false;
            }
            if (z10) {
                zBooleanValue = o00Ooo.OooO00o(context).booleanValue();
                o000Oo0.OooO0O0("isKeyguardSecure", " = " + zBooleanValue);
            }
            if (z10 && !zBooleanValue) {
                OooO00o("INVALID_REQUEST");
                return;
            }
            if (this.OooO00o.OooOO0().equals("UPI")) {
                HashMap mapOooO00o = new o000O000(this.OooO0O0, this.OooO00o, Boolean.TRUE).OooO00o(Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12));
                if (!mapOooO00o.isEmpty()) {
                    OooO00o(mapOooO00o, "Lite");
                    return;
                } else {
                    o000Oo0.OooO0O0("ERR_CB_ID_UPI");
                    OooO00o("TECHNICAL_ERROR");
                    return;
                }
            }
            if (this.OooO00o.OooOO0().equals("ERUPEE")) {
                HashMap mapOooO00o2 = new o00000O(this.OooO0O0, this.OooO00o, true).OooO00o(Boolean.valueOf(z10), Boolean.valueOf(z11));
                if (!mapOooO00o2.isEmpty()) {
                    OooO00o(mapOooO00o2, "Token");
                } else {
                    o000Oo0.OooO0O0("ERR_CB_ID_ERUPEE");
                    OooO00o("TECHNICAL_ERROR");
                }
            }
        } catch (Exception e10) {
            o000Oo0.OooO0O0("ERR_GC_H");
            o000Oo0.OooO0O0(e10);
            if (e10 instanceof OooOo00) {
                OooO00o(((OooOo00) e10).OooO00o());
            } else {
                OooO00o("TECHNICAL_ERROR");
            }
        }
    }

    public final void OooO00o(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AddMoneyConstants.THIRD_PARTY_ERROR, str);
        this.OooO00o.OooO00o().OooO0O0().send(0, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009b A[LOOP:1: B:16:0x0095->B:18:0x009b, LOOP_END] */
    public final void OooO00o(HashMap map, String str) throws JSONException {
        String str2;
        String str3;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        int i10;
        OooOOOO oooOOOOOooO00o = this.OooO00o.OooO00o();
        HashMap map2 = new HashMap();
        int i11 = 0;
        while (i11 < map.size()) {
            String strOptString = ((JSONObject) this.OooO00o.OooO0OO().get(i11)).optString("subtype", "");
            String strOptString2 = ((JSONObject) this.OooO00o.OooO0OO().get(i11)).optString("type", "");
            if (strOptString.equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN)) {
                str3 = "UPI";
            } else {
                if (str.equals("Token") && Arrays.asList("IDENTITY", "SIGNATURE", "LOGS").contains(strOptString)) {
                    str3 = "JweToken";
                } else {
                    str2 = str;
                }
                this.OooO0Oo.put("credential", map.get(strOptString));
                jSONObject = new JSONObject(this.OooO0Oo.toString());
                jSONObject2 = new JSONObject();
                jSONArray = new JSONArray();
                jSONArray2 = this.OooO0Oo.getJSONArray("credType");
                i10 = 0;
                while (i10 < jSONArray2.length()) {
                    OooOOOO oooOOOO = oooOOOOOooO00o;
                    jSONObject.put("txnId", this.OooO0Oo.getJSONArray("txnId").get(i10));
                    jSONObject.put("credType", this.OooO0Oo.getJSONArray("credType").get(i10));
                    jSONArray.put(oooOOOO.OooO0OO().OooO00o(jSONObject));
                    JSONArray jSONArray3 = jSONArray2;
                    int i12 = i10;
                    jSONObject2.put(jSONArray3.getString(i12), o0000O0.OooO00o(oooOOOO.OooO00o().OooO00o(jSONArray.getString(i12), strOptString2, strOptString, jSONObject, str2)));
                    i10 = i12 + 1;
                    jSONArray2 = jSONArray3;
                    oooOOOOOooO00o = oooOOOO;
                }
                map2.put(strOptString, jSONObject2.toString());
                i11++;
                oooOOOOOooO00o = oooOOOOOooO00o;
            }
            str2 = str3;
            this.OooO0Oo.put("credential", map.get(strOptString));
            jSONObject = new JSONObject(this.OooO0Oo.toString());
            jSONObject2 = new JSONObject();
            jSONArray = new JSONArray();
            jSONArray2 = this.OooO0Oo.getJSONArray("credType");
            i10 = 0;
            while (i10 < jSONArray2.length()) {
                OooOOOO oooOOOO2 = oooOOOOOooO00o;
                jSONObject.put("txnId", this.OooO0Oo.getJSONArray("txnId").get(i10));
                jSONObject.put("credType", this.OooO0Oo.getJSONArray("credType").get(i10));
                jSONArray.put(oooOOOO2.OooO0OO().OooO00o(jSONObject));
                JSONArray jSONArray4 = jSONArray2;
                int i13 = i10;
                jSONObject2.put(jSONArray4.getString(i13), o0000O0.OooO00o(oooOOOO2.OooO00o().OooO00o(jSONArray.getString(i13), strOptString2, strOptString, jSONObject, str2)));
                i10 = i13 + 1;
                jSONArray2 = jSONArray4;
                oooOOOOOooO00o = oooOOOO2;
            }
            map2.put(strOptString, jSONObject2.toString());
            i11++;
            oooOOOOOooO00o = oooOOOOOooO00o;
        }
        OooOOOO oooOOOO3 = oooOOOOOooO00o;
        map2.put("clVersion", this.OooO0o0.OooOO0O(this.OooO00o.OooOO0()));
        if (this.OooO00o.OooO0O0() != null ? Boolean.parseBoolean(this.OooO00o.OooO0O0().optString("getDeviceDetails", SDKConstants.FALSE)) : false) {
            map2.put("det", oooOOOO3.OooO00o().OooO0O0(this.OooO0Oo, new o000000O(this.OooO0O0).OooO0O0()));
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("credBlocks", map2);
        oooOOOO3.OooO0O0().send(1, bundle);
    }
}
