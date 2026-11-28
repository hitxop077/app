package p646v5;

import E5.FeatureConfig;
import E5.IntegrityChecks;
import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import p349lb.MY3jR;
import p349lb.W7Cnq5;
import p585t5.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public final IntegrityChecks aXYSYCVY;
    public final AAnYcst.MY3jR eLbhX59K;
    public final WeakReference eszJ2B0a;
    public final QLaNltKD ivfTYNl;
    public final MY3jR osx7Pl0E;
    public final String zDWsfFRp;

    public RFQ3AA8(WeakReference context, IntegrityChecks integrityChecks, AAnYcst.MY3jR signalInterface, String logTag, QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(signalInterface, "signalInterface");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.eszJ2B0a = context;
        this.aXYSYCVY = integrityChecks;
        this.eLbhX59K = signalInterface;
        this.zDWsfFRp = logTag;
        this.ivfTYNl = coroutineScope;
        this.osx7Pl0E = W7Cnq5.aXYSYCVY(false, 1, null);
    }

    public static final Unit aXYSYCVY(RFQ3AA8 rfq3aa8, Enum a10, String details) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(details, "details");
        rfq3aa8.zDWsfFRp(a10, details);
        return Unit.INSTANCE;
    }

    public final AAnYcst.MY3jR dUI84() {
        return this.eLbhX59K;
    }

    public abstract void eLbhX59K();

    public final Object eszJ2B0a(FeatureConfig featureConfig, String str, String str2, Enum r16, Function2 function2, Function1 function1, Continuation continuation) {
        GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
        Intrinsics.checkNotNull(featureConfig, "null cannot be cast to non-null type com.paytm.integrity.model.FeatureConfig<kotlin.collections.List<kotlin.String>>");
        Object objEszJ2B0a = gU39Hcg.eszJ2B0a(featureConfig, str, str2, r16, function2, function1, this.osx7Pl0E, new Function2() { // from class: v5.AAnYcst
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RFQ3AA8.aXYSYCVY(this.njNibPNp, (Enum) obj, (String) obj2);
            }
        }, this.eLbhX59K, this.zDWsfFRp, continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public final void ivfTYNl(List integrityAreas, String userId, Function3 performChecks) {
        Intrinsics.checkNotNullParameter(integrityAreas, "integrityAreas");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(performChecks, "performChecks");
        Context context = (Context) this.eszJ2B0a.get();
        if (context == null || this.aXYSYCVY == null) {
            return;
        }
        Lx1jI.zDWsfFRp(this.ivfTYNl, null, null, new MY3jR(this, performChecks, context, integrityAreas, null), 3, null);
    }

    public abstract Unit oZ7qYn();

    public final MY3jR osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public abstract void zDWsfFRp(Enum r10, String str);
}
