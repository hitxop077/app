package com.google.android.play.integrity.internal;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ItX6BnZf {
    static {
        ItX6BnZf.class.getClassLoader();
    }

    public static void eLbhX59K(Parcel parcel, Parcelable parcelable) {
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
    }

    public static Parcelable eszJ2B0a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    public static void aXYSYCVY(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail <= 0) {
            return;
        }
        throw new BadParcelableException(lqJkkIVotwJU.MIUmgXwf + iDataAvail);
    }
}
