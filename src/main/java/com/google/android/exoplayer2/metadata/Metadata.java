package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.FOuNY;
import com.google.android.exoplayer2.LzHtV;
import java.util.Arrays;
import java.util.List;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new MY3jR();
    public final Entry[] njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Metadata[] newArray(int i10) {
            return new Metadata[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }
    }

    public Metadata(Entry... entryArr) {
        this.njNibPNp = entryArr;
    }

    public Metadata aXYSYCVY(Metadata metadata) {
        return metadata == null ? this : eszJ2B0a(metadata.njNibPNp);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Entry eLbhX59K(int i10) {
        return this.njNibPNp[i10];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.njNibPNp, ((Metadata) obj).njNibPNp);
    }

    public Metadata eszJ2B0a(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata((Entry[]) YcaGN.cNOKsX(this.njNibPNp, entryArr));
    }

    public int hashCode() {
        return Arrays.hashCode(this.njNibPNp);
    }

    public String toString() {
        String strValueOf = String.valueOf(Arrays.toString(this.njNibPNp));
        return strValueOf.length() != 0 ? "entries=".concat(strValueOf) : new String("entries=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.njNibPNp.length);
        for (Entry entry : this.njNibPNp) {
            parcel.writeParcelable(entry, 0);
        }
    }

    public int zDWsfFRp() {
        return this.njNibPNp.length;
    }

    public Metadata(List list) {
        this.njNibPNp = (Entry[]) list.toArray(new Entry[0]);
    }

    public Metadata(Parcel parcel) {
        this.njNibPNp = new Entry[parcel.readInt()];
        int i10 = 0;
        while (true) {
            Entry[] entryArr = this.njNibPNp;
            if (i10 >= entryArr.length) {
                return;
            }
            entryArr[i10] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
            i10++;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface Entry extends Parcelable {
        default LzHtV jAMNa31d() {
            return null;
        }

        default byte[] k3b39g5() {
            return null;
        }

        default void nZaGFW(FOuNY.AAnYcst aAnYcst) {
        }
    }
}
