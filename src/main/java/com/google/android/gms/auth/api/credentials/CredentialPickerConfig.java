package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import y43rtgh.XbU7b;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class CredentialPickerConfig extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CredentialPickerConfig> CREATOR = new XbU7b();
    public final boolean gmzPK;
    public final int njNibPNp;
    public final boolean vo5p9AUA;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public boolean eszJ2B0a = false;
        public boolean aXYSYCVY = true;
        public int eLbhX59K = 1;

        public CredentialPickerConfig eszJ2B0a() {
            return new CredentialPickerConfig(2, this.eszJ2B0a, this.aXYSYCVY, false, this.eLbhX59K);
        }
    }

    public CredentialPickerConfig(int i10, boolean z10, boolean z11, boolean z12, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = z10;
        this.gmzPK = z11;
        if (i10 < 2) {
            this.zYD7SXW6 = true == z12 ? 3 : 1;
        } else {
            this.zYD7SXW6 = i11;
        }
    }

    public boolean q1ORKN() {
        return this.vo5p9AUA;
    }

    public boolean qLLw0g() {
        return this.zYD7SXW6 == 3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.eLbhX59K(parcel, 1, q1ORKN());
        AAnYcst.eLbhX59K(parcel, 2, yxejkub());
        AAnYcst.eLbhX59K(parcel, 3, qLLw0g());
        AAnYcst.yxejkub(parcel, 4, this.zYD7SXW6);
        AAnYcst.yxejkub(parcel, 1000, this.njNibPNp);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public boolean yxejkub() {
        return this.gmzPK;
    }
}
