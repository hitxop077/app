package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.internal.util.Checks;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TestRunInfo implements Parcelable {
    public static final Parcelable.Creator<TestRunInfo> CREATOR = new Parcelable.Creator<TestRunInfo>() { // from class: androidx.test.services.events.TestRunInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public TestRunInfo[] newArray(int i10) {
            return new TestRunInfo[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public TestRunInfo createFromParcel(Parcel parcel) {
            return new TestRunInfo(parcel);
        }
    };
    public final String njNibPNp;
    public final List vo5p9AUA;

    public TestRunInfo(Parcel parcel) {
        Checks.aXYSYCVY(parcel, "source cannot be null");
        this.njNibPNp = (String) Checks.aXYSYCVY(parcel.readString(), "className cannot be null");
        ArrayList arrayList = new ArrayList();
        this.vo5p9AUA = arrayList;
        parcel.readTypedList(arrayList, TestCaseInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeTypedList(this.vo5p9AUA);
    }
}
