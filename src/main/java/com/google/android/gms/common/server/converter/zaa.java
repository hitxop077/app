package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import bchhm.MY3jR;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new MY3jR();
    public final int njNibPNp;
    public final StringToIntConverter vo5p9AUA;

    public zaa(int i10, StringToIntConverter stringToIntConverter) {
        this.njNibPNp = i10;
        this.vo5p9AUA = stringToIntConverter;
    }

    public static zaa qLLw0g(FastJsonResponse.MY3jR mY3jR) {
        if (mY3jR instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) mY3jR);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    public final FastJsonResponse.MY3jR q1ORKN() {
        StringToIntConverter stringToIntConverter = this.vo5p9AUA;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.njNibPNp;
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, i11);
        AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10, false);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public zaa(StringToIntConverter stringToIntConverter) {
        this.njNibPNp = 1;
        this.vo5p9AUA = stringToIntConverter;
    }
}
