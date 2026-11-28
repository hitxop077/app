package p246i0;

import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import com.google.firebase.perf.util.Timer;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p094d0.MY3jR;
import p307k0.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 {
    public static final MY3jR dUI84 = MY3jR.ivfTYNl();
    public static final long oZ7qYn = TimeUnit.SECONDS.toMicros(1);
    public ScheduledFuture ivfTYNl = null;
    public long osx7Pl0E = -1;
    public final ConcurrentLinkedQueue eszJ2B0a = new ConcurrentLinkedQueue();
    public final ScheduledExecutorService aXYSYCVY = Executors.newSingleThreadScheduledExecutor();
    public final String eLbhX59K = "/proc/" + Integer.toString(Process.myPid()) + "/stat";
    public final long zDWsfFRp = ivfTYNl();

    public static /* synthetic */ void aXYSYCVY(RFQ3AA8 rfq3aa8, Timer timer) {
        N1vNRFSd n1vNRFSdQLLw0g = rfq3aa8.qLLw0g(timer);
        if (n1vNRFSdQLLw0g != null) {
            rfq3aa8.eszJ2B0a.add(n1vNRFSdQLLw0g);
        }
    }

    public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8, Timer timer) {
        N1vNRFSd n1vNRFSdQLLw0g = rfq3aa8.qLLw0g(timer);
        if (n1vNRFSdQLLw0g != null) {
            rfq3aa8.eszJ2B0a.add(n1vNRFSdQLLw0g);
        }
    }

    public static boolean osx7Pl0E(long j10) {
        return j10 <= 0;
    }

    public final synchronized void dUI84(final Timer timer) {
        try {
            this.aXYSYCVY.schedule(new Runnable() { // from class: i0.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    RFQ3AA8.aXYSYCVY(this.njNibPNp, timer);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            dUI84.zPJpxWz("Unable to collect Cpu Metric: " + e10.getMessage());
        }
    }

    public void eLbhX59K(Timer timer) {
        dUI84(timer);
    }

    public final long ivfTYNl() {
        return Os.sysconf(OsConstants._SC_CLK_TCK);
    }

    public final synchronized void oZ7qYn(long j10, final Timer timer) {
        this.osx7Pl0E = j10;
        try {
            this.ivfTYNl = this.aXYSYCVY.scheduleAtFixedRate(new Runnable() { // from class: i0.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    RFQ3AA8.eszJ2B0a(this.njNibPNp, timer);
                }
            }, 0L, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            dUI84.zPJpxWz("Unable to start collecting Cpu Metrics: " + e10.getMessage());
        }
    }

    public final N1vNRFSd qLLw0g(Timer timer) {
        if (timer == null) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.eLbhX59K));
            try {
                long jAXYSYCVY = timer.aXYSYCVY();
                String[] strArrSplit = bufferedReader.readLine().split(" ");
                N1vNRFSd n1vNRFSd = (N1vNRFSd) N1vNRFSd.htsFy().mK94T(jAXYSYCVY).eTQUrp(zDWsfFRp(Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[16]))).nyeBEo(zDWsfFRp(Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[15]))).jAM6dcNA();
                bufferedReader.close();
                return n1vNRFSd;
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            dUI84.zPJpxWz("Unable to read 'proc/[pid]/stat' file: " + e10.getMessage());
            return null;
        } catch (ArrayIndexOutOfBoundsException e11) {
            e = e11;
            dUI84.zPJpxWz("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NullPointerException e12) {
            e = e12;
            dUI84.zPJpxWz("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NumberFormatException e13) {
            e = e13;
            dUI84.zPJpxWz("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        }
    }

    public void rjljd6i(long j10, Timer timer) {
        long j11 = this.zDWsfFRp;
        if (j11 == -1 || j11 == 0 || osx7Pl0E(j10)) {
            return;
        }
        if (this.ivfTYNl == null) {
            oZ7qYn(j10, timer);
        } else if (this.osx7Pl0E != j10) {
            zPJpxWz();
            oZ7qYn(j10, timer);
        }
    }

    public final long zDWsfFRp(long j10) {
        return Math.round((j10 / this.zDWsfFRp) * oZ7qYn);
    }

    public void zPJpxWz() {
        ScheduledFuture scheduledFuture = this.ivfTYNl;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.ivfTYNl = null;
        this.osx7Pl0E = -1L;
    }
}
