package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.Lx1jI;
import java.util.Locale;
import mo6arccs.MY3jR;
import pdtz1zs.Jg4Z0Io9;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LaunchOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LaunchOptions> CREATOR = new Jg4Z0Io9();
    public boolean gmzPK;
    public boolean njNibPNp;
    public String vo5p9AUA;
    public CredentialsData zYD7SXW6;

    public LaunchOptions() {
        this(false, MY3jR.ivfTYNl(Locale.getDefault()), false, null);
    }

    public boolean egsKh() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LaunchOptions)) {
            return false;
        }
        LaunchOptions launchOptions = (LaunchOptions) obj;
        return this.njNibPNp == launchOptions.njNibPNp && MY3jR.osx7Pl0E(this.vo5p9AUA, launchOptions.vo5p9AUA) && this.gmzPK == launchOptions.gmzPK && MY3jR.osx7Pl0E(this.zYD7SXW6, launchOptions.zYD7SXW6);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Boolean.valueOf(this.njNibPNp), this.vo5p9AUA, Boolean.valueOf(this.gmzPK), this.zYD7SXW6);
    }

    public CredentialsData q1ORKN() {
        return this.zYD7SXW6;
    }

    public boolean qLLw0g() {
        return this.gmzPK;
    }

    public String toString() {
        return String.format("LaunchOptions(relaunchIfRunning=%b, language=%s, androidReceiverCompatible: %b)", Boolean.valueOf(this.njNibPNp), this.vo5p9AUA, Boolean.valueOf(this.gmzPK));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.eLbhX59K(parcel, 2, egsKh());
        AAnYcst.mK94T(parcel, 3, yxejkub(), false);
        AAnYcst.eLbhX59K(parcel, 4, qLLw0g());
        AAnYcst.c1pvtY(parcel, 5, q1ORKN(), i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public String yxejkub() {
        return this.vo5p9AUA;
    }

    public LaunchOptions(boolean z10, String str, boolean z11, CredentialsData credentialsData) {
        this.njNibPNp = z10;
        this.vo5p9AUA = str;
        this.gmzPK = z11;
        this.zYD7SXW6 = credentialsData;
    }
}
