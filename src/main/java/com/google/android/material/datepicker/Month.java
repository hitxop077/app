package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new MY3jR();
    public final long fdmP9GD;
    public final int gmzPK;
    public final Calendar njNibPNp;
    public final int vo5p9AUA;
    public String vskcqLTQ;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i10) {
            return new Month[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.osx7Pl0E(parcel.readInt(), parcel.readInt());
        }
    }

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarIvfTYNl = AXWzg4r.ivfTYNl(calendar);
        this.njNibPNp = calendarIvfTYNl;
        this.vo5p9AUA = calendarIvfTYNl.get(2);
        this.gmzPK = calendarIvfTYNl.get(1);
        this.zYD7SXW6 = calendarIvfTYNl.getMaximum(7);
        this.xINpNt2d = calendarIvfTYNl.getActualMaximum(5);
        this.fdmP9GD = calendarIvfTYNl.getTimeInMillis();
    }

    public static Month dUI84(long j10) {
        Calendar calendarUTIfLNK0 = AXWzg4r.uTIfLNK0();
        calendarUTIfLNK0.setTimeInMillis(j10);
        return new Month(calendarUTIfLNK0);
    }

    public static Month oZ7qYn() {
        return new Month(AXWzg4r.qLLw0g());
    }

    public static Month osx7Pl0E(int i10, int i11) {
        Calendar calendarUTIfLNK0 = AXWzg4r.uTIfLNK0();
        calendarUTIfLNK0.set(1, i10);
        calendarUTIfLNK0.set(2, i11);
        return new Month(calendarUTIfLNK0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.vo5p9AUA == month.vo5p9AUA && this.gmzPK == month.gmzPK;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.njNibPNp.compareTo(month.njNibPNp);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.vo5p9AUA), Integer.valueOf(this.gmzPK)});
    }

    public String q1ORKN() {
        if (this.vskcqLTQ == null) {
            this.vskcqLTQ = GU39Hcg.q1ORKN(this.njNibPNp.getTimeInMillis());
        }
        return this.vskcqLTQ;
    }

    public int qLLw0g(long j10) {
        Calendar calendarIvfTYNl = AXWzg4r.ivfTYNl(this.njNibPNp);
        calendarIvfTYNl.setTimeInMillis(j10);
        return calendarIvfTYNl.get(5);
    }

    public int rjljd6i(int i10) {
        int i11 = this.njNibPNp.get(7);
        if (i10 <= 0) {
            i10 = this.njNibPNp.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.zYD7SXW6 : i12;
    }

    public long uTIfLNK0() {
        return this.njNibPNp.getTimeInMillis();
    }

    public Month uYRSwDm(int i10) {
        Calendar calendarIvfTYNl = AXWzg4r.ivfTYNl(this.njNibPNp);
        calendarIvfTYNl.add(2, i10);
        return new Month(calendarIvfTYNl);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.gmzPK);
        parcel.writeInt(this.vo5p9AUA);
    }

    public int yxejkub(Month month) {
        if (this.njNibPNp instanceof GregorianCalendar) {
            return ((month.gmzPK - this.gmzPK) * 12) + (month.vo5p9AUA - this.vo5p9AUA);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    public long zPJpxWz(int i10) {
        Calendar calendarIvfTYNl = AXWzg4r.ivfTYNl(this.njNibPNp);
        calendarIvfTYNl.set(5, i10);
        return calendarIvfTYNl.getTimeInMillis();
    }
}
