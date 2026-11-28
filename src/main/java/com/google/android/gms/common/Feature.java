package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import uchv3v.NUIvmoc;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new NUIvmoc();
    public final long gmzPK;
    public final String njNibPNp;
    public final int vo5p9AUA;
    public final boolean zYD7SXW6;

    public Feature(String str, int i10, long j10, boolean z10) {
        this.njNibPNp = str;
        this.vo5p9AUA = i10;
        this.gmzPK = j10;
        this.zYD7SXW6 = z10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (Lx1jI.eszJ2B0a(q1ORKN(), feature.q1ORKN()) && yxejkub() == feature.yxejkub() && qLLw0g() == feature.qLLw0g()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(q1ORKN(), Long.valueOf(yxejkub()), Boolean.valueOf(qLLw0g()));
    }

    public String q1ORKN() {
        return this.njNibPNp;
    }

    public boolean qLLw0g() {
        return this.zYD7SXW6;
    }

    public final String toString() {
        Lx1jI.MY3jR mY3jRELbhX59K = Lx1jI.eLbhX59K(this);
        mY3jRELbhX59K.eszJ2B0a("name", q1ORKN());
        mY3jRELbhX59K.eszJ2B0a("version", Long.valueOf(yxejkub()));
        mY3jRELbhX59K.eszJ2B0a("is_fully_rolled_out", Boolean.valueOf(qLLw0g()));
        return mY3jRELbhX59K.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, q1ORKN(), false);
        AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        AAnYcst.oyaOvpOs(parcel, 3, yxejkub());
        AAnYcst.eLbhX59K(parcel, 4, qLLw0g());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public long yxejkub() {
        long j10 = this.gmzPK;
        return j10 == -1 ? this.vo5p9AUA : j10;
    }

    public Feature(String str, long j10) {
        this(str, -1, j10, false);
    }
}
