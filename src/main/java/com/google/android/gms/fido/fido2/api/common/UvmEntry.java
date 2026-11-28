package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import yyn8q.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class UvmEntry extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UvmEntry> CREATOR = new JmXmcSi();
    public final short gmzPK;
    public final int njNibPNp;
    public final short vo5p9AUA;

    public UvmEntry(int i10, short s10, short s11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = s10;
        this.gmzPK = s11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UvmEntry)) {
            return false;
        }
        UvmEntry uvmEntry = (UvmEntry) obj;
        return this.njNibPNp == uvmEntry.njNibPNp && this.vo5p9AUA == uvmEntry.vo5p9AUA && this.gmzPK == uvmEntry.gmzPK;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Short.valueOf(this.vo5p9AUA), Short.valueOf(this.gmzPK));
    }

    public short q1ORKN() {
        return this.gmzPK;
    }

    public short qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, yxejkub());
        yp21t1.AAnYcst.eImdmIyv(parcel, 2, qLLw0g());
        yp21t1.AAnYcst.eImdmIyv(parcel, 3, q1ORKN());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.njNibPNp;
    }
}
