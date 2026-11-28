package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import easypay.manager.Constants;
import f5zilcb.Lx1jI;
import p46iu87g.AAnYcst;
import p46iu87g.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new AAnYcst();
    public static final Integer kEFka3 = Integer.valueOf(Color.argb(255, 236, 233, Constants.EASY_PAY_GENERIC_CALLBACK));
    public Boolean bBHqyf;
    public Float cOkM2;
    public Boolean ca3iT;
    public Boolean dNE3s;
    public Boolean fdmP9GD;
    public int gmzPK;
    public Boolean i2VlO;
    public Integer lw3QOa;
    public Boolean njNibPNp;
    public Boolean pz7TsV;
    public String qLTwSRg;
    public LatLngBounds sRtu3PUY;
    public Boolean vo5p9AUA;
    public Boolean vskcqLTQ;
    public Boolean xINpNt2d;
    public Float xnFvJEz;
    public Boolean ytgMq;
    public CameraPosition zYD7SXW6;
    public Boolean zigsCJW;

    public GoogleMapOptions() {
        this.gmzPK = -1;
        this.xnFvJEz = null;
        this.cOkM2 = null;
        this.sRtu3PUY = null;
        this.lw3QOa = null;
        this.qLTwSRg = null;
    }

    public static LatLngBounds cC1u7(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, MY3jR.MapAttrs);
        int i10 = MY3jR.MapAttrs_latLngBoundsSouthWestLatitude;
        Float fValueOf = typedArrayObtainAttributes.hasValue(i10) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i10, 0.0f)) : null;
        int i11 = MY3jR.MapAttrs_latLngBoundsSouthWestLongitude;
        Float fValueOf2 = typedArrayObtainAttributes.hasValue(i11) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i11, 0.0f)) : null;
        int i12 = MY3jR.MapAttrs_latLngBoundsNorthEastLatitude;
        Float fValueOf3 = typedArrayObtainAttributes.hasValue(i12) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i12, 0.0f)) : null;
        int i13 = MY3jR.MapAttrs_latLngBoundsNorthEastLongitude;
        Float fValueOf4 = typedArrayObtainAttributes.hasValue(i13) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i13, 0.0f)) : null;
        typedArrayObtainAttributes.recycle();
        if (fValueOf == null || fValueOf2 == null || fValueOf3 == null || fValueOf4 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
    }

    public static GoogleMapOptions fIz14cTt(Context context, AttributeSet attributeSet) {
        String string;
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, MY3jR.MapAttrs);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        int i10 = MY3jR.MapAttrs_mapType;
        if (typedArrayObtainAttributes.hasValue(i10)) {
            googleMapOptions.b1ka9(typedArrayObtainAttributes.getInt(i10, -1));
        }
        int i11 = MY3jR.MapAttrs_zOrderOnTop;
        if (typedArrayObtainAttributes.hasValue(i11)) {
            googleMapOptions.mVyDwN(typedArrayObtainAttributes.getBoolean(i11, false));
        }
        int i12 = MY3jR.MapAttrs_useViewLifecycle;
        if (typedArrayObtainAttributes.hasValue(i12)) {
            googleMapOptions.p9kPGd(typedArrayObtainAttributes.getBoolean(i12, false));
        }
        int i13 = MY3jR.MapAttrs_uiCompass;
        if (typedArrayObtainAttributes.hasValue(i13)) {
            googleMapOptions.egsKh(typedArrayObtainAttributes.getBoolean(i13, true));
        }
        int i14 = MY3jR.MapAttrs_uiRotateGestures;
        if (typedArrayObtainAttributes.hasValue(i14)) {
            googleMapOptions.ewis9(typedArrayObtainAttributes.getBoolean(i14, true));
        }
        int i15 = MY3jR.MapAttrs_uiScrollGesturesDuringRotateOrZoom;
        if (typedArrayObtainAttributes.hasValue(i15)) {
            googleMapOptions.l7N8t(typedArrayObtainAttributes.getBoolean(i15, true));
        }
        int i16 = MY3jR.MapAttrs_uiScrollGestures;
        if (typedArrayObtainAttributes.hasValue(i16)) {
            googleMapOptions.sgsBv(typedArrayObtainAttributes.getBoolean(i16, true));
        }
        int i17 = MY3jR.MapAttrs_uiTiltGestures;
        if (typedArrayObtainAttributes.hasValue(i17)) {
            googleMapOptions.um2Aw(typedArrayObtainAttributes.getBoolean(i17, true));
        }
        int i18 = MY3jR.MapAttrs_uiZoomGestures;
        if (typedArrayObtainAttributes.hasValue(i18)) {
            googleMapOptions.bxY7oY(typedArrayObtainAttributes.getBoolean(i18, true));
        }
        int i19 = MY3jR.MapAttrs_uiZoomControls;
        if (typedArrayObtainAttributes.hasValue(i19)) {
            googleMapOptions.qIyFhFZs(typedArrayObtainAttributes.getBoolean(i19, true));
        }
        int i20 = MY3jR.MapAttrs_liteMode;
        if (typedArrayObtainAttributes.hasValue(i20)) {
            googleMapOptions.c8t6q(typedArrayObtainAttributes.getBoolean(i20, false));
        }
        int i21 = MY3jR.MapAttrs_uiMapToolbar;
        if (typedArrayObtainAttributes.hasValue(i21)) {
            googleMapOptions.rJf1uA1G(typedArrayObtainAttributes.getBoolean(i21, true));
        }
        int i22 = MY3jR.MapAttrs_ambientEnabled;
        if (typedArrayObtainAttributes.hasValue(i22)) {
            googleMapOptions.qLLw0g(typedArrayObtainAttributes.getBoolean(i22, false));
        }
        int i23 = MY3jR.MapAttrs_cameraMinZoomPreference;
        if (typedArrayObtainAttributes.hasValue(i23)) {
            googleMapOptions.mVdmkF(typedArrayObtainAttributes.getFloat(i23, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(i23)) {
            googleMapOptions.smw6jwGK(typedArrayObtainAttributes.getFloat(MY3jR.MapAttrs_cameraMaxZoomPreference, Float.POSITIVE_INFINITY));
        }
        int i24 = MY3jR.MapAttrs_backgroundColor;
        if (typedArrayObtainAttributes.hasValue(i24)) {
            googleMapOptions.q1ORKN(Integer.valueOf(typedArrayObtainAttributes.getColor(i24, kEFka3.intValue())));
        }
        int i25 = MY3jR.MapAttrs_mapId;
        if (typedArrayObtainAttributes.hasValue(i25) && (string = typedArrayObtainAttributes.getString(i25)) != null && !string.isEmpty()) {
            googleMapOptions.mam7B(string);
        }
        googleMapOptions.sjlceay(cC1u7(context, attributeSet));
        googleMapOptions.yxejkub(vvJ24K(context, attributeSet));
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public static CameraPosition vvJ24K(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, MY3jR.MapAttrs);
        int i10 = MY3jR.MapAttrs_cameraTargetLat;
        float f10 = typedArrayObtainAttributes.hasValue(i10) ? typedArrayObtainAttributes.getFloat(i10, 0.0f) : 0.0f;
        int i11 = MY3jR.MapAttrs_cameraTargetLng;
        LatLng latLng = new LatLng(f10, typedArrayObtainAttributes.hasValue(i11) ? typedArrayObtainAttributes.getFloat(i11, 0.0f) : 0.0f);
        CameraPosition.MY3jR mY3jRQLLw0g = CameraPosition.qLLw0g();
        mY3jRQLLw0g.eLbhX59K(latLng);
        int i12 = MY3jR.MapAttrs_cameraZoom;
        if (typedArrayObtainAttributes.hasValue(i12)) {
            mY3jRQLLw0g.ivfTYNl(typedArrayObtainAttributes.getFloat(i12, 0.0f));
        }
        int i13 = MY3jR.MapAttrs_cameraBearing;
        if (typedArrayObtainAttributes.hasValue(i13)) {
            mY3jRQLLw0g.eszJ2B0a(typedArrayObtainAttributes.getFloat(i13, 0.0f));
        }
        int i14 = MY3jR.MapAttrs_cameraTilt;
        if (typedArrayObtainAttributes.hasValue(i14)) {
            mY3jRQLLw0g.zDWsfFRp(typedArrayObtainAttributes.getFloat(i14, 0.0f));
        }
        typedArrayObtainAttributes.recycle();
        return mY3jRQLLw0g.aXYSYCVY();
    }

    public CameraPosition aB0u11() {
        return this.zYD7SXW6;
    }

    public GoogleMapOptions b1ka9(int i10) {
        this.gmzPK = i10;
        return this;
    }

    public GoogleMapOptions bxY7oY(boolean z10) {
        this.pz7TsV = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions c8t6q(boolean z10) {
        this.zigsCJW = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions egsKh(boolean z10) {
        this.fdmP9GD = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions ewis9(boolean z10) {
        this.i2VlO = Boolean.valueOf(z10);
        return this;
    }

    public int hLnhOuCL() {
        return this.gmzPK;
    }

    public Float kD6QDVn() {
        return this.cOkM2;
    }

    public GoogleMapOptions l7N8t(boolean z10) {
        this.ytgMq = Boolean.valueOf(z10);
        return this;
    }

    public Float m9CVKvQy() {
        return this.xnFvJEz;
    }

    public GoogleMapOptions mVdmkF(float f10) {
        this.xnFvJEz = Float.valueOf(f10);
        return this;
    }

    public GoogleMapOptions mVyDwN(boolean z10) {
        this.njNibPNp = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions mam7B(String str) {
        this.qLTwSRg = str;
        return this;
    }

    public String mtvoSHYx() {
        return this.qLTwSRg;
    }

    public GoogleMapOptions p9kPGd(boolean z10) {
        this.vo5p9AUA = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions q1ORKN(Integer num) {
        this.lw3QOa = num;
        return this;
    }

    public GoogleMapOptions qIyFhFZs(boolean z10) {
        this.xINpNt2d = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions qLLw0g(boolean z10) {
        this.bBHqyf = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions rJf1uA1G(boolean z10) {
        this.ca3iT = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions sgsBv(boolean z10) {
        this.vskcqLTQ = Boolean.valueOf(z10);
        return this;
    }

    public GoogleMapOptions sjlceay(LatLngBounds latLngBounds) {
        this.sRtu3PUY = latLngBounds;
        return this;
    }

    public GoogleMapOptions smw6jwGK(float f10) {
        this.cOkM2 = Float.valueOf(f10);
        return this;
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("MapType", Integer.valueOf(this.gmzPK)).eszJ2B0a("LiteMode", this.zigsCJW).eszJ2B0a("Camera", this.zYD7SXW6).eszJ2B0a("CompassEnabled", this.fdmP9GD).eszJ2B0a("ZoomControlsEnabled", this.xINpNt2d).eszJ2B0a("ScrollGesturesEnabled", this.vskcqLTQ).eszJ2B0a("ZoomGesturesEnabled", this.pz7TsV).eszJ2B0a("TiltGesturesEnabled", this.dNE3s).eszJ2B0a("RotateGesturesEnabled", this.i2VlO).eszJ2B0a("ScrollGesturesEnabledDuringRotateOrZoom", this.ytgMq).eszJ2B0a("MapToolbarEnabled", this.ca3iT).eszJ2B0a("AmbientEnabled", this.bBHqyf).eszJ2B0a("MinZoomPreference", this.xnFvJEz).eszJ2B0a("MaxZoomPreference", this.cOkM2).eszJ2B0a("BackgroundColor", this.lw3QOa).eszJ2B0a("LatLngBoundsForCameraTarget", this.sRtu3PUY).eszJ2B0a("ZOrderOnTop", this.njNibPNp).eszJ2B0a("UseViewLifecycleInFragment", this.vo5p9AUA).toString();
    }

    public GoogleMapOptions um2Aw(boolean z10) {
        this.dNE3s = Boolean.valueOf(z10);
        return this;
    }

    public LatLngBounds vY04b() {
        return this.sRtu3PUY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.osx7Pl0E(parcel, 2, a24qyb1q.MY3jR.eszJ2B0a(this.njNibPNp));
        yp21t1.AAnYcst.osx7Pl0E(parcel, 3, a24qyb1q.MY3jR.eszJ2B0a(this.vo5p9AUA));
        yp21t1.AAnYcst.yxejkub(parcel, 4, hLnhOuCL());
        yp21t1.AAnYcst.c1pvtY(parcel, 5, aB0u11(), i10, false);
        yp21t1.AAnYcst.osx7Pl0E(parcel, 6, a24qyb1q.MY3jR.eszJ2B0a(this.xINpNt2d));
        yp21t1.AAnYcst.osx7Pl0E(parcel, 7, a24qyb1q.MY3jR.eszJ2B0a(this.fdmP9GD));
        yp21t1.AAnYcst.osx7Pl0E(parcel, 8, a24qyb1q.MY3jR.eszJ2B0a(this.vskcqLTQ));
        yp21t1.AAnYcst.osx7Pl0E(parcel, 9, a24qyb1q.MY3jR.eszJ2B0a(this.pz7TsV));
        yp21t1.AAnYcst.osx7Pl0E(parcel, 10, a24qyb1q.MY3jR.eszJ2B0a(this.dNE3s));
        yp21t1.AAnYcst.osx7Pl0E(parcel, 11, a24qyb1q.MY3jR.eszJ2B0a(this.i2VlO));
        yp21t1.AAnYcst.osx7Pl0E(parcel, 12, a24qyb1q.MY3jR.eszJ2B0a(this.zigsCJW));
        yp21t1.AAnYcst.osx7Pl0E(parcel, 14, a24qyb1q.MY3jR.eszJ2B0a(this.ca3iT));
        yp21t1.AAnYcst.osx7Pl0E(parcel, 15, a24qyb1q.MY3jR.eszJ2B0a(this.bBHqyf));
        yp21t1.AAnYcst.uTIfLNK0(parcel, 16, m9CVKvQy(), false);
        yp21t1.AAnYcst.uTIfLNK0(parcel, 17, kD6QDVn(), false);
        yp21t1.AAnYcst.c1pvtY(parcel, 18, vY04b(), i10, false);
        yp21t1.AAnYcst.osx7Pl0E(parcel, 19, a24qyb1q.MY3jR.eszJ2B0a(this.ytgMq));
        yp21t1.AAnYcst.jAM6dcNA(parcel, 20, zlPyDfl(), false);
        yp21t1.AAnYcst.mK94T(parcel, 21, mtvoSHYx(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public GoogleMapOptions yxejkub(CameraPosition cameraPosition) {
        this.zYD7SXW6 = cameraPosition;
        return this;
    }

    public Integer zlPyDfl() {
        return this.lw3QOa;
    }

    public GoogleMapOptions(byte b10, byte b11, int i10, CameraPosition cameraPosition, byte b12, byte b13, byte b14, byte b15, byte b16, byte b17, byte b18, byte b19, byte b20, Float f10, Float f11, LatLngBounds latLngBounds, byte b21, Integer num, String str) {
        this.gmzPK = -1;
        this.xnFvJEz = null;
        this.cOkM2 = null;
        this.sRtu3PUY = null;
        this.lw3QOa = null;
        this.qLTwSRg = null;
        this.njNibPNp = a24qyb1q.MY3jR.aXYSYCVY(b10);
        this.vo5p9AUA = a24qyb1q.MY3jR.aXYSYCVY(b11);
        this.gmzPK = i10;
        this.zYD7SXW6 = cameraPosition;
        this.xINpNt2d = a24qyb1q.MY3jR.aXYSYCVY(b12);
        this.fdmP9GD = a24qyb1q.MY3jR.aXYSYCVY(b13);
        this.vskcqLTQ = a24qyb1q.MY3jR.aXYSYCVY(b14);
        this.pz7TsV = a24qyb1q.MY3jR.aXYSYCVY(b15);
        this.dNE3s = a24qyb1q.MY3jR.aXYSYCVY(b16);
        this.i2VlO = a24qyb1q.MY3jR.aXYSYCVY(b17);
        this.zigsCJW = a24qyb1q.MY3jR.aXYSYCVY(b18);
        this.ca3iT = a24qyb1q.MY3jR.aXYSYCVY(b19);
        this.bBHqyf = a24qyb1q.MY3jR.aXYSYCVY(b20);
        this.xnFvJEz = f10;
        this.cOkM2 = f11;
        this.sRtu3PUY = latLngBounds;
        this.ytgMq = a24qyb1q.MY3jR.aXYSYCVY(b21);
        this.lw3QOa = num;
        this.qLTwSRg = str;
    }
}
