package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new MY3jR();
    public int fdmP9GD;
    public final int gmzPK;
    public final AAnYcst njNibPNp;
    public final AAnYcst vo5p9AUA;
    public int vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i10) {
            return new TimeModel[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }
    }

    public TimeModel(int i10, int i11, int i12, int i13) {
        this.zYD7SXW6 = i10;
        this.xINpNt2d = i11;
        this.fdmP9GD = i12;
        this.gmzPK = i13;
        this.vskcqLTQ = eLbhX59K(i10);
        this.njNibPNp = new AAnYcst(59);
        this.vo5p9AUA = new AAnYcst(i13 == 1 ? 23 : 12);
    }

    public static String aXYSYCVY(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static int eLbhX59K(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    public static String eszJ2B0a(Resources resources, CharSequence charSequence) {
        return aXYSYCVY(resources, charSequence, "%02d");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.zYD7SXW6 == timeModel.zYD7SXW6 && this.xINpNt2d == timeModel.xINpNt2d && this.gmzPK == timeModel.gmzPK && this.fdmP9GD == timeModel.fdmP9GD;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.gmzPK), Integer.valueOf(this.zYD7SXW6), Integer.valueOf(this.xINpNt2d), Integer.valueOf(this.fdmP9GD)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.zYD7SXW6);
        parcel.writeInt(this.xINpNt2d);
        parcel.writeInt(this.fdmP9GD);
        parcel.writeInt(this.gmzPK);
    }

    public TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
