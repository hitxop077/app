package com.google.firebase.perf.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Timer implements Parcelable {
    public static final Parcelable.Creator<Timer> CREATOR = new MY3jR();
    public long njNibPNp;
    public long vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Timer[] newArray(int i10) {
            return new Timer[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Timer createFromParcel(Parcel parcel) {
            return new Timer(parcel, (MY3jR) null);
        }
    }

    public /* synthetic */ Timer(Parcel parcel, MY3jR mY3jR) {
        this(parcel);
    }

    public static long eszJ2B0a() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }

    public static long oZ7qYn() {
        return TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
    }

    public static Timer osx7Pl0E(long j10) {
        long micros = TimeUnit.MILLISECONDS.toMicros(j10);
        return new Timer(oZ7qYn() + (micros - eszJ2B0a()), micros);
    }

    public long aXYSYCVY() {
        return this.njNibPNp + eLbhX59K();
    }

    public void dUI84() {
        this.njNibPNp = oZ7qYn();
        this.vo5p9AUA = eszJ2B0a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long eLbhX59K() {
        return zDWsfFRp(new Timer());
    }

    public long ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.njNibPNp);
        parcel.writeLong(this.vo5p9AUA);
    }

    public long zDWsfFRp(Timer timer) {
        return timer.vo5p9AUA - this.vo5p9AUA;
    }

    public Timer() {
        this(oZ7qYn(), eszJ2B0a());
    }

    public Timer(long j10, long j11) {
        this.njNibPNp = j10;
        this.vo5p9AUA = j11;
    }

    public Timer(Parcel parcel) {
        this(parcel.readLong(), parcel.readLong());
    }
}
