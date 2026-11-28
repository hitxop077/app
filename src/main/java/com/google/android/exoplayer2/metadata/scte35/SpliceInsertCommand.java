package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import t3jmd7k.QChIE25g;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new MY3jR();
    public final int bBHqyf;
    public final int ca3iT;
    public final boolean dNE3s;
    public final long fdmP9GD;
    public final boolean gmzPK;
    public final long i2VlO;
    public final long njNibPNp;
    public final List pz7TsV;
    public final boolean vo5p9AUA;
    public final long vskcqLTQ;
    public final boolean xINpNt2d;
    public final boolean zYD7SXW6;
    public final int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final long aXYSYCVY;
        public final long eLbhX59K;
        public final int eszJ2B0a;

        public /* synthetic */ AAnYcst(int i10, long j10, long j11, MY3jR mY3jR) {
            this(i10, j10, j11);
        }

        public static AAnYcst eszJ2B0a(Parcel parcel) {
            return new AAnYcst(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void aXYSYCVY(Parcel parcel) {
            parcel.writeInt(this.eszJ2B0a);
            parcel.writeLong(this.aXYSYCVY);
            parcel.writeLong(this.eLbhX59K);
        }

        public AAnYcst(int i10, long j10, long j11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
            this.eLbhX59K = j11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand[] newArray(int i10) {
            return new SpliceInsertCommand[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel, null);
        }
    }

    public /* synthetic */ SpliceInsertCommand(Parcel parcel, MY3jR mY3jR) {
        this(parcel);
    }

    public static SpliceInsertCommand eszJ2B0a(ZKBAd zKBAd, long j10, QChIE25g qChIE25g) {
        List list;
        long j11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int iJdF33N;
        int iJdF33N2;
        boolean z14;
        long jFk0tr = zKBAd.fk0tr();
        boolean z15 = (zKBAd.jdF33N() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jFk0tr2 = -9223372036854775807L;
        if (z15) {
            list = list2;
            j11 = -9223372036854775807L;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            i10 = 0;
            iJdF33N = 0;
            iJdF33N2 = 0;
        } else {
            int iJdF33N3 = zKBAd.jdF33N();
            boolean z16 = (iJdF33N3 & 128) != 0;
            boolean z17 = (iJdF33N3 & 64) != 0;
            boolean z18 = (iJdF33N3 & 32) != 0;
            boolean z19 = (iJdF33N3 & 16) != 0;
            long jAXYSYCVY = (!z17 || z19) ? -9223372036854775807L : TimeSignalCommand.aXYSYCVY(zKBAd, j10);
            if (!z17) {
                int iJdF33N4 = zKBAd.jdF33N();
                ArrayList arrayList = new ArrayList(iJdF33N4);
                int i11 = 0;
                while (i11 < iJdF33N4) {
                    int iJdF33N5 = zKBAd.jdF33N();
                    long jAXYSYCVY2 = !z19 ? TimeSignalCommand.aXYSYCVY(zKBAd, j10) : -9223372036854775807L;
                    arrayList.add(new AAnYcst(iJdF33N5, jAXYSYCVY2, qChIE25g.aXYSYCVY(jAXYSYCVY2), null));
                    i11++;
                    iJdF33N4 = iJdF33N4;
                }
                list2 = arrayList;
            }
            if (z18) {
                long jJdF33N = zKBAd.jdF33N();
                boolean z20 = (128 & jJdF33N) != 0;
                jFk0tr2 = ((((jJdF33N & 1) << 32) | zKBAd.fk0tr()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
            }
            int iD3penA = zKBAd.d3penA();
            long j12 = jAXYSYCVY;
            j11 = jFk0tr2;
            jFk0tr2 = j12;
            iJdF33N = zKBAd.jdF33N();
            iJdF33N2 = zKBAd.jdF33N();
            i10 = iD3penA;
            z13 = z14;
            z10 = z16;
            z11 = z17;
            list = list2;
            z12 = z19;
        }
        return new SpliceInsertCommand(jFk0tr, z15, z10, z11, z12, jFk0tr2, qChIE25g.aXYSYCVY(jFk0tr2), list, z13, j11, i10, iJdF33N, iJdF33N2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.njNibPNp);
        parcel.writeByte(this.vo5p9AUA ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.gmzPK ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.zYD7SXW6 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.xINpNt2d ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.fdmP9GD);
        parcel.writeLong(this.vskcqLTQ);
        int size = this.pz7TsV.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            ((AAnYcst) this.pz7TsV.get(i11)).aXYSYCVY(parcel);
        }
        parcel.writeByte(this.dNE3s ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.i2VlO);
        parcel.writeInt(this.zigsCJW);
        parcel.writeInt(this.ca3iT);
        parcel.writeInt(this.bBHqyf);
    }

    public SpliceInsertCommand(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List list, boolean z14, long j13, int i10, int i11, int i12) {
        this.njNibPNp = j10;
        this.vo5p9AUA = z10;
        this.gmzPK = z11;
        this.zYD7SXW6 = z12;
        this.xINpNt2d = z13;
        this.fdmP9GD = j11;
        this.vskcqLTQ = j12;
        this.pz7TsV = Collections.unmodifiableList(list);
        this.dNE3s = z14;
        this.i2VlO = j13;
        this.zigsCJW = i10;
        this.ca3iT = i11;
        this.bBHqyf = i12;
    }

    public SpliceInsertCommand(Parcel parcel) {
        this.njNibPNp = parcel.readLong();
        this.vo5p9AUA = parcel.readByte() == 1;
        this.gmzPK = parcel.readByte() == 1;
        this.zYD7SXW6 = parcel.readByte() == 1;
        this.xINpNt2d = parcel.readByte() == 1;
        this.fdmP9GD = parcel.readLong();
        this.vskcqLTQ = parcel.readLong();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(AAnYcst.eszJ2B0a(parcel));
        }
        this.pz7TsV = Collections.unmodifiableList(arrayList);
        this.dNE3s = parcel.readByte() == 1;
        this.i2VlO = parcel.readLong();
        this.zigsCJW = parcel.readInt();
        this.ca3iT = parcel.readInt();
        this.bBHqyf = parcel.readInt();
    }
}
