package p306k;

import M.LNd998w;
import M.MY3jR;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.Xad7syi;
import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p183g.W7Cnq5;
import p337l.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst implements p306k.MY3jR {
    public static volatile p306k.MY3jR eLbhX59K;
    public final Map aXYSYCVY;
    public final exng90.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements p306k.MY3jR.InterfaceC1484MY3jR {
        public final /* synthetic */ AAnYcst aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public MY3jR(AAnYcst aAnYcst, String str) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = aAnYcst;
        }
    }

    public AAnYcst(exng90.MY3jR mY3jR) {
        VVpVRy.uTIfLNK0(mY3jR);
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = new ConcurrentHashMap();
    }

    public static p306k.MY3jR oZ7qYn(W7Cnq5 w7Cnq5, Context context, LNd998w lNd998w) {
        VVpVRy.uTIfLNK0(w7Cnq5);
        VVpVRy.uTIfLNK0(context);
        VVpVRy.uTIfLNK0(lNd998w);
        VVpVRy.uTIfLNK0(context.getApplicationContext());
        if (eLbhX59K == null) {
            synchronized (AAnYcst.class) {
                try {
                    if (eLbhX59K == null) {
                        Bundle bundle = new Bundle(1);
                        if (w7Cnq5.c1pvtY()) {
                            lNd998w.eszJ2B0a(p183g.AAnYcst.class, new Executor() { // from class: k.LNd998w
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new M.AAnYcst() { // from class: k.RFQ3AA8
                                @Override // M.AAnYcst
                                public final void eszJ2B0a(MY3jR mY3jR) {
                                    AAnYcst.rjljd6i(mY3jR);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", w7Cnq5.sMxPLer());
                        }
                        eLbhX59K = new AAnYcst(Xad7syi.osx7Pl0E(context, null, null, null, bundle).c1pvtY());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eLbhX59K;
    }

    public static /* synthetic */ void rjljd6i(M.MY3jR mY3jR) {
        throw null;
    }

    @Override // p306k.MY3jR
    public p306k.MY3jR.InterfaceC1484MY3jR aXYSYCVY(String str, k.MY3jR.AAnYcst aAnYcst) {
        Object lNd998w;
        VVpVRy.uTIfLNK0(aAnYcst);
        if (!RFQ3AA8.zPJpxWz(str) || zPJpxWz(str)) {
            return null;
        }
        exng90.MY3jR mY3jR = this.eszJ2B0a;
        if ("fiam".equals(str)) {
            lNd998w = new p337l.AAnYcst(mY3jR, aAnYcst);
        } else {
            lNd998w = "clx".equals(str) ? new p337l.LNd998w(mY3jR, aAnYcst) : null;
        }
        if (lNd998w == null) {
            return null;
        }
        this.aXYSYCVY.put(str, lNd998w);
        return new MY3jR(this, str);
    }

    @Override // p306k.MY3jR
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (str2 == null || RFQ3AA8.ivfTYNl(str2, bundle)) {
            this.eszJ2B0a.eszJ2B0a(str, str2, bundle);
        }
    }

    @Override // p306k.MY3jR
    public Map dUI84(boolean z10) {
        return this.eszJ2B0a.zDWsfFRp(null, null, z10);
    }

    @Override // p306k.MY3jR
    public void eLbhX59K(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (RFQ3AA8.zPJpxWz(str) && RFQ3AA8.ivfTYNl(str2, bundle) && RFQ3AA8.dUI84(str, str2, bundle)) {
            RFQ3AA8.zDWsfFRp(str, str2, bundle);
            this.eszJ2B0a.ivfTYNl(str, str2, bundle);
        }
    }

    @Override // p306k.MY3jR
    public void eszJ2B0a(k.MY3jR.RFQ3AA8 rfq3aa8) {
        if (RFQ3AA8.oZ7qYn(rfq3aa8)) {
            this.eszJ2B0a.dUI84(RFQ3AA8.eszJ2B0a(rfq3aa8));
        }
    }

    @Override // p306k.MY3jR
    public int ivfTYNl(String str) {
        return this.eszJ2B0a.eLbhX59K(str);
    }

    @Override // p306k.MY3jR
    public List osx7Pl0E(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.eszJ2B0a.aXYSYCVY(str, str2).iterator();
        while (it2.hasNext()) {
            arrayList.add(RFQ3AA8.eLbhX59K((Bundle) it2.next()));
        }
        return arrayList;
    }

    @Override // p306k.MY3jR
    public void zDWsfFRp(String str, String str2, Object obj) {
        if (RFQ3AA8.zPJpxWz(str) && RFQ3AA8.osx7Pl0E(str, str2)) {
            this.eszJ2B0a.oZ7qYn(str, str2, obj);
        }
    }

    public final boolean zPJpxWz(String str) {
        return (str.isEmpty() || !this.aXYSYCVY.containsKey(str) || this.aXYSYCVY.get(str) == null) ? false : true;
    }
}
