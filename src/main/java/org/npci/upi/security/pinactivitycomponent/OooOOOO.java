package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.os.ResultReceiver;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class OooOOOO {
    public o0OoOo0 OooO;
    public final Map OooO00o;
    public final Context OooO0O0;
    public final Properties OooO0OO;
    public final Properties OooO0Oo;
    public final o00O000 OooO0o;
    public final Properties OooO0o0;
    public o00000 OooO0oO;
    public final Locale OooO0oo;
    public o0000oo OooOO0;
    public oo0o0Oo OooOO0O;

    public OooOOOO(Context context, o0000oo o0000ooVar) {
        HashMap map = new HashMap();
        this.OooO00o = map;
        this.OooOO0 = o0000ooVar;
        Locale localeOooO0Oo = o0000ooVar.OooO0Oo();
        this.OooO0oo = localeOooO0Oo;
        this.OooO0O0 = context;
        this.OooO = o0000ooVar.OooO00o();
        this.OooO0o0 = OooO00o("cl-app.properties");
        this.OooO0OO = OooO00o("validation.properties");
        this.OooO0Oo = OooO00o("version.properties");
        if (localeOooO0Oo != null) {
            map.put(localeOooO0Oo.getLanguage(), OooO00o("cl-messages_" + localeOooO0Oo.getLanguage() + ".properties"));
        } else {
            Locale locale = new Locale("en_US");
            map.put(locale.getLanguage(), OooO00o("cl-messages_" + locale.getLanguage() + ".properties"));
        }
        this.OooOO0O = o0000ooVar.OooO0O0();
        this.OooO0o = new o00O000(this);
        if (o0000ooVar.OooO00o() == null || o0000ooVar.OooO0OO() == null) {
            return;
        }
        this.OooO0oO = new o00000(this.OooO, this.OooOO0O, o0000ooVar.OooO0OO());
    }

    public Properties OooO00o(String str) {
        Properties properties = new Properties();
        try {
            properties.load(this.OooO0O0.getAssets().open(str));
            return properties;
        } catch (IOException e10) {
            o000Oo0.OooO0O0("AssetsPropertyReader", e10.toString());
            return properties;
        }
    }

    public String OooO0O0(String str) {
        Properties properties = this.OooO0Oo;
        if (properties != null) {
            return properties.getProperty(str);
        }
        return null;
    }

    public o00O000 OooO0OO() {
        return this.OooO0o;
    }

    public ResultReceiver OooO0O0() {
        o0000oo o0000ooVar = this.OooOO0;
        if (o0000ooVar == null) {
            return null;
        }
        return o0000ooVar.OooO0o0();
    }

    public o00000 OooO00o() {
        o0000oo o0000ooVar;
        if (this.OooO0oO == null && (o0000ooVar = this.OooOO0) != null) {
            this.OooO = o0000ooVar.OooO00o();
            this.OooO0oO = new o00000(this.OooOO0.OooO00o(), this.OooOO0.OooO0O0(), this.OooOO0.OooO0OO());
        }
        o000Oo0.OooO00o("get Encryptor");
        o000Oo0.OooO00o("Input Analyzer :" + this.OooOO0);
        return this.OooO0oO;
    }
}
