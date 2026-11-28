package androidx.mediarouter.media;

import Tm.Ulw.WLAGPlVMjw;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import jjxrs.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public boolean fdmP9GD;
    public final RFQ3AA8 gmzPK;
    public final Context njNibPNp;
    public boolean pz7TsV;
    public final C0626LNd998w vo5p9AUA;
    public androidx.mediarouter.media.N1vNRFSd vskcqLTQ;
    public CPitRVD xINpNt2d;
    public MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst extends N1vNRFSd {
        public Executor aXYSYCVY;
        public InterfaceC0625LNd998w eLbhX59K;
        public final Object eszJ2B0a = new Object();
        public Collection ivfTYNl;
        public androidx.mediarouter.media.RFQ3AA8 zDWsfFRp;

        /* JADX INFO: renamed from: androidx.mediarouter.media.LNd998w$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC0624AAnYcst implements Runnable {
            public final /* synthetic */ Collection gmzPK;
            public final /* synthetic */ InterfaceC0625LNd998w njNibPNp;
            public final /* synthetic */ androidx.mediarouter.media.RFQ3AA8 vo5p9AUA;

            public RunnableC0624AAnYcst(InterfaceC0625LNd998w interfaceC0625LNd998w, androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection) {
                this.njNibPNp = interfaceC0625LNd998w;
                this.vo5p9AUA = rfq3aa8;
                this.gmzPK = collection;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.njNibPNp.eszJ2B0a(AAnYcst.this, this.vo5p9AUA, this.gmzPK);
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.media.LNd998w$AAnYcst$LNd998w, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public interface InterfaceC0625LNd998w {
            void eszJ2B0a(AAnYcst aAnYcst, androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public final /* synthetic */ Collection gmzPK;
            public final /* synthetic */ InterfaceC0625LNd998w njNibPNp;
            public final /* synthetic */ androidx.mediarouter.media.RFQ3AA8 vo5p9AUA;

            public MY3jR(InterfaceC0625LNd998w interfaceC0625LNd998w, androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection) {
                this.njNibPNp = interfaceC0625LNd998w;
                this.vo5p9AUA = rfq3aa8;
                this.gmzPK = collection;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.njNibPNp.eszJ2B0a(AAnYcst.this, this.vo5p9AUA, this.gmzPK);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 {
            public final int aXYSYCVY;
            public final boolean eLbhX59K;
            public final androidx.mediarouter.media.RFQ3AA8 eszJ2B0a;
            public final boolean ivfTYNl;
            public Bundle osx7Pl0E;
            public final boolean zDWsfFRp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR {
                public final androidx.mediarouter.media.RFQ3AA8 eszJ2B0a;
                public int aXYSYCVY = 1;
                public boolean eLbhX59K = false;
                public boolean zDWsfFRp = false;
                public boolean ivfTYNl = false;

                public MY3jR(androidx.mediarouter.media.RFQ3AA8 rfq3aa8) {
                    this.eszJ2B0a = rfq3aa8;
                }

                public MY3jR aXYSYCVY(boolean z10) {
                    this.zDWsfFRp = z10;
                    return this;
                }

                public MY3jR eLbhX59K(boolean z10) {
                    this.ivfTYNl = z10;
                    return this;
                }

                public RFQ3AA8 eszJ2B0a() {
                    return new RFQ3AA8(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
                }

                public MY3jR ivfTYNl(int i10) {
                    this.aXYSYCVY = i10;
                    return this;
                }

                public MY3jR zDWsfFRp(boolean z10) {
                    this.eLbhX59K = z10;
                    return this;
                }
            }

            public RFQ3AA8(androidx.mediarouter.media.RFQ3AA8 rfq3aa8, int i10, boolean z10, boolean z11, boolean z12) {
                this.eszJ2B0a = rfq3aa8;
                this.aXYSYCVY = i10;
                this.eLbhX59K = z10;
                this.zDWsfFRp = z11;
                this.ivfTYNl = z12;
            }

            public androidx.mediarouter.media.RFQ3AA8 aXYSYCVY() {
                return this.eszJ2B0a;
            }

            public Bundle dUI84() {
                if (this.osx7Pl0E == null) {
                    Bundle bundle = new Bundle();
                    this.osx7Pl0E = bundle;
                    bundle.putBundle("mrDescriptor", this.eszJ2B0a.eszJ2B0a());
                    this.osx7Pl0E.putInt("selectionState", this.aXYSYCVY);
                    this.osx7Pl0E.putBoolean("isUnselectable", this.eLbhX59K);
                    this.osx7Pl0E.putBoolean("isGroupable", this.zDWsfFRp);
                    this.osx7Pl0E.putBoolean("isTransferable", this.ivfTYNl);
                }
                return this.osx7Pl0E;
            }

            public int eLbhX59K() {
                return this.aXYSYCVY;
            }

            public boolean ivfTYNl() {
                return this.ivfTYNl;
            }

            public boolean osx7Pl0E() {
                return this.eLbhX59K;
            }

            public boolean zDWsfFRp() {
                return this.zDWsfFRp;
            }

            public static RFQ3AA8 eszJ2B0a(Bundle bundle) {
                if (bundle == null) {
                    return null;
                }
                return new RFQ3AA8(androidx.mediarouter.media.RFQ3AA8.ivfTYNl(bundle.getBundle("mrDescriptor")), bundle.getInt("selectionState", 1), bundle.getBoolean("isUnselectable", false), bundle.getBoolean("isGroupable", false), bundle.getBoolean(WLAGPlVMjw.qHWKI, false));
            }
        }

        public abstract void mTWLV(List list);

        public String q1ORKN() {
            return null;
        }

        public String qLLw0g() {
            return null;
        }

        public void rJCQt16(Executor executor, InterfaceC0625LNd998w interfaceC0625LNd998w) {
            synchronized (this.eszJ2B0a) {
                try {
                    if (executor == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (interfaceC0625LNd998w == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    this.aXYSYCVY = executor;
                    this.eLbhX59K = interfaceC0625LNd998w;
                    Collection collection = this.ivfTYNl;
                    if (collection != null && !collection.isEmpty()) {
                        androidx.mediarouter.media.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
                        Collection collection2 = this.ivfTYNl;
                        this.zDWsfFRp = null;
                        this.ivfTYNl = null;
                        this.aXYSYCVY.execute(new MY3jR(interfaceC0625LNd998w, rfq3aa8, collection2));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void uTIfLNK0(androidx.mediarouter.media.RFQ3AA8 rfq3aa8, Collection collection) {
            if (rfq3aa8 == null) {
                throw new NullPointerException("groupRoute must not be null");
            }
            if (collection == null) {
                throw new NullPointerException("dynamicRoutes must not be null");
            }
            synchronized (this.eszJ2B0a) {
                try {
                    Executor executor = this.aXYSYCVY;
                    if (executor != null) {
                        executor.execute(new RunnableC0624AAnYcst(this.eLbhX59K, rfq3aa8, collection));
                    } else {
                        this.zDWsfFRp = rfq3aa8;
                        this.ivfTYNl = new ArrayList(collection);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public abstract void uYRSwDm(String str);

        public abstract void yxejkub(String str);
    }

    /* JADX INFO: renamed from: androidx.mediarouter.media.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0626LNd998w {
        public final ComponentName eszJ2B0a;

        public C0626LNd998w(ComponentName componentName) {
            if (componentName == null) {
                throw new IllegalArgumentException("componentName must not be null");
            }
            this.eszJ2B0a = componentName;
        }

        public String aXYSYCVY() {
            return this.eszJ2B0a.getPackageName();
        }

        public ComponentName eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "ProviderMetadata{ componentName=" + this.eszJ2B0a.flattenToShortString() + " }";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public abstract void eszJ2B0a(LNd998w lNd998w, androidx.mediarouter.media.N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends Handler {
        public RFQ3AA8() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                LNd998w.this.q1ORKN();
            } else {
                if (i10 != 2) {
                    return;
                }
                LNd998w.this.uTIfLNK0();
            }
        }
    }

    public LNd998w(Context context) {
        this(context, null);
    }

    public final void bsO5Vo(MY3jR mY3jR) {
        W7Cnq5.zDWsfFRp();
        this.zYD7SXW6 = mY3jR;
    }

    public final void c1pvtY(CPitRVD cPitRVD) {
        W7Cnq5.zDWsfFRp();
        if (wodoxfe.LNd998w.eszJ2B0a(this.xINpNt2d, cPitRVD)) {
            return;
        }
        eImdmIyv(cPitRVD);
    }

    public final void eImdmIyv(CPitRVD cPitRVD) {
        this.xINpNt2d = cPitRVD;
        if (this.fdmP9GD) {
            return;
        }
        this.fdmP9GD = true;
        this.gmzPK.sendEmptyMessage(2);
    }

    public AAnYcst jAM6dcNA(String str) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
    }

    public final CPitRVD mTWLV() {
        return this.xINpNt2d;
    }

    public abstract void n84TFkA9(CPitRVD cPitRVD);

    public N1vNRFSd oyaOvpOs(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return rtsRj(str);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    public void q1ORKN() {
        this.pz7TsV = false;
        MY3jR mY3jR = this.zYD7SXW6;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(this, this.vskcqLTQ);
        }
    }

    public final C0626LNd998w rJCQt16() {
        return this.vo5p9AUA;
    }

    public abstract N1vNRFSd rtsRj(String str);

    public final void sMxPLer(androidx.mediarouter.media.N1vNRFSd n1vNRFSd) {
        W7Cnq5.zDWsfFRp();
        if (this.vskcqLTQ != n1vNRFSd) {
            this.vskcqLTQ = n1vNRFSd;
            if (this.pz7TsV) {
                return;
            }
            this.pz7TsV = true;
            this.gmzPK.sendEmptyMessage(1);
        }
    }

    public void uTIfLNK0() {
        this.fdmP9GD = false;
        n84TFkA9(this.xINpNt2d);
    }

    public final Context uYRSwDm() {
        return this.njNibPNp;
    }

    public final androidx.mediarouter.media.N1vNRFSd yxejkub() {
        return this.vskcqLTQ;
    }

    public LNd998w(Context context, C0626LNd998w c0626LNd998w) {
        this.gmzPK = new RFQ3AA8();
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        this.njNibPNp = context;
        if (c0626LNd998w == null) {
            this.vo5p9AUA = new C0626LNd998w(new ComponentName(context, getClass()));
        } else {
            this.vo5p9AUA = c0626LNd998w;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd {
        public abstract void dUI84(int i10);

        public void rjljd6i(int i10) {
            oZ7qYn();
        }

        public boolean zDWsfFRp(Intent intent, W7Cnq5.LNd998w lNd998w) {
            return false;
        }

        public abstract void zPJpxWz(int i10);

        public void ivfTYNl() {
        }

        public void oZ7qYn() {
        }

        public void osx7Pl0E() {
        }
    }
}
