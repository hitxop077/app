package androidx.test.services.events.run;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.services.events.FailureInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class TestRunFinishedEvent extends TestRunEvent {
    public final long gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final List zYD7SXW6 = new ArrayList();

    public TestRunFinishedEvent(Parcel parcel) {
        this.njNibPNp = parcel.readInt();
        this.vo5p9AUA = parcel.readInt();
        this.gmzPK = parcel.readLong();
        for (Parcelable parcelable : parcel.readParcelableArray(FailureInfo[].class.getClassLoader())) {
            this.zYD7SXW6.add((FailureInfo) parcelable);
        }
    }

    @Override // androidx.test.services.events.run.TestRunEvent
    public TestRunEvent.EventType eszJ2B0a() {
        return TestRunEvent.EventType.FINISHED;
    }

    @Override // androidx.test.services.events.run.TestRunEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.njNibPNp);
        parcel.writeInt(this.vo5p9AUA);
        parcel.writeLong(this.gmzPK);
        parcel.writeParcelableArray((FailureInfo[]) this.zYD7SXW6.toArray(new FailureInfo[0]), i10);
    }
}
