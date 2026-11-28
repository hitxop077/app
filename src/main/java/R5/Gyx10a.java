package R5;

import android.content.Context;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Gyx10a {
    public static final Set eszJ2B0a = SetsKt.setOf((Object[]) new Integer[]{-100, -8, -18, -12});

    public static final void aXYSYCVY(int i10, Gyx10a gyx10a, Context context, Q5.LNd998w lNd998w, long j10, P5.AAnYcst aAnYcst, S5.AAnYcst aAnYcst2, Function1 function1, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        int iOZ7qYn = Q5.AAnYcst.eszJ2B0a.oZ7qYn(exception.getMessage());
        exception.getMessage();
        if (eszJ2B0a.contains(Integer.valueOf(iOZ7qYn)) && i10 < 3) {
            gyx10a.zDWsfFRp(context, lNd998w, j10, aAnYcst, aAnYcst2, function1, i10 + 1);
            lNd998w.eLbhX59K(aAnYcst, String.valueOf(exception.getMessage()), i10, iOZ7qYn);
        } else {
            function1.invoke(new E5.N1vNRFSd(exception, iOZ7qYn));
            if (aAnYcst2 != null) {
                ((HicDZW) aAnYcst2).mTWLV();
            }
            lNd998w.eLbhX59K(aAnYcst, String.valueOf(exception.getMessage()), i10, iOZ7qYn);
        }
    }

    public static final Unit eszJ2B0a(Function1 function1, S5.AAnYcst aAnYcst, Q5.LNd998w lNd998w, P5.AAnYcst aAnYcst2, long j10, int i10, com.google.android.play.core.integrity.RFQ3AA8.LNd998w lNd998w2) {
        function1.invoke(new E5.N1vNRFSd(lNd998w2));
        if (aAnYcst != null) {
            ((HicDZW) aAnYcst).mTWLV();
        }
        lNd998w.aXYSYCVY(aAnYcst2, System.currentTimeMillis() - j10, i10);
        return Unit.INSTANCE;
    }

    public static final void ivfTYNl(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public final void eLbhX59K(Context context, Q5.LNd998w telemetryHelper, long j10, P5.AAnYcst warmupReason, HicDZW hicDZW, Function1 providerCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(telemetryHelper, "telemetryHelper");
        Intrinsics.checkNotNullParameter(warmupReason, "warmupReason");
        Intrinsics.checkNotNullParameter(providerCallback, "providerCallback");
        zDWsfFRp(context, telemetryHelper, j10, warmupReason, hicDZW, providerCallback, 0);
    }

    public final void zDWsfFRp(final Context context, final Q5.LNd998w lNd998w, final long j10, final P5.AAnYcst aAnYcst, final S5.AAnYcst aAnYcst2, final Function1 function1, final int i10) {
        com.google.android.play.core.integrity.RFQ3AA8 rfq3aa8EszJ2B0a = IntegrityManagerFactory.eszJ2B0a(context);
        Intrinsics.checkNotNullExpressionValue(rfq3aa8EszJ2B0a, "createStandard(...)");
        lNd998w.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task taskEszJ2B0a = rfq3aa8EszJ2B0a.eszJ2B0a(com.google.android.play.core.integrity.RFQ3AA8.MY3jR.eLbhX59K().aXYSYCVY(j10).eszJ2B0a());
        final Function1 function2 = new Function1() { // from class: R5.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Gyx10a.eszJ2B0a(function1, aAnYcst2, lNd998w, aAnYcst, jCurrentTimeMillis, i10, (com.google.android.play.core.integrity.RFQ3AA8.LNd998w) obj);
            }
        };
        taskEszJ2B0a.oZ7qYn(new OnSuccessListener() { // from class: R5.U080F
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                Gyx10a.ivfTYNl(function2, obj);
            }
        }).ivfTYNl(new OnFailureListener() { // from class: R5.VI3TfJlk
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                Gyx10a.aXYSYCVY(i10, this, context, lNd998w, j10, aAnYcst, aAnYcst2, function1, exc);
            }
        });
    }
}
