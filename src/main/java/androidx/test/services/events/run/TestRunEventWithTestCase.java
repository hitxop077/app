package androidx.test.services.events.run;

import android.os.Parcel;
import androidx.test.services.events.TestCaseInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TestRunEventWithTestCase extends TestRunEvent {
    public final TestCaseInfo njNibPNp;

    public TestRunEventWithTestCase(Parcel parcel) {
        this.njNibPNp = new TestCaseInfo(parcel);
    }

    @Override // androidx.test.services.events.run.TestRunEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        this.njNibPNp.writeToParcel(parcel, i10);
    }
}
