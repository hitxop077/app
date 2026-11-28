package p611u0;

import com.google.gsonhtcfix.LNd998w;
import com.google.gsonhtcfix.U080F;
import com.google.gsonhtcfix.VI3TfJlk;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends U080F {
    public static final VI3TfJlk zDWsfFRp = new MY3jR();
    public final DateFormat eszJ2B0a = DateFormat.getDateTimeInstance(2, 2, Locale.US);
    public final DateFormat aXYSYCVY = DateFormat.getDateTimeInstance(2, 2);
    public final DateFormat eLbhX59K = eLbhX59K();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements VI3TfJlk {
        @Override // com.google.gsonhtcfix.VI3TfJlk
        public U080F eszJ2B0a(LNd998w lNd998w, p641v0.MY3jR mY3jR) {
            if (mY3jR.eLbhX59K() == Date.class) {
                return new RFQ3AA8();
            }
            return null;
        }
    }

    public static DateFormat eLbhX59K() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        return simpleDateFormat;
    }

    @Override // com.google.gsonhtcfix.U080F
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public synchronized void aXYSYCVY(p670w0.MY3jR mY3jR, Date date) {
        try {
            if (date == null) {
                mY3jR.rJCQt16();
            } else {
                mY3jR.f4bPf(this.eszJ2B0a.format(date));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
