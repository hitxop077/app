package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.PNhZ1c;
import androidx.compose.foundation.TPlO3;
import androidx.compose.foundation.ZQB7k;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class I1KGSb0S {
    public static final Function1 eszJ2B0a = MY3jR.INSTANCE;
    public static final Qq2TyU2J aXYSYCVY = new RFQ3AA8();
    public static final androidx.compose.ui.VVpVRy eLbhX59K = new AAnYcst();
    public static final LNd998w zDWsfFRp = new LNd998w();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.compose.ui.VVpVRy {
        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public Object fold(Object obj, Function2 function2) {
            return androidx.compose.ui.VVpVRy.MY3jR.eszJ2B0a(this, obj, function2);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public CoroutineContext.Element get(CoroutineContext.Key key) {
            return androidx.compose.ui.VVpVRy.MY3jR.aXYSYCVY(this, key);
        }

        @Override // androidx.compose.ui.VVpVRy
        public float jdF33N() {
            return 1.0f;
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public CoroutineContext minusKey(CoroutineContext.Key key) {
            return androidx.compose.ui.VVpVRy.MY3jR.eLbhX59K(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public CoroutineContext plus(CoroutineContext coroutineContext) {
            return androidx.compose.ui.VVpVRy.MY3jR.zDWsfFRp(this, coroutineContext);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements fxz8mb.LNd998w {
        @Override // fxz8mb.LNd998w
        public float getDensity() {
            return 1.0f;
        }

        @Override // fxz8mb.Bv3FS
        public float hdY4U1I() {
            return 1.0f;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn) {
            return Boolean.valueOf(!androidx.compose.ui.input.pointer.O0DWnU.dUI84(iMpOqqn.uYRSwDm(), androidx.compose.ui.input.pointer.O0DWnU.eszJ2B0a.aXYSYCVY()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return I1KGSb0S.zPJpxWz(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ long $offset;
        final /* synthetic */ Ref.FloatRef $previousValue;
        final /* synthetic */ QLaNltKD $this_semanticsScrollBy;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function2 {
            final /* synthetic */ PGzD6265 $$this$scroll;
            final /* synthetic */ Ref.FloatRef $previousValue;
            final /* synthetic */ QLaNltKD $this_semanticsScrollBy;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Ref.FloatRef floatRef, QLaNltKD qLaNltKD, PGzD6265 pGzD6265) {
                super(2);
                this.$previousValue = floatRef;
                this.$this_semanticsScrollBy = qLaNltKD;
                this.$$this$scroll = pGzD6265;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f10, float f11) {
                float f12 = f10 - this.$previousValue.element;
                QLaNltKD qLaNltKD = this.$this_semanticsScrollBy;
                this.$previousValue.element += qLaNltKD.oyaOvpOs(qLaNltKD.eTQUrp(this.$$this$scroll.aXYSYCVY(qLaNltKD.nyeBEo(qLaNltKD.oyaOvpOs(f12)), androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY())));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(QLaNltKD qLaNltKD, long j10, Ref.FloatRef floatRef, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$this_semanticsScrollBy = qLaNltKD;
            this.$offset = j10;
            this.$previousValue = floatRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = new XbU7b(this.$this_semanticsScrollBy, this.$offset, this.$previousValue, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PGzD6265 pGzD6265, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(pGzD6265, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PGzD6265 pGzD6265 = (PGzD6265) this.L$0;
                float fETQUrp = this.$this_semanticsScrollBy.eTQUrp(this.$offset);
                MY3jR mY3jR = new MY3jR(this.$previousValue, this.$this_semanticsScrollBy, pGzD6265);
                this.label = 1;
                if (PNhZ1c.ivfTYNl(0.0f, fETQUrp, 0.0f, null, mY3jR, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final androidx.compose.ui.JQAVH dUI84(androidx.compose.ui.JQAVH jqavh, UvR31Td uvR31Td, AliKj1I aliKj1I, boolean z10, boolean z11, H8UuVVi h8UuVVi, androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
        return oZ7qYn(jqavh, uvR31Td, aliKj1I, null, z10, z11, h8UuVVi, vVpVRy, null, 128, null);
    }

    public static final androidx.compose.ui.VVpVRy ivfTYNl() {
        return eLbhX59K;
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH oZ7qYn(androidx.compose.ui.JQAVH jqavh, UvR31Td uvR31Td, AliKj1I aliKj1I, TPlO3 tPlO3, boolean z10, boolean z11, H8UuVVi h8UuVVi, androidx.compose.foundation.interaction.VVpVRy vVpVRy, HicDZW hicDZW, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return osx7Pl0E(jqavh, uvR31Td, aliKj1I, tPlO3, z10, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? null : h8UuVVi, (i10 & 64) != 0 ? null : vVpVRy, (i10 & 128) != 0 ? null : hicDZW);
    }

    public static final androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, UvR31Td uvR31Td, AliKj1I aliKj1I, TPlO3 tPlO3, boolean z10, boolean z11, H8UuVVi h8UuVVi, androidx.compose.foundation.interaction.VVpVRy vVpVRy, HicDZW hicDZW) {
        return jqavh.ivfTYNl(new ScrollableElement(uvR31Td, aliKj1I, tPlO3, z10, z11, h8UuVVi, vVpVRy, hicDZW));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH rjljd6i(androidx.compose.ui.JQAVH jqavh, UvR31Td uvR31Td, AliKj1I aliKj1I, boolean z10, boolean z11, H8UuVVi h8UuVVi, androidx.compose.foundation.interaction.VVpVRy vVpVRy, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return dUI84(jqavh, uvR31Td, aliKj1I, z12, z11, (i10 & 16) != 0 ? null : h8UuVVi, (i10 & 32) != 0 ? null : vVpVRy);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object zPJpxWz(QLaNltKD qLaNltKD, long j10, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        Ref.FloatRef floatRef;
        QLaNltKD qLaNltKD2;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object obj = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            floatRef = new Ref.FloatRef();
            ZQB7k zQB7k = ZQB7k.Default;
            XbU7b xbU7b = new XbU7b(qLaNltKD, j10, floatRef, null);
            n1vNRFSd.L$0 = qLaNltKD;
            n1vNRFSd.L$1 = floatRef;
            n1vNRFSd.label = 1;
            if (qLaNltKD.bsO5Vo(zQB7k, xbU7b, n1vNRFSd) == coroutine_suspended) {
                return coroutine_suspended;
            }
            qLaNltKD2 = qLaNltKD;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.FloatRef floatRef2 = (Ref.FloatRef) n1vNRFSd.L$1;
            QLaNltKD qLaNltKD3 = (QLaNltKD) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(obj);
            floatRef = floatRef2;
            qLaNltKD2 = qLaNltKD3;
        }
        return fu36n3.W7Cnq5.zDWsfFRp(qLaNltKD2.nyeBEo(floatRef.element));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Qq2TyU2J {
        @Override // androidx.compose.foundation.gestures.Qq2TyU2J
        public float eszJ2B0a(float f10) {
            return f10;
        }
    }
}
