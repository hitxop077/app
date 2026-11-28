package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class OooOo00 extends Exception {
    public String OooO00o;
    public String OooO0O0;
    public String OooO0OO;
    public Context OooO0Oo;

    public OooOo00(Context context, String str, String str2, Throwable th2) {
        super(th2);
        this.OooO00o = str;
        this.OooO0O0 = str2;
        this.OooO0Oo = context;
        this.OooO0OO = OooO0OO();
    }

    public String OooO00o() {
        return this.OooO00o;
    }

    public String OooO0O0() {
        return this.OooO0OO;
    }

    public final String OooO0OO() {
        InputStream inputStreamOpen;
        Properties properties = new Properties();
        try {
            inputStreamOpen = this.OooO0Oo.getAssets().open("cl-messages_en_us.properties");
        } catch (IOException e10) {
            o000Oo0.OooO00o(e10);
            inputStreamOpen = null;
        }
        try {
            properties.load(inputStreamOpen);
        } catch (IOException e11) {
            o000Oo0.OooO00o(e11);
        }
        return properties.getProperty(this.OooO0O0);
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.OooO0O0;
    }

    public OooOo00(Context context, String str, String str2) {
        this.OooO00o = str;
        this.OooO0O0 = str2;
        this.OooO0Oo = context;
        this.OooO0OO = OooO0OO();
    }

    public OooOo00(String str) {
        this.OooO00o = str;
    }

    public OooOo00(String str, String str2) {
        this.OooO00o = str;
        this.OooO0OO = str2;
    }
}
