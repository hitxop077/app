package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new XDcqeica();
    public final int gmzPK;
    public final Long njNibPNp;
    public final String vo5p9AUA;

    public zzk(Long l10, String str, int i10) {
        this.njNibPNp = l10;
        Objects.requireNonNull(str);
        this.vo5p9AUA = str;
        this.gmzPK = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzk)) {
            return false;
        }
        zzk zzkVar = (zzk) obj;
        return this.gmzPK == zzkVar.gmzPK && Objects.equals(this.njNibPNp, zzkVar.njNibPNp) && Objects.equals(this.vo5p9AUA, zzkVar.vo5p9AUA);
    }

    public final int hashCode() {
        return Objects.hash(this.njNibPNp, this.vo5p9AUA, Integer.valueOf(this.gmzPK));
    }

    public final Long q1ORKN() {
        return this.njNibPNp;
    }

    public final int qLLw0g() {
        return this.gmzPK;
    }

    public final String toString() {
        return "GlobalState{basicPhysicalTickerErrorRateMicrosPerSecond=" + this.njNibPNp + ", timeSignalIntentAction='" + this.vo5p9AUA + ", clockErrorConfidence=" + this.gmzPK + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Long l10 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.bsO5Vo(parcel, 1, l10, false);
        yp21t1.AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final String yxejkub() {
        return this.vo5p9AUA;
    }
}
