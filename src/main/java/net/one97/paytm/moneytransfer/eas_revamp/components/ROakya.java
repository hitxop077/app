package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ROakya {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $animateOnFirstDisplay;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $bgScaleX;
        final /* synthetic */ String $calculationString;
        final /* synthetic */ androidx.compose.runtime.snapshots.Jg4Z0Io9 $charOffsets;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $hasAnimated$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $showText;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.runtime.snapshots.Jg4Z0Io9 $charOffsets;
            final /* synthetic */ int $i;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(int i10, androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$i = i10;
                this.$charOffsets = jg4Z0Io9;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(int i10, androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9, float f10, float f11) {
                if (i10 < jg4Z0Io9.size()) {
                    jg4Z0Io9.set(i10, Float.valueOf(f10));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$i, this.$charOffsets, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$i < this.$charOffsets.size()) {
                        this.$charOffsets.set(this.$i, Boxing.boxFloat(-20.0f));
                    }
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(200, this.$i * 50, null, 4, null);
                    final int i11 = this.$i;
                    final androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = this.$charOffsets;
                    Function2 function2 = new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.CPitRVD
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ROakya.AAnYcst.MY3jR.invokeSuspend$lambda$0(i11, jg4Z0Io9, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.label = 1;
                    if (androidx.compose.animation.core.PNhZ1c.ivfTYNl(-50.0f, 0.0f, 0.0f, ajKBkUYRSwDm, function2, this, 4, null) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, String str, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.animation.core.MY3jR mY3jR, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$animateOnFirstDisplay = z10;
            this.$calculationString = str;
            this.$showText = fjjWA4N;
            this.$bgScaleX = mY3jR;
            this.$hasAnimated$delegate = fjjWA4N2;
            this.$charOffsets = jg4Z0Io9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$animateOnFirstDisplay, this.$calculationString, this.$showText, this.$bgScaleX, this.$hasAnimated$delegate, this.$charOffsets, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x008d  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a2 A[LOOP:1: B:27:0x009c->B:29:0x00a2, LOOP_END] */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
        
            if (r0.n84TFkA9(r2, r19) == r8) goto L35;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 295
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.components.ROakya.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.CPitRVD $scrollState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.foundation.CPitRVD cPitRVD, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$scrollState = cPitRVD;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$scrollState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.CPitRVD cPitRVD = this.$scrollState;
                int iUYRSwDm = cPitRVD.uYRSwDm();
                this.label = 1;
                if (androidx.compose.foundation.CPitRVD.q1ORKN(cPitRVD, iUYRSwDm, null, this, 2, null) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $cursorAlpha;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$cursorAlpha = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$cursorAlpha, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0023  */
        /* JADX WARN: Code duplicated, block: B:14:0x003d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0055 -> B:11:0x0023). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r16) {
            /*
                r15 = this;
                java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r15.label
                r9 = 6
                r10 = 0
                r11 = 500(0x1f4, float:7.0E-43)
                r12 = 2
                r13 = 1
                r14 = 0
                if (r0 == 0) goto L20
                if (r0 == r13) goto L1c
                if (r0 != r12) goto L14
                goto L20
            L14:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1c:
                kotlin.ResultKt.throwOnFailure(r16)
                goto L3d
            L20:
                kotlin.ResultKt.throwOnFailure(r16)
            L23:
                androidx.compose.animation.core.MY3jR r0 = r15.$cursorAlpha
                r1 = 0
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
                androidx.compose.animation.core.AjKBk r2 = androidx.compose.animation.core.JQAVH.uYRSwDm(r11, r10, r14, r9, r14)
                r15.label = r13
                r3 = 0
                r4 = 0
                r6 = 12
                r7 = 0
                r5 = r15
                java.lang.Object r0 = androidx.compose.animation.core.MY3jR.osx7Pl0E(r0, r1, r2, r3, r4, r5, r6, r7)
                if (r0 != r8) goto L3d
                goto L57
            L3d:
                androidx.compose.animation.core.MY3jR r0 = r15.$cursorAlpha
                r1 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
                androidx.compose.animation.core.AjKBk r2 = androidx.compose.animation.core.JQAVH.uYRSwDm(r11, r10, r14, r9, r14)
                r15.label = r12
                r3 = 0
                r4 = 0
                r6 = 12
                r7 = 0
                r5 = r15
                java.lang.Object r0 = androidx.compose.animation.core.MY3jR.osx7Pl0E(r0, r1, r2, r3, r4, r5, r6, r7)
                if (r0 != r8) goto L23
            L57:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.components.ROakya.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84(androidx.compose.animation.core.MY3jR mY3jR, androidx.compose.ui.graphics.JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.zPJpxWz(((Number) mY3jR.uYRSwDm()).floatValue());
        return Unit.INSTANCE;
    }

    public static final boolean oZ7qYn(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:107:0x02df  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:113:0x031f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0346  */
    /* JADX WARN: Code duplicated, block: B:118:0x034c  */
    /* JADX WARN: Code duplicated, block: B:122:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:125:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:127:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:130:0x0422  */
    /* JADX WARN: Code duplicated, block: B:132:0x0428  */
    /* JADX WARN: Code duplicated, block: B:135:0x046a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0475  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x011b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0133  */
    /* JADX WARN: Code duplicated, block: B:68:0x013d A[LOOP:0: B:67:0x013b->B:68:0x013d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:74:0x017b  */
    /* JADX WARN: Code duplicated, block: B:75:0x017e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0185  */
    /* JADX WARN: Code duplicated, block: B:79:0x0188  */
    /* JADX WARN: Code duplicated, block: B:82:0x0195  */
    /* JADX WARN: Code duplicated, block: B:84:0x019b  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:91:0x0202  */
    /* JADX WARN: Code duplicated, block: B:94:0x027d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0289  */
    /* JADX WARN: Code duplicated, block: B:98:0x028d  */
    public static final void osx7Pl0E(androidx.compose.ui.JQAVH jqavh, final String calculationString, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        boolean z11;
        int i13;
        androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.foundation.CPitRVD cPitRVDELbhX59K;
        boolean zMTWLV;
        Object objSgXstV;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV3;
        int i14;
        androidx.compose.animation.core.MY3jR mY3jR2;
        Object objSgXstV4;
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9;
        float f10;
        Object objSgXstV5;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR3;
        androidx.compose.runtime.FjjWA4N fjjWA4N2;
        boolean z12;
        int i15;
        boolean z13;
        boolean zANB31q;
        Object aAnYcst;
        final androidx.compose.animation.core.MY3jR mY3jR4;
        final androidx.compose.runtime.FjjWA4N fjjWA4N3;
        androidx.compose.foundation.CPitRVD cPitRVD;
        final androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io10;
        int i16;
        boolean z14;
        boolean zANB31q2;
        Object objSgXstV6;
        int i17;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int i18;
        final int i19;
        int i20;
        float f11;
        Object objSgXstV7;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR5;
        final androidx.compose.animation.core.MY3jR mY3jR6;
        boolean zANB31q3;
        Object objSgXstV8;
        boolean zANB31q4;
        Object objSgXstV9;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final boolean z15;
        final androidx.compose.ui.JQAVH jqavh4;
        char cCharAt;
        String strValueOf;
        Object objSgXstV10;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR7;
        boolean zN84TFkA9;
        Object objSgXstV11;
        int length;
        int i21;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(calculationString, "calculationString");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1826002632);
        int i22 = i11 & 1;
        if (i22 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(calculationString) ? 32 : 16;
        }
        int i23 = i11 & 4;
        if (i23 == 0) {
            if ((i10 & 384) == 0) {
                z11 = z10;
                i12 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
            }
            i13 = i12;
            if ((i13 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i23 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1826002632, i13, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.CalculationField (CalculationDisplay.kt:43)");
                }
                cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                sFMiYaMK94T.rJCQt16(-1278100976);
                zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new MY3jR(cPitRVDELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(calculationString, (Function2) objSgXstV, sFMiYaMK94T, (i13 >> 3) & 14);
                sFMiYaMK94T.rJCQt16(-1278096431);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1278094708);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                i14 = 1;
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1278093033);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.SvaBAkIt.osx7Pl0E();
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                jg4Z0Io9 = (androidx.compose.runtime.snapshots.Jg4Z0Io9) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                f10 = 0.0f;
                if (jg4Z0Io9.size() != calculationString.length()) {
                    jg4Z0Io9.clear();
                    length = calculationString.length();
                    for (i21 = 0; i21 < length; i21++) {
                        jg4Z0Io9.add(Float.valueOf(0.0f));
                    }
                }
                sFMiYaMK94T.rJCQt16(-1278083678);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV5 == mY3jR3.eszJ2B0a()) {
                    objSgXstV5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.valueOf(!z11), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf = Boolean.valueOf(z11);
                sFMiYaMK94T.rJCQt16(-1278065583);
                if ((i13 & 896) == 256) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                i15 = i13 & 112;
                if (i15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zANB31q = z12 | z13 | sFMiYaMK94T.aNB31q(mY3jR2);
                Object objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (!zANB31q || objSgXstV12 == mY3jR3.eszJ2B0a()) {
                    mY3jR4 = mY3jR2;
                    fjjWA4N3 = fjjWA4N2;
                    cPitRVD = cPitRVDELbhX59K;
                    jg4Z0Io10 = jg4Z0Io9;
                    i16 = 0;
                    z14 = z11;
                    aAnYcst = new AAnYcst(z14, calculationString, fjjWA4N3, mY3jR4, fjjWA4N, jg4Z0Io10, null);
                    sFMiYaMK94T.z3luKc(aAnYcst);
                } else {
                    mY3jR4 = mY3jR2;
                    fjjWA4N3 = fjjWA4N2;
                    cPitRVD = cPitRVDELbhX59K;
                    jg4Z0Io10 = jg4Z0Io9;
                    aAnYcst = objSgXstV12;
                    z14 = z11;
                    i16 = 0;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf, calculationString, (Function2) aAnYcst, sFMiYaMK94T, ((i13 >> 6) & 14) | i15);
                androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(jqavh3, fxz8mb.GU39Hcg.qLLw0g(28)), cPitRVD, false, null, false, 14, null);
                sFMiYaMK94T.rJCQt16(-1278004630);
                zANB31q2 = sFMiYaMK94T.aNB31q(mY3jR4);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (zANB31q2 || objSgXstV6 == mY3jR3.eszJ2B0a()) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ROakya.dUI84(mY3jR4, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                float f12 = 6;
                i17 = 2;
                androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhAXYSYCVY, (Function1) objSgXstV6), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(C7hy1o.uYRSwDm(Kc.AAnYcst.surface4, sFMiYaMK94T, i16), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), fxz8mb.GU39Hcg.qLLw0g(12), f10, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR8.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR8.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR8.dUI84());
                function2AXYSYCVY = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR8.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(2055677824);
                i18 = 0;
                i19 = 0;
                while (i18 < calculationString.length()) {
                    cCharAt = calculationString.charAt(i18);
                    int i24 = i19 + 1;
                    if (cCharAt == '+') {
                        strValueOf = " + ";
                    } else {
                        strValueOf = String.valueOf(cCharAt);
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                    int iEszJ2B0a2 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                    long jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralModerate, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH.MY3jR mY3jR9 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-307308243);
                    objSgXstV10 = sFMiYaMK94T.sgXstV();
                    mY3jR7 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV10 == mY3jR7.eszJ2B0a()) {
                        objSgXstV10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.KpPYc30
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ROakya.rjljd6i((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV10);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i25 = i14;
                    int i26 = i18;
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR9, false, (Function1) objSgXstV10, i25, null);
                    sFMiYaMK94T.rJCQt16(-307305943);
                    zN84TFkA9 = sFMiYaMK94T.n84TFkA9(i19);
                    objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (zN84TFkA9 || objSgXstV11 == mY3jR7.eszJ2B0a()) {
                        objSgXstV11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FtRxP0tp
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ROakya.zPJpxWz(jg4Z0Io10, i19, fjjWA4N3, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV11);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
                    i14 = i25;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(strValueOf, androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhZDWsfFRp, (Function1) objSgXstV11), jUYRSwDm, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a2), 0L, 0, false, 1, 0, null, zTkvew3ELbhX59K, sFMiYa3, 0, 3072, 56824);
                    sFMiYaMK94T = sFMiYa3;
                    f10 = 0.0f;
                    i18 = i26 + 1;
                    i17 = 2;
                    i19 = i24;
                }
                i20 = i17;
                f11 = f10;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(2055701321);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                mY3jR5 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV7 == mY3jR5.eszJ2B0a()) {
                    objSgXstV7 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, f11, i20, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                mY3jR6 = (androidx.compose.animation.core.MY3jR) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
                Unit unit = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(2055703310);
                zANB31q3 = sFMiYaMK94T.aNB31q(mY3jR6);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (zANB31q3 || objSgXstV8 == mY3jR5.eszJ2B0a()) {
                    objSgXstV8 = new RFQ3AA8(mY3jR6, null);
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV8, sFMiYaMK94T, 6);
                androidx.compose.ui.text.ZTkvew3 zTkvew3Z3luKc = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc();
                long jUYRSwDm2 = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralModerate, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR10 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(2055716395);
                zANB31q4 = sFMiYaMK94T.aNB31q(mY3jR6);
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (zANB31q4 || objSgXstV9 == mY3jR5.eszJ2B0a()) {
                    objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.PNhZ1c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ROakya.qLLw0g(mY3jR6, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY("|", androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR10, (Function1) objSgXstV9), jUYRSwDm2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3Z3luKc, sFMiYa2, 6, 0, 65528);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z15 = z14;
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
                z15 = z11;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VaiTyLF
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ROakya.q1ORKN(jqavh4, calculationString, z15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        z11 = z10;
        i13 = i12;
        if ((i13 & 147) == 146) {
            if (i22 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i23 != 0) {
                z11 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1826002632, i13, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.CalculationField (CalculationDisplay.kt:43)");
            }
            cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
            sFMiYaMK94T.rJCQt16(-1278100976);
            zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV = new MY3jR(cPitRVDELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(cPitRVDELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(calculationString, (Function2) objSgXstV, sFMiYaMK94T, (i13 >> 3) & 14);
            sFMiYaMK94T.rJCQt16(-1278096431);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1278094708);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            i14 = 1;
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1278093033);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.runtime.SvaBAkIt.osx7Pl0E();
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            jg4Z0Io9 = (androidx.compose.runtime.snapshots.Jg4Z0Io9) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            f10 = 0.0f;
            if (jg4Z0Io9.size() != calculationString.length()) {
                jg4Z0Io9.clear();
                length = calculationString.length();
                while (i21 < length) {
                    jg4Z0Io9.add(Float.valueOf(0.0f));
                }
            }
            sFMiYaMK94T.rJCQt16(-1278083678);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV5 == mY3jR3.eszJ2B0a()) {
                objSgXstV5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.valueOf(!z11), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf2 = Boolean.valueOf(z11);
            sFMiYaMK94T.rJCQt16(-1278065583);
            if ((i13 & 896) == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            i15 = i13 & 112;
            if (i15 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            zANB31q = z12 | z13 | sFMiYaMK94T.aNB31q(mY3jR2);
            Object objSgXstV13 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                mY3jR4 = mY3jR2;
                fjjWA4N3 = fjjWA4N2;
                cPitRVD = cPitRVDELbhX59K;
                jg4Z0Io10 = jg4Z0Io9;
                i16 = 0;
                z14 = z11;
                aAnYcst = new AAnYcst(z14, calculationString, fjjWA4N3, mY3jR4, fjjWA4N, jg4Z0Io10, null);
                sFMiYaMK94T.z3luKc(aAnYcst);
            } else {
                mY3jR4 = mY3jR2;
                fjjWA4N3 = fjjWA4N2;
                cPitRVD = cPitRVDELbhX59K;
                jg4Z0Io10 = jg4Z0Io9;
                i16 = 0;
                z14 = z11;
                aAnYcst = new AAnYcst(z14, calculationString, fjjWA4N3, mY3jR4, fjjWA4N, jg4Z0Io10, null);
                sFMiYaMK94T.z3luKc(aAnYcst);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf2, calculationString, (Function2) aAnYcst, sFMiYaMK94T, ((i13 >> 6) & 14) | i15);
            androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = androidx.compose.foundation.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(jqavh3, fxz8mb.GU39Hcg.qLLw0g(28)), cPitRVD, false, null, false, 14, null);
            sFMiYaMK94T.rJCQt16(-1278004630);
            zANB31q2 = sFMiYaMK94T.aNB31q(mY3jR4);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zANB31q2) {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.D4KLUvX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ROakya.dUI84(mY3jR4, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.D4KLUvX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ROakya.dUI84(mY3jR4, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            float f13 = 6;
            i17 = 2;
            androidx.compose.ui.JQAVH jqavhQ1ORKN2 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhAXYSYCVY2, (Function1) objSgXstV6), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(C7hy1o.uYRSwDm(Kc.AAnYcst.surface4, sFMiYaMK94T, i16), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), fxz8mb.GU39Hcg.qLLw0g(12), f10, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR11.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR11.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR11.dUI84());
            function2AXYSYCVY = mY3jR11.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR11.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(2055677824);
            i18 = 0;
            i19 = 0;
            while (i18 < calculationString.length()) {
                cCharAt = calculationString.charAt(i18);
                int i27 = i19 + 1;
                if (cCharAt == '+') {
                    strValueOf = " + ";
                } else {
                    strValueOf = String.valueOf(cCharAt);
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3ELbhX59K2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                long jUYRSwDm3 = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralModerate, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR12 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-307308243);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                mY3jR7 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV10 == mY3jR7.eszJ2B0a()) {
                    objSgXstV10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.KpPYc30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ROakya.rjljd6i((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                }
                sFMiYaMK94T.uYRSwDm();
                int i28 = i14;
                int i29 = i18;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR12, false, (Function1) objSgXstV10, i28, null);
                sFMiYaMK94T.rJCQt16(-307305943);
                zN84TFkA9 = sFMiYaMK94T.n84TFkA9(i19);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ROakya.zPJpxWz(jg4Z0Io10, i19, fjjWA4N3, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                } else {
                    objSgXstV11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ROakya.zPJpxWz(jg4Z0Io10, i19, fjjWA4N3, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYaMK94T;
                i14 = i28;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strValueOf, androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhZDWsfFRp2, (Function1) objSgXstV11), jUYRSwDm3, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 1, 0, null, zTkvew3ELbhX59K2, sFMiYa4, 0, 3072, 56824);
                sFMiYaMK94T = sFMiYa4;
                f10 = 0.0f;
                i18 = i29 + 1;
                i17 = 2;
                i19 = i27;
            }
            i20 = i17;
            f11 = f10;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(2055701321);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            mY3jR5 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV7 == mY3jR5.eszJ2B0a()) {
                objSgXstV7 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, f11, i20, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            mY3jR6 = (androidx.compose.animation.core.MY3jR) objSgXstV7;
            sFMiYaMK94T.uYRSwDm();
            Unit unit2 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(2055703310);
            zANB31q3 = sFMiYaMK94T.aNB31q(mY3jR6);
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (zANB31q3) {
                objSgXstV8 = new RFQ3AA8(mY3jR6, null);
                sFMiYaMK94T.z3luKc(objSgXstV8);
            } else {
                objSgXstV8 = new RFQ3AA8(mY3jR6, null);
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit2, (Function2) objSgXstV8, sFMiYaMK94T, 6);
            androidx.compose.ui.text.ZTkvew3 zTkvew3Z3luKc2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc();
            long jUYRSwDm4 = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralModerate, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR13 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(2055716395);
            zANB31q4 = sFMiYaMK94T.aNB31q(mY3jR6);
            objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (zANB31q4) {
                objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.PNhZ1c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ROakya.qLLw0g(mY3jR6, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV9);
            } else {
                objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.PNhZ1c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ROakya.qLLw0g(mY3jR6, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV9);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("|", androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR13, (Function1) objSgXstV9), jUYRSwDm4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3Z3luKc2, sFMiYa2, 6, 0, 65528);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z15 = z14;
            jqavh4 = jqavh3;
        } else {
            if (i22 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i23 != 0) {
                z11 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1826002632, i13, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.CalculationField (CalculationDisplay.kt:43)");
            }
            cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
            sFMiYaMK94T.rJCQt16(-1278100976);
            zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV = new MY3jR(cPitRVDELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(cPitRVDELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(calculationString, (Function2) objSgXstV, sFMiYaMK94T, (i13 >> 3) & 14);
            sFMiYaMK94T.rJCQt16(-1278096431);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1278094708);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            i14 = 1;
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1278093033);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.runtime.SvaBAkIt.osx7Pl0E();
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            jg4Z0Io9 = (androidx.compose.runtime.snapshots.Jg4Z0Io9) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            f10 = 0.0f;
            if (jg4Z0Io9.size() != calculationString.length()) {
                jg4Z0Io9.clear();
                length = calculationString.length();
                while (i21 < length) {
                    jg4Z0Io9.add(Float.valueOf(0.0f));
                }
            }
            sFMiYaMK94T.rJCQt16(-1278083678);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV5 == mY3jR3.eszJ2B0a()) {
                objSgXstV5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.valueOf(!z11), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf3 = Boolean.valueOf(z11);
            sFMiYaMK94T.rJCQt16(-1278065583);
            if ((i13 & 896) == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            i15 = i13 & 112;
            if (i15 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            zANB31q = z12 | z13 | sFMiYaMK94T.aNB31q(mY3jR2);
            Object objSgXstV14 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                mY3jR4 = mY3jR2;
                fjjWA4N3 = fjjWA4N2;
                cPitRVD = cPitRVDELbhX59K;
                jg4Z0Io10 = jg4Z0Io9;
                i16 = 0;
                z14 = z11;
                aAnYcst = new AAnYcst(z14, calculationString, fjjWA4N3, mY3jR4, fjjWA4N, jg4Z0Io10, null);
                sFMiYaMK94T.z3luKc(aAnYcst);
            } else {
                mY3jR4 = mY3jR2;
                fjjWA4N3 = fjjWA4N2;
                cPitRVD = cPitRVDELbhX59K;
                jg4Z0Io10 = jg4Z0Io9;
                i16 = 0;
                z14 = z11;
                aAnYcst = new AAnYcst(z14, calculationString, fjjWA4N3, mY3jR4, fjjWA4N, jg4Z0Io10, null);
                sFMiYaMK94T.z3luKc(aAnYcst);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf3, calculationString, (Function2) aAnYcst, sFMiYaMK94T, ((i13 >> 6) & 14) | i15);
            androidx.compose.ui.JQAVH jqavhAXYSYCVY3 = androidx.compose.foundation.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(jqavh3, fxz8mb.GU39Hcg.qLLw0g(28)), cPitRVD, false, null, false, 14, null);
            sFMiYaMK94T.rJCQt16(-1278004630);
            zANB31q2 = sFMiYaMK94T.aNB31q(mY3jR4);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zANB31q2) {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.D4KLUvX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ROakya.dUI84(mY3jR4, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.D4KLUvX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ROakya.dUI84(mY3jR4, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            float f14 = 6;
            i17 = 2;
            androidx.compose.ui.JQAVH jqavhQ1ORKN3 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhAXYSYCVY3, (Function1) objSgXstV6), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(C7hy1o.uYRSwDm(Kc.AAnYcst.surface4, sFMiYaMK94T, i16), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), fxz8mb.GU39Hcg.qLLw0g(12), f10, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR14.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR14.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR14.dUI84());
            function2AXYSYCVY = mY3jR14.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR14.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(2055677824);
            i18 = 0;
            i19 = 0;
            while (i18 < calculationString.length()) {
                cCharAt = calculationString.charAt(i18);
                int i210 = i19 + 1;
                if (cCharAt == '+') {
                    strValueOf = " + ";
                } else {
                    strValueOf = String.valueOf(cCharAt);
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3ELbhX59K3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                int iEszJ2B0a4 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                long jUYRSwDm5 = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralModerate, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR15 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-307308243);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                mY3jR7 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV10 == mY3jR7.eszJ2B0a()) {
                    objSgXstV10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.KpPYc30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ROakya.rjljd6i((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                }
                sFMiYaMK94T.uYRSwDm();
                int i211 = i14;
                int i212 = i18;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR15, false, (Function1) objSgXstV10, i211, null);
                sFMiYaMK94T.rJCQt16(-307305943);
                zN84TFkA9 = sFMiYaMK94T.n84TFkA9(i19);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ROakya.zPJpxWz(jg4Z0Io10, i19, fjjWA4N3, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                } else {
                    objSgXstV11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FtRxP0tp
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ROakya.zPJpxWz(jg4Z0Io10, i19, fjjWA4N3, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYaMK94T;
                i14 = i211;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strValueOf, androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhZDWsfFRp3, (Function1) objSgXstV11), jUYRSwDm5, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a4), 0L, 0, false, 1, 0, null, zTkvew3ELbhX59K3, sFMiYa5, 0, 3072, 56824);
                sFMiYaMK94T = sFMiYa5;
                f10 = 0.0f;
                i18 = i212 + 1;
                i17 = 2;
                i19 = i210;
            }
            i20 = i17;
            f11 = f10;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(2055701321);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            mY3jR5 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV7 == mY3jR5.eszJ2B0a()) {
                objSgXstV7 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, f11, i20, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            mY3jR6 = (androidx.compose.animation.core.MY3jR) objSgXstV7;
            sFMiYaMK94T.uYRSwDm();
            Unit unit3 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(2055703310);
            zANB31q3 = sFMiYaMK94T.aNB31q(mY3jR6);
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (zANB31q3) {
                objSgXstV8 = new RFQ3AA8(mY3jR6, null);
                sFMiYaMK94T.z3luKc(objSgXstV8);
            } else {
                objSgXstV8 = new RFQ3AA8(mY3jR6, null);
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit3, (Function2) objSgXstV8, sFMiYaMK94T, 6);
            androidx.compose.ui.text.ZTkvew3 zTkvew3Z3luKc3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc();
            long jUYRSwDm6 = C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralModerate, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(2055716395);
            zANB31q4 = sFMiYaMK94T.aNB31q(mY3jR6);
            objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (zANB31q4) {
                objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.PNhZ1c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ROakya.qLLw0g(mY3jR6, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV9);
            } else {
                objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.PNhZ1c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ROakya.qLLw0g(mY3jR6, (androidx.compose.ui.graphics.JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV9);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY("|", androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR16, (Function1) objSgXstV9), jUYRSwDm6, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3Z3luKc3, sFMiYa2, 6, 0, 65528);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z15 = z14;
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VaiTyLF
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ROakya.q1ORKN(jqavh4, calculationString, z15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(androidx.compose.ui.JQAVH jqavh, String str, boolean z10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        osx7Pl0E(jqavh, str, z10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(androidx.compose.animation.core.MY3jR mY3jR, androidx.compose.ui.graphics.JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.eLbhX59K(((Number) mY3jR.uYRSwDm()).floatValue());
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "calculator-input");
        return Unit.INSTANCE;
    }

    public static final void uTIfLNK0(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit zPJpxWz(androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9, int i10, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.graphics.JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        Float f10 = (Float) CollectionsKt.getOrNull(jg4Z0Io9, i10);
        graphicsLayer.zDWsfFRp(f10 != null ? f10.floatValue() : 0.0f);
        graphicsLayer.eLbhX59K(((Boolean) fjjWA4N.getValue()).booleanValue() ? 1.0f : 0.0f);
        return Unit.INSTANCE;
    }
}
