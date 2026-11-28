package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Bv3FS;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import g2e9ul.VI3TfJlk;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements Bv3FS {
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new VI3TfJlk();
    public final Status njNibPNp;
    public final LocationSettingsStates vo5p9AUA;

    public LocationSettingsResult(Status status, LocationSettingsStates locationSettingsStates) {
        this.njNibPNp = status;
        this.vo5p9AUA = locationSettingsStates;
    }

    @Override // com.google.android.gms.common.api.Bv3FS
    public Status ivfTYNl() {
        return this.njNibPNp;
    }

    public LocationSettingsStates qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 1, ivfTYNl(), i10, false);
        AAnYcst.c1pvtY(parcel, 2, qLLw0g(), i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
