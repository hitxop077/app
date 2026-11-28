package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class WU4rYI extends Vaeqw {
    public final com.google.common.base.RkdvoZ aXYSYCVY;
    public final Context eszJ2B0a;

    public WU4rYI(Context context, com.google.common.base.RkdvoZ rkdvoZ) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.eszJ2B0a = context;
        this.aXYSYCVY = rkdvoZ;
    }

    @Override // com.google.android.gms.internal.measurement.Vaeqw
    public final com.google.common.base.RkdvoZ aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        com.google.common.base.RkdvoZ rkdvoZ;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Vaeqw) {
            Vaeqw vaeqw = (Vaeqw) obj;
            if (this.eszJ2B0a.equals(vaeqw.eszJ2B0a()) && ((rkdvoZ = this.aXYSYCVY) != null ? rkdvoZ.equals(vaeqw.aXYSYCVY()) : vaeqw.aXYSYCVY() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.Vaeqw
    public final Context eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        com.google.common.base.RkdvoZ rkdvoZ = this.aXYSYCVY;
        return iHashCode ^ (rkdvoZ == null ? 0 : rkdvoZ.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + String.valueOf(this.eszJ2B0a) + ", hermeticFileOverrides=" + String.valueOf(this.aXYSYCVY) + "}";
    }
}
