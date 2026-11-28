package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AL02fFI implements HUx1xD {
    public androidx.concurrent.futures.RFQ3AA8.MY3jR ivfTYNl;
    public I1KGSb0S osx7Pl0E;
    public kh5243.N1vNRFSd zDWsfFRp;
    public final Object eszJ2B0a = new Object();
    public final Map aXYSYCVY = new LinkedHashMap();
    public final Set eLbhX59K = new HashSet();

    public static /* synthetic */ void rjljd6i(AL02fFI aL02fFI, QChIE25g qChIE25g) {
        synchronized (aL02fFI.eszJ2B0a) {
            try {
                aL02fFI.eLbhX59K.remove(qChIE25g);
                if (aL02fFI.eLbhX59K.isEmpty()) {
                    wodoxfe.HicDZW.dUI84(aL02fFI.ivfTYNl);
                    aL02fFI.ivfTYNl.eLbhX59K(null);
                    aL02fFI.ivfTYNl = null;
                    aL02fFI.zDWsfFRp = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ Object zPJpxWz(AL02fFI aL02fFI, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        synchronized (aL02fFI.eszJ2B0a) {
            aL02fFI.ivfTYNl = mY3jR;
        }
        return "CameraRepository-deinit";
    }

    @Override // androidx.camera.core.impl.HUx1xD
    public void eLbhX59K(List list) throws Db8eU7XV {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.eszJ2B0a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.aXYSYCVY.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, this.osx7Pl0E.aXYSYCVY(str));
            }
            synchronized (this.eszJ2B0a) {
                try {
                    HashSet hashSet2 = new HashSet(this.aXYSYCVY.keySet());
                    hashSet2.removeAll(list);
                    ArrayList<QChIE25g> arrayList = new ArrayList();
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add((QChIE25g) this.aXYSYCVY.get((String) it2.next()));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        String str2 = (String) it3.next();
                        if (this.aXYSYCVY.containsKey(str2)) {
                            linkedHashMap.put(str2, (QChIE25g) this.aXYSYCVY.get(str2));
                        } else {
                            linkedHashMap.put(str2, (QChIE25g) map.get(str2));
                        }
                    }
                    this.aXYSYCVY.clear();
                    this.aXYSYCVY.putAll(linkedHashMap);
                    for (QChIE25g qChIE25g : arrayList) {
                        if (qChIE25g != null) {
                            qChIE25g.rjljd6i();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (nuw20tz.XR9Xco e10) {
            throw new Db8eU7XV("Failed to create CameraInternal", e10);
        }
    }

    public QChIE25g q1ORKN(String str) {
        QChIE25g qChIE25g;
        synchronized (this.eszJ2B0a) {
            try {
                qChIE25g = (QChIE25g) this.aXYSYCVY.get(str);
                if (qChIE25g == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return qChIE25g;
    }

    public kh5243.N1vNRFSd qLLw0g() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.aXYSYCVY.isEmpty()) {
                    kh5243.N1vNRFSd n1vNRFSdMTWLV = this.zDWsfFRp;
                    if (n1vNRFSdMTWLV == null) {
                        n1vNRFSdMTWLV = z4yzqcs.SFMiYa.mTWLV(null);
                    }
                    return n1vNRFSdMTWLV;
                }
                kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = this.zDWsfFRp;
                if (n1vNRFSdEszJ2B0a == null) {
                    n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.camera.core.impl.ZTkvew3
                        @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                        public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                            return AL02fFI.zPJpxWz(this.eszJ2B0a, mY3jR);
                        }
                    });
                    this.zDWsfFRp = n1vNRFSdEszJ2B0a;
                }
                this.eLbhX59K.addAll(this.aXYSYCVY.values());
                for (final QChIE25g qChIE25g : this.aXYSYCVY.values()) {
                    qChIE25g.release().yxejkub(new Runnable() { // from class: androidx.camera.core.impl.ZQB7k
                        @Override // java.lang.Runnable
                        public final void run() {
                            AL02fFI.rjljd6i(this.njNibPNp, qChIE25g);
                        }
                    }, dqrdahh.MY3jR.eszJ2B0a());
                }
                this.aXYSYCVY.clear();
                return n1vNRFSdEszJ2B0a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public LinkedHashSet uTIfLNK0() {
        LinkedHashSet linkedHashSet;
        synchronized (this.eszJ2B0a) {
            linkedHashSet = new LinkedHashSet(this.aXYSYCVY.values());
        }
        return linkedHashSet;
    }

    public void uYRSwDm(I1KGSb0S i1KGSb0S) {
        this.osx7Pl0E = i1KGSb0S;
        synchronized (this.eszJ2B0a) {
            try {
                for (String str : i1KGSb0S.zDWsfFRp()) {
                    nuw20tz.BcXKTU.eszJ2B0a("CameraRepository", "Added camera: " + str);
                    QChIE25g qChIE25g = (QChIE25g) this.aXYSYCVY.put(str, i1KGSb0S.aXYSYCVY(str));
                    if (qChIE25g != null) {
                        qChIE25g.release();
                    }
                }
            } catch (nuw20tz.XR9Xco e10) {
                throw new nuw20tz.ROakya(e10);
            }
        }
    }
}
