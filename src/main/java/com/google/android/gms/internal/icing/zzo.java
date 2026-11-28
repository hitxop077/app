package com.google.android.gms.internal.icing;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzo extends AbstractSafeParcelable implements com.google.android.gms.common.api.Bv3FS {
    public static final Parcelable.Creator<zzo> CREATOR = new S9Hj6Bxi();
    public String[] gmzPK;
    public Status njNibPNp;
    public List vo5p9AUA;

    public zzo(Status status, List list, String[] strArr) {
        this.njNibPNp = status;
        this.vo5p9AUA = list;
        this.gmzPK = strArr;
    }

    @Override // com.google.android.gms.common.api.Bv3FS
    public final Status ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.jdF33N(parcel, 2, this.vo5p9AUA, false);
        yp21t1.AAnYcst.eTQUrp(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
