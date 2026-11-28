package androidx.test.services.events.run;

import android.os.Parcel;
import androidx.test.services.events.FailureInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class TestFailureEvent extends TestRunEventWithTestCase {
    public final FailureInfo vo5p9AUA;

    public TestFailureEvent(Parcel parcel) {
        super(parcel);
        this.vo5p9AUA = new FailureInfo(parcel);
    }

    @Override // androidx.test.services.events.run.TestRunEvent
    public TestRunEvent.EventType eszJ2B0a() {
        return TestRunEvent.EventType.TEST_FAILURE;
    }

    @Override // androidx.test.services.events.run.TestRunEventWithTestCase, androidx.test.services.events.run.TestRunEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, 0);
        this.vo5p9AUA.writeToParcel(parcel, 0);
    }
}
