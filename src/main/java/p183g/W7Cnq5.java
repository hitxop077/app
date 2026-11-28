package p183g;

import an89d.U080F;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.camera.view.H8UuVVi;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p489q.SFMiYa;
import p489q.XR9Xco;
import p489q.XbU7b;
import p4g65ppv.Gyx10a;
import p519r.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 {
    public final String aXYSYCVY;
    public final XR9Xco dUI84;
    public final VI3TfJlk eLbhX59K;
    public final Context eszJ2B0a;
    public final Q.AAnYcst oZ7qYn;
    public final SFMiYa zDWsfFRp;
    public static final Object qLLw0g = new Object();
    public static final Map q1ORKN = new androidx.collection.MY3jR();
    public final AtomicBoolean ivfTYNl = new AtomicBoolean(false);
    public final AtomicBoolean osx7Pl0E = new AtomicBoolean();
    public final List rjljd6i = new CopyOnWriteArrayList();
    public final List zPJpxWz = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements jcwfs78.RFQ3AA8.MY3jR {
        public static AtomicReference eszJ2B0a = new AtomicReference();

        public static void eLbhX59K(Context context) {
            if (U080F.eszJ2B0a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (eszJ2B0a.get() == null) {
                    AAnYcst aAnYcst = new AAnYcst();
                    if (H8UuVVi.eszJ2B0a(eszJ2B0a, null, aAnYcst)) {
                        jcwfs78.RFQ3AA8.osx7Pl0E(application);
                        jcwfs78.RFQ3AA8.ivfTYNl().zDWsfFRp(aAnYcst);
                    }
                }
            }
        }

        @Override // jcwfs78.RFQ3AA8.MY3jR
        public void eszJ2B0a(boolean z10) {
            synchronized (W7Cnq5.qLLw0g) {
                try {
                    for (W7Cnq5 w7Cnq5 : new ArrayList(W7Cnq5.q1ORKN.values())) {
                        if (w7Cnq5.ivfTYNl.get()) {
                            w7Cnq5.mK94T(z10);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class RFQ3AA8 extends BroadcastReceiver {
        public static AtomicReference aXYSYCVY = new AtomicReference();
        public final Context eszJ2B0a;

        public RFQ3AA8(Context context) {
            this.eszJ2B0a = context;
        }

        public static void aXYSYCVY(Context context) {
            if (aXYSYCVY.get() == null) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(context);
                if (H8UuVVi.eszJ2B0a(aXYSYCVY, null, rfq3aa8)) {
                    context.registerReceiver(rfq3aa8, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void eLbhX59K() {
            this.eszJ2B0a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (W7Cnq5.qLLw0g) {
                try {
                    Iterator it2 = W7Cnq5.q1ORKN.values().iterator();
                    while (it2.hasNext()) {
                        ((W7Cnq5) it2.next()).rtsRj();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            eLbhX59K();
        }
    }

    public W7Cnq5(final Context context, String str, VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a = (Context) VVpVRy.uTIfLNK0(context);
        this.aXYSYCVY = VVpVRy.dUI84(str);
        this.eLbhX59K = (VI3TfJlk) VVpVRy.uTIfLNK0(vI3TfJlk);
        Gyx10a gyx10aAXYSYCVY = FirebaseInitProvider.aXYSYCVY();
        p520r0.RFQ3AA8.aXYSYCVY("Firebase");
        p520r0.RFQ3AA8.aXYSYCVY("ComponentDiscovery");
        List listAXYSYCVY = XbU7b.eLbhX59K(context, ComponentDiscoveryService.class).aXYSYCVY();
        p520r0.RFQ3AA8.eszJ2B0a();
        p520r0.RFQ3AA8.aXYSYCVY("Runtime");
        SFMiYa.AAnYcst aAnYcstOsx7Pl0E = SFMiYa.uTIfLNK0(PGzD6265.INSTANCE).zDWsfFRp(listAXYSYCVY).eLbhX59K(new FirebaseCommonRegistrar()).eLbhX59K(new ExecutorsRegistrar()).aXYSYCVY(p489q.RFQ3AA8.rJCQt16(context, Context.class, new Class[0])).aXYSYCVY(p489q.RFQ3AA8.rJCQt16(this, W7Cnq5.class, new Class[0])).aXYSYCVY(p489q.RFQ3AA8.rJCQt16(vI3TfJlk, VI3TfJlk.class, new Class[0])).osx7Pl0E(new p520r0.AAnYcst());
        if (Gyx10a.eszJ2B0a(context) && FirebaseInitProvider.eLbhX59K()) {
            aAnYcstOsx7Pl0E.aXYSYCVY(p489q.RFQ3AA8.rJCQt16(gyx10aAXYSYCVY, Gyx10a.class, new Class[0]));
        }
        SFMiYa sFMiYaIvfTYNl = aAnYcstOsx7Pl0E.ivfTYNl();
        this.zDWsfFRp = sFMiYaIvfTYNl;
        p520r0.RFQ3AA8.eszJ2B0a();
        this.dUI84 = new XR9Xco(new Q.AAnYcst() { // from class: g.N1vNRFSd
            @Override // Q.AAnYcst
            public final Object get() {
                return W7Cnq5.aXYSYCVY(this.eszJ2B0a, context);
            }
        });
        this.oZ7qYn = sFMiYaIvfTYNl.dUI84(N.XbU7b.class);
        dUI84(new MY3jR() { // from class: g.XbU7b
            @Override // g.W7Cnq5.MY3jR
            public final void eszJ2B0a(boolean z10) {
                W7Cnq5.eszJ2B0a(this.eszJ2B0a, z10);
            }
        });
        p520r0.RFQ3AA8.eszJ2B0a();
    }

    public static /* synthetic */ V.MY3jR aXYSYCVY(W7Cnq5 w7Cnq5, Context context) {
        return new V.MY3jR(context, w7Cnq5.jAM6dcNA(), (M.RFQ3AA8) w7Cnq5.zDWsfFRp.eszJ2B0a(M.RFQ3AA8.class));
    }

    public static W7Cnq5 bsO5Vo(Context context, VI3TfJlk vI3TfJlk, String str) {
        W7Cnq5 w7Cnq5;
        AAnYcst.eLbhX59K(context);
        String strEImdmIyv = eImdmIyv(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (qLLw0g) {
            Map map = q1ORKN;
            VVpVRy.jAM6dcNA(!map.containsKey(strEImdmIyv), "FirebaseApp name " + strEImdmIyv + " already exists!");
            VVpVRy.uYRSwDm(context, "Application context cannot be null.");
            w7Cnq5 = new W7Cnq5(context, strEImdmIyv, vI3TfJlk);
            map.put(strEImdmIyv, w7Cnq5);
        }
        w7Cnq5.rtsRj();
        return w7Cnq5;
    }

    public static String eImdmIyv(String str) {
        return str.trim();
    }

    public static /* synthetic */ void eszJ2B0a(W7Cnq5 w7Cnq5, boolean z10) {
        if (z10) {
            w7Cnq5.getClass();
        } else {
            ((N.XbU7b) w7Cnq5.oZ7qYn.get()).oZ7qYn();
        }
    }

    public static W7Cnq5 n84TFkA9(Context context, VI3TfJlk vI3TfJlk) {
        return bsO5Vo(context, vI3TfJlk, "[DEFAULT]");
    }

    public static W7Cnq5 oyaOvpOs(Context context) {
        synchronized (qLLw0g) {
            try {
                if (q1ORKN.containsKey("[DEFAULT]")) {
                    return uYRSwDm();
                }
                VI3TfJlk vI3TfJlkEszJ2B0a = VI3TfJlk.eszJ2B0a(context);
                if (vI3TfJlkEszJ2B0a == null) {
                    return null;
                }
                return n84TFkA9(context, vI3TfJlkEszJ2B0a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static List qLLw0g() {
        ArrayList arrayList = new ArrayList();
        synchronized (qLLw0g) {
            try {
                Iterator it2 = q1ORKN.values().iterator();
                while (it2.hasNext()) {
                    arrayList.add(((W7Cnq5) it2.next()).mTWLV());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static List uTIfLNK0(Context context) {
        ArrayList arrayList;
        synchronized (qLLw0g) {
            arrayList = new ArrayList(q1ORKN.values());
        }
        return arrayList;
    }

    public static W7Cnq5 uYRSwDm() {
        W7Cnq5 w7Cnq5;
        synchronized (qLLw0g) {
            try {
                w7Cnq5 = (W7Cnq5) q1ORKN.get("[DEFAULT]");
                if (w7Cnq5 == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + an89d.Gyx10a.eszJ2B0a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((N.XbU7b) w7Cnq5.oZ7qYn.get()).oZ7qYn();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return w7Cnq5;
    }

    public static W7Cnq5 yxejkub(String str) {
        W7Cnq5 w7Cnq5;
        String str2;
        synchronized (qLLw0g) {
            try {
                w7Cnq5 = (W7Cnq5) q1ORKN.get(eImdmIyv(str));
                if (w7Cnq5 == null) {
                    List listQLLw0g = qLLw0g();
                    if (listQLLw0g.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", listQLLw0g);
                    }
                    throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
                }
                ((N.XbU7b) w7Cnq5.oZ7qYn.get()).oZ7qYn();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return w7Cnq5;
    }

    public boolean c1pvtY() {
        return "[DEFAULT]".equals(mTWLV());
    }

    public void dUI84(MY3jR mY3jR) {
        rjljd6i();
        if (this.ivfTYNl.get() && jcwfs78.RFQ3AA8.ivfTYNl().dUI84()) {
            mY3jR.eszJ2B0a(true);
        }
        this.rjljd6i.add(mY3jR);
    }

    public boolean equals(Object obj) {
        if (obj instanceof W7Cnq5) {
            return this.aXYSYCVY.equals(((W7Cnq5) obj).mTWLV());
        }
        return false;
    }

    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }

    public String jAM6dcNA() {
        return an89d.RFQ3AA8.eLbhX59K(mTWLV().getBytes(Charset.defaultCharset())) + ku.XbU7b.ANY_NON_NULL_MARKER + an89d.RFQ3AA8.eLbhX59K(rJCQt16().eLbhX59K().getBytes(Charset.defaultCharset()));
    }

    public final void mK94T(boolean z10) {
        Iterator it2 = this.rjljd6i.iterator();
        while (it2.hasNext()) {
            ((MY3jR) it2.next()).eszJ2B0a(z10);
        }
    }

    public String mTWLV() {
        rjljd6i();
        return this.aXYSYCVY;
    }

    public void oZ7qYn(GU39Hcg gU39Hcg) {
        rjljd6i();
        VVpVRy.uTIfLNK0(gU39Hcg);
        this.zPJpxWz.add(gU39Hcg);
    }

    public Context q1ORKN() {
        rjljd6i();
        return this.eszJ2B0a;
    }

    public VI3TfJlk rJCQt16() {
        rjljd6i();
        return this.eLbhX59K;
    }

    public final void rjljd6i() {
        VVpVRy.jAM6dcNA(!this.osx7Pl0E.get(), "FirebaseApp was deleted");
    }

    public final void rtsRj() {
        if (!Gyx10a.eszJ2B0a(this.eszJ2B0a)) {
            mTWLV();
            RFQ3AA8.aXYSYCVY(this.eszJ2B0a);
        } else {
            mTWLV();
            this.zDWsfFRp.mTWLV(c1pvtY());
            ((N.XbU7b) this.oZ7qYn.get()).oZ7qYn();
        }
    }

    public boolean sMxPLer() {
        rjljd6i();
        return ((V.MY3jR) this.dUI84.get()).aXYSYCVY();
    }

    public String toString() {
        return Lx1jI.eLbhX59K(this).eszJ2B0a("name", this.aXYSYCVY).eszJ2B0a("options", this.eLbhX59K).toString();
    }

    public Object zPJpxWz(Class cls) {
        rjljd6i();
        return this.zDWsfFRp.eszJ2B0a(cls);
    }
}
