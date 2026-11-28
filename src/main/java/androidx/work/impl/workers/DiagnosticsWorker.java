package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.H8UuVVi;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.ZQB7k;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import weea2.JQAVH;
import weea2.Jg4Z0Io9;
import weea2.PGzD6265;
import weea2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "eszJ2B0a", "()Landroidx/work/XR9Xco$MY3jR;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public XR9Xco.MY3jR eszJ2B0a() {
        ZQB7k zQB7kEImdmIyv = ZQB7k.eImdmIyv(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(zQB7kEImdmIyv, "getInstance(applicationContext)");
        WorkDatabase workDatabaseJdF33N = zQB7kEImdmIyv.jdF33N();
        Intrinsics.checkNotNullExpressionValue(workDatabaseJdF33N, "workManager.workDatabase");
        Jg4Z0Io9 jg4Z0Io9BsO5Vo = workDatabaseJdF33N.bsO5Vo();
        U080F u080fOyaOvpOs = workDatabaseJdF33N.oyaOvpOs();
        PGzD6265 pGzD6265SMxPLer = workDatabaseJdF33N.sMxPLer();
        JQAVH jqavhRtsRj = workDatabaseJdF33N.rtsRj();
        List listN84TFkA9 = jg4Z0Io9BsO5Vo.n84TFkA9(zQB7kEImdmIyv.sMxPLer().eszJ2B0a().currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List listJdF33N = jg4Z0Io9BsO5Vo.jdF33N();
        List listZPJpxWz = jg4Z0Io9BsO5Vo.zPJpxWz(200);
        if (!listN84TFkA9.isEmpty()) {
            H8UuVVi.ivfTYNl().osx7Pl0E(AAnYcst.eszJ2B0a, "Recently completed work:\n\n");
            H8UuVVi.ivfTYNl().osx7Pl0E(AAnYcst.eszJ2B0a, AAnYcst.zDWsfFRp(u080fOyaOvpOs, pGzD6265SMxPLer, jqavhRtsRj, listN84TFkA9));
        }
        if (!listJdF33N.isEmpty()) {
            H8UuVVi.ivfTYNl().osx7Pl0E(AAnYcst.eszJ2B0a, "Running work:\n\n");
            H8UuVVi.ivfTYNl().osx7Pl0E(AAnYcst.eszJ2B0a, AAnYcst.zDWsfFRp(u080fOyaOvpOs, pGzD6265SMxPLer, jqavhRtsRj, listJdF33N));
        }
        if (!listZPJpxWz.isEmpty()) {
            H8UuVVi.ivfTYNl().osx7Pl0E(AAnYcst.eszJ2B0a, "Enqueued work:\n\n");
            H8UuVVi.ivfTYNl().osx7Pl0E(AAnYcst.eszJ2B0a, AAnYcst.zDWsfFRp(u080fOyaOvpOs, pGzD6265SMxPLer, jqavhRtsRj, listZPJpxWz));
        }
        XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success()");
        return mY3jRELbhX59K;
    }
}
