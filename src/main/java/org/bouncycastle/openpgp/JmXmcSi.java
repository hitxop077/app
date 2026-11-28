package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JmXmcSi implements Iterable {
    public Map njNibPNp = new HashMap();
    public List vo5p9AUA = new ArrayList();

    public JmXmcSi(InputStream inputStream, Es.MY3jR mY3jR) throws XbU7b, IOException {
        VVpVRy vVpVRy = new VVpVRy(inputStream, mY3jR);
        while (true) {
            Object objAXYSYCVY = vVpVRy.aXYSYCVY();
            if (objAXYSYCVY == null) {
                return;
            }
            if (!(objAXYSYCVY instanceof AXWzg4r)) {
                throw new XbU7b(objAXYSYCVY.getClass().getName() + " found where PGPPublicKeyRing expected");
            }
            AXWzg4r aXWzg4r = (AXWzg4r) objAXYSYCVY;
            Long l10 = new Long(aXWzg4r.dUI84().aXYSYCVY());
            this.njNibPNp.put(l10, aXWzg4r);
            this.vo5p9AUA.add(l10);
        }
    }

    public boolean aXYSYCVY(long j10) {
        return zDWsfFRp(j10) != null;
    }

    public Iterator eLbhX59K() {
        return this.njNibPNp.values().iterator();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.njNibPNp.values().iterator();
    }

    public NUIvmoc zDWsfFRp(long j10) {
        Iterator itELbhX59K = eLbhX59K();
        while (itELbhX59K.hasNext()) {
            NUIvmoc nUIvmocQLLw0g = ((AXWzg4r) itELbhX59K.next()).qLLw0g(j10);
            if (nUIvmocQLLw0g != null) {
                return nUIvmocQLLw0g;
            }
        }
        return null;
    }
}
