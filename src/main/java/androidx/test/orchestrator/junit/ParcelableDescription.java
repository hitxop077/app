package androidx.test.orchestrator.junit;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ParcelableDescription implements Parcelable {
    public static final Parcelable.Creator<ParcelableDescription> CREATOR = new Parcelable.Creator<ParcelableDescription>() { // from class: androidx.test.orchestrator.junit.ParcelableDescription.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ParcelableDescription[] newArray(int i10) {
            return new ParcelableDescription[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ParcelableDescription createFromParcel(Parcel parcel) {
            return new ParcelableDescription(parcel);
        }
    };
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String eszJ2B0a(Parcel parcel) {
        String string = parcel.readString();
        return string == null ? "" : string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeString(this.gmzPK);
    }

    public ParcelableDescription(Parcel parcel) {
        this.njNibPNp = eszJ2B0a(parcel);
        this.vo5p9AUA = eszJ2B0a(parcel);
        this.gmzPK = eszJ2B0a(parcel);
    }
}
