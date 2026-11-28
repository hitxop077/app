package com.paytm.sprint.motion;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.O0DWnU;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import app.rive.runtime.kotlin.core.Alignment;
import app.rive.runtime.kotlin.core.Direction;
import app.rive.runtime.kotlin.core.Fit;
import app.rive.runtime.kotlin.core.Loop;
import app.rive.runtime.kotlin.core.PlayableInstance;
import app.rive.runtime.kotlin.core.RendererType;
import app.rive.runtime.kotlin.core.RiveEvent;
import app.rive.runtime.kotlin.core.StateMachineInstance;
import app.rive.runtime.kotlin.core.ViewModelBooleanProperty;
import app.rive.runtime.kotlin.core.ViewModelColorProperty;
import app.rive.runtime.kotlin.core.ViewModelEnumProperty;
import app.rive.runtime.kotlin.core.ViewModelInstance;
import app.rive.runtime.kotlin.core.ViewModelNumberProperty;
import app.rive.runtime.kotlin.core.ViewModelStringProperty;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.sprint.sdk.motion.RiveInputController;
import com.paytm.sprint.sdk.motion.SprintComposeRiveDelegate;
import com.paytm.sprint.sdk.motion.SprintRiveEvent;
import com.paytm.sprint.sdk.motion.SprintRiveInputRegistry;
import com.paytm.sprint.sdk.motion.SprintRiveParams;
import com.paytm.sprint.sdk.motion.SprintRiveUrlFetcher;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements SprintComposeRiveDelegate {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function1<SprintRiveEvent, Unit> $onEvent;
        final /* synthetic */ SprintRiveParams $params;
        final /* synthetic */ List<String> $requestedStateMachines;
        final /* synthetic */ FjjWA4N $viewRef;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.paytm.sprint.motion.Lx1jI$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1230AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ SprintRiveParams $params;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1230AAnYcst(Context context, SprintRiveParams sprintRiveParams, Continuation<? super C1230AAnYcst> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$params = sprintRiveParams;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1230AAnYcst(this.$context, this.$params, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                InputStream inputStreamOpen = this.$context.getAssets().open(this.$params.getSrc());
                try {
                    Intrinsics.checkNotNull(inputStreamOpen);
                    byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    return bytes;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(inputStreamOpen, th2);
                        throw th3;
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super byte[]> continuation) {
                return ((C1230AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ SprintRiveParams $params;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(SprintRiveParams sprintRiveParams, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$params = sprintRiveParams;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$params, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                SprintRiveUrlFetcher sprintRiveUrlFetcher = SprintRiveUrlFetcher.INSTANCE;
                String src = this.$params.getSrc();
                this.label = 1;
                Object objFetchUrlBytes = sprintRiveUrlFetcher.fetchUrlBytes(src, this);
                return objFetchUrlBytes == coroutine_suspended ? coroutine_suspended : objFetchUrlBytes;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super byte[]> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(SprintRiveParams sprintRiveParams, List<String> list, Function1<? super SprintRiveEvent, Unit> function1, FjjWA4N fjjWA4N, Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$params = sprintRiveParams;
            this.$requestedStateMachines = list;
            this.$onEvent = function1;
            this.$viewRef = fjjWA4N;
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final RiveAnimationView invokeSuspend$lambda$0(FjjWA4N fjjWA4N) {
            return (RiveAnimationView) fjjWA4N.getValue();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$params, this.$requestedStateMachines, this.$onEvent, this.$viewRef, this.$context, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0106 A[Catch: all -> 0x0023, CancellationException -> 0x0026, TryCatch #3 {CancellationException -> 0x0026, all -> 0x0023, blocks: (B:8:0x001c, B:37:0x00b5, B:44:0x00d6, B:46:0x0106, B:47:0x0114, B:49:0x011a, B:54:0x013f, B:56:0x0145, B:53:0x0135, B:17:0x0039, B:43:0x00d3, B:28:0x007c, B:30:0x008b, B:33:0x009a, B:39:0x00ba, B:50:0x0121), top: B:69:0x000c, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x011a A[Catch: all -> 0x0023, CancellationException -> 0x0026, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0026, all -> 0x0023, blocks: (B:8:0x001c, B:37:0x00b5, B:44:0x00d6, B:46:0x0106, B:47:0x0114, B:49:0x011a, B:54:0x013f, B:56:0x0145, B:53:0x0135, B:17:0x0039, B:43:0x00d3, B:28:0x007c, B:30:0x008b, B:33:0x009a, B:39:0x00ba, B:50:0x0121), top: B:69:0x000c, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x0145 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:74:0x0114 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QLaNltKD qLaNltKD;
            Object objMK94T;
            Object objDUI84;
            RiveAnimationView riveAnimationView;
            Object objDUI85;
            byte[] bArr;
            RiveAnimationView riveAnimationView2;
            Object objM429constructorimpl;
            Throwable thM432exceptionOrNullimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    qLaNltKD = (QLaNltKD) this.L$0;
                    if (StringsKt.isBlank(this.$params.getSrc())) {
                        return Unit.INSTANCE;
                    }
                    final FjjWA4N fjjWA4N = this.$viewRef;
                    kotlinx.coroutines.flow.HicDZW hicDZWEImdmIyv = kotlinx.coroutines.flow.Lx1jI.eImdmIyv(SvaBAkIt.rtsRj(new Function0() { // from class: com.paytm.sprint.motion.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Lx1jI.AAnYcst.invokeSuspend$lambda$0(fjjWA4N);
                        }
                    }));
                    this.L$0 = qLaNltKD;
                    this.label = 1;
                    objMK94T = kotlinx.coroutines.flow.Lx1jI.mK94T(hicDZWEImdmIyv, this);
                    if (objMK94T != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 != 1) {
                    if (i10 == 2) {
                        riveAnimationView = (RiveAnimationView) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        objDUI84 = obj;
                        bArr = (byte[]) objDUI84;
                        riveAnimationView2 = riveAnimationView;
                        RiveAnimationView.setRiveBytes$default(riveAnimationView2, bArr, this.$params.getArtboard(), null, (String) CollectionsKt.firstOrNull((List) this.$requestedStateMachines), false, !this.$params.getDataBinding().isEmpty(), null, null, null, 468, null);
                        if (this.$requestedStateMachines.size() > 1) {
                            for (String str : CollectionsKt.drop(this.$requestedStateMachines, 1)) {
                                Result.Companion companion = Result.INSTANCE;
                                RiveAnimationView.play$default(riveAnimationView2, str, (Loop) null, (Direction) null, true, false, 22, (Object) null);
                                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                                thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                                if (thM432exceptionOrNullimpl != null) {
                                    thM432exceptionOrNullimpl.getMessage();
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    riveAnimationView = (RiveAnimationView) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    objDUI85 = obj;
                    bArr = (byte[]) objDUI85;
                    riveAnimationView2 = riveAnimationView;
                    RiveAnimationView.setRiveBytes$default(riveAnimationView2, bArr, this.$params.getArtboard(), null, (String) CollectionsKt.firstOrNull((List) this.$requestedStateMachines), false, !this.$params.getDataBinding().isEmpty(), null, null, null, 468, null);
                    if (this.$requestedStateMachines.size() > 1) {
                        while (r2.hasNext()) {
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                RiveAnimationView.play$default(riveAnimationView2, str, (Loop) null, (Direction) null, true, false, 22, (Object) null);
                                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                            }
                            thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                            if (thM432exceptionOrNullimpl != null) {
                                thM432exceptionOrNullimpl.getMessage();
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                qLaNltKD = (QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                objMK94T = obj;
                RiveAnimationView riveAnimationView3 = (RiveAnimationView) objMK94T;
                if (StringsKt.startsWith$default(this.$params.getSrc(), "http://", false, 2, (Object) null) || StringsKt.startsWith$default(this.$params.getSrc(), "https://", false, 2, (Object) null)) {
                    UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                    MY3jR mY3jR = new MY3jR(this.$params, null);
                    this.L$0 = qLaNltKD;
                    this.L$1 = riveAnimationView3;
                    this.label = 2;
                    objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, mY3jR, this);
                    if (objDUI84 != coroutine_suspended) {
                        riveAnimationView = riveAnimationView3;
                        bArr = (byte[]) objDUI84;
                        riveAnimationView2 = riveAnimationView;
                        RiveAnimationView.setRiveBytes$default(riveAnimationView2, bArr, this.$params.getArtboard(), null, (String) CollectionsKt.firstOrNull((List) this.$requestedStateMachines), false, !this.$params.getDataBinding().isEmpty(), null, null, null, 468, null);
                        if (this.$requestedStateMachines.size() > 1) {
                            while (r2.hasNext()) {
                                Result.Companion companion4 = Result.INSTANCE;
                                RiveAnimationView.play$default(riveAnimationView2, str, (Loop) null, (Direction) null, true, false, 22, (Object) null);
                                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                                thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                                if (thM432exceptionOrNullimpl != null) {
                                    thM432exceptionOrNullimpl.getMessage();
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                } else {
                    UjGBKKw ujGBKKwAXYSYCVY2 = Q5YIo.aXYSYCVY();
                    C1230AAnYcst c1230AAnYcst = new C1230AAnYcst(this.$context, this.$params, null);
                    this.L$0 = qLaNltKD;
                    this.L$1 = riveAnimationView3;
                    this.label = 3;
                    objDUI85 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY2, c1230AAnYcst, this);
                    if (objDUI85 != coroutine_suspended) {
                        riveAnimationView = riveAnimationView3;
                        bArr = (byte[]) objDUI85;
                        riveAnimationView2 = riveAnimationView;
                        RiveAnimationView.setRiveBytes$default(riveAnimationView2, bArr, this.$params.getArtboard(), null, (String) CollectionsKt.firstOrNull((List) this.$requestedStateMachines), false, !this.$params.getDataBinding().isEmpty(), null, null, null, 468, null);
                        if (this.$requestedStateMachines.size() > 1) {
                            while (r2.hasNext()) {
                                Result.Companion companion5 = Result.INSTANCE;
                                RiveAnimationView.play$default(riveAnimationView2, str, (Loop) null, (Direction) null, true, false, 22, (Object) null);
                                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                                thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                                if (thM432exceptionOrNullimpl != null) {
                                    thM432exceptionOrNullimpl.getMessage();
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable th3) {
                this.$params.getSrc();
                Function1<SprintRiveEvent, Unit> function1 = this.$onEvent;
                String message = th3.getMessage();
                if (message == null && (message = Reflection.getOrCreateKotlinClass(th3.getClass()).getSimpleName()) == null) {
                    message = "load failed";
                }
                function1.invoke(new SprintRiveEvent.LoadFailed(message));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements RiveInputController {
        public final /* synthetic */ List aXYSYCVY;
        public final /* synthetic */ RiveAnimationView eszJ2B0a;

        public GU39Hcg(RiveAnimationView riveAnimationView, List list) {
            this.eszJ2B0a = riveAnimationView;
            this.aXYSYCVY = list;
        }

        @Override // com.paytm.sprint.sdk.motion.RiveInputController
        public void applyInput(String input, String str, String str2) {
            List listListOf;
            Intrinsics.checkNotNullParameter(input, "input");
            List listYxejkub = Lx1jI.eszJ2B0a.yxejkub(this.eszJ2B0a, this.aXYSYCVY);
            if (listYxejkub.isEmpty()) {
                return;
            }
            if (str2 != null && (listListOf = CollectionsKt.listOf(str2)) != null) {
                listYxejkub = listListOf;
            }
            RiveAnimationView riveAnimationView = this.eszJ2B0a;
            Iterator it2 = listYxejkub.iterator();
            while (it2.hasNext()) {
                Lx1jI.eszJ2B0a.rjljd6i(riveAnimationView, (String) it2.next(), input, str);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ SprintRiveParams $params;
        final /* synthetic */ FjjWA4N $viewRef;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(FjjWA4N fjjWA4N, SprintRiveParams sprintRiveParams, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$viewRef = fjjWA4N;
            this.$params = sprintRiveParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$viewRef, this.$params, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RiveAnimationView riveAnimationView = (RiveAnimationView) this.$viewRef.getValue();
            if (riveAnimationView == null) {
                return Unit.INSTANCE;
            }
            for (Map.Entry<String, String> entry : this.$params.getTextRuns().entrySet()) {
                Lx1jI.eszJ2B0a.zPJpxWz(riveAnimationView, entry.getKey(), entry.getValue());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.motion.Lx1jI$Lx1jI, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1231Lx1jI implements UvR31Td {
        public final /* synthetic */ W7Cnq5 aXYSYCVY;
        public final /* synthetic */ XbU7b eLbhX59K;
        public final /* synthetic */ RiveAnimationView eszJ2B0a;
        public final /* synthetic */ String zDWsfFRp;

        public C1231Lx1jI(RiveAnimationView riveAnimationView, W7Cnq5 w7Cnq5, XbU7b xbU7b, String str) {
            this.eszJ2B0a = riveAnimationView;
            this.aXYSYCVY = w7Cnq5;
            this.eLbhX59K = xbU7b;
            this.zDWsfFRp = str;
        }

        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
            this.eszJ2B0a.unregisterListener((RiveFileController.Listener) this.aXYSYCVY);
            this.eszJ2B0a.removeEventListener(this.eLbhX59K);
            String str = this.zDWsfFRp;
            if (str != null) {
                SprintRiveInputRegistry.INSTANCE.unregister(str);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Pair mTWLV(String str) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null);
            if (iIndexOf$default <= 0 || iIndexOf$default == str.length() - 1) {
                return TuplesKt.to(null, str);
            }
            String strSubstring = str.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = str.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return TuplesKt.to(strSubstring, strSubstring2);
        }

        public final void oZ7qYn(ViewModelInstance viewModelInstance, String str, String str2) {
            Object objM429constructorimpl;
            Object objM429constructorimpl2;
            Object objM429constructorimpl3;
            Object objM429constructorimpl4;
            Object objM429constructorimpl5;
            Object objM429constructorimpl6;
            Object objM429constructorimpl7;
            Object objM429constructorimpl8;
            Object objM429constructorimpl9;
            Object objM429constructorimpl10;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(viewModelInstance.getNumberProperty(str));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            ViewModelNumberProperty viewModelNumberProperty = (ViewModelNumberProperty) objM429constructorimpl;
            if (viewModelNumberProperty != null) {
                Float floatOrNull = StringsKt.toFloatOrNull(str2);
                if (floatOrNull == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("dataBinding number('");
                    sb2.append(str);
                    sb2.append("'='");
                    sb2.append(str2);
                    sb2.append("') — value not numeric");
                    return;
                }
                MY3jR mY3jR = Lx1jI.eszJ2B0a;
                try {
                    viewModelNumberProperty.setValue(floatOrNull);
                    objM429constructorimpl10 = Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl10 = Result.m429constructorimpl(ResultKt.createFailure(th3));
                }
                Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl10);
                if (thM432exceptionOrNullimpl != null) {
                    thM432exceptionOrNullimpl.getMessage();
                }
                Result.m428boximpl(objM429constructorimpl10);
                return;
            }
            try {
                objM429constructorimpl2 = Result.m429constructorimpl(viewModelInstance.getBooleanProperty(str));
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th4));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                objM429constructorimpl2 = null;
            }
            ViewModelBooleanProperty viewModelBooleanProperty = (ViewModelBooleanProperty) objM429constructorimpl2;
            if (viewModelBooleanProperty != null) {
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "true")) {
                    MY3jR mY3jR2 = Lx1jI.eszJ2B0a;
                    try {
                        viewModelBooleanProperty.setValue(Boolean.TRUE);
                        objM429constructorimpl9 = Result.m429constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th5) {
                        Result.Companion companion5 = Result.INSTANCE;
                        objM429constructorimpl9 = Result.m429constructorimpl(ResultKt.createFailure(th5));
                    }
                    Result.m428boximpl(objM429constructorimpl9);
                    return;
                }
                if (!Intrinsics.areEqual(lowerCase, SDKConstants.FALSE)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("dataBinding bool('");
                    sb3.append(str);
                    sb3.append("'='");
                    sb3.append(str2);
                    sb3.append("') — not 'true'/'false'");
                    return;
                }
                MY3jR mY3jR3 = Lx1jI.eszJ2B0a;
                try {
                    viewModelBooleanProperty.setValue(Boolean.FALSE);
                    objM429constructorimpl8 = Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th6) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM429constructorimpl8 = Result.m429constructorimpl(ResultKt.createFailure(th6));
                }
                Result.m428boximpl(objM429constructorimpl8);
                return;
            }
            try {
                objM429constructorimpl3 = Result.m429constructorimpl(viewModelInstance.getColorProperty(str));
            } catch (Throwable th7) {
                Result.Companion companion7 = Result.INSTANCE;
                objM429constructorimpl3 = Result.m429constructorimpl(ResultKt.createFailure(th7));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl3)) {
                objM429constructorimpl3 = null;
            }
            ViewModelColorProperty viewModelColorProperty = (ViewModelColorProperty) objM429constructorimpl3;
            if (viewModelColorProperty != null) {
                Integer numUTIfLNK0 = Lx1jI.eszJ2B0a.uTIfLNK0(str2);
                if (numUTIfLNK0 == null) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("dataBinding color('");
                    sb4.append(str);
                    sb4.append("'='");
                    sb4.append(str2);
                    sb4.append("') — not '#RRGGBB' or '#AARRGGBB'");
                    return;
                }
                try {
                    viewModelColorProperty.setValue(numUTIfLNK0);
                    objM429constructorimpl7 = Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th8) {
                    Result.Companion companion8 = Result.INSTANCE;
                    objM429constructorimpl7 = Result.m429constructorimpl(ResultKt.createFailure(th8));
                }
                Throwable thM432exceptionOrNullimpl2 = Result.m432exceptionOrNullimpl(objM429constructorimpl7);
                if (thM432exceptionOrNullimpl2 != null) {
                    thM432exceptionOrNullimpl2.getMessage();
                }
                Result.m428boximpl(objM429constructorimpl7);
                return;
            }
            try {
                objM429constructorimpl4 = Result.m429constructorimpl(viewModelInstance.getEnumProperty(str));
            } catch (Throwable th9) {
                Result.Companion companion9 = Result.INSTANCE;
                objM429constructorimpl4 = Result.m429constructorimpl(ResultKt.createFailure(th9));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl4)) {
                objM429constructorimpl4 = null;
            }
            ViewModelEnumProperty viewModelEnumProperty = (ViewModelEnumProperty) objM429constructorimpl4;
            if (viewModelEnumProperty != null) {
                MY3jR mY3jR4 = Lx1jI.eszJ2B0a;
                try {
                    viewModelEnumProperty.setValue(str2);
                    objM429constructorimpl6 = Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th10) {
                    Result.Companion companion10 = Result.INSTANCE;
                    objM429constructorimpl6 = Result.m429constructorimpl(ResultKt.createFailure(th10));
                }
                Throwable thM432exceptionOrNullimpl3 = Result.m432exceptionOrNullimpl(objM429constructorimpl6);
                if (thM432exceptionOrNullimpl3 != null) {
                    thM432exceptionOrNullimpl3.getMessage();
                    return;
                }
                return;
            }
            try {
                objM429constructorimpl5 = Result.m429constructorimpl(viewModelInstance.getStringProperty(str));
            } catch (Throwable th11) {
                Result.Companion companion11 = Result.INSTANCE;
                objM429constructorimpl5 = Result.m429constructorimpl(ResultKt.createFailure(th11));
            }
            ViewModelStringProperty viewModelStringProperty = (ViewModelStringProperty) (Result.m435isFailureimpl(objM429constructorimpl5) ? null : objM429constructorimpl5);
            if (viewModelStringProperty != null) {
                MY3jR mY3jR5 = Lx1jI.eszJ2B0a;
                try {
                    viewModelStringProperty.setValue(str2);
                    Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th12) {
                    Result.Companion companion12 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th12));
                }
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final Fit q1ORKN(String str) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -1878688491:
                    if (!lowerCase.equals("fit_height")) {
                        return null;
                    }
                    return Fit.FIT_HEIGHT;
                case -1877444372:
                    if (!lowerCase.equals("scaledown")) {
                        return null;
                    }
                    return Fit.SCALE_DOWN;
                case -1109722326:
                    if (lowerCase.equals("layout")) {
                        return Fit.LAYOUT;
                    }
                    return null;
                case -489257899:
                    if (!lowerCase.equals("fitwidth")) {
                        return null;
                    }
                    return Fit.FIT_WIDTH;
                case 3143043:
                    if (lowerCase.equals("fill")) {
                        return Fit.FILL;
                    }
                    return null;
                case 3387192:
                    if (lowerCase.equals("none")) {
                        return Fit.NONE;
                    }
                    return null;
                case 94852023:
                    if (lowerCase.equals("cover")) {
                        return Fit.COVER;
                    }
                    return null;
                case 951526612:
                    if (lowerCase.equals("contain")) {
                        return Fit.CONTAIN;
                    }
                    return null;
                case 1338838040:
                    if (!lowerCase.equals("fit_width")) {
                        return null;
                    }
                    return Fit.FIT_WIDTH;
                case 1579879544:
                    if (!lowerCase.equals("fitheight")) {
                        return null;
                    }
                    return Fit.FIT_HEIGHT;
                case 1923814007:
                    if (!lowerCase.equals("scale_down")) {
                        return null;
                    }
                    return Fit.SCALE_DOWN;
                default:
                    return null;
            }
        }

        public final void rjljd6i(RiveAnimationView riveAnimationView, String str, String str2, String str3) {
            try {
                if (str3 == null) {
                    riveAnimationView.fireState(str, str2);
                    return;
                }
                if (StringsKt.equals(str3, "true", true)) {
                    riveAnimationView.setBooleanState(str, str2, true);
                    return;
                }
                if (StringsKt.equals(str3, SDKConstants.FALSE, true)) {
                    riveAnimationView.setBooleanState(str, str2, false);
                    return;
                }
                Float floatOrNull = StringsKt.toFloatOrNull(str3);
                if (floatOrNull != null) {
                    riveAnimationView.setNumberState(str, str2, floatOrNull.floatValue());
                }
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }

        public final Integer uTIfLNK0(String str) {
            if (!StringsKt.startsWith$default(str, "#", false, 2, (Object) null)) {
                return null;
            }
            String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "#");
            try {
                int length = strRemovePrefix.length();
                if (length == 6) {
                    return Integer.valueOf((((int) Long.parseLong(strRemovePrefix, CharsKt.checkRadix(16))) & 16777215) | p497q7.SFMiYa.QR_KEY_BLACK);
                }
                if (length != 8) {
                    return null;
                }
                return Integer.valueOf((int) Long.parseLong(strRemovePrefix, CharsKt.checkRadix(16)));
            } catch (NumberFormatException unused) {
                return null;
            }
        }

        public final void uYRSwDm(RiveAnimationView riveAnimationView, List list, String str, String str2) {
            List listListOf;
            Pair pairMTWLV = mTWLV(str);
            String str3 = (String) pairMTWLV.component1();
            String str4 = (String) pairMTWLV.component2();
            if (str3 != null && (listListOf = CollectionsKt.listOf(str3)) != null) {
                list = listListOf;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Lx1jI.eszJ2B0a.rjljd6i(riveAnimationView, (String) it2.next(), str4, str2);
            }
        }

        public final List yxejkub(RiveAnimationView riveAnimationView, List list) {
            Object objM429constructorimpl;
            if (!list.isEmpty()) {
                return list;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                List<StateMachineInstance> stateMachines = riveAnimationView.getStateMachines();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(stateMachines, 10));
                Iterator<T> it2 = stateMachines.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((StateMachineInstance) it2.next()).getName());
                }
                objM429constructorimpl = Result.m429constructorimpl(arrayList);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = listEmptyList;
            }
            return (List) objM429constructorimpl;
        }

        public final void zPJpxWz(RiveAnimationView riveAnimationView, String str, String str2) {
            try {
                riveAnimationView.setTextRunValue(str, str2);
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }

        public MY3jR() {
        }

        public final Alignment qLLw0g(String str) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -1699597560:
                    if (!lowerCase.equals("bottom_right")) {
                        return null;
                    }
                    return Alignment.BOTTOM_RIGHT;
                case -1681838926:
                    if (!lowerCase.equals("bottomleft")) {
                        return null;
                    }
                    return Alignment.BOTTOM_LEFT;
                case -1596925376:
                    if (!lowerCase.equals("bottomcenter")) {
                        return null;
                    }
                    return Alignment.BOTTOM_CENTER;
                case -1580828439:
                    if (!lowerCase.equals("bottom_center")) {
                        return null;
                    }
                    return Alignment.BOTTOM_CENTER;
                case -1383228885:
                    if (!lowerCase.equals("bottom")) {
                        return null;
                    }
                    return Alignment.BOTTOM_CENTER;
                case -1364013995:
                    if (lowerCase.equals(SFConstants.CENTER)) {
                        return Alignment.CENTER;
                    }
                    return null;
                case -1139167524:
                    if (!lowerCase.equals("topleft")) {
                        return null;
                    }
                    return Alignment.TOP_LEFT;
                case -1113993601:
                    if (!lowerCase.equals("top_center")) {
                        return null;
                    }
                    return Alignment.TOP_CENTER;
                case -966253391:
                    if (!lowerCase.equals("top_left")) {
                        return null;
                    }
                    return Alignment.TOP_LEFT;
                case -948793881:
                    if (!lowerCase.equals("topright")) {
                        return null;
                    }
                    return Alignment.TOP_RIGHT;
                case -609197669:
                    if (!lowerCase.equals("bottom_left")) {
                        return null;
                    }
                    return Alignment.BOTTOM_LEFT;
                case -591738159:
                    if (!lowerCase.equals("bottomright")) {
                        return null;
                    }
                    return Alignment.BOTTOM_RIGHT;
                case 115029:
                    if (!lowerCase.equals(SFConstants.TOP)) {
                        return null;
                    }
                    return Alignment.TOP_CENTER;
                case 3317767:
                    if (!lowerCase.equals(SFConstants.LEFT)) {
                        return null;
                    }
                    return Alignment.CENTER_LEFT;
                case 108511772:
                    if (!lowerCase.equals(SFConstants.RIGHT)) {
                        return null;
                    }
                    return Alignment.CENTER_RIGHT;
                case 116576946:
                    if (!lowerCase.equals("top_right")) {
                        return null;
                    }
                    return Alignment.TOP_RIGHT;
                case 219249130:
                    if (!lowerCase.equals(lLImZ.hfs)) {
                        return null;
                    }
                    return Alignment.TOP_CENTER;
                case 292527538:
                    if (!lowerCase.equals("center_right")) {
                        return null;
                    }
                    return Alignment.CENTER_RIGHT;
                case 1162688988:
                    if (!lowerCase.equals("centerleft")) {
                        return null;
                    }
                    return Alignment.CENTER_LEFT;
                case 1671821745:
                    if (!lowerCase.equals("center_left")) {
                        return null;
                    }
                    return Alignment.CENTER_LEFT;
                case 1689281255:
                    if (!lowerCase.equals("centerright")) {
                        return null;
                    }
                    return Alignment.CENTER_RIGHT;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ SprintRiveParams $params;
        final /* synthetic */ FjjWA4N $viewRef;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(SprintRiveParams sprintRiveParams, FjjWA4N fjjWA4N, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$params = sprintRiveParams;
            this.$viewRef = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$params, this.$viewRef, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$params.getDataBinding().isEmpty()) {
                return Unit.INSTANCE;
            }
            RiveAnimationView riveAnimationView = (RiveAnimationView) this.$viewRef.getValue();
            if (riveAnimationView == null) {
                return Unit.INSTANCE;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                StateMachineInstance stateMachineInstance = (StateMachineInstance) CollectionsKt.firstOrNull((List) riveAnimationView.getStateMachines());
                objM429constructorimpl = Result.m429constructorimpl(stateMachineInstance != null ? stateMachineInstance.getViewModelInstance() : null);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            ViewModelInstance viewModelInstance = (ViewModelInstance) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
            if (viewModelInstance == null) {
                return Unit.INSTANCE;
            }
            for (Map.Entry<String, String> entry : this.$params.getDataBinding().entrySet()) {
                Lx1jI.eszJ2B0a.oZ7qYn(viewModelInstance, entry.getKey(), entry.getValue());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ SprintRiveParams $params;
        final /* synthetic */ List<String> $requestedStateMachines;
        final /* synthetic */ FjjWA4N $viewRef;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(FjjWA4N fjjWA4N, List<String> list, SprintRiveParams sprintRiveParams, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$viewRef = fjjWA4N;
            this.$requestedStateMachines = list;
            this.$params = sprintRiveParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$viewRef, this.$requestedStateMachines, this.$params, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RiveAnimationView riveAnimationView = (RiveAnimationView) this.$viewRef.getValue();
            if (riveAnimationView == null) {
                return Unit.INSTANCE;
            }
            List listYxejkub = Lx1jI.eszJ2B0a.yxejkub(riveAnimationView, this.$requestedStateMachines);
            if (listYxejkub.isEmpty()) {
                return Unit.INSTANCE;
            }
            for (Map.Entry<String, String> entry : this.$params.getInputs().entrySet()) {
                Lx1jI.eszJ2B0a.uYRSwDm(riveAnimationView, listYxejkub, entry.getKey(), entry.getValue());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RiveFileController.RiveEventListener {
        public final /* synthetic */ Function1 eszJ2B0a;

        public XbU7b(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.RiveEventListener
        public void notifyEvent(RiveEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            Function1 function1 = this.eszJ2B0a;
            String name = event.getName();
            HashMap<String, Object> properties = event.getProperties();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(properties.size()));
            Iterator<T> it2 = properties.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put((String) entry.getKey(), entry.getValue());
            }
            function1.invoke(new SprintRiveEvent.Custom(name, linkedHashMap));
        }
    }

    public static final boolean ivfTYNl(View view, MotionEvent motionEvent) {
        ViewParent parent;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            ViewParent parent2 = view.getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && (parent = view.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        return false;
    }

    public static final UvR31Td osx7Pl0E(FjjWA4N fjjWA4N, String str, Function1 function1, List list, O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        RiveAnimationView riveAnimationView = (RiveAnimationView) fjjWA4N.getValue();
        if (riveAnimationView == null) {
            new HicDZW();
            return new JQAVH();
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5(function1);
        XbU7b xbU7b = new XbU7b(function1);
        riveAnimationView.registerListener((RiveFileController.Listener) w7Cnq5);
        riveAnimationView.addEventListener(xbU7b);
        if (str != null) {
            SprintRiveInputRegistry.INSTANCE.register(str, new GU39Hcg(riveAnimationView, list));
        } else {
            str = null;
        }
        return new C1231Lx1jI(riveAnimationView, w7Cnq5, xbU7b, str);
    }

    public static final RiveAnimationView zDWsfFRp(SprintRiveParams sprintRiveParams, List list, FjjWA4N fjjWA4N, Context ctx) {
        Alignment alignmentQLLw0g;
        Fit fitQ1ORKN;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        RiveAnimationView.Builder rendererType = new RiveAnimationView.Builder(ctx).setAutoplay(sprintRiveParams.getAutoplay()).setRendererType(sprintRiveParams.getHardwareBitmap() ? RendererType.Canvas : RendererType.Rive);
        String artboard = sprintRiveParams.getArtboard();
        if (artboard != null) {
            rendererType.setArtboardName(artboard);
        }
        String str = (String) CollectionsKt.firstOrNull(list);
        if (str != null) {
            rendererType.setStateMachineName(str);
        }
        String fit = sprintRiveParams.getFit();
        if (fit != null && (fitQ1ORKN = eszJ2B0a.q1ORKN(fit)) != null) {
            rendererType.setFit(fitQ1ORKN);
        }
        String alignment = sprintRiveParams.getAlignment();
        if (alignment != null && (alignmentQLLw0g = eszJ2B0a.qLLw0g(alignment)) != null) {
            rendererType.setAlignment(alignmentQLLw0g);
        }
        if (!sprintRiveParams.getDataBinding().isEmpty()) {
            rendererType.setAutoBind(true);
        }
        RiveAnimationView riveAnimationViewBuild = rendererType.build();
        riveAnimationViewBuild.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        riveAnimationViewBuild.setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.sprint.motion.JQAVH
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return Lx1jI.ivfTYNl(view, motionEvent);
            }
        });
        fjjWA4N.setValue(riveAnimationViewBuild);
        return riveAnimationViewBuild;
    }

    @Override // com.paytm.sprint.sdk.motion.SprintComposeRiveDelegate
    public void Render(androidx.compose.ui.JQAVH modifier, final SprintRiveParams params, final String str, final Function1 onEvent, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Object aAnYcst;
        int i11;
        SprintRiveParams sprintRiveParams;
        FjjWA4N fjjWA4N;
        final FjjWA4N fjjWA4N2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        sFMiYa.rJCQt16(-1075232689);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1075232689, i10, -1, "com.paytm.sprint.motion.RiveDefaultDelegate.Render (RiveDefaultDelegate.kt:55)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        sFMiYa.rJCQt16(-727485185);
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = dUI84();
            sFMiYa.z3luKc(objSgXstV);
        }
        final FjjWA4N fjjWA4N3 = (FjjWA4N) objSgXstV;
        sFMiYa.uYRSwDm();
        Object src = params.getSrc();
        Object stateMachines = params.getStateMachines();
        sFMiYa.rJCQt16(-727483003);
        boolean zMTWLV = sFMiYa.mTWLV(src) | sFMiYa.mTWLV(stateMachines);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = params.getStateMachines();
            sFMiYa.z3luKc(objSgXstV2);
        }
        final List list = (List) objSgXstV2;
        sFMiYa.uYRSwDm();
        sFMiYa.rJCQt16(-727475918);
        int i12 = (i10 & 112) ^ 48;
        boolean z10 = true;
        boolean zANB31q = ((i12 > 32 && sFMiYa.aNB31q(params)) || (i10 & 48) == 32) | sFMiYa.aNB31q(list);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = new Function1() { // from class: com.paytm.sprint.motion.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Lx1jI.zDWsfFRp(params, list, fjjWA4N3, (Context) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV3);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a((Function1) objSgXstV3, modifier, null, sFMiYa, (i10 << 3) & 112, 4);
        String src2 = params.getSrc();
        List<String> stateMachines2 = params.getStateMachines();
        sFMiYa.rJCQt16(-727383470);
        int i13 = (i10 & 7168) ^ 3072;
        boolean zANB31q2 = ((i13 > 2048 && sFMiYa.mTWLV(onEvent)) || (i10 & 3072) == 2048) | ((i12 > 32 && sFMiYa.aNB31q(params)) || (i10 & 48) == 32) | sFMiYa.aNB31q(context) | sFMiYa.aNB31q(list);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (zANB31q2 || objSgXstV4 == mY3jR.eszJ2B0a()) {
            i11 = 0;
            aAnYcst = new AAnYcst(params, list, onEvent, fjjWA4N3, context, null);
            sprintRiveParams = params;
            fjjWA4N = fjjWA4N3;
            sFMiYa.z3luKc(aAnYcst);
        } else {
            fjjWA4N = fjjWA4N3;
            aAnYcst = objSgXstV4;
            sprintRiveParams = params;
            i11 = 0;
        }
        sFMiYa.uYRSwDm();
        CWlPQz9u.osx7Pl0E(src2, stateMachines2, (Function2) aAnYcst, sFMiYa, i11);
        Map<String, String> inputs = sprintRiveParams.getInputs();
        Object value = fjjWA4N.getValue();
        sFMiYa.rJCQt16(-727319296);
        int i14 = (sFMiYa.aNB31q(list) ? 1 : 0) | (((i12 <= 32 || !sFMiYa.aNB31q(sprintRiveParams)) && (i10 & 48) != 32) ? i11 : 1);
        Object objSgXstV5 = sFMiYa.sgXstV();
        if (i14 != 0 || objSgXstV5 == mY3jR.eszJ2B0a()) {
            objSgXstV5 = new RFQ3AA8(fjjWA4N, list, sprintRiveParams, null);
            sFMiYa.z3luKc(objSgXstV5);
        }
        sFMiYa.uYRSwDm();
        int i15 = RiveAnimationView.$stable;
        FjjWA4N fjjWA4N4 = fjjWA4N;
        CWlPQz9u.ivfTYNl(inputs, value, list, (Function2) objSgXstV5, sFMiYa, i15 << 3);
        Map<String, String> textRuns = sprintRiveParams.getTextRuns();
        Object value2 = fjjWA4N4.getValue();
        sFMiYa.rJCQt16(-727299676);
        int i16 = ((i12 <= 32 || !sFMiYa.aNB31q(sprintRiveParams)) && (i10 & 48) != 32) ? i11 : 1;
        Object objSgXstV6 = sFMiYa.sgXstV();
        if (i16 != 0 || objSgXstV6 == mY3jR.eszJ2B0a()) {
            fjjWA4N2 = fjjWA4N4;
            objSgXstV6 = new LNd998w(fjjWA4N2, sprintRiveParams, null);
            sFMiYa.z3luKc(objSgXstV6);
        } else {
            fjjWA4N2 = fjjWA4N4;
        }
        sFMiYa.uYRSwDm();
        CWlPQz9u.osx7Pl0E(textRuns, value2, (Function2) objSgXstV6, sFMiYa, i15 << 3);
        Map<String, String> dataBinding = sprintRiveParams.getDataBinding();
        Object value3 = fjjWA4N2.getValue();
        sFMiYa.rJCQt16(-727278275);
        boolean z11 = (i12 > 32 && sFMiYa.aNB31q(sprintRiveParams)) || (i10 & 48) == 32;
        Object objSgXstV7 = sFMiYa.sgXstV();
        if (z11 || objSgXstV7 == mY3jR.eszJ2B0a()) {
            objSgXstV7 = new N1vNRFSd(sprintRiveParams, fjjWA4N2, null);
            sFMiYa.z3luKc(objSgXstV7);
        }
        sFMiYa.uYRSwDm();
        CWlPQz9u.osx7Pl0E(dataBinding, value3, (Function2) objSgXstV7, sFMiYa, i15 << 3);
        Object value4 = fjjWA4N2.getValue();
        sFMiYa.rJCQt16(-727258859);
        boolean z12 = (i13 > 2048 && sFMiYa.mTWLV(onEvent)) || (i10 & 3072) == 2048;
        if ((((i10 & 896) ^ 384) <= 256 || !sFMiYa.mTWLV(str)) && (i10 & 384) != 256) {
            z10 = false;
        }
        boolean zANB31q3 = z12 | z10 | sFMiYa.aNB31q(list);
        Object objSgXstV8 = sFMiYa.sgXstV();
        if (zANB31q3 || objSgXstV8 == mY3jR.eszJ2B0a()) {
            objSgXstV8 = new Function1() { // from class: com.paytm.sprint.motion.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Lx1jI.osx7Pl0E(fjjWA4N2, str, onEvent, list, (O0DWnU) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV8);
        }
        sFMiYa.uYRSwDm();
        CWlPQz9u.eszJ2B0a(value4, str, list, (Function1) objSgXstV8, sFMiYa, i15 | ((i10 >> 3) & 112));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public final FjjWA4N dUI84() {
        return AWBQ0Hz.ivfTYNl(null, null, 2, null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements UvR31Td {
        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements UvR31Td {
        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements RiveFileController.Listener {
        public final /* synthetic */ Function1 eszJ2B0a;

        public W7Cnq5(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyLoop(PlayableInstance p10) {
            Intrinsics.checkNotNullParameter(p10, "p");
            this.eszJ2B0a.invoke(SprintRiveEvent.LoopCompleted.INSTANCE);
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyPause(PlayableInstance p10) {
            Intrinsics.checkNotNullParameter(p10, "p");
            this.eszJ2B0a.invoke(SprintRiveEvent.Paused.INSTANCE);
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyPlay(PlayableInstance p10) {
            Intrinsics.checkNotNullParameter(p10, "p");
            this.eszJ2B0a.invoke(SprintRiveEvent.Started.INSTANCE);
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyStateChanged(String machineName, String stateName) {
            Intrinsics.checkNotNullParameter(machineName, "machineName");
            Intrinsics.checkNotNullParameter(stateName, "stateName");
            this.eszJ2B0a.invoke(new SprintRiveEvent.StateChanged(machineName, stateName));
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyStop(PlayableInstance p10) {
            Intrinsics.checkNotNullParameter(p10, "p");
            this.eszJ2B0a.invoke(SprintRiveEvent.Stopped.INSTANCE);
        }

        @Override // app.rive.runtime.kotlin.controllers.RiveFileController.Listener
        public void notifyAdvance(float f10) {
        }
    }
}
