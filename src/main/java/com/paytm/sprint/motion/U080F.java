package com.paytm.sprint.motion;

import Oa.zP.COsHXoE;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import app.rive.runtime.kotlin.core.Rive;
import com.airbnb.lottie.AXWzg4r;
import com.paytm.sprint.sdk.motion.SprintLottieAssetResolverRegistry;
import com.paytm.sprint.sdk.motion.SprintMotionRegistry;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F {
    public static final U080F eszJ2B0a = new U080F();
    public static final QLaNltKD aXYSYCVY = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY()));
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ Collection<String> $srcs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Collection<String> collection, Context context, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$srcs = collection;
            this.$appContext = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(Context context, String str) {
            com.airbnb.lottie.HicDZW hicDZW = (com.airbnb.lottie.HicDZW) AXWzg4r.mTWLV(context, str).aXYSYCVY();
            if (hicDZW != null) {
                VVpVRy.eszJ2B0a.aXYSYCVY(str, hicDZW);
            }
            return hicDZW != null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$srcs, this.$appContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            U080F u080f = U080F.eszJ2B0a;
            Collection<String> collection = this.$srcs;
            final Context context = this.$appContext;
            u080f.eLbhX59K(collection, new Function1() { // from class: com.paytm.sprint.motion.SFMiYa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(U080F.MY3jR.invokeSuspend$lambda$0(context, (String) obj2));
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void aXYSYCVY(Context context, Collection srcs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(srcs, "srcs");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(aXYSYCVY, null, null, new MY3jR(srcs, context.getApplicationContext(), null), 3, null);
    }

    public final int eLbhX59K(Collection srcs, Function1 loadSync) {
        Intrinsics.checkNotNullParameter(srcs, "srcs");
        Intrinsics.checkNotNullParameter(loadSync, "loadSync");
        Iterator it2 = srcs.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (StringsKt.startsWith$default(str, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(str, "https://", false, 2, (Object) null)) {
                Gyx10a gyx10a = Gyx10a.eszJ2B0a;
                if (gyx10a.aXYSYCVY()) {
                    gyx10a.eLbhX59K().invoke("[lottie] " + ((Object) ("prewarm skip remote src='" + str + "'")));
                }
            } else {
                long jUptimeMillis = SystemClock.uptimeMillis();
                List<String> listLocalAssetPathCandidates = SprintLottieAssetResolverRegistry.INSTANCE.localAssetPathCandidates(str);
                Iterator<String> it3 = listLocalAssetPathCandidates.iterator();
                int i11 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i11 = -1;
                        break;
                    }
                    if (((Boolean) loadSync.invoke(it3.next())).booleanValue()) {
                        break;
                    }
                    i11++;
                }
                if (i11 >= 0) {
                    i10++;
                    Gyx10a gyx10a2 = Gyx10a.eszJ2B0a;
                    if (gyx10a2.aXYSYCVY()) {
                        Function1 function1ELbhX59K = gyx10a2.eLbhX59K();
                        String str2 = listLocalAssetPathCandidates.get(i11);
                        function1ELbhX59K.invoke("[lottie] " + ((Object) ("prewarm READY src='" + str + "' candidate[" + i11 + "]='" + ((Object) str2) + "' total=" + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms pid=" + Process.myPid())));
                    }
                } else {
                    Gyx10a gyx10a3 = Gyx10a.eszJ2B0a;
                    if (gyx10a3.aXYSYCVY()) {
                        gyx10a3.eLbhX59K().invoke("[lottie] " + ((Object) ("prewarm FAILED src='" + str + "' candidates=" + listLocalAssetPathCandidates + " +" + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms pid=" + Process.myPid())));
                    }
                }
            }
        }
        return i10;
    }

    public final void eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Rive rive = Rive.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, COsHXoE.zMpiOXnsdmMhkg);
        Rive.init$default(rive, applicationContext, null, 2, null);
        SprintMotionRegistry sprintMotionRegistry = SprintMotionRegistry.INSTANCE;
        sprintMotionRegistry.installRive(new Lx1jI());
        sprintMotionRegistry.installLottie(new W7Cnq5());
    }
}
