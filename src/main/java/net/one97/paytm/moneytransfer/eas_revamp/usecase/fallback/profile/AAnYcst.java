package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile;

import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.GU39Hcg;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final net.one97.paytm.pluginupi.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objAXYSYCVY = AAnYcst.this.aXYSYCVY(null, null, this);
            return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Result.m428boximpl(objAXYSYCVY);
        }
    }

    public AAnYcst(net.one97.paytm.pluginupi.RFQ3AA8 sdk) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        this.eszJ2B0a = sdk;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x0118  */
    /* JADX WARN: Code duplicated, block: B:57:0x0120 A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:14:0x0048, B:55:0x011c, B:57:0x0120, B:60:0x012a, B:63:0x0135, B:64:0x013c), top: B:72:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x0133 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object aXYSYCVY(GU39Hcg gU39Hcg, net.one97.paytm.pluginupi.AAnYcst aAnYcst, Continuation continuation) {
        MY3jR mY3jR;
        AAnYcst aAnYcst2;
        AAnYcst aAnYcst3;
        GU39Hcg gU39Hcg2;
        net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b;
        AAnYcst aAnYcst4;
        net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b2;
        net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b3;
        AAnYcst aAnYcst5;
        Object objZDWsfFRp;
        net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b4;
        List mutableList;
        GU39Hcg gU39Hcg3 = gU39Hcg;
        net.one97.paytm.pluginupi.AAnYcst aAnYcst6 = aAnYcst;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objEszJ2B0a = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            try {
                mY3jR.L$0 = this;
                mY3jR.L$1 = gU39Hcg3;
                mY3jR.L$2 = aAnYcst6;
                mY3jR.label = 1;
                objEszJ2B0a = gU39Hcg3.eszJ2B0a(aAnYcst6, mY3jR);
                if (objEszJ2B0a != coroutine_suspended) {
                    aAnYcst2 = this;
                    aAnYcst3 = aAnYcst2;
                    gU39Hcg2 = gU39Hcg3;
                    xbU7b = (net.one97.paytm.moneytransfer.eas.model.XbU7b) objEszJ2B0a;
                    mY3jR.L$0 = aAnYcst3;
                    mY3jR.L$1 = gU39Hcg2;
                    mY3jR.L$2 = aAnYcst6;
                    mY3jR.L$3 = xbU7b;
                    mY3jR.label = 2;
                    objEszJ2B0a = gU39Hcg2.aXYSYCVY(aAnYcst6, mY3jR);
                    if (objEszJ2B0a != coroutine_suspended) {
                        aAnYcst4 = aAnYcst3;
                        net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b5 = xbU7b;
                        xbU7b3 = (net.one97.paytm.moneytransfer.eas.model.XbU7b) objEszJ2B0a;
                        xbU7b2 = xbU7b5;
                        mY3jR.L$0 = aAnYcst4;
                        mY3jR.L$1 = xbU7b2;
                        mY3jR.L$2 = xbU7b3;
                        mY3jR.L$3 = null;
                        mY3jR.label = 3;
                        objZDWsfFRp = gU39Hcg2.zDWsfFRp(aAnYcst6, mY3jR);
                        if (objZDWsfFRp != coroutine_suspended) {
                            xbU7b4 = xbU7b2;
                            objEszJ2B0a = objZDWsfFRp;
                            aAnYcst5 = aAnYcst4;
                            List list = (List) objEszJ2B0a;
                            if (list != null) {
                            }
                            if (xbU7b4 != null) {
                                Boxing.boxBoolean(mutableList.add(xbU7b4));
                            }
                            if (xbU7b3 != null) {
                                Boxing.boxBoolean(mutableList.add(xbU7b3));
                            }
                            return Result.m429constructorimpl(mutableList);
                        }
                    }
                }
            } catch (Exception e10) {
                e = e10;
                aAnYcst2 = this;
                Fe.AAnYcst.eszJ2B0a.dUI84("EAS_FALLBACK", "eas_fallback_lite_fetch_failed", TuplesKt.to("flow", "eas_fallback_default_instruments"), TuplesKt.to("exceptionClass", e.getClass().getSimpleName()));
                aAnYcst2.eszJ2B0a("eas_fallback_lite_fetch_failed");
                aAnYcst3 = aAnYcst2;
                gU39Hcg2 = gU39Hcg3;
                xbU7b = null;
                mY3jR.L$0 = aAnYcst3;
                mY3jR.L$1 = gU39Hcg2;
                mY3jR.L$2 = aAnYcst6;
                mY3jR.L$3 = xbU7b;
                mY3jR.label = 2;
                objEszJ2B0a = gU39Hcg2.aXYSYCVY(aAnYcst6, mY3jR);
                if (objEszJ2B0a != coroutine_suspended) {
                    aAnYcst4 = aAnYcst3;
                    net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b6 = xbU7b;
                    xbU7b3 = (net.one97.paytm.moneytransfer.eas.model.XbU7b) objEszJ2B0a;
                    xbU7b2 = xbU7b6;
                    mY3jR.L$0 = aAnYcst4;
                    mY3jR.L$1 = xbU7b2;
                    mY3jR.L$2 = xbU7b3;
                    mY3jR.L$3 = null;
                    mY3jR.label = 3;
                    objZDWsfFRp = gU39Hcg2.zDWsfFRp(aAnYcst6, mY3jR);
                    if (objZDWsfFRp != coroutine_suspended) {
                        xbU7b4 = xbU7b2;
                        objEszJ2B0a = objZDWsfFRp;
                        aAnYcst5 = aAnYcst4;
                        List list2 = (List) objEszJ2B0a;
                        if (list2 != null) {
                        }
                        if (xbU7b4 != null) {
                            Boxing.boxBoolean(mutableList.add(xbU7b4));
                        }
                        if (xbU7b3 != null) {
                            Boxing.boxBoolean(mutableList.add(xbU7b3));
                        }
                        return Result.m429constructorimpl(mutableList);
                    }
                }
                return coroutine_suspended;
            }
            return coroutine_suspended;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xbU7b3 = (net.one97.paytm.moneytransfer.eas.model.XbU7b) mY3jR.L$2;
                xbU7b4 = (net.one97.paytm.moneytransfer.eas.model.XbU7b) mY3jR.L$1;
                aAnYcst5 = (AAnYcst) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    List list3 = (List) objEszJ2B0a;
                    mutableList = list3 != null ? CollectionsKt.toMutableList((Collection) list3) : null;
                    if (xbU7b4 != null && mutableList != null) {
                        Boxing.boxBoolean(mutableList.add(xbU7b4));
                    }
                    if (xbU7b3 != null && mutableList != null) {
                        Boxing.boxBoolean(mutableList.add(xbU7b3));
                    }
                    return Result.m429constructorimpl(mutableList);
                } catch (Exception e11) {
                    e = e11;
                    Fe.AAnYcst.eszJ2B0a.eLbhX59K("EAS_FALLBACK", "eas_fallback_default_aggregate_failed", e, TuplesKt.to("flow", "eas_fallback_default_instruments"), TuplesKt.to("exceptionClass", e.getClass().getSimpleName()));
                    aAnYcst5.eszJ2B0a("eas_fallback_default_aggregate_failed");
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m429constructorimpl(ResultKt.createFailure(e));
                }
            }
            xbU7b = (net.one97.paytm.moneytransfer.eas.model.XbU7b) mY3jR.L$3;
            aAnYcst6 = (net.one97.paytm.pluginupi.AAnYcst) mY3jR.L$2;
            gU39Hcg2 = (GU39Hcg) mY3jR.L$1;
            aAnYcst4 = (AAnYcst) mY3jR.L$0;
            try {
                ResultKt.throwOnFailure(objEszJ2B0a);
                net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b7 = xbU7b;
                xbU7b3 = (net.one97.paytm.moneytransfer.eas.model.XbU7b) objEszJ2B0a;
                xbU7b2 = xbU7b7;
            } catch (Exception e12) {
                e = e12;
                Fe.AAnYcst.eszJ2B0a.dUI84("EAS_FALLBACK", "eas_fallback_circle_fetch_failed", TuplesKt.to("flow", "eas_fallback_default_instruments"), TuplesKt.to("exceptionClass", e.getClass().getSimpleName()));
                aAnYcst4.eszJ2B0a("eas_fallback_circle_fetch_failed");
                xbU7b2 = xbU7b;
                xbU7b3 = null;
            }
            try {
                mY3jR.L$0 = aAnYcst4;
                mY3jR.L$1 = xbU7b2;
                mY3jR.L$2 = xbU7b3;
                mY3jR.L$3 = null;
                mY3jR.label = 3;
                objZDWsfFRp = gU39Hcg2.zDWsfFRp(aAnYcst6, mY3jR);
                if (objZDWsfFRp != coroutine_suspended) {
                    xbU7b4 = xbU7b2;
                    objEszJ2B0a = objZDWsfFRp;
                    aAnYcst5 = aAnYcst4;
                    List list4 = (List) objEszJ2B0a;
                    if (list4 != null) {
                    }
                    if (xbU7b4 != null) {
                        Boxing.boxBoolean(mutableList.add(xbU7b4));
                    }
                    if (xbU7b3 != null) {
                        Boxing.boxBoolean(mutableList.add(xbU7b3));
                    }
                    return Result.m429constructorimpl(mutableList);
                }
                return coroutine_suspended;
            } catch (Exception e13) {
                e = e13;
                aAnYcst5 = aAnYcst4;
                Fe.AAnYcst.eszJ2B0a.eLbhX59K("EAS_FALLBACK", "eas_fallback_default_aggregate_failed", e, TuplesKt.to("flow", "eas_fallback_default_instruments"), TuplesKt.to("exceptionClass", e.getClass().getSimpleName()));
                aAnYcst5.eszJ2B0a("eas_fallback_default_aggregate_failed");
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m429constructorimpl(ResultKt.createFailure(e));
            }
        }
        net.one97.paytm.pluginupi.AAnYcst aAnYcst7 = (net.one97.paytm.pluginupi.AAnYcst) mY3jR.L$2;
        GU39Hcg gU39Hcg4 = (GU39Hcg) mY3jR.L$1;
        aAnYcst2 = (AAnYcst) mY3jR.L$0;
        try {
            ResultKt.throwOnFailure(objEszJ2B0a);
            aAnYcst6 = aAnYcst7;
            gU39Hcg3 = gU39Hcg4;
            try {
                aAnYcst3 = aAnYcst2;
                gU39Hcg2 = gU39Hcg3;
                xbU7b = (net.one97.paytm.moneytransfer.eas.model.XbU7b) objEszJ2B0a;
            } catch (Exception e14) {
                e = e14;
                Fe.AAnYcst.eszJ2B0a.dUI84("EAS_FALLBACK", "eas_fallback_lite_fetch_failed", TuplesKt.to("flow", "eas_fallback_default_instruments"), TuplesKt.to("exceptionClass", e.getClass().getSimpleName()));
                aAnYcst2.eszJ2B0a("eas_fallback_lite_fetch_failed");
                aAnYcst3 = aAnYcst2;
                gU39Hcg2 = gU39Hcg3;
                xbU7b = null;
            }
        } catch (Exception e15) {
            e = e15;
            aAnYcst6 = aAnYcst7;
            gU39Hcg3 = gU39Hcg4;
            Fe.AAnYcst.eszJ2B0a.dUI84("EAS_FALLBACK", "eas_fallback_lite_fetch_failed", TuplesKt.to("flow", "eas_fallback_default_instruments"), TuplesKt.to("exceptionClass", e.getClass().getSimpleName()));
            aAnYcst2.eszJ2B0a("eas_fallback_lite_fetch_failed");
            aAnYcst3 = aAnYcst2;
            gU39Hcg2 = gU39Hcg3;
            xbU7b = null;
            mY3jR.L$0 = aAnYcst3;
            mY3jR.L$1 = gU39Hcg2;
            mY3jR.L$2 = aAnYcst6;
            mY3jR.L$3 = xbU7b;
            mY3jR.label = 2;
            objEszJ2B0a = gU39Hcg2.aXYSYCVY(aAnYcst6, mY3jR);
            if (objEszJ2B0a != coroutine_suspended) {
                aAnYcst4 = aAnYcst3;
                net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b8 = xbU7b;
                xbU7b3 = (net.one97.paytm.moneytransfer.eas.model.XbU7b) objEszJ2B0a;
                xbU7b2 = xbU7b8;
                mY3jR.L$0 = aAnYcst4;
                mY3jR.L$1 = xbU7b2;
                mY3jR.L$2 = xbU7b3;
                mY3jR.L$3 = null;
                mY3jR.label = 3;
                objZDWsfFRp = gU39Hcg2.zDWsfFRp(aAnYcst6, mY3jR);
                if (objZDWsfFRp != coroutine_suspended) {
                    xbU7b4 = xbU7b2;
                    objEszJ2B0a = objZDWsfFRp;
                    aAnYcst5 = aAnYcst4;
                    List list5 = (List) objEszJ2B0a;
                    if (list5 != null) {
                    }
                    if (xbU7b4 != null) {
                        Boxing.boxBoolean(mutableList.add(xbU7b4));
                    }
                    if (xbU7b3 != null) {
                        Boxing.boxBoolean(mutableList.add(xbU7b3));
                    }
                    return Result.m429constructorimpl(mutableList);
                }
            }
            return coroutine_suspended;
        }
        try {
            mY3jR.L$0 = aAnYcst3;
            mY3jR.L$1 = gU39Hcg2;
            mY3jR.L$2 = aAnYcst6;
            mY3jR.L$3 = xbU7b;
            mY3jR.label = 2;
            objEszJ2B0a = gU39Hcg2.aXYSYCVY(aAnYcst6, mY3jR);
            if (objEszJ2B0a != coroutine_suspended) {
                aAnYcst4 = aAnYcst3;
                net.one97.paytm.moneytransfer.eas.model.XbU7b xbU7b9 = xbU7b;
                xbU7b3 = (net.one97.paytm.moneytransfer.eas.model.XbU7b) objEszJ2B0a;
                xbU7b2 = xbU7b9;
                mY3jR.L$0 = aAnYcst4;
                mY3jR.L$1 = xbU7b2;
                mY3jR.L$2 = xbU7b3;
                mY3jR.L$3 = null;
                mY3jR.label = 3;
                objZDWsfFRp = gU39Hcg2.zDWsfFRp(aAnYcst6, mY3jR);
                if (objZDWsfFRp != coroutine_suspended) {
                    xbU7b4 = xbU7b2;
                    objEszJ2B0a = objZDWsfFRp;
                    aAnYcst5 = aAnYcst4;
                    List list6 = (List) objEszJ2B0a;
                    if (list6 != null) {
                    }
                    if (xbU7b4 != null) {
                        Boxing.boxBoolean(mutableList.add(xbU7b4));
                    }
                    if (xbU7b3 != null) {
                        Boxing.boxBoolean(mutableList.add(xbU7b3));
                    }
                    return Result.m429constructorimpl(mutableList);
                }
            }
        } catch (Exception e16) {
            e = e16;
            aAnYcst4 = aAnYcst3;
            Fe.AAnYcst.eszJ2B0a.dUI84("EAS_FALLBACK", "eas_fallback_circle_fetch_failed", TuplesKt.to("flow", "eas_fallback_default_instruments"), TuplesKt.to("exceptionClass", e.getClass().getSimpleName()));
            aAnYcst4.eszJ2B0a("eas_fallback_circle_fetch_failed");
            xbU7b2 = xbU7b;
            xbU7b3 = null;
        }
        return coroutine_suspended;
    }

    public final void eszJ2B0a(String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
            rfq3aa8ELbhX59K.rjljd6i(rfq3aa8ELbhX59K.getApplicationContext(), p138ef.GU39Hcg.qLLw0g.eszJ2B0a().aXYSYCVY(str).zPJpxWz(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EAS).oZ7qYn("eas_fallback_default_instruments").qLLw0g("TPAP_MONEYTRANSFER").dUI84(str).eszJ2B0a());
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
