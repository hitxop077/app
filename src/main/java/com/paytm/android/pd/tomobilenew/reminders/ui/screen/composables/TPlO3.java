package com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.JmDWKvbs;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class TPlO3 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $animate$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$animate$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$animate$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TPlO3.yxejkub(this.$animate$delegate, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x013c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0148  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    public static final void bsO5Vo(androidx.compose.ui.JQAVH jqavh, long j10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        long j11;
        androidx.compose.ui.JQAVH jqavh3;
        long jRjljd6i;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        final long j12;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1361727109);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                j11 = j10;
                i12 |= sFMiYaMK94T.bsO5Vo(j11) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(10);
                } else {
                    jRjljd6i = j11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1361727109, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStatePlaceHolderCTA (ReminderZeroStatePlaceHolder.kt:322)");
                }
                long j13 = jRjljd6i;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_cta, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(120)), null, false, 3, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(53))), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundUniversalLight, sFMiYaMK94T, 0), null, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(6), 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textUniversalDark, sFMiYaMK94T, 0), jRjljd6i, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744444, null), sFMiYa2, 0, 0, 65532);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
                j12 = j13;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh2;
                j12 = j11;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.B7egvu
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TPlO3.sMxPLer(jqavh4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        j11 = j10;
        if ((i12 & 19) == 18) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                jRjljd6i = fxz8mb.XR9Xco.rjljd6i(10);
            } else {
                jRjljd6i = j11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1361727109, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStatePlaceHolderCTA (ReminderZeroStatePlaceHolder.kt:322)");
            }
            long j14 = jRjljd6i;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_cta, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(120)), null, false, 3, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(53))), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundUniversalLight, sFMiYaMK94T, 0), null, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(6), 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textUniversalDark, sFMiYaMK94T, 0), jRjljd6i, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744444, null), sFMiYa2, 0, 0, 65532);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
            j12 = j14;
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                jRjljd6i = fxz8mb.XR9Xco.rjljd6i(10);
            } else {
                jRjljd6i = j11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1361727109, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZeroStatePlaceHolderCTA (ReminderZeroStatePlaceHolder.kt:322)");
            }
            long j15 = jRjljd6i;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_cta, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh3, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(120)), null, false, 3, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(53))), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundUniversalLight, sFMiYaMK94T, 0), null, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(6), 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textUniversalDark, sFMiYaMK94T, 0), jRjljd6i, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744444, null), sFMiYa2, 0, 0, 65532);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
            j12 = j15;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.B7egvu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TPlO3.sMxPLer(jqavh4, j12, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0148  */
    /* JADX WARN: Code duplicated, block: B:103:0x014e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0151  */
    /* JADX WARN: Code duplicated, block: B:112:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0178  */
    /* JADX WARN: Code duplicated, block: B:114:0x017b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0181  */
    /* JADX WARN: Code duplicated, block: B:120:0x0189  */
    /* JADX WARN: Code duplicated, block: B:121:0x0190  */
    /* JADX WARN: Code duplicated, block: B:123:0x0194  */
    /* JADX WARN: Code duplicated, block: B:124:0x019b  */
    /* JADX WARN: Code duplicated, block: B:126:0x019f  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:133:0x0252  */
    /* JADX WARN: Code duplicated, block: B:136:0x025e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0262  */
    /* JADX WARN: Code duplicated, block: B:140:0x0281  */
    /* JADX WARN: Code duplicated, block: B:142:0x028f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0452  */
    /* JADX WARN: Code duplicated, block: B:149:0x0466  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:78:0x0107  */
    /* JADX WARN: Code duplicated, block: B:80:0x010d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0113  */
    /* JADX WARN: Code duplicated, block: B:83:0x0116  */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0124  */
    /* JADX WARN: Code duplicated, block: B:90:0x012a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0130  */
    /* JADX WARN: Code duplicated, block: B:93:0x0133  */
    /* JADX WARN: Code duplicated, block: B:97:0x013b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0142  */
    public static final void dUI84(final String name, final String tag, final String imageUrl, final androidx.compose.ui.graphics.BcXKTU backGroundBrush, final androidx.compose.ui.graphics.BcXKTU borderBrush, androidx.compose.ui.JQAVH jqavh, long j10, long j11, long j12, Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        long jRjljd6i;
        int i13;
        int i14;
        long j13;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        androidx.compose.ui.JQAVH jqavh2;
        long jRjljd6i2;
        long jRjljd6i3;
        Function3 function3ZDWsfFRp;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final long j14;
        final long j15;
        final Function3 function4;
        final long j16;
        final androidx.compose.ui.JQAVH jqavh3;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(backGroundBrush, "backGroundBrush");
        Intrinsics.checkNotNullParameter(borderBrush, "borderBrush");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(527295981);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = i10 | (sFMiYaMK94T.mTWLV(name) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(tag) ? 32 : 16;
        }
        int i21 = i12;
        if ((i11 & 4) != 0) {
            i21 |= 384;
        } else if ((i10 & 384) == 0) {
            i21 |= sFMiYaMK94T.mTWLV(imageUrl) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i21 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i21 |= sFMiYaMK94T.mTWLV(backGroundBrush) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i21 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i21 |= sFMiYaMK94T.mTWLV(borderBrush) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        int i22 = i11 & 32;
        if (i22 != 0) {
            i21 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i21 |= sFMiYaMK94T.mTWLV(jqavh) ? 131072 : 65536;
        }
        int i23 = i11 & 64;
        if (i23 == 0) {
            if ((i10 & 1572864) == 0) {
                jRjljd6i = j10;
                i13 = i21 | (sFMiYaMK94T.bsO5Vo(jRjljd6i) ? 1048576 : 524288);
            }
            i14 = 128 & i11;
            if (i14 != 0) {
                i13 |= 12582912;
                j13 = j11;
            } else {
                j13 = j11;
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j13)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i13 |= i15;
                }
            }
            i16 = 256 & i11;
            if (i16 != 0) {
                i13 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j12)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i13 |= i17;
            }
            i18 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i18 != 0) {
                i13 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i13 |= i19;
            }
            i20 = i13;
            if ((i20 & 306783379) == 306783378 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i22 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i23 != 0) {
                    jRjljd6i = fxz8mb.XR9Xco.rjljd6i(10);
                }
                long j17 = jRjljd6i;
                if (i14 != 0) {
                    jRjljd6i2 = fxz8mb.XR9Xco.rjljd6i(10);
                } else {
                    jRjljd6i2 = j13;
                }
                if (i16 != 0) {
                    jRjljd6i3 = fxz8mb.XR9Xco.rjljd6i(10);
                } else {
                    jRjljd6i3 = j12;
                }
                if (i18 != 0) {
                    function3ZDWsfFRp = RFQ3AA8.eszJ2B0a.zDWsfFRp();
                } else {
                    function3ZDWsfFRp = function3;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(527295981, i20, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.DummySuggestedReminderCard (ReminderZeroStatePlaceHolder.kt:233)");
                }
                float f10 = 12;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.GU39Hcg.oZ7qYn(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavh2, null, false, 3, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(1), borderBrush, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), null, 2, null), backGroundBrush, null, 0.0f, 6, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(13), 7, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(23)), sFMiYaMK94T, 6);
                float f11 = 48;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11));
                String strYeAakhkZ = p497q7.Lx1jI.yeAakhkZ(name);
                Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
                int i24 = i20 << 3;
                int i25 = i20 >> 3;
                Function3 function5 = function3ZDWsfFRp;
                androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                com.paytm.android.pd.common.compose.BgOcqi.dUI84(jqavhJAM6dcNA, name, strYeAakhkZ, imageUrl, fxz8mb.GU39Hcg.qLLw0g(f11), null, fxz8mb.XR9Xco.rjljd6i(14), false, function5, null, sFMiYaMK94T, (i24 & 112) | 1597446 | (i24 & 7168) | (i25 & 234881024), 672);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(10)), sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhWtGiK9b = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR2, null, false, 3, null);
                androidx.compose.ui.text.ZTkvew3 zTkvew3BsO5Vo = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo();
                int i26 = Kc.AAnYcst.textUniversalDark;
                long jDUI84 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i26, sFMiYaMK94T, 0);
                androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(name, jqavhWtGiK9b, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3BsO5Vo, jDUI84, j17, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR3.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744444, null), sFMiYaMK94T, (i20 & 14) | 48, 0, 65532);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                long j18 = jRjljd6i2;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(tag, androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR2, null, false, 3, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i26, sFMiYaMK94T, 0), j18, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR3.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744444, null), sFMiYaMK94T, (i25 & 14) | 48, 0, 65532);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(22)), sFMiYaMK94T, 6);
                long j19 = jRjljd6i3;
                bsO5Vo(null, j19, sFMiYaMK94T, (i20 >> 21) & 112, 1);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYa2 = sFMiYaMK94T;
                j14 = j17;
                j15 = j18;
                function4 = function5;
                j16 = j19;
                jqavh3 = jqavh4;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh3 = jqavh;
                sFMiYa2 = sFMiYaMK94T;
                j14 = jRjljd6i;
                j15 = j13;
                j16 = j12;
                function4 = function3;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Db8eU7XV
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TPlO3.oZ7qYn(name, tag, imageUrl, backGroundBrush, borderBrush, jqavh3, j14, j15, j16, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i21 |= 1572864;
        i13 = i21;
        jRjljd6i = j10;
        i14 = 128 & i11;
        if (i14 != 0) {
            i13 |= 12582912;
            j13 = j11;
        } else {
            j13 = j11;
            if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j13)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i13 |= i15;
            }
        }
        i16 = 256 & i11;
        if (i16 != 0) {
            i13 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            if (sFMiYaMK94T.bsO5Vo(j12)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i13 |= i17;
        }
        i18 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i18 != 0) {
            i13 |= 805306368;
        } else if ((i10 & 805306368) == 0) {
            if (sFMiYaMK94T.aNB31q(function3)) {
                i19 = 536870912;
            } else {
                i19 = 268435456;
            }
            i13 |= i19;
        }
        i20 = i13;
        if ((i20 & 306783379) == 306783378) {
            if (i22 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh2 = jqavh;
            }
            if (i23 != 0) {
                jRjljd6i = fxz8mb.XR9Xco.rjljd6i(10);
            }
            long j110 = jRjljd6i;
            if (i14 != 0) {
                jRjljd6i2 = fxz8mb.XR9Xco.rjljd6i(10);
            } else {
                jRjljd6i2 = j13;
            }
            if (i16 != 0) {
                jRjljd6i3 = fxz8mb.XR9Xco.rjljd6i(10);
            } else {
                jRjljd6i3 = j12;
            }
            if (i18 != 0) {
                function3ZDWsfFRp = RFQ3AA8.eszJ2B0a.zDWsfFRp();
            } else {
                function3ZDWsfFRp = function3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(527295981, i20, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.DummySuggestedReminderCard (ReminderZeroStatePlaceHolder.kt:233)");
            }
            float f12 = 12;
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.GU39Hcg.oZ7qYn(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavh2, null, false, 3, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), fxz8mb.GU39Hcg.qLLw0g(1), borderBrush, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), null, 2, null), backGroundBrush, null, 0.0f, 6, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(13), 7, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(23)), sFMiYaMK94T, 6);
            float f13 = 48;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f13));
            String strYeAakhkZ2 = p497q7.Lx1jI.yeAakhkZ(name);
            Intrinsics.checkNotNullExpressionValue(strYeAakhkZ2, "getNameInitials(...)");
            int i27 = i20 << 3;
            int i28 = i20 >> 3;
            Function3 function6 = function3ZDWsfFRp;
            androidx.compose.ui.JQAVH jqavh5 = jqavh2;
            com.paytm.android.pd.common.compose.BgOcqi.dUI84(jqavhJAM6dcNA2, name, strYeAakhkZ2, imageUrl, fxz8mb.GU39Hcg.qLLw0g(f13), null, fxz8mb.XR9Xco.rjljd6i(14), false, function6, null, sFMiYaMK94T, (i27 & 112) | 1597446 | (i27 & 7168) | (i28 & 234881024), 672);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(10)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhWtGiK9b2 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR5, null, false, 3, null);
            androidx.compose.ui.text.ZTkvew3 zTkvew3BsO5Vo2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo();
            int i29 = Kc.AAnYcst.textUniversalDark;
            long jDUI85 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i29, sFMiYaMK94T, 0);
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(name, jqavhWtGiK9b2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3BsO5Vo2, jDUI85, j110, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR6.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744444, null), sFMiYaMK94T, (i20 & 14) | 48, 0, 65532);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
            long j111 = jRjljd6i2;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(tag, androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR5, null, false, 3, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i29, sFMiYaMK94T, 0), j111, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR6.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744444, null), sFMiYaMK94T, (i28 & 14) | 48, 0, 65532);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(22)), sFMiYaMK94T, 6);
            long j112 = jRjljd6i3;
            bsO5Vo(null, j112, sFMiYaMK94T, (i20 >> 21) & 112, 1);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa2 = sFMiYaMK94T;
            j14 = j110;
            j15 = j111;
            function4 = function6;
            j16 = j112;
            jqavh3 = jqavh5;
        } else {
            if (i22 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh2 = jqavh;
            }
            if (i23 != 0) {
                jRjljd6i = fxz8mb.XR9Xco.rjljd6i(10);
            }
            long j113 = jRjljd6i;
            if (i14 != 0) {
                jRjljd6i2 = fxz8mb.XR9Xco.rjljd6i(10);
            } else {
                jRjljd6i2 = j13;
            }
            if (i16 != 0) {
                jRjljd6i3 = fxz8mb.XR9Xco.rjljd6i(10);
            } else {
                jRjljd6i3 = j12;
            }
            if (i18 != 0) {
                function3ZDWsfFRp = RFQ3AA8.eszJ2B0a.zDWsfFRp();
            } else {
                function3ZDWsfFRp = function3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(527295981, i20, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.DummySuggestedReminderCard (ReminderZeroStatePlaceHolder.kt:233)");
            }
            float f14 = 12;
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.GU39Hcg.oZ7qYn(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavh2, null, false, 3, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), fxz8mb.GU39Hcg.qLLw0g(1), borderBrush, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), null, 2, null), backGroundBrush, null, 0.0f, 6, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(13), 7, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR7.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR8, fxz8mb.GU39Hcg.qLLw0g(23)), sFMiYaMK94T, 6);
            float f15 = 48;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR8, fxz8mb.GU39Hcg.qLLw0g(f15));
            String strYeAakhkZ3 = p497q7.Lx1jI.yeAakhkZ(name);
            Intrinsics.checkNotNullExpressionValue(strYeAakhkZ3, "getNameInitials(...)");
            int i210 = i20 << 3;
            int i211 = i20 >> 3;
            Function3 function7 = function3ZDWsfFRp;
            androidx.compose.ui.JQAVH jqavh6 = jqavh2;
            com.paytm.android.pd.common.compose.BgOcqi.dUI84(jqavhJAM6dcNA3, name, strYeAakhkZ3, imageUrl, fxz8mb.GU39Hcg.qLLw0g(f15), null, fxz8mb.XR9Xco.rjljd6i(14), false, function7, null, sFMiYaMK94T, (i210 & 112) | 1597446 | (i210 & 7168) | (i211 & 234881024), 672);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR8, fxz8mb.GU39Hcg.qLLw0g(10)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhWtGiK9b3 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR8, null, false, 3, null);
            androidx.compose.ui.text.ZTkvew3 zTkvew3BsO5Vo3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo();
            int i212 = Kc.AAnYcst.textUniversalDark;
            long jDUI86 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i212, sFMiYaMK94T, 0);
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR9 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(name, jqavhWtGiK9b3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3BsO5Vo3, jDUI86, j113, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR9.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744444, null), sFMiYaMK94T, (i20 & 14) | 48, 0, 65532);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR8, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
            long j114 = jRjljd6i2;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(tag, androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR8, null, false, 3, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i212, sFMiYaMK94T, 0), j114, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR9.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744444, null), sFMiYaMK94T, (i211 & 14) | 48, 0, 65532);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR8, fxz8mb.GU39Hcg.qLLw0g(22)), sFMiYaMK94T, 6);
            long j115 = jRjljd6i3;
            bsO5Vo(null, j115, sFMiYaMK94T, (i20 >> 21) & 112, 1);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa2 = sFMiYaMK94T;
            j14 = j113;
            j15 = j114;
            function4 = function7;
            j16 = j115;
            jqavh3 = jqavh6;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Db8eU7XV
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TPlO3.oZ7qYn(name, tag, imageUrl, backGroundBrush, borderBrush, jqavh3, j14, j15, j16, function4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float jAM6dcNA(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final float mTWLV(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final float n84TFkA9(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final Unit oZ7qYn(String str, String str2, String str3, androidx.compose.ui.graphics.BcXKTU bcXKTU, androidx.compose.ui.graphics.BcXKTU bcXKTU2, androidx.compose.ui.JQAVH jqavh, long j10, long j11, long j12, Function3 function3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        dUI84(str, str2, str3, bcXKTU, bcXKTU2, jqavh, j10, j11, j12, function3, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final float oyaOvpOs(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final Unit q1ORKN(QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, QwG7ExJ qwG7ExJ3, JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.zDWsfFRp(60.0f);
        graphicsLayer.uTIfLNK0(n84TFkA9(qwG7ExJ));
        graphicsLayer.rjljd6i(rtsRj(qwG7ExJ2));
        graphicsLayer.eLbhX59K(oyaOvpOs(qwG7ExJ3));
        graphicsLayer.zPJpxWz(0.85f);
        graphicsLayer.q1ORKN(0.85f);
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final float rJCQt16(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:102:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:105:0x0513  */
    /* JADX WARN: Code duplicated, block: B:109:0x051e  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x010a  */
    /* JADX WARN: Code duplicated, block: B:53:0x010d  */
    /* JADX WARN: Code duplicated, block: B:56:0x012f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132  */
    /* JADX WARN: Code duplicated, block: B:60:0x0150  */
    /* JADX WARN: Code duplicated, block: B:62:0x0155  */
    /* JADX WARN: Code duplicated, block: B:65:0x0174  */
    /* JADX WARN: Code duplicated, block: B:66:0x0177  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:79:0x021e  */
    /* JADX WARN: Code duplicated, block: B:81:0x022c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0261  */
    /* JADX WARN: Code duplicated, block: B:86:0x0267  */
    /* JADX WARN: Code duplicated, block: B:89:0x031c  */
    /* JADX WARN: Code duplicated, block: B:92:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x0433  */
    /* JADX WARN: Code duplicated, block: B:98:0x0439  */
    public static final void rjljd6i(final ComposeList placeHolderUrls, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        float f10;
        final QwG7ExJ qwG7ExJZDWsfFRp;
        float f11;
        final QwG7ExJ qwG7ExJZDWsfFRp2;
        float f12;
        final QwG7ExJ qwG7ExJZDWsfFRp3;
        float f13;
        final QwG7ExJ qwG7ExJZDWsfFRp4;
        float f14;
        final QwG7ExJ qwG7ExJZDWsfFRp5;
        float f15;
        final QwG7ExJ qwG7ExJZDWsfFRp6;
        String str;
        String str2;
        String str3;
        Object objSgXstV3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        boolean zMTWLV;
        Object objSgXstV4;
        String str4;
        boolean zMTWLV2;
        Object objSgXstV5;
        String str5;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(placeHolderUrls, "placeHolderUrls");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-132023136);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(placeHolderUrls) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-132023136, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ReminderZeroStatePlaceHolder (ReminderZeroStatePlaceHolder.kt:59)");
                }
                sFMiYaMK94T.rJCQt16(781835047);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Unit unit = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(781836982);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new MY3jR(fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                if (zPJpxWz(fjjWA4N)) {
                    f10 = -15.0f;
                } else {
                    f10 = 0.0f;
                }
                qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "firstCardRotation", null, sFMiYaMK94T, 3120, 20);
                if (zPJpxWz(fjjWA4N)) {
                    f11 = -250.0f;
                } else {
                    f11 = 0.0f;
                }
                qwG7ExJZDWsfFRp2 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "firstCardTranslationX", null, sFMiYaMK94T, 3120, 20);
                if (zPJpxWz(fjjWA4N)) {
                    f12 = 1.0f;
                } else {
                    f12 = 0.0f;
                }
                qwG7ExJZDWsfFRp3 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f12, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null), 0.0f, "firstCardAlpha", null, sFMiYaMK94T, 3120, 20);
                if (zPJpxWz(fjjWA4N)) {
                    f13 = 15.0f;
                } else {
                    f13 = 0.0f;
                }
                qwG7ExJZDWsfFRp4 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f13, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "secondCardRotation", null, sFMiYaMK94T, 3120, 20);
                if (zPJpxWz(fjjWA4N)) {
                    f14 = 1.0f;
                } else {
                    f14 = 0.0f;
                }
                qwG7ExJZDWsfFRp5 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f14, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null), 0.0f, "secondCardAlpha", null, sFMiYaMK94T, 3120, 20);
                if (zPJpxWz(fjjWA4N)) {
                    f15 = 250.0f;
                } else {
                    f15 = 0.0f;
                }
                qwG7ExJZDWsfFRp6 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f15, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "firstCardTranslationX", null, sFMiYaMK94T, 3120, 20);
                str = (String) CollectionsKt.getOrNull(placeHolderUrls, 0);
                str2 = (String) CollectionsKt.getOrNull(placeHolderUrls, 1);
                str3 = (String) CollectionsKt.getOrNull(placeHolderUrls, 2);
                androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), null, false, 3, null);
                sFMiYaMK94T.rJCQt16(781889255);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.AL02fFI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TPlO3.qLLw0g((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhETQUrp, (Function1) objSgXstV3);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.aXYSYCVY(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(433226849);
                zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp6) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp4) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp5);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.VX4rr
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TPlO3.q1ORKN(qwG7ExJZDWsfFRp6, qwG7ExJZDWsfFRp4, qwG7ExJZDWsfFRp5, (JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR3, (Function1) objSgXstV4);
                androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR4 = androidx.compose.ui.graphics.BcXKTU.Companion;
                androidx.compose.ui.graphics.BcXKTU bcXKTUDUI84 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR4, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294964445L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294832604L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294965455L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294766056L))}), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null);
                androidx.compose.ui.graphics.BcXKTU bcXKTUDUI85 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR4, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293314715L), 0.65f, 0.0f, 0.0f, 0.0f, 14, null)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293971113L), 0.5f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, null);
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_title_key3, sFMiYaMK94T, 0);
                String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_subtitle_key3, sFMiYaMK94T, 0);
                if (str3 == null) {
                    str3 = "";
                }
                long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(12);
                long jRjljd6i2 = fxz8mb.XR9Xco.rjljd6i(12);
                androidx.compose.ui.JQAVH jqavh4 = jqavh3;
                long jRjljd6i3 = fxz8mb.XR9Xco.rjljd6i(11);
                RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                dUI84(strAXYSYCVY, strAXYSYCVY2, str3, bcXKTUDUI84, bcXKTUDUI85, jqavhEszJ2B0a2, jRjljd6i, jRjljd6i2, jRjljd6i3, rfq3aa8.eszJ2B0a(), sFMiYaMK94T, 920153088, 0);
                androidx.compose.ui.graphics.BcXKTU bcXKTUDUI86 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR4, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292997373L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293194235L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292858877L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293454074L))}), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null);
                androidx.compose.ui.graphics.BcXKTU bcXKTUDUI87 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR4, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4289433823L), 0.65f, 0.0f, 0.0f, 0.0f, 14, null)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4288329699L), 0.5f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, null);
                String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_title_key2, sFMiYaMK94T, 0);
                String strAXYSYCVY4 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_subtitle_key2, sFMiYaMK94T, 0);
                if (str2 == null) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                dUI84(strAXYSYCVY3, strAXYSYCVY4, str4, bcXKTUDUI86, bcXKTUDUI87, null, 0L, 0L, 0L, rfq3aa8.aXYSYCVY(), sFMiYaMK94T, 805334016, 480);
                sFMiYaMK94T.rJCQt16(433317086);
                zMTWLV2 = sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp2) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp3);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZnYtB8l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TPlO3.uTIfLNK0(qwG7ExJZDWsfFRp2, qwG7ExJZDWsfFRp, qwG7ExJZDWsfFRp3, (JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR3, (Function1) objSgXstV5);
                androidx.compose.ui.graphics.BcXKTU bcXKTUDUI88 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR4, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4291428282L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292673495L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292083675L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4291231695L))}), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null);
                androidx.compose.ui.graphics.BcXKTU bcXKTUDUI89 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR4, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4288467818L), 0.65f, 0.0f, 0.0f, 0.0f, 14, null)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4289787581L), 0.5f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, null);
                String strAXYSYCVY5 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_title_key1, sFMiYaMK94T, 0);
                String strAXYSYCVY6 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_subtitle_key1, sFMiYaMK94T, 0);
                if (str == null) {
                    str5 = "";
                } else {
                    str5 = str;
                }
                dUI84(strAXYSYCVY5, strAXYSYCVY6, str5, bcXKTUDUI88, bcXKTUDUI89, jqavhEszJ2B0a3, fxz8mb.XR9Xco.rjljd6i(12), fxz8mb.XR9Xco.rjljd6i(12), fxz8mb.XR9Xco.rjljd6i(11), rfq3aa8.eLbhX59K(), sFMiYaMK94T, 920153088, 0);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh4;
            } else {
                sFMiYaMK94T.qLLw0g();
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.DrXCNOo9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TPlO3.uYRSwDm(placeHolderUrls, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i12 & 19) == 18) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-132023136, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ReminderZeroStatePlaceHolder (ReminderZeroStatePlaceHolder.kt:59)");
            }
            sFMiYaMK94T.rJCQt16(781835047);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit2 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(781836982);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit2, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            if (zPJpxWz(fjjWA4N)) {
                f10 = -15.0f;
            } else {
                f10 = 0.0f;
            }
            qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "firstCardRotation", null, sFMiYaMK94T, 3120, 20);
            if (zPJpxWz(fjjWA4N)) {
                f11 = -250.0f;
            } else {
                f11 = 0.0f;
            }
            qwG7ExJZDWsfFRp2 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "firstCardTranslationX", null, sFMiYaMK94T, 3120, 20);
            if (zPJpxWz(fjjWA4N)) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            qwG7ExJZDWsfFRp3 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f12, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null), 0.0f, "firstCardAlpha", null, sFMiYaMK94T, 3120, 20);
            if (zPJpxWz(fjjWA4N)) {
                f13 = 15.0f;
            } else {
                f13 = 0.0f;
            }
            qwG7ExJZDWsfFRp4 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f13, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "secondCardRotation", null, sFMiYaMK94T, 3120, 20);
            if (zPJpxWz(fjjWA4N)) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            qwG7ExJZDWsfFRp5 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f14, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null), 0.0f, "secondCardAlpha", null, sFMiYaMK94T, 3120, 20);
            if (zPJpxWz(fjjWA4N)) {
                f15 = 250.0f;
            } else {
                f15 = 0.0f;
            }
            qwG7ExJZDWsfFRp6 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f15, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "firstCardTranslationX", null, sFMiYaMK94T, 3120, 20);
            str = (String) CollectionsKt.getOrNull(placeHolderUrls, 0);
            str2 = (String) CollectionsKt.getOrNull(placeHolderUrls, 1);
            str3 = (String) CollectionsKt.getOrNull(placeHolderUrls, 2);
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), null, false, 3, null);
            sFMiYaMK94T.rJCQt16(781889255);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.AL02fFI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.qLLw0g((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhETQUrp2, (Function1) objSgXstV3);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.aXYSYCVY(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(433226849);
            zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp6) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp4) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp5);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.VX4rr
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.q1ORKN(qwG7ExJZDWsfFRp6, qwG7ExJZDWsfFRp4, qwG7ExJZDWsfFRp5, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.VX4rr
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.q1ORKN(qwG7ExJZDWsfFRp6, qwG7ExJZDWsfFRp4, qwG7ExJZDWsfFRp5, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR6, (Function1) objSgXstV4);
            androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR7 = androidx.compose.ui.graphics.BcXKTU.Companion;
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI810 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR7, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294964445L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294832604L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294965455L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294766056L))}), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null);
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI811 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR7, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293314715L), 0.65f, 0.0f, 0.0f, 0.0f, 14, null)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293971113L), 0.5f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, null);
            String strAXYSYCVY7 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_title_key3, sFMiYaMK94T, 0);
            String strAXYSYCVY8 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_subtitle_key3, sFMiYaMK94T, 0);
            if (str3 == null) {
                str3 = "";
            }
            long jRjljd6i4 = fxz8mb.XR9Xco.rjljd6i(12);
            long jRjljd6i5 = fxz8mb.XR9Xco.rjljd6i(12);
            androidx.compose.ui.JQAVH jqavh5 = jqavh3;
            long jRjljd6i6 = fxz8mb.XR9Xco.rjljd6i(11);
            RFQ3AA8 rfq3aa9 = RFQ3AA8.eszJ2B0a;
            dUI84(strAXYSYCVY7, strAXYSYCVY8, str3, bcXKTUDUI810, bcXKTUDUI811, jqavhEszJ2B0a5, jRjljd6i4, jRjljd6i5, jRjljd6i6, rfq3aa9.eszJ2B0a(), sFMiYaMK94T, 920153088, 0);
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI812 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR7, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292997373L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293194235L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292858877L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293454074L))}), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null);
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI813 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR7, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4289433823L), 0.65f, 0.0f, 0.0f, 0.0f, 14, null)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4288329699L), 0.5f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, null);
            String strAXYSYCVY9 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_title_key2, sFMiYaMK94T, 0);
            String strAXYSYCVY10 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_subtitle_key2, sFMiYaMK94T, 0);
            if (str2 == null) {
                str4 = "";
            } else {
                str4 = str2;
            }
            dUI84(strAXYSYCVY9, strAXYSYCVY10, str4, bcXKTUDUI812, bcXKTUDUI813, null, 0L, 0L, 0L, rfq3aa9.aXYSYCVY(), sFMiYaMK94T, 805334016, 480);
            sFMiYaMK94T.rJCQt16(433317086);
            zMTWLV2 = sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp2) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp3);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZnYtB8l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.uTIfLNK0(qwG7ExJZDWsfFRp2, qwG7ExJZDWsfFRp, qwG7ExJZDWsfFRp3, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZnYtB8l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.uTIfLNK0(qwG7ExJZDWsfFRp2, qwG7ExJZDWsfFRp, qwG7ExJZDWsfFRp3, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR6, (Function1) objSgXstV5);
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI814 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR7, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4291428282L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292673495L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292083675L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4291231695L))}), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null);
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI815 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR7, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4288467818L), 0.65f, 0.0f, 0.0f, 0.0f, 14, null)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4289787581L), 0.5f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, null);
            String strAXYSYCVY11 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_title_key1, sFMiYaMK94T, 0);
            String strAXYSYCVY12 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_subtitle_key1, sFMiYaMK94T, 0);
            if (str == null) {
                str5 = "";
            } else {
                str5 = str;
            }
            dUI84(strAXYSYCVY11, strAXYSYCVY12, str5, bcXKTUDUI814, bcXKTUDUI815, jqavhEszJ2B0a6, fxz8mb.XR9Xco.rjljd6i(12), fxz8mb.XR9Xco.rjljd6i(12), fxz8mb.XR9Xco.rjljd6i(11), rfq3aa9.eLbhX59K(), sFMiYaMK94T, 920153088, 0);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh5;
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-132023136, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ReminderZeroStatePlaceHolder (ReminderZeroStatePlaceHolder.kt:59)");
            }
            sFMiYaMK94T.rJCQt16(781835047);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit3 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(781836982);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit3, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            if (zPJpxWz(fjjWA4N)) {
                f10 = -15.0f;
            } else {
                f10 = 0.0f;
            }
            qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "firstCardRotation", null, sFMiYaMK94T, 3120, 20);
            if (zPJpxWz(fjjWA4N)) {
                f11 = -250.0f;
            } else {
                f11 = 0.0f;
            }
            qwG7ExJZDWsfFRp2 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f11, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "firstCardTranslationX", null, sFMiYaMK94T, 3120, 20);
            if (zPJpxWz(fjjWA4N)) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            qwG7ExJZDWsfFRp3 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f12, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null), 0.0f, "firstCardAlpha", null, sFMiYaMK94T, 3120, 20);
            if (zPJpxWz(fjjWA4N)) {
                f13 = 15.0f;
            } else {
                f13 = 0.0f;
            }
            qwG7ExJZDWsfFRp4 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f13, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "secondCardRotation", null, sFMiYaMK94T, 3120, 20);
            if (zPJpxWz(fjjWA4N)) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            qwG7ExJZDWsfFRp5 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f14, androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null), 0.0f, "secondCardAlpha", null, sFMiYaMK94T, 3120, 20);
            if (zPJpxWz(fjjWA4N)) {
                f15 = 250.0f;
            } else {
                f15 = 0.0f;
            }
            qwG7ExJZDWsfFRp6 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f15, androidx.compose.animation.core.JQAVH.uYRSwDm(700, 0, null, 6, null), 0.0f, "firstCardTranslationX", null, sFMiYaMK94T, 3120, 20);
            str = (String) CollectionsKt.getOrNull(placeHolderUrls, 0);
            str2 = (String) CollectionsKt.getOrNull(placeHolderUrls, 1);
            str3 = (String) CollectionsKt.getOrNull(placeHolderUrls, 2);
            androidx.compose.ui.JQAVH jqavhETQUrp3 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), null, false, 3, null);
            sFMiYaMK94T.rJCQt16(781889255);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.AL02fFI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.qLLw0g((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhETQUrp3, (Function1) objSgXstV3);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.aXYSYCVY(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a7);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR9 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(433226849);
            zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp6) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp4) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp5);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.VX4rr
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.q1ORKN(qwG7ExJZDWsfFRp6, qwG7ExJZDWsfFRp4, qwG7ExJZDWsfFRp5, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.VX4rr
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.q1ORKN(qwG7ExJZDWsfFRp6, qwG7ExJZDWsfFRp4, qwG7ExJZDWsfFRp5, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a8 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR9, (Function1) objSgXstV4);
            androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR10 = androidx.compose.ui.graphics.BcXKTU.Companion;
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI816 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR10, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294964445L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294832604L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294965455L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294766056L))}), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null);
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI817 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR10, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293314715L), 0.65f, 0.0f, 0.0f, 0.0f, 14, null)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293971113L), 0.5f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, null);
            String strAXYSYCVY13 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_title_key3, sFMiYaMK94T, 0);
            String strAXYSYCVY14 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_subtitle_key3, sFMiYaMK94T, 0);
            if (str3 == null) {
                str3 = "";
            }
            long jRjljd6i7 = fxz8mb.XR9Xco.rjljd6i(12);
            long jRjljd6i8 = fxz8mb.XR9Xco.rjljd6i(12);
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            long jRjljd6i9 = fxz8mb.XR9Xco.rjljd6i(11);
            RFQ3AA8 rfq3aa10 = RFQ3AA8.eszJ2B0a;
            dUI84(strAXYSYCVY13, strAXYSYCVY14, str3, bcXKTUDUI816, bcXKTUDUI817, jqavhEszJ2B0a8, jRjljd6i7, jRjljd6i8, jRjljd6i9, rfq3aa10.eszJ2B0a(), sFMiYaMK94T, 920153088, 0);
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI818 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR10, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292997373L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293194235L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292858877L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293454074L))}), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null);
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI819 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR10, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4289433823L), 0.65f, 0.0f, 0.0f, 0.0f, 14, null)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4288329699L), 0.5f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, null);
            String strAXYSYCVY15 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_title_key2, sFMiYaMK94T, 0);
            String strAXYSYCVY16 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_subtitle_key2, sFMiYaMK94T, 0);
            if (str2 == null) {
                str4 = "";
            } else {
                str4 = str2;
            }
            dUI84(strAXYSYCVY15, strAXYSYCVY16, str4, bcXKTUDUI818, bcXKTUDUI819, null, 0L, 0L, 0L, rfq3aa10.aXYSYCVY(), sFMiYaMK94T, 805334016, 480);
            sFMiYaMK94T.rJCQt16(433317086);
            zMTWLV2 = sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp2) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp) | sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp3);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZnYtB8l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.uTIfLNK0(qwG7ExJZDWsfFRp2, qwG7ExJZDWsfFRp, qwG7ExJZDWsfFRp3, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZnYtB8l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TPlO3.uTIfLNK0(qwG7ExJZDWsfFRp2, qwG7ExJZDWsfFRp, qwG7ExJZDWsfFRp3, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a9 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(mY3jR9, (Function1) objSgXstV5);
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI8110 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR10, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4291428282L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292673495L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292083675L)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4291231695L))}), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null);
            androidx.compose.ui.graphics.BcXKTU bcXKTUDUI8111 = androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR10, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4288467818L), 0.65f, 0.0f, 0.0f, 0.0f, 14, null)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4289787581L), 0.5f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, null);
            String strAXYSYCVY17 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_title_key1, sFMiYaMK94T, 0);
            String strAXYSYCVY18 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_card_subtitle_key1, sFMiYaMK94T, 0);
            if (str == null) {
                str5 = "";
            } else {
                str5 = str;
            }
            dUI84(strAXYSYCVY17, strAXYSYCVY18, str5, bcXKTUDUI8110, bcXKTUDUI8111, jqavhEszJ2B0a9, fxz8mb.XR9Xco.rjljd6i(12), fxz8mb.XR9Xco.rjljd6i(12), fxz8mb.XR9Xco.rjljd6i(11), rfq3aa10.eLbhX59K(), sFMiYaMK94T, 920153088, 0);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh6;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.DrXCNOo9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TPlO3.uYRSwDm(placeHolderUrls, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float rtsRj(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final Unit sMxPLer(androidx.compose.ui.JQAVH jqavh, long j10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        bsO5Vo(jqavh, j10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, QwG7ExJ qwG7ExJ3, JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.zDWsfFRp(60.0f);
        graphicsLayer.uTIfLNK0(rJCQt16(qwG7ExJ));
        graphicsLayer.rjljd6i(mTWLV(qwG7ExJ2));
        graphicsLayer.eLbhX59K(jAM6dcNA(qwG7ExJ3));
        graphicsLayer.zPJpxWz(0.85f);
        graphicsLayer.q1ORKN(0.85f);
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(ComposeList composeList, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        rjljd6i(composeList, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void yxejkub(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final boolean zPJpxWz(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }
}
