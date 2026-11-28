package net.one97.paytm.moneytransfer.eas_revamp.components;

import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ZQB7k {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Boolean, Unit> $animateSound;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $startAnimation$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super Boolean, Unit> function1, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$animateSound = function1;
            this.$startAnimation$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$animateSound, this.$startAnimation$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$animateSound.invoke(Boxing.boxBoolean(ZQB7k.uTIfLNK0(this.$startAnimation$delegate)));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $animated;
        final /* synthetic */ Function0<Unit> $onAnimationStarted;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $startAnimation$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, Function0<Unit> function0, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$animated = z10;
            this.$onAnimationStarted = function0;
            this.$startAnimation$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$animated, this.$onAnimationStarted, this.$startAnimation$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$animated) {
                this.$onAnimationStarted.invoke();
                ZQB7k.uYRSwDm(this.$startAnimation$delegate, true);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84(boolean z10) {
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(Float f10, Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N, float f11) {
        Float fValueOf = Float.valueOf(f11);
        if (f10 == null) {
            f10 = Float.valueOf(0.0f);
        }
        if (Intrinsics.areEqual((Object) fValueOf, (Object) f10)) {
            uYRSwDm(fjjWA4N, false);
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0120  */
    /* JADX WARN: Code duplicated, block: B:103:0x012a  */
    /* JADX WARN: Code duplicated, block: B:104:0x012d  */
    /* JADX WARN: Code duplicated, block: B:108:0x013b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0151  */
    /* JADX WARN: Code duplicated, block: B:114:0x0158  */
    /* JADX WARN: Code duplicated, block: B:121:0x016c A[PHI: r0 r6 r7 r8 r9 r10
  0x016c: PHI (r0v28 kotlin.jvm.functions.Function0) = (r0v10 kotlin.jvm.functions.Function0), (r0v31 kotlin.jvm.functions.Function0) binds: [B:141:0x01d9, B:120:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016c: PHI (r6v5 kotlin.jvm.functions.Function1) = (r6v2 kotlin.jvm.functions.Function1), (r6v1 kotlin.jvm.functions.Function1) binds: [B:141:0x01d9, B:120:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016c: PHI (r7v7 androidx.compose.ui.JQAVH) = (r7v4 androidx.compose.ui.JQAVH), (r7v3 androidx.compose.ui.JQAVH) binds: [B:141:0x01d9, B:120:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016c: PHI (r8v29 int) = (r8v24 int), (r8v30 int) binds: [B:141:0x01d9, B:120:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016c: PHI (r9v44 androidx.compose.ui.text.ZTkvew3) = (r9v21 androidx.compose.ui.text.ZTkvew3), (r9v20 androidx.compose.ui.text.ZTkvew3) binds: [B:141:0x01d9, B:120:0x016a] A[DONT_GENERATE, DONT_INLINE]
  0x016c: PHI (r10v6 java.lang.String) = (r10v2 java.lang.String), (r10v1 java.lang.String) binds: [B:141:0x01d9, B:120:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0174  */
    /* JADX WARN: Code duplicated, block: B:127:0x017b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0190  */
    /* JADX WARN: Code duplicated, block: B:131:0x0195  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:142:0x01db  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:148:0x0205  */
    /* JADX WARN: Code duplicated, block: B:151:0x0227  */
    /* JADX WARN: Code duplicated, block: B:154:0x023d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0244  */
    /* JADX WARN: Code duplicated, block: B:159:0x0267  */
    /* JADX WARN: Code duplicated, block: B:160:0x026a  */
    /* JADX WARN: Code duplicated, block: B:163:0x0272  */
    /* JADX WARN: Code duplicated, block: B:165:0x0278  */
    /* JADX WARN: Code duplicated, block: B:168:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:172:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:173:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:176:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:182:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:185:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:187:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:190:0x0315 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:197:0x035f  */
    /* JADX WARN: Code duplicated, block: B:199:0x036c  */
    /* JADX WARN: Code duplicated, block: B:200:0x0373  */
    /* JADX WARN: Code duplicated, block: B:203:0x0391  */
    /* JADX WARN: Code duplicated, block: B:207:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:211:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:90:0x0102  */
    /* JADX WARN: Code duplicated, block: B:92:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0115  */
    /* JADX WARN: Code duplicated, block: B:99:0x011c  */
    public static final void osx7Pl0E(androidx.compose.ui.JQAVH jqavh, final String str, final String amount, final boolean z10, androidx.compose.ui.text.ZTkvew3 zTkvew3, final long j10, String str2, Function1 function1, Function0 function0, Function0 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY;
        int i13;
        String str3;
        int i14;
        int i15;
        Function1 function3;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Function0 function4;
        Object objSgXstV;
        final Function0 function5;
        Object objSgXstV2;
        Object objSgXstV3;
        final Float fRJCQt16;
        Object objSgXstV4;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        float fFloatValue;
        boolean z11;
        boolean z12;
        Object objSgXstV5;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objSgXstV6;
        boolean z16;
        Object objSgXstV7;
        StringBuilder sb2;
        String strAXYSYCVY;
        String string;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function0 function6;
        final String str4;
        final androidx.compose.ui.text.ZTkvew3 zTkvew4;
        final Function0 function7;
        final Function1 function8;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(amount, "amount");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(795004398);
        int i21 = i11 & 1;
        if (i21 != 0) {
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
            i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(amount) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                zTkvew3AXYSYCVY = zTkvew3;
                int i22 = sFMiYaMK94T.mTWLV(zTkvew3AXYSYCVY) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                i12 |= i22;
            } else {
                zTkvew3AXYSYCVY = zTkvew3;
            }
            i12 |= i22;
        } else {
            zTkvew3AXYSYCVY = zTkvew3;
        }
        if ((i11 & 32) == 0) {
            if ((i10 & 196608) == 0) {
                i12 |= sFMiYaMK94T.bsO5Vo(j10) ? 131072 : 65536;
            }
            i13 = i11 & 64;
            if (i13 != 0) {
                i12 |= 1572864;
                str3 = str2;
            } else {
                str3 = str2;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i12 |= i14;
                }
            }
            i15 = i11 & 128;
            if (i15 != 0) {
                i12 |= 12582912;
                function3 = function1;
            } else {
                function3 = function1;
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i12 |= i16;
                }
            }
            i17 = i11 & 256;
            if (i17 != 0) {
                i12 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i12 |= i18;
            }
            i19 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i19 != 0) {
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i12 |= i20;
                }
                if ((i12 & 306783379) == 306783378 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if (i21 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                        }
                        if (i13 != 0) {
                            str3 = "";
                        }
                        if (i15 != 0) {
                            sFMiYaMK94T.rJCQt16(-2026425125);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function3 = (Function1) objSgXstV3;
                        }
                        if (i17 != 0) {
                            sFMiYaMK94T.rJCQt16(-2026423813);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ZQB7k.qLLw0g();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            function4 = (Function0) objSgXstV2;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function4 = function0;
                        }
                        if (i19 != 0) {
                            sFMiYaMK94T.rJCQt16(-2026422469);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ZQB7k.q1ORKN();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            function5 = (Function0) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        androidx.compose.ui.text.ZTkvew3 zTkvew5 = zTkvew3AXYSYCVY;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(795004398, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AnimatedAmount (AnimatedAmount.kt:38)");
                        }
                        fRJCQt16 = rJCQt16(amount);
                        sFMiYaMK94T.rJCQt16(-2026417861);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                            androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                            objSgXstV4 = fjjWA4NIvfTYNl;
                        }
                        fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                        if (uTIfLNK0(fjjWA4N) || fRJCQt16 == null) {
                            fFloatValue = 0.0f;
                        } else {
                            fFloatValue = fRJCQt16.floatValue();
                        }
                        float f10 = fFloatValue;
                        androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                        sFMiYaMK94T.rJCQt16(-2026406643);
                        boolean zMTWLV = sFMiYaMK94T.mTWLV(fRJCQt16);
                        if ((1879048192 & i12) == 536870912) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = zMTWLV | z11;
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (z12 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                            objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.QwG7ExJ qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm, 0.0f, null, (Function1) objSgXstV5, sFMiYaMK94T, 0, 12);
                        Boolean boolValueOf = Boolean.valueOf(z10);
                        sFMiYaMK94T.rJCQt16(-2026400315);
                        if ((i12 & 7168) == 2048) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((234881024 & i12) == 67108864) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z13 | z14;
                        objSgXstV6 = sFMiYaMK94T.sgXstV();
                        if (z15 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                            objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i23 = i12 >> 9;
                        androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf, fRJCQt16, (Function2) objSgXstV6, sFMiYaMK94T, i23 & 14);
                        Boolean boolValueOf2 = Boolean.valueOf(uTIfLNK0(fjjWA4N));
                        sFMiYaMK94T.rJCQt16(-2026395739);
                        z16 = (29360128 & i12) == 8388608;
                        objSgXstV7 = sFMiYaMK94T.sgXstV();
                        if (z16 || objSgXstV7 == mY3jR.eszJ2B0a()) {
                            objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV7);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                        if (uTIfLNK0(fjjWA4N) || fRJCQt16 == null) {
                            sFMiYaMK94T.rJCQt16(1606627576);
                            sb2 = new StringBuilder();
                            if (str == null) {
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                            } else {
                                strAXYSYCVY = str;
                            }
                            sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                            sb2.append(' ');
                            sFMiYaMK94T.rJCQt16(-2026375893);
                            if (!StringsKt.isBlank(amount)) {
                                sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                            }
                            sFMiYaMK94T.uYRSwDm();
                            string = sb2.toString();
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(1606359333);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(StringsKt.trim((CharSequence) (str == null ? yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0) : str)).toString());
                            sb3.append(' ');
                            sb3.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(String.valueOf(rjljd6i(qwG7ExJZDWsfFRp)))}, sFMiYaMK94T, 0));
                            string = sb3.toString();
                            sFMiYaMK94T.uYRSwDm();
                        }
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(string, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(jqavh2, str3), j10, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew5, sFMiYaMK94T, i23 & 896, (3670016 & (i12 << 6)) | 3120, 55288);
                        sFMiYa2 = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function6 = function5;
                        str4 = str3;
                        zTkvew4 = zTkvew5;
                        function7 = function4;
                        function8 = function3;
                        jqavh3 = jqavh2;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        function4 = function0;
                    }
                    function5 = function2;
                    androidx.compose.ui.text.ZTkvew3 zTkvew6 = zTkvew3AXYSYCVY;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(795004398, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AnimatedAmount (AnimatedAmount.kt:38)");
                    }
                    fRJCQt16 = rJCQt16(amount);
                    sFMiYaMK94T.rJCQt16(-2026417861);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl2);
                        objSgXstV4 = fjjWA4NIvfTYNl2;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    if (uTIfLNK0(fjjWA4N)) {
                        fFloatValue = 0.0f;
                    } else {
                        fFloatValue = 0.0f;
                    }
                    float f11 = fFloatValue;
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm2 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                    sFMiYaMK94T.rJCQt16(-2026406643);
                    boolean zMTWLV2 = sFMiYaMK94T.mTWLV(fRJCQt16);
                    if ((1879048192 & i12) == 536870912) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zMTWLV2 | z11;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.QwG7ExJ qwG7ExJZDWsfFRp2 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, ajKBkUYRSwDm2, 0.0f, null, (Function1) objSgXstV5, sFMiYaMK94T, 0, 12);
                    Boolean boolValueOf3 = Boolean.valueOf(z10);
                    sFMiYaMK94T.rJCQt16(-2026400315);
                    if ((i12 & 7168) == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((234881024 & i12) == 67108864) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z13 | z14;
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (z15) {
                        objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i24 = i12 >> 9;
                    androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf3, fRJCQt16, (Function2) objSgXstV6, sFMiYaMK94T, i24 & 14);
                    Boolean boolValueOf4 = Boolean.valueOf(uTIfLNK0(fjjWA4N));
                    sFMiYaMK94T.rJCQt16(-2026395739);
                    if ((29360128 & i12) == 8388608) {
                    }
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    } else {
                        objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf4, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                    if (uTIfLNK0(fjjWA4N)) {
                        sFMiYaMK94T.rJCQt16(1606627576);
                        sb2 = new StringBuilder();
                        if (str == null) {
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                        } else {
                            strAXYSYCVY = str;
                        }
                        sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                        sb2.append(' ');
                        sFMiYaMK94T.rJCQt16(-2026375893);
                        if (!StringsKt.isBlank(amount)) {
                            sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                        }
                        sFMiYaMK94T.uYRSwDm();
                        string = sb2.toString();
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1606627576);
                        sb2 = new StringBuilder();
                        if (str == null) {
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                        } else {
                            strAXYSYCVY = str;
                        }
                        sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                        sb2.append(' ');
                        sFMiYaMK94T.rJCQt16(-2026375893);
                        if (!StringsKt.isBlank(amount)) {
                            sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                        }
                        sFMiYaMK94T.uYRSwDm();
                        string = sb2.toString();
                        sFMiYaMK94T.uYRSwDm();
                    }
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(string, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(jqavh2, str3), j10, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew6, sFMiYaMK94T, i24 & 896, (3670016 & (i12 << 6)) | 3120, 55288);
                    sFMiYa2 = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function6 = function5;
                    str4 = str3;
                    zTkvew4 = zTkvew6;
                    function7 = function4;
                    function8 = function3;
                    jqavh3 = jqavh2;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    function6 = function2;
                    sFMiYa2 = sFMiYaMK94T;
                    zTkvew4 = zTkvew3AXYSYCVY;
                    str4 = str3;
                    function7 = function0;
                    jqavh3 = jqavh2;
                    function8 = function3;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZTkvew3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ZQB7k.zPJpxWz(jqavh3, str, amount, z10, zTkvew4, j10, str4, function8, function7, function6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 805306368;
            if ((i12 & 306783379) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i13 != 0) {
                        str3 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026425125);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function1) objSgXstV3;
                    }
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026423813);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.qLLw0g();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function4 = (Function0) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function0;
                    }
                    if (i19 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026422469);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.q1ORKN();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function5 = (Function0) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function2;
                    }
                } else {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i13 != 0) {
                        str3 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026425125);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function1) objSgXstV3;
                    }
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026423813);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.qLLw0g();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function4 = (Function0) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function0;
                    }
                    if (i19 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026422469);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.q1ORKN();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function5 = (Function0) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function2;
                    }
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew7 = zTkvew3AXYSYCVY;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(795004398, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AnimatedAmount (AnimatedAmount.kt:38)");
                }
                fRJCQt16 = rJCQt16(amount);
                sFMiYaMK94T.rJCQt16(-2026417861);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl3);
                    objSgXstV4 = fjjWA4NIvfTYNl3;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (uTIfLNK0(fjjWA4N)) {
                    fFloatValue = 0.0f;
                } else {
                    fFloatValue = 0.0f;
                }
                float f12 = fFloatValue;
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm3 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                sFMiYaMK94T.rJCQt16(-2026406643);
                boolean zMTWLV3 = sFMiYaMK94T.mTWLV(fRJCQt16);
                if ((1879048192 & i12) == 536870912) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zMTWLV3 | z11;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.QwG7ExJ qwG7ExJZDWsfFRp3 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f12, ajKBkUYRSwDm3, 0.0f, null, (Function1) objSgXstV5, sFMiYaMK94T, 0, 12);
                Boolean boolValueOf5 = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(-2026400315);
                if ((i12 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((234881024 & i12) == 67108864) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                int i25 = i12 >> 9;
                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf5, fRJCQt16, (Function2) objSgXstV6, sFMiYaMK94T, i25 & 14);
                Boolean boolValueOf6 = Boolean.valueOf(uTIfLNK0(fjjWA4N));
                sFMiYaMK94T.rJCQt16(-2026395739);
                if ((29360128 & i12) == 8388608) {
                }
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf6, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                if (uTIfLNK0(fjjWA4N)) {
                    sFMiYaMK94T.rJCQt16(1606627576);
                    sb2 = new StringBuilder();
                    if (str == null) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = str;
                    }
                    sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                    sb2.append(' ');
                    sFMiYaMK94T.rJCQt16(-2026375893);
                    if (!StringsKt.isBlank(amount)) {
                        sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                    }
                    sFMiYaMK94T.uYRSwDm();
                    string = sb2.toString();
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1606627576);
                    sb2 = new StringBuilder();
                    if (str == null) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = str;
                    }
                    sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                    sb2.append(' ');
                    sFMiYaMK94T.rJCQt16(-2026375893);
                    if (!StringsKt.isBlank(amount)) {
                        sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                    }
                    sFMiYaMK94T.uYRSwDm();
                    string = sb2.toString();
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(string, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(jqavh2, str3), j10, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew7, sFMiYaMK94T, i25 & 896, (3670016 & (i12 << 6)) | 3120, 55288);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function6 = function5;
                str4 = str3;
                zTkvew4 = zTkvew7;
                function7 = function4;
                function8 = function3;
                jqavh3 = jqavh2;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i13 != 0) {
                        str3 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026425125);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function1) objSgXstV3;
                    }
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026423813);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.qLLw0g();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function4 = (Function0) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function0;
                    }
                    if (i19 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026422469);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.q1ORKN();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function5 = (Function0) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function2;
                    }
                } else {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i13 != 0) {
                        str3 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026425125);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function1) objSgXstV3;
                    }
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026423813);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.qLLw0g();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function4 = (Function0) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function0;
                    }
                    if (i19 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026422469);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.q1ORKN();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function5 = (Function0) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function2;
                    }
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew8 = zTkvew3AXYSYCVY;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(795004398, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AnimatedAmount (AnimatedAmount.kt:38)");
                }
                fRJCQt16 = rJCQt16(amount);
                sFMiYaMK94T.rJCQt16(-2026417861);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl4);
                    objSgXstV4 = fjjWA4NIvfTYNl4;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (uTIfLNK0(fjjWA4N)) {
                    fFloatValue = 0.0f;
                } else {
                    fFloatValue = 0.0f;
                }
                float f13 = fFloatValue;
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm4 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                sFMiYaMK94T.rJCQt16(-2026406643);
                boolean zMTWLV4 = sFMiYaMK94T.mTWLV(fRJCQt16);
                if ((1879048192 & i12) == 536870912) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zMTWLV4 | z11;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.QwG7ExJ qwG7ExJZDWsfFRp4 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f13, ajKBkUYRSwDm4, 0.0f, null, (Function1) objSgXstV5, sFMiYaMK94T, 0, 12);
                Boolean boolValueOf7 = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(-2026400315);
                if ((i12 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((234881024 & i12) == 67108864) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                int i26 = i12 >> 9;
                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf7, fRJCQt16, (Function2) objSgXstV6, sFMiYaMK94T, i26 & 14);
                Boolean boolValueOf8 = Boolean.valueOf(uTIfLNK0(fjjWA4N));
                sFMiYaMK94T.rJCQt16(-2026395739);
                if ((29360128 & i12) == 8388608) {
                }
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf8, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                if (uTIfLNK0(fjjWA4N)) {
                    sFMiYaMK94T.rJCQt16(1606627576);
                    sb2 = new StringBuilder();
                    if (str == null) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = str;
                    }
                    sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                    sb2.append(' ');
                    sFMiYaMK94T.rJCQt16(-2026375893);
                    if (!StringsKt.isBlank(amount)) {
                        sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                    }
                    sFMiYaMK94T.uYRSwDm();
                    string = sb2.toString();
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1606627576);
                    sb2 = new StringBuilder();
                    if (str == null) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = str;
                    }
                    sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                    sb2.append(' ');
                    sFMiYaMK94T.rJCQt16(-2026375893);
                    if (!StringsKt.isBlank(amount)) {
                        sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                    }
                    sFMiYaMK94T.uYRSwDm();
                    string = sb2.toString();
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(string, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(jqavh2, str3), j10, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew8, sFMiYaMK94T, i26 & 896, (3670016 & (i12 << 6)) | 3120, 55288);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function6 = function5;
                str4 = str3;
                zTkvew4 = zTkvew8;
                function7 = function4;
                function8 = function3;
                jqavh3 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZTkvew3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ZQB7k.zPJpxWz(jqavh3, str, amount, z10, zTkvew4, j10, str4, function8, function7, function6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 196608;
        i13 = i11 & 64;
        if (i13 != 0) {
            i12 |= 1572864;
            str3 = str2;
        } else {
            str3 = str2;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(str3)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i12 |= i14;
            }
        }
        i15 = i11 & 128;
        if (i15 != 0) {
            i12 |= 12582912;
            function3 = function1;
        } else {
            function3 = function1;
            if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i12 |= i16;
            }
        }
        i17 = i11 & 256;
        if (i17 != 0) {
            i12 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            if (sFMiYaMK94T.aNB31q(function0)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i12 |= i18;
        }
        i19 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i19 != 0) {
            if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i20 = 536870912;
                } else {
                    i20 = 268435456;
                }
                i12 |= i20;
            }
            if ((i12 & 306783379) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i13 != 0) {
                        str3 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026425125);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function1) objSgXstV3;
                    }
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026423813);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.qLLw0g();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function4 = (Function0) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function0;
                    }
                    if (i19 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026422469);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.q1ORKN();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function5 = (Function0) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function2;
                    }
                } else {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i13 != 0) {
                        str3 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026425125);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function1) objSgXstV3;
                    }
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026423813);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.qLLw0g();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function4 = (Function0) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function0;
                    }
                    if (i19 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026422469);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.q1ORKN();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function5 = (Function0) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function2;
                    }
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew9 = zTkvew3AXYSYCVY;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(795004398, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AnimatedAmount (AnimatedAmount.kt:38)");
                }
                fRJCQt16 = rJCQt16(amount);
                sFMiYaMK94T.rJCQt16(-2026417861);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl5);
                    objSgXstV4 = fjjWA4NIvfTYNl5;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (uTIfLNK0(fjjWA4N)) {
                    fFloatValue = 0.0f;
                } else {
                    fFloatValue = 0.0f;
                }
                float f14 = fFloatValue;
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm5 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                sFMiYaMK94T.rJCQt16(-2026406643);
                boolean zMTWLV5 = sFMiYaMK94T.mTWLV(fRJCQt16);
                if ((1879048192 & i12) == 536870912) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zMTWLV5 | z11;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.QwG7ExJ qwG7ExJZDWsfFRp5 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f14, ajKBkUYRSwDm5, 0.0f, null, (Function1) objSgXstV5, sFMiYaMK94T, 0, 12);
                Boolean boolValueOf9 = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(-2026400315);
                if ((i12 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((234881024 & i12) == 67108864) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                int i27 = i12 >> 9;
                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf9, fRJCQt16, (Function2) objSgXstV6, sFMiYaMK94T, i27 & 14);
                Boolean boolValueOf10 = Boolean.valueOf(uTIfLNK0(fjjWA4N));
                sFMiYaMK94T.rJCQt16(-2026395739);
                if ((29360128 & i12) == 8388608) {
                }
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf10, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                if (uTIfLNK0(fjjWA4N)) {
                    sFMiYaMK94T.rJCQt16(1606627576);
                    sb2 = new StringBuilder();
                    if (str == null) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = str;
                    }
                    sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                    sb2.append(' ');
                    sFMiYaMK94T.rJCQt16(-2026375893);
                    if (!StringsKt.isBlank(amount)) {
                        sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                    }
                    sFMiYaMK94T.uYRSwDm();
                    string = sb2.toString();
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1606627576);
                    sb2 = new StringBuilder();
                    if (str == null) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = str;
                    }
                    sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                    sb2.append(' ');
                    sFMiYaMK94T.rJCQt16(-2026375893);
                    if (!StringsKt.isBlank(amount)) {
                        sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                    }
                    sFMiYaMK94T.uYRSwDm();
                    string = sb2.toString();
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(string, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(jqavh2, str3), j10, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew9, sFMiYaMK94T, i27 & 896, (3670016 & (i12 << 6)) | 3120, 55288);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function6 = function5;
                str4 = str3;
                zTkvew4 = zTkvew9;
                function7 = function4;
                function8 = function3;
                jqavh3 = jqavh2;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i13 != 0) {
                        str3 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026425125);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function1) objSgXstV3;
                    }
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026423813);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.qLLw0g();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function4 = (Function0) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function0;
                    }
                    if (i19 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026422469);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.q1ORKN();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function5 = (Function0) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function2;
                    }
                } else {
                    if (i21 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i13 != 0) {
                        str3 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026425125);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function1) objSgXstV3;
                    }
                    if (i17 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026423813);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.qLLw0g();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function4 = (Function0) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function0;
                    }
                    if (i19 != 0) {
                        sFMiYaMK94T.rJCQt16(-2026422469);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZQB7k.q1ORKN();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function5 = (Function0) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function2;
                    }
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew10 = zTkvew3AXYSYCVY;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(795004398, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AnimatedAmount (AnimatedAmount.kt:38)");
                }
                fRJCQt16 = rJCQt16(amount);
                sFMiYaMK94T.rJCQt16(-2026417861);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl6);
                    objSgXstV4 = fjjWA4NIvfTYNl6;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (uTIfLNK0(fjjWA4N)) {
                    fFloatValue = 0.0f;
                } else {
                    fFloatValue = 0.0f;
                }
                float f15 = fFloatValue;
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm6 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                sFMiYaMK94T.rJCQt16(-2026406643);
                boolean zMTWLV6 = sFMiYaMK94T.mTWLV(fRJCQt16);
                if ((1879048192 & i12) == 536870912) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zMTWLV6 | z11;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.QwG7ExJ qwG7ExJZDWsfFRp6 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f15, ajKBkUYRSwDm6, 0.0f, null, (Function1) objSgXstV5, sFMiYaMK94T, 0, 12);
                Boolean boolValueOf11 = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(-2026400315);
                if ((i12 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((234881024 & i12) == 67108864) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (z15) {
                    objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                int i28 = i12 >> 9;
                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf11, fRJCQt16, (Function2) objSgXstV6, sFMiYaMK94T, i28 & 14);
                Boolean boolValueOf12 = Boolean.valueOf(uTIfLNK0(fjjWA4N));
                sFMiYaMK94T.rJCQt16(-2026395739);
                if ((29360128 & i12) == 8388608) {
                }
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf12, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                if (uTIfLNK0(fjjWA4N)) {
                    sFMiYaMK94T.rJCQt16(1606627576);
                    sb2 = new StringBuilder();
                    if (str == null) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = str;
                    }
                    sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                    sb2.append(' ');
                    sFMiYaMK94T.rJCQt16(-2026375893);
                    if (!StringsKt.isBlank(amount)) {
                        sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                    }
                    sFMiYaMK94T.uYRSwDm();
                    string = sb2.toString();
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1606627576);
                    sb2 = new StringBuilder();
                    if (str == null) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = str;
                    }
                    sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                    sb2.append(' ');
                    sFMiYaMK94T.rJCQt16(-2026375893);
                    if (!StringsKt.isBlank(amount)) {
                        sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                    }
                    sFMiYaMK94T.uYRSwDm();
                    string = sb2.toString();
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(string, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(jqavh2, str3), j10, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew10, sFMiYaMK94T, i28 & 896, (3670016 & (i12 << 6)) | 3120, 55288);
                sFMiYa2 = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function6 = function5;
                str4 = str3;
                zTkvew4 = zTkvew10;
                function7 = function4;
                function8 = function3;
                jqavh3 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZTkvew3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ZQB7k.zPJpxWz(jqavh3, str, amount, z10, zTkvew4, j10, str4, function8, function7, function6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 805306368;
        if ((i12 & 306783379) == 306783378) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i21 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                }
                if (i13 != 0) {
                    str3 = "";
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026425125);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function1) objSgXstV3;
                }
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026423813);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZQB7k.qLLw0g();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function4 = (Function0) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function0;
                }
                if (i19 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026422469);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZQB7k.q1ORKN();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function5 = (Function0) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function2;
                }
            } else {
                if (i21 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                }
                if (i13 != 0) {
                    str3 = "";
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026425125);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function1) objSgXstV3;
                }
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026423813);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZQB7k.qLLw0g();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function4 = (Function0) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function0;
                }
                if (i19 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026422469);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZQB7k.q1ORKN();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function5 = (Function0) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function2;
                }
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew11 = zTkvew3AXYSYCVY;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(795004398, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AnimatedAmount (AnimatedAmount.kt:38)");
            }
            fRJCQt16 = rJCQt16(amount);
            sFMiYaMK94T.rJCQt16(-2026417861);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl7);
                objSgXstV4 = fjjWA4NIvfTYNl7;
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            if (uTIfLNK0(fjjWA4N)) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = 0.0f;
            }
            float f16 = fFloatValue;
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm7 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
            sFMiYaMK94T.rJCQt16(-2026406643);
            boolean zMTWLV7 = sFMiYaMK94T.mTWLV(fRJCQt16);
            if ((1879048192 & i12) == 536870912) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zMTWLV7 | z11;
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.QwG7ExJ qwG7ExJZDWsfFRp7 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f16, ajKBkUYRSwDm7, 0.0f, null, (Function1) objSgXstV5, sFMiYaMK94T, 0, 12);
            Boolean boolValueOf13 = Boolean.valueOf(z10);
            sFMiYaMK94T.rJCQt16(-2026400315);
            if ((i12 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((234881024 & i12) == 67108864) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z13 | z14;
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (z15) {
                objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            int i29 = i12 >> 9;
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf13, fRJCQt16, (Function2) objSgXstV6, sFMiYaMK94T, i29 & 14);
            Boolean boolValueOf14 = Boolean.valueOf(uTIfLNK0(fjjWA4N));
            sFMiYaMK94T.rJCQt16(-2026395739);
            if ((29360128 & i12) == 8388608) {
            }
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (z16) {
                objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf14, (Function2) objSgXstV7, sFMiYaMK94T, 0);
            if (uTIfLNK0(fjjWA4N)) {
                sFMiYaMK94T.rJCQt16(1606627576);
                sb2 = new StringBuilder();
                if (str == null) {
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                } else {
                    strAXYSYCVY = str;
                }
                sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                sb2.append(' ');
                sFMiYaMK94T.rJCQt16(-2026375893);
                if (!StringsKt.isBlank(amount)) {
                    sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                }
                sFMiYaMK94T.uYRSwDm();
                string = sb2.toString();
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1606627576);
                sb2 = new StringBuilder();
                if (str == null) {
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                } else {
                    strAXYSYCVY = str;
                }
                sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                sb2.append(' ');
                sFMiYaMK94T.rJCQt16(-2026375893);
                if (!StringsKt.isBlank(amount)) {
                    sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                }
                sFMiYaMK94T.uYRSwDm();
                string = sb2.toString();
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(string, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(jqavh2, str3), j10, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew11, sFMiYaMK94T, i29 & 896, (3670016 & (i12 << 6)) | 3120, 55288);
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function6 = function5;
            str4 = str3;
            zTkvew4 = zTkvew11;
            function7 = function4;
            function8 = function3;
            jqavh3 = jqavh2;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i21 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                }
                if (i13 != 0) {
                    str3 = "";
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026425125);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function1) objSgXstV3;
                }
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026423813);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZQB7k.qLLw0g();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function4 = (Function0) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function0;
                }
                if (i19 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026422469);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZQB7k.q1ORKN();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function5 = (Function0) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function2;
                }
            } else {
                if (i21 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                }
                if (i13 != 0) {
                    str3 = "";
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026425125);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.BgOcqi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZQB7k.dUI84(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function1) objSgXstV3;
                }
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026423813);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FsJiNjAN
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZQB7k.qLLw0g();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function4 = (Function0) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function0;
                }
                if (i19 != 0) {
                    sFMiYaMK94T.rJCQt16(-2026422469);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Kuh1mAB7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZQB7k.q1ORKN();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function5 = (Function0) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function2;
                }
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew12 = zTkvew3AXYSYCVY;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(795004398, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AnimatedAmount (AnimatedAmount.kt:38)");
            }
            fRJCQt16 = rJCQt16(amount);
            sFMiYaMK94T.rJCQt16(-2026417861);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl8);
                objSgXstV4 = fjjWA4NIvfTYNl8;
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            if (uTIfLNK0(fjjWA4N)) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = 0.0f;
            }
            float f17 = fFloatValue;
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm8 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
            sFMiYaMK94T.rJCQt16(-2026406643);
            boolean zMTWLV8 = sFMiYaMK94T.mTWLV(fRJCQt16);
            if ((1879048192 & i12) == 536870912) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zMTWLV8 | z11;
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ECK8f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZQB7k.oZ7qYn(fRJCQt16, function5, fjjWA4N, ((Float) obj).floatValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.QwG7ExJ qwG7ExJZDWsfFRp8 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f17, ajKBkUYRSwDm8, 0.0f, null, (Function1) objSgXstV5, sFMiYaMK94T, 0, 12);
            Boolean boolValueOf15 = Boolean.valueOf(z10);
            sFMiYaMK94T.rJCQt16(-2026400315);
            if ((i12 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((234881024 & i12) == 67108864) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z13 | z14;
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (z15) {
                objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new MY3jR(z10, function4, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            int i210 = i12 >> 9;
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf15, fRJCQt16, (Function2) objSgXstV6, sFMiYaMK94T, i210 & 14);
            Boolean boolValueOf16 = Boolean.valueOf(uTIfLNK0(fjjWA4N));
            sFMiYaMK94T.rJCQt16(-2026395739);
            if ((29360128 & i12) == 8388608) {
            }
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (z16) {
                objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                objSgXstV7 = new AAnYcst(function3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf16, (Function2) objSgXstV7, sFMiYaMK94T, 0);
            if (uTIfLNK0(fjjWA4N)) {
                sFMiYaMK94T.rJCQt16(1606627576);
                sb2 = new StringBuilder();
                if (str == null) {
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                } else {
                    strAXYSYCVY = str;
                }
                sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                sb2.append(' ');
                sFMiYaMK94T.rJCQt16(-2026375893);
                if (!StringsKt.isBlank(amount)) {
                    sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                }
                sFMiYaMK94T.uYRSwDm();
                string = sb2.toString();
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1606627576);
                sb2 = new StringBuilder();
                if (str == null) {
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.avail_balance_txt, sFMiYaMK94T, 0);
                } else {
                    strAXYSYCVY = str;
                }
                sb2.append(StringsKt.trim((CharSequence) strAXYSYCVY).toString());
                sb2.append(' ');
                sFMiYaMK94T.rJCQt16(-2026375893);
                if (!StringsKt.isBlank(amount)) {
                    sb2.append(yse280u.JQAVH.eLbhX59K(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, new Object[]{net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(amount)}, sFMiYaMK94T, 0));
                }
                sFMiYaMK94T.uYRSwDm();
                string = sb2.toString();
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(string, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(jqavh2, str3), j10, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew12, sFMiYaMK94T, i210 & 896, (3670016 & (i12 << 6)) | 3120, 55288);
            sFMiYa2 = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function6 = function5;
            str4 = str3;
            zTkvew4 = zTkvew12;
            function7 = function4;
            function8 = function3;
            jqavh3 = jqavh2;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZTkvew3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZQB7k.zPJpxWz(jqavh3, str, amount, z10, zTkvew4, j10, str4, function8, function7, function6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN() {
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g() {
        return Unit.INSTANCE;
    }

    public static final Float rJCQt16(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        return StringsKt.toFloatOrNull(amount);
    }

    public static final float rjljd6i(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final boolean uTIfLNK0(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final void uYRSwDm(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit zPJpxWz(androidx.compose.ui.JQAVH jqavh, String str, String str2, boolean z10, androidx.compose.ui.text.ZTkvew3 zTkvew3, long j10, String str3, Function1 function1, Function0 function0, Function0 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        osx7Pl0E(jqavh, str, str2, z10, zTkvew3, j10, str3, function1, function0, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
