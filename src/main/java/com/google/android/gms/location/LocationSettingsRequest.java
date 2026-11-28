package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import g2e9ul.U080F;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new U080F();
    public final boolean gmzPK;
    public final List njNibPNp;
    public final boolean vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final ArrayList eszJ2B0a = new ArrayList();
        public boolean aXYSYCVY = false;
        public boolean eLbhX59K = false;

        public LocationSettingsRequest aXYSYCVY() {
            return new LocationSettingsRequest(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public MY3jR eLbhX59K(boolean z10) {
            this.aXYSYCVY = z10;
            return this;
        }

        public MY3jR eszJ2B0a(LocationRequest locationRequest) {
            if (locationRequest != null) {
                this.eszJ2B0a.add(locationRequest);
            }
            return this;
        }
    }

    public LocationSettingsRequest(List list, boolean z10, boolean z11) {
        this.njNibPNp = list;
        this.vo5p9AUA = z10;
        this.gmzPK = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        List list = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 1, Collections.unmodifiableList(list), false);
        AAnYcst.eLbhX59K(parcel, 2, this.vo5p9AUA);
        AAnYcst.eLbhX59K(parcel, 3, this.gmzPK);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
