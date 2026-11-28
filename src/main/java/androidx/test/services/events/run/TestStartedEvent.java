package androidx.test.services.events.run;

import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class TestStartedEvent extends TestRunEventWithTestCase {
    public TestStartedEvent(Parcel parcel) {
        super(parcel);
    }

    @Override // androidx.test.services.events.run.TestRunEvent
    public TestRunEvent.EventType eszJ2B0a() {
        return TestRunEvent.EventType.TEST_STARTED;
    }
}
