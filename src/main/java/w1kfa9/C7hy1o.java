package w1kfa9;

import android.content.Context;
import android.media.CamcorderProfile;
import android.os.Build;
import android.util.Size;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class C7hy1o implements androidx.camera.core.impl.RNKsLmd {
    public final Map aXYSYCVY;
    public final W7Cnq5 eLbhX59K;
    public final Object eszJ2B0a;
    public final Context ivfTYNl;
    public final androidx.camera.camera2.internal.compat.CWlPQz9u zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements W7Cnq5 {
        @Override // w1kfa9.W7Cnq5
        public boolean aXYSYCVY(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }

        @Override // w1kfa9.W7Cnq5
        public CamcorderProfile eszJ2B0a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }
    }

    public C7hy1o(Context context, Object obj, Set set) {
        this(context, new MY3jR(), obj, set);
    }

    @Override // androidx.camera.core.impl.HUx1xD
    public void eLbhX59K(List list) throws androidx.camera.core.impl.Db8eU7XV {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.eszJ2B0a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.aXYSYCVY.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, rjljd6i(str));
            }
            synchronized (this.eszJ2B0a) {
                try {
                    HashMap map2 = new HashMap();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        if (this.aXYSYCVY.containsKey(str2)) {
                            map2.put(str2, (JYfojWs) this.aXYSYCVY.get(str2));
                        } else {
                            map2.put(str2, (JYfojWs) map.get(str2));
                        }
                    }
                    this.aXYSYCVY.clear();
                    this.aXYSYCVY.putAll(map2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (RuntimeException | nuw20tz.XR9Xco e10) {
            throw new androidx.camera.core.impl.Db8eU7XV("Failed to create SupportedSurfaceCombination", e10);
        }
    }

    @Override // androidx.camera.core.impl.RNKsLmd
    public androidx.camera.core.impl.S9Hj6Bxi eszJ2B0a(int i10, String str, int i11, Size size, androidx.camera.core.impl.PxxW8Q1 pxxW8Q1) {
        JYfojWs jYfojWs = (JYfojWs) this.aXYSYCVY.get(str);
        wodoxfe.HicDZW.aXYSYCVY(jYfojWs != null, "No such camera id in supported combination list: " + str);
        return jYfojWs.akPTh9t(i10, i11, size, pxxW8Q1);
    }

    public final JYfojWs rjljd6i(String str) {
        knkelhif.MY3jR xR9Xco = knkelhif.MY3jR.aXYSYCVY;
        if (Build.VERSION.SDK_INT >= 35) {
            xR9Xco = new n0wir8t.XR9Xco(this.ivfTYNl, str, this.zDWsfFRp);
        }
        return new JYfojWs(this.ivfTYNl, str, this.zDWsfFRp, this.eLbhX59K, xR9Xco);
    }

    @Override // androidx.camera.core.impl.RNKsLmd
    public androidx.camera.core.impl.SvaBAkIt zDWsfFRp(int i10, String str, List list, Map map, boolean z10, boolean z11, boolean z12, boolean z13) {
        wodoxfe.HicDZW.aXYSYCVY(!map.isEmpty(), "No new use cases to be bound.");
        JYfojWs jYfojWs = (JYfojWs) this.aXYSYCVY.get(str);
        wodoxfe.HicDZW.aXYSYCVY(jYfojWs != null, "No such camera id in supported combination list: " + str);
        return jYfojWs.f4bPf(i10, list, map, z10, z11, z12, z13);
    }

    public C7hy1o(Context context, W7Cnq5 w7Cnq5, Object obj, Set set) throws nuw20tz.XR9Xco {
        this.eszJ2B0a = new Object();
        this.aXYSYCVY = new HashMap();
        wodoxfe.HicDZW.dUI84(w7Cnq5);
        this.eLbhX59K = w7Cnq5;
        this.ivfTYNl = context;
        if (obj instanceof androidx.camera.camera2.internal.compat.CWlPQz9u) {
            this.zDWsfFRp = (androidx.camera.camera2.internal.compat.CWlPQz9u) obj;
        } else {
            this.zDWsfFRp = androidx.camera.camera2.internal.compat.CWlPQz9u.eszJ2B0a(context);
        }
        try {
            eLbhX59K(new ArrayList(set));
        } catch (androidx.camera.core.impl.Db8eU7XV e10) {
            if (!(e10.getCause() instanceof nuw20tz.XR9Xco)) {
                throw new nuw20tz.XR9Xco(3, e10);
            }
            throw ((nuw20tz.XR9Xco) e10.getCause());
        }
    }
}
