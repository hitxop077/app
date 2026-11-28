package p669w;

import C.W7Cnq5;
import E.JQAVH;
import a4dh7ol.GU39Hcg;
import a4dh7ol.HicDZW;
import a4dh7ol.Lx1jI;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.paytm.network.utils.RedirectTrail;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p497q7.SFMiYa;
import p698x.XbU7b;
import p727y.U080F;
import p756z.EY5bX;
import p756z.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class VI3TfJlk {
    public static final FilenameFilter oyaOvpOs = new FilenameFilter() { // from class: w.U080F
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };
    public final ZKBAd aXYSYCVY;
    public final W7Cnq5 dUI84;
    public final IMpOqqn eLbhX59K;
    public final Context eszJ2B0a;
    public final XbU7b ivfTYNl;
    public final p669w.MY3jR oZ7qYn;
    public final I1KGSb0S osx7Pl0E;
    public final VVpVRy q1ORKN;
    public final p610u.MY3jR qLLw0g;
    public final p727y.N1vNRFSd rjljd6i;
    public final ZnYtB8l uTIfLNK0;
    public ItX6BnZf uYRSwDm;
    public final U080F zDWsfFRp;
    public final p579t.MY3jR zPJpxWz;
    public JQAVH yxejkub = null;
    public final HicDZW mTWLV = new HicDZW();
    public final HicDZW rJCQt16 = new HicDZW();
    public final HicDZW jAM6dcNA = new HicDZW();
    public final AtomicBoolean rtsRj = new AtomicBoolean(false);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class AAnYcst implements Callable {
        public final /* synthetic */ Thread gmzPK;
        public final /* synthetic */ long njNibPNp;
        public final /* synthetic */ Throwable vo5p9AUA;
        public final /* synthetic */ boolean xINpNt2d;
        public final /* synthetic */ JQAVH zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements GU39Hcg {
            public final /* synthetic */ String eszJ2B0a;

            public MY3jR(String str) {
                this.eszJ2B0a = str;
            }

            @Override // a4dh7ol.GU39Hcg
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public Task eszJ2B0a(E.LNd998w lNd998w) {
                if (lNd998w != null) {
                    return Lx1jI.oZ7qYn(VI3TfJlk.this.myMyVU(), VI3TfJlk.this.uTIfLNK0.eImdmIyv(VI3TfJlk.this.ivfTYNl.eszJ2B0a, AAnYcst.this.xINpNt2d ? this.eszJ2B0a : null));
                }
                p579t.W7Cnq5.osx7Pl0E().qLLw0g("Received null app settings, cannot send reports at crash time.");
                return Lx1jI.osx7Pl0E(null);
            }
        }

        public AAnYcst(long j10, Throwable th2, Thread thread, JQAVH jqavh, boolean z10) {
            this.njNibPNp = j10;
            this.vo5p9AUA = th2;
            this.gmzPK = thread;
            this.zYD7SXW6 = jqavh;
            this.xINpNt2d = z10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Task call() {
            long jGA0EO = VI3TfJlk.gA0EO(this.njNibPNp);
            String strETQUrp = VI3TfJlk.this.eTQUrp();
            if (strETQUrp == null) {
                p579t.W7Cnq5.osx7Pl0E().zDWsfFRp("Tried to write a fatal exception while no session was open.");
                return Lx1jI.osx7Pl0E(null);
            }
            VI3TfJlk.this.eLbhX59K.eszJ2B0a();
            VI3TfJlk.this.uTIfLNK0.oyaOvpOs(this.vo5p9AUA, this.gmzPK, strETQUrp, jGA0EO);
            VI3TfJlk.this.bsO5Vo(this.njNibPNp);
            VI3TfJlk.this.rtsRj(this.zYD7SXW6);
            VI3TfJlk.this.n84TFkA9(new GU39Hcg().eLbhX59K(), Boolean.valueOf(this.xINpNt2d));
            return !VI3TfJlk.this.aXYSYCVY.zDWsfFRp() ? Lx1jI.osx7Pl0E(null) : this.zYD7SXW6.aXYSYCVY().oyaOvpOs(VI3TfJlk.this.ivfTYNl.eszJ2B0a, new MY3jR(strETQUrp));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class LNd998w implements GU39Hcg {
        public final /* synthetic */ Task eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements GU39Hcg {
            public MY3jR() {
            }

            @Override // a4dh7ol.GU39Hcg
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public Task eszJ2B0a(E.LNd998w lNd998w) {
                if (lNd998w == null) {
                    p579t.W7Cnq5.osx7Pl0E().qLLw0g("Received null app settings at app startup. Cannot send cached reports");
                    return Lx1jI.osx7Pl0E(null);
                }
                VI3TfJlk.this.myMyVU();
                VI3TfJlk.this.uTIfLNK0.c1pvtY(VI3TfJlk.this.ivfTYNl.eszJ2B0a);
                VI3TfJlk.this.jAM6dcNA.ivfTYNl(null);
                return Lx1jI.osx7Pl0E(null);
            }
        }

        public LNd998w(Task task) {
            this.eszJ2B0a = task;
        }

        @Override // a4dh7ol.GU39Hcg
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Task eszJ2B0a(Boolean bool) {
            if (bool.booleanValue()) {
                p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Sending cached crash reports...");
                VI3TfJlk.this.aXYSYCVY.eLbhX59K(bool.booleanValue());
                return this.eszJ2B0a.oyaOvpOs(VI3TfJlk.this.ivfTYNl.eszJ2B0a, new MY3jR());
            }
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("Deleting cached crash reports...");
            VI3TfJlk.rJCQt16(VI3TfJlk.this.d3penA());
            VI3TfJlk.this.uTIfLNK0.sMxPLer();
            VI3TfJlk.this.jAM6dcNA.ivfTYNl(null);
            return Lx1jI.osx7Pl0E(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class MY3jR implements ItX6BnZf.MY3jR {
        public MY3jR() {
        }

        @Override // w.ItX6BnZf.MY3jR
        public void eszJ2B0a(JQAVH jqavh, Thread thread, Throwable th2) throws Throwable {
            VI3TfJlk.this.z3luKc(jqavh, thread, th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class N1vNRFSd implements Callable {
        public final /* synthetic */ long njNibPNp;

        public N1vNRFSd(long j10) {
            this.njNibPNp = j10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.njNibPNp);
            VI3TfJlk.this.qLLw0g.eszJ2B0a("_ae", bundle);
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class RFQ3AA8 implements GU39Hcg {
        public RFQ3AA8() {
        }

        @Override // a4dh7ol.GU39Hcg
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Task eszJ2B0a(Void r10) {
            return Lx1jI.osx7Pl0E(Boolean.TRUE);
        }
    }

    public VI3TfJlk(Context context, I1KGSb0S i1KGSb0S, ZKBAd zKBAd, W7Cnq5 w7Cnq5, IMpOqqn iMpOqqn, p669w.MY3jR mY3jR, U080F u080f, p727y.N1vNRFSd n1vNRFSd, ZnYtB8l znYtB8l, p579t.MY3jR mY3jR2, p610u.MY3jR mY3jR3, VVpVRy vVpVRy, XbU7b xbU7b) {
        this.eszJ2B0a = context;
        this.osx7Pl0E = i1KGSb0S;
        this.aXYSYCVY = zKBAd;
        this.dUI84 = w7Cnq5;
        this.eLbhX59K = iMpOqqn;
        this.oZ7qYn = mY3jR;
        this.zDWsfFRp = u080f;
        this.rjljd6i = n1vNRFSd;
        this.zPJpxWz = mY3jR2;
        this.qLLw0g = mY3jR3;
        this.q1ORKN = vVpVRy;
        this.uTIfLNK0 = znYtB8l;
        this.ivfTYNl = xbU7b;
    }

    public static byte[] fIz14cTt(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static long gA0EO(long j10) {
        return j10 / 1000;
    }

    public static boolean mK94T() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static EY5bX.RFQ3AA8 mTWLV() {
        return EY5bX.RFQ3AA8.eszJ2B0a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, HicDZW.c1pvtY());
    }

    public static long nyeBEo() {
        return gA0EO(System.currentTimeMillis());
    }

    public static void rJCQt16(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((File) it2.next()).delete();
        }
    }

    public static boolean sgXstV(String str, File file, ZKBAd.MY3jR mY3jR) {
        if (file == null || !file.exists()) {
            p579t.W7Cnq5.osx7Pl0E().qLLw0g("No minidump data found for session " + str);
        }
        if (mY3jR == null) {
            p579t.W7Cnq5.osx7Pl0E().dUI84("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && mY3jR == null;
    }

    public static EY5bX.MY3jR uYRSwDm(I1KGSb0S i1KGSb0S, p669w.MY3jR mY3jR) {
        return EY5bX.MY3jR.aXYSYCVY(i1KGSb0S.osx7Pl0E(), mY3jR.osx7Pl0E, mY3jR.dUI84, i1KGSb0S.eszJ2B0a().eLbhX59K(), EY5bX.determineFrom(mY3jR.zDWsfFRp).getId(), mY3jR.oZ7qYn);
    }

    public static List wtGiK9b(p579t.GU39Hcg gU39Hcg, String str, W7Cnq5 w7Cnq5, byte[] bArr) {
        File fileRJCQt16 = w7Cnq5.rJCQt16(str, "user-data");
        File fileRJCQt17 = w7Cnq5.rJCQt16(str, CJRConstants.KEY_KEYS);
        File fileRJCQt18 = w7Cnq5.rJCQt16(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new W7Cnq5("logs_file", "logs", bArr));
        arrayList.add(new AfGFIA("crash_meta_file", "metadata", gU39Hcg.dUI84()));
        arrayList.add(new AfGFIA("session_meta_file", "session", gU39Hcg.osx7Pl0E()));
        arrayList.add(new AfGFIA("app_meta_file", com.paytmbank.walletnew.passbook.utility.CJRConstants.APP, gU39Hcg.zDWsfFRp()));
        arrayList.add(new AfGFIA("device_meta_file", SFMiYa.COUNTLY_KEY_DEVICE, gU39Hcg.eszJ2B0a()));
        arrayList.add(new AfGFIA("os_meta_file", "os", gU39Hcg.ivfTYNl()));
        arrayList.add(ydGaB1bU(gU39Hcg));
        arrayList.add(new AfGFIA("user_meta_file", PaytmDbTables$ContactLogColumns.USER, fileRJCQt16));
        arrayList.add(new AfGFIA("keys_file", CJRConstants.KEY_KEYS, fileRJCQt17));
        arrayList.add(new AfGFIA("rollouts_file", "rollouts", fileRJCQt18));
        return arrayList;
    }

    public static UvR31Td ydGaB1bU(p579t.GU39Hcg gU39Hcg) {
        File fileELbhX59K = gU39Hcg.eLbhX59K();
        return (fileELbhX59K == null || !fileELbhX59K.exists()) ? new W7Cnq5("minidump_file", "minidump", new byte[]{0}) : new AfGFIA("minidump_file", "minidump", fileELbhX59K);
    }

    public static EY5bX.AAnYcst yxejkub(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return EY5bX.AAnYcst.eLbhX59K(HicDZW.qLLw0g(), Build.MODEL, Runtime.getRuntime().availableProcessors(), HicDZW.aXYSYCVY(context), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), HicDZW.sMxPLer(), HicDZW.q1ORKN(), Build.MANUFACTURER, Build.PRODUCT);
    }

    public void aNB31q(final String str) {
        this.ivfTYNl.eszJ2B0a.zDWsfFRp(new Runnable() { // from class: w.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.n84TFkA9(str, Boolean.FALSE);
            }
        });
    }

    public final void bsO5Vo(long j10) {
        try {
            if (this.dUI84.dUI84(".ae" + j10).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e10) {
            p579t.W7Cnq5.osx7Pl0E().q1ORKN("Could not create app exception marker file.", e10);
        }
    }

    public final void bzHsCEa(String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("ANR feature enabled, but device is API " + i10);
            return;
        }
        List historicalProcessExitReasons = ((ActivityManager) this.eszJ2B0a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.uTIfLNK0.bsO5Vo(str, historicalProcessExitReasons, new p727y.N1vNRFSd(this.dUI84, str), U080F.qLLw0g(str, this.dUI84, this.ivfTYNl));
        } else {
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    public final void c1pvtY(String str) {
        p579t.W7Cnq5.osx7Pl0E().rjljd6i("Finalizing native report for session " + str);
        p579t.GU39Hcg gU39HcgEszJ2B0a = this.zPJpxWz.eszJ2B0a(str);
        File fileELbhX59K = gU39HcgEszJ2B0a.eLbhX59K();
        ZKBAd.MY3jR mY3jRAXYSYCVY = gU39HcgEszJ2B0a.aXYSYCVY();
        if (sgXstV(str, fileELbhX59K, mY3jRAXYSYCVY)) {
            p579t.W7Cnq5.osx7Pl0E().qLLw0g("No native core present");
            return;
        }
        long jLastModified = fileELbhX59K.lastModified();
        p727y.N1vNRFSd n1vNRFSd = new p727y.N1vNRFSd(this.dUI84, str);
        File fileQLLw0g = this.dUI84.qLLw0g(str);
        if (!fileQLLw0g.isDirectory()) {
            p579t.W7Cnq5.osx7Pl0E().qLLw0g("Couldn't create directory to store native session files, aborting.");
            return;
        }
        bsO5Vo(jLastModified);
        List listWtGiK9b = wtGiK9b(gU39HcgEszJ2B0a, str, this.dUI84, n1vNRFSd.aXYSYCVY());
        O0DWnU.aXYSYCVY(fileQLLw0g, listWtGiK9b);
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("CrashlyticsController#finalizePreviousNativeSession");
        this.uTIfLNK0.qLLw0g(str, listWtGiK9b, mY3jRAXYSYCVY);
        n1vNRFSd.eszJ2B0a();
    }

    public boolean ceTXybVl() {
        ItX6BnZf itX6BnZf = this.uYRSwDm;
        return itX6BnZf != null && itX6BnZf.eszJ2B0a();
    }

    public List d3penA() {
        return this.dUI84.oZ7qYn(oyaOvpOs);
    }

    public boolean eImdmIyv(JQAVH jqavh) {
        XbU7b.eLbhX59K();
        if (ceTXybVl()) {
            p579t.W7Cnq5.osx7Pl0E().qLLw0g("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        p579t.W7Cnq5.osx7Pl0E().rjljd6i("Finalizing previously open sessions.");
        try {
            oyaOvpOs(true, jqavh, true);
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("Closed all previously open sessions.");
            return true;
        } catch (Exception e10) {
            p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Unable to finalize previously open sessions.", e10);
            return false;
        }
    }

    public final String eTQUrp() {
        SortedSet sortedSetMTWLV = this.uTIfLNK0.mTWLV();
        if (sortedSetMTWLV.isEmpty()) {
            return null;
        }
        return (String) sortedSetMTWLV.first();
    }

    public synchronized void egsKh(JQAVH jqavh, Thread thread, Throwable th2, boolean z10) throws Throwable {
        try {
            try {
                p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Handling uncaught exception \"" + th2 + "\" from thread " + thread.getName());
                Task taskIvfTYNl = this.ivfTYNl.eszJ2B0a.ivfTYNl(new AAnYcst(System.currentTimeMillis(), th2, thread, jqavh, z10));
                if (!z10) {
                    try {
                        try {
                            Db8eU7XV.aXYSYCVY(taskIvfTYNl);
                        } catch (Exception e10) {
                            p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Error handling uncaught exception", e10);
                        }
                    } catch (TimeoutException unused) {
                        p579t.W7Cnq5.osx7Pl0E().zDWsfFRp("Cannot send reports. Timed out while fetching settings.");
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
    }

    public final Task f4bPf(long j10) {
        if (mK94T()) {
            p579t.W7Cnq5.osx7Pl0E().qLLw0g("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return Lx1jI.osx7Pl0E(null);
        }
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Logging app exception event to Firebase Analytics");
        return Lx1jI.eLbhX59K(new ScheduledThreadPoolExecutor(1), new N1vNRFSd(j10));
    }

    public String fk0tr() {
        InputStream inputStreamJdF33N = jdF33N("META-INF/version-control-info.textproto");
        if (inputStreamJdF33N == null) {
            return null;
        }
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Read version control info");
        return Base64.encodeToString(fIz14cTt(inputStreamJdF33N), 0);
    }

    public final Task gOqrBax() {
        if (this.aXYSYCVY.zDWsfFRp()) {
            p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Automatic data collection is enabled. Allowing upload.");
            this.mTWLV.ivfTYNl(Boolean.FALSE);
            return Lx1jI.osx7Pl0E(Boolean.TRUE);
        }
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Automatic data collection is disabled.");
        p579t.W7Cnq5.osx7Pl0E().rjljd6i("Notifying that unsent reports are available.");
        this.mTWLV.ivfTYNl(Boolean.TRUE);
        Task taskRtsRj = this.aXYSYCVY.oZ7qYn().rtsRj(new RFQ3AA8());
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Waiting for send/deleteUnsentReports to be called.");
        return p698x.AAnYcst.aXYSYCVY(taskRtsRj, this.rJCQt16.eszJ2B0a());
    }

    public void hOK23P5(String str) {
        this.zDWsfFRp.rJCQt16(str);
    }

    public boolean jAM6dcNA() {
        XbU7b.eLbhX59K();
        if (!this.eLbhX59K.eLbhX59K()) {
            String strETQUrp = eTQUrp();
            return strETQUrp != null && this.zPJpxWz.zDWsfFRp(strETQUrp);
        }
        p579t.W7Cnq5.osx7Pl0E().rjljd6i("Found previous crash marker.");
        this.eLbhX59K.zDWsfFRp();
        return true;
    }

    public void jNLC3lHE(Thread thread, Throwable th2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (ceTXybVl()) {
            return;
        }
        long jGA0EO = gA0EO(jCurrentTimeMillis);
        String strETQUrp = eTQUrp();
        if (strETQUrp == null) {
            p579t.W7Cnq5.osx7Pl0E().qLLw0g("Tried to write a non-fatal exception while no session was open.");
        } else {
            this.uTIfLNK0.n84TFkA9(th2, thread, strETQUrp, jGA0EO);
        }
    }

    public final InputStream jdF33N(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            p579t.W7Cnq5.osx7Pl0E().qLLw0g("Couldn't get Class Loader");
            return null;
        }
        InputStream resourceAsStream = classLoader.getResourceAsStream(str);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        p579t.W7Cnq5.osx7Pl0E().dUI84("No version control information found");
        return null;
    }

    public void kOOHmYh(long j10, String str) {
        if (ceTXybVl()) {
            return;
        }
        this.rjljd6i.dUI84(j10, str);
    }

    public final Task myMyVU() {
        ArrayList arrayList = new ArrayList();
        for (File file : d3penA()) {
            try {
                arrayList.add(f4bPf(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                p579t.W7Cnq5.osx7Pl0E().qLLw0g("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return Lx1jI.dUI84(arrayList);
    }

    public final void n84TFkA9(String str, Boolean bool) {
        long jNyeBEo = nyeBEo();
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Opening a new session with ID " + str);
        this.zPJpxWz.eLbhX59K(str, String.format(Locale.US, "Crashlytics Android SDK/%s", RkdvoZ.uYRSwDm()), jNyeBEo, EY5bX.aXYSYCVY(uYRSwDm(this.osx7Pl0E, this.oZ7qYn), mTWLV(), yxejkub(this.eszJ2B0a)));
        if (bool.booleanValue() && str != null) {
            this.zDWsfFRp.mTWLV(str);
        }
        this.rjljd6i.ivfTYNl(str);
        this.q1ORKN.ivfTYNl(str);
        this.uTIfLNK0.rJCQt16(str, jNyeBEo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void oyaOvpOs(boolean z10, JQAVH jqavh, boolean z11) {
        String str;
        XbU7b.eLbhX59K();
        ArrayList arrayList = new ArrayList(this.uTIfLNK0.mTWLV());
        if (arrayList.size() <= z10) {
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z10 ? 1 : 0);
        if (z11 && jqavh.eszJ2B0a().aXYSYCVY.aXYSYCVY) {
            bzHsCEa(str2);
        } else {
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("ANR feature disabled.");
        }
        if (z11 && this.zPJpxWz.zDWsfFRp(str2)) {
            c1pvtY(str2);
        }
        if (z10 != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.q1ORKN.ivfTYNl(null);
            str = null;
        }
        this.uTIfLNK0.q1ORKN(nyeBEo(), str);
    }

    public void rrOpSI(String str, String str2) {
        try {
            this.zDWsfFRp.yxejkub(str, str2);
        } catch (IllegalArgumentException e10) {
            Context context = this.eszJ2B0a;
            if (context != null && HicDZW.n84TFkA9(context)) {
                throw e10;
            }
            p579t.W7Cnq5.osx7Pl0E().zDWsfFRp("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    public void rtsRj(JQAVH jqavh) {
        oyaOvpOs(false, jqavh, false);
    }

    public void sMxPLer(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, JQAVH jqavh) {
        this.yxejkub = jqavh;
        aNB31q(str);
        ItX6BnZf itX6BnZf = new ItX6BnZf(new MY3jR(), jqavh, uncaughtExceptionHandler, this.zPJpxWz);
        this.uYRSwDm = itX6BnZf;
        Thread.setDefaultUncaughtExceptionHandler(itX6BnZf);
    }

    public void sVizei() {
        try {
            String strFk0tr = fk0tr();
            if (strFk0tr != null) {
                rrOpSI("com.crashlytics.version-control-info", strFk0tr);
                p579t.W7Cnq5.osx7Pl0E().dUI84("Saved version control info");
            }
        } catch (IOException e10) {
            p579t.W7Cnq5.osx7Pl0E().q1ORKN("Unable to save version control info", e10);
        }
    }

    public void yiLiUsMh(Task task) {
        if (this.uTIfLNK0.yxejkub()) {
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("Crash reports are available to be sent.");
            gOqrBax().oyaOvpOs(this.ivfTYNl.eszJ2B0a, new LNd998w(task));
        } else {
            p579t.W7Cnq5.osx7Pl0E().rjljd6i("No crash reports are available to be sent.");
            this.mTWLV.ivfTYNl(Boolean.FALSE);
        }
    }

    public void z3luKc(JQAVH jqavh, Thread thread, Throwable th2) throws Throwable {
        egsKh(jqavh, thread, th2, false);
    }

    public void m7KrVcu(String str, String str2) {
        try {
            this.zDWsfFRp.uYRSwDm(str, str2);
        } catch (IllegalArgumentException e10) {
            Context context = this.eszJ2B0a;
            if (context != null && HicDZW.n84TFkA9(context)) {
                throw e10;
            }
            p579t.W7Cnq5.osx7Pl0E().zDWsfFRp(LwAUqfUpxBRxY.imAFiChxJD);
        }
    }
}
