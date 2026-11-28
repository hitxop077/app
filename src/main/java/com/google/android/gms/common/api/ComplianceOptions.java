package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ComplianceOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ComplianceOptions> CREATOR;
    public static final ComplianceOptions xINpNt2d;
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public int eszJ2B0a = -1;
        public int aXYSYCVY = -1;
        public int eLbhX59K = 0;
        public boolean zDWsfFRp = true;

        public MY3jR aXYSYCVY(int i10) {
            this.eszJ2B0a = i10;
            return this;
        }

        public MY3jR eLbhX59K(int i10) {
            this.aXYSYCVY = i10;
            return this;
        }

        public ComplianceOptions eszJ2B0a() {
            return new ComplianceOptions(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }

        public MY3jR ivfTYNl(int i10) {
            this.eLbhX59K = i10;
            return this;
        }

        public MY3jR zDWsfFRp(boolean z10) {
            this.zDWsfFRp = z10;
            return this;
        }
    }

    static {
        MY3jR mY3jRQLLw0g = qLLw0g();
        mY3jRQLLw0g.aXYSYCVY(-1);
        mY3jRQLLw0g.eLbhX59K(-1);
        mY3jRQLLw0g.ivfTYNl(0);
        mY3jRQLLw0g.zDWsfFRp(true);
        xINpNt2d = mY3jRQLLw0g.eszJ2B0a();
        CREATOR = new AXWzg4r();
    }

    public ComplianceOptions(int i10, int i11, int i12, boolean z10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = z10;
    }

    public static final MY3jR q1ORKN(Context context) {
        return qLLw0g();
    }

    public static MY3jR qLLw0g() {
        return new MY3jR();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComplianceOptions)) {
            return false;
        }
        ComplianceOptions complianceOptions = (ComplianceOptions) obj;
        return this.njNibPNp == complianceOptions.njNibPNp && this.vo5p9AUA == complianceOptions.vo5p9AUA && this.gmzPK == complianceOptions.gmzPK && this.zYD7SXW6 == complianceOptions.zYD7SXW6;
    }

    public final int hashCode() {
        return f5zilcb.Lx1jI.aXYSYCVY(Integer.valueOf(this.njNibPNp), Integer.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK), Boolean.valueOf(this.zYD7SXW6));
    }

    public final String toString() {
        int i10 = this.njNibPNp;
        int length = String.valueOf(i10).length();
        int i11 = this.vo5p9AUA;
        int length2 = String.valueOf(i11).length();
        int i12 = this.gmzPK;
        int length3 = String.valueOf(i12).length();
        boolean z10 = this.zYD7SXW6;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z10).length() + 1);
        sb2.append("ComplianceOptions{callerProductId=");
        sb2.append(i10);
        sb2.append(", dataOwnerProductId=");
        sb2.append(i11);
        sb2.append(", processingReason=");
        sb2.append(i12);
        sb2.append(", isUserData=");
        sb2.append(z10);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 1, i11);
        yp21t1.AAnYcst.yxejkub(parcel, 2, this.vo5p9AUA);
        yp21t1.AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        yp21t1.AAnYcst.eLbhX59K(parcel, 4, this.zYD7SXW6);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
