package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.test.internal.util.Checks;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TimeStamp implements Parcelable {
    public static final Parcelable.Creator<TimeStamp> CREATOR = new Parcelable.Creator<TimeStamp>() { // from class: androidx.test.services.events.TimeStamp.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public TimeStamp[] newArray(int i10) {
            return new TimeStamp[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public TimeStamp createFromParcel(Parcel parcel) {
            return new TimeStamp(parcel);
        }
    };
    public final Long njNibPNp;
    public final Integer vo5p9AUA;

    public TimeStamp(Parcel parcel) {
        Checks.aXYSYCVY(parcel, "source cannot be null");
        this.njNibPNp = (Long) Checks.aXYSYCVY(Long.valueOf(parcel.readLong()), "seconds cannot be null");
        this.vo5p9AUA = (Integer) Checks.aXYSYCVY(Integer.valueOf(parcel.readInt()), "nanos cannot be null");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.njNibPNp.longValue());
        parcel.writeInt(this.vo5p9AUA.intValue());
    }
}
