package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.GU39Hcg;
import com.google.android.gms.internal.fido.W7Cnq5;
import f5zilcb.Lx1jI;
import h7yw4.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class ErrorResponseData extends ResponseData {
    public static final Parcelable.Creator<ErrorResponseData> CREATOR = new RFQ3AA8();
    public final ErrorCode njNibPNp;
    public final String vo5p9AUA;

    public ErrorResponseData(int i10, String str) {
        this.njNibPNp = ErrorCode.toErrorCode(i10);
        this.vo5p9AUA = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ErrorResponseData)) {
            return false;
        }
        ErrorResponseData errorResponseData = (ErrorResponseData) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, errorResponseData.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, errorResponseData.vo5p9AUA);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }

    public String q1ORKN() {
        return this.vo5p9AUA;
    }

    public int qLLw0g() {
        return this.njNibPNp.getCode();
    }

    public String toString() {
        W7Cnq5 w7Cnq5EszJ2B0a = GU39Hcg.eszJ2B0a(this);
        w7Cnq5EszJ2B0a.eszJ2B0a("errorCode", this.njNibPNp.getCode());
        String str = this.vo5p9AUA;
        if (str != null) {
            w7Cnq5EszJ2B0a.aXYSYCVY("errorMessage", str);
        }
        return w7Cnq5EszJ2B0a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.yxejkub(parcel, 2, qLLw0g());
        yp21t1.AAnYcst.mK94T(parcel, 3, q1ORKN(), false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
