package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import vdo29.RFQ3AA8;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new RFQ3AA8();
    public Bundle gmzPK;
    public final int njNibPNp;
    public int vo5p9AUA;

    public GoogleSignInOptionsExtensionParcelable(int i10, int i11, Bundle bundle) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = bundle;
    }

    public int qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.yxejkub(parcel, 2, qLLw0g());
        AAnYcst.ivfTYNl(parcel, 3, this.gmzPK, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
