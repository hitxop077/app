package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SmtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<SmtaMetadataEntry> CREATOR = new MY3jR();
    public final float njNibPNp;
    public final int vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public SmtaMetadataEntry[] newArray(int i10) {
            return new SmtaMetadataEntry[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public SmtaMetadataEntry createFromParcel(Parcel parcel) {
            return new SmtaMetadataEntry(parcel, (MY3jR) null);
        }
    }

    public /* synthetic */ SmtaMetadataEntry(Parcel parcel, MY3jR mY3jR) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SmtaMetadataEntry.class == obj.getClass()) {
            SmtaMetadataEntry smtaMetadataEntry = (SmtaMetadataEntry) obj;
            if (this.njNibPNp == smtaMetadataEntry.njNibPNp && this.vo5p9AUA == smtaMetadataEntry.vo5p9AUA) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + AAnYcst.eszJ2B0a(this.njNibPNp)) * 31) + this.vo5p9AUA;
    }

    public String toString() {
        float f10 = this.njNibPNp;
        int i10 = this.vo5p9AUA;
        StringBuilder sb2 = new StringBuilder(73);
        sb2.append("smta: captureFrameRate=");
        sb2.append(f10);
        sb2.append(", svcTemporalLayerCount=");
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.njNibPNp);
        parcel.writeInt(this.vo5p9AUA);
    }

    public SmtaMetadataEntry(float f10, int i10) {
        this.njNibPNp = f10;
        this.vo5p9AUA = i10;
    }

    public SmtaMetadataEntry(Parcel parcel) {
        this.njNibPNp = parcel.readFloat();
        this.vo5p9AUA = parcel.readInt();
    }
}
