package p459p;

import a4dh7ol.Lx1jI;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.appindexing.internal.zzc;
import p399n.MY3jR;
import p399n.N1vNRFSd;
import p399n.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi extends W7Cnq5 {
    public final O5Z56VT6 aXYSYCVY;

    public JmXmcSi(Context context) {
        this.aXYSYCVY = new O5Z56VT6(context);
    }

    @Override // p399n.W7Cnq5
    public final Task eLbhX59K(MY3jR mY3jR) {
        return zDWsfFRp(1, mY3jR);
    }

    @Override // p399n.W7Cnq5
    public final Task eszJ2B0a(MY3jR mY3jR) {
        return zDWsfFRp(2, mY3jR);
    }

    public final Task zDWsfFRp(int i10, MY3jR mY3jR) {
        zzc[] zzcVarArr = new zzc[1];
        if (mY3jR != null) {
            if (!(mY3jR instanceof zzc)) {
                return Lx1jI.ivfTYNl(new N1vNRFSd("Custom Action objects are not allowed. Please use the 'Actions' or 'ActionBuilder' class for creating Action objects."));
            }
            zzc zzcVar = (zzc) mY3jR;
            zzcVarArr[0] = zzcVar;
            zzcVar.qLLw0g().qLLw0g(i10);
        }
        return this.aXYSYCVY.oyaOvpOs(new NUIvmoc(this, zzcVarArr));
    }
}
