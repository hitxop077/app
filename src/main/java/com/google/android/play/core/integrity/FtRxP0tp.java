package com.google.android.play.core.integrity;

import android.app.Activity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FtRxP0tp extends RFQ3AA8.AAnYcst {
    public final Activity aXYSYCVY;
    public final RFQ3AA8.AAnYcst.AbstractC0861AAnYcst eLbhX59K;
    public final int eszJ2B0a;

    public /* synthetic */ FtRxP0tp(int i10, Activity activity, RFQ3AA8.AAnYcst.AbstractC0861AAnYcst abstractC0861AAnYcst, KpPYc30 kpPYc30) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = activity;
        this.eLbhX59K = abstractC0861AAnYcst;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.AAnYcst
    public final RFQ3AA8.AAnYcst.AbstractC0861AAnYcst eLbhX59K() {
        return this.eLbhX59K;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RFQ3AA8.AAnYcst) {
            RFQ3AA8.AAnYcst aAnYcst = (RFQ3AA8.AAnYcst) obj;
            if (this.eszJ2B0a == aAnYcst.zDWsfFRp() && this.aXYSYCVY.equals(aAnYcst.eszJ2B0a()) && this.eLbhX59K.equals(aAnYcst.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.AAnYcst
    public final Activity eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int hashCode() {
        return ((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    public final String toString() {
        RFQ3AA8.AAnYcst.AbstractC0861AAnYcst abstractC0861AAnYcst = this.eLbhX59K;
        return "StandardIntegrityDialogRequest{typeCode=" + this.eszJ2B0a + ", activity=" + this.aXYSYCVY.toString() + ", standardIntegrityResponse=" + abstractC0861AAnYcst.toString() + "}";
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.AAnYcst
    public final int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
