package coil3.network;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY(VI3TfJlk vI3TfJlk, p090cr.XbU7b xbU7b) {
        xbU7b.cNOKsX(vI3TfJlk.zDWsfFRp()).bJd1xA(10);
        xbU7b.cNOKsX(vI3TfJlk.osx7Pl0E()).bJd1xA(10);
        xbU7b.cNOKsX(vI3TfJlk.dUI84()).bJd1xA(10);
        Set<Map.Entry> setEntrySet = vI3TfJlk.ivfTYNl().aXYSYCVY().entrySet();
        Iterator it2 = setEntrySet.iterator();
        int size = 0;
        while (it2.hasNext()) {
            size += ((List) ((Map.Entry) it2.next()).getValue()).size();
        }
        xbU7b.cNOKsX(size).bJd1xA(10);
        for (Map.Entry entry : setEntrySet) {
            Iterator it3 = ((List) entry.getValue()).iterator();
            while (it3.hasNext()) {
                xbU7b.p5ixf7A((String) entry.getKey()).p5ixf7A(p497q7.SFMiYa.COLON).p5ixf7A((String) it3.next()).bJd1xA(10);
            }
        }
    }

    public final VI3TfJlk eszJ2B0a(p090cr.W7Cnq5 w7Cnq5) {
        int i10 = Integer.parseInt(w7Cnq5.lAA5v0F());
        long j10 = Long.parseLong(w7Cnq5.lAA5v0F());
        long j11 = Long.parseLong(w7Cnq5.lAA5v0F());
        VVpVRy.MY3jR mY3jR = new VVpVRy.MY3jR();
        int i11 = Integer.parseInt(w7Cnq5.lAA5v0F());
        for (int i12 = 0; i12 < i11; i12++) {
            coil3.network.internal.N1vNRFSd.aXYSYCVY(mY3jR, w7Cnq5.lAA5v0F());
        }
        return new VI3TfJlk(i10, j10, j11, mY3jR.aXYSYCVY(), null, null, 48, null);
    }
}
