package com.paytmbank.networkmodule.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkCacheMatrices implements Parcelable {
    public static final Parcelable.Creator<PBNetworkCacheMatrices> CREATOR = new MY3jR();
    String cacheHit;
    private long cacheServingTime;

    public PBNetworkCacheMatrices(String str, long j10) {
        this.cacheHit = str;
        this.cacheServingTime = j10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCacheHit() {
        return this.cacheHit;
    }

    public long getCacheServingTime() {
        return this.cacheServingTime;
    }

    public boolean isCacheServed() {
        String str = this.cacheHit;
        if (str == null) {
            return false;
        }
        return str.equals("cache-hit");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.cacheHit);
        parcel.writeLong(this.cacheServingTime);
    }

    public PBNetworkCacheMatrices(Parcel parcel) {
        this.cacheHit = parcel.readString();
        this.cacheServingTime = parcel.readLong();
    }
}
