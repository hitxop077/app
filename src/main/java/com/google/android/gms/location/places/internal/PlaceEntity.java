package com.google.android.gms.location.places.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import f5zilcb.Lx1jI;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import p497q7.SFMiYa;
import ugtyy0.MY3jR;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public final class PlaceEntity extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<PlaceEntity> CREATOR = new MY3jR();
    public final String bBHqyf;
    public final zzal cOkM2;
    public final String ca3iT;
    public final int dNE3s;
    public final Uri fdmP9GD;
    public final float gmzPK;
    public final List i2VlO;
    public Locale lw3QOa;
    public final String njNibPNp;
    public final float pz7TsV;
    public final zzai sRtu3PUY;
    public final LatLng vo5p9AUA;
    public final boolean vskcqLTQ;
    public final String xINpNt2d;
    public final List xnFvJEz;
    public final String ytgMq;
    public final LatLngBounds zYD7SXW6;
    public final String zigsCJW;

    public PlaceEntity(String str, List list, String str2, String str3, String str4, List list2, LatLng latLng, float f10, LatLngBounds latLngBounds, String str5, Uri uri, boolean z10, float f11, int i10, zzal zzalVar, zzai zzaiVar, String str6) {
        this.njNibPNp = str;
        this.i2VlO = Collections.unmodifiableList(list);
        this.zigsCJW = str2;
        this.ca3iT = str3;
        this.bBHqyf = str4;
        this.xnFvJEz = list2 == null ? Collections.EMPTY_LIST : list2;
        this.vo5p9AUA = latLng;
        this.gmzPK = f10;
        this.zYD7SXW6 = latLngBounds;
        this.xINpNt2d = str5 == null ? SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT : str5;
        this.fdmP9GD = uri;
        this.vskcqLTQ = z10;
        this.pz7TsV = f11;
        this.dNE3s = i10;
        this.lw3QOa = null;
        this.cOkM2 = zzalVar;
        this.sRtu3PUY = zzaiVar;
        this.ytgMq = str6;
    }

    public final int aB0u11() {
        return this.dNE3s;
    }

    public final /* synthetic */ CharSequence egsKh() {
        return this.zigsCJW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaceEntity)) {
            return false;
        }
        PlaceEntity placeEntity = (PlaceEntity) obj;
        return this.njNibPNp.equals(placeEntity.njNibPNp) && Lx1jI.eszJ2B0a(this.lw3QOa, placeEntity.lw3QOa);
    }

    public final /* synthetic */ CharSequence fIz14cTt() {
        return this.bBHqyf;
    }

    public final Uri hLnhOuCL() {
        return this.fdmP9GD;
    }

    public final int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.lw3QOa);
    }

    public final LatLngBounds mtvoSHYx() {
        return this.zYD7SXW6;
    }

    public final String q1ORKN() {
        return this.njNibPNp;
    }

    public final /* synthetic */ CharSequence qLLw0g() {
        return this.ca3iT;
    }

    public final String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("id", this.njNibPNp).eszJ2B0a("placeTypes", this.i2VlO).eszJ2B0a("locale", this.lw3QOa).eszJ2B0a("name", this.zigsCJW).eszJ2B0a("address", this.ca3iT).eszJ2B0a("phoneNumber", this.bBHqyf).eszJ2B0a("latlng", this.vo5p9AUA).eszJ2B0a("viewport", this.zYD7SXW6).eszJ2B0a("websiteUri", this.fdmP9GD).eszJ2B0a("isPermanentlyClosed", Boolean.valueOf(this.vskcqLTQ)).eszJ2B0a("priceLevel", Integer.valueOf(this.dNE3s)).toString();
    }

    public final float vY04b() {
        return this.pz7TsV;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, q1ORKN(), false);
        AAnYcst.c1pvtY(parcel, 4, yxejkub(), i10, false);
        AAnYcst.qLLw0g(parcel, 5, this.gmzPK);
        AAnYcst.c1pvtY(parcel, 6, mtvoSHYx(), i10, false);
        AAnYcst.mK94T(parcel, 7, this.xINpNt2d, false);
        AAnYcst.c1pvtY(parcel, 8, hLnhOuCL(), i10, false);
        AAnYcst.eLbhX59K(parcel, 9, this.vskcqLTQ);
        AAnYcst.qLLw0g(parcel, 10, vY04b());
        AAnYcst.yxejkub(parcel, 11, aB0u11());
        AAnYcst.mK94T(parcel, 14, (String) qLLw0g(), false);
        AAnYcst.mK94T(parcel, 15, (String) fIz14cTt(), false);
        AAnYcst.nyeBEo(parcel, 17, this.xnFvJEz, false);
        AAnYcst.mK94T(parcel, 19, (String) egsKh(), false);
        AAnYcst.rJCQt16(parcel, 20, zlPyDfl(), false);
        AAnYcst.c1pvtY(parcel, 21, this.cOkM2, i10, false);
        AAnYcst.c1pvtY(parcel, 22, this.sRtu3PUY, i10, false);
        AAnYcst.mK94T(parcel, 23, this.ytgMq, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public final LatLng yxejkub() {
        return this.vo5p9AUA;
    }

    public final List zlPyDfl() {
        return this.i2VlO;
    }
}
