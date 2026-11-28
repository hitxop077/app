package v0psww2a;

import androidx.camera.camera2.internal.compat.CWlPQz9u;
import androidx.camera.camera2.internal.compat.GU39Hcg;
import androidx.camera.core.impl.Db8eU7XV;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nuw20tz.AXWzg4r;
import nuw20tz.BcXKTU;
import nuw20tz.ROakya;
import w1kfa9.UhFXwfhx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements ctc37xy.MY3jR {
    public final CWlPQz9u aXYSYCVY;
    public final Object eszJ2B0a = new Object();
    public Map zDWsfFRp = new HashMap();
    public Set ivfTYNl = new HashSet();
    public List osx7Pl0E = new ArrayList();
    public int dUI84 = 0;
    public final List eLbhX59K = new ArrayList();

    public MY3jR(CWlPQz9u cWlPQz9u) {
        this.aXYSYCVY = cWlPQz9u;
        try {
            eLbhX59K(Arrays.asList(cWlPQz9u.zDWsfFRp()));
        } catch (GU39Hcg | Db8eU7XV e10) {
            BcXKTU.zDWsfFRp("Camera2CameraCoordinator", "Failed to get concurrent camera ids", e10);
        }
    }

    @Override // ctc37xy.MY3jR
    public int dUI84() {
        int i10;
        synchronized (this.eszJ2B0a) {
            i10 = this.dUI84;
        }
        return i10;
    }

    @Override // androidx.camera.core.impl.HUx1xD
    public void eLbhX59K(List list) throws Db8eU7XV {
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        try {
            for (Set set : this.aXYSYCVY.ivfTYNl()) {
                if (list.containsAll(set)) {
                    ArrayList arrayList = new ArrayList(set);
                    if (arrayList.size() >= 2) {
                        String str = (String) arrayList.get(0);
                        String str2 = (String) arrayList.get(1);
                        try {
                            if (UhFXwfhx.eszJ2B0a(this.aXYSYCVY, str) && UhFXwfhx.eszJ2B0a(this.aXYSYCVY, str2)) {
                                hashSet.add(new HashSet(Arrays.asList(str, str2)));
                                if (!map.containsKey(str)) {
                                    map.put(str, new ArrayList());
                                }
                                ((List) map.get(str)).add(str2);
                                if (!map.containsKey(str2)) {
                                    map.put(str2, new ArrayList());
                                }
                                ((List) map.get(str2)).add(str);
                            }
                        } catch (ROakya unused) {
                            BcXKTU.eszJ2B0a("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str + ") is not backward compatible");
                        }
                    }
                }
            }
            synchronized (this.eszJ2B0a) {
                this.zDWsfFRp = map;
                this.ivfTYNl = hashSet;
                BcXKTU.eszJ2B0a("Camera2CameraCoordinator", "Updated concurrent camera map: " + this.zDWsfFRp);
            }
        } catch (GU39Hcg e10) {
            throw new Db8eU7XV("Failed to retrieve concurrent camera id info.", e10);
        }
    }

    @Override // ctc37xy.MY3jR
    public void ivfTYNl(ctc37xy.MY3jR.InterfaceC1306MY3jR interfaceC1306MY3jR) {
        synchronized (this.eszJ2B0a) {
            this.eLbhX59K.add(interfaceC1306MY3jR);
        }
    }

    @Override // ctc37xy.MY3jR
    public void oZ7qYn(int i10) {
        synchronized (this.eszJ2B0a) {
            try {
                int i11 = this.dUI84;
                if (i10 == i11) {
                    return;
                }
                this.dUI84 = i10;
                ArrayList arrayList = new ArrayList(this.eLbhX59K);
                if (i11 == 2 && i10 != 2) {
                    this.osx7Pl0E.clear();
                }
                rjljd6i(arrayList, i11, i10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ctc37xy.MY3jR
    public String osx7Pl0E(String str) {
        synchronized (this.eszJ2B0a) {
            try {
                if (!this.zDWsfFRp.containsKey(str)) {
                    return null;
                }
                List<String> list = (List) this.zDWsfFRp.get(str);
                if (list == null) {
                    return null;
                }
                for (String str2 : list) {
                    Iterator it2 = this.osx7Pl0E.iterator();
                    while (it2.hasNext()) {
                        if (str2.equals(oyh4h.GU39Hcg.eszJ2B0a((AXWzg4r) it2.next()).aXYSYCVY())) {
                            return str2;
                        }
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void rjljd6i(List list, int i10, int i11) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((ctc37xy.MY3jR.InterfaceC1306MY3jR) it2.next()).eszJ2B0a(i10, i11);
        }
    }

    @Override // ctc37xy.MY3jR
    public void shutdown() {
        synchronized (this.eszJ2B0a) {
            this.eLbhX59K.clear();
            this.zDWsfFRp.clear();
            this.osx7Pl0E.clear();
            this.ivfTYNl.clear();
            this.dUI84 = 0;
        }
    }
}
