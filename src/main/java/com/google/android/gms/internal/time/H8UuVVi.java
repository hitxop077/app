package com.google.android.gms.internal.time;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class H8UuVVi {
    public final zzi aXYSYCVY;
    public final cfjx7a8d.AAnYcst eLbhX59K;
    public final zzg eszJ2B0a;
    public final AjKBk ivfTYNl;
    public final AjKBk zDWsfFRp;

    public H8UuVVi(zzg zzgVar, zzi zziVar, cfjx7a8d.AAnYcst aAnYcst, List list, List list2) {
        Objects.requireNonNull(zzgVar);
        this.eszJ2B0a = zzgVar;
        Objects.requireNonNull(zziVar);
        this.aXYSYCVY = zziVar;
        Objects.requireNonNull(aAnYcst);
        this.eLbhX59K = aAnYcst;
        this.ivfTYNl = AjKBk.zzj(list);
        this.zDWsfFRp = AjKBk.zzj(list2);
    }

    public final zzg aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final zzi eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H8UuVVi)) {
            return false;
        }
        H8UuVVi h8UuVVi = (H8UuVVi) obj;
        return Objects.equals(this.eszJ2B0a, h8UuVVi.eszJ2B0a) && Objects.equals(this.aXYSYCVY, h8UuVVi.aXYSYCVY) && Objects.equals(this.eLbhX59K, h8UuVVi.eLbhX59K) && Objects.equals(this.zDWsfFRp, h8UuVVi.zDWsfFRp) && Objects.equals(this.ivfTYNl, h8UuVVi.ivfTYNl);
    }

    public final cfjx7a8d.AAnYcst eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final int hashCode() {
        return Objects.hash(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
    }

    public final AjKBk ivfTYNl() {
        return this.ivfTYNl;
    }

    public final String toString() {
        AjKBk ajKBk = this.ivfTYNl;
        AjKBk ajKBk2 = this.zDWsfFRp;
        cfjx7a8d.AAnYcst aAnYcst = this.eLbhX59K;
        zzi zziVar = this.aXYSYCVY;
        return "InternalTimeSignal{estimatedError=" + String.valueOf(this.eszJ2B0a) + ", currentTime=" + String.valueOf(zziVar) + ", acquisitionTicks=" + String.valueOf(aAnYcst) + ", futureUnixEpochClockAdjustments=" + String.valueOf(ajKBk2) + ", pastUnixEpochClockAdjustments=" + String.valueOf(ajKBk) + "}";
    }

    public final AjKBk zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
