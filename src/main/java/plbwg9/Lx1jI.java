package plbwg9;

import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.LksRT6;
import androidx.lifecycle.RkdvoZ;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements JQAVH, LksRT6 {
    public final Set njNibPNp = new HashSet();
    public final androidx.lifecycle.VI3TfJlk vo5p9AUA;

    public Lx1jI(androidx.lifecycle.VI3TfJlk vI3TfJlk) {
        this.vo5p9AUA = vI3TfJlk;
        vI3TfJlk.eszJ2B0a(this);
    }

    @Override // plbwg9.JQAVH
    public void aXYSYCVY(Bv3FS bv3FS) {
        this.njNibPNp.add(bv3FS);
        if (this.vo5p9AUA.aXYSYCVY() == androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
            bv3FS.onDestroy();
        } else if (this.vo5p9AUA.aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED)) {
            bv3FS.onStart();
        } else {
            bv3FS.onStop();
        }
    }

    @Override // plbwg9.JQAVH
    public void eszJ2B0a(Bv3FS bv3FS) {
        this.njNibPNp.remove(bv3FS);
    }

    @I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY)
    public void onDestroy(RkdvoZ rkdvoZ) {
        Iterator it2 = wjvz9nzo.Bv3FS.qLLw0g(this.njNibPNp).iterator();
        while (it2.hasNext()) {
            ((Bv3FS) it2.next()).onDestroy();
        }
        rkdvoZ.getLifecycle().zDWsfFRp(this);
    }

    @I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_START)
    public void onStart(RkdvoZ rkdvoZ) {
        Iterator it2 = wjvz9nzo.Bv3FS.qLLw0g(this.njNibPNp).iterator();
        while (it2.hasNext()) {
            ((Bv3FS) it2.next()).onStart();
        }
    }

    @I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP)
    public void onStop(RkdvoZ rkdvoZ) {
        Iterator it2 = wjvz9nzo.Bv3FS.qLLw0g(this.njNibPNp).iterator();
        while (it2.hasNext()) {
            ((Bv3FS) it2.next()).onStop();
        }
    }
}
