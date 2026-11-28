package com.paytm.android.chat.ui.components.message;

import androidx.compose.ui.graphics.H2DWl;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.data.models.messages.ComposeMap;
import com.paytm.android.chat.data.models.messages.MessagePaymentStatus;
import com.paytm.android.chat.ui.screen.NZ3tK;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.network.utils.RedirectTrail;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class QwG7ExJ {
    public static final com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.Kuh1mAB7 $currentState;
        final /* synthetic */ boolean $showRibbonAnimation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, androidx.compose.animation.core.Kuh1mAB7 kuh1mAB7, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$showRibbonAnimation = z10;
            this.$currentState = kuh1mAB7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$showRibbonAnimation, this.$currentState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$showRibbonAnimation && this.$currentState.eszJ2B0a() == FtzTzIH2.Collapsed) {
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(400L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$currentState.oZ7qYn(FtzTzIH2.Expanded);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[FtzTzIH2.values().length];
            try {
                iArr[FtzTzIH2.Collapsed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FtzTzIH2.Expanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public MY3jR(String str, Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = str;
            this.vo5p9AUA = function0;
            this.gmzPK = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1730960421, i10, -1, "com.paytm.android.chat.ui.components.message.TransferPaymentMessage.<anonymous>.<anonymous> (TransferMessage.kt:437)");
            }
            HTDmd.aXYSYCVY(null, QwG7ExJ.ceTXybVl(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function3 {
        public final /* synthetic */ String njNibPNp;

        public N1vNRFSd(String str) {
            this.njNibPNp = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit eLbhX59K(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(String it2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-153083951, i10, -1, "com.paytm.android.chat.ui.components.message.loadRegexImage.<anonymous> (TransferMessage.kt:476)");
            }
            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            String str = this.njNibPNp;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(24));
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.message.JyjRhy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QwG7ExJ.N1vNRFSd.eLbhX59K((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            hicDZW.oZ7qYn(str, null, null, "", androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhJAM6dcNA, (Function1) objSgXstV), null, null, null, null, 0.0f, null, null, sFMiYa, 3072, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 4070);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            aXYSYCVY((String) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public static final RFQ3AA8 njNibPNp = new RFQ3AA8();

        public final androidx.compose.animation.core.EY5bX eszJ2B0a(androidx.compose.animation.core.ROakya.AAnYcst animateFloat, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(animateFloat, "$this$animateFloat");
            sFMiYa.rJCQt16(1988712186);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1988712186, i10, -1, "com.paytm.android.chat.ui.components.message.TransferPaymentMessage.<anonymous> (TransferMessage.kt:132)");
            }
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 350, null, 4, null);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return ajKBkUYRSwDm;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return eszJ2B0a((androidx.compose.animation.core.ROakya.AAnYcst) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }
    }

    static {
        C2.RFQ3AA8 rfq3aa8 = new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("Money transfer completed", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()));
        ChatMessageState chatMessageState = ChatMessageState.SENT;
        C2.GU39Hcg gU39Hcg = new C2.GU39Hcg("Chithlal", null, SFConstants.SF_DARK_COLOR_CONSTANT, "", "", "qwerrttyy", null, "1023", "", false);
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
        mY3jR.zPJpxWz("User has entered the chat");
        eszJ2B0a = new com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS("123", rfq3aa8, true, "", 1234524L, "100000000", "paid for swiggy for the new order blah blah blah blah blah blah", 2, "10:30 AM", chatMessageState, gU39Hcg, "100", 42, true, mY3jR.rJCQt16(), null, true, null, null, false, null, null, "N/A", false, "", "", "", 0L, "", "", "N/A", "N/A", null, null, false, false, "Pay again", false, false, 1121212L, null, false, null, false, true, 4096000, 3438, null);
    }

    public static final void bsO5Vo(androidx.compose.ui.JQAVH jqavh, final androidx.compose.ui.text.LNd998w text, final ComposeMap composeMap, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.ui.JQAVH jqavh3;
        final androidx.compose.ui.JQAVH jqavh4;
        Intrinsics.checkNotNullParameter(text, "text");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(791330102);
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
            i12 |= sFMiYaMK94T.mTWLV(composeMap) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh4 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh5 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(791330102, i12, -1, "com.paytm.android.chat.ui.components.message.PaymentAdminMessage (TransferMessage.kt:485)");
            }
            float f10 = 4;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(jqavh5, null, false, 3, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 5, null);
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            if (composeMap != null) {
                sFMiYaMK94T.rJCQt16(-559972164);
                androidx.compose.foundation.text.LNd998w.eszJ2B0a(text, jqavhUYRSwDm, zTkvew3IvfTYNl, null, 0, false, 0, 0, composeMap, null, sFMiYaMK94T, ((i12 >> 3) & 14) | ((i12 << 18) & 234881024), 760);
                sFMiYaMK94T.uYRSwDm();
                jqavh3 = jqavh5;
            } else {
                sFMiYaMK94T.rJCQt16(-559794782);
                jqavh3 = jqavh5;
                androidx.compose.material3.IvVqPzQ.eLbhX59K(text, jqavhUYRSwDm, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, zTkvew3IvfTYNl, sFMiYaMK94T, (i12 >> 3) & 14, 0, 131068);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.Ncz6mJ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QwG7ExJ.sMxPLer(jqavh4, text, composeMap, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public static final void c1pvtY(androidx.compose.ui.JQAVH jqavh, final long j10, final String text, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        int i13;
        androidx.compose.ui.JQAVH jqavh3;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(text, "text");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1724826519);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) == 0) {
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.bsO5Vo(j10) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.mTWLV(text)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1724826519, i12, -1, "com.paytm.android.chat.ui.components.message.SenderReceiverNote (TransferMessage.kt:459)");
                }
                int i15 = i12 << 3;
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavh4, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa2, ((i12 >> 6) & 14) | (i15 & 112) | (i15 & 896), 0, 65528);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.TEyEX
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return QwG7ExJ.eImdmIyv(jqavh4, j10, text, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.mTWLV(text)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i12 & 147) == 146) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1724826519, i12, -1, "com.paytm.android.chat.ui.components.message.SenderReceiverNote (TransferMessage.kt:459)");
            }
            int i16 = i12 << 3;
            jqavh4 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavh4, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa2, ((i12 >> 6) & 14) | (i16 & 112) | (i16 & 896), 0, 65528);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1724826519, i12, -1, "com.paytm.android.chat.ui.components.message.SenderReceiverNote (TransferMessage.kt:459)");
            }
            int i17 = i12 << 3;
            jqavh4 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, jqavh4, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa2, ((i12 >> 6) & 14) | (i17 & 112) | (i17 & 896), 0, 65528);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.TEyEX
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QwG7ExJ.eImdmIyv(jqavh4, j10, text, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float ceTXybVl(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    public static final Unit eImdmIyv(androidx.compose.ui.JQAVH jqavh, long j10, String str, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        c1pvtY(jqavh, j10, str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void eTQUrp(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    public static final float egsKh(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final androidx.compose.foundation.text.Gyx10a f4bPf(String url, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        sFMiYa.rJCQt16(-2103216386);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-2103216386, i10, -1, "com.paytm.android.chat.ui.components.message.loadRegexImage (TransferMessage.kt:469)");
        }
        androidx.compose.foundation.text.Gyx10a gyx10a = new androidx.compose.foundation.text.Gyx10a(new androidx.compose.ui.text.IMpOqqn(fxz8mb.XR9Xco.osx7Pl0E(1), fxz8mb.XR9Xco.osx7Pl0E(1), androidx.compose.ui.text.PGzD6265.eszJ2B0a.eLbhX59K(), null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-153083951, true, new N1vNRFSd(url), sFMiYa, 54));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return gyx10a;
    }

    public static final Unit fk0tr(boolean z10, String str, String str2, Function0 function0, Function0 function1) {
        if (!z10) {
            if (Intrinsics.areEqual(str, str2)) {
                function0.invoke();
            } else {
                function1.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH gA0EO(Function0 function0, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return com.paytm.android.chat.utils.compose.LNd998w.uYRSwDm(conditional, false, 1000L, null, function0, 5, null);
    }

    public static final void jAM6dcNA(androidx.compose.ui.JQAVH jqavh, final String text, final long j10, final boolean z10, final Function0 onPayClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onPayClick, "onPayClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1637170081);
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
            i12 |= sFMiYaMK94T.bsO5Vo(j10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onPayClick) ? 16384 : 8192;
        }
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1637170081, i12, -1, "com.paytm.android.chat.ui.components.message.PayAgainButton (TransferMessage.kt:602)");
            }
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(jqavh4, fxz8mb.GU39Hcg.qLLw0g(25));
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean z11 = ((57344 & i12) == 16384) | ((i12 & 7168) == 2048);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.components.message.CkUmZ9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QwG7ExJ.rtsRj(z10, onPayClick);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhRjljd6i, false, null, (Function0) objSgXstV, 3, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.Kb9URZ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QwG7ExJ.oyaOvpOs((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            float f10 = 40;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.backgroundUniversalLight, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(1), j10, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(text, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(4)), j10, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYa2, ((i12 >> 3) & 14) | (i12 & 896), 0, 65016);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh5;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.JnxaAci
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QwG7ExJ.n84TFkA9(jqavh3, text, j10, z10, onPayClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit jdF33N(String str, Function1 function1) {
        if (str != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    public static final void mK94T(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS message, final boolean z10, boolean z11, String str, boolean z12, final boolean z13, final Function0 onPayClick, final Function0 onSplitClick, Function1 onReplyMessageClick, Function0 removeUniqueId, final Function0 onClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12) {
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        int i15;
        int i16;
        float fQLLw0g;
        float f10;
        float f11;
        int i17;
        long jRtsRj;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8;
        int i18;
        float fQLLw0g2;
        boolean z14;
        long jIvfTYNl;
        androidx.compose.ui.JQAVH jqavh3;
        String str2;
        final Function1 function1;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i19;
        float f12;
        int i20;
        int i21;
        Object obj;
        int i22;
        androidx.compose.foundation.layout.Bv3FS bv3FS;
        boolean z15;
        Function0 function0;
        boolean z16;
        final boolean z17;
        String messageIdToHighLight = str;
        int i23 = 1572864;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageIdToHighLight, "messageIdToHighLight");
        Intrinsics.checkNotNullParameter(onPayClick, "onPayClick");
        Intrinsics.checkNotNullParameter(onSplitClick, "onSplitClick");
        Intrinsics.checkNotNullParameter(onReplyMessageClick, "onReplyMessageClick");
        Intrinsics.checkNotNullParameter(removeUniqueId, "removeUniqueId");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2071785021);
        int i24 = i12 & 1;
        if (i24 != 0) {
            i14 = i10 | 6;
            jqavh2 = jqavh;
            i13 = 2;
        } else {
            jqavh2 = jqavh;
            i13 = 2;
            i14 = (i10 & 6) == 0 ? i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) : i10;
        }
        if ((i12 & 2) != 0) {
            i14 |= 48;
        } else if ((i10 & 48) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(message) ? 32 : 16;
        }
        int i25 = i14;
        if ((i12 & 4) != 0) {
            i25 |= 384;
        } else if ((i10 & 384) == 0) {
            i25 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i25 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i25 |= sFMiYaMK94T.rtsRj(z11) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 16) != 0) {
            i25 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i25 |= sFMiYaMK94T.mTWLV(messageIdToHighLight) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        int i26 = i12 & 32;
        if (i26 != 0) {
            i25 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i25 |= sFMiYaMK94T.rtsRj(z12) ? 131072 : 65536;
        }
        if ((i12 & 64) != 0) {
            i25 |= i23;
        } else if ((i10 & 1572864) == 0) {
            i23 = sFMiYaMK94T.rtsRj(z13) ? 1048576 : 524288;
            i25 |= i23;
        }
        if ((128 & i12) != 0) {
            i25 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            i25 |= sFMiYaMK94T.aNB31q(onPayClick) ? 8388608 : 4194304;
        }
        if ((256 & i12) != 0) {
            i25 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            i25 |= sFMiYaMK94T.aNB31q(onSplitClick) ? 67108864 : 33554432;
        }
        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            i25 |= 805306368;
        } else if ((i10 & 805306368) == 0) {
            i25 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 536870912 : 268435456;
        }
        int i27 = i25;
        if ((1024 & i12) != 0) {
            i15 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i15 = i11 | (sFMiYaMK94T.aNB31q(removeUniqueId) ? 4 : i13);
        } else {
            i15 = i11;
        }
        if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            i15 |= 48;
        } else if ((i11 & 48) == 0) {
            i15 |= sFMiYaMK94T.aNB31q(onClick) ? 32 : 16;
        }
        if ((306783379 & i27) == 306783378 && (i15 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            z17 = z12;
            z16 = z11;
            function1 = onReplyMessageClick;
            function0 = removeUniqueId;
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i24 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            boolean z18 = i26 != 0 ? false : z12;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2071785021, i27, i15, "com.paytm.android.chat.ui.components.message.TransferPaymentMessage (TransferMessage.kt:119)");
            }
            final fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(24));
            float f13 = 8;
            float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f13));
            float f14 = 12;
            float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f14));
            if (message.eLbhX59K()) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(80);
                i16 = 16;
            } else {
                i16 = 16;
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(16);
            }
            float fQLLw0g3 = message.eLbhX59K() ? fxz8mb.GU39Hcg.qLLw0g(i16) : fxz8mb.GU39Hcg.qLLw0g(80);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new androidx.compose.animation.core.Kuh1mAB7((message.eLbhX59K() && z11) ? FtzTzIH2.Collapsed : FtzTzIH2.Expanded);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.animation.core.Kuh1mAB7 kuh1mAB7 = (androidx.compose.animation.core.Kuh1mAB7) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.core.ROakya rOakyaIvfTYNl = androidx.compose.animation.core.CPitRVD.ivfTYNl(kuh1mAB7, "ribbon", sFMiYaMK94T, androidx.compose.animation.core.Kuh1mAB7.zDWsfFRp | 48, 0);
            RFQ3AA8 rfq3aa8 = RFQ3AA8.njNibPNp;
            androidx.compose.animation.core.Wg91SLQ wg91SLQRjljd6i = androidx.compose.animation.core.FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE);
            FtzTzIH2 ftzTzIH2 = (FtzTzIH2) rOakyaIvfTYNl.oZ7qYn();
            sFMiYaMK94T.rJCQt16(573244322);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(573244322, 0, -1, "com.paytm.android.chat.ui.components.message.TransferPaymentMessage.<anonymous> (TransferMessage.kt:134)");
            }
            int[] iArr = LNd998w.eszJ2B0a;
            int i28 = iArr[ftzTzIH2.ordinal()];
            if (i28 == 1) {
                f10 = 0.0f;
            } else {
                if (i28 != i13) {
                    throw new NoWhenBranchMatchedException();
                }
                f10 = 1.0f;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYaMK94T.uYRSwDm();
            Float fValueOf = Float.valueOf(f10);
            FtzTzIH2 ftzTzIH3 = (FtzTzIH2) rOakyaIvfTYNl.mTWLV();
            sFMiYaMK94T.rJCQt16(573244322);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(573244322, 0, -1, "com.paytm.android.chat.ui.components.message.TransferPaymentMessage.<anonymous> (TransferMessage.kt:134)");
            }
            int i29 = iArr[ftzTzIH3.ordinal()];
            if (i29 == 1) {
                f11 = 0.0f;
            } else {
                if (i29 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                f11 = 1.0f;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.QwG7ExJ qwG7ExJELbhX59K = androidx.compose.animation.core.CPitRVD.eLbhX59K(rOakyaIvfTYNl, fValueOf, Float.valueOf(f11), (androidx.compose.animation.core.EY5bX) rfq3aa8.invoke(rOakyaIvfTYNl.uYRSwDm(), sFMiYaMK94T, 0), wg91SLQRjljd6i, "ribbon", sFMiYaMK94T, 196608);
            if (message.gA0EO() == 0) {
                sFMiYaMK94T.rJCQt16(-1866128971);
                if (message.eLbhX59K()) {
                    sFMiYaMK94T.rJCQt16(-1866100606);
                    i17 = 0;
                    jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.sky, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    i17 = 0;
                    sFMiYaMK94T.rJCQt16(-1866034018);
                    jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
            } else {
                i17 = 0;
                sFMiYaMK94T.rJCQt16(-1865957510);
                jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNoticeWeak, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            long jRtsRj2 = AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, i17);
            boolean z19 = (!z11 || z18) && message.gA0EO() == 0;
            sFMiYaMK94T.rJCQt16(1879482525);
            ComposeList composeListN84TFkA9 = message.n84TFkA9();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(composeListN84TFkA9, 10)), 16));
            Iterator it2 = composeListN84TFkA9.iterator();
            while (it2.hasNext()) {
                C2.N1vNRFSd n1vNRFSd = (C2.N1vNRFSd) it2.next();
                Iterator it3 = it2;
                Pair pair = TuplesKt.to(n1vNRFSd.eszJ2B0a(), f4bPf(n1vNRFSd.aXYSYCVY(), sFMiYaMK94T, 0));
                linkedHashMap3.put(pair.getFirst(), pair.getSecond());
                it2 = it3;
                jRtsRj = jRtsRj;
            }
            long j10 = jRtsRj;
            sFMiYaMK94T.uYRSwDm();
            ComposeList<C2.MY3jR> composeListOyaOvpOs = message.oyaOvpOs();
            sFMiYaMK94T.rJCQt16(1879486397);
            if (composeListOyaOvpOs == null) {
                linkedHashMap = linkedHashMap3;
                linkedHashMap2 = null;
            } else {
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(composeListOyaOvpOs, 10)), 16));
                for (C2.MY3jR mY3jR2 : composeListOyaOvpOs) {
                    LinkedHashMap linkedHashMap5 = linkedHashMap3;
                    Pair pair2 = TuplesKt.to(mY3jR2.eszJ2B0a(), f4bPf(mY3jR2.aXYSYCVY(), sFMiYaMK94T, 0));
                    linkedHashMap4.put(pair2.getFirst(), pair2.getSecond());
                    linkedHashMap3 = linkedHashMap5;
                }
                linkedHashMap = linkedHashMap3;
                linkedHashMap2 = linkedHashMap4;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                interfaceC0503RFQ3AA8 = null;
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                interfaceC0503RFQ3AA8 = null;
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            boolean zAreEqual = Intrinsics.areEqual(messageIdToHighLight, message.zPJpxWz());
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, interfaceC0503RFQ3AA8), interfaceC0503RFQ3AA8, false, 3, interfaceC0503RFQ3AA8);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            LinkedHashMap linkedHashMap6 = linkedHashMap2;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
            Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), null, false, 3, null);
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR3.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.SvaBAkIt
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return QwG7ExJ.nyeBEo(lNd998w, fjjWA4N, (androidx.compose.ui.JQAVH) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhETQUrp2, zAreEqual, (Function1) objSgXstV3);
            if (z10) {
                fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f13);
                i18 = 2;
            } else {
                i18 = 2;
                fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(2);
            }
            float f15 = i18;
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhVY04b, fQLLw0g, fQLLw0g2, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(f15));
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz = message.eLbhX59K() ? mY3jR4.zPJpxWz() : mY3jR4.qLLw0g();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), aAnYcstZPJpxWz, sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
            Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            H2DWl hicDZW = message.eLbhX59K() ? new com.paytm.android.chat.utils.compose.HicDZW(z10, fWsnPLH, fWsnPLH2, fWsnPLH3) : new com.paytm.android.chat.utils.compose.MY3jR(z10, fWsnPLH, fWsnPLH2, fWsnPLH3);
            androidx.compose.ui.RFQ3AA8 rfq3aa8Osx7Pl0E = message.eLbhX59K() ? mY3jR4.osx7Pl0E() : mY3jR4.oZ7qYn();
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR6, androidx.compose.foundation.layout.FsJiNjAN.Min), hicDZW);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8Osx7Pl0E, false);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            Function0 function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            String str3 = message.eLbhX59K() ? "mlp-chat-transfer-message-sender" : "mlp-chat-transfer-message-receiver";
            androidx.compose.ui.JQAVH jqavhEImdmIyv = androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR6, androidx.compose.foundation.layout.FsJiNjAN.Max), fxz8mb.GU39Hcg.qLLw0g(231), 0.0f, 2, null);
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            boolean zELbhX59K = message.eLbhX59K();
            sFMiYaMK94T.rJCQt16(-1510837082);
            if (message.gA0EO() != 0) {
                z14 = false;
                jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
            } else if (message.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(408796519);
                z14 = false;
                jIvfTYNl = AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                z14 = false;
                sFMiYaMK94T.rJCQt16(408923557);
                jIvfTYNl = AppUtilKt.rtsRj(Kc.AAnYcst.borderOffset1Medium, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.uYRSwDm();
            float f16 = 1;
            jqavh3 = jqavh5;
            float f17 = 16;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(jqavhEImdmIyv, zELbhX59K, z10, j10, jIvfTYNl, fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(f16), (256 & 256) != 0 ? false : false), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f17), 2, null), false, null, onClick, 3, null), str3);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
            Function0 function0EszJ2B0a4 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            C2.GU39Hcg gU39HcgEImdmIyv = message.eImdmIyv();
            if (gU39HcgEImdmIyv != null && (strZDWsfFRp = gU39HcgEImdmIyv.osx7Pl0E()) != null) {
                str2 = strZDWsfFRp;
            } else if (gU39HcgEImdmIyv != null) {
                String strZDWsfFRp = gU39HcgEImdmIyv.zDWsfFRp();
                str2 = strZDWsfFRp;
            } else {
                str2 = null;
            }
            final String strDUI84 = gU39HcgEImdmIyv != null ? gU39HcgEImdmIyv.dUI84() : null;
            if (gU39HcgEImdmIyv == null || str2 == null || StringsKt.isBlank(str2)) {
                function1 = onReplyMessageClick;
                sFMiYa2 = sFMiYaMK94T;
                mY3jR = mY3jR6;
                i19 = 4;
                f12 = 0.0f;
                sFMiYa2.rJCQt16(-716763711);
                i20 = 10;
                i21 = 6;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(10)), sFMiYa2, 6);
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-718287764);
                sFMiYaMK94T.rJCQt16(1849434622);
                Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR3.eszJ2B0a()) {
                    function1 = onReplyMessageClick;
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.A1EmNsWL
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return QwG7ExJ.jdF33N(strDUI84, function1);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    function1 = onReplyMessageClick;
                }
                final Function0 function2 = (Function0) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                String strOZ7qYn = message.eImdmIyv().oZ7qYn();
                long jRtsRj3 = com.paytm.android.chat.Bv3FS.rtsRj(androidx.compose.ui.graphics.ANa7XE.aXYSYCVY, message.eImdmIyv().eLbhX59K());
                long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.dim, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                i19 = 4;
                mY3jR = mY3jR6;
                f12 = 0.0f;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR6, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 5, null), 0.0f, 1, null);
                boolean z20 = strDUI84 != null;
                sFMiYaMK94T.rJCQt16(5004770);
                Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR3.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.AWBQ0Hz
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return QwG7ExJ.gA0EO(function2, (androidx.compose.ui.JQAVH) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                IGmZk.aXYSYCVY(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(NZ3tK.vY04b(jqavhOZ7qYn, z20, (Function1) objSgXstV5), "mlp-chat-transfer-message-reply"), strOZ7qYn, str2, null, jRtsRj3, jEszJ2B0a, message.eImdmIyv().ivfTYNl(), true, sFMiYaMK94T, 12585984, 0);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.uYRSwDm();
                i20 = 10;
                i21 = 6;
            }
            float f18 = i19;
            uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, mY3jR4.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 8, null), message.rtsRj(), message.yxejkub(), message.gA0EO(), jRtsRj2, sFMiYa2, 0);
            androidx.compose.foundation.text.LNd998w.eszJ2B0a(message.mTWLV(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, mY3jR4.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 8, null), "mlp-chat-transfer-message-title"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc(), jRtsRj2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), null, 0, false, 0, 0, linkedHashMap, null, sFMiYa2, 48, 760);
            sFMiYa2.rJCQt16(-992913389);
            if (!StringsKt.isBlank(message.jAM6dcNA())) {
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(message.jAM6dcNA(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, mY3jR4.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 8, null), "mlp-chat-transfer-message-description"), jRtsRj2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).ivfTYNl(), sFMiYa2, 48, 0, 65528);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-992892101);
            if (StringsKt.isBlank(message.mK94T())) {
                obj = null;
                i22 = 1;
            } else {
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f17), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 8, null), fxz8mb.GU39Hcg.qLLw0g(f16)), f12, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYa2, 0), new com.paytm.android.chat.ui.utils.RFQ3AA8(fxz8mb.GU39Hcg.qLLw0g(i20), null)), sFMiYa2, 0);
                androidx.compose.ui.JQAVH jqavhUTIfLNK1 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f17), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(5));
                i22 = 1;
                androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYa2;
                obj = null;
                c1pvtY(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavhUTIfLNK1, f12, 1, null), null, false, 3, null), "mlp-chat-transfer-message-sender-note"), jRtsRj2, message.mK94T(), sFMiYa3, 0, 0);
                sFMiYa2 = sFMiYa3;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, f12, i22, obj), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 8, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.ivfTYNl(), mY3jR4.eszJ2B0a(), sFMiYa2, 54);
            int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm);
            Function0 function0EszJ2B0a5 = mY3jR5.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a5);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
            Function2 function2AXYSYCVY5 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            if (message.eLbhX59K() && z13) {
                sFMiYa2.rJCQt16(-1541620547);
                final boolean z21 = message.bsO5Vo() == MessagePaymentStatus.IN_PROGRESS || message.bsO5Vo() == MessagePaymentStatus.PRE_PROCESSING_IN_PROGRESS;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
                int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR);
                Function0 function0EszJ2B0a6 = mY3jR5.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a6);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a6 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdOZ7qYn3, mY3jR5.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR5.dUI84());
                Function2 function2AXYSYCVY6 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                    sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                    sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E6, mY3jR5.osx7Pl0E());
                final String strC1pvtY = !z21 ? message.c1pvtY() : "";
                final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_pay_again, sFMiYa2, 0);
                sFMiYa2.rJCQt16(5004770);
                boolean z22 = (i27 & 112) == 32;
                Object objSgXstV6 = sFMiYa2.sgXstV();
                if (z22 || objSgXstV6 == mY3jR3.eszJ2B0a()) {
                    Function0 function3 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.XVd5q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return QwG7ExJ.fk0tr(z21, strC1pvtY, strAXYSYCVY, onPayClick, onSplitClick);
                        }
                    };
                    sFMiYa2.z3luKc(function3);
                    objSgXstV6 = function3;
                }
                sFMiYa2.uYRSwDm();
                int i30 = Kc.AAnYcst.borderPrimaryStrong;
                boolean z23 = z21;
                bv3FS = bv3FS2;
                jAM6dcNA(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(mY3jR, fxz8mb.GU39Hcg.qLLw0g(75), f12, 2, null), mY3jR4.ivfTYNl()), "mlp-chat-transfer-message-pay-again-cta"), strC1pvtY, AppUtilKt.rtsRj(i30, sFMiYa2, 0), z23, (Function0) objSgXstV6, sFMiYa2, 0, 0);
                sFMiYa2.rJCQt16(-1631678423);
                if (z23) {
                    androidx.compose.material3.ZQB7k.aXYSYCVY(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS.dUI84(mY3jR, mY3jR4.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(20)), "mlp-chat-transfer-message-pay-again-cta-loading"), AppUtilKt.rtsRj(i30, sFMiYa2, 0), fxz8mb.GU39Hcg.qLLw0g(f15), 0L, 0, sFMiYa2, 384, 24);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            } else {
                bv3FS = bv3FS2;
                sFMiYa2.rJCQt16(-1539122784);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(mY3jR, sFMiYa2, i21);
                sFMiYa2.uYRSwDm();
            }
            JmXmcSi.uYRSwDm(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, null, false, 3, null), mY3jR4.eszJ2B0a()), message.fk0tr(), message.gA0EO() == 0 ? message.sMxPLer() : null, message.eLbhX59K(), message.ceTXybVl(), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYa2, 0), sFMiYa2, 0, 0);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.rJCQt16(-1510519157);
            if (z19) {
                mTWLV(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.dUI84(bv3FS.dUI84(mY3jR, mY3jR4.aXYSYCVY()), egsKh(qwG7ExJELbhX59K)), "mlp-chat-transfer-message-colored-lines"), sFMiYa2, 0, 0);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-1510507597);
            if (message.jdF33N()) {
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.VX4rr.aXYSYCVY(bv3FS.dUI84(mY3jR, mY3jR4.osx7Pl0E()), fxz8mb.GU39Hcg.qLLw0g(-fxz8mb.GU39Hcg.qLLw0g((float) 2.5d)), fxz8mb.GU39Hcg.qLLw0g(0)), fxz8mb.GU39Hcg.qLLw0g(63), fxz8mb.GU39Hcg.qLLw0g(56)), "mlp-chat-transfer-message-seal-of-trust");
                z15 = false;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(((Boolean) sFMiYa2.gA0EO(p007a3.LNd998w.osx7Pl0E())).booleanValue() ? com.paytm.android.chat.AXWzg4r.paytm_seal_dark : com.paytm.android.chat.AXWzg4r.paytm_seal, sFMiYa2, 0), null, jqavhEszJ2B0a3, null, null, 0.0f, null, sFMiYa2, 48, 120);
            } else {
                z15 = false;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            sFMiYa2.rJCQt16(-679683302);
            if (message.gA0EO() == 0 && message.uTIfLNK0() != null) {
                bsO5Vo(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "mlp-chat-transfer-message-payment-admin-message"), message.uTIfLNK0(), linkedHashMap6 != null ? ComposeMap.INSTANCE.eszJ2B0a(linkedHashMap6) : null, sFMiYa2, 6, 0);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            messageIdToHighLight = str;
            function0 = removeUniqueId;
            androidx.compose.animation.HicDZW.osx7Pl0E(zAreEqual, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, f12, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, f12, 3, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1730960421, true, new MY3jR(messageIdToHighLight, function0, fjjWA4N), sFMiYa2, 54), sFMiYa2, 200064, 18);
            sFMiYa2.dUI84();
            Boolean boolValueOf = Boolean.valueOf(z11);
            sFMiYa2.rJCQt16(-1633490746);
            if ((i27 & 7168) == 2048) {
                z15 = true;
            }
            boolean zANB31q = sFMiYa2.aNB31q(kuh1mAB7) | z15;
            Object objSgXstV7 = sFMiYa2.sgXstV();
            if (zANB31q || objSgXstV7 == mY3jR3.eszJ2B0a()) {
                z16 = z11;
                objSgXstV7 = new AAnYcst(z16, kuh1mAB7, null);
                sFMiYa2.z3luKc(objSgXstV7);
            } else {
                z16 = z11;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV7, sFMiYa2, (i27 >> 9) & 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z17 = z18;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final Function0 function4 = function0;
            final boolean z24 = z16;
            final Function1 function5 = function1;
            final String str4 = messageIdToHighLight;
            final androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.FgkUs1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return QwG7ExJ.z3luKc(jqavh6, message, z10, z24, str4, z17, z13, onPayClick, onSplitClick, function5, function4, onClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final void mTWLV(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1605070048);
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
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
        } else {
            jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1605070048, i12, -1, "com.paytm.android.chat.ui.components.message.ColoredLines (TransferMessage.kt:507)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 4;
            float f11 = 24;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10)), fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 2, null), r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 3, null)), AppUtilKt.rtsRj(Kc.AAnYcst.brandPrimaryStrong, sFMiYaMK94T, 0), null, 2, null), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(10), 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10)), r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 3, null)), AppUtilKt.rtsRj(Kc.AAnYcst.brandSecondaryStrong, sFMiYaMK94T, 0), null, 2, null), sFMiYaMK94T, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.O4Wup9pT
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QwG7ExJ.rJCQt16(jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit n84TFkA9(androidx.compose.ui.JQAVH jqavh, String str, long j10, boolean z10, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        jAM6dcNA(jqavh, str, j10, z10, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH nyeBEo(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.IWF8xU2q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QwG7ExJ.wtGiK9b(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
            }
        });
    }

    public static final Unit oyaOvpOs(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        mTWLV(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(boolean z10, Function0 function0) {
        if (!z10) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit sMxPLer(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.text.LNd998w lNd998w, ComposeMap composeMap, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        bsO5Vo(jqavh, lNd998w, composeMap, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void uYRSwDm(final androidx.compose.ui.JQAVH modifier, final String amount, final int i10, final int i11, final long j10, androidx.compose.runtime.SFMiYa sFMiYa, final int i12) {
        int i13;
        float fQLLw0g;
        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(amount, "amount");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1335234259);
        if ((i12 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(amount) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i11) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 24576) == 0) {
            i13 |= sFMiYaMK94T.bsO5Vo(j10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i13 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1335234259, i13, -1, "com.paytm.android.chat.ui.components.message.Amount (TransferMessage.kt:550)");
            }
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR.q1ORKN(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, modifier);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_rupee_symbol, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            int i14 = i13 >> 6;
            int i15 = i14 & 896;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(5), 0.0f, 0.0f, 13, null), "mlp-chat-amount-rupee-text"), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc(), sFMiYaMK94T, i15 | 48, 0, 65528);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(amount, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR3, "mlp-chat-message-amount"), j10, com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(i10, sFMiYaMK94T, i14 & 14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, ((i13 >> 3) & 14) | 196656 | i15, 0, 131024);
            if (i11 == 0) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(32);
            } else if (i11 != 1) {
                fQLLw0g = i11 != 2 ? fxz8mb.GU39Hcg.qLLw0g(40) : fxz8mb.GU39Hcg.qLLw0g(32);
            } else {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(24);
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 10, null), fQLLw0g), mY3jR.rjljd6i()), "mlp-chat-message-amount-icon-" + i11);
            if (i11 == 0) {
                sFMiYaMK94T.rJCQt16(133227964);
                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.txn_success_themed, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (i11 == 1) {
                sFMiYaMK94T.rJCQt16(133231450);
                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.failed_themed_v3, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (i11 != 2) {
                sFMiYaMK94T.rJCQt16(133237409);
                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_ic_rupee_money_bag, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(133234910);
                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.processing_themed_v3, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, jqavhEszJ2B0a, null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.DfHk7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QwG7ExJ.yxejkub(modifier, amount, i10, i11, j10, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit wtGiK9b(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        eTQUrp(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(androidx.compose.ui.JQAVH jqavh, String str, int i10, int i11, long j10, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        uYRSwDm(jqavh, str, i10, i11, j10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i12 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit z3luKc(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS bv3FS, boolean z10, boolean z11, String str, boolean z12, boolean z13, Function0 function0, Function0 function1, Function1 function2, Function0 function3, Function0 function4, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        mK94T(jqavh, bv3FS, z10, z11, str, z12, z13, function0, function1, function2, function3, function4, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), i12);
        return Unit.INSTANCE;
    }
}
