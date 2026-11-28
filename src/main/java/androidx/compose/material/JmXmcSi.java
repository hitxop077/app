package androidx.compose.material;

import androidx.compose.runtime.QwG7ExJ;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements QLaNltKD {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ YcaGN $animatable;
        final /* synthetic */ androidx.compose.foundation.interaction.Lx1jI $interactionSource;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ YcaGN gmzPK;
            public final /* synthetic */ List njNibPNp;
            public final /* synthetic */ kotlinx.coroutines.QLaNltKD vo5p9AUA;

            /* JADX INFO: renamed from: androidx.compose.material.JmXmcSi$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0442MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ YcaGN $animatable;
                final /* synthetic */ androidx.compose.foundation.interaction.JQAVH $targetInteraction;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0442MY3jR(YcaGN ycaGN, androidx.compose.foundation.interaction.JQAVH jqavh, Continuation<? super C0442MY3jR> continuation) {
                    super(2, continuation);
                    this.$animatable = ycaGN;
                    this.$targetInteraction = jqavh;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0442MY3jR(this.$animatable, this.$targetInteraction, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        YcaGN ycaGN = this.$animatable;
                        androidx.compose.foundation.interaction.JQAVH jqavh = this.$targetInteraction;
                        this.label = 1;
                        if (ycaGN.aXYSYCVY(jqavh, this) == coroutine_suspended) {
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
                    return ((C0442MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(List list, kotlinx.coroutines.QLaNltKD qLaNltKD, YcaGN ycaGN) {
                this.njNibPNp = list;
                this.vo5p9AUA = qLaNltKD;
                this.gmzPK = ycaGN;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.JQAVH jqavh, Continuation continuation) {
                if (jqavh instanceof androidx.compose.foundation.interaction.GU39Hcg) {
                    this.njNibPNp.add(jqavh);
                } else if (jqavh instanceof androidx.compose.foundation.interaction.HicDZW) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.HicDZW) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.N1vNRFSd) {
                    this.njNibPNp.add(jqavh);
                } else if (jqavh instanceof androidx.compose.foundation.interaction.XbU7b) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.XbU7b) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
                    this.njNibPNp.add(jqavh);
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.RFQ3AA8) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.U080F.RFQ3AA8) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.MY3jR) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.U080F.MY3jR) jqavh).eszJ2B0a());
                }
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.vo5p9AUA, null, null, new C0442MY3jR(this.gmzPK, (androidx.compose.foundation.interaction.JQAVH) CollectionsKt.lastOrNull(this.njNibPNp), null), 3, null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.foundation.interaction.Lx1jI lx1jI, YcaGN ycaGN, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$interactionSource = lx1jI;
            this.$animatable = ycaGN;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$interactionSource, this.$animatable, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                ArrayList arrayList = new ArrayList();
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = this.$interactionSource.eLbhX59K();
                MY3jR mY3jR = new MY3jR(arrayList, qLaNltKD, this.$animatable);
                this.label = 1;
                if (hicDZWELbhX59K.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ YcaGN $animatable;
        int label;
        final /* synthetic */ JmXmcSi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(YcaGN ycaGN, JmXmcSi jmXmcSi, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$animatable = ycaGN;
            this.this$0 = jmXmcSi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$animatable, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                YcaGN ycaGN = this.$animatable;
                float f10 = this.this$0.eszJ2B0a;
                float f11 = this.this$0.aXYSYCVY;
                float f12 = this.this$0.eLbhX59K;
                float f13 = this.this$0.zDWsfFRp;
                this.label = 1;
                if (ycaGN.osx7Pl0E(f10, f11, f12, f13, this) == coroutine_suspended) {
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
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ JmXmcSi(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JmXmcSi)) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) obj;
        if (fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, jmXmcSi.eszJ2B0a) && fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, jmXmcSi.aXYSYCVY) && fxz8mb.GU39Hcg.uTIfLNK0(this.eLbhX59K, jmXmcSi.eLbhX59K)) {
            return fxz8mb.GU39Hcg.uTIfLNK0(this.zDWsfFRp, jmXmcSi.zDWsfFRp);
        }
        return false;
    }

    @Override // androidx.compose.material.QLaNltKD
    public QwG7ExJ eszJ2B0a(androidx.compose.foundation.interaction.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-478475335);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-478475335, i10, -1, "androidx.compose.material.DefaultFloatingActionButtonElevation.elevation (FloatingActionButton.kt:271)");
        }
        int i11 = i10 & 14;
        int i12 = i11 ^ 6;
        boolean z10 = (i12 > 4 && sFMiYa.mTWLV(lx1jI)) || (i10 & 6) == 4;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            Object ycaGN = new YcaGN(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, null);
            sFMiYa.z3luKc(ycaGN);
            objSgXstV = ycaGN;
        }
        YcaGN ycaGN2 = (YcaGN) objSgXstV;
        boolean zANB31q = sFMiYa.aNB31q(ycaGN2) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(this)) || (i10 & 48) == 32);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = new MY3jR(ycaGN2, this, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.runtime.CWlPQz9u.dUI84(this, (Function2) objSgXstV2, sFMiYa, (i10 >> 3) & 14);
        boolean zANB31q2 = sFMiYa.aNB31q(ycaGN2) | ((i12 > 4 && sFMiYa.mTWLV(lx1jI)) || (i10 & 6) == 4);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zANB31q2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV3 = new AAnYcst(lx1jI, ycaGN2, null);
            sFMiYa.z3luKc(objSgXstV3);
        }
        androidx.compose.runtime.CWlPQz9u.dUI84(lx1jI, (Function2) objSgXstV3, sFMiYa, i11);
        QwG7ExJ qwG7ExJELbhX59K = ycaGN2.eLbhX59K();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return qwG7ExJELbhX59K;
    }

    public int hashCode() {
        return (((((fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.eLbhX59K)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.zDWsfFRp);
    }

    public JmXmcSi(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
    }
}
