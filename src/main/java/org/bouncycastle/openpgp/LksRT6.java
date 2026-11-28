package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class LksRT6 implements Iterable {
    public Map njNibPNp = new HashMap();
    public List vo5p9AUA = new ArrayList();

    public LksRT6(InputStream inputStream, Es.MY3jR mY3jR) throws XbU7b, IOException {
        VVpVRy vVpVRy = new VVpVRy(inputStream, mY3jR);
        while (true) {
            Object objAXYSYCVY = vVpVRy.aXYSYCVY();
            if (objAXYSYCVY == null) {
                return;
            }
            if (!(objAXYSYCVY instanceof H8UuVVi)) {
                throw new XbU7b(objAXYSYCVY.getClass().getName() + " found where PGPSecretKeyRing expected");
            }
            H8UuVVi h8UuVVi = (H8UuVVi) objAXYSYCVY;
            Long l10 = new Long(h8UuVVi.dUI84().aXYSYCVY());
            this.njNibPNp.put(l10, h8UuVVi);
            this.vo5p9AUA.add(l10);
        }
    }

    public Iterator aXYSYCVY() {
        return this.njNibPNp.values().iterator();
    }

    public XR9Xco eLbhX59K(long j10) {
        Iterator itAXYSYCVY = aXYSYCVY();
        while (itAXYSYCVY.hasNext()) {
            XR9Xco xR9XcoQLLw0g = ((H8UuVVi) itAXYSYCVY.next()).qLLw0g(j10);
            if (xR9XcoQLLw0g != null) {
                return xR9XcoQLLw0g;
            }
        }
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.njNibPNp.values().iterator();
    }
}
