package arfdww15;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends OhhnIqrf {
    public final /* synthetic */ XbU7b gmzPK;
    public final /* synthetic */ IBinder vo5p9AUA;

    public RFQ3AA8(XbU7b xbU7b, IBinder iBinder) {
        this.gmzPK = xbU7b;
        this.vo5p9AUA = iBinder;
    }

    @Override // arfdww15.OhhnIqrf
    public final void eLbhX59K() {
        this.gmzPK.njNibPNp.uTIfLNK0 = UvR31Td.ouycaSm(this.vo5p9AUA);
        W7Cnq5.rJCQt16(this.gmzPK.njNibPNp);
        this.gmzPK.njNibPNp.dUI84 = false;
        Iterator it2 = this.gmzPK.njNibPNp.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        this.gmzPK.njNibPNp.zDWsfFRp.clear();
    }
}
