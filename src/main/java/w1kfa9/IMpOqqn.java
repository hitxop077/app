package w1kfa9;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn implements androidx.camera.core.impl.I1KGSb0S {
    public final ctc37xy.MY3jR aXYSYCVY;
    public final long dUI84;
    public final androidx.camera.core.impl.B7egvu eLbhX59K;
    public final Context eszJ2B0a;
    public final androidx.camera.camera2.internal.compat.CWlPQz9u ivfTYNl;
    public final O4Wup9pT osx7Pl0E;
    public final nuw20tz.JmXmcSi q1ORKN;
    public final CadWAic qLLw0g;
    public final o6e1e5.VVpVRy rjljd6i;
    public final androidx.camera.core.impl.DrXCNOo9 zDWsfFRp;
    public final nuw20tz.ZKBAd zPJpxWz;
    public final Map oZ7qYn = new HashMap();
    public final Object uTIfLNK0 = new Object();
    public List uYRSwDm = new ArrayList();

    public IMpOqqn(Context context, androidx.camera.core.impl.B7egvu b7egvu, nuw20tz.JmXmcSi jmXmcSi, long j10, nuw20tz.ZKBAd zKBAd, o6e1e5.VVpVRy vVpVRy) throws nuw20tz.ROakya {
        this.eszJ2B0a = context;
        this.eLbhX59K = b7egvu;
        androidx.camera.camera2.internal.compat.CWlPQz9u cWlPQz9uAXYSYCVY = androidx.camera.camera2.internal.compat.CWlPQz9u.aXYSYCVY(context, b7egvu.eLbhX59K());
        this.ivfTYNl = cWlPQz9uAXYSYCVY;
        this.osx7Pl0E = O4Wup9pT.eLbhX59K(context);
        v0psww2a.MY3jR mY3jR = new v0psww2a.MY3jR(cWlPQz9uAXYSYCVY);
        this.aXYSYCVY = mY3jR;
        androidx.camera.core.impl.DrXCNOo9 drXCNOo9 = new androidx.camera.core.impl.DrXCNOo9(mY3jR, 1);
        this.zDWsfFRp = drXCNOo9;
        mY3jR.ivfTYNl(drXCNOo9);
        this.dUI84 = j10;
        this.rjljd6i = vVpVRy;
        this.zPJpxWz = zKBAd;
        this.q1ORKN = jmXmcSi;
        try {
            List listAsList = Arrays.asList(cWlPQz9uAXYSYCVY.zDWsfFRp());
            this.qLLw0g = new CadWAic(listAsList, cWlPQz9uAXYSYCVY, b7egvu.aXYSYCVY());
            osx7Pl0E(listAsList);
        } catch (androidx.camera.camera2.internal.compat.GU39Hcg e10) {
            throw new nuw20tz.ROakya(S104V.eszJ2B0a(e10));
        }
    }

    @Override // androidx.camera.core.impl.I1KGSb0S
    public androidx.camera.core.impl.QChIE25g aXYSYCVY(String str) {
        synchronized (this.uTIfLNK0) {
            if (!this.uYRSwDm.contains(str)) {
                throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
            }
        }
        return new Kuh1mAB7(this.eszJ2B0a, this.ivfTYNl, str, oZ7qYn(str), this.aXYSYCVY, this.zDWsfFRp, this.eLbhX59K.aXYSYCVY(), this.eLbhX59K.eLbhX59K(), this.osx7Pl0E, this.dUI84, this.zPJpxWz);
    }

    public final List dUI84(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str.equals("0") || str.equals("1")) {
                arrayList.add(str);
            } else if (UhFXwfhx.eszJ2B0a(this.ivfTYNl, str)) {
                arrayList.add(str);
            } else {
                nuw20tz.BcXKTU.eszJ2B0a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    @Override // androidx.camera.core.impl.I1KGSb0S
    public androidx.camera.core.impl.Sk4GIh eLbhX59K() {
        return this.qLLw0g;
    }

    @Override // androidx.camera.core.impl.I1KGSb0S
    public ctc37xy.MY3jR ivfTYNl() {
        return this.aXYSYCVY;
    }

    public VX4rr oZ7qYn(String str) throws nuw20tz.XR9Xco {
        try {
            VX4rr vX4rr = (VX4rr) this.oZ7qYn.get(str);
            if (vX4rr != null) {
                return vX4rr;
            }
            VX4rr vX4rr2 = new VX4rr(str, this.ivfTYNl, this.rjljd6i);
            this.oZ7qYn.put(str, vX4rr2);
            return vX4rr2;
        } catch (androidx.camera.camera2.internal.compat.GU39Hcg e10) {
            throw S104V.eszJ2B0a(e10);
        }
    }

    @Override // androidx.camera.core.impl.O0DWnU
    public void osx7Pl0E(List list) {
        List listDUI84 = dUI84(OTtpwH.aXYSYCVY(this, this.q1ORKN, new ArrayList(list)));
        synchronized (this.uTIfLNK0) {
            try {
                if (this.uYRSwDm.equals(listDUI84)) {
                    return;
                }
                nuw20tz.BcXKTU.eszJ2B0a("Camera2CameraFactory", "Updated available camera list: " + this.uYRSwDm + " -> " + listDUI84);
                this.uYRSwDm = listDUI84;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.I1KGSb0S
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public androidx.camera.camera2.internal.compat.CWlPQz9u eszJ2B0a() {
        return this.ivfTYNl;
    }

    @Override // androidx.camera.core.impl.I1KGSb0S
    public void shutdown() {
        this.aXYSYCVY.shutdown();
        this.qLLw0g.dUI84();
    }

    @Override // androidx.camera.core.impl.I1KGSb0S
    public Set zDWsfFRp() {
        LinkedHashSet linkedHashSet;
        synchronized (this.uTIfLNK0) {
            linkedHashSet = new LinkedHashSet(this.uYRSwDm);
        }
        return linkedHashSet;
    }
}
