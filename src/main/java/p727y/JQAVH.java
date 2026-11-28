package p727y;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p579t.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JQAVH {
    public final int aXYSYCVY;
    public final List eszJ2B0a = new ArrayList();

    public JQAVH(int i10) {
        this.aXYSYCVY = i10;
    }

    public synchronized List aXYSYCVY() {
        return Collections.unmodifiableList(new ArrayList(this.eszJ2B0a));
    }

    public synchronized boolean eLbhX59K(List list) {
        this.eszJ2B0a.clear();
        if (list.size() <= this.aXYSYCVY) {
            return this.eszJ2B0a.addAll(list);
        }
        W7Cnq5.osx7Pl0E().qLLw0g("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.aXYSYCVY);
        return this.eszJ2B0a.addAll(list.subList(0, this.aXYSYCVY));
    }

    public List eszJ2B0a() {
        List listAXYSYCVY = aXYSYCVY();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < listAXYSYCVY.size(); i10++) {
            arrayList.add(((HicDZW) listAXYSYCVY.get(i10)).oZ7qYn());
        }
        return arrayList;
    }
}
