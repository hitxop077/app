package androidx.test.services.events.platform;

import android.os.Parcel;
import androidx.test.services.events.TestCaseInfo;
import androidx.test.services.events.TestStatus;
import androidx.test.services.events.TimeStamp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class TestCaseFinishedEvent extends TestPlatformEvent {
    public final TimeStamp gmzPK;
    public final TestCaseInfo njNibPNp;
    public final TestStatus vo5p9AUA;

    public TestCaseFinishedEvent(Parcel parcel) {
        this.njNibPNp = new TestCaseInfo(parcel);
        this.vo5p9AUA = new TestStatus(parcel);
        this.gmzPK = new TimeStamp(parcel);
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent
    public TestPlatformEvent.EventType eszJ2B0a() {
        return TestPlatformEvent.EventType.TEST_CASE_FINISHED;
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        this.njNibPNp.writeToParcel(parcel, i10);
        this.vo5p9AUA.writeToParcel(parcel, i10);
        this.gmzPK.writeToParcel(parcel, i10);
    }
}
