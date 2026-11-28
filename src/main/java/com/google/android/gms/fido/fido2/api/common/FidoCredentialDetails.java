package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Arrays;
import yyn8q.I1KGSb0S;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class FidoCredentialDetails extends AbstractSafeParcelable {
    public static final Parcelable.Creator<FidoCredentialDetails> CREATOR = new I1KGSb0S();
    public final boolean fdmP9GD;
    public final byte[] gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final boolean xINpNt2d;
    public final byte[] zYD7SXW6;

    public FidoCredentialDetails(String str, String str2, byte[] bArr, byte[] bArr2, boolean z10, boolean z11) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = bArr;
        this.zYD7SXW6 = bArr2;
        this.xINpNt2d = z10;
        this.fdmP9GD = z11;
    }

    public String egsKh() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FidoCredentialDetails)) {
            return false;
        }
        FidoCredentialDetails fidoCredentialDetails = (FidoCredentialDetails) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, fidoCredentialDetails.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, fidoCredentialDetails.vo5p9AUA) && Arrays.equals(this.gmzPK, fidoCredentialDetails.gmzPK) && Arrays.equals(this.zYD7SXW6, fidoCredentialDetails.zYD7SXW6) && this.xINpNt2d == fidoCredentialDetails.xINpNt2d && this.fdmP9GD == fidoCredentialDetails.fdmP9GD;
    }

    public byte[] fIz14cTt() {
        return this.gmzPK;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, Boolean.valueOf(this.xINpNt2d), Boolean.valueOf(this.fdmP9GD));
    }

    public boolean q1ORKN() {
        return this.xINpNt2d;
    }

    public byte[] qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.mK94T(parcel, 1, zlPyDfl(), false);
        yp21t1.AAnYcst.mK94T(parcel, 2, egsKh(), false);
        yp21t1.AAnYcst.dUI84(parcel, 3, fIz14cTt(), false);
        yp21t1.AAnYcst.dUI84(parcel, 4, qLLw0g(), false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 5, q1ORKN());
        yp21t1.AAnYcst.eLbhX59K(parcel, 6, yxejkub());
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public boolean yxejkub() {
        return this.fdmP9GD;
    }

    public String zlPyDfl() {
        return this.njNibPNp;
    }
}
