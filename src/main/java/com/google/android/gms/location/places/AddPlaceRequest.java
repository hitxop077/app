package com.google.android.gms.location.places;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p3rp13dp.LNd998w;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class AddPlaceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AddPlaceRequest> CREATOR = new LNd998w();
    public final Uri fdmP9GD;
    public final String gmzPK;
    public final String njNibPNp;
    public final LatLng vo5p9AUA;
    public final String xINpNt2d;
    public final List zYD7SXW6;

    public AddPlaceRequest(String str, LatLng latLng, String str2, List list, String str3, Uri uri) {
        this.njNibPNp = VVpVRy.dUI84(str);
        this.vo5p9AUA = (LatLng) VVpVRy.uTIfLNK0(latLng);
        this.gmzPK = VVpVRy.dUI84(str2);
        ArrayList arrayList = new ArrayList((Collection) VVpVRy.uTIfLNK0(list));
        this.zYD7SXW6 = arrayList;
        boolean z10 = true;
        VVpVRy.aXYSYCVY(!arrayList.isEmpty(), "At least one place type should be provided.");
        if (TextUtils.isEmpty(str3) && uri == null) {
            z10 = false;
        }
        VVpVRy.aXYSYCVY(z10, "One of phone number or URI should be provided.");
        this.xINpNt2d = str3;
        this.fdmP9GD = uri;
    }

    public String egsKh() {
        return this.xINpNt2d;
    }

    public List fIz14cTt() {
        return this.zYD7SXW6;
    }

    public LatLng q1ORKN() {
        return this.vo5p9AUA;
    }

    public String qLLw0g() {
        return this.gmzPK;
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("name", this.njNibPNp).eszJ2B0a("latLng", this.vo5p9AUA).eszJ2B0a("address", this.gmzPK).eszJ2B0a("placeTypes", this.zYD7SXW6).eszJ2B0a("phoneNumer", this.xINpNt2d).eszJ2B0a("websiteUri", this.fdmP9GD).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, yxejkub(), false);
        AAnYcst.c1pvtY(parcel, 2, q1ORKN(), i10, false);
        AAnYcst.mK94T(parcel, 3, qLLw0g(), false);
        AAnYcst.rJCQt16(parcel, 4, fIz14cTt(), false);
        AAnYcst.mK94T(parcel, 5, egsKh(), false);
        AAnYcst.c1pvtY(parcel, 6, zlPyDfl(), i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.njNibPNp;
    }

    public Uri zlPyDfl() {
        return this.fdmP9GD;
    }
}
