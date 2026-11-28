package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import t3jmd7k.QChIE25g;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new MY3jR();
    public final long njNibPNp;
    public final long vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand[] newArray(int i10) {
            return new TimeSignalCommand[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), null);
        }
    }

    public /* synthetic */ TimeSignalCommand(long j10, long j11, MY3jR mY3jR) {
        this(j10, j11);
    }

    public static long aXYSYCVY(ZKBAd zKBAd, long j10) {
        long jJdF33N = zKBAd.jdF33N();
        if ((128 & jJdF33N) != 0) {
            return 8589934591L & ((((jJdF33N & 1) << 32) | zKBAd.fk0tr()) + j10);
        }
        return -9223372036854775807L;
    }

    public static TimeSignalCommand eszJ2B0a(ZKBAd zKBAd, long j10, QChIE25g qChIE25g) {
        long jAXYSYCVY = aXYSYCVY(zKBAd, j10);
        return new TimeSignalCommand(jAXYSYCVY, qChIE25g.aXYSYCVY(jAXYSYCVY));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.njNibPNp);
        parcel.writeLong(this.vo5p9AUA);
    }

    public TimeSignalCommand(long j10, long j11) {
        this.njNibPNp = j10;
        this.vo5p9AUA = j11;
    }
}
