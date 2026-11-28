package com.paytm.android.pd.tomobilenew.usecase;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public List aXYSYCVY;
    public Integer eLbhX59K;
    public boolean eszJ2B0a;

    public final RFQ3AA8 aXYSYCVY(List list) {
        this.aXYSYCVY = list;
        return this;
    }

    public final RFQ3AA8 eLbhX59K(boolean z10) {
        this.eszJ2B0a = z10;
        return this;
    }

    public final AAnYcst eszJ2B0a() {
        return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
    }

    public final RFQ3AA8 zDWsfFRp(Integer num) {
        this.eLbhX59K = num;
        return this;
    }
}
