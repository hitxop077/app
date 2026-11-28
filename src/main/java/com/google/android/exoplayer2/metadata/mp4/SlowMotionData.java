package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.common.base.VVpVRy;
import com.google.common.collect.ANa7XE;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new MY3jR();
    public final List njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public SlowMotionData[] newArray(int i10) {
            return new SlowMotionData[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public SlowMotionData createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, Segment.class.getClassLoader());
            return new SlowMotionData(arrayList);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Segment implements Parcelable {
        public final int gmzPK;
        public final long njNibPNp;
        public final long vo5p9AUA;
        public static final Comparator zYD7SXW6 = new Comparator() { // from class: jtx65c5h.MY3jR
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                SlowMotionData.Segment segment = (SlowMotionData.Segment) obj;
                SlowMotionData.Segment segment2 = (SlowMotionData.Segment) obj2;
                return ANa7XE.qLLw0g().ivfTYNl(segment.njNibPNp, segment2.njNibPNp).ivfTYNl(segment.vo5p9AUA, segment2.vo5p9AUA).zDWsfFRp(segment.gmzPK, segment2.gmzPK).zPJpxWz();
            }
        };
        public static final Parcelable.Creator<Segment> CREATOR = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public Segment[] newArray(int i10) {
                return new Segment[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public Segment createFromParcel(Parcel parcel) {
                return new Segment(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }
        }

        public Segment(long j10, long j11, int i10) {
            t3jmd7k.MY3jR.eszJ2B0a(j10 < j11);
            this.njNibPNp = j10;
            this.vo5p9AUA = j11;
            this.gmzPK = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && Segment.class == obj.getClass()) {
                Segment segment = (Segment) obj;
                if (this.njNibPNp == segment.njNibPNp && this.vo5p9AUA == segment.vo5p9AUA && this.gmzPK == segment.gmzPK) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return VVpVRy.aXYSYCVY(Long.valueOf(this.njNibPNp), Long.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK));
        }

        public String toString() {
            return YcaGN.mK94T("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.njNibPNp), Long.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.njNibPNp);
            parcel.writeLong(this.vo5p9AUA);
            parcel.writeInt(this.gmzPK);
        }
    }

    public SlowMotionData(List list) {
        this.njNibPNp = list;
        t3jmd7k.MY3jR.eszJ2B0a(!eszJ2B0a(list));
    }

    public static boolean eszJ2B0a(List list) {
        if (list.isEmpty()) {
            return false;
        }
        long j10 = ((Segment) list.get(0)).vo5p9AUA;
        for (int i10 = 1; i10 < list.size(); i10++) {
            if (((Segment) list.get(i10)).njNibPNp < j10) {
                return true;
            }
            j10 = ((Segment) list.get(i10)).vo5p9AUA;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SlowMotionData.class != obj.getClass()) {
            return false;
        }
        return this.njNibPNp.equals(((SlowMotionData) obj).njNibPNp);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public String toString() {
        String strValueOf = String.valueOf(this.njNibPNp);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21);
        sb2.append("SlowMotion: segments=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.njNibPNp);
    }
}
