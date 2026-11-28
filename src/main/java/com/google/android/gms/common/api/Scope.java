package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new JmXmcSi();
    public final int njNibPNp;
    public final String vo5p9AUA;

    public Scope(int i10, String str) {
        f5zilcb.VVpVRy.oZ7qYn(str, "scopeUri must not be null or empty");
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.vo5p9AUA.equals(((Scope) obj).vo5p9AUA);
        }
        return false;
    }

    public int hashCode() {
        return this.vo5p9AUA.hashCode();
    }

    public String qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.mK94T(parcel, 2, qLLw0g(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public Scope(String str) {
        this(1, str);
    }
}
