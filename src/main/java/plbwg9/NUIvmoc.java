package plbwg9;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc {
    public static volatile NUIvmoc zDWsfFRp;
    public final Set aXYSYCVY = new HashSet();
    public boolean eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements plbwg9.AAnYcst.MY3jR {
        public AAnYcst() {
        }

        @Override // plbwg9.AAnYcst.MY3jR
        public void eszJ2B0a(boolean z10) {
            ArrayList arrayList;
            wjvz9nzo.Bv3FS.aXYSYCVY();
            synchronized (NUIvmoc.this) {
                arrayList = new ArrayList(NUIvmoc.this.aXYSYCVY);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((plbwg9.AAnYcst.MY3jR) it2.next()).eszJ2B0a(z10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RFQ3AA8 {
        public final plbwg9.AAnYcst.MY3jR aXYSYCVY;
        public final wjvz9nzo.XbU7b.AAnYcst eLbhX59K;
        public boolean eszJ2B0a;
        public final ConnectivityManager.NetworkCallback zDWsfFRp = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: plbwg9.NUIvmoc$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public class RunnableC2193MY3jR implements Runnable {
                public final /* synthetic */ boolean njNibPNp;

                public RunnableC2193MY3jR(boolean z10) {
                    this.njNibPNp = z10;
                }

                @Override // java.lang.Runnable
                public void run() {
                    MY3jR.this.eszJ2B0a(this.njNibPNp);
                }
            }

            public MY3jR() {
            }

            public final void aXYSYCVY(boolean z10) {
                wjvz9nzo.Bv3FS.sMxPLer(new RunnableC2193MY3jR(z10));
            }

            public void eszJ2B0a(boolean z10) {
                wjvz9nzo.Bv3FS.aXYSYCVY();
                LNd998w lNd998w = LNd998w.this;
                boolean z11 = lNd998w.eszJ2B0a;
                lNd998w.eszJ2B0a = z10;
                if (z11 != z10) {
                    lNd998w.aXYSYCVY.eszJ2B0a(z10);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                aXYSYCVY(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                aXYSYCVY(false);
            }
        }

        public LNd998w(wjvz9nzo.XbU7b.AAnYcst aAnYcst, plbwg9.AAnYcst.MY3jR mY3jR) {
            this.eLbhX59K = aAnYcst;
            this.aXYSYCVY = mY3jR;
        }

        @Override // plbwg9.NUIvmoc.RFQ3AA8
        public boolean aXYSYCVY() {
            this.eszJ2B0a = ((ConnectivityManager) this.eLbhX59K.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.eLbhX59K.get()).registerDefaultNetworkCallback(this.zDWsfFRp);
                return true;
            } catch (RuntimeException unused) {
                Log.isLoggable("ConnectivityMonitor", 5);
                return false;
            }
        }

        @Override // plbwg9.NUIvmoc.RFQ3AA8
        public void eszJ2B0a() {
            ((ConnectivityManager) this.eLbhX59K.get()).unregisterNetworkCallback(this.zDWsfFRp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements wjvz9nzo.XbU7b.AAnYcst {
        public final /* synthetic */ Context eszJ2B0a;

        public MY3jR(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // wjvz9nzo.XbU7b.AAnYcst
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.eszJ2B0a.getSystemService("connectivity");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface RFQ3AA8 {
        boolean aXYSYCVY();

        void eszJ2B0a();
    }

    public NUIvmoc(Context context) {
        this.eszJ2B0a = new LNd998w(wjvz9nzo.XbU7b.eszJ2B0a(new MY3jR(context)), new AAnYcst());
    }

    public static NUIvmoc eszJ2B0a(Context context) {
        if (zDWsfFRp == null) {
            synchronized (NUIvmoc.class) {
                try {
                    if (zDWsfFRp == null) {
                        zDWsfFRp = new NUIvmoc(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return zDWsfFRp;
    }

    public final void aXYSYCVY() {
        if (this.eLbhX59K || this.aXYSYCVY.isEmpty()) {
            return;
        }
        this.eLbhX59K = this.eszJ2B0a.aXYSYCVY();
    }

    public final void eLbhX59K() {
        if (this.eLbhX59K && this.aXYSYCVY.isEmpty()) {
            this.eszJ2B0a.eszJ2B0a();
            this.eLbhX59K = false;
        }
    }

    public synchronized void ivfTYNl(plbwg9.AAnYcst.MY3jR mY3jR) {
        this.aXYSYCVY.remove(mY3jR);
        eLbhX59K();
    }

    public synchronized void zDWsfFRp(plbwg9.AAnYcst.MY3jR mY3jR) {
        this.aXYSYCVY.add(mY3jR);
        aXYSYCVY();
    }
}
