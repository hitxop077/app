package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ApiMetadata extends AbstractSafeParcelable {
    public static final ApiMetadata xINpNt2d;
    public boolean gmzPK;
    public final ComplianceOptions njNibPNp;
    public final boolean vo5p9AUA;
    public static final Parcelable.Creator<ApiMetadata> CREATOR = NUIvmoc.eszJ2B0a();
    public static final ApiMetadata zYD7SXW6 = yxejkub().eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public boolean aXYSYCVY = false;
        public boolean eLbhX59K;
        public ComplianceOptions eszJ2B0a;

        public MY3jR aXYSYCVY(ComplianceOptions complianceOptions) {
            this.eszJ2B0a = complianceOptions;
            return this;
        }

        public final /* synthetic */ MY3jR eLbhX59K(boolean z10) {
            this.eLbhX59K = z10;
            return this;
        }

        public ApiMetadata eszJ2B0a() {
            ApiMetadata apiMetadata = new ApiMetadata(this.eszJ2B0a, this.aXYSYCVY);
            apiMetadata.egsKh(this.eLbhX59K);
            return apiMetadata;
        }
    }

    static {
        MY3jR mY3jRYxejkub = yxejkub();
        mY3jRYxejkub.eLbhX59K(true);
        xINpNt2d = mY3jRYxejkub.eszJ2B0a();
    }

    public ApiMetadata(ComplianceOptions complianceOptions, boolean z10) {
        this.njNibPNp = complianceOptions;
        this.vo5p9AUA = z10;
    }

    public static final ApiMetadata q1ORKN() {
        return zYD7SXW6;
    }

    public static final ApiMetadata qLLw0g(ComplianceOptions complianceOptions) {
        MY3jR mY3jRYxejkub = yxejkub();
        mY3jRYxejkub.aXYSYCVY(complianceOptions);
        return mY3jRYxejkub.eszJ2B0a();
    }

    public static MY3jR yxejkub() {
        return new MY3jR();
    }

    public final /* synthetic */ void egsKh(boolean z10) {
        this.gmzPK = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ApiMetadata)) {
            return false;
        }
        ApiMetadata apiMetadata = (ApiMetadata) obj;
        return f5zilcb.Lx1jI.eszJ2B0a(this.njNibPNp, apiMetadata.njNibPNp) && this.gmzPK == apiMetadata.gmzPK && this.vo5p9AUA == apiMetadata.vo5p9AUA;
    }

    public final int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(this.njNibPNp, Boolean.valueOf(this.gmzPK), Boolean.valueOf(this.vo5p9AUA));
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.njNibPNp);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 31);
        sb2.append("ApiMetadata(complianceOptions=");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (this.gmzPK) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, this.njNibPNp, i10, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
