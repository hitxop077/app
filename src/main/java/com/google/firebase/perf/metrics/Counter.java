package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Counter implements Parcelable {
    public static final Parcelable.Creator<Counter> CREATOR = new MY3jR();
    public final String njNibPNp;
    public final AtomicLong vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Counter[] newArray(int i10) {
            return new Counter[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Counter createFromParcel(Parcel parcel) {
            return new Counter(parcel, null);
        }
    }

    public /* synthetic */ Counter(Parcel parcel, MY3jR mY3jR) {
        this(parcel);
    }

    public String aXYSYCVY() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void eLbhX59K(long j10) {
        this.vo5p9AUA.addAndGet(j10);
    }

    public long eszJ2B0a() {
        return this.vo5p9AUA.get();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeLong(this.vo5p9AUA.get());
    }

    public void zDWsfFRp(long j10) {
        this.vo5p9AUA.set(j10);
    }

    public Counter(String str) {
        this.njNibPNp = str;
        this.vo5p9AUA = new AtomicLong(0L);
    }

    public Counter(Parcel parcel) {
        this.njNibPNp = parcel.readString();
        this.vo5p9AUA = new AtomicLong(parcel.readLong());
    }
}
