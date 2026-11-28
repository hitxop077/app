package gqjl703;

import android.text.format.DateUtils;
import com.google.android.gms.cast.MediaMetadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public uted8rvi.RFQ3AA8 eszJ2B0a;

    public static final String mTWLV(long j10) {
        if (j10 >= 0) {
            return DateUtils.formatElapsedTime(j10 / 1000);
        }
        String strValueOf = String.valueOf(DateUtils.formatElapsedTime((-j10) / 1000));
        return strValueOf.length() != 0 ? Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER.concat(strValueOf) : new String(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
    }

    public static RFQ3AA8 osx7Pl0E() {
        return new RFQ3AA8();
    }

    public final int aXYSYCVY() {
        return Math.max((int) (1 - ivfTYNl()), 1);
    }

    public final Long dUI84() {
        return null;
    }

    public final int eLbhX59K() {
        return aXYSYCVY();
    }

    public final int eszJ2B0a() {
        return 0;
    }

    public final long ivfTYNl() {
        return 0L;
    }

    public final Long oZ7qYn() {
        return null;
    }

    public final String q1ORKN(long j10) {
        return null;
    }

    public final Long qLLw0g() {
        return null;
    }

    public final Long rjljd6i() {
        return null;
    }

    public final boolean uTIfLNK0() {
        return uYRSwDm(((long) eszJ2B0a()) + ivfTYNl());
    }

    public final boolean uYRSwDm(long j10) {
        return false;
    }

    public final MediaMetadata yxejkub() {
        return null;
    }

    public final int zDWsfFRp() {
        return 0;
    }

    public final Long zPJpxWz() {
        return null;
    }
}
