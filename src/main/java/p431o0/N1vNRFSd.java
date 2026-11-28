package p431o0;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.AAnYcst;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p369m0.Bv3FS;
import p490q0.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public MY3jR aXYSYCVY;
    public Executor eLbhX59K;
    public p400n0.N1vNRFSd eszJ2B0a;
    public Set zDWsfFRp = Collections.newSetFromMap(new ConcurrentHashMap());

    public N1vNRFSd(p400n0.N1vNRFSd n1vNRFSd, MY3jR mY3jR, Executor executor) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = executor;
    }

    public static /* synthetic */ void eszJ2B0a(N1vNRFSd n1vNRFSd, Task task, final XbU7b xbU7b, AAnYcst aAnYcst) {
        n1vNRFSd.getClass();
        try {
            AAnYcst aAnYcst2 = (AAnYcst) task.uYRSwDm();
            if (aAnYcst2 != null) {
                final p490q0.N1vNRFSd n1vNRFSdAXYSYCVY = n1vNRFSd.aXYSYCVY.aXYSYCVY(aAnYcst2);
                n1vNRFSd.eLbhX59K.execute(new Runnable() { // from class: o0.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        xbU7b.eszJ2B0a(n1vNRFSdAXYSYCVY);
                    }
                });
            }
        } catch (Bv3FS unused) {
        }
    }

    public void ivfTYNl(final XbU7b xbU7b) {
        this.zDWsfFRp.add(xbU7b);
        final Task taskIvfTYNl = this.eszJ2B0a.ivfTYNl();
        taskIvfTYNl.rjljd6i(this.eLbhX59K, new OnSuccessListener() { // from class: o0.AAnYcst
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                N1vNRFSd.eszJ2B0a(this.eszJ2B0a, taskIvfTYNl, xbU7b, (com.google.firebase.remoteconfig.internal.AAnYcst) obj);
            }
        });
    }

    public void zDWsfFRp(AAnYcst aAnYcst) {
        try {
            final p490q0.N1vNRFSd n1vNRFSdAXYSYCVY = this.aXYSYCVY.aXYSYCVY(aAnYcst);
            for (final XbU7b xbU7b : this.zDWsfFRp) {
                this.eLbhX59K.execute(new Runnable() { // from class: o0.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        xbU7b.eszJ2B0a(n1vNRFSdAXYSYCVY);
                    }
                });
            }
        } catch (Bv3FS unused) {
        }
    }
}
