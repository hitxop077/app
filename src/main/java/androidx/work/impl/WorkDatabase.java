package androidx.work.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "Lweea2/Jg4Z0Io9;", "bsO5Vo", "()Lweea2/Jg4Z0Io9;", "Lweea2/AAnYcst;", "rJCQt16", "()Lweea2/AAnYcst;", "Lweea2/PGzD6265;", "sMxPLer", "()Lweea2/PGzD6265;", "Lweea2/JQAVH;", "rtsRj", "()Lweea2/JQAVH;", "Lweea2/U080F;", "oyaOvpOs", "()Lweea2/U080F;", "Lweea2/NUIvmoc;", "n84TFkA9", "()Lweea2/NUIvmoc;", "Lweea2/N1vNRFSd;", "jAM6dcNA", "()Lweea2/N1vNRFSd;", "eszJ2B0a", "MY3jR", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class WorkDatabase extends androidx.room.Qq2TyU2J {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final pg42gf77.LNd998w eLbhX59K(Context context, pg42gf77.LNd998w.AAnYcst configuration) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            pg42gf77.LNd998w.AAnYcst.MY3jR mY3jREszJ2B0a = pg42gf77.LNd998w.AAnYcst.osx7Pl0E.eszJ2B0a(context);
            mY3jREszJ2B0a.zDWsfFRp(configuration.aXYSYCVY).eLbhX59K(configuration.eLbhX59K).ivfTYNl(true).eszJ2B0a(true);
            return new vs2fq.JQAVH().eszJ2B0a(mY3jREszJ2B0a.aXYSYCVY());
        }

        public final WorkDatabase aXYSYCVY(final Context context, Executor queryExecutor, androidx.work.AAnYcst clock, boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
            Intrinsics.checkNotNullParameter(clock, "clock");
            return (WorkDatabase) (z10 ? androidx.room.H8UuVVi.aXYSYCVY(context, WorkDatabase.class).eLbhX59K() : androidx.room.H8UuVVi.eszJ2B0a(context, WorkDatabase.class, "androidx.work.workdb").dUI84(new pg42gf77.LNd998w.RFQ3AA8() { // from class: androidx.work.impl.Qq2TyU2J
                @Override // pg42gf77.LNd998w.RFQ3AA8
                public final pg42gf77.LNd998w eszJ2B0a(pg42gf77.LNd998w.AAnYcst aAnYcst) {
                    return WorkDatabase.Companion.eLbhX59K(context, aAnYcst);
                }
            })).oZ7qYn(queryExecutor).eszJ2B0a(new LNd998w(clock)).aXYSYCVY(Lx1jI.eszJ2B0a).aXYSYCVY(new JmXmcSi(context, 2, 3)).aXYSYCVY(Bv3FS.eszJ2B0a).aXYSYCVY(VVpVRy.eszJ2B0a).aXYSYCVY(new JmXmcSi(context, 5, 6)).aXYSYCVY(SFMiYa.eszJ2B0a).aXYSYCVY(U080F.eszJ2B0a).aXYSYCVY(VI3TfJlk.eszJ2B0a).aXYSYCVY(new VX4rr(context)).aXYSYCVY(new JmXmcSi(context, 10, 11)).aXYSYCVY(W7Cnq5.eszJ2B0a).aXYSYCVY(GU39Hcg.eszJ2B0a).aXYSYCVY(HicDZW.eszJ2B0a).aXYSYCVY(JQAVH.eszJ2B0a).aXYSYCVY(new JmXmcSi(context, 21, 22)).ivfTYNl().zDWsfFRp();
        }

        public Companion() {
        }
    }

    public abstract weea2.Jg4Z0Io9 bsO5Vo();

    public abstract weea2.N1vNRFSd jAM6dcNA();

    public abstract weea2.NUIvmoc n84TFkA9();

    public abstract weea2.U080F oyaOvpOs();

    public abstract weea2.AAnYcst rJCQt16();

    public abstract weea2.JQAVH rtsRj();

    public abstract weea2.PGzD6265 sMxPLer();
}
