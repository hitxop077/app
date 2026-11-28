package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new MY3jR();
    public final byte[] gmzPK;
    public final long njNibPNp;
    public final long vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public PrivateCommand[] newArray(int i10) {
            return new PrivateCommand[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel, null);
        }
    }

    public /* synthetic */ PrivateCommand(Parcel parcel, MY3jR mY3jR) {
        this(parcel);
    }

    public static PrivateCommand eszJ2B0a(ZKBAd zKBAd, int i10, long j10) {
        long jFk0tr = zKBAd.fk0tr();
        int i11 = i10 - 4;
        byte[] bArr = new byte[i11];
        zKBAd.zPJpxWz(bArr, 0, i11);
        return new PrivateCommand(jFk0tr, bArr, j10);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.njNibPNp);
        parcel.writeLong(this.vo5p9AUA);
        parcel.writeByteArray(this.gmzPK);
    }

    public PrivateCommand(long j10, byte[] bArr, long j11) {
        this.njNibPNp = j11;
        this.vo5p9AUA = j10;
        this.gmzPK = bArr;
    }

    public PrivateCommand(Parcel parcel) {
        this.njNibPNp = parcel.readLong();
        this.vo5p9AUA = parcel.readLong();
        this.gmzPK = (byte[]) YcaGN.zPJpxWz(parcel.createByteArray());
    }
}
