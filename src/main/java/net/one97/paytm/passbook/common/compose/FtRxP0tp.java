package net.one97.paytm.passbook.common.compose;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.platform.S9Hj6Bxi;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FtRxP0tp {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $contentBottomPx$delegate;
        final /* synthetic */ boolean $hasListingContent;
        final /* synthetic */ int $listAreaHeightPx;
        final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $listState;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.common.compose.FtRxP0tp$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1734MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N njNibPNp;

            public C1734MY3jR(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = fjjWA4N;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.lazy.Gyx10a gyx10a, Continuation continuation) {
                List listRjljd6i = gyx10a.rjljd6i();
                int iDUI84 = gyx10a.dUI84();
                if (listRjljd6i.isEmpty() || iDUI84 == 0) {
                    FtRxP0tp.rjljd6i(this.njNibPNp, null);
                    return Unit.INSTANCE;
                }
                androidx.compose.foundation.lazy.Bv3FS bv3FS = (androidx.compose.foundation.lazy.Bv3FS) CollectionsKt.last(listRjljd6i);
                FtRxP0tp.rjljd6i(this.njNibPNp, bv3FS.getIndex() == iDUI84 + (-1) ? Boxing.boxInt(bv3FS.eszJ2B0a() + bv3FS.aXYSYCVY()) : null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, int i10, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$hasListingContent = z10;
            this.$listAreaHeightPx = i10;
            this.$contentBottomPx$delegate = fjjWA4N;
            this.$listState = pGzD6265;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$hasListingContent, this.$listAreaHeightPx, this.$contentBottomPx$delegate, this.$listState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$hasListingContent || this.$listAreaHeightPx <= 0) {
                    FtRxP0tp.rjljd6i(this.$contentBottomPx$delegate, null);
                    return Unit.INSTANCE;
                }
                final androidx.compose.foundation.lazy.PGzD6265 pGzD6265 = this.$listState;
                kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = SvaBAkIt.rtsRj(new Function0() { // from class: net.one97.paytm.passbook.common.compose.KpPYc30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return pGzD6265.c1pvtY();
                    }
                });
                C1734MY3jR c1734MY3jR = new C1734MY3jR(this.$contentBottomPx$delegate);
                this.label = 1;
                if (hicDZWRtsRj.collect(c1734MY3jR, this) == coroutine_suspended) {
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
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0071 A[PHI: r1
  0x0071: PHI (r1v20 boolean) = (r1v11 boolean), (r1v21 boolean) binds: [B:15:0x006f, B:11:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x010f  */
    /* JADX WARN: Code duplicated, block: B:61:0x012a  */
    public static final float dUI84(androidx.compose.foundation.lazy.PGzD6265 listState, int i10, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        boolean z11;
        boolean z12;
        boolean z13;
        Object objSgXstV;
        Integer numOZ7qYn;
        boolean zMTWLV;
        Object objSgXstV2;
        float fQLLw0g;
        Intrinsics.checkNotNullParameter(listState, "listState");
        sFMiYa.rJCQt16(-794284123);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-794284123, i11, -1, "net.one97.paytm.passbook.common.compose.rememberRevampLazyListBottomFillHeight (RevampTxnListingBottomFill.kt:50)");
        }
        sFMiYa.rJCQt16(-925682545);
        Object objSgXstV3 = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
            sFMiYa.z3luKc(objSgXstV3);
        }
        androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
        sFMiYa.uYRSwDm();
        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
        Integer numValueOf = Integer.valueOf(i10);
        Boolean boolValueOf = Boolean.valueOf(z10);
        sFMiYa.rJCQt16(-925677162);
        if (((i11 & 896) ^ 384) > 256) {
            z11 = z10;
            if (sFMiYa.rtsRj(z11)) {
                z12 = true;
            }
            int i12 = (i11 & 112) ^ 48;
            z13 = z12 | ((i12 <= 32 && sFMiYa.n84TFkA9(i10)) || (i11 & 48) == 32) | ((((i11 & 14) ^ 6) <= 4 && sFMiYa.mTWLV(listState)) || (i11 & 6) == 4);
            objSgXstV = sFMiYa.sgXstV();
            if (z13 || objSgXstV == mY3jR.eszJ2B0a()) {
                Object mY3jR2 = new MY3jR(z11, i10, fjjWA4N, listState, null);
                sFMiYa.z3luKc(mY3jR2);
                objSgXstV = mY3jR2;
            }
            sFMiYa.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.ivfTYNl(listState, numValueOf, boolValueOf, (Function2) objSgXstV, sFMiYa, i11 & 1022);
            numOZ7qYn = oZ7qYn(fjjWA4N);
            sFMiYa.rJCQt16(-925653150);
            zMTWLV = sFMiYa.mTWLV(numOZ7qYn) | ((i12 <= 32 && sFMiYa.n84TFkA9(i10)) || (i11 & 48) == 32);
            objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                if (numOZ7qYn != null || 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v0 int
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 305
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.common.compose.FtRxP0tp.dUI84(androidx.compose.foundation.lazy.PGzD6265, int, boolean, androidx.compose.runtime.SFMiYa, int):float");
            }

            /* JADX WARN: Code duplicated, block: B:30:0x0054 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:31:0x0056  */
            /* JADX WARN: Code duplicated, block: B:32:0x0059  */
            /* JADX WARN: Code duplicated, block: B:35:0x0060  */
            /* JADX WARN: Code duplicated, block: B:38:0x0072  */
            /* JADX WARN: Code duplicated, block: B:40:0x0078  */
            /* JADX WARN: Code duplicated, block: B:43:0x0081  */
            /* JADX WARN: Code duplicated, block: B:45:0x008a  */
            /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
            /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
            /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
            public static final void eLbhX59K(final float f10, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
                int i12;
                androidx.compose.ui.JQAVH jqavh2;
                final androidx.compose.ui.JQAVH jqavh3;
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo2;
                androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1527853830);
                if ((i11 & 1) != 0) {
                    i12 = i10 | 6;
                } else if ((i10 & 6) == 0) {
                    i12 = (sFMiYaMK94T.oyaOvpOs(f10) ? 4 : 2) | i10;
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
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1527853830, i12, -1, "net.one97.paytm.passbook.common.compose.RevampTxnListingBottomFill (RevampTxnListingBottomFill.kt:29)");
                        }
                        if (fxz8mb.GU39Hcg.zPJpxWz(f10, fxz8mb.GU39Hcg.qLLw0g(0)) <= 0) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.IJQvNt
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return FtRxP0tp.zDWsfFRp(f10, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), f10), CuakH3s9.eLbhX59K(), 0.0f, 2, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), "net.one97.paytm:id/revamp-txn-listing-bottom-fill"), sFMiYaMK94T, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        jqavh3 = jqavh2;
                    }
                    oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.D4KLUvX
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FtRxP0tp.ivfTYNl(f10, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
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
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1527853830, i12, -1, "net.one97.paytm.passbook.common.compose.RevampTxnListingBottomFill (RevampTxnListingBottomFill.kt:29)");
                    }
                    if (fxz8mb.GU39Hcg.zPJpxWz(f10, fxz8mb.GU39Hcg.qLLw0g(0)) <= 0) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.IJQvNt
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FtRxP0tp.zDWsfFRp(f10, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), f10), CuakH3s9.eLbhX59K(), 0.0f, 2, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), "net.one97.paytm:id/revamp-txn-listing-bottom-fill"), sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i13 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1527853830, i12, -1, "net.one97.paytm.passbook.common.compose.RevampTxnListingBottomFill (RevampTxnListingBottomFill.kt:29)");
                    }
                    if (fxz8mb.GU39Hcg.zPJpxWz(f10, fxz8mb.GU39Hcg.qLLw0g(0)) <= 0) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.IJQvNt
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FtRxP0tp.zDWsfFRp(f10, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), f10), CuakH3s9.eLbhX59K(), 0.0f, 2, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), "net.one97.paytm:id/revamp-txn-listing-bottom-fill"), sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.D4KLUvX
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FtRxP0tp.ivfTYNl(f10, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            public static final Unit ivfTYNl(float f10, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
                eLbhX59K(f10, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
                return Unit.INSTANCE;
            }

            public static final Integer oZ7qYn(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (Integer) fjjWA4N.getValue();
            }

            public static final void rjljd6i(androidx.compose.runtime.FjjWA4N fjjWA4N, Integer num) {
                fjjWA4N.setValue(num);
            }

            public static final Unit zDWsfFRp(float f10, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
                eLbhX59K(f10, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
                return Unit.INSTANCE;
            }
        }
