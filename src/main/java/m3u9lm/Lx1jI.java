package m3u9lm;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.H8UuVVi;
import androidx.work.LksRT6;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import weea2.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Lx1jI {
    public static final String zDWsfFRp = H8UuVVi.rjljd6i("SystemJobInfoConverter");
    public final androidx.work.AAnYcst aXYSYCVY;
    public final boolean eLbhX59K;
    public final ComponentName eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LksRT6.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[LksRT6.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[LksRT6.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[LksRT6.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[LksRT6.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[LksRT6.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public Lx1jI(Context context, androidx.work.AAnYcst aAnYcst, boolean z10) {
        this.aXYSYCVY = aAnYcst;
        this.eszJ2B0a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.eLbhX59K = z10;
    }

    public static JobInfo.TriggerContentUri aXYSYCVY(androidx.work.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        return new JobInfo.TriggerContentUri(rfq3aa8.eszJ2B0a(), rfq3aa8.aXYSYCVY() ? 1 : 0);
    }

    public static int eLbhX59K(LksRT6 lksRT6) {
        int i10 = MY3jR.eszJ2B0a[lksRT6.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5 && Build.VERSION.SDK_INT >= 26) {
            return 4;
        }
        H8UuVVi.ivfTYNl().eszJ2B0a(zDWsfFRp, "API version too low. Cannot convert network type value " + lksRT6);
        return 1;
    }

    public static void zDWsfFRp(JobInfo.Builder builder, LksRT6 lksRT6) {
        if (Build.VERSION.SDK_INT < 30 || lksRT6 != LksRT6.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(eLbhX59K(lksRT6));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    public JobInfo eszJ2B0a(JmXmcSi jmXmcSi, int i10) {
        String strQLLw0g;
        androidx.work.N1vNRFSd n1vNRFSd = jmXmcSi.zPJpxWz;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", jmXmcSi.eszJ2B0a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", jmXmcSi.osx7Pl0E());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", jmXmcSi.uYRSwDm());
        JobInfo.Builder extras = new JobInfo.Builder(i10, this.eszJ2B0a).setRequiresCharging(n1vNRFSd.rjljd6i()).setRequiresDeviceIdle(n1vNRFSd.zPJpxWz()).setExtras(persistableBundle);
        NetworkRequest networkRequestZDWsfFRp = n1vNRFSd.zDWsfFRp();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 28 || networkRequestZDWsfFRp == null) {
            zDWsfFRp(extras, n1vNRFSd.osx7Pl0E());
        } else {
            Bv3FS.eszJ2B0a(extras, networkRequestZDWsfFRp);
        }
        if (!n1vNRFSd.zPJpxWz()) {
            extras.setBackoffCriteria(jmXmcSi.uTIfLNK0, jmXmcSi.q1ORKN == androidx.work.MY3jR.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(jmXmcSi.eLbhX59K() - this.aXYSYCVY.currentTimeMillis(), 0L);
        if (i11 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!jmXmcSi.rJCQt16 && this.eLbhX59K) {
            extras.setImportantWhileForeground(true);
        }
        if (n1vNRFSd.dUI84()) {
            Iterator it2 = n1vNRFSd.eLbhX59K().iterator();
            while (it2.hasNext()) {
                extras.addTriggerContentUri(aXYSYCVY((androidx.work.N1vNRFSd.RFQ3AA8) it2.next()));
            }
            extras.setTriggerContentUpdateDelay(n1vNRFSd.aXYSYCVY());
            extras.setTriggerContentMaxDelay(n1vNRFSd.eszJ2B0a());
        }
        extras.setPersisted(false);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 26) {
            extras.setRequiresBatteryNotLow(n1vNRFSd.oZ7qYn());
            extras.setRequiresStorageNotLow(n1vNRFSd.qLLw0g());
        }
        boolean z10 = jmXmcSi.qLLw0g > 0;
        boolean z11 = jMax > 0;
        if (i12 >= 31 && jmXmcSi.rJCQt16 && !z10 && !z11) {
            extras.setExpedited(true);
        }
        if (i12 >= 35 && (strQLLw0g = jmXmcSi.qLLw0g()) != null) {
            extras.setTraceTag(strQLLw0g);
        }
        return extras.build();
    }
}
