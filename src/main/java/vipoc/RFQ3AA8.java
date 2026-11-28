package vipoc;

import Qa.Gyx10a;
import Qa.HicDZW;
import Qa.Lx1jI;
import Qa.W7Cnq5;
import Qa.XbU7b;
import Ta.N1vNRFSd;
import androidx.room.NUIvmoc;
import androidx.room.Qq2TyU2J;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final Object eszJ2B0a = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements N1vNRFSd {
        public final /* synthetic */ HicDZW eszJ2B0a;

        public AAnYcst(HicDZW hicDZW) {
            this.eszJ2B0a = hicDZW;
        }

        @Override // Ta.N1vNRFSd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Lx1jI apply(Object it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends NUIvmoc.AAnYcst {
        public final /* synthetic */ XbU7b aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String[] strArr, XbU7b xbU7b) {
            super(strArr);
            this.aXYSYCVY = xbU7b;
        }

        @Override // androidx.room.NUIvmoc.AAnYcst
        public void eLbhX59K(Set tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            if (this.aXYSYCVY.isCancelled()) {
                return;
            }
            this.aXYSYCVY.onNext(RFQ3AA8.eszJ2B0a);
        }
    }

    public static final Executor dUI84(Qq2TyU2J qq2TyU2J, boolean z10) {
        return z10 ? qq2TyU2J.getTransactionExecutor() : qq2TyU2J.getQueryExecutor();
    }

    public static final Qa.N1vNRFSd eLbhX59K(Qq2TyU2J database, boolean z10, String[] tableNames, Callable callable) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(callable, "callable");
        Gyx10a gyx10aAXYSYCVY = p014ab.MY3jR.aXYSYCVY(dUI84(database, z10));
        Intrinsics.checkNotNullExpressionValue(gyx10aAXYSYCVY, "from(...)");
        HicDZW hicDZWAXYSYCVY = HicDZW.aXYSYCVY(callable);
        Intrinsics.checkNotNullExpressionValue(hicDZWAXYSYCVY, "fromCallable(...)");
        Qa.N1vNRFSd n1vNRFSdZDWsfFRp = zDWsfFRp(database, (String[]) Arrays.copyOf(tableNames, tableNames.length)).mTWLV(gyx10aAXYSYCVY).jAM6dcNA(gyx10aAXYSYCVY).osx7Pl0E(gyx10aAXYSYCVY).zDWsfFRp(new AAnYcst(hicDZWAXYSYCVY));
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdZDWsfFRp, "flatMapMaybe(...)");
        return n1vNRFSdZDWsfFRp;
    }

    public static final void ivfTYNl(final Qq2TyU2J qq2TyU2J, String[] strArr, XbU7b emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final MY3jR mY3jR = new MY3jR(strArr, emitter);
        if (!emitter.isCancelled()) {
            qq2TyU2J.getInvalidationTracker().oZ7qYn(mY3jR);
            emitter.setDisposable(Ra.RFQ3AA8.dUI84(new Ta.MY3jR() { // from class: vipoc.AAnYcst
                @Override // Ta.MY3jR
                public final void run() {
                    RFQ3AA8.osx7Pl0E(qq2TyU2J, mY3jR);
                }
            }));
        }
        if (emitter.isCancelled()) {
            return;
        }
        emitter.onNext(eszJ2B0a);
    }

    public static final void osx7Pl0E(Qq2TyU2J qq2TyU2J, MY3jR mY3jR) {
        qq2TyU2J.getInvalidationTracker().nyeBEo(mY3jR);
    }

    public static final Qa.N1vNRFSd zDWsfFRp(final Qq2TyU2J database, final String... tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Qa.N1vNRFSd n1vNRFSdELbhX59K = Qa.N1vNRFSd.eLbhX59K(new W7Cnq5() { // from class: vipoc.MY3jR
            @Override // Qa.W7Cnq5
            public final void eszJ2B0a(XbU7b xbU7b) {
                RFQ3AA8.ivfTYNl(database, tableNames, xbU7b);
            }
        }, Qa.MY3jR.LATEST);
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdELbhX59K, "create(...)");
        return n1vNRFSdELbhX59K;
    }
}
