package com.paytm.android.receivemoney.flippable;

import androidx.compose.foundation.layout.Bv3FS;
import androidx.compose.foundation.layout.HicDZW;
import androidx.compose.runtime.BcXKTU;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.IvVqPzQ;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.GU39Hcg;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.graphics.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import com.paytm.network.utils.RedirectTrail;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $autoFlip;
        final /* synthetic */ long $autoFlipDuration;
        final /* synthetic */ com.paytm.android.receivemoney.flippable.AAnYcst $flipController;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst, long j10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$autoFlip = z10;
            this.$flipController = aAnYcst;
            this.$autoFlipDuration = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$autoFlip, this.$flipController, this.$autoFlipDuration, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$autoFlip && this.$flipController.eLbhX59K() != com.paytm.android.receivemoney.flippable.AAnYcst.MY3jR.FRONT) {
                    long j10 = this.$autoFlipDuration;
                    this.label = 1;
                    if (VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$flipController.eszJ2B0a();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ com.paytm.android.receivemoney.flippable.AAnYcst $flipController;
        final /* synthetic */ BcXKTU $rotationValue$delegate;
        int label;

        /* JADX INFO: renamed from: com.paytm.android.receivemoney.flippable.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1160MY3jR implements JQAVH {
            public final /* synthetic */ BcXKTU njNibPNp;

            public C1160MY3jR(BcXKTU bcXKTU) {
                this.njNibPNp = bcXKTU;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Number) obj).floatValue(), continuation);
            }

            public final Object eszJ2B0a(float f10, Continuation continuation) {
                W7Cnq5.oZ7qYn(this.njNibPNp, f10);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst, BcXKTU bcXKTU, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$flipController = aAnYcst;
            this.$rotationValue$delegate = bcXKTU;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$flipController, this.$rotationValue$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Qq2TyU2J qq2TyU2JAXYSYCVY = this.$flipController.aXYSYCVY();
                C1160MY3jR c1160MY3jR = new C1160MY3jR(this.$rotationValue$delegate);
                this.label = 1;
                if (qq2TyU2JAXYSYCVY.collect(c1160MY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.paytm.android.receivemoney.flippable.MY3jR.values().length];
            try {
                iArr[com.paytm.android.receivemoney.flippable.MY3jR.HORIZONTAL_CLOCKWISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.paytm.android.receivemoney.flippable.MY3jR.HORIZONTAL_ANTI_CLOCKWISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.paytm.android.receivemoney.flippable.MY3jR.VERTICAL_CLOCKWISE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.paytm.android.receivemoney.flippable.MY3jR.VERTICAL_ANTI_CLOCKWISE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final float dUI84(BcXKTU bcXKTU) {
        return bcXKTU.eszJ2B0a();
    }

    public static final Unit ivfTYNl(com.paytm.android.receivemoney.flippable.MY3jR mY3jR, JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        int i10 = RFQ3AA8.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1 || i10 == 2) {
            graphicsLayer.oZ7qYn(180.0f);
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            graphicsLayer.dUI84(180.0f);
        }
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(BcXKTU bcXKTU, float f10) {
        bcXKTU.mTWLV(f10);
    }

    public static final Unit osx7Pl0E(androidx.compose.ui.JQAVH jqavh, com.paytm.android.receivemoney.flippable.MY3jR mY3jR, boolean z10, long j10, com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst, Function2 function2, Function2 function3, int i10, int i11, SFMiYa sFMiYa, int i12) {
        zDWsfFRp(jqavh, mY3jR, z10, j10, aAnYcst, function2, function3, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final float rjljd6i(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0147  */
    /* JADX WARN: Code duplicated, block: B:102:0x014a  */
    /* JADX WARN: Code duplicated, block: B:105:0x014f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0157  */
    /* JADX WARN: Code duplicated, block: B:109:0x0164  */
    /* JADX WARN: Code duplicated, block: B:112:0x017c  */
    /* JADX WARN: Code duplicated, block: B:115:0x019d  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:135:0x0248  */
    /* JADX WARN: Code duplicated, block: B:139:0x0253  */
    /* JADX WARN: Code duplicated, block: B:142:0x026c  */
    /* JADX WARN: Code duplicated, block: B:143:0x026f  */
    /* JADX WARN: Code duplicated, block: B:146:0x027e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0284  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:154:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:160:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:163:0x030c  */
    /* JADX WARN: Code duplicated, block: B:188:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:191:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:195:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x00de  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x0114  */
    /* JADX WARN: Code duplicated, block: B:92:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0135  */
    /* JADX WARN: Code duplicated, block: B:94:0x0138  */
    /* JADX WARN: Code duplicated, block: B:96:0x013b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0140  */
    /* JADX WARN: Code duplicated, block: B:99:0x0143  */
    public static final void zDWsfFRp(androidx.compose.ui.JQAVH jqavh, com.paytm.android.receivemoney.flippable.MY3jR mY3jR, boolean z10, long j10, com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst, final Function2 frontSide, final Function2 backSide, SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        com.paytm.android.receivemoney.flippable.MY3jR mY3jR2;
        int i13;
        int i14;
        int i15;
        int i16;
        long j11;
        int i17;
        com.paytm.android.receivemoney.flippable.AAnYcst aAnYcstEszJ2B0a;
        int i18;
        int i19;
        int i20;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z11;
        long j12;
        com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst2;
        final com.paytm.android.receivemoney.flippable.MY3jR mY3jR3;
        int i21;
        Object objSgXstV;
        SFMiYa.MY3jR mY3jR4;
        BcXKTU bcXKTU;
        boolean zANB31q;
        Object objSgXstV2;
        boolean z12;
        boolean z13;
        boolean z14;
        Object objSgXstV3;
        boolean z15;
        com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst3;
        long j13;
        int i22;
        final float fRjljd6i;
        int i23;
        boolean z16;
        boolean zOyaOvpOs;
        Object objSgXstV4;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        final boolean z17;
        final long j14;
        final com.paytm.android.receivemoney.flippable.MY3jR mY3jR5;
        final androidx.compose.ui.JQAVH jqavh4;
        final com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(frontSide, "frontSide");
        Intrinsics.checkNotNullParameter(backSide, "backSide");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1275416352);
        int i24 = i11 & 1;
        if (i24 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        int i25 = i11 & 2;
        if (i25 == 0) {
            if ((i10 & 48) == 0) {
                mY3jR2 = mY3jR;
                i12 |= sFMiYaMK94T.mTWLV(mY3jR2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                i12 |= 384;
            } else if ((i10 & 384) != 0) {
                if (sFMiYaMK94T.rtsRj(z10)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                i12 |= 3072;
                j11 = j10;
                i16 = 32;
            } else {
                i16 = 32;
                j11 = j10;
                if ((i10 & 3072) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j11)) {
                        i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i17;
                }
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    aAnYcstEszJ2B0a = aAnYcst;
                    int i26 = sFMiYaMK94T.aNB31q(aAnYcstEszJ2B0a) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                    i12 |= i26;
                } else {
                    aAnYcstEszJ2B0a = aAnYcst;
                }
                i12 |= i26;
            } else {
                aAnYcstEszJ2B0a = aAnYcst;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(frontSide)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i12 |= i18;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(backSide)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i12 |= i19;
            }
            if ((i12 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.fIz14cTt();
                i20 = i12;
                if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if (i24 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i25 != 0) {
                        mY3jR2 = com.paytm.android.receivemoney.flippable.MY3jR.HORIZONTAL_ANTI_CLOCKWISE;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i15 != 0) {
                        j12 = 2000;
                    } else {
                        j12 = j11;
                    }
                    if ((i11 & 16) != 0) {
                        aAnYcstEszJ2B0a = com.paytm.android.receivemoney.flippable.RFQ3AA8.eszJ2B0a(sFMiYaMK94T, 0);
                        i21 = i20 & (-57345);
                    } else {
                        aAnYcst2 = aAnYcstEszJ2B0a;
                        mY3jR3 = mY3jR2;
                        i21 = i20;
                    }
                    sFMiYaMK94T.egsKh();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1275416352, i21, -1, "com.paytm.android.receivemoney.flippable.Flippable (Flippable.kt:74)");
                    }
                    sFMiYaMK94T.rJCQt16(460369144);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR4 = SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR4.eszJ2B0a()) {
                        objSgXstV = IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    aAnYcst2.ivfTYNl(mY3jR3);
                    sFMiYaMK94T.rJCQt16(460374194);
                    zANB31q = sFMiYaMK94T.aNB31q(aAnYcst2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zANB31q || objSgXstV2 == mY3jR4.eszJ2B0a()) {
                        objSgXstV2 = new MY3jR(aAnYcst2, bcXKTU, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(aAnYcst2, (Function2) objSgXstV2, sFMiYaMK94T, (i21 >> 12) & 14);
                    com.paytm.android.receivemoney.flippable.AAnYcst.MY3jR mY3jRELbhX59K = aAnYcst2.eLbhX59K();
                    sFMiYaMK94T.rJCQt16(460378950);
                    if ((i21 & 896) == 256) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zANB31q2 = z12 | sFMiYaMK94T.aNB31q(aAnYcst2);
                    if ((i21 & 7168) == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = z13 | zANB31q2;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (!z14 || objSgXstV3 == mY3jR4.eszJ2B0a()) {
                        boolean z18 = z11;
                        long j15 = j12;
                        com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst5 = aAnYcst2;
                        objSgXstV3 = new AAnYcst(z18, aAnYcst5, j15, null);
                        z15 = z18;
                        aAnYcst3 = aAnYcst5;
                        j13 = j15;
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        long j16 = j12;
                        z15 = z11;
                        aAnYcst3 = aAnYcst2;
                        j13 = j16;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(mY3jRELbhX59K, (Function2) objSgXstV3, sFMiYaMK94T, 0);
                    i22 = i21;
                    float f10 = 360;
                    fRjljd6i = ((rjljd6i(androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(dUI84(bcXKTU), androidx.compose.animation.core.JQAVH.uYRSwDm(800, 0, null, 6, null), 0.0f, "FlipAnimation", null, sFMiYaMK94T, 3120, 20)) % f10) + f10) % f10;
                    if (fRjljd6i > 90.0f || fRjljd6i >= 270.0f) {
                        aAnYcst3.osx7Pl0E(com.paytm.android.receivemoney.flippable.AAnYcst.EnumC1159AAnYcst.TRANSITIONING_TO_FRONT);
                    } else {
                        aAnYcst3.osx7Pl0E(com.paytm.android.receivemoney.flippable.AAnYcst.EnumC1159AAnYcst.TRANSITIONING_TO_BACK);
                    }
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = mY3jR6.ivfTYNl();
                    sFMiYaMK94T.rJCQt16(460408923);
                    i23 = i22 & 112;
                    if (i23 == i16) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zOyaOvpOs = z16 | sFMiYaMK94T.oyaOvpOs(fRjljd6i);
                    com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst6 = aAnYcst3;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zOyaOvpOs || objSgXstV4 == mY3jR4.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.receivemoney.flippable.LNd998w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return W7Cnq5.zPJpxWz(mY3jR3, fRjljd6i, (JmDWKvbs) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = WEiZIW.eszJ2B0a(jqavh3, (Function1) objSgXstV4);
                    UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(rfq3aa8IvfTYNl, false);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    boolean z19 = z15;
                    function0EszJ2B0a = mY3jR7.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    long j17 = j13;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR7.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR7.dUI84());
                    function2AXYSYCVY = mY3jR7.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR7.osx7Pl0E());
                    Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                    if (fRjljd6i > 90.0f || fRjljd6i >= 270.0f) {
                        sFMiYaMK94T.rJCQt16(2078688306);
                        frontSide.invoke(sFMiYaMK94T, Integer.valueOf((i22 >> 15) & 14));
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(2078768782);
                        androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1456961263);
                        boolean z20 = i23 == 32;
                        Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (z20 || objSgXstV5 == mY3jR4.eszJ2B0a()) {
                            objSgXstV5 = new Function1() { // from class: com.paytm.android.receivemoney.flippable.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return W7Cnq5.ivfTYNl(mY3jR3, (JmDWKvbs) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = WEiZIW.eszJ2B0a(mY3jR8, (Function1) objSgXstV5);
                        UvR31Td uvR31TdOZ7qYn2 = HicDZW.oZ7qYn(mY3jR6.yxejkub(), false);
                        int iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                        Function0 function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR7.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR7.dUI84());
                        Function2 function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR7.osx7Pl0E());
                        backSide.invoke(sFMiYaMK94T, Integer.valueOf((i22 >> 18) & 14));
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    z17 = z19;
                    j14 = j17;
                    mY3jR5 = mY3jR3;
                    jqavh4 = jqavh3;
                    aAnYcst4 = aAnYcst6;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i11 & 16) != 0) {
                        i21 = i20 & (-57345);
                        j12 = j11;
                        jqavh3 = jqavh2;
                        z11 = z10;
                    } else {
                        z11 = z10;
                        j12 = j11;
                        jqavh3 = jqavh2;
                        i21 = i20;
                    }
                }
                aAnYcst2 = aAnYcstEszJ2B0a;
                mY3jR3 = mY3jR2;
                sFMiYaMK94T.egsKh();
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1275416352, i21, -1, "com.paytm.android.receivemoney.flippable.Flippable (Flippable.kt:74)");
                }
                sFMiYaMK94T.rJCQt16(460369144);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR4 = SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR4.eszJ2B0a()) {
                    objSgXstV = IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                aAnYcst2.ivfTYNl(mY3jR3);
                sFMiYaMK94T.rJCQt16(460374194);
                zANB31q = sFMiYaMK94T.aNB31q(aAnYcst2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV2 = new MY3jR(aAnYcst2, bcXKTU, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(aAnYcst2, bcXKTU, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(aAnYcst2, (Function2) objSgXstV2, sFMiYaMK94T, (i21 >> 12) & 14);
                com.paytm.android.receivemoney.flippable.AAnYcst.MY3jR mY3jRELbhX59K2 = aAnYcst2.eLbhX59K();
                sFMiYaMK94T.rJCQt16(460378950);
                if ((i21 & 896) == 256) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zANB31q3 = z12 | sFMiYaMK94T.aNB31q(aAnYcst2);
                if ((i21 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = z13 | zANB31q3;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    boolean z110 = z11;
                    long j18 = j12;
                    com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst7 = aAnYcst2;
                    objSgXstV3 = new AAnYcst(z110, aAnYcst7, j18, null);
                    z15 = z110;
                    aAnYcst3 = aAnYcst7;
                    j13 = j18;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    boolean z111 = z11;
                    long j19 = j12;
                    com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst8 = aAnYcst2;
                    objSgXstV3 = new AAnYcst(z111, aAnYcst8, j19, null);
                    z15 = z111;
                    aAnYcst3 = aAnYcst8;
                    j13 = j19;
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(mY3jRELbhX59K2, (Function2) objSgXstV3, sFMiYaMK94T, 0);
                i22 = i21;
                float f11 = 360;
                fRjljd6i = ((rjljd6i(androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(dUI84(bcXKTU), androidx.compose.animation.core.JQAVH.uYRSwDm(800, 0, null, 6, null), 0.0f, "FlipAnimation", null, sFMiYaMK94T, 3120, 20)) % f11) + f11) % f11;
                if (fRjljd6i > 90.0f) {
                    aAnYcst3.osx7Pl0E(com.paytm.android.receivemoney.flippable.AAnYcst.EnumC1159AAnYcst.TRANSITIONING_TO_FRONT);
                } else {
                    aAnYcst3.osx7Pl0E(com.paytm.android.receivemoney.flippable.AAnYcst.EnumC1159AAnYcst.TRANSITIONING_TO_FRONT);
                }
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl2 = mY3jR9.ivfTYNl();
                sFMiYaMK94T.rJCQt16(460408923);
                i23 = i22 & 112;
                if (i23 == i16) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zOyaOvpOs = z16 | sFMiYaMK94T.oyaOvpOs(fRjljd6i);
                com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst9 = aAnYcst3;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zOyaOvpOs) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.receivemoney.flippable.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return W7Cnq5.zPJpxWz(mY3jR3, fRjljd6i, (JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.receivemoney.flippable.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return W7Cnq5.zPJpxWz(mY3jR3, fRjljd6i, (JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = WEiZIW.eszJ2B0a(jqavh3, (Function1) objSgXstV4);
                UvR31Td uvR31TdOZ7qYn3 = HicDZW.oZ7qYn(rfq3aa8IvfTYNl2, false);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                boolean z112 = z15;
                function0EszJ2B0a = mY3jR10.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                long j110 = j13;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR10.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR10.dUI84());
                function2AXYSYCVY = mY3jR10.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR10.osx7Pl0E());
                Bv3FS bv3FS2 = Bv3FS.eszJ2B0a;
                if (fRjljd6i > 90.0f) {
                    sFMiYaMK94T.rJCQt16(2078688306);
                    frontSide.invoke(sFMiYaMK94T, Integer.valueOf((i22 >> 15) & 14));
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(2078688306);
                    frontSide.invoke(sFMiYaMK94T, Integer.valueOf((i22 >> 15) & 14));
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                z17 = z112;
                j14 = j110;
                mY3jR5 = mY3jR3;
                jqavh4 = jqavh3;
                aAnYcst4 = aAnYcst9;
            } else {
                sFMiYaMK94T.qLLw0g();
                aAnYcst4 = aAnYcstEszJ2B0a;
                j14 = j11;
                jqavh4 = jqavh2;
                mY3jR5 = mY3jR2;
                z17 = z10;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.flippable.XbU7b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return W7Cnq5.osx7Pl0E(jqavh4, mY3jR5, z17, j14, aAnYcst4, frontSide, backSide, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        mY3jR2 = mY3jR;
        i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= 384;
        } else if ((i10 & 384) != 0) {
            if (sFMiYaMK94T.rtsRj(z10)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i12 |= i14;
        }
        i15 = i11 & 8;
        if (i15 != 0) {
            i12 |= 3072;
            j11 = j10;
            i16 = 32;
        } else {
            i16 = 32;
            j11 = j10;
            if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j11)) {
                    i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i17;
            }
        }
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                aAnYcstEszJ2B0a = aAnYcst;
                if (sFMiYaMK94T.aNB31q(aAnYcstEszJ2B0a)) {
                }
                i12 |= i26;
            } else {
                aAnYcstEszJ2B0a = aAnYcst;
            }
            i12 |= i26;
        } else {
            aAnYcstEszJ2B0a = aAnYcst;
        }
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.aNB31q(frontSide)) {
                i18 = 131072;
            } else {
                i18 = 65536;
            }
            i12 |= i18;
        }
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(backSide)) {
                i19 = 1048576;
            } else {
                i19 = 524288;
            }
            i12 |= i19;
        }
        if ((i12 & 599187) == 599186) {
            sFMiYaMK94T.fIz14cTt();
            i20 = i12;
            if ((i10 & 1) != 0) {
                if (i24 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i25 != 0) {
                    mY3jR2 = com.paytm.android.receivemoney.flippable.MY3jR.HORIZONTAL_ANTI_CLOCKWISE;
                }
                if (i13 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i15 != 0) {
                    j12 = 2000;
                } else {
                    j12 = j11;
                }
                if ((i11 & 16) != 0) {
                    aAnYcstEszJ2B0a = com.paytm.android.receivemoney.flippable.RFQ3AA8.eszJ2B0a(sFMiYaMK94T, 0);
                    i21 = i20 & (-57345);
                    aAnYcst2 = aAnYcstEszJ2B0a;
                    mY3jR3 = mY3jR2;
                } else {
                    aAnYcst2 = aAnYcstEszJ2B0a;
                    mY3jR3 = mY3jR2;
                    i21 = i20;
                }
            } else {
                if (i24 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i25 != 0) {
                    mY3jR2 = com.paytm.android.receivemoney.flippable.MY3jR.HORIZONTAL_ANTI_CLOCKWISE;
                }
                if (i13 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i15 != 0) {
                    j12 = 2000;
                } else {
                    j12 = j11;
                }
                if ((i11 & 16) != 0) {
                    aAnYcstEszJ2B0a = com.paytm.android.receivemoney.flippable.RFQ3AA8.eszJ2B0a(sFMiYaMK94T, 0);
                    i21 = i20 & (-57345);
                    aAnYcst2 = aAnYcstEszJ2B0a;
                    mY3jR3 = mY3jR2;
                } else {
                    aAnYcst2 = aAnYcstEszJ2B0a;
                    mY3jR3 = mY3jR2;
                    i21 = i20;
                }
            }
            sFMiYaMK94T.egsKh();
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1275416352, i21, -1, "com.paytm.android.receivemoney.flippable.Flippable (Flippable.kt:74)");
            }
            sFMiYaMK94T.rJCQt16(460369144);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR4 = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR4.eszJ2B0a()) {
                objSgXstV = IvVqPzQ.eszJ2B0a(0.0f);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            bcXKTU = (BcXKTU) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            aAnYcst2.ivfTYNl(mY3jR3);
            sFMiYaMK94T.rJCQt16(460374194);
            zANB31q = sFMiYaMK94T.aNB31q(aAnYcst2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV2 = new MY3jR(aAnYcst2, bcXKTU, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(aAnYcst2, bcXKTU, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(aAnYcst2, (Function2) objSgXstV2, sFMiYaMK94T, (i21 >> 12) & 14);
            com.paytm.android.receivemoney.flippable.AAnYcst.MY3jR mY3jRELbhX59K3 = aAnYcst2.eLbhX59K();
            sFMiYaMK94T.rJCQt16(460378950);
            if ((i21 & 896) == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zANB31q4 = z12 | sFMiYaMK94T.aNB31q(aAnYcst2);
            if ((i21 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = z13 | zANB31q4;
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z14) {
                boolean z113 = z11;
                long j111 = j12;
                com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst10 = aAnYcst2;
                objSgXstV3 = new AAnYcst(z113, aAnYcst10, j111, null);
                z15 = z113;
                aAnYcst3 = aAnYcst10;
                j13 = j111;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                boolean z114 = z11;
                long j112 = j12;
                com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst11 = aAnYcst2;
                objSgXstV3 = new AAnYcst(z114, aAnYcst11, j112, null);
                z15 = z114;
                aAnYcst3 = aAnYcst11;
                j13 = j112;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(mY3jRELbhX59K3, (Function2) objSgXstV3, sFMiYaMK94T, 0);
            i22 = i21;
            float f12 = 360;
            fRjljd6i = ((rjljd6i(androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(dUI84(bcXKTU), androidx.compose.animation.core.JQAVH.uYRSwDm(800, 0, null, 6, null), 0.0f, "FlipAnimation", null, sFMiYaMK94T, 3120, 20)) % f12) + f12) % f12;
            if (fRjljd6i > 90.0f) {
                aAnYcst3.osx7Pl0E(com.paytm.android.receivemoney.flippable.AAnYcst.EnumC1159AAnYcst.TRANSITIONING_TO_FRONT);
            } else {
                aAnYcst3.osx7Pl0E(com.paytm.android.receivemoney.flippable.AAnYcst.EnumC1159AAnYcst.TRANSITIONING_TO_FRONT);
            }
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl3 = mY3jR11.ivfTYNl();
            sFMiYaMK94T.rJCQt16(460408923);
            i23 = i22 & 112;
            if (i23 == i16) {
                z16 = true;
            } else {
                z16 = false;
            }
            zOyaOvpOs = z16 | sFMiYaMK94T.oyaOvpOs(fRjljd6i);
            com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst12 = aAnYcst3;
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zOyaOvpOs) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.receivemoney.flippable.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return W7Cnq5.zPJpxWz(mY3jR3, fRjljd6i, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.receivemoney.flippable.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return W7Cnq5.zPJpxWz(mY3jR3, fRjljd6i, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = WEiZIW.eszJ2B0a(jqavh3, (Function1) objSgXstV4);
            UvR31Td uvR31TdOZ7qYn4 = HicDZW.oZ7qYn(rfq3aa8IvfTYNl3, false);
            iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
            boolean z115 = z15;
            function0EszJ2B0a = mY3jR12.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            long j113 = j13;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR12.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR12.dUI84());
            function2AXYSYCVY = mY3jR12.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR12.osx7Pl0E());
            Bv3FS bv3FS3 = Bv3FS.eszJ2B0a;
            if (fRjljd6i > 90.0f) {
                sFMiYaMK94T.rJCQt16(2078688306);
                frontSide.invoke(sFMiYaMK94T, Integer.valueOf((i22 >> 15) & 14));
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(2078688306);
                frontSide.invoke(sFMiYaMK94T, Integer.valueOf((i22 >> 15) & 14));
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            z17 = z115;
            j14 = j113;
            mY3jR5 = mY3jR3;
            jqavh4 = jqavh3;
            aAnYcst4 = aAnYcst12;
        } else {
            sFMiYaMK94T.fIz14cTt();
            i20 = i12;
            if ((i10 & 1) != 0) {
                if (i24 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i25 != 0) {
                    mY3jR2 = com.paytm.android.receivemoney.flippable.MY3jR.HORIZONTAL_ANTI_CLOCKWISE;
                }
                if (i13 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i15 != 0) {
                    j12 = 2000;
                } else {
                    j12 = j11;
                }
                if ((i11 & 16) != 0) {
                    aAnYcstEszJ2B0a = com.paytm.android.receivemoney.flippable.RFQ3AA8.eszJ2B0a(sFMiYaMK94T, 0);
                    i21 = i20 & (-57345);
                    aAnYcst2 = aAnYcstEszJ2B0a;
                    mY3jR3 = mY3jR2;
                } else {
                    aAnYcst2 = aAnYcstEszJ2B0a;
                    mY3jR3 = mY3jR2;
                    i21 = i20;
                }
            } else {
                if (i24 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i25 != 0) {
                    mY3jR2 = com.paytm.android.receivemoney.flippable.MY3jR.HORIZONTAL_ANTI_CLOCKWISE;
                }
                if (i13 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i15 != 0) {
                    j12 = 2000;
                } else {
                    j12 = j11;
                }
                if ((i11 & 16) != 0) {
                    aAnYcstEszJ2B0a = com.paytm.android.receivemoney.flippable.RFQ3AA8.eszJ2B0a(sFMiYaMK94T, 0);
                    i21 = i20 & (-57345);
                    aAnYcst2 = aAnYcstEszJ2B0a;
                    mY3jR3 = mY3jR2;
                } else {
                    aAnYcst2 = aAnYcstEszJ2B0a;
                    mY3jR3 = mY3jR2;
                    i21 = i20;
                }
            }
            sFMiYaMK94T.egsKh();
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1275416352, i21, -1, "com.paytm.android.receivemoney.flippable.Flippable (Flippable.kt:74)");
            }
            sFMiYaMK94T.rJCQt16(460369144);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR4 = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR4.eszJ2B0a()) {
                objSgXstV = IvVqPzQ.eszJ2B0a(0.0f);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            bcXKTU = (BcXKTU) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            aAnYcst2.ivfTYNl(mY3jR3);
            sFMiYaMK94T.rJCQt16(460374194);
            zANB31q = sFMiYaMK94T.aNB31q(aAnYcst2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV2 = new MY3jR(aAnYcst2, bcXKTU, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(aAnYcst2, bcXKTU, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(aAnYcst2, (Function2) objSgXstV2, sFMiYaMK94T, (i21 >> 12) & 14);
            com.paytm.android.receivemoney.flippable.AAnYcst.MY3jR mY3jRELbhX59K4 = aAnYcst2.eLbhX59K();
            sFMiYaMK94T.rJCQt16(460378950);
            if ((i21 & 896) == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zANB31q5 = z12 | sFMiYaMK94T.aNB31q(aAnYcst2);
            if ((i21 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = z13 | zANB31q5;
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z14) {
                boolean z116 = z11;
                long j114 = j12;
                com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst13 = aAnYcst2;
                objSgXstV3 = new AAnYcst(z116, aAnYcst13, j114, null);
                z15 = z116;
                aAnYcst3 = aAnYcst13;
                j13 = j114;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                boolean z117 = z11;
                long j115 = j12;
                com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst14 = aAnYcst2;
                objSgXstV3 = new AAnYcst(z117, aAnYcst14, j115, null);
                z15 = z117;
                aAnYcst3 = aAnYcst14;
                j13 = j115;
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(mY3jRELbhX59K4, (Function2) objSgXstV3, sFMiYaMK94T, 0);
            i22 = i21;
            float f13 = 360;
            fRjljd6i = ((rjljd6i(androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(dUI84(bcXKTU), androidx.compose.animation.core.JQAVH.uYRSwDm(800, 0, null, 6, null), 0.0f, "FlipAnimation", null, sFMiYaMK94T, 3120, 20)) % f13) + f13) % f13;
            if (fRjljd6i > 90.0f) {
                aAnYcst3.osx7Pl0E(com.paytm.android.receivemoney.flippable.AAnYcst.EnumC1159AAnYcst.TRANSITIONING_TO_FRONT);
            } else {
                aAnYcst3.osx7Pl0E(com.paytm.android.receivemoney.flippable.AAnYcst.EnumC1159AAnYcst.TRANSITIONING_TO_FRONT);
            }
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR13 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl4 = mY3jR13.ivfTYNl();
            sFMiYaMK94T.rJCQt16(460408923);
            i23 = i22 & 112;
            if (i23 == i16) {
                z16 = true;
            } else {
                z16 = false;
            }
            zOyaOvpOs = z16 | sFMiYaMK94T.oyaOvpOs(fRjljd6i);
            com.paytm.android.receivemoney.flippable.AAnYcst aAnYcst15 = aAnYcst3;
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zOyaOvpOs) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.receivemoney.flippable.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return W7Cnq5.zPJpxWz(mY3jR3, fRjljd6i, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.receivemoney.flippable.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return W7Cnq5.zPJpxWz(mY3jR3, fRjljd6i, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = WEiZIW.eszJ2B0a(jqavh3, (Function1) objSgXstV4);
            UvR31Td uvR31TdOZ7qYn5 = HicDZW.oZ7qYn(rfq3aa8IvfTYNl4, false);
            iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
            boolean z118 = z15;
            function0EszJ2B0a = mY3jR14.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            long j116 = j13;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR14.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR14.dUI84());
            function2AXYSYCVY = mY3jR14.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR14.osx7Pl0E());
            Bv3FS bv3FS4 = Bv3FS.eszJ2B0a;
            if (fRjljd6i > 90.0f) {
                sFMiYaMK94T.rJCQt16(2078688306);
                frontSide.invoke(sFMiYaMK94T, Integer.valueOf((i22 >> 15) & 14));
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(2078688306);
                frontSide.invoke(sFMiYaMK94T, Integer.valueOf((i22 >> 15) & 14));
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            z17 = z118;
            j14 = j116;
            mY3jR5 = mY3jR3;
            jqavh4 = jqavh3;
            aAnYcst4 = aAnYcst15;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.flippable.XbU7b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return W7Cnq5.osx7Pl0E(jqavh4, mY3jR5, z17, j14, aAnYcst4, frontSide, backSide, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit zPJpxWz(com.paytm.android.receivemoney.flippable.MY3jR mY3jR, float f10, JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        int i10 = RFQ3AA8.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1 || i10 == 2) {
            graphicsLayer.oZ7qYn(f10);
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            graphicsLayer.dUI84(f10);
        }
        graphicsLayer.ivfTYNl(12 * graphicsLayer.getDensity());
        return Unit.INSTANCE;
    }
}
