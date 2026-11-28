package b8fb4bsn;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends JQAVH {
    public final /* synthetic */ O5Z56VT6 gmzPK;
    public final /* synthetic */ IBinder vo5p9AUA;

    public VI3TfJlk(O5Z56VT6 o5z56vt6, IBinder iBinder) {
        this.gmzPK = o5z56vt6;
        this.vo5p9AUA = iBinder;
    }

    @Override // b8fb4bsn.JQAVH
    public final void eszJ2B0a() {
        this.gmzPK.njNibPNp.uTIfLNK0 = N1vNRFSd.ouycaSm(this.vo5p9AUA);
        AXWzg4r.uYRSwDm(this.gmzPK.njNibPNp);
        this.gmzPK.njNibPNp.dUI84 = false;
        Iterator it2 = this.gmzPK.njNibPNp.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        this.gmzPK.njNibPNp.zDWsfFRp.clear();
    }
}
