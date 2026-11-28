package net.one97.paytm.passbook.v2.home.ui.component;

import androidx.compose.animation.core.AjKBk;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Boolean, Unit> $animateSound;
        final /* synthetic */ FjjWA4N $startAnimation$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super Boolean, Unit> function1, FjjWA4N fjjWA4N, Continuation<? super AAnYcst> continuation) {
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
            this.$animateSound.invoke(Boxing.boxBoolean(LNd998w.dUI84(this.$startAnimation$delegate)));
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
        final /* synthetic */ FjjWA4N $startAnimation$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$animated = z10;
            this.$startAnimation$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$animated, this.$startAnimation$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LNd998w.oZ7qYn(this.$startAnimation$delegate, this.$animated);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final boolean dUI84(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit ivfTYNl(boolean z10) {
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit osx7Pl0E(String str, boolean z10, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.ui.JQAVH jqavh, long j10, String str2, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(str, z10, zTkvew3, jqavh, j10, str2, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final float qLLw0g(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final Unit rjljd6i(String str, FjjWA4N fjjWA4N, float f10) {
        if (f10 == Float.parseFloat(str)) {
            oZ7qYn(fjjWA4N, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0129  */
    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:105:0x013a  */
    /* JADX WARN: Code duplicated, block: B:107:0x013f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0151  */
    /* JADX WARN: Code duplicated, block: B:113:0x016e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0187  */
    /* JADX WARN: Code duplicated, block: B:119:0x019c  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:123:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:124:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:129:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:136:0x021e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0221  */
    /* JADX WARN: Code duplicated, block: B:140:0x0228  */
    /* JADX WARN: Code duplicated, block: B:142:0x022e  */
    /* JADX WARN: Code duplicated, block: B:146:0x0259  */
    /* JADX WARN: Code duplicated, block: B:149:0x0261  */
    /* JADX WARN: Code duplicated, block: B:151:0x0267  */
    /* JADX WARN: Code duplicated, block: B:154:0x0289  */
    /* JADX WARN: Code duplicated, block: B:155:0x0292  */
    /* JADX WARN: Code duplicated, block: B:158:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109 A[PHI: r3 r6 r10 r11 r14
  0x0109: PHI (r3v27 int) = (r3v21 int), (r3v29 int), (r3v30 int) binds: [B:106:0x013d, B:92:0x0105, B:93:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0109: PHI (r6v21 androidx.compose.ui.text.ZTkvew3) = 
  (r6v9 androidx.compose.ui.text.ZTkvew3)
  (r6v8 androidx.compose.ui.text.ZTkvew3)
  (r6v8 androidx.compose.ui.text.ZTkvew3)
 binds: [B:106:0x013d, B:92:0x0105, B:93:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0109: PHI (r10v14 androidx.compose.ui.JQAVH) = (r10v3 androidx.compose.ui.JQAVH), (r10v2 androidx.compose.ui.JQAVH), (r10v2 androidx.compose.ui.JQAVH) binds: [B:106:0x013d, B:92:0x0105, B:93:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0109: PHI (r11v25 long) = (r11v7 long), (r11v6 long), (r11v6 long) binds: [B:106:0x013d, B:92:0x0105, B:93:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0109: PHI (r14v14 java.lang.String) = (r14v4 java.lang.String), (r14v3 java.lang.String), (r14v3 java.lang.String) binds: [B:106:0x013d, B:92:0x0105, B:93:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x0116  */
    public static final void zDWsfFRp(final String amount, final boolean z10, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.ui.JQAVH jqavh, long j10, String str, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY;
        androidx.compose.ui.JQAVH jqavh2;
        long jZDWsfFRp;
        int i13;
        String str2;
        int i14;
        int i15;
        Function1 function2;
        int i16;
        Object objSgXstV;
        int i17;
        androidx.compose.ui.JQAVH jqavh3;
        final Function1 function3;
        androidx.compose.ui.text.ZTkvew3 zTkvew4;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final FjjWA4N fjjWA4N;
        float f10;
        boolean z11;
        Object objSgXstV3;
        int i18;
        QwG7ExJ qwG7ExJZDWsfFRp;
        float f11;
        boolean z12;
        Object objSgXstV4;
        boolean z13;
        Object objSgXstV5;
        String strValueOf;
        final String str3;
        final long j11;
        final androidx.compose.ui.JQAVH jqavh4;
        final androidx.compose.ui.text.ZTkvew3 zTkvew5;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(amount, "amount");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2144314469);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(amount) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                zTkvew3AXYSYCVY = zTkvew3;
                int i19 = sFMiYaMK94T.mTWLV(zTkvew3AXYSYCVY) ? 256 : 128;
                i12 |= i19;
            } else {
                zTkvew3AXYSYCVY = zTkvew3;
            }
            i12 |= i19;
        } else {
            zTkvew3AXYSYCVY = zTkvew3;
        }
        int i20 = i11 & 8;
        if (i20 == 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    jZDWsfFRp = j10;
                    int i21 = sFMiYaMK94T.bsO5Vo(jZDWsfFRp) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                    i12 |= i21;
                } else {
                    jZDWsfFRp = j10;
                }
                i12 |= i21;
            } else {
                jZDWsfFRp = j10;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                if ((196608 & i10) == 0) {
                    str2 = str;
                    if (sFMiYaMK94T.mTWLV(str2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                    i12 |= 1572864;
                    function2 = function1;
                } else {
                    function2 = function1;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i12 |= i16;
                    }
                }
                if ((i12 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                        }
                        if (i20 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i11 & 16) != 0) {
                            jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                            i12 &= -57345;
                        }
                        if (i13 != 0) {
                            str2 = "";
                        }
                        if (i15 != 0) {
                            sFMiYaMK94T.rJCQt16(-533291233);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                            i17 = i12;
                            jqavh3 = jqavh5;
                            function3 = (Function1) objSgXstV;
                            zTkvew4 = zTkvew3AXYSYCVY;
                        }
                        long j12 = jZDWsfFRp;
                        String str4 = str2;
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(2144314469, i17, -1, "net.one97.paytm.passbook.v2.home.ui.component.AnimatedAmount (AnimatedAmount.kt:33)");
                        }
                        sFMiYaMK94T.rJCQt16(-533290113);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        fjjWA4N = (FjjWA4N) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        if (dUI84(fjjWA4N)) {
                            f10 = Float.parseFloat(amount);
                        } else {
                            f10 = 0.0f;
                        }
                        AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                        sFMiYaMK94T.rJCQt16(-533280569);
                        if ((i17 & 14) == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z11 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        i18 = i17;
                        qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm, 0.0f, null, (Function1) objSgXstV3, sFMiYaMK94T, 0, 12);
                        if (dUI84(fjjWA4N)) {
                            f11 = 1.03f;
                        } else {
                            f11 = 1.0f;
                        }
                        QwG7ExJ qwG7ExJZDWsfFRp2 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, null, null, sFMiYaMK94T, 0, 28);
                        Boolean boolValueOf = Boolean.valueOf(z10);
                        sFMiYaMK94T.rJCQt16(-533267930);
                        if ((i18 & 112) == 32) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (z12 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                            objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV4, sFMiYaMK94T, (i18 >> 3) & 14);
                        Boolean boolValueOf2 = Boolean.valueOf(dUI84(fjjWA4N));
                        sFMiYaMK94T.rJCQt16(-533265431);
                        z13 = (i18 & 3670016) == 1048576;
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (z13 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                            objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf2, (Function2) objSgXstV5, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.NUIvmoc.eszJ2B0a(jqavh3, qLLw0g(qwG7ExJZDWsfFRp2)), str4);
                        if (dUI84(fjjWA4N)) {
                            strValueOf = String.valueOf(zPJpxWz(qwG7ExJZDWsfFRp));
                        } else {
                            strValueOf = amount;
                        }
                        HTDmd.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.dUI84(strValueOf, p506qh.AAnYcst.AMOUNT, sFMiYaMK94T, 48), jqavhEszJ2B0a, j12, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew4, sFMiYaMK94T, (i18 >> 6) & 896, ((i18 << 12) & 3670016) | 3120, 55288);
                        sFMiYaMK94T = sFMiYaMK94T;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str3 = str4;
                        j11 = j12;
                        jqavh4 = jqavh3;
                        zTkvew5 = zTkvew4;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                    }
                    androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                    i17 = i12;
                    jqavh3 = jqavh6;
                    zTkvew4 = zTkvew3AXYSYCVY;
                    function3 = function2;
                    long j13 = jZDWsfFRp;
                    String str5 = str2;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2144314469, i17, -1, "net.one97.paytm.passbook.v2.home.ui.component.AnimatedAmount (AnimatedAmount.kt:33)");
                    }
                    sFMiYaMK94T.rJCQt16(-533290113);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    if (dUI84(fjjWA4N)) {
                        f10 = Float.parseFloat(amount);
                    } else {
                        f10 = 0.0f;
                    }
                    AjKBk ajKBkUYRSwDm2 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                    sFMiYaMK94T.rJCQt16(-533280569);
                    if ((i17 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z11) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    i18 = i17;
                    qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm2, 0.0f, null, (Function1) objSgXstV3, sFMiYaMK94T, 0, 12);
                    if (dUI84(fjjWA4N)) {
                        f11 = 1.03f;
                    } else {
                        f11 = 1.0f;
                    }
                    QwG7ExJ qwG7ExJZDWsfFRp3 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, null, null, sFMiYaMK94T, 0, 28);
                    Boolean boolValueOf3 = Boolean.valueOf(z10);
                    sFMiYaMK94T.rJCQt16(-533267930);
                    if ((i18 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf3, (Function2) objSgXstV4, sFMiYaMK94T, (i18 >> 3) & 14);
                    Boolean boolValueOf4 = Boolean.valueOf(dUI84(fjjWA4N));
                    sFMiYaMK94T.rJCQt16(-533265431);
                    if ((i18 & 3670016) == 1048576) {
                    }
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z13) {
                        objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf4, (Function2) objSgXstV5, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.NUIvmoc.eszJ2B0a(jqavh3, qLLw0g(qwG7ExJZDWsfFRp3)), str5);
                    if (dUI84(fjjWA4N)) {
                        strValueOf = String.valueOf(zPJpxWz(qwG7ExJZDWsfFRp));
                    } else {
                        strValueOf = amount;
                    }
                    HTDmd.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.dUI84(strValueOf, p506qh.AAnYcst.AMOUNT, sFMiYaMK94T, 48), jqavhEszJ2B0a2, j13, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew4, sFMiYaMK94T, (i18 >> 6) & 896, ((i18 << 12) & 3670016) | 3120, 55288);
                    sFMiYaMK94T = sFMiYaMK94T;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str3 = str5;
                    j11 = j13;
                    jqavh4 = jqavh3;
                    zTkvew5 = zTkvew4;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    zTkvew5 = zTkvew3AXYSYCVY;
                    function3 = function2;
                    jqavh4 = jqavh2;
                    j11 = jZDWsfFRp;
                    str3 = str2;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LNd998w.osx7Pl0E(amount, z10, zTkvew5, jqavh4, j11, str3, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            str2 = str;
            i15 = i11 & 64;
            if (i15 != 0) {
                i12 |= 1572864;
                function2 = function1;
            } else {
                function2 = function1;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i12 |= i16;
                }
            }
            if ((i12 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i20 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                        i12 &= -57345;
                    }
                    if (i13 != 0) {
                        str2 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-533291233);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh7;
                        function3 = (Function1) objSgXstV;
                        zTkvew4 = zTkvew3AXYSYCVY;
                    } else {
                        androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh8;
                        zTkvew4 = zTkvew3AXYSYCVY;
                        function3 = function2;
                    }
                } else {
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i20 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                        i12 &= -57345;
                    }
                    if (i13 != 0) {
                        str2 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-533291233);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh9 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh9;
                        function3 = (Function1) objSgXstV;
                        zTkvew4 = zTkvew3AXYSYCVY;
                    } else {
                        androidx.compose.ui.JQAVH jqavh10 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh10;
                        zTkvew4 = zTkvew3AXYSYCVY;
                        function3 = function2;
                    }
                }
                long j14 = jZDWsfFRp;
                String str6 = str2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2144314469, i17, -1, "net.one97.paytm.passbook.v2.home.ui.component.AnimatedAmount (AnimatedAmount.kt:33)");
                }
                sFMiYaMK94T.rJCQt16(-533290113);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                if (dUI84(fjjWA4N)) {
                    f10 = Float.parseFloat(amount);
                } else {
                    f10 = 0.0f;
                }
                AjKBk ajKBkUYRSwDm3 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                sFMiYaMK94T.rJCQt16(-533280569);
                if ((i17 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                i18 = i17;
                qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm3, 0.0f, null, (Function1) objSgXstV3, sFMiYaMK94T, 0, 12);
                if (dUI84(fjjWA4N)) {
                    f11 = 1.03f;
                } else {
                    f11 = 1.0f;
                }
                QwG7ExJ qwG7ExJZDWsfFRp4 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, null, null, sFMiYaMK94T, 0, 28);
                Boolean boolValueOf5 = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(-533267930);
                if ((i18 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf5, (Function2) objSgXstV4, sFMiYaMK94T, (i18 >> 3) & 14);
                Boolean boolValueOf6 = Boolean.valueOf(dUI84(fjjWA4N));
                sFMiYaMK94T.rJCQt16(-533265431);
                if ((i18 & 3670016) == 1048576) {
                }
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf6, (Function2) objSgXstV5, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.NUIvmoc.eszJ2B0a(jqavh3, qLLw0g(qwG7ExJZDWsfFRp4)), str6);
                if (dUI84(fjjWA4N)) {
                    strValueOf = String.valueOf(zPJpxWz(qwG7ExJZDWsfFRp));
                } else {
                    strValueOf = amount;
                }
                HTDmd.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.dUI84(strValueOf, p506qh.AAnYcst.AMOUNT, sFMiYaMK94T, 48), jqavhEszJ2B0a3, j14, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew4, sFMiYaMK94T, (i18 >> 6) & 896, ((i18 << 12) & 3670016) | 3120, 55288);
                sFMiYaMK94T = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str6;
                j11 = j14;
                jqavh4 = jqavh3;
                zTkvew5 = zTkvew4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i20 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                        i12 &= -57345;
                    }
                    if (i13 != 0) {
                        str2 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-533291233);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh11 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh11;
                        function3 = (Function1) objSgXstV;
                        zTkvew4 = zTkvew3AXYSYCVY;
                    } else {
                        androidx.compose.ui.JQAVH jqavh12 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh12;
                        zTkvew4 = zTkvew3AXYSYCVY;
                        function3 = function2;
                    }
                } else {
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i20 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                        i12 &= -57345;
                    }
                    if (i13 != 0) {
                        str2 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-533291233);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh13 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh13;
                        function3 = (Function1) objSgXstV;
                        zTkvew4 = zTkvew3AXYSYCVY;
                    } else {
                        androidx.compose.ui.JQAVH jqavh14 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh14;
                        zTkvew4 = zTkvew3AXYSYCVY;
                        function3 = function2;
                    }
                }
                long j15 = jZDWsfFRp;
                String str7 = str2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2144314469, i17, -1, "net.one97.paytm.passbook.v2.home.ui.component.AnimatedAmount (AnimatedAmount.kt:33)");
                }
                sFMiYaMK94T.rJCQt16(-533290113);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                if (dUI84(fjjWA4N)) {
                    f10 = Float.parseFloat(amount);
                } else {
                    f10 = 0.0f;
                }
                AjKBk ajKBkUYRSwDm4 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                sFMiYaMK94T.rJCQt16(-533280569);
                if ((i17 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                i18 = i17;
                qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm4, 0.0f, null, (Function1) objSgXstV3, sFMiYaMK94T, 0, 12);
                if (dUI84(fjjWA4N)) {
                    f11 = 1.03f;
                } else {
                    f11 = 1.0f;
                }
                QwG7ExJ qwG7ExJZDWsfFRp5 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, null, null, sFMiYaMK94T, 0, 28);
                Boolean boolValueOf7 = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(-533267930);
                if ((i18 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf7, (Function2) objSgXstV4, sFMiYaMK94T, (i18 >> 3) & 14);
                Boolean boolValueOf8 = Boolean.valueOf(dUI84(fjjWA4N));
                sFMiYaMK94T.rJCQt16(-533265431);
                if ((i18 & 3670016) == 1048576) {
                }
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf8, (Function2) objSgXstV5, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.NUIvmoc.eszJ2B0a(jqavh3, qLLw0g(qwG7ExJZDWsfFRp5)), str7);
                if (dUI84(fjjWA4N)) {
                    strValueOf = String.valueOf(zPJpxWz(qwG7ExJZDWsfFRp));
                } else {
                    strValueOf = amount;
                }
                HTDmd.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.dUI84(strValueOf, p506qh.AAnYcst.AMOUNT, sFMiYaMK94T, 48), jqavhEszJ2B0a4, j15, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew4, sFMiYaMK94T, (i18 >> 6) & 896, ((i18 << 12) & 3670016) | 3120, 55288);
                sFMiYaMK94T = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str7;
                j11 = j15;
                jqavh4 = jqavh3;
                zTkvew5 = zTkvew4;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LNd998w.osx7Pl0E(amount, z10, zTkvew5, jqavh4, j11, str3, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                jZDWsfFRp = j10;
                if (sFMiYaMK94T.bsO5Vo(jZDWsfFRp)) {
                }
                i12 |= i21;
            } else {
                jZDWsfFRp = j10;
            }
            i12 |= i21;
        } else {
            jZDWsfFRp = j10;
        }
        i13 = i11 & 32;
        if (i13 != 0) {
            if ((196608 & i10) == 0) {
                str2 = str;
                if (sFMiYaMK94T.mTWLV(str2)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i12 |= i14;
            }
            i15 = i11 & 64;
            if (i15 != 0) {
                i12 |= 1572864;
                function2 = function1;
            } else {
                function2 = function1;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i12 |= i16;
                }
            }
            if ((i12 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i20 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                        i12 &= -57345;
                    }
                    if (i13 != 0) {
                        str2 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-533291233);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh15 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh15;
                        function3 = (Function1) objSgXstV;
                        zTkvew4 = zTkvew3AXYSYCVY;
                    } else {
                        androidx.compose.ui.JQAVH jqavh16 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh16;
                        zTkvew4 = zTkvew3AXYSYCVY;
                        function3 = function2;
                    }
                } else {
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i20 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                        i12 &= -57345;
                    }
                    if (i13 != 0) {
                        str2 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-533291233);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh17 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh17;
                        function3 = (Function1) objSgXstV;
                        zTkvew4 = zTkvew3AXYSYCVY;
                    } else {
                        androidx.compose.ui.JQAVH jqavh18 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh18;
                        zTkvew4 = zTkvew3AXYSYCVY;
                        function3 = function2;
                    }
                }
                long j16 = jZDWsfFRp;
                String str8 = str2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2144314469, i17, -1, "net.one97.paytm.passbook.v2.home.ui.component.AnimatedAmount (AnimatedAmount.kt:33)");
                }
                sFMiYaMK94T.rJCQt16(-533290113);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                if (dUI84(fjjWA4N)) {
                    f10 = Float.parseFloat(amount);
                } else {
                    f10 = 0.0f;
                }
                AjKBk ajKBkUYRSwDm5 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                sFMiYaMK94T.rJCQt16(-533280569);
                if ((i17 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                i18 = i17;
                qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm5, 0.0f, null, (Function1) objSgXstV3, sFMiYaMK94T, 0, 12);
                if (dUI84(fjjWA4N)) {
                    f11 = 1.03f;
                } else {
                    f11 = 1.0f;
                }
                QwG7ExJ qwG7ExJZDWsfFRp6 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, null, null, sFMiYaMK94T, 0, 28);
                Boolean boolValueOf9 = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(-533267930);
                if ((i18 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf9, (Function2) objSgXstV4, sFMiYaMK94T, (i18 >> 3) & 14);
                Boolean boolValueOf10 = Boolean.valueOf(dUI84(fjjWA4N));
                sFMiYaMK94T.rJCQt16(-533265431);
                if ((i18 & 3670016) == 1048576) {
                }
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf10, (Function2) objSgXstV5, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.NUIvmoc.eszJ2B0a(jqavh3, qLLw0g(qwG7ExJZDWsfFRp6)), str8);
                if (dUI84(fjjWA4N)) {
                    strValueOf = String.valueOf(zPJpxWz(qwG7ExJZDWsfFRp));
                } else {
                    strValueOf = amount;
                }
                HTDmd.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.dUI84(strValueOf, p506qh.AAnYcst.AMOUNT, sFMiYaMK94T, 48), jqavhEszJ2B0a5, j16, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew4, sFMiYaMK94T, (i18 >> 6) & 896, ((i18 << 12) & 3670016) | 3120, 55288);
                sFMiYaMK94T = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str8;
                j11 = j16;
                jqavh4 = jqavh3;
                zTkvew5 = zTkvew4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i20 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                        i12 &= -57345;
                    }
                    if (i13 != 0) {
                        str2 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-533291233);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh19 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh19;
                        function3 = (Function1) objSgXstV;
                        zTkvew4 = zTkvew3AXYSYCVY;
                    } else {
                        androidx.compose.ui.JQAVH jqavh110 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh110;
                        zTkvew4 = zTkvew3AXYSYCVY;
                        function3 = function2;
                    }
                } else {
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    }
                    if (i20 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i11 & 16) != 0) {
                        jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                        i12 &= -57345;
                    }
                    if (i13 != 0) {
                        str2 = "";
                    }
                    if (i15 != 0) {
                        sFMiYaMK94T.rJCQt16(-533291233);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh111 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh111;
                        function3 = (Function1) objSgXstV;
                        zTkvew4 = zTkvew3AXYSYCVY;
                    } else {
                        androidx.compose.ui.JQAVH jqavh112 = jqavh2;
                        i17 = i12;
                        jqavh3 = jqavh112;
                        zTkvew4 = zTkvew3AXYSYCVY;
                        function3 = function2;
                    }
                }
                long j17 = jZDWsfFRp;
                String str9 = str2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2144314469, i17, -1, "net.one97.paytm.passbook.v2.home.ui.component.AnimatedAmount (AnimatedAmount.kt:33)");
                }
                sFMiYaMK94T.rJCQt16(-533290113);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                if (dUI84(fjjWA4N)) {
                    f10 = Float.parseFloat(amount);
                } else {
                    f10 = 0.0f;
                }
                AjKBk ajKBkUYRSwDm6 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
                sFMiYaMK94T.rJCQt16(-533280569);
                if ((i17 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                i18 = i17;
                qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm6, 0.0f, null, (Function1) objSgXstV3, sFMiYaMK94T, 0, 12);
                if (dUI84(fjjWA4N)) {
                    f11 = 1.03f;
                } else {
                    f11 = 1.0f;
                }
                QwG7ExJ qwG7ExJZDWsfFRp7 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, null, null, sFMiYaMK94T, 0, 28);
                Boolean boolValueOf11 = Boolean.valueOf(z10);
                sFMiYaMK94T.rJCQt16(-533267930);
                if ((i18 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf11, (Function2) objSgXstV4, sFMiYaMK94T, (i18 >> 3) & 14);
                Boolean boolValueOf12 = Boolean.valueOf(dUI84(fjjWA4N));
                sFMiYaMK94T.rJCQt16(-533265431);
                if ((i18 & 3670016) == 1048576) {
                }
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z13) {
                    objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf12, (Function2) objSgXstV5, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.NUIvmoc.eszJ2B0a(jqavh3, qLLw0g(qwG7ExJZDWsfFRp7)), str9);
                if (dUI84(fjjWA4N)) {
                    strValueOf = String.valueOf(zPJpxWz(qwG7ExJZDWsfFRp));
                } else {
                    strValueOf = amount;
                }
                HTDmd.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.dUI84(strValueOf, p506qh.AAnYcst.AMOUNT, sFMiYaMK94T, 48), jqavhEszJ2B0a6, j17, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew4, sFMiYaMK94T, (i18 >> 6) & 896, ((i18 << 12) & 3670016) | 3120, 55288);
                sFMiYaMK94T = sFMiYaMK94T;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str3 = str9;
                j11 = j17;
                jqavh4 = jqavh3;
                zTkvew5 = zTkvew4;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LNd998w.osx7Pl0E(amount, z10, zTkvew5, jqavh4, j11, str3, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 196608;
        str2 = str;
        i15 = i11 & 64;
        if (i15 != 0) {
            i12 |= 1572864;
            function2 = function1;
        } else {
            function2 = function1;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i12 |= i16;
            }
        }
        if ((i12 & 599187) == 599186) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                }
                if (i20 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 16) != 0) {
                    jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                    i12 &= -57345;
                }
                if (i13 != 0) {
                    str2 = "";
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(-533291233);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh113 = jqavh2;
                    i17 = i12;
                    jqavh3 = jqavh113;
                    function3 = (Function1) objSgXstV;
                    zTkvew4 = zTkvew3AXYSYCVY;
                } else {
                    androidx.compose.ui.JQAVH jqavh114 = jqavh2;
                    i17 = i12;
                    jqavh3 = jqavh114;
                    zTkvew4 = zTkvew3AXYSYCVY;
                    function3 = function2;
                }
            } else {
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                }
                if (i20 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 16) != 0) {
                    jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                    i12 &= -57345;
                }
                if (i13 != 0) {
                    str2 = "";
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(-533291233);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh115 = jqavh2;
                    i17 = i12;
                    jqavh3 = jqavh115;
                    function3 = (Function1) objSgXstV;
                    zTkvew4 = zTkvew3AXYSYCVY;
                } else {
                    androidx.compose.ui.JQAVH jqavh116 = jqavh2;
                    i17 = i12;
                    jqavh3 = jqavh116;
                    zTkvew4 = zTkvew3AXYSYCVY;
                    function3 = function2;
                }
            }
            long j18 = jZDWsfFRp;
            String str10 = str2;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2144314469, i17, -1, "net.one97.paytm.passbook.v2.home.ui.component.AnimatedAmount (AnimatedAmount.kt:33)");
            }
            sFMiYaMK94T.rJCQt16(-533290113);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            if (dUI84(fjjWA4N)) {
                f10 = Float.parseFloat(amount);
            } else {
                f10 = 0.0f;
            }
            AjKBk ajKBkUYRSwDm7 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
            sFMiYaMK94T.rJCQt16(-533280569);
            if ((i17 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            i18 = i17;
            qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm7, 0.0f, null, (Function1) objSgXstV3, sFMiYaMK94T, 0, 12);
            if (dUI84(fjjWA4N)) {
                f11 = 1.03f;
            } else {
                f11 = 1.0f;
            }
            QwG7ExJ qwG7ExJZDWsfFRp8 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, null, null, sFMiYaMK94T, 0, 28);
            Boolean boolValueOf13 = Boolean.valueOf(z10);
            sFMiYaMK94T.rJCQt16(-533267930);
            if ((i18 & 112) == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf13, (Function2) objSgXstV4, sFMiYaMK94T, (i18 >> 3) & 14);
            Boolean boolValueOf14 = Boolean.valueOf(dUI84(fjjWA4N));
            sFMiYaMK94T.rJCQt16(-533265431);
            if ((i18 & 3670016) == 1048576) {
            }
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z13) {
                objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf14, (Function2) objSgXstV5, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.NUIvmoc.eszJ2B0a(jqavh3, qLLw0g(qwG7ExJZDWsfFRp8)), str10);
            if (dUI84(fjjWA4N)) {
                strValueOf = String.valueOf(zPJpxWz(qwG7ExJZDWsfFRp));
            } else {
                strValueOf = amount;
            }
            HTDmd.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.dUI84(strValueOf, p506qh.AAnYcst.AMOUNT, sFMiYaMK94T, 48), jqavhEszJ2B0a7, j18, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew4, sFMiYaMK94T, (i18 >> 6) & 896, ((i18 << 12) & 3670016) | 3120, 55288);
            sFMiYaMK94T = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str3 = str10;
            j11 = j18;
            jqavh4 = jqavh3;
            zTkvew5 = zTkvew4;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                }
                if (i20 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 16) != 0) {
                    jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                    i12 &= -57345;
                }
                if (i13 != 0) {
                    str2 = "";
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(-533291233);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh117 = jqavh2;
                    i17 = i12;
                    jqavh3 = jqavh117;
                    function3 = (Function1) objSgXstV;
                    zTkvew4 = zTkvew3AXYSYCVY;
                } else {
                    androidx.compose.ui.JQAVH jqavh118 = jqavh2;
                    i17 = i12;
                    jqavh3 = jqavh118;
                    zTkvew4 = zTkvew3AXYSYCVY;
                    function3 = function2;
                }
            } else {
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                }
                if (i20 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 16) != 0) {
                    jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYaMK94T, 0);
                    i12 &= -57345;
                }
                if (i13 != 0) {
                    str2 = "";
                }
                if (i15 != 0) {
                    sFMiYaMK94T.rJCQt16(-533291233);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.MY3jR
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LNd998w.ivfTYNl(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh119 = jqavh2;
                    i17 = i12;
                    jqavh3 = jqavh119;
                    function3 = (Function1) objSgXstV;
                    zTkvew4 = zTkvew3AXYSYCVY;
                } else {
                    androidx.compose.ui.JQAVH jqavh1110 = jqavh2;
                    i17 = i12;
                    jqavh3 = jqavh1110;
                    zTkvew4 = zTkvew3AXYSYCVY;
                    function3 = function2;
                }
            }
            long j19 = jZDWsfFRp;
            String str11 = str2;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2144314469, i17, -1, "net.one97.paytm.passbook.v2.home.ui.component.AnimatedAmount (AnimatedAmount.kt:33)");
            }
            sFMiYaMK94T.rJCQt16(-533290113);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            if (dUI84(fjjWA4N)) {
                f10 = Float.parseFloat(amount);
            } else {
                f10 = 0.0f;
            }
            AjKBk ajKBkUYRSwDm8 = androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null);
            sFMiYaMK94T.rJCQt16(-533280569);
            if ((i17 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LNd998w.rjljd6i(amount, fjjWA4N, ((Float) obj).floatValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            i18 = i17;
            qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm8, 0.0f, null, (Function1) objSgXstV3, sFMiYaMK94T, 0, 12);
            if (dUI84(fjjWA4N)) {
                f11 = 1.03f;
            } else {
                f11 = 1.0f;
            }
            QwG7ExJ qwG7ExJZDWsfFRp9 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, null, null, sFMiYaMK94T, 0, 28);
            Boolean boolValueOf15 = Boolean.valueOf(z10);
            sFMiYaMK94T.rJCQt16(-533267930);
            if ((i18 & 112) == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new MY3jR(z10, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf15, (Function2) objSgXstV4, sFMiYaMK94T, (i18 >> 3) & 14);
            Boolean boolValueOf16 = Boolean.valueOf(dUI84(fjjWA4N));
            sFMiYaMK94T.rJCQt16(-533265431);
            if ((i18 & 3670016) == 1048576) {
            }
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z13) {
                objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new AAnYcst(function3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf16, (Function2) objSgXstV5, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a8 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.NUIvmoc.eszJ2B0a(jqavh3, qLLw0g(qwG7ExJZDWsfFRp9)), str11);
            if (dUI84(fjjWA4N)) {
                strValueOf = String.valueOf(zPJpxWz(qwG7ExJZDWsfFRp));
            } else {
                strValueOf = amount;
            }
            HTDmd.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.dUI84(strValueOf, p506qh.AAnYcst.AMOUNT, sFMiYaMK94T, 48), jqavhEszJ2B0a8, j19, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew4, sFMiYaMK94T, (i18 >> 6) & 896, ((i18 << 12) & 3670016) | 3120, 55288);
            sFMiYaMK94T = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str3 = str11;
            j11 = j19;
            jqavh4 = jqavh3;
            zTkvew5 = zTkvew4;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LNd998w.osx7Pl0E(amount, z10, zTkvew5, jqavh4, j11, str3, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float zPJpxWz(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }
}
