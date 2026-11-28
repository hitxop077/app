package p369m0;

import R.GU39Hcg;
import a4dh7ol.Lx1jI;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.AAnYcst;
import com.google.firebase.remoteconfig.internal.LNd998w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p183g.W7Cnq5;
import p214h.MY3jR;
import p214h.RFQ3AA8;
import p400n0.Bv3FS;
import p400n0.N1vNRFSd;
import p400n0.VVpVRy;
import p519r.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JQAVH {
    public static final byte[] uYRSwDm = new byte[0];
    public final W7Cnq5 aXYSYCVY;
    public final N1vNRFSd dUI84;
    public final RFQ3AA8 eLbhX59K;
    public final Context eszJ2B0a;
    public final N1vNRFSd ivfTYNl;
    public final com.google.firebase.remoteconfig.internal.RFQ3AA8 oZ7qYn;
    public final N1vNRFSd osx7Pl0E;
    public final VVpVRy q1ORKN;
    public final GU39Hcg qLLw0g;
    public final Bv3FS rjljd6i;
    public final p431o0.N1vNRFSd uTIfLNK0;
    public final Executor zDWsfFRp;
    public final LNd998w zPJpxWz;

    public JQAVH(Context context, W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg, RFQ3AA8 rfq3aa8, Executor executor, N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2, N1vNRFSd n1vNRFSd3, com.google.firebase.remoteconfig.internal.RFQ3AA8 rfq3aa9, Bv3FS bv3FS, LNd998w lNd998w, VVpVRy vVpVRy, p431o0.N1vNRFSd n1vNRFSd4) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = w7Cnq5;
        this.qLLw0g = gU39Hcg;
        this.eLbhX59K = rfq3aa8;
        this.zDWsfFRp = executor;
        this.ivfTYNl = n1vNRFSd;
        this.osx7Pl0E = n1vNRFSd2;
        this.dUI84 = n1vNRFSd3;
        this.oZ7qYn = rfq3aa9;
        this.rjljd6i = bv3FS;
        this.zPJpxWz = lNd998w;
        this.q1ORKN = vVpVRy;
        this.uTIfLNK0 = n1vNRFSd4;
    }

    public static List bsO5Vo(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public static /* synthetic */ Void eszJ2B0a(JQAVH jqavh, VI3TfJlk vI3TfJlk) {
        jqavh.zPJpxWz.q1ORKN(vI3TfJlk);
        return null;
    }

    public static /* synthetic */ Task ivfTYNl(final JQAVH jqavh, Task task, Task task2, Task task3) {
        jqavh.getClass();
        if (!task.jAM6dcNA() || task.uYRSwDm() == null) {
            return Lx1jI.osx7Pl0E(Boolean.FALSE);
        }
        AAnYcst aAnYcst = (AAnYcst) task.uYRSwDm();
        return (!task2.jAM6dcNA() || rJCQt16(aAnYcst, (AAnYcst) task2.uYRSwDm())) ? jqavh.osx7Pl0E.rjljd6i(aAnYcst).qLLw0g(jqavh.zDWsfFRp, new a4dh7ol.RFQ3AA8() { // from class: m0.HicDZW
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task4) {
                return Boolean.valueOf(this.eszJ2B0a.jAM6dcNA(task4));
            }
        }) : Lx1jI.osx7Pl0E(Boolean.FALSE);
    }

    public static JQAVH q1ORKN() {
        return uTIfLNK0(W7Cnq5.uYRSwDm());
    }

    public static boolean rJCQt16(AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        return aAnYcst2 == null || !aAnYcst.oZ7qYn().equals(aAnYcst2.oZ7qYn());
    }

    public static JQAVH uTIfLNK0(W7Cnq5 w7Cnq5) {
        return ((JmXmcSi) w7Cnq5.zPJpxWz(JmXmcSi.class)).dUI84();
    }

    public LNd998w dUI84(RFQ3AA8 rfq3aa8) {
        return this.q1ORKN.eszJ2B0a(rfq3aa8);
    }

    public final boolean jAM6dcNA(Task task) {
        if (!task.jAM6dcNA()) {
            return false;
        }
        this.ivfTYNl.zDWsfFRp();
        AAnYcst aAnYcst = (AAnYcst) task.uYRSwDm();
        if (aAnYcst == null) {
            return true;
        }
        sMxPLer(aAnYcst.ivfTYNl());
        this.uTIfLNK0.zDWsfFRp(aAnYcst);
        return true;
    }

    public Gyx10a mTWLV(String str) {
        return this.rjljd6i.rjljd6i(str);
    }

    public void n84TFkA9() {
        this.osx7Pl0E.ivfTYNl();
        this.dUI84.ivfTYNl();
        this.ivfTYNl.ivfTYNl();
    }

    public Task oZ7qYn() {
        return this.oZ7qYn.rjljd6i().oyaOvpOs(RkdvoZ.eszJ2B0a(), new a4dh7ol.GU39Hcg() { // from class: m0.GU39Hcg
            @Override // a4dh7ol.GU39Hcg
            public final Task eszJ2B0a(Object obj) {
                return Lx1jI.osx7Pl0E(null);
            }
        });
    }

    public Task osx7Pl0E() {
        final Task taskIvfTYNl = this.ivfTYNl.ivfTYNl();
        final Task taskIvfTYNl2 = this.osx7Pl0E.ivfTYNl();
        return Lx1jI.qLLw0g(taskIvfTYNl, taskIvfTYNl2).q1ORKN(this.zDWsfFRp, new a4dh7ol.RFQ3AA8() { // from class: m0.W7Cnq5
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task) {
                return JQAVH.ivfTYNl(this.eszJ2B0a, taskIvfTYNl, taskIvfTYNl2, task);
            }
        });
    }

    public void oyaOvpOs(boolean z10) {
        this.q1ORKN.eLbhX59K(z10);
    }

    public SFMiYa qLLw0g() {
        return this.zPJpxWz.eLbhX59K();
    }

    public Task rjljd6i() {
        return oZ7qYn().oyaOvpOs(this.zDWsfFRp, new a4dh7ol.GU39Hcg() { // from class: m0.XbU7b
            @Override // a4dh7ol.GU39Hcg
            public final Task eszJ2B0a(Object obj) {
                return this.eszJ2B0a.osx7Pl0E();
            }
        });
    }

    public Task rtsRj(final VI3TfJlk vI3TfJlk) {
        return Lx1jI.eLbhX59K(this.zDWsfFRp, new Callable() { // from class: m0.N1vNRFSd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return JQAVH.eszJ2B0a(this.njNibPNp, vI3TfJlk);
            }
        });
    }

    public void sMxPLer(JSONArray jSONArray) {
        if (this.eLbhX59K == null) {
            return;
        }
        try {
            this.eLbhX59K.uTIfLNK0(bsO5Vo(jSONArray));
        } catch (MY3jR | JSONException unused) {
        }
    }

    public p431o0.N1vNRFSd uYRSwDm() {
        return this.uTIfLNK0;
    }

    public String yxejkub(String str) {
        return this.rjljd6i.dUI84(str);
    }

    public Map zPJpxWz() {
        return this.rjljd6i.zDWsfFRp();
    }
}
