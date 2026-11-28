package org.npci.upi.security.pinactivitycomponent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o00O0O extends Exception {
    public int OooO00o;
    public String OooO0O0;

    public o00O0O(o00Oo0 o00oo0) {
        super(o00oo0.OooO0OO());
        this.OooO00o = o00oo0.OooO0O0();
        this.OooO0O0 = o00oo0.OooO0OO();
    }

    public int OooO00o() {
        return this.OooO00o;
    }

    public String OooO0O0() {
        return this.OooO0O0;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "Error " + this.OooO00o + " : " + this.OooO0O0;
    }
}
