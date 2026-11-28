package com.google.android.gms.location.places;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Bv3FS;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import p3rp13dp.GU39Hcg;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class PlacePhotoResult extends AbstractSafeParcelable implements Bv3FS {
    public static final Parcelable.Creator<PlacePhotoResult> CREATOR = new GU39Hcg();
    public final Bitmap gmzPK;
    public final Status njNibPNp;
    public final BitmapTeleporter vo5p9AUA;

    public PlacePhotoResult(Status status, BitmapTeleporter bitmapTeleporter) {
        this.njNibPNp = status;
        this.vo5p9AUA = bitmapTeleporter;
        if (bitmapTeleporter != null) {
            this.gmzPK = bitmapTeleporter.qLLw0g();
        } else {
            this.gmzPK = null;
        }
    }

    @Override // com.google.android.gms.common.api.Bv3FS
    public Status ivfTYNl() {
        return this.njNibPNp;
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("status", this.njNibPNp).eszJ2B0a("bitmap", this.gmzPK).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 1, ivfTYNl(), i10, false);
        AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
