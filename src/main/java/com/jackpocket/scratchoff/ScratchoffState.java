package com.jackpocket.scratchoff;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.jackpocket.scratchoff.paths.ScratchPathPoint;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ScratchoffState extends View.BaseSavedState {
    public static final Parcelable.Creator<ScratchoffState> CREATOR = new MY3jR();
    public final List gmzPK;
    public final int[] njNibPNp;
    public final boolean vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ScratchoffState[] newArray(int i10) {
            return new ScratchoffState[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ScratchoffState createFromParcel(Parcel parcel) {
            return new ScratchoffState(parcel);
        }
    }

    public ScratchoffState(Parcelable parcelable, int[] iArr, boolean z10, List list) {
        super(parcelable);
        this.njNibPNp = iArr;
        this.vo5p9AUA = z10;
        this.gmzPK = list;
    }

    public List aXYSYCVY() {
        return this.gmzPK;
    }

    public boolean eLbhX59K() {
        return this.vo5p9AUA;
    }

    public int[] eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.njNibPNp[0]);
        parcel.writeInt(this.njNibPNp[1]);
        parcel.writeInt(this.vo5p9AUA ? 1 : 0);
        parcel.writeTypedList(this.gmzPK);
    }

    public ScratchoffState(Parcel parcel) {
        super(parcel);
        this.njNibPNp = new int[]{parcel.readInt(), parcel.readInt()};
        this.vo5p9AUA = parcel.readInt() == 1;
        this.gmzPK = parcel.createTypedArrayList(ScratchPathPoint.CREATOR);
    }
}
