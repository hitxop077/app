package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HTDmd implements nuw20tz.NUIvmoc {
    public final int aXYSYCVY;

    public HTDmd(int i10) {
        this.aXYSYCVY = i10;
    }

    @Override // nuw20tz.NUIvmoc
    public List aXYSYCVY(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            nuw20tz.AXWzg4r aXWzg4r = (nuw20tz.AXWzg4r) it2.next();
            wodoxfe.HicDZW.aXYSYCVY(aXWzg4r instanceof UjGBKKw, "The camera info doesn't contain internal implementation.");
            if (aXWzg4r.eszJ2B0a() == this.aXYSYCVY) {
                arrayList.add(aXWzg4r);
            }
        }
        return arrayList;
    }

    public int eLbhX59K() {
        return this.aXYSYCVY;
    }
}
