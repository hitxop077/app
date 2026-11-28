package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {
    public final LNd998w njNibPNp;
    public final List vo5p9AUA;
    public static final LNd998w gmzPK = new MY3jR();
    public static final LNd998w zYD7SXW6 = new AAnYcst();
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements LNd998w {
        @Override // com.google.android.material.datepicker.CompositeDateValidator.LNd998w
        public boolean eszJ2B0a(List list, long j10) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) it2.next();
                if (dateValidator != null && !dateValidator.qCP0O(j10)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.LNd998w
        public int getId() {
            return 2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        boolean eszJ2B0a(List list, long j10);

        int getId();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements LNd998w {
        @Override // com.google.android.material.datepicker.CompositeDateValidator.LNd998w
        public boolean eszJ2B0a(List list, long j10) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) it2.next();
                if (dateValidator != null && dateValidator.qCP0O(j10)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.LNd998w
        public int getId() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator[] newArray(int i10) {
            return new CompositeDateValidator[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator createFromParcel(Parcel parcel) {
            ArrayList arrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
            int i10 = parcel.readInt();
            LNd998w lNd998w = (i10 != 2 && i10 == 1) ? CompositeDateValidator.gmzPK : CompositeDateValidator.zYD7SXW6;
            return new CompositeDateValidator((List) wodoxfe.HicDZW.dUI84(arrayList), lNd998w, null);
        }
    }

    public /* synthetic */ CompositeDateValidator(List list, LNd998w lNd998w, MY3jR mY3jR) {
        this(list, lNd998w);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.vo5p9AUA.equals(compositeDateValidator.vo5p9AUA) && this.njNibPNp.getId() == compositeDateValidator.njNibPNp.getId();
    }

    public int hashCode() {
        return this.vo5p9AUA.hashCode();
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public boolean qCP0O(long j10) {
        return this.njNibPNp.eszJ2B0a(this.vo5p9AUA, j10);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.vo5p9AUA);
        parcel.writeInt(this.njNibPNp.getId());
    }

    public CompositeDateValidator(List list, LNd998w lNd998w) {
        this.vo5p9AUA = list;
        this.njNibPNp = lNd998w;
    }
}
