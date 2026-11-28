package net.one97.paytm.postpaymentsdk.view.custom;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AjKBk {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public AjKBk(String str, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AjKBk)) {
            return false;
        }
        AjKBk ajKBk = (AjKBk) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, ajKBk.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, ajKBk.aXYSYCVY);
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "MetaInfoRow(label=" + this.eszJ2B0a + ", value=" + this.aXYSYCVY + ")";
    }
}
