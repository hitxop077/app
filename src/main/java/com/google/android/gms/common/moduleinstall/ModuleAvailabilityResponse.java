package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import xfksue.N1vNRFSd;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ModuleAvailabilityResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleAvailabilityResponse> CREATOR = new N1vNRFSd();
    public final boolean njNibPNp;
    public final int vo5p9AUA;

    public ModuleAvailabilityResponse(boolean z10, int i10) {
        this.njNibPNp = z10;
        this.vo5p9AUA = i10;
    }

    public int q1ORKN() {
        return this.vo5p9AUA;
    }

    public boolean qLLw0g() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.eLbhX59K(parcel, 1, qLLw0g());
        AAnYcst.yxejkub(parcel, 2, q1ORKN());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
