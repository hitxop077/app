package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import oa53b.LNd998w;
import oa53b.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new MY3jR();
    public final LNd998w njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ParcelImpl[] newArray(int i10) {
            return new ParcelImpl[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ParcelImpl createFromParcel(Parcel parcel) {
            return new ParcelImpl(parcel);
        }
    }

    public ParcelImpl(Parcel parcel) {
        this.njNibPNp = new RFQ3AA8(parcel).n84TFkA9();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LNd998w eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        new RFQ3AA8(parcel).myMyVU(this.njNibPNp);
    }
}
