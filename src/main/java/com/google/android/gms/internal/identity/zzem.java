package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzem> CREATOR = new ZTkvew3();
    public final String gmzPK;
    public final List njNibPNp;
    public final PendingIntent vo5p9AUA;

    public zzem(List list, PendingIntent pendingIntent, String str) {
        this.njNibPNp = list == null ? CuakH3s9.zzi() : CuakH3s9.zzj(list);
        this.vo5p9AUA = pendingIntent;
        this.gmzPK = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.nyeBEo(parcel, 1, list, false);
        AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
