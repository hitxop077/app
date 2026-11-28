package org.npci.upi.security.pinactivitycomponent;

import X7.bmQ.LXsi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.security.keystore.KeyInfo;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.telephony.SmsMessage;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.ZKBAd;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.biometric.LNd998w;
import androidx.biometric.N1vNRFSd;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import fc6oya3h.RFQ3AA8;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.GetCredential;
import org.npci.upi.security.pinactivitycomponent.o00;
import org.npci.upi.security.pinactivitycomponent.util.UIHelper;
import org.npci.upi.security.services.CLResultReceiver;
import p497q7.SFMiYa;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class GetCredential extends AppCompatActivity implements View.OnClickListener {
    public static CLResultReceiver OooOo0O;
    public static GetCredential OooOo0o;
    public o00000O OooO;
    public o000O000 OooO0OO;
    public OooO0o OooO0Oo;
    public o00oO0o OooO0oO;
    public SharedPreferences OooOO0;
    public o000OOo0 OooOO0O;
    public N1vNRFSd OooOOO;
    public String OooOOO0;
    public N1vNRFSd.LNd998w OooOOOO;
    public OooOOO0 OooOOOo;
    public OooO OooOo0;
    public final String OooO00o = GetCredential.class.getSimpleName();
    public final Context OooO0O0 = this;
    public boolean OooO0o0 = false;
    public Thread.UncaughtExceptionHandler OooO0o = null;
    public String OooO0oo = null;
    public int OooOO0o = 0;
    public int OooOOo0 = 0;
    public boolean OooOOo = false;
    public String OooOOoo = "";
    public ExecutorService OooOo00 = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO00o extends ZKBAd {
        public OooO00o(boolean z10) {
            super(z10);
        }

        public final /* synthetic */ void OooO00o() {
            GetCredential.this.OooO0o0 = false;
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            GetCredential getCredential = GetCredential.this;
            if (!getCredential.OooO0o0) {
                getCredential.OooO0o0 = true;
                Toast.makeText(getCredential.OooO0O0, getCredential.getString(R.string.back_button_exit_message), 0).show();
                new Handler().postDelayed(new Runnable() { // from class: hu.JQAVH
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.OooO00o();
                    }
                }, 2000L);
            } else {
                Bundle bundle = new Bundle();
                bundle.putString(AddMoneyConstants.THIRD_PARTY_ERROR, SDKConstants.MPIN_BACK_PRESS_MESSAGE);
                GetCredential.this.OooO0oO.OooO00o().OooO0O0().send(0, bundle);
                setEnabled(false);
                GetCredential.this.getOnBackPressedDispatcher().q1ORKN();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0O0 extends LinearLayoutManager {
        public OooO0O0(Context context, int i10, boolean z10) {
            super(context, i10, z10);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
        public boolean canScrollHorizontally() {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0OO extends N1vNRFSd.MY3jR {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ String OooO0O0;
        public final /* synthetic */ List OooO0OO;
        public final /* synthetic */ String OooO0Oo;

        public OooO0OO(String str, String str2, List list, String str3) {
            this.OooO00o = str;
            this.OooO0O0 = str2;
            this.OooO0OO = list;
            this.OooO0Oo = str3;
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationError(int i10, CharSequence charSequence) {
            super.onAuthenticationError(i10, charSequence);
            String string = charSequence.toString();
            if (string.equalsIgnoreCase(OooOOO.OooO0oo.toString()) || string.contains(OooOOO.OooO)) {
                o000Oo0.OooO0O0("onAuthenticationError", charSequence.toString());
                charSequence = SDKConstants.MPIN_BACK_PRESS_MESSAGE;
            }
            GetCredential getCredential = GetCredential.this;
            if (getCredential.OooOOo) {
                return;
            }
            getCredential.OooO00o(charSequence.toString());
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationFailed() {
            super.onAuthenticationFailed();
            GetCredential getCredential = GetCredential.this;
            int i10 = getCredential.OooOOo0 + 1;
            getCredential.OooOOo0 = i10;
            if (i10 > 2) {
                getCredential.OooOOo0 = 0;
                getCredential.OooO00o("Maximum number of retries exceeded");
                GetCredential getCredential2 = GetCredential.this;
                getCredential2.OooOOo = true;
                N1vNRFSd n1vNRFSd = getCredential2.OooOOO;
                if (n1vNRFSd != null) {
                    n1vNRFSd.ivfTYNl();
                }
            }
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationSucceeded(N1vNRFSd.AAnYcst aAnYcst) {
            super.onAuthenticationSucceeded(aAnYcst);
            if (this.OooO00o.equalsIgnoreCase("setBioAuth") && (this.OooO0O0.equalsIgnoreCase("initial") || this.OooO0O0.equalsIgnoreCase("rotate"))) {
                GetCredential.this.OooO0O0(this.OooO0OO, this.OooO00o, this.OooO0Oo, this.OooO0O0);
                return;
            }
            if (this.OooO00o.equalsIgnoreCase("pay") || this.OooO00o.equalsIgnoreCase("reqBalEnq") || this.OooO00o.equalsIgnoreCase(SDKConstants.PUSH_FROM_COLLECT)) {
                if (aAnYcst.aXYSYCVY() == null || aAnYcst.aXYSYCVY().zDWsfFRp() == null) {
                    GetCredential.this.OooO00o("TECHNICAL_ERROR_SIGN_FAILURE");
                } else {
                    GetCredential.this.OooO00o(aAnYcst.aXYSYCVY().zDWsfFRp(), GetCredential.this.OooO0oO.OooO(), this.OooO00o, this.OooO0Oo, this.OooO0O0);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class OooO0o extends BroadcastReceiver {
        public OooO0o() {
        }

        public final void OooO00o(Intent intent) {
            int i10;
            o000O0O0 o000o0o0OooO00o;
            Bundle extras = intent.getExtras();
            if (extras != null) {
                Object[] objArr = (Object[]) extras.get("pdus");
                int length = objArr.length;
                SmsMessage[] smsMessageArr = new SmsMessage[length];
                for (int i11 = 0; i11 < length; i11++) {
                    SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) objArr[i11]);
                    smsMessageArr[i11] = smsMessageCreateFromPdu;
                    String upperCase = smsMessageCreateFromPdu.getOriginatingAddress().toUpperCase();
                    String upperCase2 = smsMessageArr[i11].getMessageBody().toUpperCase();
                    GetCredential getCredential = GetCredential.this;
                    o000O o000o = new o000O(getCredential.OooO0O0, getCredential.OooO0oO.OooOO0());
                    o000OOo0 o000ooo0 = GetCredential.this.OooOO0O;
                    if (o000ooo0 != null && (o000o0o0OooO00o = o000o.OooO00o((i10 = Integer.parseInt(o000ooo0.OooO0o().OooOO0o())), upperCase, upperCase2)) != null && o000o0o0OooO00o.OooO00o() != null && !o000o0o0OooO00o.OooO00o().isEmpty() && i10 == o000o0o0OooO00o.OooO00o().length()) {
                        GetCredential getCredential2 = GetCredential.this;
                        String strOooO00o = getCredential2.OooO00o(getCredential2.OooOO0O.OooO0o(), o000o0o0OooO00o);
                        if (strOooO00o.isEmpty()) {
                            return;
                        }
                        GetCredential.this.OooOO0O.OooO00o(strOooO00o);
                        return;
                    }
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if (intent.getAction().equals("android.provider.Telephony.SMS_RECEIVED")) {
                    OooO00o(intent);
                }
            } catch (Exception e10) {
                o000Oo0.OooO00o(GetCredential.this.OooO00o, e10);
            }
        }
    }

    public GetCredential() {
        OooOo0o = this;
    }

    public static void OooO00o(CLResultReceiver cLResultReceiver) {
        OooOo0O = cLResultReceiver;
    }

    public final /* synthetic */ void OooO() {
        OooO00o(this.OooOO0O.OooO0o0(), this);
    }

    public final void OooO0O0() {
        ((ImageView) findViewById(R.id.back_button_erupee)).setOnClickListener(new View.OnClickListener() { // from class: hu.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.OooO00o(view);
            }
        });
    }

    public final void OooO0OO(List list, String str, String str2, String str3) {
        try {
            this.OooOOO = OooO00o(list, str, str2, str3);
            this.OooOOOO = o00Ooo.OooO00o(str, str2, str3);
            this.OooOOOo = new OooOOO0();
        } catch (Exception unused) {
            OooO00o("TECHNICAL_ERROR_BIO_INIT");
        }
    }

    public final void OooO0Oo() {
        try {
            String[] strArrSplit = this.OooO0oO.OooO0oO().split("_");
            Locale locale = new Locale(this.OooO0oO.OooO0oO());
            if (strArrSplit.length == 2) {
                locale = new Locale(strArrSplit[0], strArrSplit[1]);
            }
            Locale.setDefault(locale);
            Configuration configuration = new Configuration();
            configuration.locale = locale;
            getBaseContext().getResources().updateConfiguration(configuration, getBaseContext().getResources().getDisplayMetrics());
        } catch (Exception e10) {
            o000Oo0.OooO00o(this.OooO00o, e10);
        }
    }

    public o00oO0o OooO0o() {
        return this.OooO0oO;
    }

    public final void OooO0o0() {
        try {
            this.OooO = new o00000O(this, this.OooO0oO, OooOo0O);
            setContentView(R.layout.activity_get_credential_erupee);
            this.OooO.OooO0O0();
            OooO0O0();
            OooO0oO();
        } catch (Exception e10) {
            if (e10 instanceof OooOo00) {
                ((GetCredential) this.OooO0O0).OooO0OO(((OooOo00) e10).OooO00o());
            } else {
                ((GetCredential) this.OooO0O0).OooO0OO("TECHNICAL_ERROR");
            }
        }
    }

    public final void OooO0oO() {
        getOnBackPressedDispatcher().rjljd6i(this, new OooO00o(true));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void OooO0oo() {
        byte b10;
        boolean z10;
        try {
            boolean z11 = false;
            JSONObject jSONObject = this.OooO0oO.OooO0OO().getJSONObject(0);
            String string = this.OooO0oO.OooO0o0().getString(0);
            String string2 = jSONObject.getString("type");
            String string3 = jSONObject.getString("subtype");
            JSONObject jSONObjectOooO0O0 = this.OooO0oO.OooO0O0();
            boolean z12 = true;
            switch (string3.hashCode()) {
                case -925180581:
                    if (!string3.equals("rotate")) {
                        b10 = -1;
                    } else {
                        b10 = 4;
                    }
                    break;
                case -434788200:
                    if (!string3.equals("SIGNATURE")) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case 2191:
                    if (!string3.equals("DS")) {
                        b10 = -1;
                    } else {
                        b10 = 3;
                    }
                    break;
                case 2342319:
                    if (!string3.equals("LOGS")) {
                        b10 = -1;
                    } else {
                        b10 = 2;
                    }
                    break;
                case 646865086:
                    if (!string3.equals("IDENTITY")) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 != 0) {
                if (b10 == 1) {
                    this.OooO0OO.OooO00o();
                    return;
                }
                if (b10 == 2) {
                    o000O000 o000o000 = new o000O000(this.OooO0O0, this.OooO0oO.OooO(), this.OooO0oO.OooOO0(), jSONObjectOooO0O0);
                    this.OooO0OO = o000o000;
                    o000o000.OooO0Oo();
                    return;
                }
                if (b10 == 3) {
                    OooO00o(true);
                    OooO0OO(null, string, string2, string3);
                    OooO00o(this.OooO0oO.OooO());
                } else if (b10 != 4) {
                    return;
                }
                OooO00o(true);
                OooO0OO(null, string, string2, string3);
                OooO00o();
                return;
            }
            if (jSONObjectOooO0O0 != null) {
                z12 = Boolean.parseBoolean(jSONObjectOooO0O0.optString("enableUserAuth", "true"));
                z10 = Boolean.parseBoolean(jSONObjectOooO0O0.optString("enableOfflineTxn", SDKConstants.FALSE));
                z11 = Boolean.parseBoolean(jSONObjectOooO0O0.optString("cid", SDKConstants.FALSE));
            } else {
                z10 = true;
            }
            if (z12) {
                o000Oo0.OooO0O0("isKeyguardSecure", " = " + o00Ooo.OooO00o(this));
            }
            if (this.OooO0oO.OooOO0().equals("UPI")) {
                o000O000 o000o001 = new o000O000(this.OooO0O0, this.OooO0oO.OooO(), this.OooO0oO.OooOO0(), jSONObjectOooO0O0);
                this.OooO0OO = o000o001;
                o000o001.OooO00o(Boolean.valueOf(z12), Boolean.valueOf(z10), Boolean.valueOf(z11));
            } else if (this.OooO0oO.OooOO0().equals("ERUPEE")) {
                o00000O o00000o = new o00000O(this, this.OooO0oO, OooOo0O);
                this.OooO = o00000o;
                o00000o.OooO00o(Boolean.valueOf(z12), Boolean.valueOf(z10));
            }
        } catch (Exception e10) {
            o000Oo0.OooO00o(this.OooO00o, e10);
            if (e10 instanceof OooOo00) {
                ((GetCredential) this.OooO0O0).OooO0OO(((OooOo00) e10).OooO00o());
            } else {
                ((GetCredential) this.OooO0O0).OooO0OO("TECHNICAL_ERROR");
            }
        }
    }

    public final /* synthetic */ void OooOO0() {
        OooO00o(this.OooOO0O.OooO0o0(), this);
    }

    public final /* synthetic */ void OooOO0O() {
        OooO00o(this.OooOO0O.OooO0o0(), this);
    }

    public final void OooOO0o() {
        this.OooO0Oo = new OooO0o();
        IntentFilter intentFilter = new IntentFilter();
        try {
            intentFilter.addAction("android.provider.Telephony.SMS_RECEIVED");
            intentFilter.setPriority(999);
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(this.OooO0Oo, intentFilter, 1);
            } else {
                registerReceiver(this.OooO0Oo, intentFilter);
            }
        } catch (Throwable unused) {
            o000Oo0.OooO0O0(this.OooO00o, "Failed to register SMS broadcast receiver (Ignoring)");
        }
    }

    public final void OooOOO() throws JSONException {
        String str;
        for (int i10 = 0; i10 < this.OooO0oO.OooO0o0().length(); i10++) {
            this.OooO0oo = this.OooO0oO.OooO0o0().getString(i10);
        }
        JSONArray jSONArrayOooO0oo = this.OooO0oO.OooO0oo();
        String string = "";
        String string2 = string;
        for (int i11 = 0; i11 < jSONArrayOooO0oo.length(); i11++) {
            JSONObject jSONObject = jSONArrayOooO0oo.getJSONObject(i11);
            if (jSONObject != null && jSONObject.has("name") && jSONObject.optString("name", "").equalsIgnoreCase("payeeName")) {
                string2 = jSONObject.getString("value");
            }
            if (jSONObject != null && jSONObject.has("name") && jSONObject.optString("name", "").equalsIgnoreCase("createMandatePayAmount")) {
                string = jSONObject.getString("value");
            }
            if (jSONObject != null && jSONObject.has("name") && jSONObject.optString("name", "").equalsIgnoreCase("mandateSubType")) {
                this.OooOOO0 = jSONObject.getString("value");
            }
        }
        String strOptString = this.OooO0oO.OooO().optString("txnAmount");
        if (!strOptString.isEmpty()) {
            strOptString = "₹" + strOptString;
        }
        if (!string.isEmpty()) {
            string = "₹" + string;
        }
        if (this.OooO0oo.equalsIgnoreCase("reqBalEnq")) {
            OooO00o(this.OooO0O0.getResources().getString(R.string.balance_title), "", R.drawable.check_balance);
        }
        if (this.OooO0oo.equalsIgnoreCase("changeMpin") || this.OooO0oo.equalsIgnoreCase("setMpin")) {
            OooO00o(this.OooO0O0.getResources().getString(R.string.pin_change_heading), this.OooO0O0.getResources().getString(R.string.confidential_message), R.drawable.change_pin);
        }
        if (this.OooO0oo.equalsIgnoreCase("reqUserAuth")) {
            OooO00o(this.OooO0oO.OooO0O0().optString("message", ""), "", R.drawable.change_pin);
        }
        if (this.OooO0oo.equalsIgnoreCase("pay") || this.OooO0oo.equalsIgnoreCase(SDKConstants.PUSH_FROM_COLLECT) || this.OooO0oo.equalsIgnoreCase("reqBalChk")) {
            String strOptString2 = this.OooO0oO.OooO0O0().optString(PostPaymentConstants.SF_CACHE_KEY_IS_P2P, "");
            String strOptString3 = this.OooO0oO.OooO0O0().optString(PostPaymentConstants.SF_CACHE_KEY_IS_P2M, "");
            AppCompatImageView appCompatImageView = this.OooOo0.OooO0oO.OooO0OO;
            int i12 = R.drawable.ic_person_to_person;
            appCompatImageView.setImageResource(i12);
            if (strOptString2.equals("true")) {
                this.OooOo0.OooO0oO.OooO0OO.setImageResource(i12);
            }
            if (strOptString3.equals("true")) {
                this.OooOo0.OooO0oO.OooO0OO.setImageResource(R.drawable.ic_person_to_merchant);
            }
            String str2 = "Pay " + strOptString;
            String str3 = "To " + string2;
            String str4 = this.OooOOoo;
            if (str4 != null && str4.equalsIgnoreCase("FLOW_LITE_TOP_UP")) {
                this.OooOo0.OooO0oO.OooO0OO.setImageResource(R.drawable.mandate_lite);
                str2 = "Add " + strOptString;
                str3 = "To UPI LITE";
            }
            this.OooOo0.OooO0oO.OooO0o0.setText(str2);
            this.OooOo0.OooO0oO.OooO0Oo.setText(str3);
            this.OooOo0.OooO0oO.OooO0O0.setBackground(RFQ3AA8.osx7Pl0E(this, R.drawable.layout_bg_light_orange_rounded_corner));
        }
        if (this.OooO0oo.equalsIgnoreCase("auth")) {
            String str5 = "To " + string2;
            String strOptString4 = this.OooO0oO.OooO0O0().optString("multiSignatoryRoleType", "");
            this.OooOo0.OooO0oO.OooO0OO.setImageResource(R.drawable.ic_person_to_merchant);
            if (strOptString4.equalsIgnoreCase("checker")) {
                str = "Authorizing Payment of " + strOptString;
            } else if (strOptString4.equalsIgnoreCase("maker")) {
                str = "Initiating Payment of " + strOptString;
            } else {
                str = "";
            }
            this.OooOo0.OooO0oO.OooO0O0.setBackground(RFQ3AA8.osx7Pl0E(this, R.drawable.layout_bg_light_orange_rounded_corner));
            this.OooOo0.OooO0oO.OooO0o0.setText(str);
            this.OooOo0.OooO0oO.OooO0Oo.setText(str5);
        }
        if (this.OooO0oo.equalsIgnoreCase("setInternationalFlow")) {
            this.OooOo0.OooO0oO.OooO0OO.setImageResource(R.drawable.international_image);
            String strOptString5 = this.OooO0oO.OooO0O0().optString("internationalFlow", "");
            this.OooOo0.OooO0oO.OooO0o0.setText(strOptString5.equals("activate") ? "You are activating UPI International" : strOptString5.equals("deactivate") ? "You are de-activating UPI International " : "");
            this.OooOo0.OooO0oO.OooO0Oo.setVisibility(8);
        }
        if (this.OooO0oo.equalsIgnoreCase("setBioAuth")) {
            for (int i13 = 0; i13 < this.OooO0oO.OooO0OO().length(); i13++) {
                String string3 = this.OooO0oO.OooO0OO().getJSONObject(i13).getString("subtype");
                if (string3.equalsIgnoreCase("initial")) {
                    OooO00o(this.OooO0O0.getResources().getString(R.string.reg_bio_metric), this.OooO0O0.getResources().getString(R.string.confidential_message), R.drawable.change_pin);
                } else if (string3.equalsIgnoreCase("rotate")) {
                    OooO00o(this.OooO0O0.getResources().getString(R.string.re_reg_bio_metric), this.OooO0O0.getResources().getString(R.string.confidential_message), R.drawable.change_pin);
                }
            }
        }
        if (this.OooO0oo.equalsIgnoreCase("mandate")) {
            for (int i14 = 0; i14 < this.OooO0oO.OooO0oo().length(); i14++) {
                String strOptString6 = ((JSONObject) this.OooO0oO.OooO0oo().get(i14)).optString("value", "");
                if (((JSONObject) this.OooO0oO.OooO0oo().get(i14)).optString("name", "").equalsIgnoreCase("mandateSubType")) {
                    if (strOptString6.equalsIgnoreCase("liteCreate")) {
                        OooO00o("Add " + string, "To UPI LITE", R.drawable.mandate_lite);
                        this.OooOo0.OooO0oO.OooO0O0.setBackground(RFQ3AA8.osx7Pl0E(this, R.drawable.layout_bg_light_orange_top_rounder_corner));
                        this.OooOo0.OooO.setVisibility(0);
                        this.OooOo0.OooOOOO.setText("You are setting up UPI LITE Auto top-up of upto  " + strOptString);
                        this.OooOo0.OooOOO.setText("");
                    } else if (strOptString6.equalsIgnoreCase("circleCreate")) {
                        OooO00o("Setting a UPI Circle of " + strOptString, "To " + string2, R.drawable.mandate_circle);
                        this.OooOo0.OooO0oO.OooO0O0.setBackground(RFQ3AA8.osx7Pl0E(this, R.drawable.layout_bg_light_orange_top_rounder_corner));
                        this.OooOo0.OooO.setVisibility(0);
                        this.OooOo0.OooOOOO.setText("No amount will be deducted now. Funds will be deducted only when used by " + string2);
                        this.OooOo0.OooOOO.setText("");
                    } else if (strOptString6.equalsIgnoreCase("create")) {
                        OooO00o("Setting an AUTOPAY of " + strOptString, "To " + string2, R.drawable.ic_person_to_merchant);
                        this.OooOo0.OooO0oO.OooO0O0.setBackground(RFQ3AA8.osx7Pl0E(this, R.drawable.layout_bg_light_orange_top_rounder_corner));
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("createMandatePay")) {
                        OooO00o("Pay " + string, "To " + string2, R.drawable.ic_person_to_merchant);
                        this.OooOo0.OooO0oO.OooO0O0.setBackground(RFQ3AA8.osx7Pl0E(this, R.drawable.layout_bg_light_orange_top_rounder_corner));
                        this.OooOo0.OooO.setVisibility(0);
                        this.OooOo0.OooOOOO.setText(string2 + " can debit upto " + strOptString + " through AUTOPAY");
                    } else if (strOptString6.equalsIgnoreCase("modify")) {
                        OooO00o("You are updating your AUTOPAY of " + strOptString, "", R.drawable.mandate_modify);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("revoke")) {
                        OooO00o("You are cancelling your AUTOPAY of " + strOptString, "", R.drawable.mandate_cancel);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("pause")) {
                        OooO00o("You are pausing your AUTOPAY of " + strOptString, "", R.drawable.mandate_pause);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("unpause")) {
                        OooO00o("You are re-starting your AUTOPAY of " + strOptString, "", R.drawable.mandate_pause);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase(SFConstants.VIEW)) {
                        OooO00o("You are viewing your AUTOPAY mandates", "", R.drawable.mandate_view);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("transfer")) {
                        OooO00o("You are porting your AUTOPAY of " + strOptString, "", R.drawable.mandate_transfer);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("liteModify")) {
                        OooO00o("You are updating your UPI Lite Auto top-up of " + strOptString, "", R.drawable.mandate_modify);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("liteRevoke")) {
                        OooO00o("You are cancelling your UPI Lite Auto top-up of " + strOptString, "", R.drawable.mandate_cancel);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("litePause")) {
                        OooO00o("You are pausing your UPI Lite Auto top-up of " + strOptString, "", R.drawable.mandate_pause);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("liteUnpause")) {
                        OooO00o("You are re-starting your UPI Lite Auto top-up of " + strOptString, "", R.drawable.mandate_pause);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("circleModify")) {
                        OooO00o("You are updating your UPI Circle of " + strOptString, "", R.drawable.mandate_modify);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("circleRevoke")) {
                        OooO00o("You are cancelling your UPI Circle of " + strOptString, "", R.drawable.mandate_cancel);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("reservePayCreate")) {
                        OooO00o("Reserve " + strOptString, "For " + string2, R.drawable.ic_person_to_merchant);
                        this.OooOo0.OooO0oO.OooO0O0.setBackground(RFQ3AA8.osx7Pl0E(this, R.drawable.layout_bg_light_orange_top_rounder_corner));
                        this.OooOo0.OooO.setVisibility(0);
                        this.OooOo0.OooOOOO.setText("Maximum amount " + string2 + " can debit is " + strOptString);
                        this.OooOo0.OooOOO.setText("");
                    } else if (strOptString6.equalsIgnoreCase("reservePayModify")) {
                        OooO00o("You are updating your Reserve Pay of " + strOptString, "", R.drawable.mandate_modify);
                        this.OooOo0.OooO.setVisibility(8);
                    } else if (strOptString6.equalsIgnoreCase("reservePayRevoke")) {
                        OooO00o("You are cancelling your Reserve Pay of " + strOptString, "", R.drawable.mandate_cancel);
                        this.OooOo0.OooO.setVisibility(8);
                    }
                }
            }
        }
    }

    public final void OooOOO0() {
        String strOptString = this.OooO0oO.OooO0O0().optString("payerBankName");
        int iIndexOf = strOptString.indexOf(SFMiYa.COLON);
        if (iIndexOf == -1) {
            this.OooOo0.OooOOO0.setText(strOptString);
            return;
        }
        AppCompatTextView appCompatTextView = this.OooOo0.OooOOO0;
        UIHelper uIHelperOooO00o = UIHelper.OooO00o();
        Context context = this.OooO0O0;
        appCompatTextView.setText(uIHelperOooO00o.OooO00o(context, 0, iIndexOf + 1, RFQ3AA8.eLbhX59K(context, R.color.primary_black), strOptString));
    }

    public final void OooOOOO() {
        this.OooOo0.OooO0o.setSubmitButtonText(UIHelper.OooO00o().OooO0O0(this, this.OooO0oo, "", "", this.OooOOO0));
    }

    public final void OooOOOo() {
        try {
            this.OooOo0.OooO0o.setOnKeyPressCallback(new Keypad.OooO0O0() { // from class: hu.RFQ3AA8
                @Override // org.npci.upi.security.pinactivitycomponent.Keypad.OooO0O0
                public final void OooO00o(View view, int i10) {
                    this.eszJ2B0a.OooO00o(view, i10);
                }
            });
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public final Boolean OooOOo() {
        boolean zOooO00o;
        try {
            this.OooO0OO = new o000O000(this.OooO0O0, this.OooO0oO.OooO(), this.OooO0oO.OooOO0(), this.OooO0oO.OooO0O0());
            zOooO00o = this.OooO0oO.OooOOO().booleanValue() ? this.OooO0OO.OooO00o(OooOOO.OooO0OO) : this.OooO0OO.OooO00o(OooOOO.OooO0Oo);
        } catch (Exception e10) {
            if (e10 instanceof OooOo00) {
                ((GetCredential) this.OooO0O0).OooO0OO(((OooOo00) e10).OooO00o());
            } else {
                ((GetCredential) this.OooO0O0).OooO0OO("TECHNICAL_ERROR");
            }
            zOooO00o = false;
        }
        return Boolean.valueOf(zOooO00o);
    }

    public final void OooOOo0() {
        try {
            OooO0o oooO0o = this.OooO0Oo;
            if (oooO0o != null) {
                unregisterReceiver(oooO0o);
                this.OooO0Oo = null;
            }
        } catch (Throwable unused) {
            o000Oo0.OooO0O0(this.OooO00o, "Failed to unregister SMS receiver (Ignoring)");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(o000O0o.OooO00o(context, new o0000O(context).OooO00o("org.npci.upi.language.pref", "en_US")));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1) {
            try {
                if (i10 == OooOOO.OooO0OO.intValue()) {
                    this.OooO0OO.OooO0o0();
                    return;
                }
                if (i10 == OooOOO.OooO0Oo.intValue()) {
                    this.OooO0OO.OooO00o();
                    return;
                }
                if (i10 == OooOOO.OooO0o0.intValue()) {
                    this.OooO.OooO();
                } else if (i10 == OooOOO.OooO0oO.intValue()) {
                    this.OooO.OooOOO0();
                } else if (i10 == OooOOO.OooO0o.intValue()) {
                    this.OooO0OO.OooO0Oo();
                }
            } catch (Exception e10) {
                if (e10 instanceof OooOo00) {
                    ((GetCredential) this.OooO0O0).OooO0OO(((OooOo00) e10).OooO00o());
                } else {
                    ((GetCredential) this.OooO0O0).OooO0OO("TECHNICAL_ERROR");
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.iv_close) {
            OooO00o(SDKConstants.MPIN_BACK_PRESS_MESSAGE);
            return;
        }
        if (view.getId() == R.id.iv_info_dropdown) {
            if (this.OooOo0.OooOOO.getVisibility() == 0) {
                this.OooOo0.OooOOO.setVisibility(8);
                this.OooOo0.OooO0Oo.setRotation(180.0f);
            } else {
                this.OooOo0.OooOOO.setVisibility(0);
                this.OooOo0.OooO0Oo.setRotation(360.0f);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        getWindow().setFlags(8192, 8192);
        super.onCreate(bundle);
        this.OooO0o = Thread.currentThread().getUncaughtExceptionHandler();
        Thread.currentThread().setUncaughtExceptionHandler(new o00000OO());
        o00oO0o o00oo0o = new o00oO0o(getIntent().getExtras(), this.OooO0O0);
        this.OooO0oO = o00oo0o;
        try {
            o00oo0o.OooO00o(this);
            if (this.OooO0oO.OooOO0().equalsIgnoreCase("UPI")) {
                SharedPreferences sharedPreferences = getSharedPreferences("Data" + this.OooO0oO.OooOO0(), 0);
                this.OooOO0 = sharedPreferences;
                OooO00o(sharedPreferences);
            }
            OooO0Oo();
            if (this.OooO0oO.OooO0OO().toString().contains("SIGNATURE") && this.OooO0oO.OooOO0().equals("UPI") && ((!this.OooO0oO.OooO().optString("isP2mTxn").equals("true") || this.OooO0oO.OooO0OO().toString().contains("ARQC")) && !OooOOo().booleanValue())) {
                return;
            }
            if (this.OooO0oO.OooOOO0()) {
                OooO0oo();
                return;
            }
            if (this.OooO0oO.OooOO0().equals("ERUPEE")) {
                OooO0o0();
                return;
            }
            try {
                OooO00o(false);
                OooO0oO();
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (OooOo0o != null) {
            OooOo0o = null;
        }
        Thread.currentThread().setUncaughtExceptionHandler(this.OooO0o);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        OooOOo0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (OooO0OO()) {
            OooOO0o();
        } else {
            o000Oo0.OooO0O0(this.OooO00o, "RECEIVE_SMS permission not provided by the App. This will affect Auto OTP detection feature of Common Library");
        }
    }

    public final void OooO00o(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("otp_type_aadhaar", "");
        editorEdit.putString("otp_type_bank", "");
        editorEdit.apply();
    }

    public final void OooO0O0(List list, String str, String str2, String str3) {
        JSONObject jSONObjectOooO = this.OooO0oO.OooO();
        String strOooO00o = o00Ooo.OooO00o(this.OooO0oO.OooO());
        final List arrayList = list == null ? new ArrayList() : list;
        try {
            KeyPair keyPairOooO00o = this.OooOOOo.OooO00o(this, strOooO00o);
            PublicKey publicKey = keyPairOooO00o.getPublic();
            String strEncodeToString = Base64.encodeToString(publicKey.getEncoded(), 2);
            o000Oo0.OooO00o("publicKey", String.valueOf(publicKey));
            o000Oo0.OooO00o("base64PublicKey", " = " + strEncodeToString);
            PrivateKey privateKey = keyPairOooO00o.getPrivate();
            KeyInfo keyInfo = (KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class);
            o000Oo0.OooO00o("isInsideSecureHardware", " = " + keyInfo.isInsideSecureHardware());
            String strOptString = jSONObjectOooO.optString(SDKConstants.PG_BIO_AUTH_REF, "");
            String strOptString2 = jSONObjectOooO.optString("txnTimestamp", "");
            if (keyInfo.isInsideSecureHardware() && !strEncodeToString.isEmpty() && !strOptString.isEmpty() && !strOptString2.isEmpty() && !str.isEmpty()) {
                o00 o00Var = new o00("", "", "", str, str2, str3, "");
                o000Oo0.OooO00o("bioAuthRefKey", " = " + strOptString + "   txnTimeStamp:  = " + strOptString2 + "   credType:  = " + str);
                o00Var.OooO0O0(Base64.encodeToString(("{ \"version\": \"1.0\", \"credType\": \"" + str + "\", \"ki\":\"" + strOptString + "\", \"owner\": \"DEVICE-OS\", \"keyValue\": \"" + strEncodeToString + "\", \"keyType\": \"ECwithSPEC256r1\", \"timestamp\": \"" + strOptString2 + "\" }").getBytes(), 2));
                arrayList.add(o00Var);
                this.OooOo00.execute(new Runnable() { // from class: hu.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.OooO00o(arrayList);
                    }
                });
                finish();
                return;
            }
            o00Ooo.OooO00o(strOooO00o);
            OooO00o("TECHNICAL_ERROR_PK");
        } catch (Exception unused) {
            o00Ooo.OooO00o(strOooO00o);
            OooO00o("TECHNICAL_ERROR_PK");
        }
    }

    public final boolean OooO0OO() {
        return checkCallingOrSelfPermission("android.permission.RECEIVE_SMS") == 0;
    }

    public final void OooO00o(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.OooOO0.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public void OooO0OO(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AddMoneyConstants.THIRD_PARTY_ERROR, str);
        this.OooO0oO.OooO00o().OooO0O0().send(0, bundle);
        finish();
    }

    public final void OooO00o(boolean z10) throws JSONException {
        OooO oooOOooO00o = OooO.OooO00o(getLayoutInflater());
        this.OooOo0 = oooOOooO00o;
        setContentView(oooOOooO00o.getRoot());
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        }
        this.OooOo0.getRoot().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: hu.LNd998w
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return GetCredential.OooO00o(view, windowInsets);
            }
        });
        getWindow().getDecorView().setSystemUiVisibility(8192);
        this.OooOo0.OooO0OO.setOnClickListener(this);
        this.OooOo0.OooO0Oo.setOnClickListener(this);
        OooOOO0();
        OooOOO();
        if (z10) {
            this.OooOo0.OooO0o.setVisibility(4);
            OooO00o(new ArrayList());
            return;
        }
        final ArrayList arrayList = new ArrayList();
        if (OooO0o().OooOO0o()) {
            arrayList.add(new o00("", this.OooO0O0.getResources().getString(R.string.title_enter_debit_card), "", this.OooO0oo, "CARD", "CARDDETAILS", "6"));
            arrayList.add(new o00("CARD_EXP", this.OooO0O0.getResources().getString(R.string.title_enter_card_validity), "", this.OooO0oo, "CARD", "CARDDETAILS", "4"));
        }
        if (this.OooO0oO.OooO0OO() != null) {
            for (int i10 = 0; i10 < this.OooO0oO.OooO0OO().length(); i10++) {
                JSONObject jSONObject = this.OooO0oO.OooO0OO().getJSONObject(i10);
                String string = jSONObject.getString("type");
                String string2 = jSONObject.getString("subtype");
                String string3 = jSONObject.getString("dLength");
                String string4 = this.OooO0oO.OooO0o0().getString(0);
                String strOooO0OO = UIHelper.OooO00o().OooO0OO(this, string4, string, string2, string3);
                String strOooO00o = UIHelper.OooO00o().OooO00o(this, string4, string, string2);
                String strOooO0O0 = UIHelper.OooO00o().OooO0O0(this, string4, string, string2);
                if (strOooO0O0.isEmpty()) {
                    if (string4.equalsIgnoreCase("pay") && string.equalsIgnoreCase("ARQC") && string2.equalsIgnoreCase("SIGNATURE")) {
                        this.OooOOoo = "FLOW_LITE_TOP_UP";
                        OooOOO();
                    }
                } else {
                    if ((string4.equals("setMpin") && string2.equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN)) || (string4.equals("changeMpin") && string2.equals("NMPIN"))) {
                        arrayList.add(new o00(strOooO0O0, strOooO0OO, strOooO00o, string4, string, string2, string3));
                        arrayList.add(new o00(strOooO0O0, this.OooO0O0.getResources().getString(R.string.title_re_enter_pin), strOooO00o, "RE-ENTER PIN", string, string2, string3));
                    } else {
                        arrayList.add(new o00(strOooO0O0, strOooO0OO, strOooO00o, string4, string, string2, string3));
                    }
                    if (string.equalsIgnoreCase(SFMiYa.KEY_VAL_OTP) && string2.equalsIgnoreCase("SMS")) {
                        ((o00) arrayList.get(i10)).OooO00o(this.OooO0oO.OooO0O0().optBoolean("resendIssuerOTPFeature", false));
                        ((o00) arrayList.get(i10)).OooO00o(this.OooO0oO.OooO0O0().optInt("issuerResendOTPLimit", 2));
                    }
                    if (string.equalsIgnoreCase(SFMiYa.KEY_VAL_OTP) && string2.equalsIgnoreCase("AADHAAR")) {
                        ((o00) arrayList.get(i10)).OooO00o(this.OooO0oO.OooO0O0().optBoolean("resendAadhaarOTPFeature", false));
                        ((o00) arrayList.get(i10)).OooO00o(this.OooO0oO.OooO0O0().optInt("aadhaarResendOTPLimit", 2));
                    }
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                o000Oo0.OooO0O0("PID : " + ((o00) arrayList.get(i11)).toString() + " ");
            }
        }
        this.OooOO0O = new o000OOo0(this.OooO0O0, arrayList, new o000OO00() { // from class: hu.N1vNRFSd
            @Override // org.npci.upi.security.pinactivitycomponent.o000OO00
            public final void OooO00o(o00 o00Var) {
                this.eszJ2B0a.OooO00o(arrayList, o00Var);
            }
        });
        this.OooOo0.OooOO0.setLayoutManager(new OooO0O0(this.OooO0O0, 0, false));
        this.OooOo0.OooOO0.setAdapter(this.OooOO0O);
        this.OooOo0.OooOO0.setFocusable(false);
        this.OooOo0.OooOO0.setNestedScrollingEnabled(false);
        OooO00o(arrayList);
        OooOOOo();
        OooOOOO();
    }

    public final /* synthetic */ void OooO0O0(List list) {
        OooO00o(list, this);
    }

    public final void OooO0O0(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("action", "TRIGGER_OTP");
        if (str.equalsIgnoreCase("AADHAAR")) {
            this.OooO0oO.OooO00o().OooO0O0().send(4, bundle);
        } else if (str.equalsIgnoreCase("SMS")) {
            this.OooO0oO.OooO00o().OooO0O0().send(2, bundle);
        }
    }

    public void OooO0O0(String str, String str2) {
        Bundle bundle = new Bundle();
        if (str != null && !str.isEmpty()) {
            bundle.putString("errorCode", str);
        }
        if (str2 != null && !str2.isEmpty()) {
            bundle.putString(AddMoneyConstants.THIRD_PARTY_ERROR, str2);
        }
        this.OooO0oO.OooO00o().OooO0O0().send(0, bundle);
        finish();
    }

    public static /* synthetic */ WindowInsets OooO00o(View view, WindowInsets windowInsets) {
        view.setPadding(0, windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
        return windowInsets.consumeSystemWindowInsets();
    }

    public final /* synthetic */ void OooO00o(ArrayList arrayList, o00 o00Var) {
        if (o00Var.OooOO0().equalsIgnoreCase(SFMiYa.KEY_VAL_OTP) && o00Var.OooOOO0()) {
            OooO0O0(o00Var.OooO0oo());
            return;
        }
        if (o00Var.OooOO0().equalsIgnoreCase("CARD") && o00Var.OooO0oo().equalsIgnoreCase("CARDDETAILS")) {
            if (!o00Var.OooOO0O().equalsIgnoreCase("CARD_EXP")) {
                if (o00Var.OooOOO()) {
                    UIHelper.OooO00o().OooO00o(arrayList, 1);
                } else {
                    UIHelper.OooO00o().OooO00o(arrayList, 1, new o00("CARD_EXP", this.OooO0O0.getResources().getString(R.string.title_enter_card_validity), "", this.OooO0oo, "CARD", "CARDDETAILS", "4"));
                }
                this.OooOo0.OooOO0O.setTotalSteps(arrayList.size());
                this.OooOo0.OooOO0O.setStep(1);
                return;
            }
            this.OooOo0.OooOO0O.setStep(this.OooOO0o);
            this.OooOO0o--;
            this.OooOo0.OooOO0.getLayoutManager().scrollToPosition(this.OooOO0o);
        }
    }

    public final void OooO00o(String str, String str2, int i10) {
        this.OooOo0.OooO0oO.OooO0o0.setText(str);
        if (str2.isEmpty()) {
            this.OooOo0.OooO0oO.OooO0Oo.setVisibility(8);
        } else {
            this.OooOo0.OooO0oO.OooO0Oo.setText(str2);
        }
        this.OooOo0.OooO0oO.OooO0OO.setImageResource(i10);
    }

    public final void OooO00o(ArrayList arrayList) {
        this.OooOo0.OooOO0O.setTotalSteps(arrayList.size());
        this.OooOo0.OooOO0O.setStep(this.OooOO0o + 1);
        if (arrayList.isEmpty() || arrayList.size() == 1) {
            this.OooOo0.OooOO0O.setVisibility(8);
        }
    }

    public final /* synthetic */ void OooO00o(View view) {
        getOnBackPressedDispatcher().q1ORKN();
    }

    public final N1vNRFSd OooO00o(List list, String str, String str2, String str3) {
        this.OooOOo0 = 0;
        this.OooOOo = false;
        return new N1vNRFSd(this, RFQ3AA8.rjljd6i(this), new OooO0OO(str, str3, list, str2));
    }

    public final void OooO00o() {
        if (LNd998w.oZ7qYn(this).aXYSYCVY(15) == 0) {
            this.OooOOO.aXYSYCVY(this.OooOOOO);
        } else {
            OooO00o("TECHNICAL_ERROR_AUTH_FAILURE");
        }
    }

    public final void OooO00o(JSONObject jSONObject) {
        if (LNd998w.oZ7qYn(this).aXYSYCVY(15) == 0) {
            this.OooOOO.eLbhX59K(this.OooOOOO, new N1vNRFSd.RFQ3AA8(this.OooOOOo.OooO00o(o00Ooo.OooO00o(jSONObject))));
            return;
        }
        OooO00o("TECHNICAL_ERROR_AUTH_FAILURE");
    }

    public final /* synthetic */ void OooO00o(List list) {
        OooO00o(list, this);
    }

    public final void OooO00o(Signature signature, JSONObject jSONObject, String str, String str2, String str3) {
        try {
            String strOptString = jSONObject.optString("txnAmount", "");
            String str4 = (String) jSONObject.getJSONArray("txnId").get(0);
            String strOptString2 = jSONObject.optString("payerAddr", "");
            String strOptString3 = jSONObject.optString("payeeAddr", "");
            String strOptString4 = jSONObject.optString("mobileNumber", "");
            String strOptString5 = jSONObject.optString("appId", "");
            String strOptString6 = jSONObject.optString("deviceId", "");
            String strOptString7 = jSONObject.optString("txnTimestamp", "");
            String strOptString8 = jSONObject.optString(SDKConstants.PG_BIO_AUTH_REF, "");
            o000Oo0.OooO00o("KeyStoreAlias Signature", strOptString4 + "|" + strOptString5 + "|" + strOptString8);
            signature.update((strOptString + "|" + str4 + "|" + strOptString2 + "|" + strOptString3 + "|" + strOptString5 + "|" + strOptString4 + "|" + strOptString6 + "|" + str + "|" + strOptString7).getBytes(StandardCharsets.UTF_8));
            String strEncodeToString = Base64.encodeToString(signature.sign(), 2);
            if (!strOptString8.isEmpty() && !strOptString7.isEmpty() && !str.isEmpty()) {
                String strEncodeToString2 = Base64.encodeToString(("{ \"version\": \"1.0\", \"credType\": \"" + str + "\", \"ki\":\"" + strOptString8 + "\", \"owner\": \"DEVICE-OS\", \"signatureValue\": \"" + strEncodeToString + "\", \"signatureType\": \"" + OooOOO.OooO00o + "\", \"timestamp\": \"" + strOptString7 + "\" }").getBytes(), 2);
                final ArrayList arrayList = new ArrayList();
                o00 o00Var = new o00("", "", "", str, str2, str3, "");
                o00Var.OooO0O0(strEncodeToString2);
                arrayList.add(o00Var);
                this.OooOo00.execute(new Runnable() { // from class: hu.AAnYcst
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.OooO0O0(arrayList);
                    }
                });
                finish();
                return;
            }
            OooO00o("TECHNICAL_ERROR_SALT_ERROR");
        } catch (Exception e10) {
            if (e10 instanceof KeyPermanentlyInvalidatedException) {
                OooO00o("TECHNICAL_ERROR_INVALID_KEY");
            } else {
                OooO00o("TECHNICAL_ERROR");
            }
        }
    }

    public final void OooO00o(String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(AddMoneyConstants.THIRD_PARTY_ERROR, str);
        OooO0o().OooO00o().OooO0O0().send(1, bundle);
        finish();
    }

    public final /* synthetic */ void OooO00o(View view, int i10) {
        dispatchKeyEvent(new KeyEvent(0, i10));
        if (i10 != 66) {
            if (i10 == 67) {
                this.OooOO0O.OooO0Oo();
                return;
            } else {
                if (i10 == -999) {
                    this.OooOO0O.OooO00o();
                    return;
                }
                return;
            }
        }
        o00 o00VarOooO00o = this.OooOO0O.OooO00o(this.OooOO0o);
        int length = this.OooOO0O.OooO0oO().length();
        if (o00VarOooO00o != null && length < Integer.parseInt(o00VarOooO00o.OooOO0o())) {
            this.OooOO0O.OooO00o("ERROR-IV", UIHelper.OooO00o().OooO00o(this, o00VarOooO00o.OooO0OO(), o00VarOooO00o.OooOO0(), o00VarOooO00o.OooO0oo(), o00VarOooO00o.OooOO0o()));
            return;
        }
        if (this.OooOo0.OooO0o.getSubmitButtonText().equalsIgnoreCase("Next") && this.OooO0oo.equalsIgnoreCase("setBioAuth")) {
            this.OooOO0O.OooO00o(this.OooOO0o).OooO0O0(this.OooOO0O.OooO0oO());
            OooO0OO(this.OooOO0O.OooO0o0(), this.OooO0oo, "BIOAUTH", "initial");
            OooO00o();
            return;
        }
        if (this.OooOO0O.getItemCount() > 1) {
            this.OooOO0O.OooO00o(this.OooOO0o).OooO0O0(this.OooOO0O.OooO0oO());
            if (o00VarOooO00o != null && o00VarOooO00o.OooOO0O() != null && o00VarOooO00o.OooOO0O().equalsIgnoreCase("CARD_EXP")) {
                o00VarOooO00o.OooO0O0(this.OooOO0O.OooO00o(this.OooOO0o - 1).OooO0o() + this.OooOO0O.OooO00o(this.OooOO0o).OooO0o());
            }
            if (this.OooOO0o < this.OooOO0O.getItemCount() && !this.OooOo0.OooO0o.getSubmitButtonText().equalsIgnoreCase(SFMiYa.EDIT_DONE)) {
                this.OooOO0O.OooOO0();
                int i11 = this.OooOO0o;
                this.OooOO0o = i11 + 1;
                this.OooOo0.OooOO0O.setStep(i11 + 2);
                this.OooOo0.OooOO0.getLayoutManager().scrollToPosition(this.OooOO0o);
                if (this.OooOO0o == this.OooOO0O.getItemCount() - 1) {
                    this.OooOo0.OooO0o.setSubmitButtonText(SFMiYa.EDIT_DONE);
                    this.OooOO0O.OooO00o(this.OooOO0o).OooO0OO(this.OooOO0O.OooO00o(this.OooOO0o - 1).OooO0o());
                    return;
                }
                return;
            }
            if (this.OooOo0.OooO0o.getSubmitButtonText().equalsIgnoreCase(SFMiYa.EDIT_DONE)) {
                if (o00VarOooO00o != null && o00VarOooO00o.OooO0o() != null && o00VarOooO00o.OooO0oO() != null && o00VarOooO00o.OooO0o().equalsIgnoreCase(o00VarOooO00o.OooO0oO())) {
                    this.OooOo00.execute(new Runnable() { // from class: hu.XbU7b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.OooO();
                        }
                    });
                    finish();
                    return;
                }
                this.OooOo0.OooOO0O.setStep(this.OooOO0o);
                this.OooOO0O.OooO00o(this.OooOO0o).OooO0OO("");
                int i12 = this.OooOO0o - 1;
                this.OooOO0o = i12;
                this.OooOO0O.OooO00o(i12).OooO00o("PIN didn't match. Try Again.");
                this.OooOo0.OooOO0.getLayoutManager().scrollToPosition(this.OooOO0o);
                this.OooOo0.OooO0o.setSubmitButtonText("Next");
                return;
            }
            if (this.OooOo0.OooO0o.getSubmitButtonText().equalsIgnoreCase("Check") || this.OooOo0.OooO0o.getSubmitButtonText().equalsIgnoreCase("Pay") || this.OooOo0.OooO0o.getSubmitButtonText().equalsIgnoreCase("Set")) {
                this.OooOo00.execute(new Runnable() { // from class: hu.W7Cnq5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.OooOO0();
                    }
                });
                finish();
                return;
            }
            return;
        }
        if (this.OooOo0.OooO0o.getSubmitButtonText().equalsIgnoreCase("Check") || this.OooOo0.OooO0o.getSubmitButtonText().equalsIgnoreCase("Pay") || this.OooOo0.OooO0o.getSubmitButtonText().equalsIgnoreCase(SFMiYa.EDIT_DONE) || this.OooOo0.OooO0o.getSubmitButtonText().equalsIgnoreCase("Set")) {
            String str = this.OooOOoo;
            if (str != null && str.equalsIgnoreCase("FLOW_LITE_TOP_UP")) {
                this.OooO0OO.OooO0O0(this.OooOO0O.OooO0oO());
                return;
            }
            this.OooOO0O.OooO00o(this.OooOO0o).OooO0O0(this.OooOO0O.OooO0oO());
            this.OooOo00.execute(new Runnable() { // from class: hu.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.OooOO0O();
                }
            });
            finish();
        }
    }

    public final String OooO00o(o00 o00Var, o000O0O0 o000o0o0) {
        try {
            if (o000o0o0.OooO0O0().contains("AADHAAR")) {
                if (!o000o0o0.OooO00o().isEmpty()) {
                    OooO00o("otp_type_aadhaar", o000o0o0.OooO00o());
                    o000Oo0.OooO0O0(qYkcJkCHDCbfS.EOuI, o000o0o0.OooO00o());
                    return (o00Var.OooOO0().equalsIgnoreCase("otp") && o00Var.OooO0oo().equalsIgnoreCase("AADHAAR")) ? o000o0o0.OooO00o() : "";
                }
            } else if (!o000o0o0.OooO00o().isEmpty()) {
                OooO00o("otp_type_bank", o000o0o0.OooO00o());
                o000Oo0.OooO0O0("BANK OTP", o000o0o0.OooO00o());
                String strOooO00o = o000o0o0.OooO00o();
                if (o00Var.OooOO0().equalsIgnoreCase("otp") && o00Var.OooO0oo().equalsIgnoreCase("SMS")) {
                    return strOooO00o;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public final void OooO00o(List list, Context context) {
        String str = LXsi.fvuFqy;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!((o00) list.get(i10)).OooO0OO().equalsIgnoreCase("RE-ENTER PIN")) {
                arrayList.add((o00) list.get(i10));
            }
        }
        JSONObject jSONObjectOooO = this.OooO0oO.OooO();
        String strOptString = jSONObjectOooO.optString("pidData", "");
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            try {
                String strOooOO0 = ((o00) arrayList.get(i11)).OooOO0();
                String strOooO0oo = ((o00) arrayList.get(i11)).OooO0oo();
                this.OooO0oO.OooO().put("credential", ((o00) arrayList.get(i11)).OooO0o());
                JSONArray jSONArray = new JSONArray();
                int i12 = 0;
                while (i12 < this.OooO0oO.OooO0o0().length()) {
                    jSONObjectOooO.put("txnId", this.OooO0oO.OooOO0O().get(i12));
                    jSONObjectOooO.put("credType", this.OooO0oO.OooO0o0().get(i12));
                    jSONArray.put(((GetCredential) context).OooO0o().OooO00o().OooO0OO().OooO00o(jSONObjectOooO));
                    o000Oo0.OooO0O0("CL saltHashArray", jSONArray.toString());
                    int i13 = i12;
                    o000O00 o000o00OooO00o = ((GetCredential) context).OooO0o().OooO00o().OooO00o().OooO00o(jSONArray.getString(i12), strOooOO0, strOooO0oo, jSONObjectOooO, "UPI");
                    if (o000o00OooO00o != null) {
                        ((GetCredential) context).OooO0o().OooO00o(this.OooO0oO.OooO0o0().getString(i13), o0000O0.OooO00o(o000o00OooO00o));
                    }
                    i12 = i13 + 1;
                }
                ((GetCredential) context).OooO0o().OooO0O0(strOooO0oo, ((GetCredential) context).OooO0o().OooO0Oo().toString());
            } catch (Exception e10) {
                o000Oo0.OooO00o(this.OooO00o, e10);
            }
        }
        if (this.OooO0oO.OooO0O0() != null ? Boolean.parseBoolean(this.OooO0oO.OooO0O0().optString("getDeviceDetails", SDKConstants.FALSE)) : false) {
            GetCredential getCredential = (GetCredential) context;
            getCredential.OooO0o().OooO0O0("det", getCredential.OooO0o().OooO00o().OooO00o().OooO0O0(this.OooO0oO.OooO(), new o000000O(context).OooO0O0()));
        }
        if (!strOptString.isEmpty()) {
            try {
                String strOooO00o = ((GetCredential) context).OooO0o().OooO00o().OooO00o().OooO00o(jSONObjectOooO, strOptString);
                o000Oo0.OooO00o("Encrypted PID", strOooO00o);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", "");
                    Object obj = JSONObject.NULL;
                    jSONObject.put("hmac", obj);
                    jSONObject.put("ki", obj);
                    jSONObject.put(Ac.RFQ3AA8.GTM_KEY_PDP_PID_TXT, obj);
                    jSONObject.put("skey", obj);
                    jSONObject.put(str, obj);
                    jSONObject.put("encryptedBase64String", strOooO00o);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("data", jSONObject);
                    jSONObject2.put(str, "AADHAAR");
                    jSONObject2.put("subtype", "UIDFACE");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("setMpin", jSONObject2.toString());
                    ((GetCredential) context).OooO0o().OooO0O0("UIDFACE", jSONObject3.toString());
                } catch (Exception e11) {
                    o000Oo0.OooO00o(this.OooO00o, e11);
                }
            } catch (Exception unused) {
                o000Oo0.OooO00o("Exception in", "PID_DATA");
            }
        }
        Bundle bundle = new Bundle();
        GetCredential getCredential2 = (GetCredential) context;
        bundle.putSerializable("credBlocks", getCredential2.OooO0o().OooO0o());
        getCredential2.OooO0o().OooO00o().OooO0O0().send(1, bundle);
    }
}
