package androidx.test.services.events.platform;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TestPlatformEvent implements Parcelable {
    public static final Parcelable.Creator<TestPlatformEvent> CREATOR = new TestPlatformEventFactory();

    /* JADX INFO: compiled from: Obfuscated */
    public enum EventType {
        TEST_RUN_STARTED,
        TEST_RUN_ERROR,
        TEST_RUN_FINISHED,
        TEST_CASE_STARTED,
        TEST_CASE_ERROR,
        TEST_CASE_FINISHED
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract EventType eszJ2B0a();

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(eszJ2B0a().name());
    }
}
