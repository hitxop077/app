package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import r6cky.N1vNRFSd;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class DeviceMetaData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceMetaData> CREATOR = new N1vNRFSd();
    public long gmzPK;
    public final int njNibPNp;
    public boolean vo5p9AUA;
    public final boolean zYD7SXW6;

    public DeviceMetaData(int i10, boolean z10, long j10, boolean z11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = z10;
        this.gmzPK = j10;
        this.zYD7SXW6 = z11;
    }

    public boolean q1ORKN() {
        return this.zYD7SXW6;
    }

    public long qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.eLbhX59K(parcel, 2, yxejkub());
        AAnYcst.oyaOvpOs(parcel, 3, qLLw0g());
        AAnYcst.eLbhX59K(parcel, 4, q1ORKN());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public boolean yxejkub() {
        return this.vo5p9AUA;
    }
}
