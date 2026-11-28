package Y4;

import W4.HicDZW;
import Z4.AAnYcst;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.LksRT6;
import androidx.work.N1vNRFSd;
import androidx.work.QLaNltKD;
import androidx.work.XR9Xco;
import com.paytm.erroranalytics.schedulers.jobs.SyncEventJob;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.taskpilot.JQAVH;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.eventflux.EventType;
import org.json.JSONObject;
import p128e5.RFQ3AA8;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements RFQ3AA8 {
    public static long eLbhX59K;
    public final Context aXYSYCVY;
    public final AAnYcst eszJ2B0a = HicDZW.ivfTYNl();

    /* JADX INFO: renamed from: Y4.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class C0241MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[QLaNltKD.RFQ3AA8.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[QLaNltKD.RFQ3AA8.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[QLaNltKD.RFQ3AA8.BLOCKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[QLaNltKD.RFQ3AA8.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public MY3jR(Context context) {
        this.aXYSYCVY = context;
    }

    public static long qLLw0g(AAnYcst aAnYcst, Context context, long j10) {
        if (aAnYcst.aXYSYCVY().isAssignableFrom(Z4.MY3jR.class)) {
            return Z4.MY3jR.eLbhX59K(context);
        }
        return 0L;
    }

    public static void uTIfLNK0(AAnYcst aAnYcst, Context context, long j10) {
        if (aAnYcst.aXYSYCVY().isAssignableFrom(Z4.MY3jR.class)) {
            Z4.MY3jR.eszJ2B0a(context, j10);
        }
    }

    public static synchronized void zPJpxWz(AAnYcst aAnYcst, Context context) {
        try {
            try {
                long time = new Date().getTime();
                if (eLbhX59K == 0) {
                    long jQLLw0g = qLLw0g(aAnYcst, context, time);
                    if (jQLLw0g == 0) {
                        jQLLw0g = time;
                    }
                    eLbhX59K = jQLLw0g;
                    uTIfLNK0(aAnYcst, context, jQLLw0g);
                }
                long j10 = eLbhX59K;
                if (j10 != 0 && time - j10 > 480000) {
                    aAnYcst.eszJ2B0a().zDWsfFRp();
                    eLbhX59K = time;
                    uTIfLNK0(aAnYcst, context, time);
                }
            } catch (Exception e10) {
                if (e10.getMessage() != null) {
                    e10.getMessage();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p128e5.RFQ3AA8
    public p220h5.RFQ3AA8 aXYSYCVY(Context context, p312k5.AAnYcst aAnYcst, String str, Map map) {
        return this.eszJ2B0a.eLbhX59K().aXYSYCVY(context, aAnYcst, str, map);
    }

    @Override // p128e5.RFQ3AA8
    public int dUI84() {
        int iQLLw0g = getConfig().qLLw0g();
        long j10 = iQLLw0g < 30 ? 120000L : ((long) iQLLw0g) * 1000;
        JQAVH jqavhOZ7qYn = JQAVH.oZ7qYn(this.aXYSYCVY);
        if (q1ORKN(jqavhOZ7qYn, "sync_error_sdk_events_tag")) {
            return 1;
        }
        p437o7.MY3jR.C2138MY3jR c2138MY3jR = new p437o7.MY3jR.C2138MY3jR(SyncEventJob.class);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        jqavhOZ7qYn.osx7Pl0E(p376m7.MY3jR.ERROR_SDK_SYNC_EVENT_JOB, p345l7.MY3jR.KEEP, c2138MY3jR.mTWLV(j10, timeUnit).q1ORKN(androidx.work.MY3jR.LINEAR, 30000L, timeUnit).uYRSwDm(new N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eLbhX59K(true).eszJ2B0a()).eszJ2B0a("sync_error_sdk_events_tag"));
        return 1;
    }

    @Override // p128e5.RFQ3AA8
    public void eLbhX59K(p343l5.MY3jR mY3jR) {
        this.eszJ2B0a.eszJ2B0a().eLbhX59K(mY3jR);
        zPJpxWz(this.eszJ2B0a, this.aXYSYCVY);
    }

    @Override // p128e5.RFQ3AA8
    public List eszJ2B0a(int i10) {
        return this.eszJ2B0a.eszJ2B0a().eszJ2B0a(i10);
    }

    @Override // p128e5.RFQ3AA8
    public p220h5.MY3jR getConfig() {
        return this.eszJ2B0a.aXYSYCVY().isAssignableFrom(Z4.MY3jR.class) ? Z4.MY3jR.aXYSYCVY(this.aXYSYCVY) : new p220h5.MY3jR.C1392MY3jR().yxejkub();
    }

    @Override // p128e5.RFQ3AA8
    public String getNetworkType() {
        return LNd998w.z3luKc(this.aXYSYCVY);
    }

    @Override // p128e5.RFQ3AA8
    public Map ivfTYNl() {
        if (this.eszJ2B0a.aXYSYCVY().isAssignableFrom(Z4.MY3jR.class)) {
            return Z4.MY3jR.zDWsfFRp(this.aXYSYCVY, new p495q5.MY3jR());
        }
        return null;
    }

    @Override // p128e5.RFQ3AA8
    public void oZ7qYn(List list) {
        this.eszJ2B0a.eszJ2B0a().aXYSYCVY(list);
    }

    @Override // p128e5.RFQ3AA8
    public void osx7Pl0E() {
        p465p5.MY3jR.njNibPNp.aXYSYCVY(EventType.HAWKEYE_UPLOADS, W4.JQAVH.eszJ2B0a.eszJ2B0a(this.aXYSYCVY.getApplicationContext()) instanceof XR9Xco.MY3jR.RFQ3AA8 ? new p289jd.RFQ3AA8("UPLOAD_SUCCESS", null) : new p289jd.RFQ3AA8("UPLOAD_FAILED", null));
    }

    public final boolean q1ORKN(JQAVH jqavh, String str) {
        try {
            while (true) {
                boolean z10 = false;
                for (QLaNltKD qLaNltKD : (List) jqavh.qLLw0g(str).get()) {
                    if (qLaNltKD != null) {
                        int i10 = C0241MY3jR.eszJ2B0a[qLaNltKD.eLbhX59K().ordinal()];
                        if (i10 == 1 || i10 == 2 || i10 == 3) {
                            z10 = true;
                        }
                    }
                }
                return z10;
            }
        } catch (InterruptedException | NullPointerException | ExecutionException unused) {
            return false;
        }
    }

    @Override // p128e5.RFQ3AA8
    public boolean rjljd6i(p343l5.MY3jR mY3jR) {
        try {
            JSONObject jSONObject = new JSONObject(mY3jR.zDWsfFRp());
            String strOptString = jSONObject.optString("flowName");
            String strOptString2 = jSONObject.optString("verticalName");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                p222h7.AAnYcst.EnumC1393AAnYcst enumC1393AAnYcstEszJ2B0a = p222h7.AAnYcst.EnumC1393AAnYcst.Companion.eszJ2B0a(strOptString);
                if (strOptString2.equalsIgnoreCase(CJRCommonNetworkCall.VerticalId.ERROR_SDK.value) && enumC1393AAnYcstEszJ2B0a != null) {
                    enumC1393AAnYcstEszJ2B0a.toString();
                    return false;
                }
            }
        } catch (Exception unused) {
        }
        return true;
    }

    @Override // p128e5.RFQ3AA8
    public void zDWsfFRp(p220h5.MY3jR mY3jR) {
        if (this.eszJ2B0a.aXYSYCVY().isAssignableFrom(Z4.MY3jR.class)) {
            Z4.MY3jR.osx7Pl0E(this.aXYSYCVY, mY3jR);
        }
    }
}
