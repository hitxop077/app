package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import y43rtgh.W7Cnq5;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class CredentialRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CredentialRequest> CREATOR = new W7Cnq5();
    public final boolean dNE3s;
    public final boolean fdmP9GD;
    public final String[] gmzPK;
    public final int njNibPNp;
    public final String pz7TsV;
    public final boolean vo5p9AUA;
    public final String vskcqLTQ;
    public final CredentialPickerConfig xINpNt2d;
    public final CredentialPickerConfig zYD7SXW6;

    public CredentialRequest(int i10, boolean z10, String[] strArr, CredentialPickerConfig credentialPickerConfig, CredentialPickerConfig credentialPickerConfig2, boolean z11, String str, String str2, boolean z12) {
        this.njNibPNp = i10;
        this.vo5p9AUA = z10;
        this.gmzPK = (String[]) VVpVRy.uTIfLNK0(strArr);
        this.zYD7SXW6 = credentialPickerConfig == null ? new CredentialPickerConfig.MY3jR().eszJ2B0a() : credentialPickerConfig;
        this.xINpNt2d = credentialPickerConfig2 == null ? new CredentialPickerConfig.MY3jR().eszJ2B0a() : credentialPickerConfig2;
        if (i10 < 3) {
            this.fdmP9GD = true;
            this.vskcqLTQ = null;
            this.pz7TsV = null;
        } else {
            this.fdmP9GD = z11;
            this.vskcqLTQ = str;
            this.pz7TsV = str2;
        }
        this.dNE3s = z12;
    }

    public boolean aB0u11() {
        return this.vo5p9AUA;
    }

    public String egsKh() {
        return this.pz7TsV;
    }

    public String fIz14cTt() {
        return this.vskcqLTQ;
    }

    public CredentialPickerConfig q1ORKN() {
        return this.xINpNt2d;
    }

    public String[] qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.eLbhX59K(parcel, 1, aB0u11());
        AAnYcst.eTQUrp(parcel, 2, qLLw0g(), false);
        AAnYcst.c1pvtY(parcel, 3, yxejkub(), i10, false);
        AAnYcst.c1pvtY(parcel, 4, q1ORKN(), i10, false);
        AAnYcst.eLbhX59K(parcel, 5, zlPyDfl());
        AAnYcst.mK94T(parcel, 6, fIz14cTt(), false);
        AAnYcst.mK94T(parcel, 7, egsKh(), false);
        AAnYcst.eLbhX59K(parcel, 8, this.dNE3s);
        AAnYcst.yxejkub(parcel, 1000, this.njNibPNp);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public CredentialPickerConfig yxejkub() {
        return this.zYD7SXW6;
    }

    public boolean zlPyDfl() {
        return this.fdmP9GD;
    }
}
