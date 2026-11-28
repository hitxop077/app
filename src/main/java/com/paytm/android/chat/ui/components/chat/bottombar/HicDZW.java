package com.paytm.android.chat.ui.components.chat.bottombar;

import androidx.compose.foundation.gestures.YcaGN;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.material3.PGzD6265;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.input.pointer.BgOcqi;
import androidx.compose.ui.input.pointer.RNKsLmd;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.compose.ui.text.QLaNltKD;
import androidx.compose.ui.text.ZTkvew3;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.view.PayButtonView;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PayButtonView.Type.values().length];
            try {
                iArr[PayButtonView.Type.SCAN_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PayButtonView.Type.SPLIT_PAY_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PayButtonView.Type.PAY_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PayButtonView.Type.INLINE_PAY_BUTTON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PayButtonView.Type.SPLIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PayButtonView.Type.PAY_BUTTON_BORDERED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PayButtonView.Type.NONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PayButtonView.Type.EBD_BUTTON.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PayButtonView.Type.SELF_TRANSFER_BUTTON.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $layoutResult;
        final /* synthetic */ Function0<Unit> $onUnblockClick;
        final /* synthetic */ androidx.compose.ui.text.LNd998w $text;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(FjjWA4N fjjWA4N, androidx.compose.ui.text.LNd998w lNd998w, Function0<Unit> function0, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$layoutResult = fjjWA4N;
            this.$text = lNd998w;
            this.$onUnblockClick = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(FjjWA4N fjjWA4N, androidx.compose.ui.text.LNd998w lNd998w, Function0 function0, fu36n3.W7Cnq5 w7Cnq5) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8;
            QLaNltKD qLaNltKD = (QLaNltKD) fjjWA4N.getValue();
            if (qLaNltKD != null && (rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) CollectionsKt.firstOrNull(lNd998w.rjljd6i(qLaNltKD.c1pvtY(w7Cnq5.bsO5Vo()), lNd998w.length()))) != null && Intrinsics.areEqual(rfq3aa8.dUI84(), "unblock")) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$layoutResult, this.$text, this.$onUnblockClick, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                RNKsLmd rNKsLmd = (RNKsLmd) this.L$0;
                final FjjWA4N fjjWA4N = this.$layoutResult;
                final androidx.compose.ui.text.LNd998w lNd998w = this.$text;
                final Function0<Unit> function0 = this.$onUnblockClick;
                Function1 function1 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return HicDZW.MY3jR.invokeSuspend$lambda$2(fjjWA4N, lNd998w, function0, (fu36n3.W7Cnq5) obj2);
                    }
                };
                this.label = 1;
                if (YcaGN.zPJpxWz(rNKsLmd, null, null, null, function1, this, 7, null) == coroutine_suspended) {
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

    public static final Unit mTWLV(Function0 function0, Function1 function1, boolean z10, boolean z11, Function0 function2, Function0 function3, Function0 function4, PayButtonView.Type cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        switch (AAnYcst.eszJ2B0a[cta.ordinal()]) {
            case 1:
                function0.invoke();
                break;
            case 2:
            case 3:
            case 4:
                function1.invoke(new Y2.VI3TfJlk.MY3jR("MessageListingBottomBar", new p643v2.RFQ3AA8(z10, z11)));
                break;
            case 5:
                function2.invoke();
                break;
            case 6:
            case 7:
                break;
            case 8:
                function3.invoke();
                break;
            case 9:
                function4.invoke();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(androidx.compose.ui.JQAVH jqavh, final androidx.compose.ui.text.LNd998w text, final Function0 onUnblockClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onUnblockClick, "onUnblockClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1740371795);
        int i13 = i11 & 1;
        if (i13 != 0) {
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
            i12 |= sFMiYaMK94T.mTWLV(text) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onUnblockClick) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1740371795, i12, -1, "com.paytm.android.chat.ui.components.chat.bottombar.BlockedUserBottomUI (ChatBottomBar.kt:110)");
            }
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            final FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralWeak, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(10), fxz8mb.GU39Hcg.qLLw0g(20)), "mlp-chat-blocked-user-bottom-container");
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            ZTkvew3 zTkvew3RtsRj = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
            long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-1746271574);
            boolean z10 = ((i12 & 112) == 32) | ((i12 & 896) == 256);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(fjjWA4N, text, onUnblockClick, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = BgOcqi.zDWsfFRp(mY3jR3, unit, (Function2) objSgXstV2);
            androidx.compose.ui.text.style.JQAVH jqavhOZ7qYn = androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a2);
            sFMiYaMK94T.rJCQt16(5004770);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.rjljd6i(fjjWA4N, (QLaNltKD) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            IvVqPzQ.eLbhX59K(text, jqavhZDWsfFRp, jEszJ2B0a, 0L, null, null, null, 0L, null, jqavhOZ7qYn, 0L, 0, false, 0, 0, null, (Function1) objSgXstV3, zTkvew3RtsRj, sFMiYa2, (i12 >> 3) & 14, 1572864, 65016);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh5;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HicDZW.zPJpxWz(jqavh3, text, onUnblockClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(Y2.VI3TfJlk it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0143  */
    /* JADX WARN: Code duplicated, block: B:104:0x0146  */
    /* JADX WARN: Code duplicated, block: B:108:0x014e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0153  */
    /* JADX WARN: Code duplicated, block: B:111:0x0159  */
    /* JADX WARN: Code duplicated, block: B:113:0x015f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0162  */
    /* JADX WARN: Code duplicated, block: B:118:0x0169  */
    /* JADX WARN: Code duplicated, block: B:120:0x016e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0174  */
    /* JADX WARN: Code duplicated, block: B:125:0x017b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0180  */
    /* JADX WARN: Code duplicated, block: B:130:0x018c  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01be  */
    /* JADX WARN: Code duplicated, block: B:146:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:148:0x01db  */
    /* JADX WARN: Code duplicated, block: B:150:0x01de  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:155:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:157:0x020b  */
    /* JADX WARN: Code duplicated, block: B:159:0x021a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0222  */
    /* JADX WARN: Code duplicated, block: B:165:0x0257  */
    /* JADX WARN: Code duplicated, block: B:168:0x0263  */
    /* JADX WARN: Code duplicated, block: B:169:0x0267  */
    /* JADX WARN: Code duplicated, block: B:172:0x0288  */
    /* JADX WARN: Code duplicated, block: B:174:0x0296  */
    /* JADX WARN: Code duplicated, block: B:177:0x0310  */
    /* JADX WARN: Code duplicated, block: B:180:0x031c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0320  */
    /* JADX WARN: Code duplicated, block: B:184:0x033f  */
    /* JADX WARN: Code duplicated, block: B:186:0x034d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0372  */
    /* JADX WARN: Code duplicated, block: B:190:0x0374  */
    /* JADX WARN: Code duplicated, block: B:193:0x037b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0384  */
    /* JADX WARN: Code duplicated, block: B:200:0x0391  */
    /* JADX WARN: Code duplicated, block: B:203:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:207:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:78:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x010f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0112  */
    /* JADX WARN: Code duplicated, block: B:87:0x011b  */
    /* JADX WARN: Code duplicated, block: B:88:0x011e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0122  */
    /* JADX WARN: Code duplicated, block: B:92:0x0128  */
    /* JADX WARN: Code duplicated, block: B:93:0x012b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0132  */
    /* JADX WARN: Code duplicated, block: B:99:0x0137  */
    public static final void qLLw0g(PayButtonView.Type type, PayButtonView.MY3jR mY3jR, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final Function0 onSplitClick, final Function0 onScanClick, Function1 function1, Function0 function0, Function0 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        boolean z14;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Function1 function3;
        int i21;
        int i22;
        Function0 function4;
        int i23;
        int i24;
        int i25;
        int i26;
        PayButtonView.Type type2;
        PayButtonView.MY3jR mY3jR2;
        Function1 function5;
        final Function0 function6;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function1 function7;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        boolean z15;
        boolean z16;
        Object objSgXstV;
        final Function1 function8;
        final Function0 function9;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function1 function10;
        final Function0 function11;
        final Function0 function12;
        final PayButtonView.Type type3;
        final PayButtonView.MY3jR mY3jR3;
        Object objSgXstV2;
        Object objSgXstV3;
        Object objSgXstV4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(onSplitClick, "onSplitClick");
        Intrinsics.checkNotNullParameter(onScanClick, "onScanClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1173673508);
        int i27 = i12 & 1;
        if (i27 != 0) {
            i14 = i10 | 6;
            i13 = 100663296;
        } else if ((i10 & 6) == 0) {
            i13 = 100663296;
            i14 = i10 | (sFMiYaMK94T.n84TFkA9(type == null ? -1 : type.ordinal()) ? 4 : 2);
        } else {
            i13 = 100663296;
            i14 = i10;
        }
        int i28 = i12 & 2;
        if (i28 != 0) {
            i15 = i14 | 48;
        } else {
            if ((i10 & 48) == 0) {
                i14 |= sFMiYaMK94T.n84TFkA9(mY3jR != null ? mY3jR.ordinal() : -1) ? 32 : 16;
            }
            i15 = i14;
        }
        if ((i12 & 4) != 0) {
            i15 |= 384;
            z14 = z10;
        } else if ((i10 & 384) == 0) {
            z14 = z10;
            i15 |= sFMiYaMK94T.rtsRj(z14) ? 256 : 128;
        } else {
            z14 = z10;
        }
        if ((i12 & 8) == 0) {
            if ((i10 & 3072) == 0) {
                i15 |= sFMiYaMK94T.rtsRj(z11) ? EmiUtil.EMI_PLAN_REQUEST_CODE : 1024;
            }
            if ((i12 & 16) != 0) {
                if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i15 |= i16;
                }
                if ((i12 & 32) != 0) {
                    i15 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.rtsRj(z13)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i15 |= i17;
                }
                if ((i12 & 64) != 0) {
                    i15 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(onSplitClick)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i15 |= i18;
                }
                if ((128 & i12) != 0) {
                    i15 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(onScanClick)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i15 |= i19;
                }
                i20 = i12 & 256;
                if (i20 != 0) {
                    if ((i10 & i13) == 0) {
                        function3 = function1;
                        if (sFMiYaMK94T.aNB31q(function3)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i15 |= i21;
                    }
                    i22 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                    if (i22 != 0) {
                        i15 |= 805306368;
                        function4 = function0;
                    } else {
                        function4 = function0;
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function4)) {
                                i23 = 536870912;
                            } else {
                                i23 = 268435456;
                            }
                            i15 |= i23;
                        }
                    }
                    i24 = 1024 & i12;
                    if (i24 != 0) {
                        if ((i11 & 6) == 0) {
                            i26 = i11 | (sFMiYaMK94T.aNB31q(function2) ? 4 : 2);
                        } else {
                            i25 = i11;
                        }
                        if ((i15 & 306783379) != 306783378 && (i25 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
                            sFMiYaMK94T.qLLw0g();
                            type3 = type;
                            mY3jR3 = mY3jR;
                            function12 = function2;
                            function11 = function4;
                            function10 = function3;
                            sFMiYa2 = sFMiYaMK94T;
                        } else {
                            if (i27 != 0) {
                                type2 = PayButtonView.Type.PAY_BUTTON;
                            } else {
                                type2 = type;
                            }
                            if (i28 != 0) {
                                mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                            } else {
                                mY3jR2 = mY3jR;
                            }
                            if (i20 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV4 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV4);
                                }
                                function5 = (Function1) objSgXstV4;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function5 = function3;
                            }
                            if (i22 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV3 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return HicDZW.uYRSwDm();
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV3);
                                }
                                function4 = (Function0) objSgXstV3;
                                sFMiYaMK94T.uYRSwDm();
                            }
                            if (i24 != 0) {
                                sFMiYaMK94T.rJCQt16(1849434622);
                                objSgXstV2 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return HicDZW.yxejkub();
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV2);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                function6 = (Function0) objSgXstV2;
                            } else {
                                function6 = function2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                            }
                            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
                            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            function0EszJ2B0a = mY3jR6.eszJ2B0a();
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
                            function7 = function5;
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR6.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR6.dUI84());
                            function2AXYSYCVY = mY3jR6.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR6.osx7Pl0E());
                            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                            PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                            androidx.compose.ui.JQAVH jqavhAXYSYCVY = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR4, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR5.ivfTYNl(), false);
                            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
                            function0EszJ2B0a2 = mY3jR6.eszJ2B0a();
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
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR6.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR6.dUI84());
                            function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
                            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR6.osx7Pl0E());
                            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                            sFMiYaMK94T.rJCQt16(-1633490746);
                            if ((57344 & i15) == 16384) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            z16 = z15 | ((i15 & 7168) == 2048);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (!z16 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                function8 = function7;
                                function9 = function4;
                                Function1 function13 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(function13);
                                objSgXstV = function13;
                            } else {
                                function8 = function7;
                                function9 = function4;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i29 = i15 >> 6;
                            int i30 = i15 << 3;
                            PayButtonView.Type type4 = type2;
                            PayButtonView.MY3jR mY3jR7 = mY3jR2;
                            JmXmcSi.osx7Pl0E(z14, type4, mY3jR7, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i29 & 14) | 1769472 | (i30 & 112) | (i30 & 896) | (i29 & 7168), 144);
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.dUI84();
                            sFMiYa2.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            function10 = function8;
                            function11 = function9;
                            function12 = function6;
                            type3 = type4;
                            mY3jR3 = mY3jR7;
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i26 = i11 | 6;
                    i25 = i26;
                    if ((i15 & 306783379) != 306783378) {
                        if (i27 != 0) {
                            type2 = PayButtonView.Type.PAY_BUTTON;
                        } else {
                            type2 = type;
                        }
                        if (i28 != 0) {
                            mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                        } else {
                            mY3jR2 = mY3jR;
                        }
                        if (i20 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            function5 = (Function1) objSgXstV4;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function5 = function3;
                        }
                        if (i22 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.uYRSwDm();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            function4 = (Function0) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.yxejkub();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function6 = (Function0) objSgXstV2;
                        } else {
                            function6 = function2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR9.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR8);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR10.eszJ2B0a();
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
                        function7 = function5;
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR10.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR10.dUI84());
                        function2AXYSYCVY = mY3jR10.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR10.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR8, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                        UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR9.ivfTYNl(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY2);
                        function0EszJ2B0a2 = mY3jR10.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR10.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR10.dUI84());
                        function2AXYSYCVY2 = mY3jR10.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR10.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        if ((57344 & i15) == 16384) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | ((i15 & 7168) == 2048);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            function8 = function7;
                            function9 = function4;
                            Function1 function14 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function14);
                            objSgXstV = function14;
                        } else {
                            function8 = function7;
                            function9 = function4;
                            Function1 function15 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function15);
                            objSgXstV = function15;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i210 = i15 >> 6;
                        int i31 = i15 << 3;
                        PayButtonView.Type type5 = type2;
                        PayButtonView.MY3jR mY3jR11 = mY3jR2;
                        JmXmcSi.osx7Pl0E(z14, type5, mY3jR11, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i210 & 14) | 1769472 | (i31 & 112) | (i31 & 896) | (i210 & 7168), 144);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function10 = function8;
                        function11 = function9;
                        function12 = function6;
                        type3 = type5;
                        mY3jR3 = mY3jR11;
                    } else {
                        if (i27 != 0) {
                            type2 = PayButtonView.Type.PAY_BUTTON;
                        } else {
                            type2 = type;
                        }
                        if (i28 != 0) {
                            mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                        } else {
                            mY3jR2 = mY3jR;
                        }
                        if (i20 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            function5 = (Function1) objSgXstV4;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function5 = function3;
                        }
                        if (i22 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.uYRSwDm();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            function4 = (Function0) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.yxejkub();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function6 = (Function0) objSgXstV2;
                        } else {
                            function6 = function2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR12 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR13 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR13.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR12);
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
                        function7 = function5;
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR14.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR14.dUI84());
                        function2AXYSYCVY = mY3jR14.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR14.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY3 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR12, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                        UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR13.ivfTYNl(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY3);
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR14.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR14.dUI84());
                        function2AXYSYCVY2 = mY3jR14.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR14.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        if ((57344 & i15) == 16384) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | ((i15 & 7168) == 2048);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            function8 = function7;
                            function9 = function4;
                            Function1 function16 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function16);
                            objSgXstV = function16;
                        } else {
                            function8 = function7;
                            function9 = function4;
                            Function1 function17 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function17);
                            objSgXstV = function17;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i211 = i15 >> 6;
                        int i32 = i15 << 3;
                        PayButtonView.Type type6 = type2;
                        PayButtonView.MY3jR mY3jR15 = mY3jR2;
                        JmXmcSi.osx7Pl0E(z14, type6, mY3jR15, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i211 & 14) | 1769472 | (i32 & 112) | (i32 & 896) | (i211 & 7168), 144);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function10 = function8;
                        function11 = function9;
                        function12 = function6;
                        type3 = type6;
                        mY3jR3 = mY3jR15;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i15 |= i13;
                function3 = function1;
                i22 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i22 != 0) {
                    i15 |= 805306368;
                    function4 = function0;
                } else {
                    function4 = function0;
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function4)) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i15 |= i23;
                    }
                }
                i24 = 1024 & i12;
                if (i24 != 0) {
                    if ((i11 & 6) == 0) {
                        i26 = i11 | (sFMiYaMK94T.aNB31q(function2) ? 4 : 2);
                    } else {
                        i25 = i11;
                    }
                    if ((i15 & 306783379) != 306783378) {
                        if (i27 != 0) {
                            type2 = PayButtonView.Type.PAY_BUTTON;
                        } else {
                            type2 = type;
                        }
                        if (i28 != 0) {
                            mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                        } else {
                            mY3jR2 = mY3jR;
                        }
                        if (i20 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            function5 = (Function1) objSgXstV4;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function5 = function3;
                        }
                        if (i22 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.uYRSwDm();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            function4 = (Function0) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.yxejkub();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function6 = (Function0) objSgXstV2;
                        } else {
                            function6 = function2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR17 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn4, mY3jR17.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR16);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR18 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR18.eszJ2B0a();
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
                        function7 = function5;
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR18.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR18.dUI84());
                        function2AXYSYCVY = mY3jR18.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR18.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY4 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR16, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                        UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR17.ivfTYNl(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY4);
                        function0EszJ2B0a2 = mY3jR18.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn4, mY3jR18.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR18.dUI84());
                        function2AXYSYCVY2 = mY3jR18.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR18.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        if ((57344 & i15) == 16384) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | ((i15 & 7168) == 2048);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            function8 = function7;
                            function9 = function4;
                            Function1 function18 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function18);
                            objSgXstV = function18;
                        } else {
                            function8 = function7;
                            function9 = function4;
                            Function1 function19 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function19);
                            objSgXstV = function19;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i212 = i15 >> 6;
                        int i33 = i15 << 3;
                        PayButtonView.Type type7 = type2;
                        PayButtonView.MY3jR mY3jR19 = mY3jR2;
                        JmXmcSi.osx7Pl0E(z14, type7, mY3jR19, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i212 & 14) | 1769472 | (i33 & 112) | (i33 & 896) | (i212 & 7168), 144);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function10 = function8;
                        function11 = function9;
                        function12 = function6;
                        type3 = type7;
                        mY3jR3 = mY3jR19;
                    } else {
                        if (i27 != 0) {
                            type2 = PayButtonView.Type.PAY_BUTTON;
                        } else {
                            type2 = type;
                        }
                        if (i28 != 0) {
                            mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                        } else {
                            mY3jR2 = mY3jR;
                        }
                        if (i20 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            function5 = (Function1) objSgXstV4;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function5 = function3;
                        }
                        if (i22 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.uYRSwDm();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            function4 = (Function0) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.yxejkub();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function6 = (Function0) objSgXstV2;
                        } else {
                            function6 = function2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn5, mY3jR111.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR110);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR112.eszJ2B0a();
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
                        function7 = function5;
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR112.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR112.dUI84());
                        function2AXYSYCVY = mY3jR112.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR112.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY5 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR110, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                        UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111.ivfTYNl(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY5);
                        function0EszJ2B0a2 = mY3jR112.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn5, mY3jR112.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR112.dUI84());
                        function2AXYSYCVY2 = mY3jR112.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR112.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        if ((57344 & i15) == 16384) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | ((i15 & 7168) == 2048);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            function8 = function7;
                            function9 = function4;
                            Function1 function110 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function110);
                            objSgXstV = function110;
                        } else {
                            function8 = function7;
                            function9 = function4;
                            Function1 function111 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function111);
                            objSgXstV = function111;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i213 = i15 >> 6;
                        int i34 = i15 << 3;
                        PayButtonView.Type type8 = type2;
                        PayButtonView.MY3jR mY3jR113 = mY3jR2;
                        JmXmcSi.osx7Pl0E(z14, type8, mY3jR113, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i213 & 14) | 1769472 | (i34 & 112) | (i34 & 896) | (i213 & 7168), 144);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function10 = function8;
                        function11 = function9;
                        function12 = function6;
                        type3 = type8;
                        mY3jR3 = mY3jR113;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i26 = i11 | 6;
                i25 = i26;
                if ((i15 & 306783379) != 306783378) {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn6, mY3jR115.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR114);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR116.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR116.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR116.dUI84());
                    function2AXYSYCVY = mY3jR116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR116.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY6 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR114, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR115.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY6);
                    function0EszJ2B0a2 = mY3jR116.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn6, mY3jR116.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR116.dUI84());
                    function2AXYSYCVY2 = mY3jR116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E12, mY3jR116.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function112 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function112);
                        objSgXstV = function112;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function113 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function113);
                        objSgXstV = function113;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i214 = i15 >> 6;
                    int i35 = i15 << 3;
                    PayButtonView.Type type9 = type2;
                    PayButtonView.MY3jR mY3jR117 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type9, mY3jR117, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i214 & 14) | 1769472 | (i35 & 112) | (i35 & 896) | (i214 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type9;
                    mY3jR3 = mY3jR117;
                } else {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn7, mY3jR119.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR118);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1110.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR1110.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR1110.dUI84());
                    function2AXYSYCVY = mY3jR1110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR1110.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY7 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR118, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR119.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY7);
                    function0EszJ2B0a2 = mY3jR1110.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn7, mY3jR1110.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR1110.dUI84());
                    function2AXYSYCVY2 = mY3jR1110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR1110.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function114 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function114);
                        objSgXstV = function114;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function115 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function115);
                        objSgXstV = function115;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i215 = i15 >> 6;
                    int i36 = i15 << 3;
                    PayButtonView.Type type10 = type2;
                    PayButtonView.MY3jR mY3jR1111 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type10, mY3jR1111, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i215 & 14) | 1769472 | (i36 & 112) | (i36 & 896) | (i215 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type10;
                    mY3jR3 = mY3jR1111;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 24576;
            if ((i12 & 32) != 0) {
                i15 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.rtsRj(z13)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i15 |= i17;
            }
            if ((i12 & 64) != 0) {
                i15 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(onSplitClick)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i15 |= i18;
            }
            if ((128 & i12) != 0) {
                i15 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(onScanClick)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i15 |= i19;
            }
            i20 = i12 & 256;
            if (i20 != 0) {
                if ((i10 & i13) == 0) {
                    function3 = function1;
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i15 |= i21;
                }
                i22 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i22 != 0) {
                    i15 |= 805306368;
                    function4 = function0;
                } else {
                    function4 = function0;
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function4)) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i15 |= i23;
                    }
                }
                i24 = 1024 & i12;
                if (i24 != 0) {
                    if ((i11 & 6) == 0) {
                        i26 = i11 | (sFMiYaMK94T.aNB31q(function2) ? 4 : 2);
                    } else {
                        i25 = i11;
                    }
                    if ((i15 & 306783379) != 306783378) {
                        if (i27 != 0) {
                            type2 = PayButtonView.Type.PAY_BUTTON;
                        } else {
                            type2 = type;
                        }
                        if (i28 != 0) {
                            mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                        } else {
                            mY3jR2 = mY3jR;
                        }
                        if (i20 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            function5 = (Function1) objSgXstV4;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function5 = function3;
                        }
                        if (i22 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.uYRSwDm();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            function4 = (Function0) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.yxejkub();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function6 = (Function0) objSgXstV2;
                        } else {
                            function6 = function2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR1112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn8 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdEszJ2B0a8 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn8, mY3jR1113.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR1112);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR1114.eszJ2B0a();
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
                        function7 = function5;
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a8, mY3jR1114.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR1114.dUI84());
                        function2AXYSYCVY = mY3jR1114.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E15, mY3jR1114.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt13 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY8 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR1112, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                        UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1113.ivfTYNl(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY8);
                        function0EszJ2B0a2 = mY3jR1114.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn8, mY3jR1114.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp16, mY3jR1114.dUI84());
                        function2AXYSYCVY2 = mY3jR1114.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E16, mY3jR1114.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS8 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        if ((57344 & i15) == 16384) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | ((i15 & 7168) == 2048);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            function8 = function7;
                            function9 = function4;
                            Function1 function116 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function116);
                            objSgXstV = function116;
                        } else {
                            function8 = function7;
                            function9 = function4;
                            Function1 function117 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function117);
                            objSgXstV = function117;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i216 = i15 >> 6;
                        int i37 = i15 << 3;
                        PayButtonView.Type type11 = type2;
                        PayButtonView.MY3jR mY3jR1115 = mY3jR2;
                        JmXmcSi.osx7Pl0E(z14, type11, mY3jR1115, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i216 & 14) | 1769472 | (i37 & 112) | (i37 & 896) | (i216 & 7168), 144);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function10 = function8;
                        function11 = function9;
                        function12 = function6;
                        type3 = type11;
                        mY3jR3 = mY3jR1115;
                    } else {
                        if (i27 != 0) {
                            type2 = PayButtonView.Type.PAY_BUTTON;
                        } else {
                            type2 = type;
                        }
                        if (i28 != 0) {
                            mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                        } else {
                            mY3jR2 = mY3jR;
                        }
                        if (i20 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            function5 = (Function1) objSgXstV4;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function5 = function3;
                        }
                        if (i22 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.uYRSwDm();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            function4 = (Function0) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.yxejkub();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function6 = (Function0) objSgXstV2;
                        } else {
                            function6 = function2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR1116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn9 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdEszJ2B0a9 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn9, mY3jR1117.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR1116);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR1118.eszJ2B0a();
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
                        function7 = function5;
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a9, mY3jR1118.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp17, mY3jR1118.dUI84());
                        function2AXYSYCVY = mY3jR1118.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E17, mY3jR1118.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt14 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY9 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR1116, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                        UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1117.ivfTYNl(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY9);
                        function0EszJ2B0a2 = mY3jR1118.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn9, mY3jR1118.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp18, mY3jR1118.dUI84());
                        function2AXYSYCVY2 = mY3jR1118.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E18, mY3jR1118.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS9 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        if ((57344 & i15) == 16384) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | ((i15 & 7168) == 2048);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            function8 = function7;
                            function9 = function4;
                            Function1 function118 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function118);
                            objSgXstV = function118;
                        } else {
                            function8 = function7;
                            function9 = function4;
                            Function1 function119 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function119);
                            objSgXstV = function119;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i217 = i15 >> 6;
                        int i38 = i15 << 3;
                        PayButtonView.Type type12 = type2;
                        PayButtonView.MY3jR mY3jR1119 = mY3jR2;
                        JmXmcSi.osx7Pl0E(z14, type12, mY3jR1119, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i217 & 14) | 1769472 | (i38 & 112) | (i38 & 896) | (i217 & 7168), 144);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function10 = function8;
                        function11 = function9;
                        function12 = function6;
                        type3 = type12;
                        mY3jR3 = mY3jR1119;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i26 = i11 | 6;
                i25 = i26;
                if ((i15 & 306783379) != 306783378) {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn10 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a10 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn10, mY3jR11111.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11110);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11112.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a10, mY3jR11112.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR11112.dUI84());
                    function2AXYSYCVY = mY3jR11112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E19, mY3jR11112.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt15 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY10 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR11110, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY10);
                    function0EszJ2B0a2 = mY3jR11112.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn10, mY3jR11112.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp110, mY3jR11112.dUI84());
                    function2AXYSYCVY2 = mY3jR11112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E110, mY3jR11112.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS10 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function1110 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function1110);
                        objSgXstV = function1110;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function1111 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function1111);
                        objSgXstV = function1111;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i218 = i15 >> 6;
                    int i39 = i15 << 3;
                    PayButtonView.Type type13 = type2;
                    PayButtonView.MY3jR mY3jR11113 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type13, mY3jR11113, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i218 & 14) | 1769472 | (i39 & 112) | (i39 & 896) | (i218 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type13;
                    mY3jR3 = mY3jR11113;
                } else {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn11 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a11 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn11, mY3jR11115.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11114);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11116.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a11, mY3jR11116.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111, mY3jR11116.dUI84());
                    function2AXYSYCVY = mY3jR11116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111, mY3jR11116.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt16 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY11 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR11114, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11115.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp112 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY11);
                    function0EszJ2B0a2 = mY3jR11116.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn11, mY3jR11116.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp112, mY3jR11116.dUI84());
                    function2AXYSYCVY2 = mY3jR11116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E112, mY3jR11116.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS11 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function1112 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function1112);
                        objSgXstV = function1112;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function1113 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function1113);
                        objSgXstV = function1113;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i219 = i15 >> 6;
                    int i310 = i15 << 3;
                    PayButtonView.Type type14 = type2;
                    PayButtonView.MY3jR mY3jR11117 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type14, mY3jR11117, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i219 & 14) | 1769472 | (i310 & 112) | (i310 & 896) | (i219 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type14;
                    mY3jR3 = mY3jR11117;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= i13;
            function3 = function1;
            i22 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i22 != 0) {
                i15 |= 805306368;
                function4 = function0;
            } else {
                function4 = function0;
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function4)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i15 |= i23;
                }
            }
            i24 = 1024 & i12;
            if (i24 != 0) {
                if ((i11 & 6) == 0) {
                    i26 = i11 | (sFMiYaMK94T.aNB31q(function2) ? 4 : 2);
                } else {
                    i25 = i11;
                }
                if ((i15 & 306783379) != 306783378) {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn12 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a12 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn12, mY3jR11119.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp113 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11118);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111110.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a12, mY3jR111110.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp113, mY3jR111110.dUI84());
                    function2AXYSYCVY = mY3jR111110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E113, mY3jR111110.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt17 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY12 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR11118, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11119.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp114 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY12);
                    function0EszJ2B0a2 = mY3jR111110.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn12, mY3jR111110.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp114, mY3jR111110.dUI84());
                    function2AXYSYCVY2 = mY3jR111110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E114, mY3jR111110.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS12 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function1114 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function1114);
                        objSgXstV = function1114;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function1115 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function1115);
                        objSgXstV = function1115;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i2110 = i15 >> 6;
                    int i311 = i15 << 3;
                    PayButtonView.Type type15 = type2;
                    PayButtonView.MY3jR mY3jR111111 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type15, mY3jR111111, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i2110 & 14) | 1769472 | (i311 & 112) | (i311 & 896) | (i2110 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type15;
                    mY3jR3 = mY3jR111111;
                } else {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR111112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn13 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a13 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn13, mY3jR111113.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp115 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR111112);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111114.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a13, mY3jR111114.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp115, mY3jR111114.dUI84());
                    function2AXYSYCVY = mY3jR111114.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E115, mY3jR111114.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt18 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY13 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR111112, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111113.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp116 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY13);
                    function0EszJ2B0a2 = mY3jR111114.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn13, mY3jR111114.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp116, mY3jR111114.dUI84());
                    function2AXYSYCVY2 = mY3jR111114.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E116, mY3jR111114.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS13 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function1116 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function1116);
                        objSgXstV = function1116;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function1117 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function1117);
                        objSgXstV = function1117;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i2111 = i15 >> 6;
                    int i312 = i15 << 3;
                    PayButtonView.Type type16 = type2;
                    PayButtonView.MY3jR mY3jR111115 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type16, mY3jR111115, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i2111 & 14) | 1769472 | (i312 & 112) | (i312 & 896) | (i2111 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type16;
                    mY3jR3 = mY3jR111115;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i26 = i11 | 6;
            i25 = i26;
            if ((i15 & 306783379) != 306783378) {
                if (i27 != 0) {
                    type2 = PayButtonView.Type.PAY_BUTTON;
                } else {
                    type2 = type;
                }
                if (i28 != 0) {
                    mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                } else {
                    mY3jR2 = mY3jR;
                }
                if (i20 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    function5 = (Function1) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.uYRSwDm();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function4 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.yxejkub();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function6 = (Function0) objSgXstV2;
                } else {
                    function6 = function2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR111116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn14 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a14 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn14, mY3jR111117.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp117 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR111116);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111118.eszJ2B0a();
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
                function7 = function5;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a14, mY3jR111118.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp117, mY3jR111118.dUI84());
                function2AXYSYCVY = mY3jR111118.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E117, mY3jR111118.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt19 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                androidx.compose.ui.JQAVH jqavhAXYSYCVY14 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR111116, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111117.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp118 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY14);
                function0EszJ2B0a2 = mY3jR111118.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn14, mY3jR111118.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp118, mY3jR111118.dUI84());
                function2AXYSYCVY2 = mY3jR111118.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E118, mY3jR111118.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS14 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1633490746);
                if ((57344 & i15) == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i15 & 7168) == 2048);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z16) {
                    function8 = function7;
                    function9 = function4;
                    Function1 function1118 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function1118);
                    objSgXstV = function1118;
                } else {
                    function8 = function7;
                    function9 = function4;
                    Function1 function1119 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function1119);
                    objSgXstV = function1119;
                }
                sFMiYaMK94T.uYRSwDm();
                int i2112 = i15 >> 6;
                int i313 = i15 << 3;
                PayButtonView.Type type17 = type2;
                PayButtonView.MY3jR mY3jR111119 = mY3jR2;
                JmXmcSi.osx7Pl0E(z14, type17, mY3jR111119, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i2112 & 14) | 1769472 | (i313 & 112) | (i313 & 896) | (i2112 & 7168), 144);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function10 = function8;
                function11 = function9;
                function12 = function6;
                type3 = type17;
                mY3jR3 = mY3jR111119;
            } else {
                if (i27 != 0) {
                    type2 = PayButtonView.Type.PAY_BUTTON;
                } else {
                    type2 = type;
                }
                if (i28 != 0) {
                    mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                } else {
                    mY3jR2 = mY3jR;
                }
                if (i20 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    function5 = (Function1) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.uYRSwDm();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function4 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.yxejkub();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function6 = (Function0) objSgXstV2;
                } else {
                    function6 = function2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR1111110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn15 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a15 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn15, mY3jR1111111.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp119 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR1111110);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1111112.eszJ2B0a();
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
                function7 = function5;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a15, mY3jR1111112.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp119, mY3jR1111112.dUI84());
                function2AXYSYCVY = mY3jR1111112.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E119, mY3jR1111112.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt110 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                androidx.compose.ui.JQAVH jqavhAXYSYCVY15 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR1111110, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                UvR31Td uvR31TdOZ7qYn15 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111111.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp1110 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY15);
                function0EszJ2B0a2 = mY3jR1111112.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn15, mY3jR1111112.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1110, mY3jR1111112.dUI84());
                function2AXYSYCVY2 = mY3jR1111112.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1110, mY3jR1111112.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS15 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1633490746);
                if ((57344 & i15) == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i15 & 7168) == 2048);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z16) {
                    function8 = function7;
                    function9 = function4;
                    Function1 function11110 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function11110);
                    objSgXstV = function11110;
                } else {
                    function8 = function7;
                    function9 = function4;
                    Function1 function11111 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function11111);
                    objSgXstV = function11111;
                }
                sFMiYaMK94T.uYRSwDm();
                int i2113 = i15 >> 6;
                int i314 = i15 << 3;
                PayButtonView.Type type18 = type2;
                PayButtonView.MY3jR mY3jR1111113 = mY3jR2;
                JmXmcSi.osx7Pl0E(z14, type18, mY3jR1111113, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i2113 & 14) | 1769472 | (i314 & 112) | (i314 & 896) | (i2113 & 7168), 144);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function10 = function8;
                function11 = function9;
                function12 = function6;
                type3 = type18;
                mY3jR3 = mY3jR1111113;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 3072;
        if ((i12 & 16) != 0) {
            if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.rtsRj(z12)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i15 |= i16;
            }
            if ((i12 & 32) != 0) {
                i15 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.rtsRj(z13)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i15 |= i17;
            }
            if ((i12 & 64) != 0) {
                i15 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(onSplitClick)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i15 |= i18;
            }
            if ((128 & i12) != 0) {
                i15 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(onScanClick)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i15 |= i19;
            }
            i20 = i12 & 256;
            if (i20 != 0) {
                if ((i10 & i13) == 0) {
                    function3 = function1;
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i15 |= i21;
                }
                i22 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i22 != 0) {
                    i15 |= 805306368;
                    function4 = function0;
                } else {
                    function4 = function0;
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function4)) {
                            i23 = 536870912;
                        } else {
                            i23 = 268435456;
                        }
                        i15 |= i23;
                    }
                }
                i24 = 1024 & i12;
                if (i24 != 0) {
                    if ((i11 & 6) == 0) {
                        i26 = i11 | (sFMiYaMK94T.aNB31q(function2) ? 4 : 2);
                    } else {
                        i25 = i11;
                    }
                    if ((i15 & 306783379) != 306783378) {
                        if (i27 != 0) {
                            type2 = PayButtonView.Type.PAY_BUTTON;
                        } else {
                            type2 = type;
                        }
                        if (i28 != 0) {
                            mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                        } else {
                            mY3jR2 = mY3jR;
                        }
                        if (i20 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            function5 = (Function1) objSgXstV4;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function5 = function3;
                        }
                        if (i22 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.uYRSwDm();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            function4 = (Function0) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.yxejkub();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function6 = (Function0) objSgXstV2;
                        } else {
                            function6 = function2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR1111114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn16 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdEszJ2B0a16 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn16, mY3jR1111115.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp1111 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR1111114);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR1111116.eszJ2B0a();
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
                        function7 = function5;
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a16, mY3jR1111116.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1111, mY3jR1111116.dUI84());
                        function2AXYSYCVY = mY3jR1111116.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111, mY3jR1111116.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt111 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY16 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR1111114, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                        UvR31Td uvR31TdOZ7qYn16 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111115.ivfTYNl(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp1112 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E1112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY16);
                        function0EszJ2B0a2 = mY3jR1111116.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn16, mY3jR1111116.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1112, mY3jR1111116.dUI84());
                        function2AXYSYCVY2 = mY3jR1111116.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1112, mY3jR1111116.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS16 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        if ((57344 & i15) == 16384) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | ((i15 & 7168) == 2048);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            function8 = function7;
                            function9 = function4;
                            Function1 function11112 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function11112);
                            objSgXstV = function11112;
                        } else {
                            function8 = function7;
                            function9 = function4;
                            Function1 function11113 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function11113);
                            objSgXstV = function11113;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i2114 = i15 >> 6;
                        int i315 = i15 << 3;
                        PayButtonView.Type type19 = type2;
                        PayButtonView.MY3jR mY3jR1111117 = mY3jR2;
                        JmXmcSi.osx7Pl0E(z14, type19, mY3jR1111117, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i2114 & 14) | 1769472 | (i315 & 112) | (i315 & 896) | (i2114 & 7168), 144);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function10 = function8;
                        function11 = function9;
                        function12 = function6;
                        type3 = type19;
                        mY3jR3 = mY3jR1111117;
                    } else {
                        if (i27 != 0) {
                            type2 = PayButtonView.Type.PAY_BUTTON;
                        } else {
                            type2 = type;
                        }
                        if (i28 != 0) {
                            mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                        } else {
                            mY3jR2 = mY3jR;
                        }
                        if (i20 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            function5 = (Function1) objSgXstV4;
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            function5 = function3;
                        }
                        if (i22 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.uYRSwDm();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            function4 = (Function0) objSgXstV3;
                            sFMiYaMK94T.uYRSwDm();
                        }
                        if (i24 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HicDZW.yxejkub();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function6 = (Function0) objSgXstV2;
                        } else {
                            function6 = function2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                        }
                        androidx.compose.ui.JQAVH.MY3jR mY3jR1111118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn17 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdEszJ2B0a17 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn17, mY3jR1111119.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp1113 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E1113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR1111118);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR11111110.eszJ2B0a();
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
                        function7 = function5;
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a17, mY3jR11111110.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1113, mY3jR11111110.dUI84());
                        function2AXYSYCVY = mY3jR11111110.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1113, mY3jR11111110.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt112 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY17 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR1111118, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                        UvR31Td uvR31TdOZ7qYn17 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111119.ivfTYNl(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp1114 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E1114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY17);
                        function0EszJ2B0a2 = mY3jR11111110.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn17, mY3jR11111110.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1114, mY3jR11111110.dUI84());
                        function2AXYSYCVY2 = mY3jR11111110.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1114, mY3jR11111110.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS17 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        if ((57344 & i15) == 16384) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | ((i15 & 7168) == 2048);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z16) {
                            function8 = function7;
                            function9 = function4;
                            Function1 function11114 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function11114);
                            objSgXstV = function11114;
                        } else {
                            function8 = function7;
                            function9 = function4;
                            Function1 function11115 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(function11115);
                            objSgXstV = function11115;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i2115 = i15 >> 6;
                        int i316 = i15 << 3;
                        PayButtonView.Type type110 = type2;
                        PayButtonView.MY3jR mY3jR11111111 = mY3jR2;
                        JmXmcSi.osx7Pl0E(z14, type110, mY3jR11111111, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i2115 & 14) | 1769472 | (i316 & 112) | (i316 & 896) | (i2115 & 7168), 144);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function10 = function8;
                        function11 = function9;
                        function12 = function6;
                        type3 = type110;
                        mY3jR3 = mY3jR11111111;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i26 = i11 | 6;
                i25 = i26;
                if ((i15 & 306783379) != 306783378) {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11111112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn18 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a18 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn18, mY3jR11111113.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp1115 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11111112);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11111114.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a18, mY3jR11111114.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1115, mY3jR11111114.dUI84());
                    function2AXYSYCVY = mY3jR11111114.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1115, mY3jR11111114.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt113 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY18 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR11111112, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn18 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111113.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp1116 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY18);
                    function0EszJ2B0a2 = mY3jR11111114.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn18, mY3jR11111114.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1116, mY3jR11111114.dUI84());
                    function2AXYSYCVY2 = mY3jR11111114.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1116, mY3jR11111114.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS18 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function11116 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function11116);
                        objSgXstV = function11116;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function11117 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function11117);
                        objSgXstV = function11117;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i2116 = i15 >> 6;
                    int i317 = i15 << 3;
                    PayButtonView.Type type111 = type2;
                    PayButtonView.MY3jR mY3jR11111115 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type111, mY3jR11111115, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i2116 & 14) | 1769472 | (i317 & 112) | (i317 & 896) | (i2116 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type111;
                    mY3jR3 = mY3jR11111115;
                } else {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11111116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn19 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a19 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn19, mY3jR11111117.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp1117 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11111116);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11111118.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a19, mY3jR11111118.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1117, mY3jR11111118.dUI84());
                    function2AXYSYCVY = mY3jR11111118.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1117, mY3jR11111118.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt114 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY19 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR11111116, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn19 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111117.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp1118 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY19);
                    function0EszJ2B0a2 = mY3jR11111118.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn19, mY3jR11111118.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1118, mY3jR11111118.dUI84());
                    function2AXYSYCVY2 = mY3jR11111118.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1118, mY3jR11111118.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS19 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function11118 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function11118);
                        objSgXstV = function11118;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function11119 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function11119);
                        objSgXstV = function11119;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i2117 = i15 >> 6;
                    int i318 = i15 << 3;
                    PayButtonView.Type type112 = type2;
                    PayButtonView.MY3jR mY3jR11111119 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type112, mY3jR11111119, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i2117 & 14) | 1769472 | (i318 & 112) | (i318 & 896) | (i2117 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type112;
                    mY3jR3 = mY3jR11111119;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= i13;
            function3 = function1;
            i22 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i22 != 0) {
                i15 |= 805306368;
                function4 = function0;
            } else {
                function4 = function0;
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function4)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i15 |= i23;
                }
            }
            i24 = 1024 & i12;
            if (i24 != 0) {
                if ((i11 & 6) == 0) {
                    i26 = i11 | (sFMiYaMK94T.aNB31q(function2) ? 4 : 2);
                } else {
                    i25 = i11;
                }
                if ((i15 & 306783379) != 306783378) {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR111111110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn110 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a110 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn110, mY3jR111111111.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp1119 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR111111110);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111111112.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a110, mY3jR111111112.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1119, mY3jR111111112.dUI84());
                    function2AXYSYCVY = mY3jR111111112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1119, mY3jR111111112.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt115 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY110 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR111111110, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111111.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp11110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY110);
                    function0EszJ2B0a2 = mY3jR111111112.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn110, mY3jR111111112.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11110, mY3jR111111112.dUI84());
                    function2AXYSYCVY2 = mY3jR111111112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11110, mY3jR111111112.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS110 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function111110 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function111110);
                        objSgXstV = function111110;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function111111 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function111111);
                        objSgXstV = function111111;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i2118 = i15 >> 6;
                    int i319 = i15 << 3;
                    PayButtonView.Type type113 = type2;
                    PayButtonView.MY3jR mY3jR111111113 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type113, mY3jR111111113, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i2118 & 14) | 1769472 | (i319 & 112) | (i319 & 896) | (i2118 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type113;
                    mY3jR3 = mY3jR111111113;
                } else {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR111111114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn111 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a111 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn111, mY3jR111111115.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp11111 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR111111114);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111111116.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a111, mY3jR111111116.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11111, mY3jR111111116.dUI84());
                    function2AXYSYCVY = mY3jR111111116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11111, mY3jR111111116.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt116 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY111 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR111111114, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111115.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp11112 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY111);
                    function0EszJ2B0a2 = mY3jR111111116.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn111, mY3jR111111116.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11112, mY3jR111111116.dUI84());
                    function2AXYSYCVY2 = mY3jR111111116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11112, mY3jR111111116.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS111 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function111112 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function111112);
                        objSgXstV = function111112;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function111113 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function111113);
                        objSgXstV = function111113;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i2119 = i15 >> 6;
                    int i3110 = i15 << 3;
                    PayButtonView.Type type114 = type2;
                    PayButtonView.MY3jR mY3jR111111117 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type114, mY3jR111111117, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i2119 & 14) | 1769472 | (i3110 & 112) | (i3110 & 896) | (i2119 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type114;
                    mY3jR3 = mY3jR111111117;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i26 = i11 | 6;
            i25 = i26;
            if ((i15 & 306783379) != 306783378) {
                if (i27 != 0) {
                    type2 = PayButtonView.Type.PAY_BUTTON;
                } else {
                    type2 = type;
                }
                if (i28 != 0) {
                    mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                } else {
                    mY3jR2 = mY3jR;
                }
                if (i20 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    function5 = (Function1) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.uYRSwDm();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function4 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.yxejkub();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function6 = (Function0) objSgXstV2;
                } else {
                    function6 = function2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR111111118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn112 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a112 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn112, mY3jR111111119.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11113 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR111111118);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1111111110.eszJ2B0a();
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
                function7 = function5;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a112, mY3jR1111111110.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11113, mY3jR1111111110.dUI84());
                function2AXYSYCVY = mY3jR1111111110.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11113, mY3jR1111111110.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt117 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                androidx.compose.ui.JQAVH jqavhAXYSYCVY112 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR111111118, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                UvR31Td uvR31TdOZ7qYn112 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111119.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11114 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY112);
                function0EszJ2B0a2 = mY3jR1111111110.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn112, mY3jR1111111110.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11114, mY3jR1111111110.dUI84());
                function2AXYSYCVY2 = mY3jR1111111110.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11114, mY3jR1111111110.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS112 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1633490746);
                if ((57344 & i15) == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i15 & 7168) == 2048);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z16) {
                    function8 = function7;
                    function9 = function4;
                    Function1 function111114 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function111114);
                    objSgXstV = function111114;
                } else {
                    function8 = function7;
                    function9 = function4;
                    Function1 function111115 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function111115);
                    objSgXstV = function111115;
                }
                sFMiYaMK94T.uYRSwDm();
                int i21110 = i15 >> 6;
                int i3111 = i15 << 3;
                PayButtonView.Type type115 = type2;
                PayButtonView.MY3jR mY3jR1111111111 = mY3jR2;
                JmXmcSi.osx7Pl0E(z14, type115, mY3jR1111111111, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i21110 & 14) | 1769472 | (i3111 & 112) | (i3111 & 896) | (i21110 & 7168), 144);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function10 = function8;
                function11 = function9;
                function12 = function6;
                type3 = type115;
                mY3jR3 = mY3jR1111111111;
            } else {
                if (i27 != 0) {
                    type2 = PayButtonView.Type.PAY_BUTTON;
                } else {
                    type2 = type;
                }
                if (i28 != 0) {
                    mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                } else {
                    mY3jR2 = mY3jR;
                }
                if (i20 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    function5 = (Function1) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.uYRSwDm();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function4 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.yxejkub();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function6 = (Function0) objSgXstV2;
                } else {
                    function6 = function2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR1111111112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn113 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111111113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a113 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn113, mY3jR1111111113.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11115 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR1111111112);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1111111114.eszJ2B0a();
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
                function7 = function5;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a113, mY3jR1111111114.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11115, mY3jR1111111114.dUI84());
                function2AXYSYCVY = mY3jR1111111114.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11115, mY3jR1111111114.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt118 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                androidx.compose.ui.JQAVH jqavhAXYSYCVY113 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR1111111112, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                UvR31Td uvR31TdOZ7qYn113 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111111113.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11116 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY113);
                function0EszJ2B0a2 = mY3jR1111111114.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn113, mY3jR1111111114.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11116, mY3jR1111111114.dUI84());
                function2AXYSYCVY2 = mY3jR1111111114.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11116, mY3jR1111111114.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS113 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1633490746);
                if ((57344 & i15) == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i15 & 7168) == 2048);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z16) {
                    function8 = function7;
                    function9 = function4;
                    Function1 function111116 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function111116);
                    objSgXstV = function111116;
                } else {
                    function8 = function7;
                    function9 = function4;
                    Function1 function111117 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function111117);
                    objSgXstV = function111117;
                }
                sFMiYaMK94T.uYRSwDm();
                int i21111 = i15 >> 6;
                int i3112 = i15 << 3;
                PayButtonView.Type type116 = type2;
                PayButtonView.MY3jR mY3jR1111111115 = mY3jR2;
                JmXmcSi.osx7Pl0E(z14, type116, mY3jR1111111115, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i21111 & 14) | 1769472 | (i3112 & 112) | (i3112 & 896) | (i21111 & 7168), 144);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function10 = function8;
                function11 = function9;
                function12 = function6;
                type3 = type116;
                mY3jR3 = mY3jR1111111115;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 24576;
        if ((i12 & 32) != 0) {
            i15 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.rtsRj(z13)) {
                i17 = 131072;
            } else {
                i17 = 65536;
            }
            i15 |= i17;
        }
        if ((i12 & 64) != 0) {
            i15 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(onSplitClick)) {
                i18 = 1048576;
            } else {
                i18 = 524288;
            }
            i15 |= i18;
        }
        if ((128 & i12) != 0) {
            i15 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (sFMiYaMK94T.aNB31q(onScanClick)) {
                i19 = 8388608;
            } else {
                i19 = 4194304;
            }
            i15 |= i19;
        }
        i20 = i12 & 256;
        if (i20 != 0) {
            if ((i10 & i13) == 0) {
                function3 = function1;
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i15 |= i21;
            }
            i22 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i22 != 0) {
                i15 |= 805306368;
                function4 = function0;
            } else {
                function4 = function0;
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function4)) {
                        i23 = 536870912;
                    } else {
                        i23 = 268435456;
                    }
                    i15 |= i23;
                }
            }
            i24 = 1024 & i12;
            if (i24 != 0) {
                if ((i11 & 6) == 0) {
                    i26 = i11 | (sFMiYaMK94T.aNB31q(function2) ? 4 : 2);
                } else {
                    i25 = i11;
                }
                if ((i15 & 306783379) != 306783378) {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1111111116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn114 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111111117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a114 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn114, mY3jR1111111117.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp11117 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR1111111116);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1111111118.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a114, mY3jR1111111118.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11117, mY3jR1111111118.dUI84());
                    function2AXYSYCVY = mY3jR1111111118.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11117, mY3jR1111111118.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt119 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY114 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR1111111116, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn114 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111111117.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp11118 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY114);
                    function0EszJ2B0a2 = mY3jR1111111118.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn114, mY3jR1111111118.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11118, mY3jR1111111118.dUI84());
                    function2AXYSYCVY2 = mY3jR1111111118.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11118, mY3jR1111111118.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS114 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function111118 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function111118);
                        objSgXstV = function111118;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function111119 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function111119);
                        objSgXstV = function111119;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i21112 = i15 >> 6;
                    int i3113 = i15 << 3;
                    PayButtonView.Type type117 = type2;
                    PayButtonView.MY3jR mY3jR1111111119 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type117, mY3jR1111111119, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i21112 & 14) | 1769472 | (i3113 & 112) | (i3113 & 896) | (i21112 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type117;
                    mY3jR3 = mY3jR1111111119;
                } else {
                    if (i27 != 0) {
                        type2 = PayButtonView.Type.PAY_BUTTON;
                    } else {
                        type2 = type;
                    }
                    if (i28 != 0) {
                        mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                    } else {
                        mY3jR2 = mY3jR;
                    }
                    if (i20 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        function5 = (Function1) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (i22 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.uYRSwDm();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function4 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    if (i24 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return HicDZW.yxejkub();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function6 = (Function0) objSgXstV2;
                    } else {
                        function6 = function2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                    }
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11111111110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn115 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111111111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a115 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn115, mY3jR11111111111.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp11119 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11111111110);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111111112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11111111112.eszJ2B0a();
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
                    function7 = function5;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a115, mY3jR11111111112.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11119, mY3jR11111111112.dUI84());
                    function2AXYSYCVY = mY3jR11111111112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11119, mY3jR11111111112.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt1110 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY115 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR11111111110, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                    UvR31Td uvR31TdOZ7qYn115 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111111111.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp111110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY115);
                    function0EszJ2B0a2 = mY3jR11111111112.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn115, mY3jR11111111112.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111110, mY3jR11111111112.dUI84());
                    function2AXYSYCVY2 = mY3jR11111111112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111110, mY3jR11111111112.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS115 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    if ((57344 & i15) == 16384) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i15 & 7168) == 2048);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        function8 = function7;
                        function9 = function4;
                        Function1 function1111110 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function1111110);
                        objSgXstV = function1111110;
                    } else {
                        function8 = function7;
                        function9 = function4;
                        Function1 function1111111 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function1111111);
                        objSgXstV = function1111111;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i21113 = i15 >> 6;
                    int i3114 = i15 << 3;
                    PayButtonView.Type type118 = type2;
                    PayButtonView.MY3jR mY3jR11111111113 = mY3jR2;
                    JmXmcSi.osx7Pl0E(z14, type118, mY3jR11111111113, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i21113 & 14) | 1769472 | (i3114 & 112) | (i3114 & 896) | (i21113 & 7168), 144);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function10 = function8;
                    function11 = function9;
                    function12 = function6;
                    type3 = type118;
                    mY3jR3 = mY3jR11111111113;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i26 = i11 | 6;
            i25 = i26;
            if ((i15 & 306783379) != 306783378) {
                if (i27 != 0) {
                    type2 = PayButtonView.Type.PAY_BUTTON;
                } else {
                    type2 = type;
                }
                if (i28 != 0) {
                    mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                } else {
                    mY3jR2 = mY3jR;
                }
                if (i20 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    function5 = (Function1) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.uYRSwDm();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function4 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.yxejkub();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function6 = (Function0) objSgXstV2;
                } else {
                    function6 = function2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR11111111114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn116 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111111115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a116 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn116, mY3jR11111111115.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111111 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11111111114);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111111116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11111111116.eszJ2B0a();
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
                function7 = function5;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a116, mY3jR11111111116.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111111, mY3jR11111111116.dUI84());
                function2AXYSYCVY = mY3jR11111111116.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111111, mY3jR11111111116.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt1111 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                androidx.compose.ui.JQAVH jqavhAXYSYCVY116 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR11111111114, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                UvR31Td uvR31TdOZ7qYn116 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111111115.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111112 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY116);
                function0EszJ2B0a2 = mY3jR11111111116.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn116, mY3jR11111111116.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111112, mY3jR11111111116.dUI84());
                function2AXYSYCVY2 = mY3jR11111111116.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111112, mY3jR11111111116.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS116 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1633490746);
                if ((57344 & i15) == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i15 & 7168) == 2048);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z16) {
                    function8 = function7;
                    function9 = function4;
                    Function1 function1111112 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function1111112);
                    objSgXstV = function1111112;
                } else {
                    function8 = function7;
                    function9 = function4;
                    Function1 function1111113 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function1111113);
                    objSgXstV = function1111113;
                }
                sFMiYaMK94T.uYRSwDm();
                int i21114 = i15 >> 6;
                int i3115 = i15 << 3;
                PayButtonView.Type type119 = type2;
                PayButtonView.MY3jR mY3jR11111111117 = mY3jR2;
                JmXmcSi.osx7Pl0E(z14, type119, mY3jR11111111117, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i21114 & 14) | 1769472 | (i3115 & 112) | (i3115 & 896) | (i21114 & 7168), 144);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function10 = function8;
                function11 = function9;
                function12 = function6;
                type3 = type119;
                mY3jR3 = mY3jR11111111117;
            } else {
                if (i27 != 0) {
                    type2 = PayButtonView.Type.PAY_BUTTON;
                } else {
                    type2 = type;
                }
                if (i28 != 0) {
                    mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                } else {
                    mY3jR2 = mY3jR;
                }
                if (i20 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    function5 = (Function1) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.uYRSwDm();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function4 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.yxejkub();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function6 = (Function0) objSgXstV2;
                } else {
                    function6 = function2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR11111111118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn117 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111111119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a117 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn117, mY3jR11111111119.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111113 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11111111118);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111111110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111111111110.eszJ2B0a();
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
                function7 = function5;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a117, mY3jR111111111110.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111113, mY3jR111111111110.dUI84());
                function2AXYSYCVY = mY3jR111111111110.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111113, mY3jR111111111110.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt1112 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                androidx.compose.ui.JQAVH jqavhAXYSYCVY117 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR11111111118, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                UvR31Td uvR31TdOZ7qYn117 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111111119.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111114 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY117);
                function0EszJ2B0a2 = mY3jR111111111110.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn117, mY3jR111111111110.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111114, mY3jR111111111110.dUI84());
                function2AXYSYCVY2 = mY3jR111111111110.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111114, mY3jR111111111110.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS117 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1633490746);
                if ((57344 & i15) == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i15 & 7168) == 2048);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z16) {
                    function8 = function7;
                    function9 = function4;
                    Function1 function1111114 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function1111114);
                    objSgXstV = function1111114;
                } else {
                    function8 = function7;
                    function9 = function4;
                    Function1 function1111115 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function1111115);
                    objSgXstV = function1111115;
                }
                sFMiYaMK94T.uYRSwDm();
                int i21115 = i15 >> 6;
                int i3116 = i15 << 3;
                PayButtonView.Type type1110 = type2;
                PayButtonView.MY3jR mY3jR111111111111 = mY3jR2;
                JmXmcSi.osx7Pl0E(z14, type1110, mY3jR111111111111, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i21115 & 14) | 1769472 | (i3116 & 112) | (i3116 & 896) | (i21115 & 7168), 144);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function10 = function8;
                function11 = function9;
                function12 = function6;
                type3 = type1110;
                mY3jR3 = mY3jR111111111111;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= i13;
        function3 = function1;
        i22 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i22 != 0) {
            i15 |= 805306368;
            function4 = function0;
        } else {
            function4 = function0;
            if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(function4)) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i15 |= i23;
            }
        }
        i24 = 1024 & i12;
        if (i24 != 0) {
            if ((i11 & 6) == 0) {
                i26 = i11 | (sFMiYaMK94T.aNB31q(function2) ? 4 : 2);
            } else {
                i25 = i11;
            }
            if ((i15 & 306783379) != 306783378) {
                if (i27 != 0) {
                    type2 = PayButtonView.Type.PAY_BUTTON;
                } else {
                    type2 = type;
                }
                if (i28 != 0) {
                    mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                } else {
                    mY3jR2 = mY3jR;
                }
                if (i20 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    function5 = (Function1) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.uYRSwDm();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function4 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.yxejkub();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function6 = (Function0) objSgXstV2;
                } else {
                    function6 = function2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR111111111112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn118 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111111113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a118 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn118, mY3jR111111111113.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111115 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR111111111112);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111111114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111111111114.eszJ2B0a();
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
                function7 = function5;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a118, mY3jR111111111114.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111115, mY3jR111111111114.dUI84());
                function2AXYSYCVY = mY3jR111111111114.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111115, mY3jR111111111114.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt1113 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                androidx.compose.ui.JQAVH jqavhAXYSYCVY118 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR111111111112, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                UvR31Td uvR31TdOZ7qYn118 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111111113.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111116 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY118);
                function0EszJ2B0a2 = mY3jR111111111114.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn118, mY3jR111111111114.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111116, mY3jR111111111114.dUI84());
                function2AXYSYCVY2 = mY3jR111111111114.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111116, mY3jR111111111114.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS118 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1633490746);
                if ((57344 & i15) == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i15 & 7168) == 2048);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z16) {
                    function8 = function7;
                    function9 = function4;
                    Function1 function1111116 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function1111116);
                    objSgXstV = function1111116;
                } else {
                    function8 = function7;
                    function9 = function4;
                    Function1 function1111117 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function1111117);
                    objSgXstV = function1111117;
                }
                sFMiYaMK94T.uYRSwDm();
                int i21116 = i15 >> 6;
                int i3117 = i15 << 3;
                PayButtonView.Type type1111 = type2;
                PayButtonView.MY3jR mY3jR111111111115 = mY3jR2;
                JmXmcSi.osx7Pl0E(z14, type1111, mY3jR111111111115, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i21116 & 14) | 1769472 | (i3117 & 112) | (i3117 & 896) | (i21116 & 7168), 144);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function10 = function8;
                function11 = function9;
                function12 = function6;
                type3 = type1111;
                mY3jR3 = mY3jR111111111115;
            } else {
                if (i27 != 0) {
                    type2 = PayButtonView.Type.PAY_BUTTON;
                } else {
                    type2 = type;
                }
                if (i28 != 0) {
                    mY3jR2 = PayButtonView.MY3jR.PRIMARY;
                } else {
                    mY3jR2 = mY3jR;
                }
                if (i20 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    function5 = (Function1) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (i22 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.uYRSwDm();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function4 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HicDZW.yxejkub();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function6 = (Function0) objSgXstV2;
                } else {
                    function6 = function2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR111111111116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn119 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111111117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a119 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn119, mY3jR111111111117.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111117 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR111111111116);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111111118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111111111118.eszJ2B0a();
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
                function7 = function5;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a119, mY3jR111111111118.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111117, mY3jR111111111118.dUI84());
                function2AXYSYCVY = mY3jR111111111118.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111117, mY3jR111111111118.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt1114 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
                androidx.compose.ui.JQAVH jqavhAXYSYCVY119 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR111111111116, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
                UvR31Td uvR31TdOZ7qYn119 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111111117.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111118 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY119);
                function0EszJ2B0a2 = mY3jR111111111118.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn119, mY3jR111111111118.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111118, mY3jR111111111118.dUI84());
                function2AXYSYCVY2 = mY3jR111111111118.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111118, mY3jR111111111118.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS119 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1633490746);
                if ((57344 & i15) == 16384) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i15 & 7168) == 2048);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z16) {
                    function8 = function7;
                    function9 = function4;
                    Function1 function1111118 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function1111118);
                    objSgXstV = function1111118;
                } else {
                    function8 = function7;
                    function9 = function4;
                    Function1 function1111119 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function1111119);
                    objSgXstV = function1111119;
                }
                sFMiYaMK94T.uYRSwDm();
                int i21117 = i15 >> 6;
                int i3118 = i15 << 3;
                PayButtonView.Type type1112 = type2;
                PayButtonView.MY3jR mY3jR111111111119 = mY3jR2;
                JmXmcSi.osx7Pl0E(z14, type1112, mY3jR111111111119, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i21117 & 14) | 1769472 | (i3118 & 112) | (i3118 & 896) | (i21117 & 7168), 144);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function10 = function8;
                function11 = function9;
                function12 = function6;
                type3 = type1112;
                mY3jR3 = mY3jR111111111119;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i26 = i11 | 6;
        i25 = i26;
        if ((i15 & 306783379) != 306783378) {
            if (i27 != 0) {
                type2 = PayButtonView.Type.PAY_BUTTON;
            } else {
                type2 = type;
            }
            if (i28 != 0) {
                mY3jR2 = PayButtonView.MY3jR.PRIMARY;
            } else {
                mY3jR2 = mY3jR;
            }
            if (i20 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                function5 = (Function1) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function5 = function3;
            }
            if (i22 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HicDZW.uYRSwDm();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                function4 = (Function0) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
            }
            if (i24 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HicDZW.yxejkub();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                function6 = (Function0) objSgXstV2;
            } else {
                function6 = function2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR1111111111110 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn1110 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111111111111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a1110 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn1110, mY3jR1111111111111.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp111119 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR1111111111110);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111111112 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1111111111112.eszJ2B0a();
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
            function7 = function5;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a1110, mY3jR1111111111112.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111119, mY3jR1111111111112.dUI84());
            function2AXYSYCVY = mY3jR1111111111112.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111119, mY3jR1111111111112.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt1115 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
            androidx.compose.ui.JQAVH jqavhAXYSYCVY1110 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR1111111111110, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
            UvR31Td uvR31TdOZ7qYn1110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111111111111.ivfTYNl(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp1111110 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY1110);
            function0EszJ2B0a2 = mY3jR1111111111112.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn1110, mY3jR1111111111112.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1111110, mY3jR1111111111112.dUI84());
            function2AXYSYCVY2 = mY3jR1111111111112.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1111110, mY3jR1111111111112.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS1110 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-1633490746);
            if ((57344 & i15) == 16384) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = z15 | ((i15 & 7168) == 2048);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z16) {
                function8 = function7;
                function9 = function4;
                Function1 function11111110 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(function11111110);
                objSgXstV = function11111110;
            } else {
                function8 = function7;
                function9 = function4;
                Function1 function11111111 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(function11111111);
                objSgXstV = function11111111;
            }
            sFMiYaMK94T.uYRSwDm();
            int i21118 = i15 >> 6;
            int i3119 = i15 << 3;
            PayButtonView.Type type1113 = type2;
            PayButtonView.MY3jR mY3jR1111111111113 = mY3jR2;
            JmXmcSi.osx7Pl0E(z14, type1113, mY3jR1111111111113, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i21118 & 14) | 1769472 | (i3119 & 112) | (i3119 & 896) | (i21118 & 7168), 144);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function10 = function8;
            function11 = function9;
            function12 = function6;
            type3 = type1113;
            mY3jR3 = mY3jR1111111111113;
        } else {
            if (i27 != 0) {
                type2 = PayButtonView.Type.PAY_BUTTON;
            } else {
                type2 = type;
            }
            if (i28 != 0) {
                mY3jR2 = PayButtonView.MY3jR.PRIMARY;
            } else {
                mY3jR2 = mY3jR;
            }
            if (i20 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.q1ORKN((Y2.VI3TfJlk) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                function5 = (Function1) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function5 = function3;
            }
            if (i22 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.LNd998w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HicDZW.uYRSwDm();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                function4 = (Function0) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
            }
            if (i24 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HicDZW.yxejkub();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                function6 = (Function0) objSgXstV2;
            } else {
                function6 = function2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1173673508, i15, i25, "com.paytm.android.chat.ui.components.chat.bottombar.NewChatBottomContent (ChatBottomBar.kt:50)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR1111111111114 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn1111 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111111111115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a1111 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn1111, mY3jR1111111111115.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp1111111 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR1111111111114);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111111116 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1111111111116.eszJ2B0a();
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
            function7 = function5;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a1111, mY3jR1111111111116.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1111111, mY3jR1111111111116.dUI84());
            function2AXYSYCVY = mY3jR1111111111116.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111111, mY3jR1111111111116.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt1116 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            PGzD6265.eszJ2B0a(null, 0.0f, AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 3);
            androidx.compose.ui.JQAVH jqavhAXYSYCVY1111 = Wg91SLQ.aXYSYCVY(Wg91SLQ.oZ7qYn(Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR1111111111114, AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(12)), 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(52), 1, null);
            UvR31Td uvR31TdOZ7qYn1111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111111111115.ivfTYNl(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp1111112 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY1111);
            function0EszJ2B0a2 = mY3jR1111111111116.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn1111, mY3jR1111111111116.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1111112, mY3jR1111111111116.dUI84());
            function2AXYSYCVY2 = mY3jR1111111111116.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1111112, mY3jR1111111111116.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS1111 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-1633490746);
            if ((57344 & i15) == 16384) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = z15 | ((i15 & 7168) == 2048);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z16) {
                function8 = function7;
                function9 = function4;
                Function1 function11111112 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(function11111112);
                objSgXstV = function11111112;
            } else {
                function8 = function7;
                function9 = function4;
                Function1 function11111113 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HicDZW.mTWLV(onScanClick, function8, z12, z11, onSplitClick, function9, function6, (PayButtonView.Type) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(function11111113);
                objSgXstV = function11111113;
            }
            sFMiYaMK94T.uYRSwDm();
            int i21119 = i15 >> 6;
            int i31110 = i15 << 3;
            PayButtonView.Type type1114 = type2;
            PayButtonView.MY3jR mY3jR1111111111117 = mY3jR2;
            JmXmcSi.osx7Pl0E(z14, type1114, mY3jR1111111111117, z13, null, true, true, null, (Function1) objSgXstV, sFMiYaMK94T, (i21119 & 14) | 1769472 | (i31110 & 112) | (i31110 & 896) | (i21119 & 7168), 144);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function10 = function8;
            function11 = function9;
            function12 = function6;
            type3 = type1114;
            mY3jR3 = mY3jR1111111111117;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.bottombar.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HicDZW.uTIfLNK0(type3, mY3jR3, z10, z11, z12, z13, onSplitClick, onScanClick, function10, function11, function12, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rjljd6i(FjjWA4N fjjWA4N, QLaNltKD it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        fjjWA4N.setValue(it2);
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(PayButtonView.Type type, PayButtonView.MY3jR mY3jR, boolean z10, boolean z11, boolean z12, boolean z13, Function0 function0, Function0 function1, Function1 function2, Function0 function3, Function0 function4, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        qLLw0g(type, mY3jR, z10, z11, z12, z13, function0, function1, function2, function3, function4, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), FOuNY.eszJ2B0a(i11), i12);
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm() {
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub() {
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.LNd998w lNd998w, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oZ7qYn(jqavh, lNd998w, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
