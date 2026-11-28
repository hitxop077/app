package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import p3rp13dp.RFQ3AA8;
import yp21t1.AAnYcst;

/* JADX INFO: loaded from: classes8.dex */
public class PlaceReport extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<PlaceReport> CREATOR = new RFQ3AA8();
    public final String gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;
    public final String zYD7SXW6;

    public PlaceReport(int i10, String str, String str2, String str3) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PlaceReport)) {
            return false;
        }
        PlaceReport placeReport = (PlaceReport) obj;
        return Lx1jI.eszJ2B0a(this.vo5p9AUA, placeReport.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, placeReport.gmzPK) && Lx1jI.eszJ2B0a(this.zYD7SXW6, placeReport.zYD7SXW6);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    public String q1ORKN() {
        return this.gmzPK;
    }

    public String qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        Lx1jI.MY3jR mY3jRELbhX59K = Lx1jI.eLbhX59K(this);
        mY3jRELbhX59K.eszJ2B0a("placeId", this.vo5p9AUA);
        mY3jRELbhX59K.eszJ2B0a(Item.KEY_TAG, this.gmzPK);
        if (!SDKConstants.UNKNOWN.equals(this.zYD7SXW6)) {
            mY3jRELbhX59K.eszJ2B0a("source", this.zYD7SXW6);
        }
        return mY3jRELbhX59K.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.mK94T(parcel, 2, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 3, q1ORKN(), false);
        AAnYcst.mK94T(parcel, 4, this.zYD7SXW6, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
