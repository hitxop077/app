package net.one97.paytm.passbook.common.compose;

import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class PI2oT3rO {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(76);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $itemId;
        final /* synthetic */ FtzTzIH2 $listState;
        final /* synthetic */ Function0<Unit> $onSwipeRevealedByUser;
        final /* synthetic */ androidx.compose.foundation.gestures.N1vNRFSd $state;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ Ref.ObjectRef njNibPNp;
            public final /* synthetic */ FtzTzIH2 vo5p9AUA;
            public final /* synthetic */ Function0 zYD7SXW6;

            public MY3jR(Ref.ObjectRef objectRef, FtzTzIH2 ftzTzIH2, String str, Function0 function0) {
                this.njNibPNp = objectRef;
                this.vo5p9AUA = ftzTzIH2;
                this.gmzPK = str;
                this.zYD7SXW6 = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(FjjWA4N fjjWA4N, Continuation continuation) {
                Function0 function0;
                FjjWA4N fjjWA4N2 = FjjWA4N.Open;
                boolean z10 = fjjWA4N == fjjWA4N2;
                boolean z11 = this.njNibPNp.element == fjjWA4N2;
                if (z10 && !z11 && !this.vo5p9AUA.zDWsfFRp(this.gmzPK) && (function0 = this.zYD7SXW6) != null) {
                    function0.invoke();
                }
                this.njNibPNp.element = fjjWA4N;
                this.vo5p9AUA.rjljd6i(this.gmzPK, fjjWA4N == fjjWA4N2);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, FtzTzIH2 ftzTzIH2, String str, Function0<Unit> function0, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$state = n1vNRFSd;
            this.$listState = ftzTzIH2;
            this.$itemId = str;
            this.$onSwipeRevealedByUser = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final FjjWA4N invokeSuspend$lambda$0(androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd) {
            return (FjjWA4N) n1vNRFSd.yxejkub();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$state, this.$listState, this.$itemId, this.$onSwipeRevealedByUser, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd = this.$state;
                kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = SvaBAkIt.rtsRj(new Function0() { // from class: net.one97.paytm.passbook.common.compose.IGmZk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PI2oT3rO.AAnYcst.invokeSuspend$lambda$0(n1vNRFSd);
                    }
                });
                MY3jR mY3jR = new MY3jR(objectRef, this.$listState, this.$itemId, this.$onSwipeRevealedByUser);
                this.label = 1;
                if (hicDZWRtsRj.collect(mY3jR, this) == coroutine_suspended) {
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
        final /* synthetic */ QwG7ExJ $isDragged$delegate;
        final /* synthetic */ String $itemId;
        final /* synthetic */ FtzTzIH2 $listState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(FtzTzIH2 ftzTzIH2, String str, QwG7ExJ qwG7ExJ, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$listState = ftzTzIH2;
            this.$itemId = str;
            this.$isDragged$delegate = qwG7ExJ;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$listState, this.$itemId, this.$isDragged$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (PI2oT3rO.uYRSwDm(this.$isDragged$delegate)) {
                this.$listState.osx7Pl0E(this.$itemId);
                this.$listState.oZ7qYn(this.$itemId);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements androidx.compose.runtime.UvR31Td {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ FtzTzIH2 eszJ2B0a;

        public RFQ3AA8(FtzTzIH2 ftzTzIH2, String str) {
            this.eszJ2B0a = ftzTzIH2;
            this.aXYSYCVY = str;
        }

        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
            this.eszJ2B0a.uTIfLNK0(this.aXYSYCVY);
        }
    }

    public static final ZIAa4n bsO5Vo(int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ZIAa4n zIAa4n;
        sFMiYa.rJCQt16(1370580321);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1370580321, i12, -1, "net.one97.paytm.passbook.common.compose.getSwipeActionPalette (SwipeRevealItem.kt:214)");
        }
        boolean z10 = i11 <= 1 || i10 == i11 + (-1);
        boolean z11 = i11 > 1 && i10 == i11 + (-2);
        if (z10) {
            sFMiYa.rJCQt16(-296918678);
            zIAa4n = new ZIAa4n(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYa, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.iconUniversalStrong, sFMiYa, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textUniversalStrong, sFMiYa, 0), null);
            sFMiYa.uYRSwDm();
        } else if (z11) {
            sFMiYa.rJCQt16(-296907802);
            zIAa4n = new ZIAa4n(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundOffset2Strong, sFMiYa, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.iconPrimaryMedium, sFMiYa, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textPrimaryMedium, sFMiYa, 0), null);
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(-296897276);
            zIAa4n = new ZIAa4n(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundOffset2Weak, sFMiYa, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.iconNeutralStrong, sFMiYa, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), null);
            sFMiYa.uYRSwDm();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return zIAa4n;
    }

    public static final Unit jAM6dcNA(float f10, androidx.compose.foundation.gestures.AXWzg4r DraggableAnchors) {
        Intrinsics.checkNotNullParameter(DraggableAnchors, "$this$DraggableAnchors");
        DraggableAnchors.eszJ2B0a(FjjWA4N.Closed, 0.0f);
        DraggableAnchors.eszJ2B0a(FjjWA4N.Open, -f10);
        return Unit.INSTANCE;
    }

    public static final fxz8mb.SFMiYa mTWLV(androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, fxz8mb.LNd998w offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        float fRtsRj = n1vNRFSd.rtsRj();
        return fxz8mb.SFMiYa.aXYSYCVY(fxz8mb.U080F.eszJ2B0a(Float.isNaN(fRtsRj) ? 0 : MathKt.roundToInt(fRtsRj), 0));
    }

    public static final float oyaOvpOs(fxz8mb.LNd998w lNd998w) {
        return lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(125));
    }

    public static final Unit q1ORKN(androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, androidx.compose.foundation.gestures.O5Z56VT6 o5z56vt6) {
        androidx.compose.foundation.gestures.N1vNRFSd.ceTXybVl(n1vNRFSd, o5z56vt6, null, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(String str, List list, Function1 function1, FtzTzIH2 ftzTzIH2, androidx.compose.ui.JQAVH jqavh, Function0 function0, boolean z10, boolean z11, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zPJpxWz(str, list, function1, ftzTzIH2, jqavh, function0, z10, z11, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(String str, List list, Function1 function1, FtzTzIH2 ftzTzIH2, androidx.compose.ui.JQAVH jqavh, Function0 function0, boolean z10, boolean z11, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zPJpxWz(str, list, function1, ftzTzIH2, jqavh, function0, z10, z11, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final float rtsRj(float f10) {
        return f10 * 0.5f;
    }

    public static final androidx.compose.runtime.UvR31Td uTIfLNK0(FtzTzIH2 ftzTzIH2, String str, androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, androidx.compose.runtime.O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        ftzTzIH2.qLLw0g(str, n1vNRFSd);
        return new RFQ3AA8(ftzTzIH2, str);
    }

    public static final boolean uYRSwDm(QwG7ExJ qwG7ExJ) {
        return ((Boolean) qwG7ExJ.getValue()).booleanValue();
    }

    public static final Unit yxejkub(Function1 function1, p202gi.LNd998w lNd998w) {
        function1.invoke(lNd998w);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x014a  */
    /* JADX WARN: Code duplicated, block: B:105:0x014f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0151  */
    /* JADX WARN: Code duplicated, block: B:108:0x0155  */
    /* JADX WARN: Code duplicated, block: B:110:0x0158  */
    /* JADX WARN: Code duplicated, block: B:113:0x015f  */
    /* JADX WARN: Code duplicated, block: B:116:0x016b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0180  */
    /* JADX WARN: Code duplicated, block: B:121:0x0197  */
    /* JADX WARN: Code duplicated, block: B:123:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:130:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:135:0x0227  */
    /* JADX WARN: Code duplicated, block: B:138:0x0230  */
    /* JADX WARN: Code duplicated, block: B:140:0x0241  */
    /* JADX WARN: Code duplicated, block: B:142:0x0274  */
    /* JADX WARN: Code duplicated, block: B:144:0x027c  */
    /* JADX WARN: Code duplicated, block: B:147:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cc A[Catch: all -> 0x02d1, TryCatch #0 {all -> 0x02d1, blocks: (B:157:0x02c6, B:159:0x02cc, B:163:0x02d4), top: B:302:0x02c6 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x02d4 A[Catch: all -> 0x02d1, TRY_LEAVE, TryCatch #0 {all -> 0x02d1, blocks: (B:157:0x02c6, B:159:0x02cc, B:163:0x02d4), top: B:302:0x02c6 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0328  */
    /* JADX WARN: Code duplicated, block: B:170:0x0330  */
    /* JADX WARN: Code duplicated, block: B:173:0x034d  */
    /* JADX WARN: Code duplicated, block: B:174:0x034f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0355  */
    /* JADX WARN: Code duplicated, block: B:178:0x0357  */
    /* JADX WARN: Code duplicated, block: B:181:0x0364  */
    /* JADX WARN: Code duplicated, block: B:183:0x036c  */
    /* JADX WARN: Code duplicated, block: B:186:0x038e  */
    /* JADX WARN: Code duplicated, block: B:189:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:190:0x03be  */
    /* JADX WARN: Code duplicated, block: B:193:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:194:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:197:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:199:0x03db  */
    /* JADX WARN: Code duplicated, block: B:202:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:203:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:206:0x0401  */
    /* JADX WARN: Code duplicated, block: B:207:0x0403  */
    /* JADX WARN: Code duplicated, block: B:210:0x040c  */
    /* JADX WARN: Code duplicated, block: B:211:0x040e  */
    /* JADX WARN: Code duplicated, block: B:214:0x0416  */
    /* JADX WARN: Code duplicated, block: B:218:0x0422  */
    /* JADX WARN: Code duplicated, block: B:221:0x0483  */
    /* JADX WARN: Code duplicated, block: B:224:0x048f  */
    /* JADX WARN: Code duplicated, block: B:225:0x0493  */
    /* JADX WARN: Code duplicated, block: B:228:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:230:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:233:0x04db  */
    /* JADX WARN: Code duplicated, block: B:234:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:237:0x0533  */
    /* JADX WARN: Code duplicated, block: B:240:0x053f  */
    /* JADX WARN: Code duplicated, block: B:241:0x0543  */
    /* JADX WARN: Code duplicated, block: B:244:0x0562  */
    /* JADX WARN: Code duplicated, block: B:246:0x0570  */
    /* JADX WARN: Code duplicated, block: B:249:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:252:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:253:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:256:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:258:0x0600  */
    /* JADX WARN: Code duplicated, block: B:262:0x062c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0636  */
    /* JADX WARN: Code duplicated, block: B:267:0x0659  */
    /* JADX WARN: Code duplicated, block: B:268:0x065b  */
    /* JADX WARN: Code duplicated, block: B:271:0x0667  */
    /* JADX WARN: Code duplicated, block: B:273:0x066f  */
    /* JADX WARN: Code duplicated, block: B:277:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:279:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:282:0x072d  */
    /* JADX WARN: Code duplicated, block: B:285:0x0739  */
    /* JADX WARN: Code duplicated, block: B:286:0x073d  */
    /* JADX WARN: Code duplicated, block: B:289:0x075c  */
    /* JADX WARN: Code duplicated, block: B:291:0x076a  */
    /* JADX WARN: Code duplicated, block: B:294:0x079b  */
    /* JADX WARN: Code duplicated, block: B:298:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:306:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:78:0x0104  */
    /* JADX WARN: Code duplicated, block: B:80:0x010a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:83:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x011b  */
    /* JADX WARN: Code duplicated, block: B:88:0x011e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0122  */
    /* JADX WARN: Code duplicated, block: B:92:0x0128  */
    /* JADX WARN: Code duplicated, block: B:93:0x012b  */
    public static final void zPJpxWz(final String itemId, final List swipeItems, final Function1 onSwipeAction, final FtzTzIH2 listState, androidx.compose.ui.JQAVH jqavh, Function0 function0, boolean z10, boolean z11, final Function2 content, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        int i15;
        final boolean z12;
        int i16;
        int i17;
        boolean z13;
        int i18;
        int i19;
        Function0 function1;
        androidx.compose.ui.JQAVH jqavhOZ7qYn;
        androidx.compose.ui.JQAVH jqavh3;
        Function0 function2;
        final fxz8mb.LNd998w lNd998w;
        List listAsReversed;
        final float size;
        boolean zOyaOvpOs;
        Object objSgXstV;
        final androidx.compose.foundation.gestures.O5Z56VT6 o5z56vt6EszJ2B0a;
        boolean zN84TFkA9;
        Object objSgXstV2;
        androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp;
        Function1 function1OZ7qYn;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E;
        FjjWA4N fjjWA4N;
        final androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd;
        boolean zMTWLV;
        Object objSgXstV3;
        int i20;
        boolean z14;
        int i21;
        boolean z15;
        boolean zMTWLV2;
        Object objSgXstV4;
        Object objSgXstV5;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2;
        QwG7ExJ qwG7ExJEszJ2B0a;
        boolean z16;
        boolean z17;
        boolean z18;
        Object objSgXstV6;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        Object objSgXstV7;
        androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd2;
        Function0 function3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        H2DWl h2DWlEszJ2B0a;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        int i22;
        boolean zMTWLV3;
        Object objSgXstV8;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        final Function0 function4;
        final androidx.compose.ui.JQAVH jqavh4;
        final p202gi.LNd998w lNd998w2;
        boolean z23;
        boolean zANB31q;
        Object objSgXstV9;
        int iEszJ2B0a5;
        Function0 function0EszJ2B0a5;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5;
        Function2 function2AXYSYCVY5;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        final boolean z24;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo2;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(swipeItems, "swipeItems");
        Intrinsics.checkNotNullParameter(onSwipeAction, "onSwipeAction");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-30945889);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = i10 | (sFMiYaMK94T.mTWLV(itemId) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(swipeItems) ? 32 : 16;
        }
        int i23 = i12;
        if ((i11 & 4) != 0) {
            i23 |= 384;
        } else if ((i10 & 384) == 0) {
            i23 |= sFMiYaMK94T.aNB31q(onSwipeAction) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i23 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i23 |= sFMiYaMK94T.mTWLV(listState) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i24 = i11 & 16;
        if (i24 == 0) {
            if ((i10 & 24576) == 0) {
                jqavh2 = jqavh;
                i23 |= sFMiYaMK94T.mTWLV(jqavh2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                i23 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i23 |= i14;
            }
            i15 = i11 & 64;
            if (i15 != 0) {
                i23 |= 1572864;
                z12 = z10;
            } else {
                z12 = z10;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i23 |= i16;
                }
            }
            i17 = 128 & i11;
            if (i17 != 0) {
                i23 |= 12582912;
                z13 = z11;
            } else {
                z13 = z11;
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.rtsRj(z13)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i23 |= i18;
                }
            }
            if ((i11 & 256) != 0) {
                i23 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(content)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i23 |= i19;
            }
            if ((38347923 & i23) == 38347922 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i24 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i15 != 0) {
                    z12 = false;
                }
                if (i17 != 0) {
                    z13 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-30945889, i23, -1, "net.one97.paytm.passbook.common.compose.SwipeRevealItem (SwipeRevealItem.kt:63)");
                }
                if (z12) {
                    jqavhOZ7qYn = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                } else {
                    jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                }
                jqavh3 = jqavhOZ7qYn;
                sFMiYaMK94T.rJCQt16(186962123);
                if (swipeItems.isEmpty()) {
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                        sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                        sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    content.invoke(sFMiYaMK94T, Integer.valueOf((i23 >> 24) & 14));
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Function0 function5 = function1;
                        final androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                        final boolean z25 = z13;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Ctz0A
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PI2oT3rO.qLLw0g(itemId, swipeItems, onSwipeAction, listState, jqavh5, function5, z12, z25, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                function2 = function1;
                boolean z26 = z12;
                sFMiYaMK94T.uYRSwDm();
                lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                float fWsnPLH = lNd998w.wsnPLH(eszJ2B0a);
                listAsReversed = CollectionsKt.asReversed(swipeItems);
                size = fWsnPLH * listAsReversed.size();
                sFMiYaMK94T.rJCQt16(186976378);
                zOyaOvpOs = sFMiYaMK94T.oyaOvpOs(size);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zOyaOvpOs || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.OhhnIqrf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PI2oT3rO.jAM6dcNA(size, (androidx.compose.foundation.gestures.AXWzg4r) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                o5z56vt6EszJ2B0a = androidx.compose.foundation.gestures.RFQ3AA8.eszJ2B0a((Function1) objSgXstV);
                int size2 = listAsReversed.size();
                sFMiYaMK94T.rJCQt16(186980131);
                zN84TFkA9 = sFMiYaMK94T.n84TFkA9(size2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
                    lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
                    if (lx1jIZDWsfFRp != null) {
                        function1OZ7qYn = lx1jIZDWsfFRp.oZ7qYn();
                    } else {
                        function1OZ7qYn = null;
                    }
                    lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
                    try {
                        if (listState.dUI84(itemId)) {
                            fjjWA4N = FjjWA4N.Open;
                        } else {
                            fjjWA4N = FjjWA4N.Closed;
                        }
                        FjjWA4N fjjWA4N2 = fjjWA4N;
                        mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                        objSgXstV2 = new androidx.compose.foundation.gestures.N1vNRFSd(fjjWA4N2, o5z56vt6EszJ2B0a, new Function1() { // from class: net.one97.paytm.passbook.common.compose.MCUSO
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Float.valueOf(PI2oT3rO.rtsRj(((Float) obj).floatValue()));
                            }
                        }, new Function0() { // from class: net.one97.paytm.passbook.common.compose.HUwff
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(PI2oT3rO.oyaOvpOs(lNd998w));
                            }
                        }, androidx.compose.animation.core.JQAVH.uYRSwDm(350, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), androidx.compose.animation.ZQB7k.eLbhX59K(lNd998w), null, 64, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } catch (Throwable th2) {
                        mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                        throw th2;
                    }
                }
                n1vNRFSd = (androidx.compose.foundation.gestures.N1vNRFSd) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(186999443);
                zMTWLV = sFMiYaMK94T.mTWLV(n1vNRFSd) | sFMiYaMK94T.aNB31q(o5z56vt6EszJ2B0a);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.LzHtV
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PI2oT3rO.q1ORKN(n1vNRFSd, o5z56vt6EszJ2B0a);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV3, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(187002123);
                i20 = i23 & 7168;
                if (i20 == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                i21 = i23 & 14;
                if (i21 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zMTWLV2 = z14 | z15 | sFMiYaMK94T.mTWLV(n1vNRFSd);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ANa7XE
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PI2oT3rO.uTIfLNK0(listState, itemId, n1vNRFSd, (androidx.compose.runtime.O0DWnU) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.aXYSYCVY(itemId, n1vNRFSd, (Function1) objSgXstV4, sFMiYaMK94T, i21);
                sFMiYaMK94T.rJCQt16(187006222);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                    objSgXstV5 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJEszJ2B0a = androidx.compose.foundation.interaction.LNd998w.eszJ2B0a(vVpVRy, sFMiYaMK94T, 6);
                Boolean boolValueOf = Boolean.valueOf(uYRSwDm(qwG7ExJEszJ2B0a));
                sFMiYaMK94T.rJCQt16(187010947);
                boolean zMTWLV4 = sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
                if (i20 == 2048) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z27 = zMTWLV4 | z16;
                if (i21 == 4) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = z27 | z17;
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (z18 || objSgXstV6 == mY3jR2.eszJ2B0a()) {
                    objSgXstV6 = new MY3jR(listState, itemId, qwG7ExJEszJ2B0a, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(itemId, boolValueOf, (Function2) objSgXstV6, sFMiYaMK94T, i21);
                sFMiYaMK94T.rJCQt16(187017902);
                boolean zMTWLV5 = sFMiYaMK94T.mTWLV(n1vNRFSd);
                if (i20 == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z28 = z19 | zMTWLV5;
                if (i21 == 4) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean z29 = z28 | z20;
                if ((458752 & i23) == 131072) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                z22 = z29 | z21;
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (!z22 || objSgXstV7 == mY3jR2.eszJ2B0a()) {
                    AAnYcst aAnYcst = new AAnYcst(n1vNRFSd, listState, itemId, function2, null);
                    n1vNRFSd2 = n1vNRFSd;
                    function3 = function2;
                    sFMiYaMK94T.z3luKc(aAnYcst);
                    objSgXstV7 = aAnYcst;
                } else {
                    function3 = function2;
                    n1vNRFSd2 = n1vNRFSd;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                n1vNRFSd3 = n1vNRFSd2;
                androidx.compose.runtime.CWlPQz9u.ivfTYNl(itemId, listState, n1vNRFSd3, (Function2) objSgXstV7, sFMiYa2, i21 | ((i23 >> 6) & 112));
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
                androidx.compose.foundation.layout.FsJiNjAN fsJiNjAN = androidx.compose.foundation.layout.FsJiNjAN.Min;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavhOZ7qYn2, fsJiNjAN), "net.one97.paytm:id/swipe-reveal-container");
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR5.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (z13) {
                    h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(bv3FS2.dUI84(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavh3, fsJiNjAN), mY3jR4.uTIfLNK0()), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYa2, 0), null, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp);
                function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
                function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(bv3FS2.dUI84(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR4.osx7Pl0E()), 0.0f, 1, null), "net.one97.paytm:id/swipe-action-row");
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR4.rjljd6i(), sFMiYa2, 48);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a2);
                function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
                function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYa2.rJCQt16(418755509);
                i22 = 0;
                for (Object obj : listAsReversed) {
                    int i25 = i22 + 1;
                    if (i22 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    lNd998w2 = (p202gi.LNd998w) obj;
                    ZIAa4n zIAa4nBsO5Vo = bsO5Vo(i22, listAsReversed.size(), sFMiYa2, 0);
                    long jAXYSYCVY = zIAa4nBsO5Vo.aXYSYCVY();
                    long jELbhX59K = zIAa4nBsO5Vo.eLbhX59K();
                    sFMiYa2.rJCQt16(-1395804242);
                    if ((i23 & 896) == 256) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    zANB31q = z23 | sFMiYa2.aNB31q(lNd998w2);
                    objSgXstV9 = sFMiYa2.sgXstV();
                    if (zANB31q || objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV9 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.CpUzy
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PI2oT3rO.yxejkub(onSwipeAction, lNd998w2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV9);
                    }
                    sFMiYa2.uYRSwDm();
                    Wg91SLQ.eLbhX59K(lNd998w2, jAXYSYCVY, jELbhX59K, (Function0) objSgXstV9, androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, eszJ2B0a), 0.0f, 1, null), zIAa4nBsO5Vo.eszJ2B0a(), null, 2, null), sFMiYa2, 0, 0);
                    i22 = i25;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null);
                sFMiYa2.rJCQt16(-79990284);
                zMTWLV3 = sFMiYa2.mTWLV(n1vNRFSd3);
                objSgXstV8 = sFMiYa2.sgXstV();
                if (zMTWLV3 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV8 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IvVqPzQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PI2oT3rO.mTWLV(n1vNRFSd3, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV8);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.gestures.RFQ3AA8.zPJpxWz(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhOZ7qYn3, (Function1) objSgXstV8), n1vNRFSd3, androidx.compose.foundation.gestures.AliKj1I.Horizontal, false, vVpVRy, null, false, 52, null).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR6, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYa2, 0), null, 2, null)), "net.one97.paytm:id/swipe-content");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a4 = mY3jR7.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn4, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp5, mY3jR7.dUI84());
                function2AXYSYCVY4 = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E5, mY3jR7.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                content.invoke(sFMiYa2, Integer.valueOf((i23 >> 24) & 14));
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z12 = z26;
                function4 = function3;
                jqavh4 = jqavh6;
            } else {
                sFMiYaMK94T.qLLw0g();
                function4 = function0;
                jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
            }
            z24 = z13;
            oTtpwHNyeBEo2 = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.IDClkQ0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return PI2oT3rO.rJCQt16(itemId, swipeItems, onSwipeAction, listState, jqavh4, function4, z12, z24, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i23 |= 24576;
        jqavh2 = jqavh;
        i13 = i11 & 32;
        if (i13 != 0) {
            i23 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.aNB31q(function0)) {
                i14 = 131072;
            } else {
                i14 = 65536;
            }
            i23 |= i14;
        }
        i15 = i11 & 64;
        if (i15 != 0) {
            i23 |= 1572864;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.rtsRj(z12)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i23 |= i16;
            }
        }
        i17 = 128 & i11;
        if (i17 != 0) {
            i23 |= 12582912;
            z13 = z11;
        } else {
            z13 = z11;
            if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.rtsRj(z13)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i23 |= i18;
            }
        }
        if ((i11 & 256) != 0) {
            i23 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            if (sFMiYaMK94T.aNB31q(content)) {
                i19 = 67108864;
            } else {
                i19 = 33554432;
            }
            i23 |= i19;
        }
        if ((38347923 & i23) == 38347922) {
            if (i24 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i15 != 0) {
                z12 = false;
            }
            if (i17 != 0) {
                z13 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-30945889, i23, -1, "net.one97.paytm.passbook.common.compose.SwipeRevealItem (SwipeRevealItem.kt:63)");
            }
            if (z12) {
                jqavhOZ7qYn = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), CuakH3s9.eLbhX59K(), 0.0f, 2, null);
            } else {
                jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            }
            jqavh3 = jqavhOZ7qYn;
            sFMiYaMK94T.rJCQt16(186962123);
            if (swipeItems.isEmpty()) {
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a5 = mY3jR8.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdOZ7qYn5, mY3jR8.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp6, mY3jR8.dUI84());
                function2AXYSYCVY5 = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv()) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                } else {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E6, mY3jR8.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                content.invoke(sFMiYaMK94T, Integer.valueOf((i23 >> 24) & 14));
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final Function0 function6 = function1;
                    final androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                    final boolean z210 = z13;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Ctz0A
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return PI2oT3rO.qLLw0g(itemId, swipeItems, onSwipeAction, listState, jqavh7, function6, z12, z210, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function2 = function1;
            boolean z211 = z12;
            sFMiYaMK94T.uYRSwDm();
            lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float fWsnPLH2 = lNd998w.wsnPLH(eszJ2B0a);
            listAsReversed = CollectionsKt.asReversed(swipeItems);
            size = fWsnPLH2 * listAsReversed.size();
            sFMiYaMK94T.rJCQt16(186976378);
            zOyaOvpOs = sFMiYaMK94T.oyaOvpOs(size);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zOyaOvpOs) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.OhhnIqrf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.jAM6dcNA(size, (androidx.compose.foundation.gestures.AXWzg4r) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.OhhnIqrf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.jAM6dcNA(size, (androidx.compose.foundation.gestures.AXWzg4r) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            o5z56vt6EszJ2B0a = androidx.compose.foundation.gestures.RFQ3AA8.eszJ2B0a((Function1) objSgXstV);
            int size3 = listAsReversed.size();
            sFMiYaMK94T.rJCQt16(186980131);
            zN84TFkA9 = sFMiYaMK94T.n84TFkA9(size3);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zN84TFkA9) {
                mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
                lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
                if (lx1jIZDWsfFRp != null) {
                    function1OZ7qYn = lx1jIZDWsfFRp.oZ7qYn();
                } else {
                    function1OZ7qYn = null;
                }
                lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
                if (listState.dUI84(itemId)) {
                    fjjWA4N = FjjWA4N.Open;
                } else {
                    fjjWA4N = FjjWA4N.Closed;
                }
                FjjWA4N fjjWA4N3 = fjjWA4N;
                mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                objSgXstV2 = new androidx.compose.foundation.gestures.N1vNRFSd(fjjWA4N3, o5z56vt6EszJ2B0a, new Function1() { // from class: net.one97.paytm.passbook.common.compose.MCUSO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Float.valueOf(PI2oT3rO.rtsRj(((Float) obj2).floatValue()));
                    }
                }, new Function0() { // from class: net.one97.paytm.passbook.common.compose.HUwff
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(PI2oT3rO.oyaOvpOs(lNd998w));
                    }
                }, androidx.compose.animation.core.JQAVH.uYRSwDm(350, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), androidx.compose.animation.ZQB7k.eLbhX59K(lNd998w), null, 64, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
                lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
                if (lx1jIZDWsfFRp != null) {
                    function1OZ7qYn = lx1jIZDWsfFRp.oZ7qYn();
                } else {
                    function1OZ7qYn = null;
                }
                lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
                if (listState.dUI84(itemId)) {
                    fjjWA4N = FjjWA4N.Open;
                } else {
                    fjjWA4N = FjjWA4N.Closed;
                }
                FjjWA4N fjjWA4N4 = fjjWA4N;
                mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                objSgXstV2 = new androidx.compose.foundation.gestures.N1vNRFSd(fjjWA4N4, o5z56vt6EszJ2B0a, new Function1() { // from class: net.one97.paytm.passbook.common.compose.MCUSO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Float.valueOf(PI2oT3rO.rtsRj(((Float) obj2).floatValue()));
                    }
                }, new Function0() { // from class: net.one97.paytm.passbook.common.compose.HUwff
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(PI2oT3rO.oyaOvpOs(lNd998w));
                    }
                }, androidx.compose.animation.core.JQAVH.uYRSwDm(350, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), androidx.compose.animation.ZQB7k.eLbhX59K(lNd998w), null, 64, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            n1vNRFSd = (androidx.compose.foundation.gestures.N1vNRFSd) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(186999443);
            zMTWLV = sFMiYaMK94T.mTWLV(n1vNRFSd) | sFMiYaMK94T.aNB31q(o5z56vt6EszJ2B0a);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.LzHtV
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PI2oT3rO.q1ORKN(n1vNRFSd, o5z56vt6EszJ2B0a);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.LzHtV
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PI2oT3rO.q1ORKN(n1vNRFSd, o5z56vt6EszJ2B0a);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV3, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(187002123);
            i20 = i23 & 7168;
            if (i20 == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            i21 = i23 & 14;
            if (i21 == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            zMTWLV2 = z14 | z15 | sFMiYaMK94T.mTWLV(n1vNRFSd);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ANa7XE
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.uTIfLNK0(listState, itemId, n1vNRFSd, (androidx.compose.runtime.O0DWnU) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ANa7XE
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.uTIfLNK0(listState, itemId, n1vNRFSd, (androidx.compose.runtime.O0DWnU) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.aXYSYCVY(itemId, n1vNRFSd, (Function1) objSgXstV4, sFMiYaMK94T, i21);
            sFMiYaMK94T.rJCQt16(187006222);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                objSgXstV5 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJEszJ2B0a = androidx.compose.foundation.interaction.LNd998w.eszJ2B0a(vVpVRy2, sFMiYaMK94T, 6);
            Boolean boolValueOf2 = Boolean.valueOf(uYRSwDm(qwG7ExJEszJ2B0a));
            sFMiYaMK94T.rJCQt16(187010947);
            boolean zMTWLV6 = sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
            if (i20 == 2048) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z212 = zMTWLV6 | z16;
            if (i21 == 4) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = z212 | z17;
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (z18) {
                objSgXstV6 = new MY3jR(listState, itemId, qwG7ExJEszJ2B0a, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new MY3jR(listState, itemId, qwG7ExJEszJ2B0a, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(itemId, boolValueOf2, (Function2) objSgXstV6, sFMiYaMK94T, i21);
            sFMiYaMK94T.rJCQt16(187017902);
            boolean zMTWLV7 = sFMiYaMK94T.mTWLV(n1vNRFSd);
            if (i20 == 2048) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean z213 = z19 | zMTWLV7;
            if (i21 == 4) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean z214 = z213 | z20;
            if ((458752 & i23) == 131072) {
                z21 = true;
            } else {
                z21 = false;
            }
            z22 = z214 | z21;
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (z22) {
                AAnYcst aAnYcst2 = new AAnYcst(n1vNRFSd, listState, itemId, function2, null);
                n1vNRFSd2 = n1vNRFSd;
                function3 = function2;
                sFMiYaMK94T.z3luKc(aAnYcst2);
                objSgXstV7 = aAnYcst2;
            } else {
                AAnYcst aAnYcst3 = new AAnYcst(n1vNRFSd, listState, itemId, function2, null);
                n1vNRFSd2 = n1vNRFSd;
                function3 = function2;
                sFMiYaMK94T.z3luKc(aAnYcst3);
                objSgXstV7 = aAnYcst3;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            n1vNRFSd3 = n1vNRFSd2;
            androidx.compose.runtime.CWlPQz9u.ivfTYNl(itemId, listState, n1vNRFSd3, (Function2) objSgXstV7, sFMiYa2, i21 | ((i23 >> 6) & 112));
            androidx.compose.ui.JQAVH jqavhOZ7qYn4 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
            androidx.compose.foundation.layout.FsJiNjAN fsJiNjAN2 = androidx.compose.foundation.layout.FsJiNjAN.Min;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavhOZ7qYn4, fsJiNjAN2), "net.one97.paytm:id/swipe-reveal-container");
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR9.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a4);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR10.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.ui.JQAVH jqavh8 = jqavh2;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR10.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR10.dUI84());
            function2AXYSYCVY = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR10.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (z13) {
                h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
            } else {
                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(bv3FS5.dUI84(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavh3, fsJiNjAN2), mY3jR9.uTIfLNK0()), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYa2, 0), null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR9.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp2);
            function0EszJ2B0a2 = mY3jR10.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn7, mY3jR10.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR10.dUI84());
            function2AXYSYCVY2 = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR10.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(bv3FS5.dUI84(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR9.osx7Pl0E()), 0.0f, 1, null), "net.one97.paytm:id/swipe-action-row");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR9.rjljd6i(), sFMiYa2, 48);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a5);
            function0EszJ2B0a3 = mY3jR10.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR10.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp9, mY3jR10.dUI84());
            function2AXYSYCVY3 = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E9, mY3jR10.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYa2.rJCQt16(418755509);
            i22 = 0;
            while (r0.hasNext()) {
                int i26 = i22 + 1;
                if (i22 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                lNd998w2 = (p202gi.LNd998w) obj;
                ZIAa4n zIAa4nBsO5Vo2 = bsO5Vo(i22, listAsReversed.size(), sFMiYa2, 0);
                long jAXYSYCVY2 = zIAa4nBsO5Vo2.aXYSYCVY();
                long jELbhX59K2 = zIAa4nBsO5Vo2.eLbhX59K();
                sFMiYa2.rJCQt16(-1395804242);
                if ((i23 & 896) == 256) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                zANB31q = z23 | sFMiYa2.aNB31q(lNd998w2);
                objSgXstV9 = sFMiYa2.sgXstV();
                if (zANB31q) {
                    objSgXstV9 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.CpUzy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PI2oT3rO.yxejkub(onSwipeAction, lNd998w2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV9);
                } else {
                    objSgXstV9 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.CpUzy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PI2oT3rO.yxejkub(onSwipeAction, lNd998w2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV9);
                }
                sFMiYa2.uYRSwDm();
                Wg91SLQ.eLbhX59K(lNd998w2, jAXYSYCVY2, jELbhX59K2, (Function0) objSgXstV9, androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, eszJ2B0a), 0.0f, 1, null), zIAa4nBsO5Vo2.eszJ2B0a(), null, 2, null), sFMiYa2, 0, 0);
                i22 = i26;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            androidx.compose.ui.JQAVH.MY3jR mY3jR11 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn5 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11, 0.0f, 1, null);
            sFMiYa2.rJCQt16(-79990284);
            zMTWLV3 = sFMiYa2.mTWLV(n1vNRFSd3);
            objSgXstV8 = sFMiYa2.sgXstV();
            if (zMTWLV3) {
                objSgXstV8 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IvVqPzQ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.mTWLV(n1vNRFSd3, (fxz8mb.LNd998w) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV8);
            } else {
                objSgXstV8 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IvVqPzQ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.mTWLV(n1vNRFSd3, (fxz8mb.LNd998w) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV8);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.gestures.RFQ3AA8.zPJpxWz(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhOZ7qYn5, (Function1) objSgXstV8), n1vNRFSd3, androidx.compose.foundation.gestures.AliKj1I.Horizontal, false, vVpVRy2, null, false, 52, null).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR11, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYa2, 0), null, 2, null)), "net.one97.paytm:id/swipe-content");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a4 = mY3jR12.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn8, mY3jR12.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp10, mY3jR12.dUI84());
            function2AXYSYCVY4 = mY3jR12.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E10, mY3jR12.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            content.invoke(sFMiYa2, Integer.valueOf((i23 >> 24) & 14));
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z12 = z211;
            function4 = function3;
            jqavh4 = jqavh8;
        } else {
            if (i24 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i15 != 0) {
                z12 = false;
            }
            if (i17 != 0) {
                z13 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-30945889, i23, -1, "net.one97.paytm.passbook.common.compose.SwipeRevealItem (SwipeRevealItem.kt:63)");
            }
            if (z12) {
                jqavhOZ7qYn = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), CuakH3s9.eLbhX59K(), 0.0f, 2, null);
            } else {
                jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            }
            jqavh3 = jqavhOZ7qYn;
            sFMiYaMK94T.rJCQt16(186962123);
            if (swipeItems.isEmpty()) {
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR13 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a5 = mY3jR13.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdOZ7qYn9, mY3jR13.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp11, mY3jR13.dUI84());
                function2AXYSYCVY5 = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv()) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                } else {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E11, mY3jR13.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                content.invoke(sFMiYaMK94T, Integer.valueOf((i23 >> 24) & 14));
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final Function0 function7 = function1;
                    final androidx.compose.ui.JQAVH jqavh9 = jqavh2;
                    final boolean z215 = z13;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Ctz0A
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return PI2oT3rO.qLLw0g(itemId, swipeItems, onSwipeAction, listState, jqavh9, function7, z12, z215, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function2 = function1;
            boolean z216 = z12;
            sFMiYaMK94T.uYRSwDm();
            lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float fWsnPLH3 = lNd998w.wsnPLH(eszJ2B0a);
            listAsReversed = CollectionsKt.asReversed(swipeItems);
            size = fWsnPLH3 * listAsReversed.size();
            sFMiYaMK94T.rJCQt16(186976378);
            zOyaOvpOs = sFMiYaMK94T.oyaOvpOs(size);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zOyaOvpOs) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.OhhnIqrf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.jAM6dcNA(size, (androidx.compose.foundation.gestures.AXWzg4r) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.OhhnIqrf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.jAM6dcNA(size, (androidx.compose.foundation.gestures.AXWzg4r) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            o5z56vt6EszJ2B0a = androidx.compose.foundation.gestures.RFQ3AA8.eszJ2B0a((Function1) objSgXstV);
            int size4 = listAsReversed.size();
            sFMiYaMK94T.rJCQt16(186980131);
            zN84TFkA9 = sFMiYaMK94T.n84TFkA9(size4);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zN84TFkA9) {
                mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
                lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
                if (lx1jIZDWsfFRp != null) {
                    function1OZ7qYn = lx1jIZDWsfFRp.oZ7qYn();
                } else {
                    function1OZ7qYn = null;
                }
                lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
                if (listState.dUI84(itemId)) {
                    fjjWA4N = FjjWA4N.Open;
                } else {
                    fjjWA4N = FjjWA4N.Closed;
                }
                FjjWA4N fjjWA4N5 = fjjWA4N;
                mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                objSgXstV2 = new androidx.compose.foundation.gestures.N1vNRFSd(fjjWA4N5, o5z56vt6EszJ2B0a, new Function1() { // from class: net.one97.paytm.passbook.common.compose.MCUSO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Float.valueOf(PI2oT3rO.rtsRj(((Float) obj2).floatValue()));
                    }
                }, new Function0() { // from class: net.one97.paytm.passbook.common.compose.HUwff
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(PI2oT3rO.oyaOvpOs(lNd998w));
                    }
                }, androidx.compose.animation.core.JQAVH.uYRSwDm(350, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), androidx.compose.animation.ZQB7k.eLbhX59K(lNd998w), null, 64, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
                lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
                if (lx1jIZDWsfFRp != null) {
                    function1OZ7qYn = lx1jIZDWsfFRp.oZ7qYn();
                } else {
                    function1OZ7qYn = null;
                }
                lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
                if (listState.dUI84(itemId)) {
                    fjjWA4N = FjjWA4N.Open;
                } else {
                    fjjWA4N = FjjWA4N.Closed;
                }
                FjjWA4N fjjWA4N6 = fjjWA4N;
                mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
                objSgXstV2 = new androidx.compose.foundation.gestures.N1vNRFSd(fjjWA4N6, o5z56vt6EszJ2B0a, new Function1() { // from class: net.one97.paytm.passbook.common.compose.MCUSO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Float.valueOf(PI2oT3rO.rtsRj(((Float) obj2).floatValue()));
                    }
                }, new Function0() { // from class: net.one97.paytm.passbook.common.compose.HUwff
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(PI2oT3rO.oyaOvpOs(lNd998w));
                    }
                }, androidx.compose.animation.core.JQAVH.uYRSwDm(350, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), androidx.compose.animation.ZQB7k.eLbhX59K(lNd998w), null, 64, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            n1vNRFSd = (androidx.compose.foundation.gestures.N1vNRFSd) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(186999443);
            zMTWLV = sFMiYaMK94T.mTWLV(n1vNRFSd) | sFMiYaMK94T.aNB31q(o5z56vt6EszJ2B0a);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.LzHtV
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PI2oT3rO.q1ORKN(n1vNRFSd, o5z56vt6EszJ2B0a);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.LzHtV
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PI2oT3rO.q1ORKN(n1vNRFSd, o5z56vt6EszJ2B0a);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV3, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(187002123);
            i20 = i23 & 7168;
            if (i20 == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            i21 = i23 & 14;
            if (i21 == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            zMTWLV2 = z14 | z15 | sFMiYaMK94T.mTWLV(n1vNRFSd);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ANa7XE
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.uTIfLNK0(listState, itemId, n1vNRFSd, (androidx.compose.runtime.O0DWnU) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.ANa7XE
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.uTIfLNK0(listState, itemId, n1vNRFSd, (androidx.compose.runtime.O0DWnU) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.aXYSYCVY(itemId, n1vNRFSd, (Function1) objSgXstV4, sFMiYaMK94T, i21);
            sFMiYaMK94T.rJCQt16(187006222);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                objSgXstV5 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJEszJ2B0a = androidx.compose.foundation.interaction.LNd998w.eszJ2B0a(vVpVRy3, sFMiYaMK94T, 6);
            Boolean boolValueOf3 = Boolean.valueOf(uYRSwDm(qwG7ExJEszJ2B0a));
            sFMiYaMK94T.rJCQt16(187010947);
            boolean zMTWLV8 = sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a);
            if (i20 == 2048) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z217 = zMTWLV8 | z16;
            if (i21 == 4) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = z217 | z17;
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (z18) {
                objSgXstV6 = new MY3jR(listState, itemId, qwG7ExJEszJ2B0a, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new MY3jR(listState, itemId, qwG7ExJEszJ2B0a, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(itemId, boolValueOf3, (Function2) objSgXstV6, sFMiYaMK94T, i21);
            sFMiYaMK94T.rJCQt16(187017902);
            boolean zMTWLV9 = sFMiYaMK94T.mTWLV(n1vNRFSd);
            if (i20 == 2048) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean z218 = z19 | zMTWLV9;
            if (i21 == 4) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean z219 = z218 | z20;
            if ((458752 & i23) == 131072) {
                z21 = true;
            } else {
                z21 = false;
            }
            z22 = z219 | z21;
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (z22) {
                AAnYcst aAnYcst4 = new AAnYcst(n1vNRFSd, listState, itemId, function2, null);
                n1vNRFSd2 = n1vNRFSd;
                function3 = function2;
                sFMiYaMK94T.z3luKc(aAnYcst4);
                objSgXstV7 = aAnYcst4;
            } else {
                AAnYcst aAnYcst5 = new AAnYcst(n1vNRFSd, listState, itemId, function2, null);
                n1vNRFSd2 = n1vNRFSd;
                function3 = function2;
                sFMiYaMK94T.z3luKc(aAnYcst5);
                objSgXstV7 = aAnYcst5;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            n1vNRFSd3 = n1vNRFSd2;
            androidx.compose.runtime.CWlPQz9u.ivfTYNl(itemId, listState, n1vNRFSd3, (Function2) objSgXstV7, sFMiYa2, i21 | ((i23 >> 6) & 112));
            androidx.compose.ui.JQAVH jqavhOZ7qYn6 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
            androidx.compose.foundation.layout.FsJiNjAN fsJiNjAN3 = androidx.compose.foundation.layout.FsJiNjAN.Min;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavhOZ7qYn6, fsJiNjAN3), "net.one97.paytm:id/swipe-reveal-container");
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR14 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR14.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR15.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.ui.JQAVH jqavh10 = jqavh2;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn10, mY3jR15.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp12, mY3jR15.dUI84());
            function2AXYSYCVY = mY3jR15.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E12, mY3jR15.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS8 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (z13) {
                h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
            } else {
                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(bv3FS8.dUI84(androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(jqavh3, fsJiNjAN3), mY3jR14.uTIfLNK0()), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYa2, 0), null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR14.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp3);
            function0EszJ2B0a2 = mY3jR15.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn11, mY3jR15.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp13, mY3jR15.dUI84());
            function2AXYSYCVY2 = mY3jR15.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E13, mY3jR15.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a8 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(bv3FS8.dUI84(androidx.compose.ui.JQAVH.eszJ2B0a, mY3jR14.osx7Pl0E()), 0.0f, 1, null), "net.one97.paytm:id/swipe-action-row");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR14.rjljd6i(), sFMiYa2, 48);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a8);
            function0EszJ2B0a3 = mY3jR15.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY3, mY3jR15.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp14, mY3jR15.dUI84());
            function2AXYSYCVY3 = mY3jR15.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E14, mY3jR15.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYa2.rJCQt16(418755509);
            i22 = 0;
            while (r0.hasNext()) {
                int i27 = i22 + 1;
                if (i22 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                lNd998w2 = (p202gi.LNd998w) obj;
                ZIAa4n zIAa4nBsO5Vo3 = bsO5Vo(i22, listAsReversed.size(), sFMiYa2, 0);
                long jAXYSYCVY3 = zIAa4nBsO5Vo3.aXYSYCVY();
                long jELbhX59K3 = zIAa4nBsO5Vo3.eLbhX59K();
                sFMiYa2.rJCQt16(-1395804242);
                if ((i23 & 896) == 256) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                zANB31q = z23 | sFMiYa2.aNB31q(lNd998w2);
                objSgXstV9 = sFMiYa2.sgXstV();
                if (zANB31q) {
                    objSgXstV9 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.CpUzy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PI2oT3rO.yxejkub(onSwipeAction, lNd998w2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV9);
                } else {
                    objSgXstV9 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.CpUzy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PI2oT3rO.yxejkub(onSwipeAction, lNd998w2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV9);
                }
                sFMiYa2.uYRSwDm();
                Wg91SLQ.eLbhX59K(lNd998w2, jAXYSYCVY3, jELbhX59K3, (Function0) objSgXstV9, androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, eszJ2B0a), 0.0f, 1, null), zIAa4nBsO5Vo3.eszJ2B0a(), null, 2, null), sFMiYa2, 0, 0);
                i22 = i27;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn7 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR16, 0.0f, 1, null);
            sFMiYa2.rJCQt16(-79990284);
            zMTWLV3 = sFMiYa2.mTWLV(n1vNRFSd3);
            objSgXstV8 = sFMiYa2.sgXstV();
            if (zMTWLV3) {
                objSgXstV8 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IvVqPzQ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.mTWLV(n1vNRFSd3, (fxz8mb.LNd998w) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV8);
            } else {
                objSgXstV8 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IvVqPzQ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PI2oT3rO.mTWLV(n1vNRFSd3, (fxz8mb.LNd998w) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV8);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a9 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.gestures.RFQ3AA8.zPJpxWz(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhOZ7qYn7, (Function1) objSgXstV8), n1vNRFSd3, androidx.compose.foundation.gestures.AliKj1I.Horizontal, false, vVpVRy3, null, false, 52, null).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR16, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYa2, 0), null, 2, null)), "net.one97.paytm:id/swipe-content");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a9);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a4 = mY3jR17.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn12, mY3jR17.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp15, mY3jR17.dUI84());
            function2AXYSYCVY4 = mY3jR17.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E15, mY3jR17.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS9 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            content.invoke(sFMiYa2, Integer.valueOf((i23 >> 24) & 14));
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z12 = z216;
            function4 = function3;
            jqavh4 = jqavh10;
        }
        z24 = z13;
        oTtpwHNyeBEo2 = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.IDClkQ0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PI2oT3rO.rJCQt16(itemId, swipeItems, onSwipeAction, listState, jqavh4, function4, z12, z24, content, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }
}
