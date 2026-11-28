package org.npci.upi.security.pinactivitycomponent;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class oOO00O {
    public static o00O00O OooO0OO;
    public static oOO00O OooO0Oo;
    public OooO00o OooO00o = null;
    public JSONObject OooO0O0 = new JSONObject();

    /* JADX INFO: compiled from: Obfuscated */
    public enum OooO00o {
        IDLE,
        AWAITING_REQ,
        AWAITING_ACK,
        AWAITING_VAL,
        INVALID_STATE
    }

    public oOO00O(o00O00O o00o00o) {
        OooO0OO = o00o00o;
    }

    public static oOO00O OooO00o(o00O00O o00o00o) {
        if (OooO0Oo == null || !o00o00o.equals(OooO0OO)) {
            OooO0Oo = new oOO00O(o00o00o);
        }
        return OooO0Oo;
    }

    public JSONObject OooO0O0() throws o000OO0O.OooO00o {
        try {
            if (this.OooO0O0.length() == 0 || !this.OooO0O0.has("currentLogs") || this.OooO0O0.getJSONObject("currentLogs").length() == 0) {
                this.OooO0O0 = OooO0OO.OooO0o();
            }
            return this.OooO0O0;
        } catch (JSONException unused) {
            throw new o000OO0O.OooO00o("Exception during json operation");
        }
    }

    public OooO00o OooO00o() {
        if (this.OooO00o == null) {
            this.OooO00o = OooO00o.valueOf(OooO0OO.OooO0OO("PURSE_STATE", "IDLE"));
            OooO0O0();
        }
        return this.OooO00o;
    }

    public void OooO0O0(JSONObject jSONObject) throws o000OO0O.OooO00o {
        if (OooO0OO.OooO0O0(jSONObject)) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.OooO0O0.getJSONObject("currentLogs").put(next, jSONObject.get(next));
                }
            } catch (JSONException unused) {
                throw new o000OO0O.OooO00o("Exception during json operation");
            }
        }
    }

    public void OooO00o(OooO00o oooO00o) {
        OooO0OO.OooO00o("PURSE_STATE", oooO00o.name());
        this.OooO00o = oooO00o;
    }

    public void OooO00o(boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject();
            OooO00o oooO00o = this.OooO00o;
            if (oooO00o != null && oooO00o.equals(OooO00o.IDLE) && this.OooO0O0.has("currentLogs") && !this.OooO0O0.getJSONObject("currentLogs").optString("ACKS", "").isEmpty()) {
                jSONObject = OooO0OO.OooO0oO("transactionLogs");
                this.OooO0O0.put("currentLogs", new JSONObject());
            } else {
                OooO00o oooO00o2 = this.OooO00o;
                if (oooO00o2 != null && (oooO00o2.equals(OooO00o.AWAITING_ACK) || this.OooO00o.equals(OooO00o.AWAITING_VAL))) {
                    jSONObject = OooO0OO.OooO0oO("exceptionLogs");
                    this.OooO0O0.put("currentLogs", new JSONObject());
                }
            }
            OooO00o oooO00o3 = this.OooO00o;
            if (oooO00o3 == null || !oooO00o3.equals(OooO00o.IDLE)) {
                OooO00o oooO00o4 = OooO00o.IDLE;
                jSONObject.put("PURSE_STATE", oooO00o4.name());
                this.OooO00o = oooO00o4;
            }
            if (z10) {
                jSONObject.put("vaultStateData", String.valueOf(new JSONObject().put("currentLogs", new JSONObject())));
            }
            if (jSONObject.length() > 0) {
                OooO0OO.OooO0Oo(jSONObject);
            }
        } catch (JSONException unused) {
            throw new o000OO0O.OooO00o("Exception during json operation");
        }
    }

    public void OooO00o(JSONObject jSONObject) throws o000OO0O.OooO00o {
        if (OooO0OO.OooO0OO(jSONObject)) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.OooO0O0.put(next, jSONObject.get(next));
                }
            } catch (JSONException unused) {
                throw new o000OO0O.OooO00o("Exception during json operation");
            }
        }
    }
}
