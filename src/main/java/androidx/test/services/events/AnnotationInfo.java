package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AnnotationInfo implements Parcelable {
    public static final Parcelable.Creator<AnnotationInfo> CREATOR = new Parcelable.Creator<AnnotationInfo>() { // from class: androidx.test.services.events.AnnotationInfo.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public AnnotationInfo[] newArray(int i10) {
            return new AnnotationInfo[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public AnnotationInfo createFromParcel(Parcel parcel) {
            return new AnnotationInfo(parcel);
        }
    };
    public final String njNibPNp;
    public final List vo5p9AUA;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeTypedList(this.vo5p9AUA);
    }

    public AnnotationInfo(Parcel parcel) {
        this.njNibPNp = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.vo5p9AUA = arrayList;
        parcel.readTypedList(arrayList, AnnotationValue.CREATOR);
    }
}
