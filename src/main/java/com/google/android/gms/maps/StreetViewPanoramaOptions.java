package com.google.android.gms.maps;

import a24qyb1q.MY3jR;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;
import f5zilcb.Lx1jI;
import p46iu87g.LNd998w;
import p497q7.SFMiYa;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class StreetViewPanoramaOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new LNd998w();
    public Boolean dNE3s;
    public Boolean fdmP9GD;
    public LatLng gmzPK;
    public StreetViewSource i2VlO;
    public StreetViewPanoramaCamera njNibPNp;
    public Boolean pz7TsV;
    public String vo5p9AUA;
    public Boolean vskcqLTQ;
    public Boolean xINpNt2d;
    public Integer zYD7SXW6;

    public StreetViewPanoramaOptions(StreetViewPanoramaCamera streetViewPanoramaCamera, String str, LatLng latLng, Integer num, byte b10, byte b11, byte b12, byte b13, byte b14, StreetViewSource streetViewSource) {
        Boolean bool = Boolean.TRUE;
        this.xINpNt2d = bool;
        this.fdmP9GD = bool;
        this.vskcqLTQ = bool;
        this.pz7TsV = bool;
        this.i2VlO = StreetViewSource.vo5p9AUA;
        this.njNibPNp = streetViewPanoramaCamera;
        this.gmzPK = latLng;
        this.zYD7SXW6 = num;
        this.vo5p9AUA = str;
        this.xINpNt2d = MY3jR.aXYSYCVY(b10);
        this.fdmP9GD = MY3jR.aXYSYCVY(b11);
        this.vskcqLTQ = MY3jR.aXYSYCVY(b12);
        this.pz7TsV = MY3jR.aXYSYCVY(b13);
        this.dNE3s = MY3jR.aXYSYCVY(b14);
        this.i2VlO = streetViewSource;
    }

    public StreetViewSource egsKh() {
        return this.i2VlO;
    }

    public StreetViewPanoramaCamera fIz14cTt() {
        return this.njNibPNp;
    }

    public LatLng q1ORKN() {
        return this.gmzPK;
    }

    public String qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("PanoramaId", this.vo5p9AUA).eszJ2B0a("Position", this.gmzPK).eszJ2B0a("Radius", this.zYD7SXW6).eszJ2B0a(SFMiYa.EXTRA_INTENT_BUS_TICKET_SOURCE, this.i2VlO).eszJ2B0a("StreetViewPanoramaCamera", this.njNibPNp).eszJ2B0a("UserNavigationEnabled", this.xINpNt2d).eszJ2B0a("ZoomGesturesEnabled", this.fdmP9GD).eszJ2B0a("PanningGesturesEnabled", this.vskcqLTQ).eszJ2B0a("StreetNamesEnabled", this.pz7TsV).eszJ2B0a("UseViewLifecycleInFragment", this.dNE3s).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 2, fIz14cTt(), i10, false);
        AAnYcst.mK94T(parcel, 3, qLLw0g(), false);
        AAnYcst.c1pvtY(parcel, 4, q1ORKN(), i10, false);
        AAnYcst.jAM6dcNA(parcel, 5, yxejkub(), false);
        AAnYcst.osx7Pl0E(parcel, 6, MY3jR.eszJ2B0a(this.xINpNt2d));
        AAnYcst.osx7Pl0E(parcel, 7, MY3jR.eszJ2B0a(this.fdmP9GD));
        AAnYcst.osx7Pl0E(parcel, 8, MY3jR.eszJ2B0a(this.vskcqLTQ));
        AAnYcst.osx7Pl0E(parcel, 9, MY3jR.eszJ2B0a(this.pz7TsV));
        AAnYcst.osx7Pl0E(parcel, 10, MY3jR.eszJ2B0a(this.dNE3s));
        AAnYcst.c1pvtY(parcel, 11, egsKh(), i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public Integer yxejkub() {
        return this.zYD7SXW6;
    }
}
