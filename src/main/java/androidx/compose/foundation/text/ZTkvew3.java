package androidx.compose.foundation.text;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZTkvew3 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ Function1<fu36n3.W7Cnq5, Unit> $onTap;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
            final /* synthetic */ QwG7ExJ $onTapState;
            final /* synthetic */ FjjWA4N $pressedInteraction;
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.ZTkvew3$MY3jR$AAnYcst$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0402AAnYcst extends Lambda implements Function1 {
                final /* synthetic */ QwG7ExJ $onTapState;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0402AAnYcst(QwG7ExJ qwG7ExJ) {
                    super(1);
                    this.$onTapState = qwG7ExJ;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m116invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m116invokek4lQ0M(long j10) {
                    ((Function1) this.$onTapState.getValue()).invoke(fu36n3.W7Cnq5.zDWsfFRp(j10));
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text.ZTkvew3$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0403MY3jR extends SuspendLambda implements Function3 {
                final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
                final /* synthetic */ FjjWA4N $pressedInteraction;
                final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
                /* synthetic */ long J$0;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: renamed from: androidx.compose.foundation.text.ZTkvew3$MY3jR$AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0404AAnYcst extends SuspendLambda implements Function2 {
                    final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
                    final /* synthetic */ FjjWA4N $pressedInteraction;
                    final /* synthetic */ boolean $success;
                    Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0404AAnYcst(FjjWA4N fjjWA4N, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Continuation<? super C0404AAnYcst> continuation) {
                        super(2, continuation);
                        this.$pressedInteraction = fjjWA4N;
                        this.$success = z10;
                        this.$interactionSource = vVpVRy;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0404AAnYcst(this.$pressedInteraction, this.$success, this.$interactionSource, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        FjjWA4N fjjWA4N;
                        FjjWA4N fjjWA4N2;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst = (androidx.compose.foundation.interaction.U080F.AAnYcst) this.$pressedInteraction.getValue();
                            if (aAnYcst != null) {
                                boolean z10 = this.$success;
                                androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.$interactionSource;
                                fjjWA4N = this.$pressedInteraction;
                                androidx.compose.foundation.interaction.JQAVH rfq3aa8 = z10 ? new androidx.compose.foundation.interaction.U080F.RFQ3AA8(aAnYcst) : new androidx.compose.foundation.interaction.U080F.MY3jR(aAnYcst);
                                if (vVpVRy != null) {
                                    this.L$0 = fjjWA4N;
                                    this.label = 1;
                                    if (vVpVRy.aXYSYCVY(rfq3aa8, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    fjjWA4N2 = fjjWA4N;
                                }
                                fjjWA4N.setValue(null);
                            }
                            return Unit.INSTANCE;
                        }
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        fjjWA4N2 = (FjjWA4N) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        fjjWA4N = fjjWA4N2;
                        fjjWA4N.setValue(null);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((C0404AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.text.ZTkvew3$MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0405MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
                    final /* synthetic */ long $it;
                    final /* synthetic */ FjjWA4N $pressedInteraction;
                    Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0405MY3jR(FjjWA4N fjjWA4N, long j10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Continuation<? super C0405MY3jR> continuation) {
                        super(2, continuation);
                        this.$pressedInteraction = fjjWA4N;
                        this.$it = j10;
                        this.$interactionSource = vVpVRy;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0405MY3jR(this.$pressedInteraction, this.$it, this.$interactionSource, continuation);
                    }

                    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        FjjWA4N fjjWA4N;
                        FjjWA4N fjjWA4N2;
                        androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst;
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy;
                        androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst2;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 != 0) {
                            if (i10 == 1) {
                                fjjWA4N2 = (FjjWA4N) this.L$0;
                                ResultKt.throwOnFailure(obj);
                            } else {
                                if (i10 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                aAnYcst2 = (androidx.compose.foundation.interaction.U080F.AAnYcst) this.L$0;
                                ResultKt.throwOnFailure(obj);
                            }
                            aAnYcst = aAnYcst2;
                            this.$pressedInteraction.setValue(aAnYcst);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                        androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst3 = (androidx.compose.foundation.interaction.U080F.AAnYcst) this.$pressedInteraction.getValue();
                        if (aAnYcst3 == null) {
                            aAnYcst = new androidx.compose.foundation.interaction.U080F.AAnYcst(this.$it, null);
                            vVpVRy = this.$interactionSource;
                            if (vVpVRy != null) {
                                this.L$0 = aAnYcst;
                                this.label = 2;
                                if (vVpVRy.aXYSYCVY(aAnYcst, this) != coroutine_suspended) {
                                    aAnYcst2 = aAnYcst;
                                    aAnYcst = aAnYcst2;
                                }
                            }
                            this.$pressedInteraction.setValue(aAnYcst);
                            return Unit.INSTANCE;
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = this.$interactionSource;
                        fjjWA4N = this.$pressedInteraction;
                        androidx.compose.foundation.interaction.U080F.MY3jR mY3jR = new androidx.compose.foundation.interaction.U080F.MY3jR(aAnYcst3);
                        if (vVpVRy2 == null) {
                            fjjWA4N.setValue(null);
                            aAnYcst = new androidx.compose.foundation.interaction.U080F.AAnYcst(this.$it, null);
                            vVpVRy = this.$interactionSource;
                            if (vVpVRy != null) {
                                this.L$0 = aAnYcst;
                                this.label = 2;
                                if (vVpVRy.aXYSYCVY(aAnYcst, this) != coroutine_suspended) {
                                    aAnYcst2 = aAnYcst;
                                    aAnYcst = aAnYcst2;
                                }
                            }
                            this.$pressedInteraction.setValue(aAnYcst);
                            return Unit.INSTANCE;
                        }
                        this.L$0 = fjjWA4N;
                        this.label = 1;
                        if (vVpVRy2.aXYSYCVY(mY3jR, this) != coroutine_suspended) {
                            fjjWA4N2 = fjjWA4N;
                        }
                        return coroutine_suspended;
                        fjjWA4N = fjjWA4N2;
                        fjjWA4N.setValue(null);
                        aAnYcst = new androidx.compose.foundation.interaction.U080F.AAnYcst(this.$it, null);
                        vVpVRy = this.$interactionSource;
                        if (vVpVRy != null) {
                            this.L$0 = aAnYcst;
                            this.label = 2;
                            if (vVpVRy.aXYSYCVY(aAnYcst, this) != coroutine_suspended) {
                                aAnYcst2 = aAnYcst;
                                aAnYcst = aAnYcst2;
                            }
                            return coroutine_suspended;
                        }
                        this.$pressedInteraction.setValue(aAnYcst);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((C0405MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0403MY3jR(kotlinx.coroutines.QLaNltKD qLaNltKD, FjjWA4N fjjWA4N, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Continuation<? super C0403MY3jR> continuation) {
                    super(3, continuation);
                    this.$scope = qLaNltKD;
                    this.$pressedInteraction = fjjWA4N;
                    this.$interactionSource = vVpVRy;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m117invoked4ec7I((androidx.compose.foundation.gestures.ItX6BnZf) obj, ((fu36n3.W7Cnq5) obj2).bsO5Vo(), (Continuation) obj3);
                }

                /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
                public final Object m117invoked4ec7I(androidx.compose.foundation.gestures.ItX6BnZf itX6BnZf, long j10, Continuation<? super Unit> continuation) {
                    C0403MY3jR c0403MY3jR = new C0403MY3jR(this.$scope, this.$pressedInteraction, this.$interactionSource, continuation);
                    c0403MY3jR.L$0 = itX6BnZf;
                    c0403MY3jR.J$0 = j10;
                    return c0403MY3jR.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        androidx.compose.foundation.gestures.ItX6BnZf itX6BnZf = (androidx.compose.foundation.gestures.ItX6BnZf) this.L$0;
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new C0405MY3jR(this.$pressedInteraction, this.J$0, this.$interactionSource, null), 3, null);
                        this.label = 1;
                        obj = itX6BnZf.xtDvlagA(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new C0404AAnYcst(this.$pressedInteraction, ((Boolean) obj).booleanValue(), this.$interactionSource, null), 3, null);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(kotlinx.coroutines.QLaNltKD qLaNltKD, FjjWA4N fjjWA4N, androidx.compose.foundation.interaction.VVpVRy vVpVRy, QwG7ExJ qwG7ExJ, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$scope = qLaNltKD;
                this.$pressedInteraction = fjjWA4N;
                this.$interactionSource = vVpVRy;
                this.$onTapState = qwG7ExJ;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$scope, this.$pressedInteraction, this.$interactionSource, this.$onTapState, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                    C0403MY3jR c0403MY3jR = new C0403MY3jR(this.$scope, this.$pressedInteraction, this.$interactionSource, null);
                    C0402AAnYcst c0402AAnYcst = new C0402AAnYcst(this.$onTapState);
                    this.label = 1;
                    if (androidx.compose.foundation.gestures.YcaGN.oZ7qYn(rNKsLmd, c0403MY3jR, c0402AAnYcst, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: androidx.compose.foundation.text.ZTkvew3$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0406MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
            final /* synthetic */ FjjWA4N $pressedInteraction;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.ZTkvew3$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0407MY3jR implements androidx.compose.runtime.UvR31Td {
                public final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy aXYSYCVY;
                public final /* synthetic */ FjjWA4N eszJ2B0a;

                public C0407MY3jR(FjjWA4N fjjWA4N, androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
                    this.eszJ2B0a = fjjWA4N;
                    this.aXYSYCVY = vVpVRy;
                }

                @Override // androidx.compose.runtime.UvR31Td
                public void dispose() {
                    androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst = (androidx.compose.foundation.interaction.U080F.AAnYcst) this.eszJ2B0a.getValue();
                    if (aAnYcst != null) {
                        androidx.compose.foundation.interaction.U080F.MY3jR mY3jR = new androidx.compose.foundation.interaction.U080F.MY3jR(aAnYcst);
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.aXYSYCVY;
                        if (vVpVRy != null) {
                            vVpVRy.eszJ2B0a(mY3jR);
                        }
                        this.eszJ2B0a.setValue(null);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0406MY3jR(FjjWA4N fjjWA4N, androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
                super(1);
                this.$pressedInteraction = fjjWA4N;
                this.$interactionSource = vVpVRy;
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
                return new C0407MY3jR(this.$pressedInteraction, this.$interactionSource);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function1<? super fu36n3.W7Cnq5, Unit> function1, androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
            super(3);
            this.$onTap = function1;
            this.$interactionSource = vVpVRy;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-102778667);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-102778667, i10, -1, "androidx.compose.foundation.text.tapPressTextFieldModifier.<anonymous> (TextFieldPressGestureFilter.kt:40)");
            }
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                Object aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa));
                sFMiYa.z3luKc(aliKj1I);
                objSgXstV = aliKj1I;
            }
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYa.z3luKc(objSgXstV2);
            }
            FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV2;
            QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(this.$onTap, sFMiYa, 0);
            Object obj = this.$interactionSource;
            boolean zMTWLV = sFMiYa.mTWLV(obj);
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.$interactionSource;
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new C0406MY3jR(fjjWA4N, vVpVRy);
                sFMiYa.z3luKc(objSgXstV3);
            }
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(obj, (Function1) objSgXstV3, sFMiYa, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = this.$interactionSource;
            boolean zANB31q = sFMiYa.aNB31q(qLaNltKDEszJ2B0a) | sFMiYa.mTWLV(this.$interactionSource) | sFMiYa.mTWLV(qwG7ExJJAM6dcNA);
            androidx.compose.foundation.interaction.VVpVRy vVpVRy3 = this.$interactionSource;
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV4 == mY3jR.eszJ2B0a()) {
                Object aAnYcst = new AAnYcst(qLaNltKDEszJ2B0a, fjjWA4N, vVpVRy3, qwG7ExJJAM6dcNA, null);
                sFMiYa.z3luKc(aAnYcst);
                objSgXstV4 = aAnYcst;
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(mY3jR2, vVpVRy2, (Function2) objSgXstV4);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhZDWsfFRp;
        }
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z10, Function1 function1) {
        return z10 ? androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, new MY3jR(function1, vVpVRy), 1, null) : jqavh;
    }
}
