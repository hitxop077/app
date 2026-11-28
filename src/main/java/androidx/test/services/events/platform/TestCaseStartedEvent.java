package androidx.test.services.events.platform;

import android.os.Parcel;
import androidx.test.services.events.TestCaseInfo;
import androidx.test.services.events.TimeStamp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TestCaseStartedEvent extends TestPlatformEvent {
    public final TestCaseInfo njNibPNp;
    public final TimeStamp vo5p9AUA;

    public TestCaseStartedEvent(Parcel parcel) {
        this.njNibPNp = new TestCaseInfo(parcel);
        this.vo5p9AUA = new TimeStamp(parcel);
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent
    public TestPlatformEvent.EventType eszJ2B0a() {
        return TestPlatformEvent.EventType.TEST_CASE_STARTED;
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        this.njNibPNp.writeToParcel(parcel, i10);
        this.vo5p9AUA.writeToParcel(parcel, i10);
    }
}
