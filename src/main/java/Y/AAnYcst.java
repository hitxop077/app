package Y;

import android.content.Context;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.SessionManager;
import java.util.concurrent.Executor;
import p183g.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst {
    public AAnYcst(p183g.W7Cnq5 w7Cnq5, Gyx10a gyx10a, Executor executor) {
        Context contextQ1ORKN = w7Cnq5.q1ORKN();
        p004a0.MY3jR.dUI84().aNB31q(contextQ1ORKN);
        Z.MY3jR mY3jRIvfTYNl = Z.MY3jR.ivfTYNl();
        mY3jRIvfTYNl.q1ORKN(contextQ1ORKN);
        mY3jRIvfTYNl.uTIfLNK0(new XbU7b());
        if (gyx10a != null) {
            AppStartTrace appStartTraceUYRSwDm = AppStartTrace.uYRSwDm();
            appStartTraceUYRSwDm.sMxPLer(contextQ1ORKN);
            executor.execute(new AppStartTrace.RFQ3AA8(appStartTraceUYRSwDm));
        }
        SessionManager.getInstance().initializeGaugeCollection();
    }
}
