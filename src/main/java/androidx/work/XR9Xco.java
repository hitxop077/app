package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XR9Xco {
    private Context mAppContext;
    private final AtomicInteger mStopReason = new AtomicInteger(-256);
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && AAnYcst.class == obj.getClass();
            }

            public int hashCode() {
                return AAnYcst.class.getName().hashCode();
            }

            public String toString() {
                return p497q7.SFMiYa.RETRY;
            }
        }

        /* JADX INFO: renamed from: androidx.work.XR9Xco$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0729MY3jR extends MY3jR {
            public final XbU7b eszJ2B0a;

            public C0729MY3jR() {
                this(XbU7b.eLbhX59K);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0729MY3jR.class != obj.getClass()) {
                    return false;
                }
                return this.eszJ2B0a.equals(((C0729MY3jR) obj).eszJ2B0a);
            }

            public int hashCode() {
                return (C0729MY3jR.class.getName().hashCode() * 31) + this.eszJ2B0a.hashCode();
            }

            public XbU7b ivfTYNl() {
                return this.eszJ2B0a;
            }

            public String toString() {
                return "Failure {mOutputData=" + this.eszJ2B0a + '}';
            }

            public C0729MY3jR(XbU7b xbU7b) {
                this.eszJ2B0a = xbU7b;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends MY3jR {
            public final XbU7b eszJ2B0a;

            public RFQ3AA8() {
                this(XbU7b.eLbhX59K);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || RFQ3AA8.class != obj.getClass()) {
                    return false;
                }
                return this.eszJ2B0a.equals(((RFQ3AA8) obj).eszJ2B0a);
            }

            public int hashCode() {
                return (RFQ3AA8.class.getName().hashCode() * 31) + this.eszJ2B0a.hashCode();
            }

            public XbU7b ivfTYNl() {
                return this.eszJ2B0a;
            }

            public String toString() {
                return "Success {mOutputData=" + this.eszJ2B0a + '}';
            }

            public RFQ3AA8(XbU7b xbU7b) {
                this.eszJ2B0a = xbU7b;
            }
        }

        public static MY3jR aXYSYCVY() {
            return new AAnYcst();
        }

        public static MY3jR eLbhX59K() {
            return new RFQ3AA8();
        }

        public static MY3jR eszJ2B0a() {
            return new C0729MY3jR();
        }

        public static MY3jR zDWsfFRp(XbU7b xbU7b) {
            return new RFQ3AA8(xbU7b);
        }
    }

    public XR9Xco(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.eszJ2B0a();
    }

    public abstract kh5243.N1vNRFSd getForegroundInfoAsync();

    public final UUID getId() {
        return this.mWorkerParams.eLbhX59K();
    }

    public final XbU7b getInputData() {
        return this.mWorkerParams.zDWsfFRp();
    }

    public final Network getNetwork() {
        return this.mWorkerParams.ivfTYNl();
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.dUI84();
    }

    public final int getStopReason() {
        return this.mStopReason.get();
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.oZ7qYn();
    }

    public k5en3m.AAnYcst getTaskExecutor() {
        return this.mWorkerParams.rjljd6i();
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.zPJpxWz();
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.qLLw0g();
    }

    public FsJiNjAN getWorkerFactory() {
        return this.mWorkerParams.uTIfLNK0();
    }

    public final boolean isStopped() {
        return this.mStopReason.get() != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public final kh5243.N1vNRFSd setForegroundAsync(Bv3FS bv3FS) {
        return this.mWorkerParams.aXYSYCVY().eszJ2B0a(getApplicationContext(), getId(), bv3FS);
    }

    public kh5243.N1vNRFSd setProgressAsync(XbU7b xbU7b) {
        return this.mWorkerParams.osx7Pl0E().eszJ2B0a(getApplicationContext(), getId(), xbU7b);
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract kh5243.N1vNRFSd startWork();

    public final void stop(int i10) {
        if (this.mStopReason.compareAndSet(-256, i10)) {
            onStopped();
        }
    }

    public void onStopped() {
    }
}
