package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class zzg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzg> CREATOR;
    public final long njNibPNp;
    public final int vo5p9AUA;

    static {
        new zzg(0L, 0);
        CREATOR = new PmBelf();
    }

    public zzg(long j10, int i10) {
        if (i10 < 0 || i10 > 999999999) {
            throw new cfjx7a8d.N1vNRFSd("Nano adjustment should be in the range 0 to 999,999,999");
        }
        this.njNibPNp = j10;
        this.vo5p9AUA = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzg)) {
            return false;
        }
        zzg zzgVar = (zzg) obj;
        return this.njNibPNp == zzgVar.njNibPNp && this.vo5p9AUA == zzgVar.vo5p9AUA;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA));
    }

    public final boolean q1ORKN() {
        return this.njNibPNp < 0;
    }

    public final long qLLw0g() {
        return ZnYtB8l.eszJ2B0a(ZnYtB8l.aXYSYCVY(this.njNibPNp, 1000L), this.vo5p9AUA / 1000000);
    }

    public final String toString() {
        return "ParcelableDuration{seconds=" + this.njNibPNp + ", nano=" + this.vo5p9AUA + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.oyaOvpOs(parcel, 1, this.njNibPNp);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final boolean yxejkub() {
        return this.njNibPNp == 0 && this.vo5p9AUA == 0;
    }
}
