package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new MY3jR();
    public final int fdmP9GD;
    public final DateValidator gmzPK;
    public final Month njNibPNp;
    public final Month vo5p9AUA;
    public final int vskcqLTQ;
    public final int xINpNt2d;
    public Month zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public long aXYSYCVY;
        public Long eLbhX59K;
        public long eszJ2B0a;
        public DateValidator ivfTYNl;
        public int zDWsfFRp;
        public static final long osx7Pl0E = AXWzg4r.eszJ2B0a(Month.osx7Pl0E(1900, 0).fdmP9GD);
        public static final long dUI84 = AXWzg4r.eszJ2B0a(Month.osx7Pl0E(2100, 11).fdmP9GD);

        public AAnYcst(CalendarConstraints calendarConstraints) {
            this.eszJ2B0a = osx7Pl0E;
            this.aXYSYCVY = dUI84;
            this.ivfTYNl = DateValidatorPointForward.eszJ2B0a(Long.MIN_VALUE);
            this.eszJ2B0a = calendarConstraints.njNibPNp.fdmP9GD;
            this.aXYSYCVY = calendarConstraints.vo5p9AUA.fdmP9GD;
            this.eLbhX59K = Long.valueOf(calendarConstraints.zYD7SXW6.fdmP9GD);
            this.zDWsfFRp = calendarConstraints.xINpNt2d;
            this.ivfTYNl = calendarConstraints.gmzPK;
        }

        public AAnYcst aXYSYCVY(long j10) {
            this.eLbhX59K = Long.valueOf(j10);
            return this;
        }

        public CalendarConstraints eszJ2B0a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.ivfTYNl);
            Month monthDUI84 = Month.dUI84(this.eszJ2B0a);
            Month monthDUI85 = Month.dUI84(this.aXYSYCVY);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.eLbhX59K;
            return new CalendarConstraints(monthDUI84, monthDUI85, dateValidator, l10 == null ? null : Month.dUI84(l10.longValue()), this.zDWsfFRp, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface DateValidator extends Parcelable {
        boolean qCP0O(long j10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i10) {
            return new CalendarConstraints[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt(), null);
        }
    }

    public /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i10, MY3jR mY3jR) {
        this(month, month2, dateValidator, month3, i10);
    }

    public DateValidator dUI84() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.njNibPNp.equals(calendarConstraints.njNibPNp) && this.vo5p9AUA.equals(calendarConstraints.vo5p9AUA) && wodoxfe.LNd998w.eszJ2B0a(this.zYD7SXW6, calendarConstraints.zYD7SXW6) && this.xINpNt2d == calendarConstraints.xINpNt2d && this.gmzPK.equals(calendarConstraints.gmzPK);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.njNibPNp, this.vo5p9AUA, this.zYD7SXW6, Integer.valueOf(this.xINpNt2d), this.gmzPK});
    }

    public Month oZ7qYn() {
        return this.vo5p9AUA;
    }

    public Month osx7Pl0E(Month month) {
        if (month.compareTo(this.njNibPNp) < 0) {
            return this.njNibPNp;
        }
        return month.compareTo(this.vo5p9AUA) > 0 ? this.vo5p9AUA : month;
    }

    public Month q1ORKN() {
        return this.njNibPNp;
    }

    public Month qLLw0g() {
        return this.zYD7SXW6;
    }

    public int rjljd6i() {
        return this.xINpNt2d;
    }

    public int uTIfLNK0() {
        return this.fdmP9GD;
    }

    public boolean uYRSwDm(long j10) {
        if (this.njNibPNp.zPJpxWz(1) > j10) {
            return false;
        }
        Month month = this.vo5p9AUA;
        return j10 <= month.zPJpxWz(month.xINpNt2d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.njNibPNp, 0);
        parcel.writeParcelable(this.vo5p9AUA, 0);
        parcel.writeParcelable(this.zYD7SXW6, 0);
        parcel.writeParcelable(this.gmzPK, 0);
        parcel.writeInt(this.xINpNt2d);
    }

    public int zPJpxWz() {
        return this.vskcqLTQ;
    }

    public CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i10) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.njNibPNp = month;
        this.vo5p9AUA = month2;
        this.zYD7SXW6 = month3;
        this.xINpNt2d = i10;
        this.gmzPK = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > AXWzg4r.uTIfLNK0().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.vskcqLTQ = month.yxejkub(month2) + 1;
        this.fdmP9GD = (month2.gmzPK - month.gmzPK) + 1;
    }
}
