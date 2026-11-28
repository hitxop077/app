package a9xhjro;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ extends AXWzg4r {
    public final /* synthetic */ AliKj1I gmzPK;
    public final /* synthetic */ IBinder vo5p9AUA;

    public RkdvoZ(AliKj1I aliKj1I, IBinder iBinder) {
        this.gmzPK = aliKj1I;
        this.vo5p9AUA = iBinder;
    }

    @Override // a9xhjro.AXWzg4r
    public final void eszJ2B0a() {
        this.gmzPK.njNibPNp.uTIfLNK0 = Lx1jI.ouycaSm(this.vo5p9AUA);
        ItX6BnZf.rJCQt16(this.gmzPK.njNibPNp);
        this.gmzPK.njNibPNp.dUI84 = false;
        Iterator it2 = this.gmzPK.njNibPNp.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        this.gmzPK.njNibPNp.zDWsfFRp.clear();
    }
}
