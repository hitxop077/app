package m4vzy;

import android.graphics.drawable.Drawable;
import d14g6x.Gyx10a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import wjvz9nzo.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b implements RFQ3AA8, W7Cnq5 {
    public static final MY3jR zigsCJW = new MY3jR();
    public boolean dNE3s;
    public LNd998w fdmP9GD;
    public final boolean gmzPK;
    public Gyx10a i2VlO;
    public final int njNibPNp;
    public boolean pz7TsV;
    public final int vo5p9AUA;
    public boolean vskcqLTQ;
    public Object xINpNt2d;
    public final MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public void aXYSYCVY(Object obj, long j10) throws InterruptedException {
            obj.wait(j10);
        }

        public void eszJ2B0a(Object obj) {
            obj.notifyAll();
        }
    }

    public XbU7b(int i10, int i11) {
        this(i10, i11, true, zigsCJW);
    }

    @Override // m4vzy.W7Cnq5
    public synchronized boolean aXYSYCVY(Object obj, Object obj2, as0iydu.JQAVH jqavh, wtq3v5k.MY3jR mY3jR, boolean z10) {
        this.pz7TsV = true;
        this.xINpNt2d = obj;
        this.zYD7SXW6.eszJ2B0a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.vskcqLTQ = true;
                this.zYD7SXW6.eszJ2B0a(this);
                LNd998w lNd998w = null;
                if (z10) {
                    LNd998w lNd998w2 = this.fdmP9GD;
                    this.fdmP9GD = null;
                    lNd998w = lNd998w2;
                }
                if (lNd998w != null) {
                    lNd998w.clear();
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // m4vzy.W7Cnq5
    public synchronized boolean eLbhX59K(Gyx10a gyx10a, Object obj, as0iydu.JQAVH jqavh, boolean z10) {
        this.dNE3s = true;
        this.i2VlO = gyx10a;
        this.zYD7SXW6.eszJ2B0a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        try {
            return zDWsfFRp(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // as0iydu.JQAVH
    public synchronized LNd998w getRequest() {
        return this.fdmP9GD;
    }

    @Override // as0iydu.JQAVH
    public void getSize(as0iydu.HicDZW hicDZW) {
        hicDZW.osx7Pl0E(this.njNibPNp, this.vo5p9AUA);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.vskcqLTQ;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.vskcqLTQ || this.pz7TsV || this.dNE3s;
    }

    @Override // as0iydu.JQAVH
    public synchronized void onLoadFailed(Drawable drawable) {
    }

    @Override // as0iydu.JQAVH
    public synchronized void onResourceReady(Object obj, tef9i2.XbU7b xbU7b) {
    }

    @Override // as0iydu.JQAVH
    public synchronized void setRequest(LNd998w lNd998w) {
        this.fdmP9GD = lNd998w;
    }

    public String toString() {
        LNd998w lNd998w;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                lNd998w = null;
                if (this.vskcqLTQ) {
                    str = "CANCELLED";
                } else if (this.dNE3s) {
                    str = "FAILURE";
                } else if (this.pz7TsV) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    lNd998w = this.fdmP9GD;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (lNd998w == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + lNd998w + "]]";
    }

    public final synchronized Object zDWsfFRp(Long l10) {
        try {
            if (this.gmzPK && !isDone()) {
                Bv3FS.eszJ2B0a();
            }
            if (this.vskcqLTQ) {
                throw new CancellationException();
            }
            if (this.dNE3s) {
                throw new ExecutionException(this.i2VlO);
            }
            if (this.pz7TsV) {
                return this.xINpNt2d;
            }
            if (l10 == null) {
                this.zYD7SXW6.aXYSYCVY(this, 0L);
            } else if (l10.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l10.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.zYD7SXW6.aXYSYCVY(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.dNE3s) {
                throw new ExecutionException(this.i2VlO);
            }
            if (this.vskcqLTQ) {
                throw new CancellationException();
            }
            if (!this.pz7TsV) {
                throw new TimeoutException();
            }
            return this.xINpNt2d;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public XbU7b(int i10, int i11, boolean z10, MY3jR mY3jR) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = z10;
        this.zYD7SXW6 = mY3jR;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return zDWsfFRp(Long.valueOf(timeUnit.toMillis(j10)));
    }

    @Override // plbwg9.Bv3FS
    public void onDestroy() {
    }

    @Override // plbwg9.Bv3FS
    public void onStart() {
    }

    @Override // plbwg9.Bv3FS
    public void onStop() {
    }

    @Override // as0iydu.JQAVH
    public void onLoadCleared(Drawable drawable) {
    }

    @Override // as0iydu.JQAVH
    public void onLoadStarted(Drawable drawable) {
    }

    @Override // as0iydu.JQAVH
    public void removeCallback(as0iydu.HicDZW hicDZW) {
    }
}
