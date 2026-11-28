package plbwg9;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 implements Bv3FS {
    public final Set njNibPNp = Collections.newSetFromMap(new WeakHashMap());

    public List aXYSYCVY() {
        return wjvz9nzo.Bv3FS.qLLw0g(this.njNibPNp);
    }

    public void eLbhX59K(as0iydu.JQAVH jqavh) {
        this.njNibPNp.add(jqavh);
    }

    public void eszJ2B0a() {
        this.njNibPNp.clear();
    }

    @Override // plbwg9.Bv3FS
    public void onDestroy() {
        Iterator it2 = wjvz9nzo.Bv3FS.qLLw0g(this.njNibPNp).iterator();
        while (it2.hasNext()) {
            ((as0iydu.JQAVH) it2.next()).onDestroy();
        }
    }

    @Override // plbwg9.Bv3FS
    public void onStart() {
        Iterator it2 = wjvz9nzo.Bv3FS.qLLw0g(this.njNibPNp).iterator();
        while (it2.hasNext()) {
            ((as0iydu.JQAVH) it2.next()).onStart();
        }
    }

    @Override // plbwg9.Bv3FS
    public void onStop() {
        Iterator it2 = wjvz9nzo.Bv3FS.qLLw0g(this.njNibPNp).iterator();
        while (it2.hasNext()) {
            ((as0iydu.JQAVH) it2.next()).onStop();
        }
    }

    public void zDWsfFRp(as0iydu.JQAVH jqavh) {
        this.njNibPNp.remove(jqavh);
    }
}
