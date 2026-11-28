package com.google.android.gms.cast;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Collections;
import java.util.List;
import mo6arccs.MY3jR;
import pdtz1zs.RNKsLmd;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ApplicationMetadata extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApplicationMetadata> CREATOR = new RNKsLmd();
    public String fdmP9GD;
    public List gmzPK;
    public String njNibPNp;
    public String vo5p9AUA;
    public String vskcqLTQ;
    public Uri xINpNt2d;
    public String zYD7SXW6;

    public ApplicationMetadata(String str, String str2, List list, List list2, String str3, Uri uri, String str4, String str5) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = list2;
        this.zYD7SXW6 = str3;
        this.xINpNt2d = uri;
        this.fdmP9GD = str4;
        this.vskcqLTQ = str5;
    }

    public String egsKh() {
        return this.zYD7SXW6;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ApplicationMetadata)) {
            return false;
        }
        ApplicationMetadata applicationMetadata = (ApplicationMetadata) obj;
        return MY3jR.osx7Pl0E(this.njNibPNp, applicationMetadata.njNibPNp) && MY3jR.osx7Pl0E(this.vo5p9AUA, applicationMetadata.vo5p9AUA) && MY3jR.osx7Pl0E(this.gmzPK, applicationMetadata.gmzPK) && MY3jR.osx7Pl0E(this.zYD7SXW6, applicationMetadata.zYD7SXW6) && MY3jR.osx7Pl0E(this.xINpNt2d, applicationMetadata.xINpNt2d) && MY3jR.osx7Pl0E(this.fdmP9GD, applicationMetadata.fdmP9GD) && MY3jR.osx7Pl0E(this.vskcqLTQ, applicationMetadata.vskcqLTQ);
    }

    public List fIz14cTt() {
        return Collections.unmodifiableList(this.gmzPK);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD);
    }

    public List q1ORKN() {
        return null;
    }

    public String qLLw0g() {
        return this.njNibPNp;
    }

    public String toString() {
        String str = this.njNibPNp;
        String str2 = this.vo5p9AUA;
        List list = this.gmzPK;
        int size = list == null ? 0 : list.size();
        String str3 = this.zYD7SXW6;
        String strValueOf = String.valueOf(this.xINpNt2d);
        String str4 = this.fdmP9GD;
        String str5 = this.vskcqLTQ;
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(str2).length();
        int length3 = String.valueOf(str3).length();
        StringBuilder sb2 = new StringBuilder(length + 118 + length2 + length3 + strValueOf.length() + String.valueOf(str4).length() + String.valueOf(str5).length());
        sb2.append("applicationId: ");
        sb2.append(str);
        sb2.append(", name: ");
        sb2.append(str2);
        sb2.append(", namespaces.count: ");
        sb2.append(size);
        sb2.append(", senderAppIdentifier: ");
        sb2.append(str3);
        sb2.append(", senderAppLaunchUrl: ");
        sb2.append(strValueOf);
        sb2.append(", iconUrl: ");
        sb2.append(str4);
        sb2.append(", type: ");
        sb2.append(str5);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 3, yxejkub(), false);
        AAnYcst.jdF33N(parcel, 4, q1ORKN(), false);
        AAnYcst.nyeBEo(parcel, 5, fIz14cTt(), false);
        AAnYcst.mK94T(parcel, 6, egsKh(), false);
        AAnYcst.c1pvtY(parcel, 7, this.xINpNt2d, i10, false);
        AAnYcst.mK94T(parcel, 8, this.fdmP9GD, false);
        AAnYcst.mK94T(parcel, 9, this.vskcqLTQ, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.vo5p9AUA;
    }
}
