package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import y43rtgh.HicDZW;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class HintRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<HintRequest> CREATOR = new HicDZW();
    public final boolean fdmP9GD;
    public final boolean gmzPK;
    public final int njNibPNp;
    public final String pz7TsV;
    public final CredentialPickerConfig vo5p9AUA;
    public final String vskcqLTQ;
    public final String[] xINpNt2d;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public boolean aXYSYCVY;
        public String dUI84;
        public String[] eLbhX59K;
        public boolean eszJ2B0a;
        public String osx7Pl0E;
        public CredentialPickerConfig zDWsfFRp = new CredentialPickerConfig.MY3jR().eszJ2B0a();
        public boolean ivfTYNl = false;

        public MY3jR aXYSYCVY(boolean z10) {
            this.eszJ2B0a = z10;
            return this;
        }

        public MY3jR eLbhX59K(boolean z10) {
            this.aXYSYCVY = z10;
            return this;
        }

        public HintRequest eszJ2B0a() {
            if (this.eLbhX59K == null) {
                this.eLbhX59K = new String[0];
            }
            if (this.eszJ2B0a || this.aXYSYCVY || this.eLbhX59K.length != 0) {
                return new HintRequest(2, this.zDWsfFRp, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
            }
            throw new IllegalStateException("At least one authentication method must be specified");
        }
    }

    public HintRequest(int i10, CredentialPickerConfig credentialPickerConfig, boolean z10, boolean z11, String[] strArr, boolean z12, String str, String str2) {
        this.njNibPNp = i10;
        this.vo5p9AUA = (CredentialPickerConfig) VVpVRy.uTIfLNK0(credentialPickerConfig);
        this.gmzPK = z10;
        this.zYD7SXW6 = z11;
        this.xINpNt2d = (String[]) VVpVRy.uTIfLNK0(strArr);
        if (i10 < 2) {
            this.fdmP9GD = true;
            this.vskcqLTQ = null;
            this.pz7TsV = null;
        } else {
            this.fdmP9GD = z12;
            this.vskcqLTQ = str;
            this.pz7TsV = str2;
        }
    }

    public String egsKh() {
        return this.vskcqLTQ;
    }

    public boolean fIz14cTt() {
        return this.gmzPK;
    }

    public CredentialPickerConfig q1ORKN() {
        return this.vo5p9AUA;
    }

    public String[] qLLw0g() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.c1pvtY(parcel, 1, q1ORKN(), i10, false);
        AAnYcst.eLbhX59K(parcel, 2, fIz14cTt());
        AAnYcst.eLbhX59K(parcel, 3, this.zYD7SXW6);
        AAnYcst.eTQUrp(parcel, 4, qLLw0g(), false);
        AAnYcst.eLbhX59K(parcel, 5, zlPyDfl());
        AAnYcst.mK94T(parcel, 6, egsKh(), false);
        AAnYcst.mK94T(parcel, 7, yxejkub(), false);
        AAnYcst.yxejkub(parcel, 1000, this.njNibPNp);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.pz7TsV;
    }

    public boolean zlPyDfl() {
        return this.fdmP9GD;
    }
}
