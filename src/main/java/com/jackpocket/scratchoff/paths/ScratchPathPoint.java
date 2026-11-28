package com.jackpocket.scratchoff.paths;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ScratchPathPoint implements Parcelable {
    public static final Parcelable.Creator<ScratchPathPoint> CREATOR = new MY3jR();
    public final float gmzPK;
    public final int njNibPNp;
    public final float vo5p9AUA;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ScratchPathPoint[] newArray(int i10) {
            return new ScratchPathPoint[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ScratchPathPoint createFromParcel(Parcel parcel) {
            return new ScratchPathPoint(parcel);
        }
    }

    public ScratchPathPoint(int i10, float f10, float f11, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = f10;
        this.gmzPK = f11;
        this.zYD7SXW6 = i11;
    }

    public static List eszJ2B0a(MotionEvent motionEvent) {
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        ArrayList arrayList = new ArrayList((historySize * pointerCount) + pointerCount);
        for (int i10 = 0; i10 < historySize; i10++) {
            for (int i11 = 0; i11 < pointerCount; i11++) {
                arrayList.add(new ScratchPathPoint(i11, motionEvent.getHistoricalX(i11, i10), motionEvent.getHistoricalY(i11, i10), 2));
            }
        }
        for (int i12 = 0; i12 < pointerCount; i12++) {
            arrayList.add(new ScratchPathPoint(i12, motionEvent.getX(i12), motionEvent.getY(i12), motionEvent.getActionMasked()));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ScratchPathPoint)) {
            return false;
        }
        ScratchPathPoint scratchPathPoint = (ScratchPathPoint) obj;
        return scratchPathPoint.vo5p9AUA == this.vo5p9AUA && scratchPathPoint.gmzPK == this.gmzPK && scratchPathPoint.zYD7SXW6 == this.zYD7SXW6;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.njNibPNp);
        parcel.writeFloat(this.vo5p9AUA);
        parcel.writeFloat(this.gmzPK);
        parcel.writeInt(this.zYD7SXW6);
    }

    public ScratchPathPoint(Parcel parcel) {
        this.njNibPNp = parcel.readInt();
        this.vo5p9AUA = parcel.readFloat();
        this.gmzPK = parcel.readFloat();
        this.zYD7SXW6 = parcel.readInt();
    }
}
