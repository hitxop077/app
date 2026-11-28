package bcbyb2;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class B56B0 extends FutureTask implements Comparable {
    public final String gmzPK;
    public final long njNibPNp;
    public final boolean vo5p9AUA;
    public final /* synthetic */ DbVfpSJ zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B56B0(DbVfpSJ dbVfpSJ, Runnable runnable, boolean z10, String str) {
        super(com.google.android.gms.internal.measurement.GJpNs6.eszJ2B0a().eszJ2B0a(runnable), null);
        this.zYD7SXW6 = dbVfpSJ;
        f5zilcb.VVpVRy.uTIfLNK0(str);
        long andIncrement = DbVfpSJ.q1ORKN.getAndIncrement();
        this.njNibPNp = andIncrement;
        this.gmzPK = str;
        this.vo5p9AUA = z10;
        if (andIncrement == LongCompanionObject.MAX_VALUE) {
            dbVfpSJ.dUI84().gA0EO().eszJ2B0a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        B56B0 b56b0 = (B56B0) obj;
        boolean z10 = this.vo5p9AUA;
        if (z10 != b56b0.vo5p9AUA) {
            return z10 ? -1 : 1;
        }
        long j10 = this.njNibPNp;
        long j11 = b56b0.njNibPNp;
        if (j10 < j11) {
            return -1;
        }
        if (j10 > j11) {
            return 1;
        }
        this.zYD7SXW6.dUI84().z3luKc().aXYSYCVY("Two tasks share the same index. index", Long.valueOf(this.njNibPNp));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th2) {
        this.zYD7SXW6.dUI84().gA0EO().aXYSYCVY(this.gmzPK, th2);
        super.setException(th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B56B0(DbVfpSJ dbVfpSJ, Callable callable, boolean z10, String str) {
        super(com.google.android.gms.internal.measurement.GJpNs6.eszJ2B0a().aXYSYCVY(callable));
        this.zYD7SXW6 = dbVfpSJ;
        f5zilcb.VVpVRy.uTIfLNK0(str);
        long andIncrement = DbVfpSJ.q1ORKN.getAndIncrement();
        this.njNibPNp = andIncrement;
        this.gmzPK = str;
        this.vo5p9AUA = z10;
        if (andIncrement == LongCompanionObject.MAX_VALUE) {
            dbVfpSJ.dUI84().gA0EO().eszJ2B0a("Tasks index overflow");
        }
    }
}
