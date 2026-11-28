package x5f8mmu;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.adservices.measurement.WebSourceRegistrationRequest;
import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SFMiYa {
    public static final AAnYcst eszJ2B0a = new AAnYcst(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SFMiYa eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            sxxw5s3z.MY3jR mY3jR = sxxw5s3z.MY3jR.eszJ2B0a;
            mY3jR.eszJ2B0a();
            if (mY3jR.eszJ2B0a() >= 5) {
                return new MY3jR(context);
            }
            return null;
        }

        public AAnYcst() {
        }
    }

    public abstract Object aXYSYCVY(Continuation continuation);

    public abstract Object eLbhX59K(Uri uri, InputEvent inputEvent, Continuation continuation);

    public abstract Object eszJ2B0a(x5f8mmu.MY3jR mY3jR, Continuation continuation);

    public abstract Object ivfTYNl(U080F u080f, Continuation continuation);

    public abstract Object osx7Pl0E(VI3TfJlk vI3TfJlk, Continuation continuation);

    public abstract Object zDWsfFRp(Uri uri, Continuation continuation);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SFMiYa {
        public final MeasurementManager aXYSYCVY;

        public MY3jR(MeasurementManager mMeasurementManager) {
            Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
            this.aXYSYCVY = mMeasurementManager;
        }

        @Override // x5f8mmu.SFMiYa
        public Object aXYSYCVY(Continuation<? super Integer> continuation) throws Throwable {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            this.aXYSYCVY.getMeasurementApiStatus(new VVpVRy(), p4g65ppv.U080F.eszJ2B0a(vI3TfJlk));
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer;
        }

        @Override // x5f8mmu.SFMiYa
        public Object eLbhX59K(Uri uri, InputEvent inputEvent, Continuation<? super Unit> continuation) throws Throwable {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            this.aXYSYCVY.registerSource(uri, inputEvent, new VVpVRy(), p4g65ppv.U080F.eszJ2B0a(vI3TfJlk));
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
        }

        @Override // x5f8mmu.SFMiYa
        public Object eszJ2B0a(x5f8mmu.MY3jR mY3jR, Continuation<? super Unit> continuation) throws Throwable {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            this.aXYSYCVY.deleteRegistrations(qLLw0g(mY3jR), new VVpVRy(), p4g65ppv.U080F.eszJ2B0a(vI3TfJlk));
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
        }

        @Override // x5f8mmu.SFMiYa
        public Object ivfTYNl(U080F u080f, Continuation<? super Unit> continuation) throws Throwable {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            this.aXYSYCVY.registerWebSource(q1ORKN(u080f), new VVpVRy(), p4g65ppv.U080F.eszJ2B0a(vI3TfJlk));
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
        }

        @Override // x5f8mmu.SFMiYa
        public Object osx7Pl0E(VI3TfJlk vI3TfJlk, Continuation<? super Unit> continuation) throws Throwable {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk2 = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk2.z3luKc();
            this.aXYSYCVY.registerWebTrigger(uTIfLNK0(vI3TfJlk), new VVpVRy(), p4g65ppv.U080F.eszJ2B0a(vI3TfJlk2));
            Object objSMxPLer = vI3TfJlk2.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
        }

        public final WebSourceRegistrationRequest q1ORKN(U080F u080f) {
            Bv3FS.eszJ2B0a();
            throw null;
        }

        public final DeletionRequest qLLw0g(x5f8mmu.MY3jR mY3jR) {
            Lx1jI.eszJ2B0a();
            throw null;
        }

        public final WebTriggerRegistrationRequest uTIfLNK0(VI3TfJlk vI3TfJlk) {
            RFQ3AA8.eszJ2B0a();
            throw null;
        }

        @Override // x5f8mmu.SFMiYa
        public Object zDWsfFRp(Uri uri, Continuation<? super Unit> continuation) throws Throwable {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            this.aXYSYCVY.registerTrigger(uri, new VVpVRy(), p4g65ppv.U080F.eszJ2B0a(vI3TfJlk));
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MY3jR(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService((Class<Object>) XbU7b.eszJ2B0a());
            Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService…:class.java\n            )");
            this(W7Cnq5.eszJ2B0a(systemService));
        }
    }
}
