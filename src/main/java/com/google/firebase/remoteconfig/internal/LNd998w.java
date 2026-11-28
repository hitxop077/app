package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import java.util.Date;
import p369m0.SFMiYa;
import p369m0.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public static final Date ivfTYNl = new Date(-1);
    public static final Date osx7Pl0E = new Date(-1);
    public final SharedPreferences eszJ2B0a;
    public final Object aXYSYCVY = new Object();
    public final Object eLbhX59K = new Object();
    public final Object zDWsfFRp = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public Date aXYSYCVY;
        public int eszJ2B0a;

        public AAnYcst(int i10, Date date) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = date;
        }

        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public Date eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public Date aXYSYCVY;
        public int eszJ2B0a;

        public MY3jR(int i10, Date date) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = date;
        }

        public int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public Date eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public LNd998w(SharedPreferences sharedPreferences) {
        this.eszJ2B0a = sharedPreferences;
    }

    public long aXYSYCVY() {
        return this.eszJ2B0a.getLong("fetch_timeout_in_seconds", 60L);
    }

    public long dUI84() {
        return this.eszJ2B0a.getLong("minimum_fetch_interval_in_seconds", RFQ3AA8.zPJpxWz);
    }

    public SFMiYa eLbhX59K() {
        XbU7b xbU7bEszJ2B0a;
        synchronized (this.aXYSYCVY) {
            long j10 = this.eszJ2B0a.getLong("last_fetch_time_in_millis", -1L);
            int i10 = this.eszJ2B0a.getInt("last_fetch_status", 0);
            xbU7bEszJ2B0a = XbU7b.aXYSYCVY().eLbhX59K(i10).zDWsfFRp(j10).aXYSYCVY(new VI3TfJlk.AAnYcst().zDWsfFRp(this.eszJ2B0a.getLong("fetch_timeout_in_seconds", 60L)).ivfTYNl(this.eszJ2B0a.getLong("minimum_fetch_interval_in_seconds", RFQ3AA8.zPJpxWz)).eLbhX59K()).eszJ2B0a();
        }
        return xbU7bEszJ2B0a;
    }

    public MY3jR eszJ2B0a() {
        MY3jR mY3jR;
        synchronized (this.eLbhX59K) {
            mY3jR = new MY3jR(this.eszJ2B0a.getInt("num_failed_fetches", 0), new Date(this.eszJ2B0a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return mY3jR;
    }

    public Date ivfTYNl() {
        return new Date(this.eszJ2B0a.getLong("last_fetch_time_in_millis", -1L));
    }

    public void jAM6dcNA() {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a.edit().putInt("last_fetch_status", 2).apply();
        }
    }

    public void mTWLV() {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    public AAnYcst oZ7qYn() {
        AAnYcst aAnYcst;
        synchronized (this.zDWsfFRp) {
            aAnYcst = new AAnYcst(this.eszJ2B0a.getInt("num_failed_realtime_streams", 0), new Date(this.eszJ2B0a.getLong("realtime_backoff_end_time_in_millis", -1L)));
        }
        return aAnYcst;
    }

    public long osx7Pl0E() {
        return this.eszJ2B0a.getLong("last_template_version", 0L);
    }

    public void q1ORKN(VI3TfJlk vI3TfJlk) {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a.edit().putLong("fetch_timeout_in_seconds", vI3TfJlk.eszJ2B0a()).putLong("minimum_fetch_interval_in_seconds", vI3TfJlk.aXYSYCVY()).commit();
        }
    }

    public void qLLw0g(int i10, Date date) {
        synchronized (this.eLbhX59K) {
            this.eszJ2B0a.edit().putInt("num_failed_fetches", i10).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public void rJCQt16(Date date) {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    public void rjljd6i() {
        qLLw0g(0, osx7Pl0E);
    }

    public void uTIfLNK0(String str) {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    public void uYRSwDm(long j10) {
        synchronized (this.aXYSYCVY) {
            this.eszJ2B0a.edit().putLong("last_template_version", j10).apply();
        }
    }

    public void yxejkub(int i10, Date date) {
        synchronized (this.zDWsfFRp) {
            this.eszJ2B0a.edit().putInt("num_failed_realtime_streams", i10).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public String zDWsfFRp() {
        return this.eszJ2B0a.getString("last_fetch_etag", null);
    }

    public void zPJpxWz() {
        yxejkub(0, osx7Pl0E);
    }
}
