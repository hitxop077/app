package N;

import android.content.Context;
import android.util.Base64OutputStream;
import com.google.android.gms.tasks.Task;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p489q.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b implements HicDZW, JQAVH {
    public final Context aXYSYCVY;
    public final Q.AAnYcst eLbhX59K;
    public final Q.AAnYcst eszJ2B0a;
    public final Executor ivfTYNl;
    public final Set zDWsfFRp;

    public XbU7b(final Context context, final String str, Set set, Q.AAnYcst aAnYcst, Executor executor) {
        this(new Q.AAnYcst() { // from class: N.RFQ3AA8
            @Override // Q.AAnYcst
            public final Object get() {
                return XbU7b.zDWsfFRp(context, str);
            }
        }, set, executor, aAnYcst, context);
    }

    public static p489q.RFQ3AA8 dUI84() {
        final GMtmhHQ gMtmhHQEszJ2B0a = GMtmhHQ.eszJ2B0a(p368m.MY3jR.class, Executor.class);
        return p489q.RFQ3AA8.zDWsfFRp(XbU7b.class, HicDZW.class, JQAVH.class).aXYSYCVY(p489q.Gyx10a.qLLw0g(Context.class)).aXYSYCVY(p489q.Gyx10a.qLLw0g(p183g.W7Cnq5.class)).aXYSYCVY(p489q.Gyx10a.yxejkub(W7Cnq5.class)).aXYSYCVY(p489q.Gyx10a.uTIfLNK0(p338l0.HicDZW.class)).aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQEszJ2B0a)).osx7Pl0E(new p489q.W7Cnq5() { // from class: N.AAnYcst
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return XbU7b.ivfTYNl(gMtmhHQEszJ2B0a, lNd998w);
            }
        }).zDWsfFRp();
    }

    public static /* synthetic */ String eLbhX59K(XbU7b xbU7b) {
        String string;
        synchronized (xbU7b) {
            try {
                Gyx10a gyx10a = (Gyx10a) xbU7b.eszJ2B0a.get();
                List listELbhX59K = gyx10a.eLbhX59K();
                gyx10a.aXYSYCVY();
                JSONArray jSONArray = new JSONArray();
                for (int i10 = 0; i10 < listELbhX59K.size(); i10++) {
                    NUIvmoc nUIvmoc = (NUIvmoc) listELbhX59K.get(i10);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", nUIvmoc.eLbhX59K());
                    jSONObject.put("dates", new JSONArray((Collection) nUIvmoc.aXYSYCVY()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th2) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        return string;
    }

    public static /* synthetic */ XbU7b ivfTYNl(GMtmhHQ gMtmhHQ, p489q.LNd998w lNd998w) {
        return new XbU7b((Context) lNd998w.eszJ2B0a(Context.class), ((p183g.W7Cnq5) lNd998w.eszJ2B0a(p183g.W7Cnq5.class)).jAM6dcNA(), lNd998w.zDWsfFRp(W7Cnq5.class), lNd998w.dUI84(p338l0.HicDZW.class), (Executor) lNd998w.ivfTYNl(gMtmhHQ));
    }

    public static /* synthetic */ Void osx7Pl0E(XbU7b xbU7b) {
        synchronized (xbU7b) {
            ((Gyx10a) xbU7b.eszJ2B0a.get()).qLLw0g(System.currentTimeMillis(), ((p338l0.HicDZW) xbU7b.eLbhX59K.get()).getUserAgent());
        }
        return null;
    }

    public static /* synthetic */ Gyx10a zDWsfFRp(Context context, String str) {
        return new Gyx10a(context, str);
    }

    @Override // N.HicDZW
    public Task aXYSYCVY() {
        return !p4g65ppv.Gyx10a.eszJ2B0a(this.aXYSYCVY) ? a4dh7ol.Lx1jI.osx7Pl0E("") : a4dh7ol.Lx1jI.eLbhX59K(this.ivfTYNl, new Callable() { // from class: N.LNd998w
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return XbU7b.eLbhX59K(this.njNibPNp);
            }
        });
    }

    @Override // N.JQAVH
    public synchronized JQAVH.MY3jR eszJ2B0a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Gyx10a gyx10a = (Gyx10a) this.eszJ2B0a.get();
        if (!gyx10a.rjljd6i(jCurrentTimeMillis)) {
            return JQAVH.MY3jR.NONE;
        }
        gyx10a.dUI84();
        return JQAVH.MY3jR.GLOBAL;
    }

    public Task oZ7qYn() {
        if (this.zDWsfFRp.size() <= 0) {
            return a4dh7ol.Lx1jI.osx7Pl0E(null);
        }
        return !p4g65ppv.Gyx10a.eszJ2B0a(this.aXYSYCVY) ? a4dh7ol.Lx1jI.osx7Pl0E(null) : a4dh7ol.Lx1jI.eLbhX59K(this.ivfTYNl, new Callable() { // from class: N.N1vNRFSd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return XbU7b.osx7Pl0E(this.njNibPNp);
            }
        });
    }

    public XbU7b(Q.AAnYcst aAnYcst, Set set, Executor executor, Q.AAnYcst aAnYcst2, Context context) {
        this.eszJ2B0a = aAnYcst;
        this.zDWsfFRp = set;
        this.ivfTYNl = executor;
        this.eLbhX59K = aAnYcst2;
        this.aXYSYCVY = context;
    }
}
