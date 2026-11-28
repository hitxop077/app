package androidx.compose.foundation;

import androidx.compose.ui.graphics.ANa7XE;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements Kuh1mAB7 {
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.NUIvmoc {
        public boolean cOkM2;
        public boolean sRtu3PUY;
        public final androidx.compose.foundation.interaction.Lx1jI xnFvJEz;
        public boolean ytgMq;

        /* JADX INFO: renamed from: androidx.compose.foundation.JmXmcSi$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0324MY3jR extends SuspendLambda implements Function2 {
            int label;

            /* JADX INFO: renamed from: androidx.compose.foundation.JmXmcSi$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0325MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ Ref.IntRef gmzPK;
                public final /* synthetic */ Ref.IntRef njNibPNp;
                public final /* synthetic */ Ref.IntRef vo5p9AUA;
                public final /* synthetic */ MY3jR zYD7SXW6;

                public C0325MY3jR(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, MY3jR mY3jR) {
                    this.njNibPNp = intRef;
                    this.vo5p9AUA = intRef2;
                    this.gmzPK = intRef3;
                    this.zYD7SXW6 = mY3jR;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(androidx.compose.foundation.interaction.JQAVH jqavh, Continuation continuation) {
                    boolean z10 = true;
                    if (jqavh instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
                        this.njNibPNp.element++;
                    } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.RFQ3AA8) {
                        this.njNibPNp.element--;
                    } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.MY3jR) {
                        this.njNibPNp.element--;
                    } else if (jqavh instanceof androidx.compose.foundation.interaction.GU39Hcg) {
                        this.vo5p9AUA.element++;
                    } else if (jqavh instanceof androidx.compose.foundation.interaction.HicDZW) {
                        this.vo5p9AUA.element--;
                    } else if (jqavh instanceof androidx.compose.foundation.interaction.N1vNRFSd) {
                        this.gmzPK.element++;
                    } else if (jqavh instanceof androidx.compose.foundation.interaction.XbU7b) {
                        this.gmzPK.element--;
                    }
                    boolean z11 = false;
                    boolean z12 = this.njNibPNp.element > 0;
                    boolean z13 = this.vo5p9AUA.element > 0;
                    boolean z14 = this.gmzPK.element > 0;
                    if (this.zYD7SXW6.cOkM2 != z12) {
                        this.zYD7SXW6.cOkM2 = z12;
                        z11 = true;
                    }
                    if (this.zYD7SXW6.sRtu3PUY != z13) {
                        this.zYD7SXW6.sRtu3PUY = z13;
                        z11 = true;
                    }
                    if (this.zYD7SXW6.ytgMq != z14) {
                        this.zYD7SXW6.ytgMq = z14;
                    } else {
                        z10 = z11;
                    }
                    if (z10) {
                        androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(this.zYD7SXW6);
                    }
                    return Unit.INSTANCE;
                }
            }

            public C0324MY3jR(Continuation<? super C0324MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return MY3jR.this.new C0324MY3jR(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.IntRef intRef = new Ref.IntRef();
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    Ref.IntRef intRef3 = new Ref.IntRef();
                    kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = MY3jR.this.xnFvJEz.eLbhX59K();
                    C0325MY3jR c0325MY3jR = new C0325MY3jR(intRef, intRef2, intRef3, MY3jR.this);
                    this.label = 1;
                    if (hicDZWELbhX59K.collect(c0325MY3jR, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0324MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(androidx.compose.foundation.interaction.Lx1jI lx1jI) {
            this.xnFvJEz = lx1jI;
        }

        @Override // androidx.compose.ui.node.NUIvmoc
        public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
            rfq3aa8.rD35B();
            if (this.cOkM2) {
                androidx.compose.ui.graphics.drawscope.XbU7b.rE2D9ww(rfq3aa8, ANa7XE.uTIfLNK0(ANa7XE.aXYSYCVY.eszJ2B0a(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, rfq3aa8.eszJ2B0a(), 0.0f, null, null, 0, 122, null);
            } else if (this.sRtu3PUY || this.ytgMq) {
                androidx.compose.ui.graphics.drawscope.XbU7b.rE2D9ww(rfq3aa8, ANa7XE.uTIfLNK0(ANa7XE.aXYSYCVY.eszJ2B0a(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, rfq3aa8.eszJ2B0a(), 0.0f, null, null, 0, 122, null);
            }
        }

        @Override // androidx.compose.ui.JQAVH.RFQ3AA8
        public void m8rcW6() {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new C0324MY3jR(null), 3, null);
        }
    }

    @Override // androidx.compose.foundation.Kuh1mAB7
    public androidx.compose.ui.node.JQAVH create(androidx.compose.foundation.interaction.Lx1jI lx1jI) {
        return new MY3jR(lx1jI);
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return -1;
    }
}
