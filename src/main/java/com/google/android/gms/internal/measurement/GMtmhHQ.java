package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GMtmhHQ {
    public Map eszJ2B0a = new HashMap();
    public FsJiNjAN aXYSYCVY = new FsJiNjAN();

    public GMtmhHQ() {
        aXYSYCVY(new LksRT6());
        aXYSYCVY(new ItX6BnZf());
        aXYSYCVY(new ZKBAd());
        aXYSYCVY(new RNKsLmd());
        aXYSYCVY(new UjGBKKw());
        aXYSYCVY(new CWlPQz9u());
        aXYSYCVY(new ZTkvew3());
    }

    public final void aXYSYCVY(IMpOqqn iMpOqqn) {
        Iterator it2 = iMpOqqn.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            this.eszJ2B0a.put(((AL02fFI) it2.next()).toString(), iMpOqqn);
        }
    }

    public final O5Z56VT6 eszJ2B0a(ZSCv5 zSCv5, O5Z56VT6 o5z56vt6) {
        NkLCk.aXYSYCVY(zSCv5);
        if (!(o5z56vt6 instanceof Jg4Z0Io9)) {
            return o5z56vt6;
        }
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) o5z56vt6;
        ArrayList arrayListDUI84 = jg4Z0Io9.dUI84();
        String strOsx7Pl0E = jg4Z0Io9.osx7Pl0E();
        return (this.eszJ2B0a.containsKey(strOsx7Pl0E) ? (IMpOqqn) this.eszJ2B0a.get(strOsx7Pl0E) : this.aXYSYCVY).aXYSYCVY(strOsx7Pl0E, zSCv5, arrayListDUI84);
    }
}
