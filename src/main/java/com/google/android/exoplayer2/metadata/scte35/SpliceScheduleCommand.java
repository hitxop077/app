package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new MY3jR();
    public final List njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final long aXYSYCVY;
        public final int eszJ2B0a;

        public /* synthetic */ AAnYcst(int i10, long j10, MY3jR mY3jR) {
            this(i10, j10);
        }

        public static AAnYcst eLbhX59K(Parcel parcel) {
            return new AAnYcst(parcel.readInt(), parcel.readLong());
        }

        public final void zDWsfFRp(Parcel parcel) {
            parcel.writeInt(this.eszJ2B0a);
            parcel.writeLong(this.aXYSYCVY);
        }

        public AAnYcst(int i10, long j10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand[] newArray(int i10) {
            return new SpliceScheduleCommand[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, MY3jR mY3jR) {
        this(parcel);
    }

    public static SpliceScheduleCommand eszJ2B0a(ZKBAd zKBAd) {
        int iJdF33N = zKBAd.jdF33N();
        ArrayList arrayList = new ArrayList(iJdF33N);
        for (int i10 = 0; i10 < iJdF33N; i10++) {
            arrayList.add(RFQ3AA8.ivfTYNl(zKBAd));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int size = this.njNibPNp.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            ((RFQ3AA8) this.njNibPNp.get(i11)).osx7Pl0E(parcel);
        }
    }

    public SpliceScheduleCommand(List list) {
        this.njNibPNp = Collections.unmodifiableList(list);
    }

    public SpliceScheduleCommand(Parcel parcel) {
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(RFQ3AA8.zDWsfFRp(parcel));
        }
        this.njNibPNp = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final boolean aXYSYCVY;
        public final boolean dUI84;
        public final boolean eLbhX59K;
        public final long eszJ2B0a;
        public final long ivfTYNl;
        public final long oZ7qYn;
        public final List osx7Pl0E;
        public final int qLLw0g;
        public final int rjljd6i;
        public final boolean zDWsfFRp;
        public final int zPJpxWz;

        public RFQ3AA8(long j10, boolean z10, boolean z11, boolean z12, List list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
            this.zDWsfFRp = z12;
            this.osx7Pl0E = Collections.unmodifiableList(list);
            this.ivfTYNl = j11;
            this.dUI84 = z13;
            this.oZ7qYn = j12;
            this.rjljd6i = i10;
            this.zPJpxWz = i11;
            this.qLLw0g = i12;
        }

        public static RFQ3AA8 ivfTYNl(ZKBAd zKBAd) {
            ArrayList arrayList;
            boolean z10;
            boolean z11;
            long j10;
            boolean z12;
            long j11;
            int i10;
            int i11;
            int iJdF33N;
            boolean z13;
            long jFk0tr;
            long jFk0tr2 = zKBAd.fk0tr();
            boolean z14 = true;
            if ((zKBAd.jdF33N() & 128) == 0) {
                z14 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z14) {
                arrayList = arrayList2;
                z10 = false;
                z11 = false;
                j10 = -9223372036854775807L;
                z12 = false;
                j11 = -9223372036854775807L;
                i10 = 0;
                i11 = 0;
                iJdF33N = 0;
            } else {
                int iJdF33N2 = zKBAd.jdF33N();
                boolean z15 = (iJdF33N2 & 128) != 0;
                boolean z16 = (iJdF33N2 & 64) != 0 ? z14 : false;
                boolean z17 = (iJdF33N2 & 32) != 0 ? z14 : false;
                long jFk0tr3 = z16 ? zKBAd.fk0tr() : -9223372036854775807L;
                if (!z16) {
                    int iJdF33N3 = zKBAd.jdF33N();
                    ArrayList arrayList3 = new ArrayList(iJdF33N3);
                    int i12 = 0;
                    while (i12 < iJdF33N3) {
                        arrayList3.add(new AAnYcst(zKBAd.jdF33N(), zKBAd.fk0tr(), null));
                        i12++;
                        iJdF33N3 = iJdF33N3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z17) {
                    long jJdF33N = zKBAd.jdF33N();
                    boolean z18 = (128 & jJdF33N) != 0;
                    jFk0tr = ((((jJdF33N & 1) << 32) | zKBAd.fk0tr()) * 1000) / 90;
                    z13 = z18;
                } else {
                    z13 = false;
                    jFk0tr = -9223372036854775807L;
                }
                int iD3penA = zKBAd.d3penA();
                int iJdF33N4 = zKBAd.jdF33N();
                boolean z19 = z15;
                z12 = z13;
                z10 = z19;
                iJdF33N = zKBAd.jdF33N();
                long j12 = jFk0tr3;
                i10 = iD3penA;
                i11 = iJdF33N4;
                long j13 = jFk0tr;
                arrayList = arrayList2;
                z11 = z16;
                j10 = j12;
                j11 = j13;
            }
            return new RFQ3AA8(jFk0tr2, z14, z10, z11, arrayList, j10, z12, j11, i10, i11, iJdF33N);
        }

        public static RFQ3AA8 zDWsfFRp(Parcel parcel) {
            return new RFQ3AA8(parcel);
        }

        public final void osx7Pl0E(Parcel parcel) {
            parcel.writeLong(this.eszJ2B0a);
            parcel.writeByte(this.aXYSYCVY ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.eLbhX59K ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.zDWsfFRp ? (byte) 1 : (byte) 0);
            int size = this.osx7Pl0E.size();
            parcel.writeInt(size);
            for (int i10 = 0; i10 < size; i10++) {
                ((AAnYcst) this.osx7Pl0E.get(i10)).zDWsfFRp(parcel);
            }
            parcel.writeLong(this.ivfTYNl);
            parcel.writeByte(this.dUI84 ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.oZ7qYn);
            parcel.writeInt(this.rjljd6i);
            parcel.writeInt(this.zPJpxWz);
            parcel.writeInt(this.qLLw0g);
        }

        public RFQ3AA8(Parcel parcel) {
            this.eszJ2B0a = parcel.readLong();
            this.aXYSYCVY = parcel.readByte() == 1;
            this.eLbhX59K = parcel.readByte() == 1;
            this.zDWsfFRp = parcel.readByte() == 1;
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(AAnYcst.eLbhX59K(parcel));
            }
            this.osx7Pl0E = Collections.unmodifiableList(arrayList);
            this.ivfTYNl = parcel.readLong();
            this.dUI84 = parcel.readByte() == 1;
            this.oZ7qYn = parcel.readLong();
            this.rjljd6i = parcel.readInt();
            this.zPJpxWz = parcel.readInt();
            this.qLLw0g = parcel.readInt();
        }
    }
}
