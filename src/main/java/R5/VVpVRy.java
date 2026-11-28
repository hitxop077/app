package R5;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy {
    public final int eszJ2B0a;

    public VVpVRy(int i10) {
        this.eszJ2B0a = i10;
    }

    public static final void aXYSYCVY(Q5.LNd998w lNd998w, VVpVRy vVpVRy, Function1 function1, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        exception.getMessage();
        lNd998w.zDWsfFRp(String.valueOf(exception.getMessage()), vVpVRy.eszJ2B0a);
        function1.invoke(new Pair("-1", exception));
    }

    public static final Unit eszJ2B0a(Q5.LNd998w lNd998w, long j10, Function1 function1, com.google.android.play.core.integrity.RFQ3AA8.AbstractC0863RFQ3AA8 abstractC0863RFQ3AA8) {
        abstractC0863RFQ3AA8.eszJ2B0a();
        Thread.currentThread().getName();
        lNd998w.eszJ2B0a(System.currentTimeMillis() - j10);
        function1.invoke(new Pair(abstractC0863RFQ3AA8.eszJ2B0a(), null));
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public final void eLbhX59K(String requestHash, com.google.android.play.core.integrity.RFQ3AA8.LNd998w provider, final Q5.LNd998w telemetryHelper, final Function1 result, Set optOutSet) {
        Intrinsics.checkNotNullParameter(requestHash, "requestHash");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(telemetryHelper, "telemetryHelper");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(optOutSet, "optOutSet");
        telemetryHelper.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task taskEszJ2B0a = provider.eszJ2B0a(com.google.android.play.core.integrity.RFQ3AA8.N1vNRFSd.eszJ2B0a().aXYSYCVY(requestHash).eLbhX59K(optOutSet).eszJ2B0a());
        final Function1 function1 = new Function1() { // from class: R5.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VVpVRy.eszJ2B0a(telemetryHelper, jCurrentTimeMillis, result, (com.google.android.play.core.integrity.RFQ3AA8.AbstractC0863RFQ3AA8) obj);
            }
        };
        taskEszJ2B0a.oZ7qYn(new OnSuccessListener() { // from class: R5.Lx1jI
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                VVpVRy.zDWsfFRp(function1, obj);
            }
        }).ivfTYNl(new OnFailureListener() { // from class: R5.Bv3FS
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                VVpVRy.aXYSYCVY(telemetryHelper, this, result, exc);
            }
        });
    }
}
