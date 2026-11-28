package androidx.test.orchestrator.junit;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ParcelableFailure implements Parcelable {
    public static final Parcelable.Creator<ParcelableFailure> CREATOR = new Parcelable.Creator<ParcelableFailure>() { // from class: androidx.test.orchestrator.junit.ParcelableFailure.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ParcelableFailure[] newArray(int i10) {
            return new ParcelableFailure[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ParcelableFailure createFromParcel(Parcel parcel) {
            return new ParcelableFailure(parcel);
        }
    };
    public final ParcelableDescription njNibPNp;
    public final String vo5p9AUA;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.njNibPNp, 0);
        parcel.writeString(this.vo5p9AUA);
    }

    public ParcelableFailure(Parcel parcel) {
        this.njNibPNp = (ParcelableDescription) parcel.readParcelable(ParcelableDescription.class.getClassLoader());
        this.vo5p9AUA = parcel.readString();
    }
}
