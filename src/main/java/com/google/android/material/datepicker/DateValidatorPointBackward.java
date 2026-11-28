package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class DateValidatorPointBackward implements CalendarConstraints.DateValidator {
    public static final Parcelable.Creator<DateValidatorPointBackward> CREATOR = new MY3jR();
    public final long njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public DateValidatorPointBackward[] newArray(int i10) {
            return new DateValidatorPointBackward[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public DateValidatorPointBackward createFromParcel(Parcel parcel) {
            return new DateValidatorPointBackward(parcel.readLong(), null);
        }
    }

    public /* synthetic */ DateValidatorPointBackward(long j10, MY3jR mY3jR) {
        this(j10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DateValidatorPointBackward) && this.njNibPNp == ((DateValidatorPointBackward) obj).njNibPNp;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.njNibPNp)});
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public boolean qCP0O(long j10) {
        return j10 <= this.njNibPNp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.njNibPNp);
    }

    public DateValidatorPointBackward(long j10) {
        this.njNibPNp = j10;
    }
}
