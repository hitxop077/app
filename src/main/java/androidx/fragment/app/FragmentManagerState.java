package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new MY3jR();
    public ArrayList fdmP9GD;
    public BackStackRecordState[] gmzPK;
    public ArrayList njNibPNp;
    public ArrayList pz7TsV;
    public ArrayList vo5p9AUA;
    public ArrayList vskcqLTQ;
    public String xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i10) {
            return new FragmentManagerState[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }
    }

    public FragmentManagerState() {
        this.xINpNt2d = null;
        this.fdmP9GD = new ArrayList();
        this.vskcqLTQ = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.njNibPNp);
        parcel.writeStringList(this.vo5p9AUA);
        parcel.writeTypedArray(this.gmzPK, i10);
        parcel.writeInt(this.zYD7SXW6);
        parcel.writeString(this.xINpNt2d);
        parcel.writeStringList(this.fdmP9GD);
        parcel.writeTypedList(this.vskcqLTQ);
        parcel.writeTypedList(this.pz7TsV);
    }

    public FragmentManagerState(Parcel parcel) {
        this.xINpNt2d = null;
        this.fdmP9GD = new ArrayList();
        this.vskcqLTQ = new ArrayList();
        this.njNibPNp = parcel.createStringArrayList();
        this.vo5p9AUA = parcel.createStringArrayList();
        this.gmzPK = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.zYD7SXW6 = parcel.readInt();
        this.xINpNt2d = parcel.readString();
        this.fdmP9GD = parcel.createStringArrayList();
        this.vskcqLTQ = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.pz7TsV = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}
