package com.google.firebase.perf.session;

import Ac.RFQ3AA8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.util.Timer;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p307k0.Bv3FS;
import p307k0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PerfSession implements Parcelable {
    public static final Parcelable.Creator<PerfSession> CREATOR = new MY3jR();
    public boolean gmzPK;
    public final String njNibPNp;
    public final Timer vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public PerfSession[] newArray(int i10) {
            return new PerfSession[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PerfSession createFromParcel(Parcel parcel) {
            return new PerfSession(parcel, (MY3jR) null);
        }
    }

    public /* synthetic */ PerfSession(Parcel parcel, MY3jR mY3jR) {
        this(parcel);
    }

    public static Lx1jI[] aXYSYCVY(List list) {
        if (list.isEmpty()) {
            return null;
        }
        Lx1jI[] lx1jIArr = new Lx1jI[list.size()];
        Lx1jI lx1jIEszJ2B0a = ((PerfSession) list.get(0)).eszJ2B0a();
        boolean z10 = false;
        for (int i10 = 1; i10 < list.size(); i10++) {
            Lx1jI lx1jIEszJ2B0a2 = ((PerfSession) list.get(i10)).eszJ2B0a();
            if (z10 || !((PerfSession) list.get(i10)).dUI84()) {
                lx1jIArr[i10] = lx1jIEszJ2B0a2;
            } else {
                lx1jIArr[0] = lx1jIEszJ2B0a2;
                lx1jIArr[i10] = lx1jIEszJ2B0a;
                z10 = true;
            }
        }
        if (!z10) {
            lx1jIArr[0] = lx1jIEszJ2B0a;
        }
        return lx1jIArr;
    }

    public static PerfSession eLbhX59K(String str) {
        PerfSession perfSession = new PerfSession(str.replace(RFQ3AA8.GTM_CONSTANTS_SEPERATER, ""), new com.google.firebase.perf.util.MY3jR());
        perfSession.rjljd6i(zPJpxWz());
        return perfSession;
    }

    public static boolean zPJpxWz() {
        p004a0.MY3jR mY3jRDUI84 = p004a0.MY3jR.dUI84();
        return mY3jRDUI84.f4bPf() && Math.random() < mY3jRDUI84.jdF33N();
    }

    public boolean dUI84() {
        return this.gmzPK;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Lx1jI eszJ2B0a() {
        Lx1jI.RFQ3AA8 rfq3aa8ETQUrp = Lx1jI.baBvqf().eTQUrp(this.njNibPNp);
        if (this.gmzPK) {
            rfq3aa8ETQUrp.mK94T(Bv3FS.GAUGES_AND_SYSTEM_EVENTS);
        }
        return (Lx1jI) rfq3aa8ETQUrp.jAM6dcNA();
    }

    public boolean ivfTYNl() {
        return this.gmzPK;
    }

    public String oZ7qYn() {
        return this.njNibPNp;
    }

    public boolean osx7Pl0E() {
        return TimeUnit.MICROSECONDS.toMinutes(this.vo5p9AUA.eLbhX59K()) > p004a0.MY3jR.dUI84().eTQUrp();
    }

    public void rjljd6i(boolean z10) {
        this.gmzPK = z10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.njNibPNp);
        parcel.writeByte(this.gmzPK ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.vo5p9AUA, 0);
    }

    public Timer zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public PerfSession(String str, com.google.firebase.perf.util.MY3jR mY3jR) {
        this.gmzPK = false;
        this.njNibPNp = str;
        this.vo5p9AUA = mY3jR.eszJ2B0a();
    }

    public PerfSession(Parcel parcel) {
        this.gmzPK = false;
        this.njNibPNp = parcel.readString();
        this.gmzPK = parcel.readByte() != 0;
        this.vo5p9AUA = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
    }
}
