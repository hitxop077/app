package com.paytm.network.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CacheMatrices implements Parcelable {
    public static final Parcelable.Creator<CacheMatrices> CREATOR = new Parcelable.Creator<CacheMatrices>() { // from class: com.paytm.network.model.CacheMatrices.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CacheMatrices createFromParcel(Parcel parcel) {
            return new CacheMatrices(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CacheMatrices[] newArray(int i10) {
            return new CacheMatrices[i10];
        }
    };
    String cacheHit;
    private long cacheServingTime;

    public CacheMatrices(String str, long j10) {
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

    public CacheMatrices(Parcel parcel) {
        this.cacheHit = parcel.readString();
        this.cacheServingTime = parcel.readLong();
    }
}
