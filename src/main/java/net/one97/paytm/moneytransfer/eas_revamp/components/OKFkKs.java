package net.one97.paytm.moneytransfer.eas_revamp.components;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.model.transaction.InstrumentSheetLabel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class OKFkKs {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function4 {
        public final /* synthetic */ Function1 bBHqyf;
        public final /* synthetic */ Set ca3iT;
        public final /* synthetic */ Function1 dNE3s;
        public final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 fdmP9GD;
        public final /* synthetic */ Function1 gmzPK;
        public final /* synthetic */ Function3 i2VlO;
        public final /* synthetic */ ComposeList njNibPNp;
        public final /* synthetic */ Function2 pz7TsV;
        public final /* synthetic */ androidx.compose.runtime.QwG7ExJ vo5p9AUA;
        public final /* synthetic */ Function2 vskcqLTQ;
        public final /* synthetic */ kotlinx.coroutines.QLaNltKD xINpNt2d;
        public final /* synthetic */ Function1 xnFvJEz;
        public final /* synthetic */ boolean zYD7SXW6;
        public final /* synthetic */ Function1 zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $listState;
            final /* synthetic */ androidx.compose.runtime.QwG7ExJ $partiallyVisibleBottom$delegate;
            final /* synthetic */ androidx.compose.runtime.QwG7ExJ $partiallyVisibleTop$delegate;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.foundation.lazy.PGzD6265 pGzD6265, androidx.compose.runtime.QwG7ExJ qwG7ExJ, androidx.compose.runtime.QwG7ExJ qwG7ExJ2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$listState = pGzD6265;
                this.$partiallyVisibleBottom$delegate = qwG7ExJ;
                this.$partiallyVisibleTop$delegate = qwG7ExJ2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$listState, this.$partiallyVisibleBottom$delegate, this.$partiallyVisibleTop$delegate, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x0044  */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
            
                if (androidx.compose.foundation.gestures.EY5bX.aXYSYCVY(r3, -120.0f, null, r6, 2, null) == r0) goto L20;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r10.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L54
                L12:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L1a:
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L3b
                L1e:
                    kotlin.ResultKt.throwOnFailure(r11)
                    androidx.compose.runtime.QwG7ExJ r11 = r10.$partiallyVisibleBottom$delegate
                    boolean r11 = net.one97.paytm.moneytransfer.eas_revamp.components.OKFkKs.AAnYcst.rjljd6i(r11)
                    if (r11 == 0) goto L3b
                    androidx.compose.foundation.lazy.PGzD6265 r4 = r10.$listState
                    r10.label = r3
                    r5 = 1123024896(0x42f00000, float:120.0)
                    r6 = 0
                    r8 = 2
                    r9 = 0
                    r7 = r10
                    java.lang.Object r11 = androidx.compose.foundation.gestures.EY5bX.aXYSYCVY(r4, r5, r6, r7, r8, r9)
                    r6 = r7
                    if (r11 != r0) goto L3c
                    goto L53
                L3b:
                    r6 = r10
                L3c:
                    androidx.compose.runtime.QwG7ExJ r11 = r6.$partiallyVisibleTop$delegate
                    boolean r11 = net.one97.paytm.moneytransfer.eas_revamp.components.OKFkKs.AAnYcst.zPJpxWz(r11)
                    if (r11 == 0) goto L54
                    androidx.compose.foundation.lazy.PGzD6265 r3 = r6.$listState
                    r6.label = r2
                    r4 = -1024458752(0xffffffffc2f00000, float:-120.0)
                    r5 = 0
                    r7 = 2
                    r8 = 0
                    java.lang.Object r11 = androidx.compose.foundation.gestures.EY5bX.aXYSYCVY(r3, r4, r5, r6, r7, r8)
                    if (r11 != r0) goto L54
                L53:
                    return r0
                L54:
                    kotlin.Unit r11 = kotlin.Unit.INSTANCE
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.components.OKFkKs.AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(ComposeList composeList, androidx.compose.runtime.QwG7ExJ qwG7ExJ, Function1 function1, boolean z10, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, Function2 function2, Function2 function3, Function1 function4, Function3 function5, Function1 function6, Set set, Function1 function7, Function1 function8) {
            this.njNibPNp = composeList;
            this.vo5p9AUA = qwG7ExJ;
            this.gmzPK = function1;
            this.zYD7SXW6 = z10;
            this.xINpNt2d = qLaNltKD;
            this.fdmP9GD = pGzD6265;
            this.vskcqLTQ = function2;
            this.pz7TsV = function3;
            this.dNE3s = function4;
            this.i2VlO = function5;
            this.zigsCJW = function6;
            this.ca3iT = set;
            this.bBHqyf = function7;
            this.xnFvJEz = function8;
        }

        public static final Unit jAM6dcNA(Function1 function1, p291jf.HicDZW hicDZW) {
            function1.invoke(hicDZW);
            return Unit.INSTANCE;
        }

        public static final Unit mTWLV(Set set, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            set.add(key);
            return Unit.INSTANCE;
        }

        public static final boolean n84TFkA9(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            return ((Boolean) qwG7ExJ.getValue()).booleanValue();
        }

        public static final boolean oyaOvpOs(int i10, androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            if (!OKFkKs.q1ORKN(qwG7ExJ).contains(Integer.valueOf(i10))) {
                Integer num = (Integer) CollectionsKt.lastOrNull(OKFkKs.q1ORKN(qwG7ExJ));
                if (i10 <= (num != null ? num.intValue() : 0)) {
                    return true;
                }
            }
            return false;
        }

        public static final boolean q1ORKN(int i10, androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            if (!OKFkKs.q1ORKN(qwG7ExJ).contains(Integer.valueOf(i10))) {
                Integer num = (Integer) CollectionsKt.lastOrNull(OKFkKs.q1ORKN(qwG7ExJ));
                if (i10 > (num != null ? num.intValue() : 0)) {
                    return true;
                }
            }
            return false;
        }

        public static final Unit rJCQt16(Function1 function1, p291jf.HicDZW hicDZW) {
            function1.invoke(hicDZW);
            return Unit.INSTANCE;
        }

        public static final Unit rtsRj(Function1 function1, p291jf.HicDZW hicDZW, boolean z10, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, androidx.compose.runtime.QwG7ExJ qwG7ExJ, androidx.compose.runtime.QwG7ExJ qwG7ExJ2) {
            function1.invoke(hicDZW);
            if (z10) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(pGzD6265, qwG7ExJ, qwG7ExJ2, null), 3, null);
            }
            return Unit.INSTANCE;
        }

        public static final boolean uTIfLNK0(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            return ((Boolean) qwG7ExJ.getValue()).booleanValue();
        }

        public static final Unit uYRSwDm(p291jf.HicDZW hicDZW, Function2 function2) {
            p291jf.VI3TfJlk vI3TfJlkOsx7Pl0E;
            p291jf.U080F u080fN84TFkA9 = hicDZW.n84TFkA9();
            if (u080fN84TFkA9 != null && (vI3TfJlkOsx7Pl0E = u080fN84TFkA9.osx7Pl0E()) != null) {
                function2.invoke(vI3TfJlkOsx7Pl0E, hicDZW);
            }
            return Unit.INSTANCE;
        }

        public static final Unit yxejkub(Function2 function2, p291jf.HicDZW hicDZW, ComposeList composeList) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : composeList) {
                p291jf.U080F u080fN84TFkA9 = ((p291jf.HicDZW) obj).n84TFkA9();
                if ((u080fN84TFkA9 != null ? u080fN84TFkA9.osx7Pl0E() : null) == p291jf.VI3TfJlk.REFRESH_STATUS) {
                    arrayList.add(obj);
                }
            }
            function2.invoke(hicDZW, arrayList);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            qLLw0g((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:52:0x015d  */
        /* JADX WARN: Code duplicated, block: B:62:0x017d  */
        /* JADX WARN: Code duplicated, block: B:64:0x01b1  */
        /* JADX WARN: Code duplicated, block: B:66:0x01b9  */
        /* JADX WARN: Code duplicated, block: B:69:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:71:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:74:0x021c  */
        /* JADX WARN: Code duplicated, block: B:76:0x0224  */
        /* JADX WARN: Code duplicated, block: B:79:0x0244  */
        /* JADX WARN: Code duplicated, block: B:81:0x024c  */
        public final void qLLw0g(androidx.compose.foundation.lazy.RFQ3AA8 items, final int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            ComposeList composeList;
            androidx.compose.ui.JQAVH.MY3jR mY3jR;
            boolean zMTWLV;
            Object objSgXstV;
            boolean zMTWLV2;
            Object objSgXstV2;
            boolean zMTWLV3;
            Object objSgXstV3;
            boolean zANB31q;
            Object objSgXstV4;
            Intrinsics.checkNotNullParameter(items, "$this$items");
            int i12 = (i11 & 48) == 0 ? i11 | (sFMiYa.n84TFkA9(i10) ? 32 : 16) : i11;
            if ((i12 & 145) == 144 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1181312625, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.InstrumentSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentSheetContent.kt:122)");
            }
            sFMiYa.rJCQt16(2097512169);
            int i13 = i12 & 112;
            boolean z10 = i13 == 32;
            final androidx.compose.runtime.QwG7ExJ qwG7ExJ = this.vo5p9AUA;
            Object objSgXstV5 = sFMiYa.sgXstV();
            if (z10 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV5 = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Mxizm49z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(OKFkKs.AAnYcst.q1ORKN(i10, qwG7ExJ));
                    }
                });
                sFMiYa.z3luKc(objSgXstV5);
            }
            final androidx.compose.runtime.QwG7ExJ qwG7ExJ2 = (androidx.compose.runtime.QwG7ExJ) objSgXstV5;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(2097520170);
            boolean z11 = i13 == 32;
            final androidx.compose.runtime.QwG7ExJ qwG7ExJ3 = this.vo5p9AUA;
            Object objSgXstV6 = sFMiYa.sgXstV();
            if (z11 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV6 = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.PEHS84h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(OKFkKs.AAnYcst.oyaOvpOs(i10, qwG7ExJ3));
                    }
                });
                sFMiYa.z3luKc(objSgXstV6);
            }
            final androidx.compose.runtime.QwG7ExJ qwG7ExJ4 = (androidx.compose.runtime.QwG7ExJ) objSgXstV6;
            sFMiYa.uYRSwDm();
            final p291jf.HicDZW hicDZW = (p291jf.HicDZW) this.njNibPNp.get(i10);
            final Function1 function1 = this.gmzPK;
            final boolean z12 = this.zYD7SXW6;
            final kotlinx.coroutines.QLaNltKD qLaNltKD = this.xINpNt2d;
            final androidx.compose.foundation.lazy.PGzD6265 pGzD6265 = this.fdmP9GD;
            final Function2 function2 = this.vskcqLTQ;
            final Function2 function3 = this.pz7TsV;
            final ComposeList composeList2 = this.njNibPNp;
            Function1 function4 = this.dNE3s;
            Function3 function5 = this.i2VlO;
            Function1 function6 = this.zigsCJW;
            final Set set = this.ca3iT;
            Function1 function7 = this.bBHqyf;
            Function1 function8 = this.xnFvJEz;
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            String strRtsRj = hicDZW.rtsRj();
            switch (strRtsRj.hashCode()) {
                case -1455030556:
                    composeList = composeList2;
                    mY3jR = mY3jR2;
                    if (!strRtsRj.equals("UPI_NEW_INSTRUMENT_ADDITION")) {
                        sFMiYa.rJCQt16(1343130204);
                        sFMiYa.uYRSwDm();
                        Fe.AAnYcst.eszJ2B0a.aXYSYCVY("InstrumentSheetContent", "unhandled_instrument_type", TuplesKt.to("type", hicDZW.rtsRj()));
                        Unit unit = Unit.INSTANCE;
                    } else {
                        sFMiYa.rJCQt16(1342584263);
                        if (Intrinsics.areEqual(hicDZW.uTIfLNK0(), "inline_cta")) {
                            sFMiYa.rJCQt16(1342857342);
                            sFMiYa.rJCQt16(1428793285);
                            boolean zMTWLV4 = sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(hicDZW);
                            Object objSgXstV7 = sFMiYa.sgXstV();
                            if (zMTWLV4 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV7 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZzUok5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OKFkKs.AAnYcst.jAM6dcNA(function1, hicDZW);
                                    }
                                };
                                sFMiYa.z3luKc(objSgXstV7);
                            }
                            sFMiYa.uYRSwDm();
                            XDcqeica.osx7Pl0E(hicDZW, (Function0) objSgXstV7, sFMiYa, 0);
                            sFMiYa.uYRSwDm();
                        } else {
                            sFMiYa.rJCQt16(1342663499);
                            sFMiYa.rJCQt16(1428786629);
                            boolean zMTWLV5 = sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(hicDZW);
                            Object objSgXstV8 = sFMiYa.sgXstV();
                            if (zMTWLV5 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV8 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.WK4bFH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return OKFkKs.AAnYcst.rJCQt16(function1, hicDZW);
                                    }
                                };
                                sFMiYa.z3luKc(objSgXstV8);
                            }
                            sFMiYa.uYRSwDm();
                            HicDZW.oZ7qYn(hicDZW, (Function0) objSgXstV8, sFMiYa, 0);
                            sFMiYa.uYRSwDm();
                        }
                        sFMiYa.uYRSwDm();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    break;
                case 76284:
                    if (!strRtsRj.equals("MGV")) {
                        composeList = composeList2;
                        mY3jR = mY3jR2;
                        sFMiYa.rJCQt16(1343130204);
                        sFMiYa.uYRSwDm();
                        Fe.AAnYcst.eszJ2B0a.aXYSYCVY("InstrumentSheetContent", "unhandled_instrument_type", TuplesKt.to("type", hicDZW.rtsRj()));
                        Unit unit3 = Unit.INSTANCE;
                    } else {
                        sFMiYa.rJCQt16(1340321046);
                        sFMiYa.rJCQt16(1428714403);
                        zMTWLV = sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(hicDZW) | sFMiYa.rtsRj(z12) | sFMiYa.aNB31q(qLaNltKD) | sFMiYa.mTWLV(qwG7ExJ2) | sFMiYa.mTWLV(pGzD6265) | sFMiYa.mTWLV(qwG7ExJ4);
                        objSgXstV = sFMiYa.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Jgaqro
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.rtsRj(function1, hicDZW, z12, qLaNltKD, pGzD6265, qwG7ExJ2, qwG7ExJ4);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV);
                        }
                        Function0 function0 = (Function0) objSgXstV;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(1428738368);
                        zMTWLV2 = sFMiYa.mTWLV(hicDZW) | sFMiYa.mTWLV(function2);
                        objSgXstV2 = sFMiYa.sgXstV();
                        if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FjpcyPCD
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.uYRSwDm(hicDZW, function2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV2);
                        }
                        Function0 function9 = (Function0) objSgXstV2;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(1428747512);
                        zMTWLV3 = sFMiYa.mTWLV(function3) | sFMiYa.mTWLV(hicDZW) | sFMiYa.mTWLV(composeList2);
                        objSgXstV3 = sFMiYa.sgXstV();
                        if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.C0PPI
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.yxejkub(function3, hicDZW, composeList2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV3);
                        }
                        Function0 function10 = (Function0) objSgXstV3;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(1428768748);
                        zANB31q = sFMiYa.aNB31q(set);
                        objSgXstV4 = sFMiYa.sgXstV();
                        if (zANB31q || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QKCGraM
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OKFkKs.AAnYcst.mTWLV(set, (String) obj);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV4);
                        }
                        Function1 function11 = (Function1) objSgXstV4;
                        sFMiYa.uYRSwDm();
                        composeList = composeList2;
                        mY3jR = mY3jR2;
                        IeqQhX.osx7Pl0E(mY3jR, hicDZW, function0, function9, function10, function4, function5, function6, set, function11, function7, function8, sFMiYa, 6, 0, 0);
                        sFMiYa.uYRSwDm();
                        Unit unit4 = Unit.INSTANCE;
                    }
                    break;
                case 84238:
                    if (!strRtsRj.equals("UPI")) {
                        composeList = composeList2;
                        mY3jR = mY3jR2;
                        sFMiYa.rJCQt16(1343130204);
                        sFMiYa.uYRSwDm();
                        Fe.AAnYcst.eszJ2B0a.aXYSYCVY("InstrumentSheetContent", "unhandled_instrument_type", TuplesKt.to("type", hicDZW.rtsRj()));
                        Unit unit5 = Unit.INSTANCE;
                    } else {
                        sFMiYa.rJCQt16(1340321046);
                        sFMiYa.rJCQt16(1428714403);
                        zMTWLV = sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(hicDZW) | sFMiYa.rtsRj(z12) | sFMiYa.aNB31q(qLaNltKD) | sFMiYa.mTWLV(qwG7ExJ2) | sFMiYa.mTWLV(pGzD6265) | sFMiYa.mTWLV(qwG7ExJ4);
                        objSgXstV = sFMiYa.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Jgaqro
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.rtsRj(function1, hicDZW, z12, qLaNltKD, pGzD6265, qwG7ExJ2, qwG7ExJ4);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Jgaqro
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.rtsRj(function1, hicDZW, z12, qLaNltKD, pGzD6265, qwG7ExJ2, qwG7ExJ4);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV);
                        }
                        Function0 function12 = (Function0) objSgXstV;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(1428738368);
                        zMTWLV2 = sFMiYa.mTWLV(hicDZW) | sFMiYa.mTWLV(function2);
                        objSgXstV2 = sFMiYa.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FjpcyPCD
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.uYRSwDm(hicDZW, function2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FjpcyPCD
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.uYRSwDm(hicDZW, function2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV2);
                        }
                        Function0 function13 = (Function0) objSgXstV2;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(1428747512);
                        zMTWLV3 = sFMiYa.mTWLV(function3) | sFMiYa.mTWLV(hicDZW) | sFMiYa.mTWLV(composeList2);
                        objSgXstV3 = sFMiYa.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.C0PPI
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.yxejkub(function3, hicDZW, composeList2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.C0PPI
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.yxejkub(function3, hicDZW, composeList2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV3);
                        }
                        Function0 function14 = (Function0) objSgXstV3;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(1428768748);
                        zANB31q = sFMiYa.aNB31q(set);
                        objSgXstV4 = sFMiYa.sgXstV();
                        if (zANB31q) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QKCGraM
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OKFkKs.AAnYcst.mTWLV(set, (String) obj);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QKCGraM
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OKFkKs.AAnYcst.mTWLV(set, (String) obj);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV4);
                        }
                        Function1 function15 = (Function1) objSgXstV4;
                        sFMiYa.uYRSwDm();
                        composeList = composeList2;
                        mY3jR = mY3jR2;
                        IeqQhX.osx7Pl0E(mY3jR, hicDZW, function12, function13, function14, function4, function5, function6, set, function15, function7, function8, sFMiYa, 6, 0, 0);
                        sFMiYa.uYRSwDm();
                        Unit unit6 = Unit.INSTANCE;
                    }
                    break;
                case 378796732:
                    if (!strRtsRj.equals("BALANCE")) {
                        composeList = composeList2;
                        mY3jR = mY3jR2;
                        sFMiYa.rJCQt16(1343130204);
                        sFMiYa.uYRSwDm();
                        Fe.AAnYcst.eszJ2B0a.aXYSYCVY("InstrumentSheetContent", "unhandled_instrument_type", TuplesKt.to("type", hicDZW.rtsRj()));
                        Unit unit7 = Unit.INSTANCE;
                    } else {
                        sFMiYa.rJCQt16(1340321046);
                        sFMiYa.rJCQt16(1428714403);
                        zMTWLV = sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(hicDZW) | sFMiYa.rtsRj(z12) | sFMiYa.aNB31q(qLaNltKD) | sFMiYa.mTWLV(qwG7ExJ2) | sFMiYa.mTWLV(pGzD6265) | sFMiYa.mTWLV(qwG7ExJ4);
                        objSgXstV = sFMiYa.sgXstV();
                        if (zMTWLV) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Jgaqro
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.rtsRj(function1, hicDZW, z12, qLaNltKD, pGzD6265, qwG7ExJ2, qwG7ExJ4);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Jgaqro
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.rtsRj(function1, hicDZW, z12, qLaNltKD, pGzD6265, qwG7ExJ2, qwG7ExJ4);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV);
                        }
                        Function0 function16 = (Function0) objSgXstV;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(1428738368);
                        zMTWLV2 = sFMiYa.mTWLV(hicDZW) | sFMiYa.mTWLV(function2);
                        objSgXstV2 = sFMiYa.sgXstV();
                        if (zMTWLV2) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FjpcyPCD
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.uYRSwDm(hicDZW, function2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FjpcyPCD
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.uYRSwDm(hicDZW, function2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV2);
                        }
                        Function0 function17 = (Function0) objSgXstV2;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(1428747512);
                        zMTWLV3 = sFMiYa.mTWLV(function3) | sFMiYa.mTWLV(hicDZW) | sFMiYa.mTWLV(composeList2);
                        objSgXstV3 = sFMiYa.sgXstV();
                        if (zMTWLV3) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.C0PPI
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.yxejkub(function3, hicDZW, composeList2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.C0PPI
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OKFkKs.AAnYcst.yxejkub(function3, hicDZW, composeList2);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV3);
                        }
                        Function0 function18 = (Function0) objSgXstV3;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(1428768748);
                        zANB31q = sFMiYa.aNB31q(set);
                        objSgXstV4 = sFMiYa.sgXstV();
                        if (zANB31q) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QKCGraM
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OKFkKs.AAnYcst.mTWLV(set, (String) obj);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.QKCGraM
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OKFkKs.AAnYcst.mTWLV(set, (String) obj);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV4);
                        }
                        Function1 function19 = (Function1) objSgXstV4;
                        sFMiYa.uYRSwDm();
                        composeList = composeList2;
                        mY3jR = mY3jR2;
                        IeqQhX.osx7Pl0E(mY3jR, hicDZW, function16, function17, function18, function4, function5, function6, set, function19, function7, function8, sFMiYa, 6, 0, 0);
                        sFMiYa.uYRSwDm();
                        Unit unit8 = Unit.INSTANCE;
                    }
                    break;
                default:
                    composeList = composeList2;
                    mY3jR = mY3jR2;
                    sFMiYa.rJCQt16(1343130204);
                    sFMiYa.uYRSwDm();
                    Fe.AAnYcst.eszJ2B0a.aXYSYCVY("InstrumentSheetContent", "unhandled_instrument_type", TuplesKt.to("type", hicDZW.rtsRj()));
                    Unit unit9 = Unit.INSTANCE;
                    break;
            }
            sFMiYa.rJCQt16(1428820821);
            if (i10 == composeList.size() - 1) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYa, 6);
            }
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public static final MY3jR njNibPNp = new MY3jR();

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(InstrumentSheetLabel instrumentSheetLabel, Pair pair, Pair pair2) {
            Intrinsics.checkNotNullParameter(instrumentSheetLabel, "<unused var>");
            Intrinsics.checkNotNullParameter(pair, "<unused var>");
            Intrinsics.checkNotNullParameter(pair2, "<unused var>");
            return null;
        }
    }

    public static final Unit jAM6dcNA() {
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV(androidx.compose.ui.JQAVH jqavh, ComposeList composeList, Function1 function1, Function2 function2, Function2 function3, Function1 function4, Function3 function5, Function1 function6, Function1 function7, Function1 function8, Function0 function0, boolean z10, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        rjljd6i(jqavh, composeList, function1, function2, function3, function4, function5, function6, function7, function8, function0, z10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), i12);
        return Unit.INSTANCE;
    }

    public static final SortedSet q1ORKN(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return (SortedSet) qwG7ExJ.getValue();
    }

    public static final SortedSet qLLw0g(androidx.compose.foundation.lazy.PGzD6265 pGzD6265) {
        androidx.compose.foundation.lazy.Gyx10a gyx10aC1pvtY = pGzD6265.c1pvtY();
        List listRjljd6i = gyx10aC1pvtY.rjljd6i();
        if (listRjljd6i.isEmpty()) {
            return SetsKt.sortedSetOf(new Integer[0]);
        }
        List mutableList = CollectionsKt.toMutableList((Collection) listRjljd6i);
        androidx.compose.foundation.lazy.Bv3FS bv3FS = (androidx.compose.foundation.lazy.Bv3FS) CollectionsKt.last(mutableList);
        if (bv3FS.eszJ2B0a() + bv3FS.aXYSYCVY() > gyx10aC1pvtY.ivfTYNl() + gyx10aC1pvtY.zDWsfFRp()) {
            try {
                mutableList.remove(mutableList.size() - 1);
            } catch (Exception e10) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            }
        }
        androidx.compose.foundation.lazy.Bv3FS bv3FS2 = (androidx.compose.foundation.lazy.Bv3FS) CollectionsKt.firstOrNull(mutableList);
        if (bv3FS2 != null && bv3FS2.eszJ2B0a() < gyx10aC1pvtY.zDWsfFRp()) {
            try {
                mutableList.remove(0);
            } catch (Exception e11) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e11);
            }
        }
        List list = mutableList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
        }
        return CollectionsKt.toSortedSet(arrayList);
    }

    public static final Unit rJCQt16(p291jf.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:139:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01de  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:152:0x0203  */
    /* JADX WARN: Code duplicated, block: B:154:0x0215  */
    /* JADX WARN: Code duplicated, block: B:156:0x0224  */
    /* JADX WARN: Code duplicated, block: B:158:0x0228  */
    /* JADX WARN: Code duplicated, block: B:160:0x023a  */
    /* JADX WARN: Code duplicated, block: B:162:0x024a  */
    /* JADX WARN: Code duplicated, block: B:164:0x024e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0250  */
    /* JADX WARN: Code duplicated, block: B:168:0x0258  */
    /* JADX WARN: Code duplicated, block: B:170:0x0262  */
    /* JADX WARN: Code duplicated, block: B:173:0x026b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0274  */
    /* JADX WARN: Code duplicated, block: B:177:0x027b  */
    /* JADX WARN: Code duplicated, block: B:179:0x028d  */
    /* JADX WARN: Code duplicated, block: B:182:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:185:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:188:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:199:0x037e  */
    /* JADX WARN: Code duplicated, block: B:203:0x038a  */
    /* JADX WARN: Code duplicated, block: B:205:0x0393  */
    /* JADX WARN: Code duplicated, block: B:206:0x0396  */
    /* JADX WARN: Code duplicated, block: B:210:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:213:0x03de  */
    /* JADX WARN: Code duplicated, block: B:214:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:217:0x040b  */
    /* JADX WARN: Code duplicated, block: B:220:0x042d  */
    /* JADX WARN: Code duplicated, block: B:221:0x042f  */
    /* JADX WARN: Code duplicated, block: B:224:0x0436  */
    /* JADX WARN: Code duplicated, block: B:225:0x0438  */
    /* JADX WARN: Code duplicated, block: B:228:0x043e  */
    /* JADX WARN: Code duplicated, block: B:229:0x0440  */
    /* JADX WARN: Code duplicated, block: B:232:0x0452  */
    /* JADX WARN: Code duplicated, block: B:233:0x0454  */
    /* JADX WARN: Code duplicated, block: B:236:0x045e  */
    /* JADX WARN: Code duplicated, block: B:237:0x0460  */
    /* JADX WARN: Code duplicated, block: B:240:0x0469  */
    /* JADX WARN: Code duplicated, block: B:241:0x046b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0474  */
    /* JADX WARN: Code duplicated, block: B:245:0x0476  */
    /* JADX WARN: Code duplicated, block: B:248:0x047f  */
    /* JADX WARN: Code duplicated, block: B:249:0x0481  */
    /* JADX WARN: Code duplicated, block: B:252:0x048f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0491  */
    /* JADX WARN: Code duplicated, block: B:256:0x049a  */
    /* JADX WARN: Code duplicated, block: B:257:0x049c  */
    /* JADX WARN: Code duplicated, block: B:260:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:262:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:268:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:270:0x0502  */
    /* JADX WARN: Code duplicated, block: B:273:0x0540  */
    /* JADX WARN: Code duplicated, block: B:276:0x054c  */
    /* JADX WARN: Code duplicated, block: B:277:0x0550  */
    /* JADX WARN: Code duplicated, block: B:280:0x056f  */
    /* JADX WARN: Code duplicated, block: B:282:0x057d  */
    /* JADX WARN: Code duplicated, block: B:285:0x059e A[LOOP:0: B:284:0x059c->B:285:0x059e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:287:0x05be  */
    /* JADX WARN: Code duplicated, block: B:290:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:294:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:297:0x02f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x02ed A[EDGE_INSN: B:298:0x02ed->B:192:0x02ed BREAK  A[LOOP:1: B:186:0x02d2->B:194:0x02f0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:? A[RETURN, SYNTHETIC] */
    public static final void rjljd6i(androidx.compose.ui.JQAVH jqavh, final ComposeList composeList, final Function1 onInstrumentSelected, final Function2 onCTAClick, final Function2 onRefreshClicked, final Function1 onMetaCTAClicked, Function3 function3, final Function1 onPromoShown, Function1 function1, Function1 function2, Function0 function0, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12) {
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        Function3 function4;
        final Function1 function5;
        int i15;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        final Function3 function6;
        final Function1 function7;
        Function0 function8;
        boolean z11;
        ComposeList composeList2;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final Set set;
        Object objSgXstV2;
        final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a;
        Object objSgXstV3;
        int iIntValue;
        int iCoerceAtLeast;
        int iE0iijGfH;
        boolean zN84TFkA9;
        int iCoerceAtLeast2;
        int i17;
        int iCoerceAtLeast3;
        Object objValueOf;
        final androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K;
        Object objSgXstV4;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2;
        final androidx.compose.runtime.QwG7ExJ qwG7ExJ;
        androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K2;
        Object objSgXstV5;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        Object obj;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final boolean z23;
        Unit unit;
        Iterator it2;
        int i18;
        p291jf.SFMiYa sFMiYaOyaOvpOs;
        int i19;
        final androidx.compose.ui.JQAVH jqavh4;
        final boolean z24;
        final Function3 function9;
        final Function1 function10;
        final Function0 function11;
        Object objSgXstV6;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int i20;
        Object objSgXstV7;
        Object objSgXstV8;
        Object objSgXstV9;
        Object objSgXstV10;
        final Function1 function12;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        int i21 = 805306368;
        Intrinsics.checkNotNullParameter(onInstrumentSelected, "onInstrumentSelected");
        Intrinsics.checkNotNullParameter(onCTAClick, "onCTAClick");
        Intrinsics.checkNotNullParameter(onRefreshClicked, "onRefreshClicked");
        Intrinsics.checkNotNullParameter(onMetaCTAClicked, "onMetaCTAClicked");
        Intrinsics.checkNotNullParameter(onPromoShown, "onPromoShown");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1341116943);
        int i22 = i12 & 1;
        if (i22 != 0) {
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
            i14 |= sFMiYaMK94T.mTWLV(composeList) ? 32 : 16;
        }
        int i23 = i14;
        if ((i12 & 4) != 0) {
            i23 |= 384;
        } else if ((i10 & 384) == 0) {
            i23 |= sFMiYaMK94T.aNB31q(onInstrumentSelected) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i23 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i23 |= sFMiYaMK94T.aNB31q(onCTAClick) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 16) != 0) {
            i23 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i23 |= sFMiYaMK94T.aNB31q(onRefreshClicked) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 32) != 0) {
            i23 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i23 |= sFMiYaMK94T.aNB31q(onMetaCTAClicked) ? 131072 : 65536;
        }
        int i24 = i12 & 64;
        if (i24 != 0) {
            i23 |= 1572864;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i10 & 1572864) == 0) {
                i23 |= sFMiYaMK94T.aNB31q(function4) ? 1048576 : 524288;
            }
        }
        if ((128 & i12) != 0) {
            i23 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            i23 |= sFMiYaMK94T.aNB31q(onPromoShown) ? 8388608 : 4194304;
        }
        int i25 = i12 & 256;
        if (i25 != 0) {
            i23 |= 100663296;
            function5 = function1;
        } else {
            function5 = function1;
            if ((i10 & 100663296) == 0) {
                i23 |= sFMiYaMK94T.aNB31q(function5) ? 67108864 : 33554432;
            }
        }
        int i26 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i26 != 0) {
            i23 |= i21;
        } else if ((i10 & 805306368) == 0) {
            i21 = sFMiYaMK94T.aNB31q(function2) ? 536870912 : 268435456;
            i23 |= i21;
        }
        int i27 = 1024 & i12;
        if (i27 != 0) {
            i15 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i15 = i11 | (sFMiYaMK94T.aNB31q(function0) ? 4 : i13);
        } else {
            i15 = i11;
        }
        int i28 = i12 & EmiUtil.EMI_PLAN_REQUEST_CODE;
        if (i28 == 0) {
            if ((i11 & 48) == 0) {
                i15 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
            }
            i16 = i15;
            if ((i23 & 306783379) != 306783378 && (i16 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
                function11 = function0;
                z24 = z10;
                sFMiYa2 = sFMiYaMK94T;
                function9 = function4;
                jqavh4 = jqavh2;
                function10 = function2;
            } else {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i24 != 0) {
                    sFMiYaMK94T.rJCQt16(-618013774);
                    objSgXstV10 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV10 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV10 = MY3jR.njNibPNp;
                        sFMiYaMK94T.z3luKc(objSgXstV10);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function6 = (Function3) objSgXstV10;
                } else {
                    function6 = function4;
                }
                if (i25 != 0) {
                    sFMiYaMK94T.rJCQt16(-618009919);
                    objSgXstV9 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XHtY1tQ
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return OKFkKs.zPJpxWz((p291jf.HicDZW) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV9);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function5 = (Function1) objSgXstV9;
                }
                if (i26 != 0) {
                    sFMiYaMK94T.rJCQt16(-618007935);
                    objSgXstV8 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV8 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZwLPSrZ
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return OKFkKs.rJCQt16((p291jf.HicDZW) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV8);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function7 = (Function1) objSgXstV8;
                } else {
                    function7 = function2;
                }
                if (i27 != 0) {
                    sFMiYaMK94T.rJCQt16(-618006559);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV7 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.TYys0Y
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OKFkKs.jAM6dcNA();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function8 = (Function0) objSgXstV7;
                } else {
                    function8 = function0;
                }
                if (i28 != 0) {
                    z11 = false;
                } else {
                    z11 = z10;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1341116943, i23, i16, "net.one97.paytm.moneytransfer.eas_revamp.components.InstrumentSheetContent (InstrumentSheetContent.kt:51)");
                }
                if (composeList != null || composeList.isEmpty()) {
                    composeList2 = null;
                } else {
                    composeList2 = composeList;
                }
                sFMiYaMK94T.rJCQt16(-617995493);
                if (composeList2 == null) {
                    jqavh3 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    z23 = z11;
                    unit = null;
                } else {
                    sFMiYaMK94T.rJCQt16(-1865731775);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new LinkedHashSet();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    set = (Set) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    function8.invoke();
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-1865711978);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        it2 = composeList.iterator();
                        i18 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                i18 = -1;
                                break;
                            }
                            sFMiYaOyaOvpOs = ((p291jf.HicDZW) it2.next()).oyaOvpOs();
                            Iterator it3 = it2;
                            if (sFMiYaOyaOvpOs != null) {
                                i19 = 1;
                                if (sFMiYaOyaOvpOs.eszJ2B0a()) {
                                    break;
                                }
                            } else {
                                i19 = 1;
                            }
                            i18 += i19;
                            it2 = it3;
                        }
                        objSgXstV3 = Integer.valueOf(Math.max(i18, 0));
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    iIntValue = ((Number) objSgXstV3).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(-617972892);
                    iCoerceAtLeast = RangesKt.coerceAtLeast(lNd998w.e0iijGfH(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(((Configuration) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E())).screenHeightDp) * 0.45f) - fxz8mb.GU39Hcg.qLLw0g(24))), 1);
                    sFMiYaMK94T.uYRSwDm();
                    float f10 = 16;
                    iE0iijGfH = lNd998w.e0iijGfH(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(84) + fxz8mb.GU39Hcg.qLLw0g(f10)));
                    sFMiYaMK94T.rJCQt16(-1865696618);
                    zN84TFkA9 = sFMiYaMK94T.n84TFkA9(iCoerceAtLeast) | sFMiYaMK94T.n84TFkA9(iE0iijGfH);
                    Object objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (!zN84TFkA9 || objSgXstV11 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast / iE0iijGfH, 1);
                        if (iIntValue < iCoerceAtLeast2) {
                            iCoerceAtLeast3 = 0;
                            i17 = 0;
                        } else {
                            i17 = 0;
                            iCoerceAtLeast3 = RangesKt.coerceAtLeast((iIntValue - iCoerceAtLeast2) + 1, 0);
                        }
                        objValueOf = Integer.valueOf(iCoerceAtLeast3);
                        sFMiYaMK94T.z3luKc(objValueOf);
                    } else {
                        objValueOf = objSgXstV11;
                        i17 = 0;
                    }
                    int iIntValue2 = ((Number) objValueOf).intValue();
                    sFMiYaMK94T.uYRSwDm();
                    pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(iIntValue2, i17, sFMiYaMK94T, i17, i13);
                    sFMiYaMK94T.rJCQt16(-1865680728);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV4 == mY3jR2.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EmRtIy
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OKFkKs.qLLw0g(pGzD6265ELbhX59K);
                            }
                        });
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    qwG7ExJ = (androidx.compose.runtime.QwG7ExJ) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-617902530);
                    if (z11) {
                        pGzD6265ELbhX59K2 = pGzD6265ELbhX59K;
                    } else {
                        pGzD6265ELbhX59K2 = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f10));
                    sFMiYaMK94T.rJCQt16(-1865629442);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.LoLNhIF
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return OKFkKs.uTIfLNK0((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV5, 1, null);
                    sFMiYaMK94T.rJCQt16(-1865623584);
                    if ((i23 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if ((i23 & 896) == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z25 = z13 | z12;
                    if ((i16 & 112) == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean zANB31q = z14 | z25 | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                    if ((i23 & 7168) == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    boolean z26 = zANB31q | z15;
                    if ((57344 & i23) == 16384) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean z27 = z26 | z16;
                    if ((458752 & i23) == 131072) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean z28 = z27 | z17;
                    if ((3670016 & i23) == 1048576) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    boolean z29 = z28 | z18;
                    if ((29360128 & i23) == 8388608) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean zANB31q2 = z29 | z19 | sFMiYaMK94T.aNB31q(set);
                    if ((234881024 & i23) == 67108864) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    boolean z30 = zANB31q2 | z20;
                    if ((i23 & 1879048192) == 536870912) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    z22 = z21 | z30;
                    Object objSgXstV12 = sFMiYaMK94T.sgXstV();
                    if (!z22 || objSgXstV12 == mY3jR2.eszJ2B0a()) {
                        sFMiYa2 = sFMiYaMK94T;
                        z23 = z11;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.SUkpKn2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return OKFkKs.uYRSwDm(composeList, qwG7ExJ, onInstrumentSelected, z23, qLaNltKDEszJ2B0a, pGzD6265ELbhX59K, onCTAClick, onRefreshClicked, onMetaCTAClicked, function6, onPromoShown, set, function5, function7, (androidx.compose.foundation.lazy.LksRT6) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(obj);
                    } else {
                        obj = objSgXstV12;
                        sFMiYa2 = sFMiYaMK94T;
                        z23 = z11;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhZDWsfFRp, pGzD6265ELbhX59K2, null, false, xbU7bYxejkub, null, null, false, (Function1) obj, sFMiYa2, 24576, 236);
                    unit = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                if (unit == null) {
                    sFMiYa2.rJCQt16(-1865481160);
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EcP69
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return OKFkKs.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    sFMiYa2.uYRSwDm();
                    jqavh4 = jqavh3;
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh4, false, (Function1) objSgXstV6, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa2, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp2);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYa2.rJCQt16(27257513);
                    for (i20 = 0; i20 < 3; i20++) {
                        GUko5pr.eLbhX59K(sFMiYa2, 0);
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa2, 6);
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.dUI84();
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    jqavh4 = jqavh3;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z24 = z23;
                function9 = function6;
                function10 = function7;
                function11 = function8;
            }
            function12 = function5;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AM305
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return OKFkKs.mTWLV(jqavh4, composeList, onInstrumentSelected, onCTAClick, onRefreshClicked, onMetaCTAClicked, function9, onPromoShown, function12, function10, function11, z24, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i15 |= 48;
        i16 = i15;
        if ((i23 & 306783379) != 306783378) {
            if (i22 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i24 != 0) {
                sFMiYaMK94T.rJCQt16(-618013774);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (objSgXstV10 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV10 = MY3jR.njNibPNp;
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                }
                sFMiYaMK94T.uYRSwDm();
                function6 = (Function3) objSgXstV10;
            } else {
                function6 = function4;
            }
            if (i25 != 0) {
                sFMiYaMK94T.rJCQt16(-618009919);
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XHtY1tQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.zPJpxWz((p291jf.HicDZW) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                sFMiYaMK94T.uYRSwDm();
                function5 = (Function1) objSgXstV9;
            }
            if (i26 != 0) {
                sFMiYaMK94T.rJCQt16(-618007935);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV8 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZwLPSrZ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.rJCQt16((p291jf.HicDZW) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                function7 = (Function1) objSgXstV8;
            } else {
                function7 = function2;
            }
            if (i27 != 0) {
                sFMiYaMK94T.rJCQt16(-618006559);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.TYys0Y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OKFkKs.jAM6dcNA();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                function8 = (Function0) objSgXstV7;
            } else {
                function8 = function0;
            }
            if (i28 != 0) {
                z11 = false;
            } else {
                z11 = z10;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1341116943, i23, i16, "net.one97.paytm.moneytransfer.eas_revamp.components.InstrumentSheetContent (InstrumentSheetContent.kt:51)");
            }
            if (composeList != null) {
                composeList2 = null;
            } else {
                composeList2 = null;
            }
            sFMiYaMK94T.rJCQt16(-617995493);
            if (composeList2 == null) {
                jqavh3 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                z23 = z11;
                unit = null;
            } else {
                sFMiYaMK94T.rJCQt16(-1865731775);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new LinkedHashSet();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                set = (Set) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                function8.invoke();
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                sFMiYaMK94T.rJCQt16(-1865711978);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    it2 = composeList.iterator();
                    i18 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i18 = -1;
                            break;
                        }
                        sFMiYaOyaOvpOs = ((p291jf.HicDZW) it2.next()).oyaOvpOs();
                        Iterator it4 = it2;
                        if (sFMiYaOyaOvpOs != null) {
                            i19 = 1;
                            if (sFMiYaOyaOvpOs.eszJ2B0a()) {
                                break;
                                break;
                            }
                        } else {
                            i19 = 1;
                        }
                        i18 += i19;
                        it2 = it4;
                    }
                    objSgXstV3 = Integer.valueOf(Math.max(i18, 0));
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                iIntValue = ((Number) objSgXstV3).intValue();
                sFMiYaMK94T.uYRSwDm();
                fxz8mb.LNd998w lNd998w2 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-617972892);
                iCoerceAtLeast = RangesKt.coerceAtLeast(lNd998w2.e0iijGfH(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(((Configuration) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E())).screenHeightDp) * 0.45f) - fxz8mb.GU39Hcg.qLLw0g(24))), 1);
                sFMiYaMK94T.uYRSwDm();
                float f11 = 16;
                iE0iijGfH = lNd998w2.e0iijGfH(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(84) + fxz8mb.GU39Hcg.qLLw0g(f11)));
                sFMiYaMK94T.rJCQt16(-1865696618);
                zN84TFkA9 = sFMiYaMK94T.n84TFkA9(iCoerceAtLeast) | sFMiYaMK94T.n84TFkA9(iE0iijGfH);
                Object objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9) {
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast / iE0iijGfH, 1);
                    if (iIntValue < iCoerceAtLeast2) {
                        iCoerceAtLeast3 = 0;
                        i17 = 0;
                    } else {
                        i17 = 0;
                        iCoerceAtLeast3 = RangesKt.coerceAtLeast((iIntValue - iCoerceAtLeast2) + 1, 0);
                    }
                    objValueOf = Integer.valueOf(iCoerceAtLeast3);
                    sFMiYaMK94T.z3luKc(objValueOf);
                } else {
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast / iE0iijGfH, 1);
                    if (iIntValue < iCoerceAtLeast2) {
                        iCoerceAtLeast3 = 0;
                        i17 = 0;
                    } else {
                        i17 = 0;
                        iCoerceAtLeast3 = RangesKt.coerceAtLeast((iIntValue - iCoerceAtLeast2) + 1, 0);
                    }
                    objValueOf = Integer.valueOf(iCoerceAtLeast3);
                    sFMiYaMK94T.z3luKc(objValueOf);
                }
                int iIntValue3 = ((Number) objValueOf).intValue();
                sFMiYaMK94T.uYRSwDm();
                pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(iIntValue3, i17, sFMiYaMK94T, i17, i13);
                sFMiYaMK94T.rJCQt16(-1865680728);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV4 == mY3jR2.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EmRtIy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OKFkKs.qLLw0g(pGzD6265ELbhX59K);
                        }
                    });
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                qwG7ExJ = (androidx.compose.runtime.QwG7ExJ) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-617902530);
                if (z11) {
                    pGzD6265ELbhX59K2 = pGzD6265ELbhX59K;
                } else {
                    pGzD6265ELbhX59K2 = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f11));
                sFMiYaMK94T.rJCQt16(-1865629442);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.LoLNhIF
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.uTIfLNK0((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV5, 1, null);
                sFMiYaMK94T.rJCQt16(-1865623584);
                if ((i23 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if ((i23 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z210 = z13 | z12;
                if ((i16 & 112) == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean zANB31q3 = z14 | z210 | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                if ((i23 & 7168) == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                boolean z211 = zANB31q3 | z15;
                if ((57344 & i23) == 16384) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z212 = z211 | z16;
                if ((458752 & i23) == 131072) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z213 = z212 | z17;
                if ((3670016 & i23) == 1048576) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean z214 = z213 | z18;
                if ((29360128 & i23) == 8388608) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean zANB31q4 = z214 | z19 | sFMiYaMK94T.aNB31q(set);
                if ((234881024 & i23) == 67108864) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean z31 = zANB31q4 | z20;
                if ((i23 & 1879048192) == 536870912) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                z22 = z21 | z31;
                Object objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (z22) {
                    sFMiYa2 = sFMiYaMK94T;
                    z23 = z11;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.SUkpKn2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.uYRSwDm(composeList, qwG7ExJ, onInstrumentSelected, z23, qLaNltKDEszJ2B0a, pGzD6265ELbhX59K, onCTAClick, onRefreshClicked, onMetaCTAClicked, function6, onPromoShown, set, function5, function7, (androidx.compose.foundation.lazy.LksRT6) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(obj);
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    z23 = z11;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.SUkpKn2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.uYRSwDm(composeList, qwG7ExJ, onInstrumentSelected, z23, qLaNltKDEszJ2B0a, pGzD6265ELbhX59K, onCTAClick, onRefreshClicked, onMetaCTAClicked, function6, onPromoShown, set, function5, function7, (androidx.compose.foundation.lazy.LksRT6) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(obj);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhZDWsfFRp3, pGzD6265ELbhX59K2, null, false, xbU7bYxejkub2, null, null, false, (Function1) obj, sFMiYa2, 24576, 236);
                unit = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            if (unit == null) {
                sFMiYa2.rJCQt16(-1865481160);
                objSgXstV6 = sFMiYa2.sgXstV();
                if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EcP69
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                sFMiYa2.uYRSwDm();
                jqavh4 = jqavh3;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh4, false, (Function1) objSgXstV6, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa2, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR4.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYa2.rJCQt16(27257513);
                while (i20 < 3) {
                    GUko5pr.eLbhX59K(sFMiYa2, 0);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa2, 6);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                Unit unit3 = Unit.INSTANCE;
            } else {
                jqavh4 = jqavh3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z24 = z23;
            function9 = function6;
            function10 = function7;
            function11 = function8;
        } else {
            if (i22 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i24 != 0) {
                sFMiYaMK94T.rJCQt16(-618013774);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (objSgXstV10 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV10 = MY3jR.njNibPNp;
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                }
                sFMiYaMK94T.uYRSwDm();
                function6 = (Function3) objSgXstV10;
            } else {
                function6 = function4;
            }
            if (i25 != 0) {
                sFMiYaMK94T.rJCQt16(-618009919);
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XHtY1tQ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.zPJpxWz((p291jf.HicDZW) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                sFMiYaMK94T.uYRSwDm();
                function5 = (Function1) objSgXstV9;
            }
            if (i26 != 0) {
                sFMiYaMK94T.rJCQt16(-618007935);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV8 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ZwLPSrZ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.rJCQt16((p291jf.HicDZW) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                function7 = (Function1) objSgXstV8;
            } else {
                function7 = function2;
            }
            if (i27 != 0) {
                sFMiYaMK94T.rJCQt16(-618006559);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.TYys0Y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OKFkKs.jAM6dcNA();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                function8 = (Function0) objSgXstV7;
            } else {
                function8 = function0;
            }
            if (i28 != 0) {
                z11 = false;
            } else {
                z11 = z10;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1341116943, i23, i16, "net.one97.paytm.moneytransfer.eas_revamp.components.InstrumentSheetContent (InstrumentSheetContent.kt:51)");
            }
            if (composeList != null) {
                composeList2 = null;
            } else {
                composeList2 = null;
            }
            sFMiYaMK94T.rJCQt16(-617995493);
            if (composeList2 == null) {
                jqavh3 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                z23 = z11;
                unit = null;
            } else {
                sFMiYaMK94T.rJCQt16(-1865731775);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new LinkedHashSet();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                set = (Set) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                function8.invoke();
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                sFMiYaMK94T.rJCQt16(-1865711978);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    it2 = composeList.iterator();
                    i18 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i18 = -1;
                            break;
                        }
                        sFMiYaOyaOvpOs = ((p291jf.HicDZW) it2.next()).oyaOvpOs();
                        Iterator it5 = it2;
                        if (sFMiYaOyaOvpOs != null) {
                            i19 = 1;
                            if (sFMiYaOyaOvpOs.eszJ2B0a()) {
                                break;
                                break;
                            }
                        } else {
                            i19 = 1;
                        }
                        i18 += i19;
                        it2 = it5;
                    }
                    objSgXstV3 = Integer.valueOf(Math.max(i18, 0));
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                iIntValue = ((Number) objSgXstV3).intValue();
                sFMiYaMK94T.uYRSwDm();
                fxz8mb.LNd998w lNd998w3 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-617972892);
                iCoerceAtLeast = RangesKt.coerceAtLeast(lNd998w3.e0iijGfH(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(((Configuration) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E())).screenHeightDp) * 0.45f) - fxz8mb.GU39Hcg.qLLw0g(24))), 1);
                sFMiYaMK94T.uYRSwDm();
                float f12 = 16;
                iE0iijGfH = lNd998w3.e0iijGfH(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(84) + fxz8mb.GU39Hcg.qLLw0g(f12)));
                sFMiYaMK94T.rJCQt16(-1865696618);
                zN84TFkA9 = sFMiYaMK94T.n84TFkA9(iCoerceAtLeast) | sFMiYaMK94T.n84TFkA9(iE0iijGfH);
                Object objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9) {
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast / iE0iijGfH, 1);
                    if (iIntValue < iCoerceAtLeast2) {
                        iCoerceAtLeast3 = 0;
                        i17 = 0;
                    } else {
                        i17 = 0;
                        iCoerceAtLeast3 = RangesKt.coerceAtLeast((iIntValue - iCoerceAtLeast2) + 1, 0);
                    }
                    objValueOf = Integer.valueOf(iCoerceAtLeast3);
                    sFMiYaMK94T.z3luKc(objValueOf);
                } else {
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast / iE0iijGfH, 1);
                    if (iIntValue < iCoerceAtLeast2) {
                        iCoerceAtLeast3 = 0;
                        i17 = 0;
                    } else {
                        i17 = 0;
                        iCoerceAtLeast3 = RangesKt.coerceAtLeast((iIntValue - iCoerceAtLeast2) + 1, 0);
                    }
                    objValueOf = Integer.valueOf(iCoerceAtLeast3);
                    sFMiYaMK94T.z3luKc(objValueOf);
                }
                int iIntValue4 = ((Number) objValueOf).intValue();
                sFMiYaMK94T.uYRSwDm();
                pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(iIntValue4, i17, sFMiYaMK94T, i17, i13);
                sFMiYaMK94T.rJCQt16(-1865680728);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV4 == mY3jR2.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EmRtIy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OKFkKs.qLLw0g(pGzD6265ELbhX59K);
                        }
                    });
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                qwG7ExJ = (androidx.compose.runtime.QwG7ExJ) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-617902530);
                if (z11) {
                    pGzD6265ELbhX59K2 = pGzD6265ELbhX59K;
                } else {
                    pGzD6265ELbhX59K2 = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f12));
                sFMiYaMK94T.rJCQt16(-1865629442);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.LoLNhIF
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.uTIfLNK0((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh3, false, (Function1) objSgXstV5, 1, null);
                sFMiYaMK94T.rJCQt16(-1865623584);
                if ((i23 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if ((i23 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z215 = z13 | z12;
                if ((i16 & 112) == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean zANB31q5 = z14 | z215 | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                if ((i23 & 7168) == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                boolean z216 = zANB31q5 | z15;
                if ((57344 & i23) == 16384) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z217 = z216 | z16;
                if ((458752 & i23) == 131072) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z218 = z217 | z17;
                if ((3670016 & i23) == 1048576) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean z219 = z218 | z18;
                if ((29360128 & i23) == 8388608) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean zANB31q6 = z219 | z19 | sFMiYaMK94T.aNB31q(set);
                if ((234881024 & i23) == 67108864) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean z32 = zANB31q6 | z20;
                if ((i23 & 1879048192) == 536870912) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                z22 = z21 | z32;
                Object objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (z22) {
                    sFMiYa2 = sFMiYaMK94T;
                    z23 = z11;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.SUkpKn2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.uYRSwDm(composeList, qwG7ExJ, onInstrumentSelected, z23, qLaNltKDEszJ2B0a, pGzD6265ELbhX59K, onCTAClick, onRefreshClicked, onMetaCTAClicked, function6, onPromoShown, set, function5, function7, (androidx.compose.foundation.lazy.LksRT6) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(obj);
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    z23 = z11;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.SUkpKn2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.uYRSwDm(composeList, qwG7ExJ, onInstrumentSelected, z23, qLaNltKDEszJ2B0a, pGzD6265ELbhX59K, onCTAClick, onRefreshClicked, onMetaCTAClicked, function6, onPromoShown, set, function5, function7, (androidx.compose.foundation.lazy.LksRT6) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(obj);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhZDWsfFRp5, pGzD6265ELbhX59K2, null, false, xbU7bYxejkub3, null, null, false, (Function1) obj, sFMiYa2, 24576, 236);
                unit = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            if (unit == null) {
                sFMiYa2.rJCQt16(-1865481160);
                objSgXstV6 = sFMiYa2.sgXstV();
                if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EcP69
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OKFkKs.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                sFMiYa2.uYRSwDm();
                jqavh4 = jqavh3;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh4, false, (Function1) objSgXstV6, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa2, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp6);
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
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR5.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYa2.rJCQt16(27257513);
                while (i20 < 3) {
                    GUko5pr.eLbhX59K(sFMiYa2, 0);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa2, 6);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                Unit unit4 = Unit.INSTANCE;
            } else {
                jqavh4 = jqavh3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z24 = z23;
            function9 = function6;
            function10 = function7;
            function11 = function8;
        }
        function12 = function5;
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AM305
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return OKFkKs.mTWLV(jqavh4, composeList, onInstrumentSelected, onCTAClick, onRefreshClicked, onMetaCTAClicked, function9, onPromoShown, function12, function10, function11, z24, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit uTIfLNK0(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "instruments-list");
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(ComposeList composeList, androidx.compose.runtime.QwG7ExJ qwG7ExJ, Function1 function1, boolean z10, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, Function2 function2, Function2 function3, Function1 function4, Function3 function5, Function1 function6, Set set, Function1 function7, Function1 function8, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        androidx.compose.foundation.lazy.LksRT6.ivfTYNl(LazyColumn, composeList.size(), null, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1181312625, true, new AAnYcst(composeList, qwG7ExJ, function1, z10, qLaNltKD, pGzD6265, function2, function3, function4, function5, function6, set, function7, function8)), 6, null);
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "instruments-shimmer");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, "instruments-shimmer");
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(p291jf.HicDZW it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }
}
