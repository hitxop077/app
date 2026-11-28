package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AnnotationValue implements Parcelable {
    public static final Parcelable.Creator<AnnotationValue> CREATOR = new Parcelable.Creator<AnnotationValue>() { // from class: androidx.test.services.events.AnnotationValue.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public AnnotationValue[] newArray(int i10) {
            return new AnnotationValue[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public AnnotationValue createFromParcel(Parcel parcel) {
            return new AnnotationValue(parcel);
        }
    };
    public final String gmzPK;
    public final String njNibPNp;
    public final List vo5p9AUA;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeStringList(this.vo5p9AUA);
        parcel.writeString(this.gmzPK);
    }

    public AnnotationValue(Parcel parcel) {
        this.njNibPNp = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.vo5p9AUA = arrayList;
        parcel.readStringList(arrayList);
        this.gmzPK = parcel.readString();
    }
}
