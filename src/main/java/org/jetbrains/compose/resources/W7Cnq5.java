package org.jetbrains.compose.resources;

import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.graphics.EmRtIy;
import androidx.compose.ui.graphics.ZwLPSrZ;
import androidx.compose.ui.platform.CuakH3s9;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class W7Cnq5 {
    public static final Lazy eszJ2B0a = LazyKt.lazy(MY3jR.INSTANCE);
    public static final Lazy aXYSYCVY = LazyKt.lazy(AAnYcst.INSTANCE);
    public static final Lazy eLbhX59K = LazyKt.lazy(RFQ3AA8.INSTANCE);
    public static final org.jetbrains.compose.resources.AAnYcst zDWsfFRp = new org.jetbrains.compose.resources.AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.ui.graphics.vector.LNd998w invoke() {
            float f10 = 1;
            return new androidx.compose.ui.graphics.vector.LNd998w.MY3jR("emptyImageVector", fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 1.0f, 1.0f, 0L, 0, false, 224, null).osx7Pl0E();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ fxz8mb.LNd998w $density;
        final /* synthetic */ org.jetbrains.compose.resources.N1vNRFSd $resource;
        final /* synthetic */ O5Z56VT6 $resourceReader;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ fxz8mb.LNd998w $density;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(fxz8mb.LNd998w lNd998w) {
                super(1);
                this.$density = lNd998w;
            }

            @Override // kotlin.jvm.functions.Function1
            public final org.jetbrains.compose.resources.XbU7b invoke(byte[] it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                org.jetbrains.compose.resources.GU39Hcg.aXYSYCVY(it2);
                return new org.jetbrains.compose.resources.XbU7b.AAnYcst(org.jetbrains.compose.resources.GU39Hcg.eLbhX59K(null, this.$density));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(org.jetbrains.compose.resources.N1vNRFSd n1vNRFSd, O5Z56VT6 o5z56vt6, fxz8mb.LNd998w lNd998w, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$resource = n1vNRFSd;
            this.$resourceReader = o5z56vt6;
            this.$density = lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = new GU39Hcg(this.$resource, this.$resourceReader, this.$density, continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String strAXYSYCVY = VI3TfJlk.osx7Pl0E(this.$resource, (U080F) this.L$0).aXYSYCVY();
                O5Z56VT6 o5z56vt6 = this.$resourceReader;
                MY3jR mY3jR = new MY3jR(this.$density);
                this.label = 1;
                obj = W7Cnq5.zPJpxWz(strAXYSYCVY, strAXYSYCVY, o5z56vt6, mY3jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.jetbrains.compose.resources.ImageCache.Svg");
            return ((org.jetbrains.compose.resources.XbU7b.AAnYcst) obj).eszJ2B0a();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(U080F u080f, Continuation<? super androidx.compose.ui.graphics.painter.LNd998w> continuation) {
            return ((GU39Hcg) create(u080f, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function0 {
        public static final HicDZW INSTANCE = new HicDZW();

        public HicDZW() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.ui.graphics.vector.LNd998w invoke() {
            return W7Cnq5.osx7Pl0E();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ fxz8mb.LNd998w $density;
        final /* synthetic */ org.jetbrains.compose.resources.N1vNRFSd $resource;
        final /* synthetic */ O5Z56VT6 $resourceReader;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ fxz8mb.LNd998w $density;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(fxz8mb.LNd998w lNd998w) {
                super(1);
                this.$density = lNd998w;
            }

            @Override // kotlin.jvm.functions.Function1
            public final org.jetbrains.compose.resources.XbU7b invoke(byte[] it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return new org.jetbrains.compose.resources.XbU7b.RFQ3AA8(org.jetbrains.compose.resources.vector.RFQ3AA8.rJCQt16(org.jetbrains.compose.resources.HicDZW.eszJ2B0a(it2), this.$density));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(org.jetbrains.compose.resources.N1vNRFSd n1vNRFSd, O5Z56VT6 o5z56vt6, fxz8mb.LNd998w lNd998w, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$resource = n1vNRFSd;
            this.$resourceReader = o5z56vt6;
            this.$density = lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = new JQAVH(this.$resource, this.$resourceReader, this.$density, continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String strAXYSYCVY = VI3TfJlk.osx7Pl0E(this.$resource, (U080F) this.L$0).aXYSYCVY();
                O5Z56VT6 o5z56vt6 = this.$resourceReader;
                MY3jR mY3jR = new MY3jR(this.$density);
                this.label = 1;
                obj = W7Cnq5.zPJpxWz(strAXYSYCVY, strAXYSYCVY, o5z56vt6, mY3jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.jetbrains.compose.resources.ImageCache.Vector");
            return ((org.jetbrains.compose.resources.XbU7b.RFQ3AA8) obj).eszJ2B0a();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(U080F u080f, Continuation<? super androidx.compose.ui.graphics.vector.LNd998w> continuation) {
            return ((JQAVH) create(u080f, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ZwLPSrZ invoke() {
            return W7Cnq5.ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ZwLPSrZ invoke() {
            return EmRtIy.aXYSYCVY(1, 1, 0, false, null, 28, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ org.jetbrains.compose.resources.N1vNRFSd $resource;
        final /* synthetic */ U080F $resourceEnvironment;
        final /* synthetic */ O5Z56VT6 $resourceReader;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ int $resourceDensity;
            final /* synthetic */ int $screenDensity;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(int i10, int i11) {
                super(1);
                this.$resourceDensity = i10;
                this.$screenDensity = i11;
            }

            @Override // kotlin.jvm.functions.Function1
            public final org.jetbrains.compose.resources.XbU7b invoke(byte[] it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return new org.jetbrains.compose.resources.XbU7b.MY3jR(org.jetbrains.compose.resources.GU39Hcg.eszJ2B0a(it2, this.$resourceDensity, this.$screenDensity));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(org.jetbrains.compose.resources.N1vNRFSd n1vNRFSd, U080F u080f, O5Z56VT6 o5z56vt6, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$resource = n1vNRFSd;
            this.$resourceEnvironment = u080f;
            this.$resourceReader = o5z56vt6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$resource, this.$resourceEnvironment, this.$resourceReader, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                NUIvmoc nUIvmocOsx7Pl0E = VI3TfJlk.osx7Pl0E(this.$resource, (U080F) this.L$0);
                Iterator it2 = nUIvmocOsx7Pl0E.eLbhX59K().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!(((Bv3FS) next) instanceof org.jetbrains.compose.resources.LNd998w));
                org.jetbrains.compose.resources.LNd998w lNd998w = next instanceof org.jetbrains.compose.resources.LNd998w ? (org.jetbrains.compose.resources.LNd998w) next : null;
                int dpi = lNd998w != null ? lNd998w.getDpi() : org.jetbrains.compose.resources.LNd998w.MDPI.getDpi();
                int dpi2 = this.$resourceEnvironment.eszJ2B0a().getDpi();
                String strAXYSYCVY = nUIvmocOsx7Pl0E.aXYSYCVY();
                String str = strAXYSYCVY + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + dpi2 + "dpi";
                O5Z56VT6 o5z56vt6 = this.$resourceReader;
                MY3jR mY3jR = new MY3jR(dpi, dpi2);
                this.label = 1;
                obj = W7Cnq5.zPJpxWz(strAXYSYCVY, str, o5z56vt6, mY3jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.jetbrains.compose.resources.ImageCache.Bitmap");
            return ((org.jetbrains.compose.resources.XbU7b.MY3jR) obj).eszJ2B0a();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(U080F u080f, Continuation<? super ZwLPSrZ> continuation) {
            return ((N1vNRFSd) create(u080f, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.ui.graphics.painter.MY3jR invoke() {
            return new androidx.compose.ui.graphics.painter.MY3jR(W7Cnq5.ivfTYNl(), 0L, 0L, 6, null);
        }
    }

    /* JADX INFO: renamed from: org.jetbrains.compose.resources.W7Cnq5$W7Cnq5, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2152W7Cnq5 extends Lambda implements Function0 {
        public static final C2152W7Cnq5 INSTANCE = new C2152W7Cnq5();

        public C2152W7Cnq5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.ui.graphics.painter.LNd998w invoke() {
            return W7Cnq5.dUI84();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function1 {
        final /* synthetic */ Function1<byte[], org.jetbrains.compose.resources.XbU7b> $decode;
        final /* synthetic */ String $path;
        final /* synthetic */ O5Z56VT6 $resourceReader;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Function1<? super byte[], ? extends org.jetbrains.compose.resources.XbU7b> function1, O5Z56VT6 o5z56vt6, String str, Continuation<? super XbU7b> continuation) {
            super(1, continuation);
            this.$decode = function1;
            this.$resourceReader = o5z56vt6;
            this.$path = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new XbU7b(this.$decode, this.$resourceReader, this.$path, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<byte[], org.jetbrains.compose.resources.XbU7b> function2 = this.$decode;
                O5Z56VT6 o5z56vt6 = this.$resourceReader;
                String str = this.$path;
                this.L$0 = function2;
                this.label = 1;
                Object objAXYSYCVY = o5z56vt6.aXYSYCVY(str, this);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function1 = function2;
                obj = objAXYSYCVY;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function1 = (Function1) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return function1.invoke(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super org.jetbrains.compose.resources.XbU7b> continuation) {
            return ((XbU7b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final androidx.compose.ui.graphics.painter.LNd998w dUI84() {
        return (androidx.compose.ui.graphics.painter.LNd998w) eLbhX59K.getValue();
    }

    public static final ZwLPSrZ ivfTYNl() {
        return (ZwLPSrZ) eszJ2B0a.getValue();
    }

    public static final ZwLPSrZ oZ7qYn(org.jetbrains.compose.resources.N1vNRFSd resource, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        sFMiYa.rJCQt16(1838739546);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1838739546, i10, -1, "org.jetbrains.compose.resources.imageResource (ImageResources.kt:56)");
        }
        O5Z56VT6 o5z56vt6EszJ2B0a = JmXmcSi.eszJ2B0a(AXWzg4r.aXYSYCVY(), sFMiYa, 6);
        U080F u080fDUI84 = VI3TfJlk.dUI84(sFMiYa, 0);
        ZwLPSrZ zwLPSrZRjljd6i = rjljd6i(Jg4Z0Io9.eszJ2B0a(resource, o5z56vt6EszJ2B0a, u080fDUI84, LNd998w.INSTANCE, new N1vNRFSd(resource, u080fDUI84, o5z56vt6EszJ2B0a, null), sFMiYa, (i10 & 14) | 35840));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return zwLPSrZRjljd6i;
    }

    public static final androidx.compose.ui.graphics.vector.LNd998w osx7Pl0E() {
        return (androidx.compose.ui.graphics.vector.LNd998w) aXYSYCVY.getValue();
    }

    public static final androidx.compose.ui.graphics.painter.LNd998w q1ORKN(org.jetbrains.compose.resources.N1vNRFSd n1vNRFSd, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(1371694195);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1371694195, i10, -1, "org.jetbrains.compose.resources.svgPainter (ImageResources.kt:106)");
        }
        O5Z56VT6 o5z56vt6EszJ2B0a = JmXmcSi.eszJ2B0a(AXWzg4r.aXYSYCVY(), sFMiYa, 6);
        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl());
        androidx.compose.ui.graphics.painter.LNd998w lNd998wUTIfLNK0 = uTIfLNK0(Jg4Z0Io9.eszJ2B0a(n1vNRFSd, o5z56vt6EszJ2B0a, lNd998w, C2152W7Cnq5.INSTANCE, new GU39Hcg(n1vNRFSd, o5z56vt6EszJ2B0a, lNd998w, null), sFMiYa, (i10 & 14) | 35840));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return lNd998wUTIfLNK0;
    }

    public static final androidx.compose.ui.graphics.painter.LNd998w qLLw0g(org.jetbrains.compose.resources.N1vNRFSd resource, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        sFMiYa.rJCQt16(-1508925367);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1508925367, i10, -1, "org.jetbrains.compose.resources.painterResource (ImageResources.kt:35)");
        }
        U080F u080fEszJ2B0a = ((org.jetbrains.compose.resources.RFQ3AA8) sFMiYa.gA0EO(VI3TfJlk.ivfTYNl())).eszJ2B0a(sFMiYa, 0);
        sFMiYa.rJCQt16(-1389301971);
        int i11 = i10 & 14;
        boolean zMTWLV = (((i11 ^ 6) > 4 && sFMiYa.mTWLV(resource)) || (i10 & 6) == 4) | sFMiYa.mTWLV(u080fEszJ2B0a);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = VI3TfJlk.osx7Pl0E(resource, u080fEszJ2B0a).aXYSYCVY();
            sFMiYa.z3luKc(objSgXstV);
        }
        String str = (String) objSgXstV;
        sFMiYa.uYRSwDm();
        if (StringsKt.endsWith(str, ".xml", true)) {
            sFMiYa.rJCQt16(-118556854);
            androidx.compose.ui.graphics.vector.Gyx10a gyx10aDUI84 = androidx.compose.ui.graphics.vector.NUIvmoc.dUI84(uYRSwDm(resource, sFMiYa, i11), sFMiYa, 0);
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return gyx10aDUI84;
        }
        if (StringsKt.endsWith(str, ".svg", true)) {
            sFMiYa.rJCQt16(-118445595);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wQ1ORKN = q1ORKN(resource, sFMiYa, i11);
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return lNd998wQ1ORKN;
        }
        sFMiYa.rJCQt16(-118396429);
        androidx.compose.ui.graphics.painter.MY3jR mY3jR = new androidx.compose.ui.graphics.painter.MY3jR(oZ7qYn(resource, sFMiYa, i11), 0L, 0L, 6, null);
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return mY3jR;
    }

    public static final ZwLPSrZ rjljd6i(QwG7ExJ qwG7ExJ) {
        return (ZwLPSrZ) qwG7ExJ.getValue();
    }

    public static final androidx.compose.ui.graphics.painter.LNd998w uTIfLNK0(QwG7ExJ qwG7ExJ) {
        return (androidx.compose.ui.graphics.painter.LNd998w) qwG7ExJ.getValue();
    }

    public static final androidx.compose.ui.graphics.vector.LNd998w uYRSwDm(org.jetbrains.compose.resources.N1vNRFSd resource, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        sFMiYa.rJCQt16(-1394399862);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1394399862, i10, -1, "org.jetbrains.compose.resources.vectorResource (ImageResources.kt:86)");
        }
        O5Z56VT6 o5z56vt6EszJ2B0a = JmXmcSi.eszJ2B0a(AXWzg4r.aXYSYCVY(), sFMiYa, 6);
        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl());
        androidx.compose.ui.graphics.vector.LNd998w lNd998wYxejkub = yxejkub(Jg4Z0Io9.eszJ2B0a(resource, o5z56vt6EszJ2B0a, lNd998w, HicDZW.INSTANCE, new JQAVH(resource, o5z56vt6EszJ2B0a, lNd998w, null), sFMiYa, (i10 & 14) | 35840));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return lNd998wYxejkub;
    }

    public static final androidx.compose.ui.graphics.vector.LNd998w yxejkub(QwG7ExJ qwG7ExJ) {
        return (androidx.compose.ui.graphics.vector.LNd998w) qwG7ExJ.getValue();
    }

    public static final Object zPJpxWz(String str, String str2, O5Z56VT6 o5z56vt6, Function1 function1, Continuation continuation) {
        return zDWsfFRp.eLbhX59K(str2, new XbU7b(function1, o5z56vt6, str, null), continuation);
    }
}
