package net.one97.paytm.passbook.tags.v3.composables;

import android.content.Context;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class DrXCNOo9 {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.passbook.tags.v3.MY3jR.values().length];
            try {
                iArr[net.one97.paytm.passbook.tags.v3.MY3jR.CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[net.one97.paytm.passbook.tags.v3.MY3jR.RECOMMENDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ Function1 gmzPK;
        public final /* synthetic */ net.one97.paytm.passbook.tags.v3.N1vNRFSd njNibPNp;
        public final /* synthetic */ Wc.MY3jR vo5p9AUA;
        public final /* synthetic */ Context zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ List<List<net.one97.paytm.passbook.tags.v3.AAnYcst>> $customRows;
            final /* synthetic */ androidx.compose.foundation.lazy.grid.AfGFIA $gridState;
            final /* synthetic */ net.one97.paytm.passbook.v2.util.AAnYcst $recommendedTags;
            final /* synthetic */ net.one97.paytm.passbook.tags.v3.N1vNRFSd $state;
            int I$0;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd, List<? extends List<net.one97.paytm.passbook.tags.v3.AAnYcst>> list, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, androidx.compose.foundation.lazy.grid.AfGFIA afGFIA, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$state = n1vNRFSd;
                this.$customRows = list;
                this.$recommendedTags = aAnYcst;
                this.$gridState = afGFIA;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$state, this.$customRows, this.$recommendedTags, this.$gridState, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
            
                if (androidx.compose.foundation.lazy.grid.AfGFIA.q1ORKN(r5, r6, 0, r11, 2, null) == r0) goto L41;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    Method dump skipped, instruction units count: 214
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.tags.v3.composables.DrXCNOo9.MY3jR.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg implements Function3 {
            public final /* synthetic */ net.one97.paytm.passbook.tags.v3.N1vNRFSd njNibPNp;

            public GU39Hcg(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd) {
                this.njNibPNp = n1vNRFSd;
            }

            public final void eszJ2B0a(androidx.compose.foundation.lazy.grid.U080F item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1307191894, i10, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditTagContent.kt:390)");
                }
                IDClkQ0.yxejkub(this.njNibPNp.qLLw0g(), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tag_auto_tag_toast, sFMiYa, 0), androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), sFMiYa, 384, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((androidx.compose.foundation.lazy.grid.U080F) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW implements Function3 {
            public final /* synthetic */ Function1 njNibPNp;

            public HicDZW(Function1 function1) {
                this.njNibPNp = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit ivfTYNl(Function1 function1) {
                function1.invoke(net.one97.paytm.passbook.tags.v3.domain.IMpOqqn.VVpVRy.eszJ2B0a);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit zDWsfFRp(Function1 function1) {
                function1.invoke(net.one97.paytm.passbook.tags.v3.domain.IMpOqqn.LNd998w.eszJ2B0a);
                return Unit.INSTANCE;
            }

            public final void eLbhX59K(androidx.compose.foundation.lazy.grid.U080F item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(586162810, i10, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditTagContent.kt:404)");
                }
                sFMiYa.rJCQt16(-1376596725);
                boolean zMTWLV = sFMiYa.mTWLV(this.njNibPNp);
                final Function1 function1 = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Q5YIo
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DrXCNOo9.MY3jR.HicDZW.zDWsfFRp(function1);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-1376593451);
                boolean zMTWLV2 = sFMiYa.mTWLV(this.njNibPNp);
                final Function1 function2 = this.njNibPNp;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.CuakH3s9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DrXCNOo9.MY3jR.HicDZW.ivfTYNl(function2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                VI3TfJlk.ivfTYNl(null, 0, null, function0, (Function0) objSgXstV2, sFMiYa, 54, 4);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eLbhX59K((androidx.compose.foundation.lazy.grid.U080F) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class JQAVH {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[net.one97.paytm.passbook.tags.v3.MY3jR.values().length];
                try {
                    iArr[net.one97.paytm.passbook.tags.v3.MY3jR.CUSTOM.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[net.one97.paytm.passbook.tags.v3.MY3jR.RECOMMENDED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements Function3 {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
            public final /* synthetic */ List njNibPNp;
            public final /* synthetic */ Function1 vo5p9AUA;

            public LNd998w(List list, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = list;
                this.vo5p9AUA = function1;
                this.gmzPK = fjjWA4N;
            }

            public static final Unit ivfTYNl(Function1 function1, net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst) {
                function1.invoke(new net.one97.paytm.passbook.tags.v3.domain.IMpOqqn.JQAVH(aAnYcst));
                return Unit.INSTANCE;
            }

            public static final Unit zDWsfFRp(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 coords) {
                Intrinsics.checkNotNullParameter(coords, "coords");
                MY3jR.oyaOvpOs(fjjWA4N, Float.valueOf(fu36n3.W7Cnq5.uTIfLNK0(androidx.compose.ui.layout.XR9Xco.aXYSYCVY(coords).dUI84())));
                return Unit.INSTANCE;
            }

            public final void eLbhX59K(androidx.compose.foundation.lazy.grid.U080F item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                androidx.compose.ui.JQAVH jqavhEszJ2B0a;
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1565328930, i10, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditTagContent.kt:319)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(12));
                List<net.one97.paytm.passbook.tags.v3.AAnYcst> list = this.njNibPNp;
                final Function1 function1 = this.vo5p9AUA;
                final androidx.compose.runtime.FjjWA4N fjjWA4N = this.gmzPK;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bYxejkub, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYa, 6);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOZ7qYn);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYa.rJCQt16(1828573280);
                for (final net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst : list) {
                    sFMiYa.rJCQt16(1828579786);
                    if (aAnYcst.dUI84()) {
                        androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa.rJCQt16(942358681);
                        Object objSgXstV = sFMiYa.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.B7egvu
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DrXCNOo9.MY3jR.LNd998w.zDWsfFRp(fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV);
                        }
                        sFMiYa.uYRSwDm();
                        jqavhEszJ2B0a = androidx.compose.ui.layout.AL02fFI.eszJ2B0a(mY3jR2, (Function1) objSgXstV);
                    } else {
                        jqavhEszJ2B0a = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    androidx.compose.ui.JQAVH jqavh = jqavhEszJ2B0a;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(942375009);
                    boolean zMTWLV = sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(aAnYcst);
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.Db8eU7XV
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return DrXCNOo9.MY3jR.LNd998w.ivfTYNl(function1, aAnYcst);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    sFMiYa.uYRSwDm();
                    QLaNltKD.eLbhX59K(aAnYcst, jqavh, (Function0) objSgXstV2, sFMiYa, 0, 0);
                }
                sFMiYa.uYRSwDm();
                sFMiYa.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eLbhX59K((androidx.compose.foundation.lazy.grid.U080F) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.passbook.tags.v3.composables.DrXCNOo9$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1768MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $didAutoScrollToInitialSelection$delegate;
            final /* synthetic */ androidx.compose.foundation.lazy.grid.AfGFIA $gridState;
            final /* synthetic */ QwG7ExJ $latestCustomRows$delegate;
            final /* synthetic */ QwG7ExJ $latestRecommendedTags$delegate;
            final /* synthetic */ QwG7ExJ $latestSectionOrder$delegate;
            final /* synthetic */ QwG7ExJ $latestSelectedName$delegate;
            final /* synthetic */ net.one97.paytm.passbook.tags.v3.N1vNRFSd $state;
            int I$0;
            int I$1;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1768MY3jR(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd, androidx.compose.foundation.lazy.grid.AfGFIA afGFIA, androidx.compose.runtime.FjjWA4N fjjWA4N, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, QwG7ExJ qwG7ExJ3, QwG7ExJ qwG7ExJ4, Continuation<? super C1768MY3jR> continuation) {
                super(2, continuation);
                this.$state = n1vNRFSd;
                this.$gridState = afGFIA;
                this.$didAutoScrollToInitialSelection$delegate = fjjWA4N;
                this.$latestSelectedName$delegate = qwG7ExJ;
                this.$latestSectionOrder$delegate = qwG7ExJ2;
                this.$latestCustomRows$delegate = qwG7ExJ3;
                this.$latestRecommendedTags$delegate = qwG7ExJ4;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(long j10) {
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1768MY3jR c1768MY3jR = new C1768MY3jR(this.$state, this.$gridState, this.$didAutoScrollToInitialSelection$delegate, this.$latestSelectedName$delegate, this.$latestSectionOrder$delegate, this.$latestCustomRows$delegate, this.$latestRecommendedTags$delegate, continuation);
                c1768MY3jR.L$0 = obj;
                return c1768MY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:40:0x0096  */
            /* JADX WARN: Code duplicated, block: B:49:0x00c8  */
            /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
            /* JADX WARN: Code duplicated, block: B:53:0x00ce  */
            /* JADX WARN: Code duplicated, block: B:61:0x010d  */
            /* JADX WARN: Code duplicated, block: B:64:0x012d  */
            /* JADX WARN: Code duplicated, block: B:65:0x012e  */
            /* JADX WARN: Code duplicated, block: B:74:0x0152  */
            /* JADX WARN: Code restructure failed: missing block: B:46:0x00c2, code lost:
            
                if (androidx.compose.runtime.FtRxP0tp.eLbhX59K(r14, r13) == r0) goto L68;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x013d, code lost:
            
                if (androidx.compose.foundation.lazy.grid.AfGFIA.q1ORKN(r7, r8, 0, r13, 2, null) == r0) goto L68;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00c2 -> B:48:0x00c6). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    Method dump skipped, instruction units count: 350
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.tags.v3.composables.DrXCNOo9.MY3jR.C1768MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1768MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd implements Function3 {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N njNibPNp;

            public N1vNRFSd(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = fjjWA4N;
            }

            public final void eszJ2B0a(androidx.compose.foundation.lazy.grid.U080F item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1737438791, i10, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditTagContent.kt:347)");
                }
                IDClkQ0.dUI84(MY3jR.rtsRj(this.njNibPNp), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tag_auto_tag_toast, sFMiYa, 0), androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), sFMiYa, 384, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((androidx.compose.foundation.lazy.grid.U080F) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements Function3 {
            public final /* synthetic */ Wc.MY3jR njNibPNp;

            public RFQ3AA8(Wc.MY3jR mY3jR) {
                this.njNibPNp = mY3jR;
            }

            public final void eszJ2B0a(androidx.compose.foundation.lazy.grid.U080F item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(782143843, i10, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditTagContent.kt:309)");
                }
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_custom_tags, sFMiYa, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "net.one97.paytm:id/select-tag-custom-tags"), this.njNibPNp.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3Fk0tr, sFMiYa, 48, 0, 65528);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((androidx.compose.foundation.lazy.grid.U080F) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 implements Function3 {
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ String njNibPNp;
            public final /* synthetic */ net.one97.paytm.passbook.tags.v3.AAnYcst vo5p9AUA;

            public W7Cnq5(String str, net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst, Function1 function1) {
                this.njNibPNp = str;
                this.vo5p9AUA = aAnYcst;
                this.gmzPK = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit eLbhX59K(Function1 function1, net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst) {
                function1.invoke(new net.one97.paytm.passbook.tags.v3.domain.IMpOqqn.JQAVH(aAnYcst));
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(androidx.compose.foundation.lazy.grid.U080F item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) throws XmlPullParserException, IOException {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2055543759, i10, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditTagContent.kt:371)");
                }
                String str = this.njNibPNp;
                boolean z10 = str != null && StringsKt.equals(str, this.vo5p9AUA.zDWsfFRp(), true);
                net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst = this.vo5p9AUA;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                sFMiYa.rJCQt16(1706716883);
                boolean zMTWLV = sFMiYa.mTWLV(this.gmzPK) | sFMiYa.mTWLV(this.vo5p9AUA);
                final Function1 function1 = this.gmzPK;
                final net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst2 = this.vo5p9AUA;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.TPlO3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DrXCNOo9.MY3jR.W7Cnq5.eLbhX59K(function1, aAnYcst2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                Lx1jI.osx7Pl0E(aAnYcst, z10, jqavhOZ7qYn, (Function0) objSgXstV, sFMiYa, 384, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
                aXYSYCVY((androidx.compose.foundation.lazy.grid.U080F) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b implements Function3 {
            public final /* synthetic */ Wc.MY3jR njNibPNp;

            public XbU7b(Wc.MY3jR mY3jR) {
                this.njNibPNp = mY3jR;
            }

            public final void eszJ2B0a(androidx.compose.foundation.lazy.grid.U080F item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(262198618, i10, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditTagContent.kt:361)");
                }
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_recommended_tags, sFMiYa, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "net.one97.paytm:id/select-tag-recommended-tags"), this.njNibPNp.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3Fk0tr, sFMiYa, 48, 0, 65528);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((androidx.compose.foundation.lazy.grid.U080F) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        public MY3jR(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd, Wc.MY3jR mY3jR, Function1 function1, Context context) {
            this.njNibPNp = n1vNRFSd;
            this.vo5p9AUA = mY3jR;
            this.gmzPK = function1;
            this.zYD7SXW6 = context;
        }

        public static final List bsO5Vo(QwG7ExJ qwG7ExJ) {
            return (List) qwG7ExJ.getValue();
        }

        public static final boolean c1pvtY(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final void eImdmIyv(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final androidx.compose.foundation.lazy.grid.RFQ3AA8 eTQUrp(androidx.compose.foundation.lazy.grid.Gyx10a item) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            return androidx.compose.foundation.lazy.grid.RFQ3AA8.eszJ2B0a(androidx.compose.foundation.lazy.grid.EY5bX.eszJ2B0a(item.eszJ2B0a()));
        }

        public static final String egsKh(QwG7ExJ qwG7ExJ) {
            return (String) qwG7ExJ.getValue();
        }

        public static final androidx.compose.foundation.lazy.grid.RFQ3AA8 fk0tr(androidx.compose.foundation.lazy.grid.Gyx10a item) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            return androidx.compose.foundation.lazy.grid.RFQ3AA8.eszJ2B0a(androidx.compose.foundation.lazy.grid.EY5bX.eszJ2B0a(item.eszJ2B0a()));
        }

        public static final androidx.compose.foundation.lazy.grid.RFQ3AA8 gA0EO(androidx.compose.foundation.lazy.grid.Gyx10a item) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            return androidx.compose.foundation.lazy.grid.RFQ3AA8.eszJ2B0a(androidx.compose.foundation.lazy.grid.EY5bX.eszJ2B0a(item.eszJ2B0a()));
        }

        public static final float jAM6dcNA(androidx.compose.ui.text.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.ZTkvew3 zTkvew3, float f10, net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst) {
            return fxz8mb.NUIvmoc.dUI84(androidx.compose.ui.text.CWlPQz9u.zDWsfFRp(cWlPQz9u, new androidx.compose.ui.text.LNd998w(aAnYcst.zDWsfFRp(), null, null, 6, null), zTkvew3, 0, false, 0, null, 0L, null, null, null, false, 2044, null).nyeBEo()) + f10;
        }

        public static final androidx.compose.foundation.lazy.grid.RFQ3AA8 jdF33N(androidx.compose.foundation.lazy.grid.Gyx10a item) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            return androidx.compose.foundation.lazy.grid.RFQ3AA8.eszJ2B0a(androidx.compose.foundation.lazy.grid.EY5bX.eszJ2B0a(item.eszJ2B0a()));
        }

        public static final Unit mK94T(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, List list, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst2, Wc.MY3jR mY3jR, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N, int i10, String str, androidx.compose.foundation.lazy.grid.AliKj1I aliKj1I) {
            androidx.compose.foundation.lazy.grid.AliKj1I LazyVerticalGrid = aliKj1I;
            Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
            Iterator it2 = n1vNRFSd.zPJpxWz().iterator();
            while (it2.hasNext()) {
                int i11 = JQAVH.eszJ2B0a[((net.one97.paytm.passbook.tags.v3.MY3jR) it2.next()).ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!aAnYcst2.isEmpty()) {
                        androidx.compose.foundation.lazy.grid.AliKj1I.eLbhX59K(LazyVerticalGrid, null, new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.ZQB7k
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DrXCNOo9.MY3jR.jdF33N((androidx.compose.foundation.lazy.grid.Gyx10a) obj);
                            }
                        }, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(262198618, true, new XbU7b(mY3jR)), 5, null);
                        int i12 = 0;
                        for (Object obj : aAnYcst2) {
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            androidx.compose.foundation.lazy.grid.AliKj1I.eLbhX59K(aliKj1I, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(2055543759, true, new W7Cnq5(str, (net.one97.paytm.passbook.tags.v3.AAnYcst) obj, function1)), 7, null);
                            boolean z10 = n1vNRFSd.yxejkub() && n1vNRFSd.q1ORKN() == i12 / i10;
                            boolean z11 = i13 % i10 == 0;
                            boolean z12 = i12 == CollectionsKt.getLastIndex(aAnYcst2);
                            if (z10 && (z11 || z12)) {
                                androidx.compose.foundation.lazy.grid.AliKj1I.eLbhX59K(aliKj1I, null, new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.AL02fFI
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return DrXCNOo9.MY3jR.gA0EO((androidx.compose.foundation.lazy.grid.Gyx10a) obj2);
                                    }
                                }, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1307191894, true, new GU39Hcg(n1vNRFSd)), 5, null);
                            }
                            i12 = i13;
                        }
                    }
                } else if (!aAnYcst.isEmpty()) {
                    androidx.compose.foundation.lazy.grid.AliKj1I.eLbhX59K(aliKj1I, null, new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.Kuh1mAB7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return DrXCNOo9.MY3jR.eTQUrp((androidx.compose.foundation.lazy.grid.Gyx10a) obj2);
                        }
                    }, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(782143843, true, new RFQ3AA8(mY3jR)), 5, null);
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        List list2 = (List) it3.next();
                        androidx.compose.foundation.lazy.grid.AliKj1I.eLbhX59K(aliKj1I, null, new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.ECK8f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return DrXCNOo9.MY3jR.nyeBEo((androidx.compose.foundation.lazy.grid.Gyx10a) obj2);
                            }
                        }, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1565328930, true, new LNd998w(list2, function1, fjjWA4N)), 5, null);
                        if (n1vNRFSd.uYRSwDm()) {
                            List list3 = list2;
                            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                Iterator it4 = list3.iterator();
                                while (it4.hasNext()) {
                                    if (((net.one97.paytm.passbook.tags.v3.AAnYcst) it4.next()).dUI84()) {
                                        if (rtsRj(fjjWA4N) == null) {
                                            break;
                                        }
                                        androidx.compose.foundation.lazy.grid.AliKj1I.eLbhX59K(aliKj1I, null, new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.ZTkvew3
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) {
                                                return DrXCNOo9.MY3jR.wtGiK9b((androidx.compose.foundation.lazy.grid.Gyx10a) obj2);
                                            }
                                        }, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1737438791, true, new N1vNRFSd(fjjWA4N)), 5, null);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                LazyVerticalGrid = aliKj1I;
            }
            androidx.compose.foundation.lazy.grid.AliKj1I.eLbhX59K(aliKj1I, null, new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.VX4rr
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DrXCNOo9.MY3jR.fk0tr((androidx.compose.foundation.lazy.grid.Gyx10a) obj2);
                }
            }, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(586162810, true, new HicDZW(function1)), 5, null);
            return Unit.INSTANCE;
        }

        public static final List n84TFkA9(QwG7ExJ qwG7ExJ) {
            return (List) qwG7ExJ.getValue();
        }

        public static final androidx.compose.foundation.lazy.grid.RFQ3AA8 nyeBEo(androidx.compose.foundation.lazy.grid.Gyx10a item) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            return androidx.compose.foundation.lazy.grid.RFQ3AA8.eszJ2B0a(androidx.compose.foundation.lazy.grid.EY5bX.eszJ2B0a(item.eszJ2B0a()));
        }

        public static final void oyaOvpOs(androidx.compose.runtime.FjjWA4N fjjWA4N, Float f10) {
            fjjWA4N.setValue(f10);
        }

        public static final Float rtsRj(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return (Float) fjjWA4N.getValue();
        }

        public static final net.one97.paytm.passbook.v2.util.AAnYcst sMxPLer(QwG7ExJ qwG7ExJ) {
            return (net.one97.paytm.passbook.v2.util.AAnYcst) qwG7ExJ.getValue();
        }

        public static final androidx.compose.foundation.lazy.grid.RFQ3AA8 wtGiK9b(androidx.compose.foundation.lazy.grid.Gyx10a item) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            return androidx.compose.foundation.lazy.grid.RFQ3AA8.eszJ2B0a(androidx.compose.foundation.lazy.grid.EY5bX.eszJ2B0a(item.eszJ2B0a()));
        }

        public static final Unit z3luKc(Function1 function1, Context context) {
            function1.invoke(new net.one97.paytm.passbook.tags.v3.domain.IMpOqqn.U080F(net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(context)));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            rJCQt16((androidx.compose.foundation.layout.SFMiYa) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:49:0x014c  */
        public final void rJCQt16(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Object objEmptyList;
            Object obj;
            net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd;
            net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst;
            androidx.compose.foundation.lazy.grid.AfGFIA afGFIA;
            final net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd2;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            int i11 = (i10 & 6) == 0 ? i10 | (sFMiYa.mTWLV(BoxWithConstraints) ? 4 : 2) : i10;
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1392740362, i11, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent.<anonymous>.<anonymous> (EditTagContent.kt:143)");
            }
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            androidx.compose.ui.text.CWlPQz9u cWlPQz9uEszJ2B0a = androidx.compose.ui.text.BgOcqi.eszJ2B0a(0, sFMiYa, 0, 1);
            sFMiYa.rJCQt16(-744449984);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYa.uYRSwDm();
            final net.one97.paytm.passbook.v2.util.AAnYcst<net.one97.paytm.passbook.tags.v3.AAnYcst> aAnYcstOsx7Pl0E = this.njNibPNp.osx7Pl0E();
            net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = this.njNibPNp.eLbhX59K();
            float f10 = 12;
            float f11 = 2;
            float fCoerceAtLeast = RangesKt.coerceAtLeast(lNd998w.wsnPLH(BoxWithConstraints.ivfTYNl()) - (lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10)) * f11), 0.0f);
            this.njNibPNp.uTIfLNK0();
            final String strMTWLV = this.njNibPNp.mTWLV();
            androidx.compose.ui.text.ZTkvew3 zTkvew3ZDWsfFRp = ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp();
            float f12 = 16;
            float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(f12) * f11));
            float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            sFMiYa.rJCQt16(-744407300);
            boolean zMTWLV = sFMiYa.mTWLV(aAnYcstOsx7Pl0E) | sFMiYa.oyaOvpOs(fCoerceAtLeast);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV) {
                if (aAnYcstOsx7Pl0E.isEmpty()) {
                    objEmptyList = CollectionsKt.emptyList();
                } else {
                    objEmptyList = CollectionsKt.emptyList();
                }
                sFMiYa.z3luKc(objEmptyList);
                obj = objEmptyList;
            } else {
                obj = objSgXstV2;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    if (aAnYcstOsx7Pl0E.isEmpty() || fCoerceAtLeast <= 0.0f) {
                        objEmptyList = CollectionsKt.emptyList();
                    } else {
                        ArrayList arrayList = new ArrayList();
                        List arrayList2 = new ArrayList();
                        float f13 = 0.0f;
                        for (net.one97.paytm.passbook.tags.v3.AAnYcst aAnYcst2 : aAnYcstOsx7Pl0E) {
                            float fJAM6dcNA = jAM6dcNA(cWlPQz9uEszJ2B0a, zTkvew3ZDWsfFRp, fWsnPLH, aAnYcst2);
                            f13 = arrayList2.isEmpty() ? fJAM6dcNA : f13 + fWsnPLH2 + fJAM6dcNA;
                            if (f13 <= fCoerceAtLeast || arrayList2.isEmpty()) {
                                arrayList2.add(aAnYcst2);
                            } else {
                                arrayList.add(arrayList2);
                                arrayList2 = CollectionsKt.mutableListOf(aAnYcst2);
                                f13 = fJAM6dcNA;
                            }
                        }
                        objEmptyList = arrayList;
                        if (!arrayList2.isEmpty()) {
                            arrayList.add(arrayList2);
                            objEmptyList = arrayList;
                        }
                    }
                    sFMiYa.z3luKc(objEmptyList);
                    obj = objEmptyList;
                }
            }
            final List list = (List) obj;
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR2, 0.0f, 1, null);
            net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd3 = this.njNibPNp;
            final Wc.MY3jR mY3jR3 = this.vo5p9AUA;
            final Function1 function1 = this.gmzPK;
            final Context context = this.zYD7SXW6;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd4.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.foundation.lazy.grid.AfGFIA afGFIAAXYSYCVY = androidx.compose.foundation.lazy.grid.RNKsLmd.aXYSYCVY(0, 0, sFMiYa, 0, 3);
            QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(n1vNRFSd3.uTIfLNK0(), sFMiYa, 0);
            QwG7ExJ qwG7ExJJAM6dcNA2 = SvaBAkIt.jAM6dcNA(n1vNRFSd3.zPJpxWz(), sFMiYa, 0);
            QwG7ExJ qwG7ExJJAM6dcNA3 = SvaBAkIt.jAM6dcNA(list, sFMiYa, 0);
            QwG7ExJ qwG7ExJJAM6dcNA4 = SvaBAkIt.jAM6dcNA(aAnYcstELbhX59K, sFMiYa, 0);
            sFMiYa.rJCQt16(798911384);
            Object objSgXstV3 = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR5 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV3 == mY3jR5.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYa.z3luKc(objSgXstV3);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYa.uYRSwDm();
            Boolean boolValueOf = Boolean.valueOf(n1vNRFSd3.z3luKc());
            Boolean boolValueOf2 = Boolean.valueOf(n1vNRFSd3.gA0EO());
            sFMiYa.rJCQt16(798928646);
            boolean zMTWLV2 = sFMiYa.mTWLV(n1vNRFSd3) | sFMiYa.mTWLV(qwG7ExJJAM6dcNA) | sFMiYa.mTWLV(afGFIAAXYSYCVY) | sFMiYa.mTWLV(qwG7ExJJAM6dcNA2) | sFMiYa.mTWLV(qwG7ExJJAM6dcNA3) | sFMiYa.mTWLV(qwG7ExJJAM6dcNA4);
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV4 == mY3jR5.eszJ2B0a()) {
                objSgXstV4 = new C1768MY3jR(n1vNRFSd3, afGFIAAXYSYCVY, fjjWA4N2, qwG7ExJJAM6dcNA, qwG7ExJJAM6dcNA2, qwG7ExJJAM6dcNA3, qwG7ExJJAM6dcNA4, null);
                sFMiYa.z3luKc(objSgXstV4);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(boolValueOf, boolValueOf2, (Function2) objSgXstV4, sFMiYa, 0);
            Object[] objArr = {Boolean.valueOf(n1vNRFSd3.gA0EO()), Boolean.valueOf(n1vNRFSd3.eImdmIyv()), Boolean.valueOf(n1vNRFSd3.c1pvtY()), n1vNRFSd3.uTIfLNK0()};
            sFMiYa.rJCQt16(799011955);
            boolean zMTWLV3 = sFMiYa.mTWLV(n1vNRFSd3) | sFMiYa.aNB31q(list) | sFMiYa.mTWLV(aAnYcstELbhX59K) | sFMiYa.mTWLV(afGFIAAXYSYCVY);
            Object objSgXstV5 = sFMiYa.sgXstV();
            if (zMTWLV3 || objSgXstV5 == mY3jR5.eszJ2B0a()) {
                Object aAnYcst3 = new AAnYcst(n1vNRFSd3, list, aAnYcstELbhX59K, afGFIAAXYSYCVY, null);
                n1vNRFSd = n1vNRFSd3;
                aAnYcst = aAnYcstELbhX59K;
                afGFIA = afGFIAAXYSYCVY;
                sFMiYa.z3luKc(aAnYcst3);
                objSgXstV5 = aAnYcst3;
            } else {
                n1vNRFSd = n1vNRFSd3;
                afGFIA = afGFIAAXYSYCVY;
                aAnYcst = aAnYcstELbhX59K;
            }
            sFMiYa.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.oZ7qYn(objArr, (Function2) objSgXstV5, sFMiYa, 0);
            final int i12 = 4;
            androidx.compose.foundation.lazy.grid.AAnYcst.MY3jR mY3jR6 = new androidx.compose.foundation.lazy.grid.AAnYcst.MY3jR(4);
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 1.0f, false, 2, null);
            androidx.compose.foundation.layout.Q5YIo q5YIoELbhX59K = androidx.compose.foundation.layout.Db8eU7XV.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null);
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = n1vNRFSd4.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f12));
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub2 = n1vNRFSd4.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f10));
            sFMiYa.rJCQt16(799080693);
            boolean zMTWLV4 = sFMiYa.mTWLV(n1vNRFSd) | sFMiYa.mTWLV(aAnYcstOsx7Pl0E) | sFMiYa.mTWLV(mY3jR3) | sFMiYa.aNB31q(list) | sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(aAnYcst) | sFMiYa.mTWLV(strMTWLV);
            Object objSgXstV6 = sFMiYa.sgXstV();
            if (zMTWLV4 || objSgXstV6 == mY3jR5.eszJ2B0a()) {
                final net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst4 = aAnYcst;
                n1vNRFSd2 = n1vNRFSd;
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.passbook.tags.v3.composables.BgOcqi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return DrXCNOo9.MY3jR.mK94T(n1vNRFSd2, aAnYcstOsx7Pl0E, list, aAnYcst4, mY3jR3, function1, fjjWA4N, i12, strMTWLV, (androidx.compose.foundation.lazy.grid.AliKj1I) obj2);
                    }
                };
                sFMiYa.z3luKc(objSgXstV6);
            } else {
                n1vNRFSd2 = n1vNRFSd;
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.lazy.grid.GU39Hcg.eszJ2B0a(mY3jR6, jqavhAXYSYCVY, afGFIA, q5YIoELbhX59K, false, xbU7bYxejkub, xbU7bYxejkub2, null, false, (Function1) objSgXstV6, sFMiYa, 1772544, 400);
            boolean zEgsKh = n1vNRFSd2.egsKh();
            sFMiYa.rJCQt16(799293747);
            boolean zMTWLV5 = sFMiYa.mTWLV(function1) | sFMiYa.aNB31q(context);
            Object objSgXstV7 = sFMiYa.sgXstV();
            if (zMTWLV5 || objSgXstV7 == mY3jR5.eszJ2B0a()) {
                objSgXstV7 = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.FsJiNjAN
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrXCNOo9.MY3jR.z3luKc(function1, context);
                    }
                };
                sFMiYa.z3luKc(objSgXstV7);
            }
            sFMiYa.uYRSwDm();
            EfnyevO.eLbhX59K(zEgsKh, (Function0) objSgXstV7, sFMiYa, 0, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0433  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:59:0x010b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:63:0x011b  */
    /* JADX WARN: Code duplicated, block: B:66:0x013a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x0199  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:84:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:87:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:89:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:92:0x036d  */
    /* JADX WARN: Code duplicated, block: B:95:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:96:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:99:0x0428  */
    public static final void eLbhX59K(final net.one97.paytm.passbook.tags.v3.N1vNRFSd state, androidx.compose.ui.JQAVH jqavh, final Function1 vmEvent, final Function1 uiEvent, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.JQAVH jqavh3;
        Context context;
        Wc.MY3jR mY3jR;
        float f10;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        float f11;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        boolean z10;
        Object objSgXstV;
        float f12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(vmEvent, "vmEvent");
        Intrinsics.checkNotNullParameter(uiEvent, "uiEvent");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1146418902);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(vmEvent)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(uiEvent)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            i15 = i12;
            if ((i15 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1146418902, i15, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent (EditTagContent.kt:73)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                mY3jR = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
                f10 = 16;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(370278517);
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Q1ORKN = mY3jR3.q1ORKN();
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                f11 = 12;
                androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Q1ORKN, sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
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
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tag_your_payment, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(30), 0.0f, 11, null), "net.one97.paytm:id/select-tag-screen-title"), mY3jR.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), sFMiYaMK94T, 0, 0, 65528);
                androidx.compose.ui.graphics.vector.LNd998w lNd998wAXYSYCVY = yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.dismiss, sFMiYaMK94T, 6);
                androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.iconNeutralMedium, sFMiYaMK94T, 0), 0, 2, null);
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_close_button, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(net.one97.paytm.passbook.common.compose.AfGFIA.eszJ2B0a(mY3jR2), fxz8mb.GU39Hcg.qLLw0g(24));
                sFMiYaMK94T.rJCQt16(-744497443);
                if ((i15 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.YcaGN
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DrXCNOo9.zDWsfFRp(uiEvent);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.O0DWnU.aXYSYCVY(lNd998wAXYSYCVY, strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA, false, null, null, (Function0) objSgXstV, 7, null), "net.one97.paytm:id/select-tag-close"), null, null, 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 0, 56);
                sFMiYaMK94T.dUI84();
                f12 = 8;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYaMK94T, 6);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tags_info, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null), "net.one97.paytm:id/select-tag-description"), mY3jR.zlPyDfl(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYaMK94T, 48, 0, 65528);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.rJCQt16(1951637126);
                if (state.eTQUrp()) {
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_please_select_a_tag, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11)), "net.one97.paytm:id/select-tag-error"), mY3jR.pXVfQS(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa2, 0, 0, 65528);
                    sFMiYa2 = sFMiYa2;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
                sFMiYa2.rJCQt16(1951652598);
                if (state.z3luKc()) {
                    HUx1xD.zDWsfFRp(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), "net.one97.paytm:id/tag-loading-shimmer"), sFMiYa2, 6, 0);
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.uYRSwDm();
                    sFMiYa3 = sFMiYa2;
                } else {
                    sFMiYa2.uYRSwDm();
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR2, 0.0f, 1, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1392740362, true, new MY3jR(state, mY3jR, vmEvent, context), sFMiYa2, 54), sFMiYa2, 3078, 6);
                    sFMiYa3 = sFMiYa2;
                    sFMiYa3.uYRSwDm();
                }
                sFMiYa3.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa3 = sFMiYaMK94T;
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DrXCNOo9.ivfTYNl(state, jqavh4, vmEvent, uiEvent, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(vmEvent)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(uiEvent)) {
                i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i14 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i14;
        }
        i15 = i12;
        if ((i15 & 1171) == 1170) {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1146418902, i15, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent (EditTagContent.kt:73)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            mY3jR = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
            f10 = 16;
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR6.dUI84());
            function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR6.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(370278517);
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Q1ORKN2 = mY3jR5.q1ORKN();
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            f11 = 12;
            androidx.compose.ui.JQAVH jqavhQ1ORKN2 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), interfaceC0503RFQ3AA8Q1ORKN2, sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN2);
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
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
            function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tag_your_payment, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(30), 0.0f, 11, null), "net.one97.paytm:id/select-tag-screen-title"), mY3jR.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), sFMiYaMK94T, 0, 0, 65528);
            androidx.compose.ui.graphics.vector.LNd998w lNd998wAXYSYCVY2 = yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.dismiss, sFMiYaMK94T, 6);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY2 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.iconNeutralMedium, sFMiYaMK94T, 0), 0, 2, null);
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_close_button, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(net.one97.paytm.passbook.common.compose.AfGFIA.eszJ2B0a(mY3jR2), fxz8mb.GU39Hcg.qLLw0g(24));
            sFMiYaMK94T.rJCQt16(-744497443);
            if ((i15 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.YcaGN
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrXCNOo9.zDWsfFRp(uiEvent);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.YcaGN
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrXCNOo9.zDWsfFRp(uiEvent);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.aXYSYCVY(lNd998wAXYSYCVY2, strAXYSYCVY2, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA2, false, null, null, (Function0) objSgXstV, 7, null), "net.one97.paytm:id/select-tag-close"), null, null, 0.0f, cpUzyAXYSYCVY2, sFMiYaMK94T, 0, 56);
            sFMiYaMK94T.dUI84();
            f12 = 8;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYaMK94T, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tags_info, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null), "net.one97.paytm:id/select-tag-description"), mY3jR.zlPyDfl(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYaMK94T, 48, 0, 65528);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.rJCQt16(1951637126);
            if (state.eTQUrp()) {
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_please_select_a_tag, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11)), "net.one97.paytm:id/select-tag-error"), mY3jR.pXVfQS(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa2, 0, 0, 65528);
                sFMiYa2 = sFMiYa2;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
            sFMiYa2.rJCQt16(1951652598);
            if (state.z3luKc()) {
                HUx1xD.zDWsfFRp(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), "net.one97.paytm:id/tag-loading-shimmer"), sFMiYa2, 6, 0);
                sFMiYa2.uYRSwDm();
                sFMiYa2.uYRSwDm();
                sFMiYa3 = sFMiYa2;
            } else {
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR2, 0.0f, 1, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1392740362, true, new MY3jR(state, mY3jR, vmEvent, context), sFMiYa2, 54), sFMiYa2, 3078, 6);
                sFMiYa3 = sFMiYa2;
                sFMiYa3.uYRSwDm();
            }
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1146418902, i15, -1, "net.one97.paytm.passbook.tags.v3.composables.EditTagContent (EditTagContent.kt:73)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            mY3jR = (Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0());
            f10 = 16;
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR7.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(370278517);
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Q1ORKN3 = mY3jR7.q1ORKN();
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            f11 = 12;
            androidx.compose.ui.JQAVH jqavhQ1ORKN3 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), interfaceC0503RFQ3AA8Q1ORKN3, sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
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
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR8.dUI84());
            function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR8.osx7Pl0E());
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tag_your_payment, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(30), 0.0f, 11, null), "net.one97.paytm:id/select-tag-screen-title"), mY3jR.gbFHS2(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), sFMiYaMK94T, 0, 0, 65528);
            androidx.compose.ui.graphics.vector.LNd998w lNd998wAXYSYCVY3 = yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.dismiss, sFMiYaMK94T, 6);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY3 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.iconNeutralMedium, sFMiYaMK94T, 0), 0, 2, null);
            String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_close_button, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(net.one97.paytm.passbook.common.compose.AfGFIA.eszJ2B0a(mY3jR2), fxz8mb.GU39Hcg.qLLw0g(24));
            sFMiYaMK94T.rJCQt16(-744497443);
            if ((i15 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.YcaGN
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrXCNOo9.zDWsfFRp(uiEvent);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.tags.v3.composables.YcaGN
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrXCNOo9.zDWsfFRp(uiEvent);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.aXYSYCVY(lNd998wAXYSYCVY3, strAXYSYCVY3, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA3, false, null, null, (Function0) objSgXstV, 7, null), "net.one97.paytm:id/select-tag-close"), null, null, 0.0f, cpUzyAXYSYCVY3, sFMiYaMK94T, 0, 56);
            sFMiYaMK94T.dUI84();
            f12 = 8;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYaMK94T, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_tags_info, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null), "net.one97.paytm:id/select-tag-description"), mY3jR.zlPyDfl(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYaMK94T, 48, 0, 65528);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.rJCQt16(1951637126);
            if (state.eTQUrp()) {
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_please_select_a_tag, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11)), "net.one97.paytm:id/select-tag-error"), mY3jR.pXVfQS(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa2, 0, 0, 65528);
                sFMiYa2 = sFMiYa2;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
            sFMiYa2.rJCQt16(1951652598);
            if (state.z3luKc()) {
                HUx1xD.zDWsfFRp(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), "net.one97.paytm:id/tag-loading-shimmer"), sFMiYa2, 6, 0);
                sFMiYa2.uYRSwDm();
                sFMiYa2.uYRSwDm();
                sFMiYa3 = sFMiYa2;
            } else {
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR2, 0.0f, 1, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1392740362, true, new MY3jR(state, mY3jR, vmEvent, context), sFMiYa2, 54), sFMiYa2, 3078, 6);
                sFMiYa3 = sFMiYa2;
                sFMiYa3.uYRSwDm();
            }
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.tags.v3.composables.CWlPQz9u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DrXCNOo9.ivfTYNl(state, jqavh4, vmEvent, uiEvent, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(net.one97.paytm.passbook.tags.v3.N1vNRFSd n1vNRFSd, androidx.compose.ui.JQAVH jqavh, Function1 function1, Function1 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(n1vNRFSd, jqavh, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final boolean q1ORKN(androidx.compose.foundation.lazy.grid.AfGFIA afGFIA, int i10) {
        List listRjljd6i = afGFIA.bsO5Vo().rjljd6i();
        if ((listRjljd6i instanceof Collection) && listRjljd6i.isEmpty()) {
            return false;
        }
        Iterator it2 = listRjljd6i.iterator();
        while (it2.hasNext()) {
            if (((androidx.compose.foundation.lazy.grid.Lx1jI) it2.next()).getIndex() == i10) {
                return true;
            }
        }
        return false;
    }

    public static final boolean qLLw0g(List list, List list2) {
        if (list2.isEmpty()) {
            return false;
        }
        int iIndexOf = list.indexOf(net.one97.paytm.passbook.tags.v3.MY3jR.CUSTOM);
        int iIndexOf2 = list.indexOf(net.one97.paytm.passbook.tags.v3.MY3jR.RECOMMENDED);
        if (iIndexOf < 0) {
            return false;
        }
        return iIndexOf2 < 0 || iIndexOf < iIndexOf2;
    }

    public static final Integer rjljd6i(List list, List list2, List list3) {
        Integer numUTIfLNK0;
        if (qLLw0g(list, list2)) {
            Integer numUTIfLNK1 = uTIfLNK0(list, net.one97.paytm.passbook.tags.v3.MY3jR.CUSTOM, list2, list3);
            if (numUTIfLNK1 != null) {
                return Integer.valueOf(numUTIfLNK1.intValue() + list2.size());
            }
            return null;
        }
        if (list3.isEmpty() || (numUTIfLNK0 = uTIfLNK0(list, net.one97.paytm.passbook.tags.v3.MY3jR.RECOMMENDED, list2, list3)) == null) {
            return null;
        }
        return Integer.valueOf(numUTIfLNK0.intValue() + list3.size());
    }

    public static final Integer uTIfLNK0(List list, net.one97.paytm.passbook.tags.v3.MY3jR mY3jR, List list2, List list3) {
        int size;
        Iterator it2 = list.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            net.one97.paytm.passbook.tags.v3.MY3jR mY3jR2 = (net.one97.paytm.passbook.tags.v3.MY3jR) it2.next();
            if (mY3jR2 == mY3jR) {
                int i11 = AAnYcst.eszJ2B0a[mY3jR.ordinal()];
                if (i11 == 1) {
                    Integer numValueOf = Integer.valueOf(i10);
                    if (list2.isEmpty()) {
                        return null;
                    }
                    return numValueOf;
                }
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                Integer numValueOf2 = Integer.valueOf(i10);
                if (list3.isEmpty()) {
                    return null;
                }
                return numValueOf2;
            }
            int i12 = AAnYcst.eszJ2B0a[mY3jR2.ordinal()];
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!list3.isEmpty()) {
                    size = list3.size();
                    i10 += size + 1;
                }
            } else if (!list2.isEmpty()) {
                size = list2.size();
                i10 += size + 1;
            }
        }
        return null;
    }

    public static final Unit zDWsfFRp(Function1 function1) {
        function1.invoke(net.one97.paytm.passbook.tags.v3.domain.RkdvoZ.RFQ3AA8.eszJ2B0a);
        return Unit.INSTANCE;
    }

    public static final Integer zPJpxWz(String str, List list, List list2, List list3) {
        int size;
        Iterator it2 = list.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            if (((net.one97.paytm.passbook.tags.v3.MY3jR) it2.next()) == net.one97.paytm.passbook.tags.v3.MY3jR.CUSTOM) {
                if (list2.isEmpty()) {
                    continue;
                } else {
                    int i11 = i10 + 1;
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        List list4 = (List) it3.next();
                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                            Iterator it4 = list4.iterator();
                            while (it4.hasNext()) {
                                if (StringsKt.equals(((net.one97.paytm.passbook.tags.v3.AAnYcst) it4.next()).zDWsfFRp(), str, true)) {
                                    return Integer.valueOf(i11);
                                }
                            }
                        }
                        i11++;
                    }
                    size = list2.size();
                    i10 += size + 1;
                }
            } else if (list3.isEmpty()) {
                continue;
            } else {
                int i12 = i10 + 1;
                Iterator it5 = list3.iterator();
                while (it5.hasNext()) {
                    if (StringsKt.equals(((net.one97.paytm.passbook.tags.v3.AAnYcst) it5.next()).zDWsfFRp(), str, true)) {
                        return Integer.valueOf(i12);
                    }
                    i12++;
                }
                size = list3.size();
                i10 += size + 1;
            }
        }
        return null;
    }
}
