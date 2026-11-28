package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BeginSignInRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<BeginSignInRequest> CREATOR = new MY3jR();
    public final PasskeysRequestOptions fdmP9GD;
    public final String gmzPK;
    public final PasswordRequestOptions njNibPNp;
    public final GoogleIdTokenRequestOptions vo5p9AUA;
    public final PasskeyJsonRequestOptions vskcqLTQ;
    public final int xINpNt2d;
    public final boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GoogleIdTokenRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<GoogleIdTokenRequestOptions> CREATOR = new AAnYcst();
        public final List fdmP9GD;
        public final String gmzPK;
        public final boolean njNibPNp;
        public final String vo5p9AUA;
        public final boolean vskcqLTQ;
        public final String xINpNt2d;
        public final boolean zYD7SXW6;

        public GoogleIdTokenRequestOptions(boolean z10, String str, String str2, boolean z11, String str3, List list, boolean z12) {
            boolean z13 = true;
            if (z11 && z12) {
                z13 = false;
            }
            VVpVRy.aXYSYCVY(z13, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
            this.njNibPNp = z10;
            if (z10) {
                VVpVRy.uYRSwDm(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.vo5p9AUA = str;
            this.gmzPK = str2;
            this.zYD7SXW6 = z11;
            Parcelable.Creator<BeginSignInRequest> creator = BeginSignInRequest.CREATOR;
            ArrayList arrayList = null;
            if (list != null && !list.isEmpty()) {
                arrayList = new ArrayList(list);
                Collections.sort(arrayList);
            }
            this.fdmP9GD = arrayList;
            this.xINpNt2d = str3;
            this.vskcqLTQ = z12;
        }

        public boolean aB0u11() {
            return this.vskcqLTQ;
        }

        public String egsKh() {
            return this.gmzPK;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof GoogleIdTokenRequestOptions)) {
                return false;
            }
            GoogleIdTokenRequestOptions googleIdTokenRequestOptions = (GoogleIdTokenRequestOptions) obj;
            return this.njNibPNp == googleIdTokenRequestOptions.njNibPNp && Lx1jI.eszJ2B0a(this.vo5p9AUA, googleIdTokenRequestOptions.vo5p9AUA) && Lx1jI.eszJ2B0a(this.gmzPK, googleIdTokenRequestOptions.gmzPK) && this.zYD7SXW6 == googleIdTokenRequestOptions.zYD7SXW6 && Lx1jI.eszJ2B0a(this.xINpNt2d, googleIdTokenRequestOptions.xINpNt2d) && Lx1jI.eszJ2B0a(this.fdmP9GD, googleIdTokenRequestOptions.fdmP9GD) && this.vskcqLTQ == googleIdTokenRequestOptions.vskcqLTQ;
        }

        public String fIz14cTt() {
            return this.vo5p9AUA;
        }

        public int hashCode() {
            return Lx1jI.aXYSYCVY(Boolean.valueOf(this.njNibPNp), this.vo5p9AUA, this.gmzPK, Boolean.valueOf(this.zYD7SXW6), this.xINpNt2d, this.fdmP9GD, Boolean.valueOf(this.vskcqLTQ));
        }

        public List q1ORKN() {
            return this.fdmP9GD;
        }

        public boolean qLLw0g() {
            return this.zYD7SXW6;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
            yp21t1.AAnYcst.eLbhX59K(parcel, 1, zlPyDfl());
            yp21t1.AAnYcst.mK94T(parcel, 2, fIz14cTt(), false);
            yp21t1.AAnYcst.mK94T(parcel, 3, egsKh(), false);
            yp21t1.AAnYcst.eLbhX59K(parcel, 4, qLLw0g());
            yp21t1.AAnYcst.mK94T(parcel, 5, yxejkub(), false);
            yp21t1.AAnYcst.nyeBEo(parcel, 6, q1ORKN(), false);
            yp21t1.AAnYcst.eLbhX59K(parcel, 7, aB0u11());
            yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
        }

        public String yxejkub() {
            return this.xINpNt2d;
        }

        public boolean zlPyDfl() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class PasskeyJsonRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<PasskeyJsonRequestOptions> CREATOR = new RFQ3AA8();
        public final boolean njNibPNp;
        public final String vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public String aXYSYCVY;
            public boolean eszJ2B0a = false;

            public MY3jR aXYSYCVY(boolean z10) {
                this.eszJ2B0a = z10;
                return this;
            }

            public PasskeyJsonRequestOptions eszJ2B0a() {
                return new PasskeyJsonRequestOptions(this.eszJ2B0a, this.aXYSYCVY);
            }
        }

        public PasskeyJsonRequestOptions(boolean z10, String str) {
            if (z10) {
                VVpVRy.uTIfLNK0(str);
            }
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
        }

        public static MY3jR qLLw0g() {
            return new MY3jR();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeyJsonRequestOptions)) {
                return false;
            }
            PasskeyJsonRequestOptions passkeyJsonRequestOptions = (PasskeyJsonRequestOptions) obj;
            return this.njNibPNp == passkeyJsonRequestOptions.njNibPNp && Lx1jI.eszJ2B0a(this.vo5p9AUA, passkeyJsonRequestOptions.vo5p9AUA);
        }

        public int hashCode() {
            return Lx1jI.aXYSYCVY(Boolean.valueOf(this.njNibPNp), this.vo5p9AUA);
        }

        public String q1ORKN() {
            return this.vo5p9AUA;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
            yp21t1.AAnYcst.eLbhX59K(parcel, 1, yxejkub());
            yp21t1.AAnYcst.mK94T(parcel, 2, q1ORKN(), false);
            yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
        }

        public boolean yxejkub() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Deprecated
    public static final class PasskeysRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<PasskeysRequestOptions> CREATOR = new LNd998w();
        public final String gmzPK;
        public final boolean njNibPNp;
        public final byte[] vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public byte[] aXYSYCVY;
            public String eLbhX59K;
            public boolean eszJ2B0a = false;

            public MY3jR aXYSYCVY(boolean z10) {
                this.eszJ2B0a = z10;
                return this;
            }

            public PasskeysRequestOptions eszJ2B0a() {
                return new PasskeysRequestOptions(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
        }

        public PasskeysRequestOptions(boolean z10, byte[] bArr, String str) {
            if (z10) {
                VVpVRy.uTIfLNK0(bArr);
                VVpVRy.uTIfLNK0(str);
            }
            this.njNibPNp = z10;
            this.vo5p9AUA = bArr;
            this.gmzPK = str;
        }

        public static MY3jR qLLw0g() {
            return new MY3jR();
        }

        public boolean egsKh() {
            return this.njNibPNp;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeysRequestOptions)) {
                return false;
            }
            PasskeysRequestOptions passkeysRequestOptions = (PasskeysRequestOptions) obj;
            return this.njNibPNp == passkeysRequestOptions.njNibPNp && Arrays.equals(this.vo5p9AUA, passkeysRequestOptions.vo5p9AUA) && ((str = this.gmzPK) == (str2 = passkeysRequestOptions.gmzPK) || (str != null && str.equals(str2)));
        }

        public int hashCode() {
            return (Arrays.hashCode(new Object[]{Boolean.valueOf(this.njNibPNp), this.gmzPK}) * 31) + Arrays.hashCode(this.vo5p9AUA);
        }

        public byte[] q1ORKN() {
            return this.vo5p9AUA;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
            yp21t1.AAnYcst.eLbhX59K(parcel, 1, egsKh());
            yp21t1.AAnYcst.dUI84(parcel, 2, q1ORKN(), false);
            yp21t1.AAnYcst.mK94T(parcel, 3, yxejkub(), false);
            yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
        }

        public String yxejkub() {
            return this.gmzPK;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class PasswordRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<PasswordRequestOptions> CREATOR = new N1vNRFSd();
        public final boolean njNibPNp;

        public PasswordRequestOptions(boolean z10) {
            this.njNibPNp = z10;
        }

        public boolean equals(Object obj) {
            return (obj instanceof PasswordRequestOptions) && this.njNibPNp == ((PasswordRequestOptions) obj).njNibPNp;
        }

        public int hashCode() {
            return Lx1jI.aXYSYCVY(Boolean.valueOf(this.njNibPNp));
        }

        public boolean qLLw0g() {
            return this.njNibPNp;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
            yp21t1.AAnYcst.eLbhX59K(parcel, 1, qLLw0g());
            yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
        }
    }

    public BeginSignInRequest(PasswordRequestOptions passwordRequestOptions, GoogleIdTokenRequestOptions googleIdTokenRequestOptions, String str, boolean z10, int i10, PasskeysRequestOptions passkeysRequestOptions, PasskeyJsonRequestOptions passkeyJsonRequestOptions) {
        this.njNibPNp = (PasswordRequestOptions) VVpVRy.uTIfLNK0(passwordRequestOptions);
        this.vo5p9AUA = (GoogleIdTokenRequestOptions) VVpVRy.uTIfLNK0(googleIdTokenRequestOptions);
        this.gmzPK = str;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = i10;
        if (passkeysRequestOptions == null) {
            PasskeysRequestOptions.MY3jR mY3jRQLLw0g = PasskeysRequestOptions.qLLw0g();
            mY3jRQLLw0g.aXYSYCVY(false);
            passkeysRequestOptions = mY3jRQLLw0g.eszJ2B0a();
        }
        this.fdmP9GD = passkeysRequestOptions;
        if (passkeyJsonRequestOptions == null) {
            PasskeyJsonRequestOptions.MY3jR mY3jRQLLw0g2 = PasskeyJsonRequestOptions.qLLw0g();
            mY3jRQLLw0g2.aXYSYCVY(false);
            passkeyJsonRequestOptions = mY3jRQLLw0g2.eszJ2B0a();
        }
        this.vskcqLTQ = passkeyJsonRequestOptions;
    }

    public PasswordRequestOptions egsKh() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BeginSignInRequest)) {
            return false;
        }
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) obj;
        return Lx1jI.eszJ2B0a(this.njNibPNp, beginSignInRequest.njNibPNp) && Lx1jI.eszJ2B0a(this.vo5p9AUA, beginSignInRequest.vo5p9AUA) && Lx1jI.eszJ2B0a(this.fdmP9GD, beginSignInRequest.fdmP9GD) && Lx1jI.eszJ2B0a(this.vskcqLTQ, beginSignInRequest.vskcqLTQ) && Lx1jI.eszJ2B0a(this.gmzPK, beginSignInRequest.gmzPK) && this.zYD7SXW6 == beginSignInRequest.zYD7SXW6 && this.xINpNt2d == beginSignInRequest.xINpNt2d;
    }

    public boolean fIz14cTt() {
        return this.zYD7SXW6;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.njNibPNp, this.vo5p9AUA, this.fdmP9GD, this.vskcqLTQ, this.gmzPK, Boolean.valueOf(this.zYD7SXW6));
    }

    public PasskeyJsonRequestOptions q1ORKN() {
        return this.vskcqLTQ;
    }

    public GoogleIdTokenRequestOptions qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = yp21t1.AAnYcst.eszJ2B0a(parcel);
        yp21t1.AAnYcst.c1pvtY(parcel, 1, egsKh(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 2, qLLw0g(), i10, false);
        yp21t1.AAnYcst.mK94T(parcel, 3, this.gmzPK, false);
        yp21t1.AAnYcst.eLbhX59K(parcel, 4, fIz14cTt());
        yp21t1.AAnYcst.yxejkub(parcel, 5, this.xINpNt2d);
        yp21t1.AAnYcst.c1pvtY(parcel, 6, yxejkub(), i10, false);
        yp21t1.AAnYcst.c1pvtY(parcel, 7, q1ORKN(), i10, false);
        yp21t1.AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public PasskeysRequestOptions yxejkub() {
        return this.fdmP9GD;
    }
}
