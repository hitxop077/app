package androidx.test.services.events.discovery;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
final class TestDiscoveryEventFactory implements Parcelable.Creator<TestDiscoveryEvent> {

    /* JADX INFO: renamed from: androidx.test.services.events.discovery.TestDiscoveryEventFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TestDiscoveryEvent.EventType.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[TestDiscoveryEvent.EventType.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[TestDiscoveryEvent.EventType.TEST_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[TestDiscoveryEvent.EventType.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[TestDiscoveryEvent.EventType.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public TestDiscoveryEvent[] newArray(int i10) {
        return new TestDiscoveryEvent[i10];
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public TestDiscoveryEvent createFromParcel(Parcel parcel) {
        TestDiscoveryEvent.EventType eventTypeValueOf = TestDiscoveryEvent.EventType.valueOf(parcel.readString());
        int i10 = AnonymousClass1.eszJ2B0a[eventTypeValueOf.ordinal()];
        if (i10 == 1) {
            return new TestDiscoveryStartedEvent();
        }
        if (i10 == 2) {
            return new TestFoundEvent(parcel);
        }
        if (i10 == 3) {
            return new TestDiscoveryErrorEvent(parcel);
        }
        if (i10 == 4) {
            return new TestDiscoveryFinishedEvent();
        }
        throw new IllegalArgumentException("Unhandled event type: " + String.valueOf(eventTypeValueOf));
    }
}
