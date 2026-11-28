package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc implements Parcelable.Creator {
    public static final NUIvmoc aXYSYCVY = new NUIvmoc(new O5Z56VT6());
    public final Parcelable.Creator eszJ2B0a;

    public NUIvmoc(Parcelable.Creator creator) {
        this.eszJ2B0a = creator;
    }

    public static NUIvmoc eszJ2B0a() {
        return aXYSYCVY;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        if (parcel.readInt() == -204102970) {
            return O5Z56VT6.eszJ2B0a(parcel);
        }
        parcel.setDataPosition(iDataPosition - 4);
        return ApiMetadata.q1ORKN();
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new ApiMetadata[i10];
    }
}
