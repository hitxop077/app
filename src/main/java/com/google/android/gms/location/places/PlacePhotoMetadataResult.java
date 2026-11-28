package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Bv3FS;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p3rp13dp.AAnYcst;
import p3rp13dp.W7Cnq5;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class PlacePhotoMetadataResult extends AbstractSafeParcelable implements Bv3FS {
    public static final Parcelable.Creator<PlacePhotoMetadataResult> CREATOR = new W7Cnq5();
    public final AAnYcst gmzPK;
    public final Status njNibPNp;
    public final DataHolder vo5p9AUA;

    public PlacePhotoMetadataResult(Status status, DataHolder dataHolder) {
        this.njNibPNp = status;
        this.vo5p9AUA = dataHolder;
        if (dataHolder == null) {
            this.gmzPK = null;
        } else {
            this.gmzPK = new AAnYcst(dataHolder);
        }
    }

    @Override // com.google.android.gms.common.api.Bv3FS
    public Status ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, ivfTYNl(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
