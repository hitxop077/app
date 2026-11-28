package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ReviewInfo implements Parcelable {
    public static final Parcelable.Creator<ReviewInfo> CREATOR = new LNd998w();

    public abstract boolean aXYSYCVY();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public abstract PendingIntent eszJ2B0a();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(eszJ2B0a(), 0);
        parcel.writeInt(aXYSYCVY() ? 1 : 0);
    }
}
