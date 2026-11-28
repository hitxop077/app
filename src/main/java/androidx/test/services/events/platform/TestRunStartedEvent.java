package androidx.test.services.events.platform;

import android.os.Parcel;
import androidx.test.services.events.TestRunInfo;
import androidx.test.services.events.TimeStamp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class TestRunStartedEvent extends TestPlatformEvent {
    public final TestRunInfo njNibPNp;
    public final TimeStamp vo5p9AUA;

    public TestRunStartedEvent(Parcel parcel) {
        this.njNibPNp = new TestRunInfo(parcel);
        this.vo5p9AUA = new TimeStamp(parcel);
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent
    public TestPlatformEvent.EventType eszJ2B0a() {
        return TestPlatformEvent.EventType.TEST_RUN_STARTED;
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        this.njNibPNp.writeToParcel(parcel, i10);
        this.vo5p9AUA.writeToParcel(parcel, i10);
    }
}
