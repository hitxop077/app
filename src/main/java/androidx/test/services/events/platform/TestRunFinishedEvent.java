package androidx.test.services.events.platform;

import android.os.Parcel;
import androidx.test.services.events.TestRunInfo;
import androidx.test.services.events.TestStatus;
import androidx.test.services.events.TimeStamp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class TestRunFinishedEvent extends TestPlatformEvent {
    public final TimeStamp gmzPK;
    public final TestRunInfo njNibPNp;
    public final TestStatus vo5p9AUA;

    public TestRunFinishedEvent(Parcel parcel) {
        this.njNibPNp = new TestRunInfo(parcel);
        this.vo5p9AUA = new TestStatus(parcel);
        this.gmzPK = new TimeStamp(parcel);
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent
    public TestPlatformEvent.EventType eszJ2B0a() {
        return TestPlatformEvent.EventType.TEST_RUN_FINISHED;
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        this.njNibPNp.writeToParcel(parcel, i10);
        this.vo5p9AUA.writeToParcel(parcel, i10);
        this.gmzPK.writeToParcel(parcel, i10);
    }
}
