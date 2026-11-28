package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.Collections;
import java.util.List;
import y43rtgh.N1vNRFSd;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class Credential extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Credential> CREATOR = new N1vNRFSd();
    public final String fdmP9GD;
    public final Uri gmzPK;
    public final String njNibPNp;
    public final String pz7TsV;
    public final String vo5p9AUA;
    public final String vskcqLTQ;
    public final String xINpNt2d;
    public final List zYD7SXW6;

    public Credential(String str, String str2, Uri uri, List list, String str3, String str4, String str5, String str6) {
        Boolean boolValueOf;
        String strTrim = ((String) VVpVRy.uYRSwDm(str, "credential identifier cannot be null")).trim();
        VVpVRy.oZ7qYn(strTrim, "credential identifier cannot be empty");
        if (str3 != null && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Password must not be empty if set");
        }
        if (str4 != null) {
            if (TextUtils.isEmpty(str4)) {
                boolValueOf = Boolean.FALSE;
            } else {
                Uri uri2 = Uri.parse(str4);
                if (!uri2.isAbsolute() || !uri2.isHierarchical() || TextUtils.isEmpty(uri2.getScheme()) || TextUtils.isEmpty(uri2.getAuthority())) {
                    boolValueOf = Boolean.FALSE;
                } else {
                    boolean z10 = true;
                    if (!"http".equalsIgnoreCase(uri2.getScheme()) && !"https".equalsIgnoreCase(uri2.getScheme())) {
                        z10 = false;
                    }
                    boolValueOf = Boolean.valueOf(z10);
                }
            }
            if (!boolValueOf.booleanValue()) {
                throw new IllegalArgumentException("Account type must be a valid Http/Https URI");
            }
        }
        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Password and AccountType are mutually exclusive");
        }
        if (str2 != null && TextUtils.isEmpty(str2.trim())) {
            str2 = null;
        }
        this.vo5p9AUA = str2;
        this.gmzPK = uri;
        this.zYD7SXW6 = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
        this.njNibPNp = strTrim;
        this.xINpNt2d = str3;
        this.fdmP9GD = str4;
        this.vskcqLTQ = str5;
        this.pz7TsV = str6;
    }

    public String aB0u11() {
        return this.xINpNt2d;
    }

    public String egsKh() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Credential)) {
            return false;
        }
        Credential credential = (Credential) obj;
        return TextUtils.equals(this.njNibPNp, credential.njNibPNp) && TextUtils.equals(this.vo5p9AUA, credential.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, credential.gmzPK) && TextUtils.equals(this.xINpNt2d, credential.xINpNt2d) && TextUtils.equals(this.fdmP9GD, credential.fdmP9GD);
    }

    public List fIz14cTt() {
        return this.zYD7SXW6;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.xINpNt2d, this.fdmP9GD);
    }

    public String q1ORKN() {
        return this.pz7TsV;
    }

    public String qLLw0g() {
        return this.fdmP9GD;
    }

    public Uri vY04b() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 1, egsKh(), false);
        AAnYcst.mK94T(parcel, 2, zlPyDfl(), false);
        AAnYcst.c1pvtY(parcel, 3, vY04b(), i10, false);
        AAnYcst.jdF33N(parcel, 4, fIz14cTt(), false);
        AAnYcst.mK94T(parcel, 5, aB0u11(), false);
        AAnYcst.mK94T(parcel, 6, qLLw0g(), false);
        AAnYcst.mK94T(parcel, 9, yxejkub(), false);
        AAnYcst.mK94T(parcel, 10, q1ORKN(), false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.vskcqLTQ;
    }

    public String zlPyDfl() {
        return this.vo5p9AUA;
    }
}
