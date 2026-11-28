package p263ii;

import Ph.LNd998w;
import android.content.Context;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.Q5YIo;
import net.one97.paytm.passbook.utility.RNKsLmd;
import p477pi.HicDZW;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public static /* synthetic */ void aXYSYCVY(RFQ3AA8 rfq3aa8, Context context, ROakya rOakya, int i10, long j10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            j10 = BgOcqi.eszJ2B0a.eszJ2B0a();
        }
        rfq3aa8.eszJ2B0a(context, rOakya, i10, j10);
    }

    public final void eLbhX59K(Context context, int i10, int i11, int i12) {
        LNd998w.zPJpxWz(context, "uth_passbook", "pb_sync_drop", CollectionsKt.arrayListOf(String.valueOf(i10), String.valueOf(i11), String.valueOf(i12)), null, "/uth_passbook_sync_cache");
        RNKsLmd.eszJ2B0a.rxiMtKDl(new Q5YIo.MY3jR("UTH_Sync_Dur", "Dur_Drop", String.valueOf(i10), String.valueOf(i11), null, String.valueOf(i12), null, 80, null));
    }

    public final void eszJ2B0a(Context context, ROakya rOakya, int i10, long j10) {
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        if (gTMLoader.kD6QDVn() && i10 > 0 && rOakya != null) {
            long jOsx7Pl0E = osx7Pl0E(rOakya.d3penA());
            if (jOsx7Pl0E < 1262304000000L || jOsx7Pl0E >= 4102444800000L || j10 < 1262304000000L) {
                return;
            }
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            long jQ1ORKN = hicDZW.q1ORKN();
            if (jQ1ORKN > j10) {
                return;
            }
            long millis = TimeUnit.SECONDS.toMillis(gTMLoader.yeAakhkZ());
            if (jQ1ORKN <= 0 || j10 - jQ1ORKN >= millis) {
                int iIvfTYNl = ivfTYNl(jOsx7Pl0E, j10);
                zDWsfFRp(context, iIvfTYNl, jOsx7Pl0E, j10, i10);
                int iQLLw0g = hicDZW.qLLw0g();
                hicDZW.egsKh(j10);
                if (iQLLw0g >= 0 && iIvfTYNl < iQLLw0g) {
                    eLbhX59K(context, iQLLw0g, iIvfTYNl, iQLLw0g - iIvfTYNl);
                }
                hicDZW.z3luKc(iIvfTYNl);
            }
        }
    }

    public final int ivfTYNl(long j10, long j11) {
        if (j11 <= j10) {
            return 0;
        }
        TimeZone timeZone = TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT);
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j10);
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTimeInMillis(j11);
        int i10 = ((calendar2.get(1) - calendar.get(1)) * 12) + (calendar2.get(2) - calendar.get(2));
        if (calendar2.get(5) < calendar.get(5)) {
            i10--;
        }
        if (i10 < 0) {
            return 0;
        }
        return i10;
    }

    public final long osx7Pl0E(long j10) {
        return (1 > j10 || j10 >= 100000000000L) ? j10 : TimeUnit.SECONDS.toMillis(j10);
    }

    public final void zDWsfFRp(Context context, int i10, long j10, long j11, int i11) {
        LNd998w.zPJpxWz(context, "uth_passbook", "pb_sync_month", CollectionsKt.arrayListOf(String.valueOf(i10), String.valueOf(j10), String.valueOf(j11), String.valueOf(i11)), null, "/uth_passbook_sync_cache");
        RNKsLmd.eszJ2B0a.rxiMtKDl(new Q5YIo.MY3jR("UTH_Sync_Dur", "Dur_Logged", String.valueOf(i10), String.valueOf(j10), null, String.valueOf(j11), String.valueOf(i11), 16, null));
    }
}
