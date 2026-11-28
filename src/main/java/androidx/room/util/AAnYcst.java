package androidx.room.util;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.Qq2TyU2J;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static final void aXYSYCVY(subv8.AAnYcst aAnYcst) {
        RFQ3AA8.eszJ2B0a(aAnYcst);
    }

    public static final Cursor dUI84(Qq2TyU2J qq2TyU2J, pg42gf77.XbU7b xbU7b, boolean z10, CancellationSignal cancellationSignal) {
        return LNd998w.osx7Pl0E(qq2TyU2J, xbU7b, z10, cancellationSignal);
    }

    public static final Object eLbhX59K(Qq2TyU2J qq2TyU2J, boolean z10, Continuation continuation) {
        return LNd998w.aXYSYCVY(qq2TyU2J, z10, continuation);
    }

    public static final void eszJ2B0a(pg42gf77.RFQ3AA8 rfq3aa8) {
        LNd998w.eszJ2B0a(rfq3aa8);
    }

    public static final Object ivfTYNl(Qq2TyU2J qq2TyU2J, Function1 function1, Continuation continuation) {
        return LNd998w.zDWsfFRp(qq2TyU2J, function1, continuation);
    }

    public static final int oZ7qYn(File file) {
        return LNd998w.dUI84(file);
    }

    public static final Object osx7Pl0E(Qq2TyU2J qq2TyU2J, boolean z10, boolean z11, Function1 function1, Continuation continuation) {
        return LNd998w.ivfTYNl(qq2TyU2J, z10, z11, function1, continuation);
    }

    public static final Object zDWsfFRp(Qq2TyU2J qq2TyU2J, boolean z10, boolean z11, Function1 function1) {
        return LNd998w.eLbhX59K(qq2TyU2J, z10, z11, function1);
    }
}
