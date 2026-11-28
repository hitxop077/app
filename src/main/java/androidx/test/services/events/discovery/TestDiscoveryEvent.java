package androidx.test.services.events.discovery;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TestDiscoveryEvent implements Parcelable {
    public static final Parcelable.Creator<TestDiscoveryEvent> CREATOR = new TestDiscoveryEventFactory();

    /* JADX INFO: compiled from: Obfuscated */
    public enum EventType {
        STARTED,
        TEST_FOUND,
        ERROR,
        FINISHED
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
