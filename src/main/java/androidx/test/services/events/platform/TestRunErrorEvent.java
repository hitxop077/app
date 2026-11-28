package androidx.test.services.events.platform;

import android.os.Parcel;
import androidx.test.services.events.ErrorInfo;
import androidx.test.services.events.TestRunInfo;
import androidx.test.services.events.TimeStamp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class TestRunErrorEvent extends TestPlatformEvent {
    public final TimeStamp gmzPK;
    public final TestRunInfo njNibPNp;
    public final ErrorInfo vo5p9AUA;

    public TestRunErrorEvent(Parcel parcel) {
        this.njNibPNp = new TestRunInfo(parcel);
        this.vo5p9AUA = new ErrorInfo(parcel);
        this.gmzPK = new TimeStamp(parcel);
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent
    public TestPlatformEvent.EventType eszJ2B0a() {
        return TestPlatformEvent.EventType.TEST_RUN_ERROR;
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        this.njNibPNp.writeToParcel(parcel, i10);
        this.vo5p9AUA.writeToParcel(parcel, i10);
        this.gmzPK.writeToParcel(parcel, i10);
    }
}
