package p065c1;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends Gyx10a {
    public static final Pattern uTIfLNK0 = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");
    public static final long[] uYRSwDm = {604800000, BonusExtensionDefaults.MILLIS_PER_DAY, BonusExtensionDefaults.MILLIS_PER_HOUR, 60000, 1000};
    public static final Pattern yxejkub = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");
    public final String aXYSYCVY;
    public final String dUI84;
    public final long eLbhX59K;
    public final long ivfTYNl;
    public final String oZ7qYn;
    public final boolean osx7Pl0E;
    public final double q1ORKN;
    public final double qLLw0g;
    public final String[] rjljd6i;
    public final boolean zDWsfFRp;
    public final String zPJpxWz;

    public W7Cnq5(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7, double d10, double d11) {
        super(NUIvmoc.CALENDAR);
        this.aXYSYCVY = str;
        try {
            long jYxejkub = yxejkub(str2);
            this.eLbhX59K = jYxejkub;
            if (str3 == null) {
                long jRJCQt16 = rJCQt16(str4);
                this.ivfTYNl = jRJCQt16 < 0 ? -1L : jYxejkub + jRJCQt16;
            } else {
                try {
                    this.ivfTYNl = yxejkub(str3);
                } catch (ParseException e10) {
                    throw new IllegalArgumentException(e10.toString());
                }
            }
            int length = str2.length();
            boolean z10 = false;
            this.zDWsfFRp = length == 8;
            if (str3 != null && str3.length() == 8) {
                z10 = true;
            }
            this.osx7Pl0E = z10;
            this.dUI84 = str5;
            this.oZ7qYn = str6;
            this.rjljd6i = strArr;
            this.zPJpxWz = str7;
            this.qLLw0g = d10;
            this.q1ORKN = d11;
        } catch (ParseException e11) {
            throw new IllegalArgumentException(e11.toString());
        }
    }

    public static String ivfTYNl(boolean z10, long j10) {
        if (j10 < 0) {
            return null;
        }
        return (z10 ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(Long.valueOf(j10));
    }

    public static long mTWLV(String str) {
        return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
    }

    public static long rJCQt16(CharSequence charSequence) {
        if (charSequence == null) {
            return -1L;
        }
        Matcher matcher = uTIfLNK0.matcher(charSequence);
        if (!matcher.matches()) {
            return -1L;
        }
        long j10 = 0;
        int i10 = 0;
        while (true) {
            long[] jArr = uYRSwDm;
            if (i10 >= jArr.length) {
                return j10;
            }
            int i11 = i10 + 1;
            String strGroup = matcher.group(i11);
            if (strGroup != null) {
                j10 += jArr[i10] * ((long) Integer.parseInt(strGroup));
            }
            i10 = i11;
        }
    }

    public static long yxejkub(String str) throws ParseException {
        if (!yxejkub.matcher(str).matches()) {
            throw new ParseException(str, 0);
        }
        if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        }
        if (str.length() != 16 || str.charAt(15) != 'Z') {
            return mTWLV(str);
        }
        long jMTWLV = mTWLV(str.substring(0, 15));
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        long j10 = jMTWLV + ((long) gregorianCalendar.get(15));
        gregorianCalendar.setTime(new Date(j10));
        return j10 + ((long) gregorianCalendar.get(16));
    }

    public String dUI84() {
        return this.zPJpxWz;
    }

    @Override // p065c1.Gyx10a
    public String eszJ2B0a() {
        StringBuilder sb2 = new StringBuilder(100);
        Gyx10a.eLbhX59K(this.aXYSYCVY, sb2);
        Gyx10a.eLbhX59K(ivfTYNl(this.zDWsfFRp, this.eLbhX59K), sb2);
        Gyx10a.eLbhX59K(ivfTYNl(this.osx7Pl0E, this.ivfTYNl), sb2);
        Gyx10a.eLbhX59K(this.dUI84, sb2);
        Gyx10a.eLbhX59K(this.oZ7qYn, sb2);
        Gyx10a.zDWsfFRp(this.rjljd6i, sb2);
        Gyx10a.eLbhX59K(this.zPJpxWz, sb2);
        return sb2.toString();
    }

    public Date oZ7qYn() {
        if (this.ivfTYNl < 0) {
            return null;
        }
        return new Date(this.ivfTYNl);
    }

    public String[] osx7Pl0E() {
        return this.rjljd6i;
    }

    public String q1ORKN() {
        return this.aXYSYCVY;
    }

    public Date qLLw0g() {
        return new Date(this.eLbhX59K);
    }

    public String rjljd6i() {
        return this.dUI84;
    }

    public boolean uTIfLNK0() {
        return this.osx7Pl0E;
    }

    public boolean uYRSwDm() {
        return this.zDWsfFRp;
    }

    public String zPJpxWz() {
        return this.oZ7qYn;
    }
}
