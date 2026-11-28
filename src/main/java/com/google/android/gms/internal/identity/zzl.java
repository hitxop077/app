package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Bv3FS;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzl extends AbstractSafeParcelable implements Bv3FS {
    public final Status njNibPNp;
    public static final zzl vo5p9AUA = new zzl(Status.fdmP9GD);
    public static final Parcelable.Creator<zzl> CREATOR = new CPitRVD();

    public zzl(Status status) {
        this.njNibPNp = status;
    }

    @Override // com.google.android.gms.common.api.Bv3FS
    public final Status ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
