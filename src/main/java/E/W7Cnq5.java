package E;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.Task;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import p669w.DrXCNOo9;
import p669w.EY5bX;
import p669w.GMtmhHQ;
import p669w.I1KGSb0S;
import p669w.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements JQAVH {
    public final Lx1jI aXYSYCVY;
    public final ZKBAd dUI84;
    public final GU39Hcg eLbhX59K;
    public final Context eszJ2B0a;
    public final E.MY3jR ivfTYNl;
    public final AtomicReference oZ7qYn;
    public final Bv3FS osx7Pl0E;
    public final AtomicReference rjljd6i;
    public final GMtmhHQ zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements a4dh7ol.GU39Hcg {
        public final /* synthetic */ p698x.XbU7b eszJ2B0a;

        public MY3jR(p698x.XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
        }

        @Override // a4dh7ol.GU39Hcg
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public Task eszJ2B0a(Void r10) throws Throwable {
            JSONObject jSONObject = (JSONObject) this.eszJ2B0a.zDWsfFRp.eLbhX59K().submit(new Callable() { // from class: E.XbU7b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    W7Cnq5.MY3jR mY3jR = this.njNibPNp;
                    return W7Cnq5.this.osx7Pl0E.eszJ2B0a(W7Cnq5.this.aXYSYCVY, true);
                }
            }).get();
            if (jSONObject != null) {
                LNd998w lNd998wAXYSYCVY = W7Cnq5.this.eLbhX59K.aXYSYCVY(jSONObject);
                W7Cnq5.this.ivfTYNl.eLbhX59K(lNd998wAXYSYCVY.eLbhX59K, jSONObject);
                W7Cnq5.this.rJCQt16(jSONObject, "Loaded settings: ");
                W7Cnq5 w7Cnq5 = W7Cnq5.this;
                w7Cnq5.jAM6dcNA(w7Cnq5.aXYSYCVY.osx7Pl0E);
                W7Cnq5.this.oZ7qYn.set(lNd998wAXYSYCVY);
                ((a4dh7ol.HicDZW) W7Cnq5.this.rjljd6i.get()).ivfTYNl(lNd998wAXYSYCVY);
            }
            return a4dh7ol.Lx1jI.osx7Pl0E(null);
        }
    }

    public W7Cnq5(Context context, Lx1jI lx1jI, GMtmhHQ gMtmhHQ, GU39Hcg gU39Hcg, E.MY3jR mY3jR, Bv3FS bv3FS, ZKBAd zKBAd) {
        AtomicReference atomicReference = new AtomicReference();
        this.oZ7qYn = atomicReference;
        this.rjljd6i = new AtomicReference(new a4dh7ol.HicDZW());
        this.eszJ2B0a = context;
        this.aXYSYCVY = lx1jI;
        this.zDWsfFRp = gMtmhHQ;
        this.eLbhX59K = gU39Hcg;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = bv3FS;
        this.dUI84 = zKBAd;
        atomicReference.set(AAnYcst.aXYSYCVY(gMtmhHQ));
    }

    public static W7Cnq5 q1ORKN(Context context, String str, I1KGSb0S i1KGSb0S, B.AAnYcst aAnYcst, String str2, String str3, C.W7Cnq5 w7Cnq5, ZKBAd zKBAd) {
        String strDUI84 = i1KGSb0S.dUI84();
        DrXCNOo9 drXCNOo9 = new DrXCNOo9();
        return new W7Cnq5(context, new Lx1jI(str, i1KGSb0S.oZ7qYn(), i1KGSb0S.rjljd6i(), i1KGSb0S.zPJpxWz(), i1KGSb0S, p669w.HicDZW.oZ7qYn(p669w.HicDZW.uTIfLNK0(context), str, str3, str2), str3, str2, EY5bX.determineFrom(strDUI84).getId()), drXCNOo9, new GU39Hcg(drXCNOo9), new E.MY3jR(w7Cnq5), new RFQ3AA8(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), aAnYcst), zKBAd);
    }

    @Override // E.JQAVH
    public Task aXYSYCVY() {
        return ((a4dh7ol.HicDZW) this.rjljd6i.get()).eszJ2B0a();
    }

    @Override // E.JQAVH
    public LNd998w eszJ2B0a() {
        return (LNd998w) this.oZ7qYn.get();
    }

    public final boolean jAM6dcNA(String str) {
        SharedPreferences.Editor editorEdit = p669w.HicDZW.rJCQt16(this.eszJ2B0a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    public Task mTWLV(p698x.XbU7b xbU7b) {
        return yxejkub(N1vNRFSd.USE_CACHE, xbU7b);
    }

    public boolean qLLw0g() {
        return !uYRSwDm().equals(this.aXYSYCVY.osx7Pl0E);
    }

    public final void rJCQt16(JSONObject jSONObject, String str) {
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY(str + jSONObject.toString());
    }

    public final LNd998w uTIfLNK0(N1vNRFSd n1vNRFSd) throws Throwable {
        LNd998w lNd998w = null;
        try {
            if (!N1vNRFSd.SKIP_CACHE_LOOKUP.equals(n1vNRFSd)) {
                JSONObject jSONObjectAXYSYCVY = this.ivfTYNl.aXYSYCVY();
                if (jSONObjectAXYSYCVY != null) {
                    LNd998w lNd998wAXYSYCVY = this.eLbhX59K.aXYSYCVY(jSONObjectAXYSYCVY);
                    if (lNd998wAXYSYCVY == null) {
                        p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Failed to parse cached settings data.", null);
                        return null;
                    }
                    rJCQt16(jSONObjectAXYSYCVY, "Loaded cached settings: ");
                    long jEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
                    if (!N1vNRFSd.IGNORE_CACHE_EXPIRATION.equals(n1vNRFSd) && lNd998wAXYSYCVY.eszJ2B0a(jEszJ2B0a)) {
                        p579t.W7Cnq5.osx7Pl0E().rjljd6i("Cached settings have expired.");
                        return null;
                    }
                    try {
                        p579t.W7Cnq5.osx7Pl0E().rjljd6i("Returning cached settings.");
                        return lNd998wAXYSYCVY;
                    } catch (Exception e10) {
                        e = e10;
                        lNd998w = lNd998wAXYSYCVY;
                        p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Failed to get cached settings", e);
                        return lNd998w;
                    }
                }
                p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("No cached settings data found.");
            }
            return null;
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final String uYRSwDm() {
        return p669w.HicDZW.rJCQt16(this.eszJ2B0a).getString("existing_instance_identifier", "");
    }

    public Task yxejkub(N1vNRFSd n1vNRFSd, p698x.XbU7b xbU7b) throws Throwable {
        LNd998w lNd998wUTIfLNK0;
        if (!qLLw0g() && (lNd998wUTIfLNK0 = uTIfLNK0(n1vNRFSd)) != null) {
            this.oZ7qYn.set(lNd998wUTIfLNK0);
            ((a4dh7ol.HicDZW) this.rjljd6i.get()).ivfTYNl(lNd998wUTIfLNK0);
            return a4dh7ol.Lx1jI.osx7Pl0E(null);
        }
        LNd998w lNd998wUTIfLNK1 = uTIfLNK0(N1vNRFSd.IGNORE_CACHE_EXPIRATION);
        if (lNd998wUTIfLNK1 != null) {
            this.oZ7qYn.set(lNd998wUTIfLNK1);
            ((a4dh7ol.HicDZW) this.rjljd6i.get()).ivfTYNl(lNd998wUTIfLNK1);
        }
        return this.dUI84.rjljd6i().oyaOvpOs(xbU7b.eszJ2B0a, new MY3jR(xbU7b));
    }
}
