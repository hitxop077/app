package com.google.android.gms.internal.icing;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI extends U080F {
    public final AXWzg4r aXYSYCVY;
    public final Context eszJ2B0a;

    public Lx1jI(Context context, AXWzg4r aXWzg4r) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.eszJ2B0a = context;
        this.aXYSYCVY = aXWzg4r;
    }

    @Override // com.google.android.gms.internal.icing.U080F
    public final AXWzg4r aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof U080F) {
            U080F u080f = (U080F) obj;
            if (this.eszJ2B0a.equals(u080f.eszJ2B0a()) && this.aXYSYCVY.equals(u080f.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.icing.U080F
    public final Context eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.eszJ2B0a);
        String strValueOf2 = String.valueOf(this.aXYSYCVY);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 46 + strValueOf2.length());
        sb2.append("FlagsContext{context=");
        sb2.append(strValueOf);
        sb2.append(", hermeticFileOverrides=");
        sb2.append(strValueOf2);
        sb2.append("}");
        return sb2.toString();
    }
}
