package p563se;

import Ac.HicDZW;
import android.os.AsyncTask;
import com.google.android.exoplayer2.WRf.SMGb;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CompletableFuture;
import net.one97.paytm.locale.storage.LocaleDBQuery;
import net.one97.paytm.scanner.utils.CoroutineRunnable;
import net.one97.paytm.scanner.utils.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class N1vNRFSd {
    public HashMap eszJ2B0a = new HashMap();
    public HashSet aXYSYCVY = new HashSet();
    public String eLbhX59K = null;
    public boolean zDWsfFRp = false;
    public boolean ivfTYNl = true;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            N1vNRFSd.this.zDWsfFRp(VI3TfJlk.eszJ2B0a(), VI3TfJlk.aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            N1vNRFSd.this.zDWsfFRp(VI3TfJlk.eszJ2B0a(), VI3TfJlk.aXYSYCVY());
        }
    }

    public N1vNRFSd() {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new MY3jR());
    }

    public CompletableFuture dUI84(final String[] strArr) {
        if (this.eLbhX59K == null || this.eszJ2B0a == null) {
            return null;
        }
        return VI3TfJlk.zPJpxWz().oZ7qYn(new CoroutineRunnable() { // from class: se.LNd998w
            @Override // net.one97.paytm.scanner.utils.CoroutineRunnable
            public final Object run(VI3TfJlk vI3TfJlk) {
                return this.eszJ2B0a.osx7Pl0E(strArr, vI3TfJlk);
            }
        });
    }

    public String ivfTYNl(String str, String str2, int i10) {
        rjljd6i();
        synchronized (this) {
            try {
                String str3 = this.eLbhX59K;
                if (str3 != null && str2 != null) {
                    if (str3.equals(str)) {
                        String str4 = (String) this.eszJ2B0a.get(str2);
                        if (str4 != null) {
                            if (str4.equals(LocaleDBQuery.NO_VALUE)) {
                                return null;
                            }
                            return str4;
                        }
                    } else {
                        this.eszJ2B0a.clear();
                    }
                }
                if (this.ivfTYNl && p480pl.MY3jR.zPJpxWz()) {
                    HicDZW.zDWsfFRp(new IllegalAccessError("MISSING_RESTRING_KEY: " + str2 + " | Thread: " + Thread.currentThread().getName()));
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                LocaleDBQuery.getDB().updateDataList(this.eszJ2B0a, str, str2);
                SFMiYa.eszJ2B0a.ivfTYNl(str2, System.currentTimeMillis() - jCurrentTimeMillis, str);
                this.eLbhX59K = str;
                String str5 = (String) this.eszJ2B0a.get(str2);
                if (str5.equals(LocaleDBQuery.NO_VALUE)) {
                    return null;
                }
                return str5;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void oZ7qYn() {
        synchronized (this) {
            this.eszJ2B0a.clear();
            this.aXYSYCVY.clear();
            this.zDWsfFRp = false;
        }
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new AAnYcst());
    }

    public final /* synthetic */ Object osx7Pl0E(String[] strArr, VI3TfJlk vI3TfJlk) {
        LocaleDBQuery.getDB().updateDataList(this.eszJ2B0a, this.eLbhX59K, strArr);
        return Boolean.TRUE;
    }

    public final void rjljd6i() {
        synchronized (this) {
            while (!this.zDWsfFRp) {
                try {
                    wait();
                } catch (InterruptedException e10) {
                    e10.getMessage();
                }
            }
        }
    }

    public final void zDWsfFRp(String str, String[] strArr) {
        eLbhX59K("getStartStringKeyValuesInternal");
        synchronized (this) {
            LocaleDBQuery.getDB().updateDataList(this.eszJ2B0a, str, strArr);
            this.eLbhX59K = str;
            this.zDWsfFRp = true;
            this.aXYSYCVY.addAll(Arrays.asList(strArr));
            notifyAll();
        }
    }

    public static void eLbhX59K(String str) {
        if (!tggxc6x.MY3jR.osx7Pl0E().eLbhX59K()) {
            return;
        }
        throw new RuntimeException("Cannot Invoke " + str + SMGb.NdhxifqX);
    }
}
