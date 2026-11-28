package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import vdo29.Jg4Z0Io9;
import vdo29.MY3jR;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SignInConfiguration extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new Jg4Z0Io9();
    public final String njNibPNp;
    public final GoogleSignInOptions vo5p9AUA;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        this.njNibPNp = VVpVRy.dUI84(str);
        this.vo5p9AUA = googleSignInOptions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.njNibPNp.equals(signInConfiguration.njNibPNp)) {
            GoogleSignInOptions googleSignInOptions = this.vo5p9AUA;
            GoogleSignInOptions googleSignInOptions2 = signInConfiguration.vo5p9AUA;
            if (googleSignInOptions == null) {
                if (googleSignInOptions2 == null) {
                    return true;
                }
            } else if (googleSignInOptions.equals(googleSignInOptions2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return new MY3jR().eszJ2B0a(this.njNibPNp).eszJ2B0a(this.vo5p9AUA).aXYSYCVY();
    }

    public final GoogleSignInOptions qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.mK94T(parcel, 2, this.njNibPNp, false);
        AAnYcst.c1pvtY(parcel, 5, this.vo5p9AUA, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
