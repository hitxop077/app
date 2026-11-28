package com.paytmbank.walletnew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JnqQe implements KFGW4MXH {
    public static JnqQe eLbhX59K;
    public final KFGW4MXH aXYSYCVY;
    public final KFGW4MXH eszJ2B0a;

    public JnqQe(KFGW4MXH kfgw4mxh, KFGW4MXH kfgw4mxh2) {
        this.eszJ2B0a = kfgw4mxh;
        this.aXYSYCVY = kfgw4mxh2;
    }

    public static JnqQe wtGiK9b(KFGW4MXH kfgw4mxh, KFGW4MXH kfgw4mxh2) {
        if (eLbhX59K == null) {
            eLbhX59K = new JnqQe(kfgw4mxh, kfgw4mxh2);
        }
        return eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        this.eszJ2B0a.a(str);
        this.aXYSYCVY.a(str);
        eLbhX59K = null;
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void mK94T(DuP75 duP75, String str) {
        this.aXYSYCVY.mK94T(duP75, str);
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void q1ORKN(DuP75 duP75, String str, double d10, String str2, boolean z10) {
        this.aXYSYCVY.q1ORKN(duP75, str, d10, str2, z10);
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void uTIfLNK0(DuP75 duP75, String str, String str2, boolean z10) {
        this.aXYSYCVY.uTIfLNK0(duP75, str, str2, z10);
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void yxejkub(DuP75 duP75, String str, String str2) {
        this.aXYSYCVY.yxejkub(duP75, str, str2);
    }
}
