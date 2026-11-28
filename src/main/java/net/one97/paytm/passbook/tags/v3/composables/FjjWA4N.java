package net.one97.paytm.passbook.tags.v3.composables;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class FjjWA4N {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $bounceOffset;
        final /* synthetic */ boolean $visible;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$visible = z10;
            this.$bounceOffset = mY3jR;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1500);
            Float fValueOf = Float.valueOf(0.0f);
            aAnYcst.osx7Pl0E(fValueOf, 0);
            aAnYcst.osx7Pl0E(Float.valueOf(-30.0f), p497q7.SFMiYa.PERMISSION_WRITE_EXTERNAL_STORAGE);
            aAnYcst.osx7Pl0E(fValueOf, 750);
            aAnYcst.osx7Pl0E(Float.valueOf(-15.0f), 1125);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$visible, this.$bounceOffset, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
        
            if (androidx.compose.animation.core.MY3jR.osx7Pl0E(r5, r6, r7, null, null, r13, 12, null) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
        
            if (r14.n84TFkA9(r1, r13) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L28
                if (r1 == r5) goto L24
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L17
                kotlin.ResultKt.throwOnFailure(r14)
                r10 = r13
                goto L69
            L17:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L1f:
                kotlin.ResultKt.throwOnFailure(r14)
                r10 = r13
                goto L6b
            L24:
                kotlin.ResultKt.throwOnFailure(r14)
                goto L3b
            L28:
                kotlin.ResultKt.throwOnFailure(r14)
                boolean r14 = r13.$visible
                if (r14 == 0) goto L59
                r13.label = r5
                r5 = 300(0x12c, double:1.48E-321)
                java.lang.Object r14 = kotlinx.coroutines.VX4rr.aXYSYCVY(r5, r13)
                if (r14 != r0) goto L3b
                r10 = r13
                goto L68
            L3b:
                androidx.compose.animation.core.MY3jR r5 = r13.$bounceOffset
                java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
                net.one97.paytm.passbook.tags.v3.composables.Ctz0A r14 = new net.one97.paytm.passbook.tags.v3.composables.Ctz0A
                r14.<init>()
                androidx.compose.animation.core.CWlPQz9u r7 = androidx.compose.animation.core.JQAVH.osx7Pl0E(r14)
                r13.label = r4
                r8 = 0
                r9 = 0
                r11 = 12
                r12 = 0
                r10 = r13
                java.lang.Object r14 = androidx.compose.animation.core.MY3jR.osx7Pl0E(r5, r6, r7, r8, r9, r10, r11, r12)
                if (r14 != r0) goto L6b
                goto L68
            L59:
                r10 = r13
                androidx.compose.animation.core.MY3jR r14 = r10.$bounceOffset
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
                r10.label = r3
                java.lang.Object r14 = r14.n84TFkA9(r1, r13)
                if (r14 != r0) goto L69
            L68:
                return r0
            L69:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
            L6b:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.tags.v3.composables.FjjWA4N.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ boolean $visible;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, Function0<Unit> function0, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$visible = z10;
            this.$onDismiss = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$visible, this.$onDismiss, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$visible) {
                    long jIqeJCB = GTMLoader.eszJ2B0a.iqeJCB();
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(jIqeJCB, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$onDismiss.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ androidx.compose.animation.core.MY3jR njNibPNp;

        public RFQ3AA8(androidx.compose.animation.core.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        public static final fxz8mb.SFMiYa eLbhX59K(androidx.compose.animation.core.MY3jR mY3jR, fxz8mb.LNd998w offset) {
            Intrinsics.checkNotNullParameter(offset, "$this$offset");
            return fxz8mb.SFMiYa.aXYSYCVY(fxz8mb.U080F.eszJ2B0a(0, (int) ((Number) mY3jR.uYRSwDm()).floatValue()));
        }

        public final void aXYSYCVY(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-62566093, i10, -1, "net.one97.paytm.passbook.tags.v3.composables.TagDetailSwipeEduTooltip.<anonymous> (TagDetailSwipeEduTooltip.kt:79)");
            }
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_new, sFMiYa, 0);
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_swipe_education, sFMiYa, 0);
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null);
            sFMiYa.rJCQt16(-1435057385);
            boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
            final androidx.compose.animation.core.MY3jR mY3jR = this.njNibPNp;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.OhhnIqrf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FjjWA4N.RFQ3AA8.eLbhX59K(mY3jR, (fxz8mb.LNd998w) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            FjjWA4N.uYRSwDm(strAXYSYCVY, strAXYSYCVY2, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhQ1ORKN, (Function1) objSgXstV), "net.one97.paytm:id/tag-detail-swipe-edu-tooltip"), fQLLw0g, sFMiYa, 3072, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            aXYSYCVY((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:72:0x0121  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0189  */
    /* JADX WARN: Code duplicated, block: B:82:0x0193  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void dUI84(final boolean z10, final Function0 onDismiss, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        int i13;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objSgXstV;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.animation.core.MY3jR mY3jR2;
        boolean zANB31q;
        Object objSgXstV3;
        Object objSgXstV4;
        Object objSgXstV5;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(304469771);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onDismiss) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(304469771, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.TagDetailSwipeEduTooltip (TagDetailSwipeEduTooltip.kt:46)");
                }
                Boolean boolValueOf = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(1798748670);
                i13 = i12 & 14;
                if (i13 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((i12 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z13 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new MY3jR(z10, onDismiss, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV, sFMiYaMK94T, i13);
                sFMiYaMK94T.rJCQt16(1798753031);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf2 = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(1798755399);
                zANB31q = sFMiYaMK94T.aNB31q(mY3jR2) | (i13 == 4);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new AAnYcst(z10, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf2, (Function2) objSgXstV3, sFMiYaMK94T, i13);
                androidx.compose.animation.H8UuVVi h8UuVViYxejkub = androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null);
                sFMiYaMK94T.rJCQt16(1798777239);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.ROakya
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(FjjWA4N.oZ7qYn(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.H8UuVVi h8UuVViELbhX59K = h8UuVViYxejkub.eLbhX59K(androidx.compose.animation.Jg4Z0Io9.fk0tr(null, (Function1) objSgXstV4, 1, null));
                androidx.compose.animation.RkdvoZ rkdvoZRJCQt16 = androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null);
                sFMiYaMK94T.rJCQt16(1798779127);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.CPitRVD
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(FjjWA4N.rjljd6i(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                androidx.compose.animation.HicDZW.osx7Pl0E(z10, jqavh5, h8UuVViELbhX59K, rkdvoZRJCQt16.eLbhX59K(androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-62566093, true, new RFQ3AA8(mY3jR2), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | i13 | 200064, 16);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.BcXKTU
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FjjWA4N.zPJpxWz(z10, onDismiss, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i12 & 147) == 146) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(304469771, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.TagDetailSwipeEduTooltip (TagDetailSwipeEduTooltip.kt:46)");
            }
            Boolean boolValueOf3 = Boolean.valueOf(z10);
            sFMiYaMK94T.rJCQt16(1798748670);
            i13 = i12 & 14;
            if (i13 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i12 & 112) == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | z11;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z13) {
                objSgXstV = new MY3jR(z10, onDismiss, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(z10, onDismiss, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf3, (Function2) objSgXstV, sFMiYaMK94T, i13);
            sFMiYaMK94T.rJCQt16(1798753031);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf4 = Boolean.valueOf(z10);
            sFMiYaMK94T.rJCQt16(1798755399);
            zANB31q = sFMiYaMK94T.aNB31q(mY3jR2) | (i13 == 4);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV3 = new AAnYcst(z10, mY3jR2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new AAnYcst(z10, mY3jR2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf4, (Function2) objSgXstV3, sFMiYaMK94T, i13);
            androidx.compose.animation.H8UuVVi h8UuVViYxejkub2 = androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null);
            sFMiYaMK94T.rJCQt16(1798777239);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.ROakya
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(FjjWA4N.oZ7qYn(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.H8UuVVi h8UuVViELbhX59K2 = h8UuVViYxejkub2.eLbhX59K(androidx.compose.animation.Jg4Z0Io9.fk0tr(null, (Function1) objSgXstV4, 1, null));
            androidx.compose.animation.RkdvoZ rkdvoZRJCQt17 = androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null);
            sFMiYaMK94T.rJCQt16(1798779127);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.CPitRVD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(FjjWA4N.rjljd6i(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            androidx.compose.animation.HicDZW.osx7Pl0E(z10, jqavh6, h8UuVViELbhX59K2, rkdvoZRJCQt17.eLbhX59K(androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-62566093, true, new RFQ3AA8(mY3jR2), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | i13 | 200064, 16);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(304469771, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.TagDetailSwipeEduTooltip (TagDetailSwipeEduTooltip.kt:46)");
            }
            Boolean boolValueOf5 = Boolean.valueOf(z10);
            sFMiYaMK94T.rJCQt16(1798748670);
            i13 = i12 & 14;
            if (i13 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i12 & 112) == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | z11;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z13) {
                objSgXstV = new MY3jR(z10, onDismiss, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(z10, onDismiss, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf5, (Function2) objSgXstV, sFMiYaMK94T, i13);
            sFMiYaMK94T.rJCQt16(1798753031);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf6 = Boolean.valueOf(z10);
            sFMiYaMK94T.rJCQt16(1798755399);
            zANB31q = sFMiYaMK94T.aNB31q(mY3jR2) | (i13 == 4);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV3 = new AAnYcst(z10, mY3jR2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new AAnYcst(z10, mY3jR2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf6, (Function2) objSgXstV3, sFMiYaMK94T, i13);
            androidx.compose.animation.H8UuVVi h8UuVViYxejkub3 = androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null);
            sFMiYaMK94T.rJCQt16(1798777239);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.ROakya
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(FjjWA4N.oZ7qYn(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.H8UuVVi h8UuVViELbhX59K3 = h8UuVViYxejkub3.eLbhX59K(androidx.compose.animation.Jg4Z0Io9.fk0tr(null, (Function1) objSgXstV4, 1, null));
            androidx.compose.animation.RkdvoZ rkdvoZRJCQt18 = androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null);
            sFMiYaMK94T.rJCQt16(1798779127);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.CPitRVD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(FjjWA4N.rjljd6i(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            androidx.compose.animation.HicDZW.osx7Pl0E(z10, jqavh7, h8UuVViELbhX59K3, rkdvoZRJCQt18.eLbhX59K(androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-62566093, true, new RFQ3AA8(mY3jR2), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | i13 | 200064, 16);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.BcXKTU
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FjjWA4N.zPJpxWz(z10, onDismiss, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int oZ7qYn(int i10) {
        return (-i10) / 2;
    }

    public static final Unit q1ORKN(long j10, long j11, androidx.compose.ui.graphics.drawscope.XbU7b Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(Canvas.eszJ2B0a());
        float fDUI84 = fu36n3.VVpVRy.dUI84(Canvas.eszJ2B0a());
        FjpcyPCD fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
        float f10 = fRjljd6i / 2.0f;
        fjpcyPCDEszJ2B0a.eszJ2B0a(f10, fDUI84);
        fjpcyPCDEszJ2B0a.aXYSYCVY(0.0f, -1.0f);
        fjpcyPCDEszJ2B0a.aXYSYCVY(fRjljd6i, -1.0f);
        fjpcyPCDEszJ2B0a.close();
        androidx.compose.ui.graphics.drawscope.XbU7b.kOOHmYh(Canvas, fjpcyPCDEszJ2B0a, j10, 0.0f, null, null, 0, 60, null);
        FjpcyPCD fjpcyPCDEszJ2B0a2 = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
        fjpcyPCDEszJ2B0a2.eszJ2B0a(0.0f, 0.0f);
        fjpcyPCDEszJ2B0a2.aXYSYCVY(f10, fDUI84);
        fjpcyPCDEszJ2B0a2.aXYSYCVY(fRjljd6i, 0.0f);
        androidx.compose.ui.graphics.drawscope.XbU7b.kOOHmYh(Canvas, fjpcyPCDEszJ2B0a2, j11, 0.0f, new androidx.compose.ui.graphics.drawscope.Lx1jI(Canvas.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(1)), 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(final androidx.compose.ui.JQAVH modifier, final long j10, final long j11, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(155680705);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j11) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(155680705, i11, -1, "net.one97.paytm.passbook.tags.v3.composables.TooltipArrowDown (TagDetailSwipeEduTooltip.kt:150)");
            }
            sFMiYaMK94T.rJCQt16(-1902570258);
            boolean z10 = ((i11 & 112) == 32) | ((i11 & 896) == 256);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FjjWA4N.q1ORKN(j10, j11, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.Bv3FS.eszJ2B0a(modifier, (Function1) objSgXstV, sFMiYaMK94T, i11 & 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.ZIAa4n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FjjWA4N.uTIfLNK0(modifier, j10, j11, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int rjljd6i(int i10) {
        return (-i10) / 2;
    }

    public static final Unit uTIfLNK0(androidx.compose.ui.JQAVH jqavh, long j10, long j11, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        qLLw0g(jqavh, j10, j11, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0404  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x010f  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b  */
    /* JADX WARN: Code duplicated, block: B:65:0x011f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0140  */
    /* JADX WARN: Code duplicated, block: B:70:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x0352  */
    /* JADX WARN: Code duplicated, block: B:88:0x035e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0362  */
    /* JADX WARN: Code duplicated, block: B:92:0x0381  */
    /* JADX WARN: Code duplicated, block: B:94:0x038f  */
    /* JADX WARN: Code duplicated, block: B:97:0x03f7  */
    public static final void uYRSwDm(final String badgeText, final String bodyText, androidx.compose.ui.JQAVH jqavh, float f10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.JQAVH jqavh2;
        int i13;
        float f11;
        int i14;
        float fQLLw0g;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final float f12;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(534892939);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(badgeText) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(bodyText) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    f11 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i15 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                    } else {
                        fQLLw0g = f11;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(534892939, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.TooltipBoxWithBottomRightArrow (TagDetailSwipeEduTooltip.kt:103)");
                    }
                    long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNoticeWeak, sFMiYaMK94T, 0);
                    int i16 = i12;
                    long jZDWsfFRp2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0);
                    long jZDWsfFRp3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
                    long jZDWsfFRp4 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.badgeBackgroundHighlight, sFMiYaMK94T, 0);
                    float f13 = 8;
                    float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f13);
                    float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(16);
                    float fQLLw0g4 = fxz8mb.GU39Hcg.qLLw0g(12);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz = mY3jR.zPJpxWz();
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstZPJpxWz, sFMiYaMK94T, 48);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh2);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.ui.JQAVH jqavh3 = jqavh2;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR3, null, false, 3, null), jZDWsfFRp, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g2)), fxz8mb.GU39Hcg.qLLw0g(1), jZDWsfFRp2, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g2)), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(6));
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.q1ORKN(), sFMiYaMK94T, 0);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
                    function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                    function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    float f14 = 4;
                    float f15 = 2;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(badgeText, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR3, jZDWsfFRp4, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f15)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), jZDWsfFRp3, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, i16 & 14, 0, 65532);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f14)), sFMiYaMK94T, 6);
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(bodyText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), jZDWsfFRp3, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, (i16 >> 3) & 14, 0, 65534);
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fQLLw0g4), 0.0f, fxz8mb.GU39Hcg.qLLw0g(-1), 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
                    function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR2.dUI84());
                    function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR2.osx7Pl0E());
                    qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR3, mY3jR.uYRSwDm()), 0.0f, 0.0f, ((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fQLLw0g - fxz8mb.GU39Hcg.qLLw0g(fQLLw0g3 / f15))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)))).rJCQt16(), 0.0f, 11, null), fQLLw0g3, fQLLw0g4), jZDWsfFRp, jZDWsfFRp2, sFMiYaMK94T, 0);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f12 = fQLLw0g;
                    jqavh2 = jqavh3;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    f12 = f11;
                    sFMiYa2 = sFMiYaMK94T;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.AjKBk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.yxejkub(badgeText, bodyText, jqavh2, f12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            f11 = f10;
            if ((i12 & 1171) == 1170) {
                if (i15 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                } else {
                    fQLLw0g = f11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(534892939, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.TooltipBoxWithBottomRightArrow (TagDetailSwipeEduTooltip.kt:103)");
                }
                long jZDWsfFRp5 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNoticeWeak, sFMiYaMK94T, 0);
                int i17 = i12;
                long jZDWsfFRp6 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0);
                long jZDWsfFRp7 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
                long jZDWsfFRp8 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.badgeBackgroundHighlight, sFMiYaMK94T, 0);
                float f16 = 8;
                float fQLLw0g5 = fxz8mb.GU39Hcg.qLLw0g(f16);
                float fQLLw0g6 = fxz8mb.GU39Hcg.qLLw0g(16);
                float fQLLw0g7 = fxz8mb.GU39Hcg.qLLw0g(12);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz2 = mY3jR4.zPJpxWz();
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), aAnYcstZPJpxWz2, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR6, null, false, 3, null), jZDWsfFRp5, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g5)), fxz8mb.GU39Hcg.qLLw0g(1), jZDWsfFRp6, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g5)), fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(6));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR4.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g2);
                function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
                function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                float f17 = 4;
                float f18 = 2;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(badgeText, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR6, jZDWsfFRp8, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f17))), fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(f18)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), jZDWsfFRp7, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, i17 & 14, 0, 65532);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f17)), sFMiYaMK94T, 6);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(bodyText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), jZDWsfFRp7, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, (i17 >> 3) & 14, 0, 65534);
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null), fQLLw0g7), 0.0f, fxz8mb.GU39Hcg.qLLw0g(-1), 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K2);
                function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp6, mY3jR5.dUI84());
                function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E6, mY3jR5.osx7Pl0E());
                qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR6, mY3jR4.uYRSwDm()), 0.0f, 0.0f, ((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fQLLw0g - fxz8mb.GU39Hcg.qLLw0g(fQLLw0g6 / f18))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)))).rJCQt16(), 0.0f, 11, null), fQLLw0g6, fQLLw0g7), jZDWsfFRp5, jZDWsfFRp6, sFMiYaMK94T, 0);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f12 = fQLLw0g;
                jqavh2 = jqavh4;
            } else {
                if (i15 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                } else {
                    fQLLw0g = f11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(534892939, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.TooltipBoxWithBottomRightArrow (TagDetailSwipeEduTooltip.kt:103)");
                }
                long jZDWsfFRp9 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNoticeWeak, sFMiYaMK94T, 0);
                int i18 = i12;
                long jZDWsfFRp10 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0);
                long jZDWsfFRp11 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
                long jZDWsfFRp12 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.badgeBackgroundHighlight, sFMiYaMK94T, 0);
                float f19 = 8;
                float fQLLw0g8 = fxz8mb.GU39Hcg.qLLw0g(f19);
                float fQLLw0g9 = fxz8mb.GU39Hcg.qLLw0g(16);
                float fQLLw0g10 = fxz8mb.GU39Hcg.qLLw0g(12);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz3 = mY3jR7.zPJpxWz();
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), aAnYcstZPJpxWz3, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh2);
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
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR8.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR8.dUI84());
                function2AXYSYCVY = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR8.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR9 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR9, null, false, 3, null), jZDWsfFRp9, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g8)), fxz8mb.GU39Hcg.qLLw0g(1), jZDWsfFRp10, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g8)), fxz8mb.GU39Hcg.qLLw0g(f19), fxz8mb.GU39Hcg.qLLw0g(6));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR7.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g3);
                function0EszJ2B0a2 = mY3jR8.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR8.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR8.dUI84());
                function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR8.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                float f110 = 4;
                float f111 = 2;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(badgeText, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR9, jZDWsfFRp12, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f110))), fxz8mb.GU39Hcg.qLLw0g(f19), fxz8mb.GU39Hcg.qLLw0g(f111)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), jZDWsfFRp11, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, i18 & 14, 0, 65532);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR9, fxz8mb.GU39Hcg.qLLw0g(f110)), sFMiYaMK94T, 6);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(bodyText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), jZDWsfFRp11, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, (i18 >> 3) & 14, 0, 65534);
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR9, 0.0f, 1, null), fQLLw0g10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(-1), 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR7.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K3);
                function0EszJ2B0a3 = mY3jR8.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn3, mY3jR8.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp9, mY3jR8.dUI84());
                function2AXYSYCVY3 = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E9, mY3jR8.osx7Pl0E());
                qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR9, mY3jR7.uYRSwDm()), 0.0f, 0.0f, ((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fQLLw0g - fxz8mb.GU39Hcg.qLLw0g(fQLLw0g9 / f111))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)))).rJCQt16(), 0.0f, 11, null), fQLLw0g9, fQLLw0g10), jZDWsfFRp9, jZDWsfFRp10, sFMiYaMK94T, 0);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f12 = fQLLw0g;
                jqavh2 = jqavh5;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.AjKBk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FjjWA4N.yxejkub(badgeText, bodyText, jqavh2, f12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                f11 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i12 & 1171) == 1170) {
                if (i15 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                } else {
                    fQLLw0g = f11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(534892939, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.TooltipBoxWithBottomRightArrow (TagDetailSwipeEduTooltip.kt:103)");
                }
                long jZDWsfFRp13 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNoticeWeak, sFMiYaMK94T, 0);
                int i19 = i12;
                long jZDWsfFRp14 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0);
                long jZDWsfFRp15 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
                long jZDWsfFRp16 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.badgeBackgroundHighlight, sFMiYaMK94T, 0);
                float f112 = 8;
                float fQLLw0g11 = fxz8mb.GU39Hcg.qLLw0g(f112);
                float fQLLw0g12 = fxz8mb.GU39Hcg.qLLw0g(16);
                float fQLLw0g13 = fxz8mb.GU39Hcg.qLLw0g(12);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR10 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz4 = mY3jR10.zPJpxWz();
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd4.oZ7qYn(), aAnYcstZPJpxWz4, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh2);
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
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR11.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR11.dUI84());
                function2AXYSYCVY = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR11.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR12 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQLLw0g4 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR12, null, false, 3, null), jZDWsfFRp13, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g11)), fxz8mb.GU39Hcg.qLLw0g(1), jZDWsfFRp14, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g11)), fxz8mb.GU39Hcg.qLLw0g(f112), fxz8mb.GU39Hcg.qLLw0g(6));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd4.dUI84(), mY3jR10.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g4);
                function0EszJ2B0a2 = mY3jR11.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY4, mY3jR11.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11, mY3jR11.dUI84());
                function2AXYSYCVY2 = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11, mY3jR11.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU4 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                float f113 = 4;
                float f114 = 2;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(badgeText, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR12, jZDWsfFRp16, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f113))), fxz8mb.GU39Hcg.qLLw0g(f112), fxz8mb.GU39Hcg.qLLw0g(f114)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), jZDWsfFRp15, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, i19 & 14, 0, 65532);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR12, fxz8mb.GU39Hcg.qLLw0g(f113)), sFMiYaMK94T, 6);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(bodyText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), jZDWsfFRp15, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, (i19 >> 3) & 14, 0, 65534);
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhELbhX59K4 = androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR12, 0.0f, 1, null), fQLLw0g13), 0.0f, fxz8mb.GU39Hcg.qLLw0g(-1), 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR10.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K4);
                function0EszJ2B0a3 = mY3jR11.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn4, mY3jR11.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp12, mY3jR11.dUI84());
                function2AXYSYCVY3 = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E12, mY3jR11.osx7Pl0E());
                qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR12, mY3jR10.uYRSwDm()), 0.0f, 0.0f, ((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fQLLw0g - fxz8mb.GU39Hcg.qLLw0g(fQLLw0g12 / f114))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)))).rJCQt16(), 0.0f, 11, null), fQLLw0g12, fQLLw0g13), jZDWsfFRp13, jZDWsfFRp14, sFMiYaMK94T, 0);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f12 = fQLLw0g;
                jqavh2 = jqavh6;
            } else {
                if (i15 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
                } else {
                    fQLLw0g = f11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(534892939, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.TooltipBoxWithBottomRightArrow (TagDetailSwipeEduTooltip.kt:103)");
                }
                long jZDWsfFRp17 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNoticeWeak, sFMiYaMK94T, 0);
                int i110 = i12;
                long jZDWsfFRp18 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0);
                long jZDWsfFRp19 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
                long jZDWsfFRp110 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.badgeBackgroundHighlight, sFMiYaMK94T, 0);
                float f115 = 8;
                float fQLLw0g14 = fxz8mb.GU39Hcg.qLLw0g(f115);
                float fQLLw0g15 = fxz8mb.GU39Hcg.qLLw0g(16);
                float fQLLw0g16 = fxz8mb.GU39Hcg.qLLw0g(12);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR13 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz5 = mY3jR13.zPJpxWz();
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd5.oZ7qYn(), aAnYcstZPJpxWz5, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh2);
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
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR14.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR14.dUI84());
                function2AXYSYCVY = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR14.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR15 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQLLw0g5 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR15, null, false, 3, null), jZDWsfFRp17, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g14)), fxz8mb.GU39Hcg.qLLw0g(1), jZDWsfFRp18, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g14)), fxz8mb.GU39Hcg.qLLw0g(f115), fxz8mb.GU39Hcg.qLLw0g(6));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd5.dUI84(), mY3jR13.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g5);
                function0EszJ2B0a2 = mY3jR14.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY5, mY3jR14.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR14.dUI84());
                function2AXYSYCVY2 = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR14.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU5 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                float f116 = 4;
                float f117 = 2;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(badgeText, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR15, jZDWsfFRp110, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f116))), fxz8mb.GU39Hcg.qLLw0g(f115), fxz8mb.GU39Hcg.qLLw0g(f117)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), jZDWsfFRp19, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, i110 & 14, 0, 65532);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR15, fxz8mb.GU39Hcg.qLLw0g(f116)), sFMiYaMK94T, 6);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(bodyText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), jZDWsfFRp19, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, (i110 >> 3) & 14, 0, 65534);
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhELbhX59K5 = androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR15, 0.0f, 1, null), fQLLw0g16), 0.0f, fxz8mb.GU39Hcg.qLLw0g(-1), 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR13.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K5);
                function0EszJ2B0a3 = mY3jR14.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn5, mY3jR14.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp15, mY3jR14.dUI84());
                function2AXYSYCVY3 = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E15, mY3jR14.osx7Pl0E());
                qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR15, mY3jR13.uYRSwDm()), 0.0f, 0.0f, ((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fQLLw0g - fxz8mb.GU39Hcg.qLLw0g(fQLLw0g15 / f117))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)))).rJCQt16(), 0.0f, 11, null), fQLLw0g15, fQLLw0g16), jZDWsfFRp17, jZDWsfFRp18, sFMiYaMK94T, 0);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f12 = fQLLw0g;
                jqavh2 = jqavh7;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.AjKBk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FjjWA4N.yxejkub(badgeText, bodyText, jqavh2, f12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        f11 = f10;
        if ((i12 & 1171) == 1170) {
            if (i15 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
            } else {
                fQLLw0g = f11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(534892939, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.TooltipBoxWithBottomRightArrow (TagDetailSwipeEduTooltip.kt:103)");
            }
            long jZDWsfFRp111 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNoticeWeak, sFMiYaMK94T, 0);
            int i111 = i12;
            long jZDWsfFRp112 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0);
            long jZDWsfFRp113 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
            long jZDWsfFRp114 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.badgeBackgroundHighlight, sFMiYaMK94T, 0);
            float f118 = 8;
            float fQLLw0g17 = fxz8mb.GU39Hcg.qLLw0g(f118);
            float fQLLw0g18 = fxz8mb.GU39Hcg.qLLw0g(16);
            float fQLLw0g19 = fxz8mb.GU39Hcg.qLLw0g(12);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR16 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz6 = mY3jR16.zPJpxWz();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd6.oZ7qYn(), aAnYcstZPJpxWz6, sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR17.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.ui.JQAVH jqavh8 = jqavh2;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR17.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp16, mY3jR17.dUI84());
            function2AXYSYCVY = mY3jR17.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E16, mY3jR17.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR18 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQLLw0g6 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR18, null, false, 3, null), jZDWsfFRp111, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g17)), fxz8mb.GU39Hcg.qLLw0g(1), jZDWsfFRp112, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g17)), fxz8mb.GU39Hcg.qLLw0g(f118), fxz8mb.GU39Hcg.qLLw0g(6));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd6.dUI84(), mY3jR16.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g6);
            function0EszJ2B0a2 = mY3jR17.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY6, mY3jR17.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp17, mY3jR17.dUI84());
            function2AXYSYCVY2 = mY3jR17.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E17, mY3jR17.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU6 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            float f119 = 4;
            float f1110 = 2;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(badgeText, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR18, jZDWsfFRp114, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f119))), fxz8mb.GU39Hcg.qLLw0g(f118), fxz8mb.GU39Hcg.qLLw0g(f1110)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), jZDWsfFRp113, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, i111 & 14, 0, 65532);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR18, fxz8mb.GU39Hcg.qLLw0g(f119)), sFMiYaMK94T, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(bodyText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), jZDWsfFRp113, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, (i111 >> 3) & 14, 0, 65534);
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhELbhX59K6 = androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR18, 0.0f, 1, null), fQLLw0g19), 0.0f, fxz8mb.GU39Hcg.qLLw0g(-1), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR16.yxejkub(), false);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K6);
            function0EszJ2B0a3 = mY3jR17.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn6, mY3jR17.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp18, mY3jR17.dUI84());
            function2AXYSYCVY3 = mY3jR17.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E18, mY3jR17.osx7Pl0E());
            qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR18, mY3jR16.uYRSwDm()), 0.0f, 0.0f, ((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fQLLw0g - fxz8mb.GU39Hcg.qLLw0g(fQLLw0g18 / f1110))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)))).rJCQt16(), 0.0f, 11, null), fQLLw0g18, fQLLw0g19), jZDWsfFRp111, jZDWsfFRp112, sFMiYaMK94T, 0);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f12 = fQLLw0g;
            jqavh2 = jqavh8;
        } else {
            if (i15 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
            } else {
                fQLLw0g = f11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(534892939, i12, -1, "net.one97.paytm.passbook.tags.v3.composables.TooltipBoxWithBottomRightArrow (TagDetailSwipeEduTooltip.kt:103)");
            }
            long jZDWsfFRp115 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundNoticeWeak, sFMiYaMK94T, 0);
            int i112 = i12;
            long jZDWsfFRp116 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0);
            long jZDWsfFRp117 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
            long jZDWsfFRp118 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.badgeBackgroundHighlight, sFMiYaMK94T, 0);
            float f1111 = 8;
            float fQLLw0g110 = fxz8mb.GU39Hcg.qLLw0g(f1111);
            float fQLLw0g111 = fxz8mb.GU39Hcg.qLLw0g(16);
            float fQLLw0g112 = fxz8mb.GU39Hcg.qLLw0g(12);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR19 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz7 = mY3jR19.zPJpxWz();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd7.oZ7qYn(), aAnYcstZPJpxWz7, sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR110 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.ui.JQAVH jqavh9 = jqavh2;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR110.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR110.dUI84());
            function2AXYSYCVY = mY3jR110.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E19, mY3jR110.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR111 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQLLw0g7 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR111, null, false, 3, null), jZDWsfFRp115, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g110)), fxz8mb.GU39Hcg.qLLw0g(1), jZDWsfFRp116, r11p5ikb.GU39Hcg.ivfTYNl(fQLLw0g110)), fxz8mb.GU39Hcg.qLLw0g(f1111), fxz8mb.GU39Hcg.qLLw0g(6));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd7.dUI84(), mY3jR19.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g7);
            function0EszJ2B0a2 = mY3jR110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY7, mY3jR110.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp110, mY3jR110.dUI84());
            function2AXYSYCVY2 = mY3jR110.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E110, mY3jR110.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU7 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            float f1112 = 4;
            float f1113 = 2;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(badgeText, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR111, jZDWsfFRp118, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f1112))), fxz8mb.GU39Hcg.qLLw0g(f1111), fxz8mb.GU39Hcg.qLLw0g(f1113)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), jZDWsfFRp117, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, i112 & 14, 0, 65532);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR111, fxz8mb.GU39Hcg.qLLw0g(f1112)), sFMiYaMK94T, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(bodyText, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), jZDWsfFRp117, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, (i112 >> 3) & 14, 0, 65534);
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhELbhX59K7 = androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111, 0.0f, 1, null), fQLLw0g112), 0.0f, fxz8mb.GU39Hcg.qLLw0g(-1), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR19.yxejkub(), false);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K7);
            function0EszJ2B0a3 = mY3jR110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn7, mY3jR110.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp111, mY3jR110.dUI84());
            function2AXYSYCVY3 = mY3jR110.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E111, mY3jR110.osx7Pl0E());
            qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR111, mY3jR19.uYRSwDm()), 0.0f, 0.0f, ((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(fQLLw0g - fxz8mb.GU39Hcg.qLLw0g(fQLLw0g111 / f1113))), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)))).rJCQt16(), 0.0f, 11, null), fQLLw0g111, fQLLw0g112), jZDWsfFRp115, jZDWsfFRp116, sFMiYaMK94T, 0);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f12 = fQLLw0g;
            jqavh2 = jqavh9;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.AjKBk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FjjWA4N.yxejkub(badgeText, bodyText, jqavh2, f12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit yxejkub(String str, String str2, androidx.compose.ui.JQAVH jqavh, float f10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        uYRSwDm(str, str2, jqavh, f10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(boolean z10, Function0 function0, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        dUI84(z10, function0, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
