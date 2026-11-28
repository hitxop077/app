package com.google.android.gms.cast.framework.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import uted8rvi.VI3TfJlk;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ImageHints extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ImageHints> CREATOR = new VI3TfJlk();
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;

    public ImageHints(int i10, int i11, int i12) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
    }

    public int q1ORKN() {
        return this.njNibPNp;
    }

    public int qLLw0g() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 2, q1ORKN());
        AAnYcst.yxejkub(parcel, 3, yxejkub());
        AAnYcst.yxejkub(parcel, 4, qLLw0g());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.vo5p9AUA;
    }
}
