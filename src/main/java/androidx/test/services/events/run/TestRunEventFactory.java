package androidx.test.services.events.run;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
final class TestRunEventFactory implements Parcelable.Creator<TestRunEvent> {

    /* JADX INFO: renamed from: androidx.test.services.events.run.TestRunEventFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TestRunEvent.EventType.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[TestRunEvent.EventType.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[TestRunEvent.EventType.TEST_STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[TestRunEvent.EventType.TEST_FINISHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[TestRunEvent.EventType.TEST_ASSUMPTION_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[TestRunEvent.EventType.TEST_FAILURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[TestRunEvent.EventType.TEST_IGNORED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[TestRunEvent.EventType.FINISHED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public TestRunEvent[] newArray(int i10) {
        return new TestRunEvent[i10];
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public TestRunEvent createFromParcel(Parcel parcel) {
        TestRunEvent.EventType eventTypeValueOf = TestRunEvent.EventType.valueOf(parcel.readString());
        switch (AnonymousClass1.eszJ2B0a[eventTypeValueOf.ordinal()]) {
            case 1:
                return new TestRunStartedEvent(parcel);
            case 2:
                return new TestStartedEvent(parcel);
            case 3:
                return new TestFinishedEvent(parcel);
            case 4:
                return new TestAssumptionFailureEvent(parcel);
            case 5:
                return new TestFailureEvent(parcel);
            case 6:
                return new TestIgnoredEvent(parcel);
            case 7:
                return new TestRunFinishedEvent(parcel);
            default:
                throw new IllegalArgumentException("Unhandled event type: " + String.valueOf(eventTypeValueOf));
        }
    }
}
