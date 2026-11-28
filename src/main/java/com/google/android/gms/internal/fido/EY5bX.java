package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EY5bX extends Qq2TyU2J {
    public final String njNibPNp;

    public EY5bX(String str) {
        this.njNibPNp = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        Qq2TyU2J qq2TyU2J = (Qq2TyU2J) obj;
        qq2TyU2J.zza();
        String str = this.njNibPNp;
        int length = str.length();
        String str2 = ((EY5bX) qq2TyU2J).njNibPNp;
        return length != str2.length() ? str.length() - str2.length() : str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && EY5bX.class == obj.getClass()) {
            return this.njNibPNp.equals(((EY5bX) obj).njNibPNp);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{3, this.njNibPNp});
    }

    public final String toString() {
        return "\"" + this.njNibPNp + "\"";
    }

    @Override // com.google.android.gms.internal.fido.Qq2TyU2J
    public final int zza() {
        return 3;
    }
}
