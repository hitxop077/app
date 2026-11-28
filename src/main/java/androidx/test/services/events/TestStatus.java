package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.internal.util.Checks;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TestStatus implements Parcelable {
    public static final Parcelable.Creator<TestStatus> CREATOR = new Parcelable.Creator<TestStatus>() { // from class: androidx.test.services.events.TestStatus.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public TestStatus[] newArray(int i10) {
            return new TestStatus[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public TestStatus createFromParcel(Parcel parcel) {
            return new TestStatus(parcel);
        }
    };
    public Status njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum Status {
        CANCELLED,
        IGNORED,
        SKIPPED,
        ABORTED,
        PASSED,
        FAILED
    }

    public TestStatus(Parcel parcel) {
        Checks.aXYSYCVY(parcel, "source cannot be null");
        this.njNibPNp = Status.valueOf((String) Checks.aXYSYCVY(parcel.readString(), "status cannot be null"));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp.name());
    }
}
