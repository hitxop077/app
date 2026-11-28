package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WebImage> CREATOR = new RFQ3AA8();
    public final int gmzPK;
    public final int njNibPNp;
    public final Uri vo5p9AUA;
    public final int zYD7SXW6;

    public WebImage(int i10, Uri uri, int i11, int i12) {
        this.njNibPNp = i10;
        this.vo5p9AUA = uri;
        this.gmzPK = i11;
        this.zYD7SXW6 = i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (Lx1jI.eszJ2B0a(this.vo5p9AUA, webImage.vo5p9AUA) && this.gmzPK == webImage.gmzPK && this.zYD7SXW6 == webImage.zYD7SXW6) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.zYD7SXW6;
    }

    public int getWidth() {
        return this.gmzPK;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.vo5p9AUA, Integer.valueOf(this.gmzPK), Integer.valueOf(this.zYD7SXW6));
    }

    public Uri qLLw0g() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.gmzPK), Integer.valueOf(this.zYD7SXW6), this.vo5p9AUA.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, qLLw0g(), i10, false);
        yp21t1.AAnYcst.yxejkub(parcel, 3, getWidth());
        yp21t1.AAnYcst.yxejkub(parcel, 4, getHeight());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
