package com.google.android.play.core.integrity;

import android.app.Activity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class D4KLUvX extends RFQ3AA8.AAnYcst.MY3jR {
    public Activity aXYSYCVY;
    public RFQ3AA8.AAnYcst.AbstractC0861AAnYcst eLbhX59K;
    public int eszJ2B0a;
    public byte zDWsfFRp;

    @Override // com.google.android.play.core.integrity.RFQ3AA8.AAnYcst.MY3jR
    public final RFQ3AA8.AAnYcst.MY3jR aXYSYCVY(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Null activity");
        }
        this.aXYSYCVY = activity;
        return this;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.AAnYcst.MY3jR
    public final RFQ3AA8.AAnYcst.MY3jR eLbhX59K(RFQ3AA8.AAnYcst.AbstractC0861AAnYcst abstractC0861AAnYcst) {
        if (abstractC0861AAnYcst == null) {
            throw new NullPointerException("Null standardIntegrityResponse");
        }
        this.eLbhX59K = abstractC0861AAnYcst;
        return this;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.AAnYcst.MY3jR
    public final RFQ3AA8.AAnYcst eszJ2B0a() {
        Activity activity;
        RFQ3AA8.AAnYcst.AbstractC0861AAnYcst abstractC0861AAnYcst;
        if (this.zDWsfFRp == 1 && (activity = this.aXYSYCVY) != null && (abstractC0861AAnYcst = this.eLbhX59K) != null) {
            return new FtRxP0tp(this.eszJ2B0a, activity, abstractC0861AAnYcst, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zDWsfFRp == 0) {
            sb2.append(" typeCode");
        }
        if (this.aXYSYCVY == null) {
            sb2.append(" activity");
        }
        if (this.eLbhX59K == null) {
            sb2.append(" standardIntegrityResponse");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.AAnYcst.MY3jR
    public final RFQ3AA8.AAnYcst.MY3jR zDWsfFRp(int i10) {
        this.eszJ2B0a = i10;
        this.zDWsfFRp = (byte) 1;
        return this;
    }
}
