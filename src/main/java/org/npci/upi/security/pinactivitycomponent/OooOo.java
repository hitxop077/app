package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import org.npci.upi.security.services.CLRemoteService;
import org.npci.upi.security.services.CLResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class OooOo {
    public CLRemoteService.Stub OooO00o;
    public final Oooo000 OooO0O0;
    public final String OooO0OO;

    public OooOo(Context context, String str) {
        try {
            this.OooO0OO = str;
            this.OooO00o = new OooO00o(context);
            this.OooO0O0 = new Oooo000(context, str);
        } catch (Exception unused) {
            throw new RuntimeException("Exception in CLRemoteServiceImpl constructor");
        }
    }

    public final Bundle OooO00o(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CLResultReceiver cLResultReceiver) {
        Bundle bundle = new Bundle();
        bundle.putString("keyCode", str);
        bundle.putString("serviceType", this.OooO0OO);
        bundle.putString("keyXmlPayload", str2);
        bundle.putString("controls", str3);
        bundle.putBoolean("isTxnOffline", false);
        bundle.putString("configuration", str4);
        bundle.putString("salt", str5);
        bundle.putString("payInfo", str6);
        bundle.putString("trust", str7);
        bundle.putString("languagePref", str8);
        o0000oo.OooO00o(new CLServerResultReceiver(cLResultReceiver));
        return bundle;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO00o extends CLRemoteService.Stub {
        public Context OooO00o;

        public OooO00o(Context context) {
            this.OooO00o = context;
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public String getBalance(String str, String str2, String str3) {
            return OooOo.this.OooO0O0.OooO00o(str, str2, str3);
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public String getChallenge(String str, String str2) {
            return OooOo.this.OooO0O0.OooO00o(str, str2);
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public String getClVersion() {
            return OooOo.this.OooO0O0.OooO0Oo();
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public String getConsentData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            return OooOo.this.OooO0O0.OooO00o(str, str2, str3, str4, str5, str6, str7, str8);
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public void getCredential(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CLResultReceiver cLResultReceiver) {
            try {
                new o0000O(this.OooO00o).OooO0O0("org.npci.upi.language.pref", str8);
                Bundle bundleOooO00o = OooOo.this.OooO00o(str, str2, str3, str4, str5, str6, str7, str8, cLResultReceiver);
                JSONArray jSONArray = new JSONObject(str3).getJSONArray("CredAllowed");
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
                String string = jSONObjectOptJSONObject.getString("subtype");
                jSONObjectOptJSONObject.getString("type");
                if (jSONArray.length() == 1 && string.equals("IDENTITY")) {
                    o000Oo0.OooO0O0("IN_IDENTITY_FLOW_1");
                    new o0000O00().OooO00o(this.OooO00o, bundleOooO00o);
                    return;
                }
                o000Oo0.OooO0O0("IN_IDENTITY_FLOW_2");
                GetCredential.OooO00o(cLResultReceiver);
                Intent intent = new Intent(this.OooO00o, (Class<?>) GetCredential.class);
                intent.setFlags(268435456);
                intent.putExtras(bundleOooO00o);
                this.OooO00o.startActivity(intent);
            } catch (Exception e10) {
                o000Oo0.OooO0O0(e10);
                o000Oo0.OooO0O0("ERR_GC_L1");
                Bundle bundle = new Bundle();
                bundle.putString(AddMoneyConstants.THIRD_PARTY_ERROR, "TECHNICAL_ERROR");
                cLResultReceiver.sendCredential(bundle);
            }
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public Intent getCredentialIntent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, CLResultReceiver cLResultReceiver) {
            Bundle bundleOooO00o = OooOo.this.OooO00o(str, str2, str3, str4, str5, str6, str7, str8, cLResultReceiver);
            Intent intent = new Intent(this.OooO00o, (Class<?>) GetCredential.class);
            intent.putExtras(bundleOooO00o);
            return intent;
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public String isBound(String str, String str2, String str3) {
            return OooOo.this.OooO0O0.OooO0OO(str, str2, str3);
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public String isOfflineSupported() {
            return OooOo.this.OooO0O0.OooO00o(Oooo000.OooO0o0());
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public String offlineTxnFlow(String str, String str2, String str3, String str4, String str5) {
            return OooOo.this.OooO0O0.OooO00o(str, str2, str3, str4, str5);
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public boolean registerApp(String str, String str2, String str3, String str4, String str5) {
            return OooOo.this.OooO0O0.OooO0O0(str, str2, str3, str4, str5);
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public boolean registerState(String str, String str2, String str3, String str4) {
            return OooOo.this.OooO0O0.OooO00o(str, str2, str3, str4);
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public boolean registerVaultOnboarding(String str, String str2, String str3, String str4) {
            return OooOo.this.OooO0O0.OooO0O0(str, str2, str3, str4);
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public boolean removeBioAuthData(String str, String str2, String str3, String str4) {
            return OooOo.this.OooO0O0.OooO0OO(str, str2, str3, str4);
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public boolean unBindDevice(String str, String str2, String str3) {
            return OooOo.this.OooO0O0.OooO0Oo(str, str2, str3);
        }

        @Override // org.npci.upi.security.services.CLRemoteService
        public void execute(String str) {
        }
    }
}
