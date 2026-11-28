package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Bv3FS;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import qkwfhx.W7Cnq5;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zag extends AbstractSafeParcelable implements Bv3FS {
    public static final Parcelable.Creator<zag> CREATOR = new W7Cnq5();
    public final List njNibPNp;
    public final String vo5p9AUA;

    public zag(List list, String str) {
        this.njNibPNp = list;
        this.vo5p9AUA = str;
    }

    @Override // com.google.android.gms.common.api.Bv3FS
    public final Status ivfTYNl() {
        return this.vo5p9AUA != null ? Status.fdmP9GD : Status.i2VlO;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        List list = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.nyeBEo(parcel, 1, list, false);
        AAnYcst.mK94T(parcel, 2, this.vo5p9AUA, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }
}
