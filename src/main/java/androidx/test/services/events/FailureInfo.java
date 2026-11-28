package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.internal.util.Checks;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FailureInfo implements Parcelable {
    public static final Parcelable.Creator<FailureInfo> CREATOR = new Parcelable.Creator<FailureInfo>() { // from class: androidx.test.services.events.FailureInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public FailureInfo[] newArray(int i10) {
            return new FailureInfo[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public FailureInfo createFromParcel(Parcel parcel) {
            return new FailureInfo(parcel);
        }
    };
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;
    public final TestCaseInfo zYD7SXW6;

    public FailureInfo(Parcel parcel) {
        Checks.aXYSYCVY(parcel, "source cannot be null");
        this.njNibPNp = parcel.readString();
        this.vo5p9AUA = parcel.readString();
        this.gmzPK = parcel.readString();
        this.zYD7SXW6 = (TestCaseInfo) parcel.readParcelable(TestCaseInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeString(this.vo5p9AUA);
        parcel.writeString(this.gmzPK);
        parcel.writeParcelable(this.zYD7SXW6, i10);
    }
}
