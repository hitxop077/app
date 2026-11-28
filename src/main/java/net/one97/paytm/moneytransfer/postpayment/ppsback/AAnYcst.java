package net.one97.paytm.moneytransfer.postpayment.ppsback;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.HicDZW;
import net.one97.paytm.common.entity.passbook.PTLUthQueryBuilder;
import net.one97.paytm.common.entity.passbook.PTLUthQueryResultState;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final int oZ7qYn = 8;
    public PpsBackRedirectConfig aXYSYCVY;
    public boolean eLbhX59K;
    public final Context eszJ2B0a;
    public Integer ivfTYNl;
    public Integer osx7Pl0E;
    public boolean zDWsfFRp;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.postpayment.ppsback.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1673AAnYcst {
        SCAN,
        GOLD_COIN,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC1673AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eLbhX59K(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AAnYcst aAnYcst = AAnYcst.this;
                this.label = 1;
                if (aAnYcst.eLbhX59K(this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[EnumC1673AAnYcst.values().length];
            try {
                iArr[EnumC1673AAnYcst.SCAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1673AAnYcst.GOLD_COIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1673AAnYcst.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = new W7Cnq5(continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PTLUthQueryResultState pTLUthQueryResultState = (PTLUthQueryResultState) this.L$0;
            return Boxing.boxBoolean((pTLUthQueryResultState instanceof PTLUthQueryResultState.Success) || (pTLUthQueryResultState instanceof PTLUthQueryResultState.Failure));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PTLUthQueryResultState pTLUthQueryResultState, Continuation<? super Boolean> continuation) {
            return ((W7Cnq5) create(pTLUthQueryResultState, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.rjljd6i(null, this);
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public final void dUI84(QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        PpsBackRedirectConfig.Companion companion = PpsBackRedirectConfig.INSTANCE;
        UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
        this.aXYSYCVY = companion.eszJ2B0a(mY3jR.q1ORKN().iSYsk6K());
        this.eLbhX59K = mY3jR.q1ORKN().k1LND7E1(this.eszJ2B0a);
        this.zDWsfFRp = mY3jR.q1ORKN().catQJwg(this.eszJ2B0a);
        Objects.toString(this.aXYSYCVY);
        if ((this.eLbhX59K || this.zDWsfFRp) && this.aXYSYCVY != null) {
            Lx1jI.zDWsfFRp(scope, null, null, new N1vNRFSd(null), 3, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0075 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0031, B:44:0x008c, B:45:0x0091, B:20:0x0047, B:33:0x006b, B:35:0x0071, B:37:0x0075, B:39:0x0079, B:40:0x007d, B:23:0x004e, B:25:0x0052, B:27:0x0056, B:29:0x005c), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0079 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:13:0x0031, B:44:0x008c, B:45:0x0091, B:20:0x0047, B:33:0x006b, B:35:0x0071, B:37:0x0075, B:39:0x0079, B:40:0x007d, B:23:0x004e, B:25:0x0052, B:27:0x0056, B:29:0x005c), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(Continuation continuation) {
        LNd998w lNd998w;
        AAnYcst aAnYcst;
        AAnYcst aAnYcst2;
        AAnYcst aAnYcst3;
        AAnYcst aAnYcst4;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objRjljd6i = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    aAnYcst2 = (AAnYcst) lNd998w.L$1;
                    aAnYcst = (AAnYcst) lNd998w.L$0;
                    ResultKt.throwOnFailure(objRjljd6i);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aAnYcst4 = (AAnYcst) lNd998w.L$1;
                    aAnYcst3 = (AAnYcst) lNd998w.L$0;
                    ResultKt.throwOnFailure(objRjljd6i);
                }
                aAnYcst4.osx7Pl0E = (Integer) objRjljd6i;
                aAnYcst = aAnYcst3;
                Integer num = aAnYcst.ivfTYNl;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objRjljd6i);
            if (!this.eLbhX59K) {
                aAnYcst = this;
                if (aAnYcst.zDWsfFRp) {
                    PpsBackRedirectConfig ppsBackRedirectConfig = aAnYcst.aXYSYCVY;
                    PpsBackRedirectConfig.SegmentConfig goldCoin = ppsBackRedirectConfig != null ? ppsBackRedirectConfig.getGoldCoin() : null;
                    lNd998w.L$0 = aAnYcst;
                    lNd998w.L$1 = aAnYcst;
                    lNd998w.label = 2;
                    objRjljd6i = aAnYcst.rjljd6i(goldCoin, lNd998w);
                    if (objRjljd6i != coroutine_suspended) {
                        aAnYcst3 = aAnYcst;
                        aAnYcst4 = aAnYcst3;
                        aAnYcst4.osx7Pl0E = (Integer) objRjljd6i;
                        aAnYcst = aAnYcst3;
                    }
                }
                Integer num2 = aAnYcst.ivfTYNl;
                return Unit.INSTANCE;
            }
            PpsBackRedirectConfig ppsBackRedirectConfig2 = this.aXYSYCVY;
            PpsBackRedirectConfig.SegmentConfig scan = ppsBackRedirectConfig2 != null ? ppsBackRedirectConfig2.getScan() : null;
            lNd998w.L$0 = this;
            lNd998w.L$1 = this;
            lNd998w.label = 1;
            objRjljd6i = rjljd6i(scan, lNd998w);
            if (objRjljd6i != coroutine_suspended) {
                aAnYcst2 = this;
                aAnYcst = aAnYcst2;
            }
            return coroutine_suspended;
            aAnYcst2.ivfTYNl = (Integer) objRjljd6i;
            if (aAnYcst.zDWsfFRp) {
                PpsBackRedirectConfig ppsBackRedirectConfig3 = aAnYcst.aXYSYCVY;
                if (ppsBackRedirectConfig3 != null) {
                }
                lNd998w.L$0 = aAnYcst;
                lNd998w.L$1 = aAnYcst;
                lNd998w.label = 2;
                objRjljd6i = aAnYcst.rjljd6i(goldCoin, lNd998w);
                if (objRjljd6i != coroutine_suspended) {
                    aAnYcst3 = aAnYcst;
                    aAnYcst4 = aAnYcst3;
                    aAnYcst4.osx7Pl0E = (Integer) objRjljd6i;
                    aAnYcst = aAnYcst3;
                }
                return coroutine_suspended;
            }
            Integer num3 = aAnYcst.ivfTYNl;
        } catch (Exception e10) {
            e10.getMessage();
        }
        return Unit.INSTANCE;
    }

    public final String ivfTYNl() {
        int i10 = RFQ3AA8.eszJ2B0a[zDWsfFRp().ordinal()];
        if (i10 == 1) {
            String strV5dmPkk = UhFXwfhx.pOWyalWZ.q1ORKN().v5dmPkk();
            if (StringsKt.isBlank(strV5dmPkk)) {
                return null;
            }
            return strV5dmPkk;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        String strWF4dOnYr = UhFXwfhx.pOWyalWZ.q1ORKN().wF4dOnYr();
        if (StringsKt.isBlank(strWF4dOnYr)) {
            return null;
        }
        return strWF4dOnYr;
    }

    public final boolean oZ7qYn(Integer num, PpsBackRedirectConfig.SegmentConfig segmentConfig) {
        return (num == null || segmentConfig == null || num.intValue() >= segmentConfig.getTxnCount()) ? false : true;
    }

    public final String osx7Pl0E() {
        int i10 = RFQ3AA8.eszJ2B0a[zDWsfFRp().ordinal()];
        if (i10 == 1) {
            return "Scanner page";
        }
        if (i10 == 2) {
            return "Gold coin";
        }
        if (i10 == 3) {
            return "no exp";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(PpsBackRedirectConfig.SegmentConfig segmentConfig, Continuation continuation) {
        XbU7b xbU7b;
        List txnTypes;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object objETQUrp = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objETQUrp);
            if (segmentConfig != null && segmentConfig.getDays() > 0 && (txnTypes = segmentConfig.getTxnTypes()) != null && !txnTypes.isEmpty()) {
                PTLUthQueryBuilder.Builder limit = new PTLUthQueryBuilder.Builder().setFromTimestamp(ZQB7k.eszJ2B0a.ivfTYNl() - TimeUnit.DAYS.toMillis(segmentConfig.getDays())).setLimit(segmentConfig.getTxnCount());
                List<Integer> txnTypes2 = segmentConfig.getTxnTypes();
                if (txnTypes2.isEmpty()) {
                    txnTypes2 = null;
                }
                if (txnTypes2 != null) {
                    limit.setTxnTypeList(txnTypes2);
                }
                HicDZW hicDZWMTWLV = SvaBAkIt.aXYSYCVY.eLbhX59K().mTWLV(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, limit.build());
                if (hicDZWMTWLV == null) {
                    return null;
                }
                W7Cnq5 w7Cnq5 = new W7Cnq5(null);
                xbU7b.label = 1;
                objETQUrp = kotlinx.coroutines.flow.Lx1jI.eTQUrp(hicDZWMTWLV, w7Cnq5, xbU7b);
                if (objETQUrp == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objETQUrp);
        PTLUthQueryResultState pTLUthQueryResultState = (PTLUthQueryResultState) objETQUrp;
        if (pTLUthQueryResultState instanceof PTLUthQueryResultState.Success) {
            return Boxing.boxInt(((PTLUthQueryResultState.Success) pTLUthQueryResultState).getResult().size());
        }
        boolean z10 = pTLUthQueryResultState instanceof PTLUthQueryResultState.Failure;
        return null;
    }

    public final EnumC1673AAnYcst zDWsfFRp() {
        Integer num = this.ivfTYNl;
        if (num == null && this.osx7Pl0E == null) {
            return EnumC1673AAnYcst.NONE;
        }
        if (this.eLbhX59K) {
            PpsBackRedirectConfig ppsBackRedirectConfig = this.aXYSYCVY;
            if (oZ7qYn(num, ppsBackRedirectConfig != null ? ppsBackRedirectConfig.getScan() : null)) {
                return EnumC1673AAnYcst.SCAN;
            }
        }
        if (this.zDWsfFRp) {
            Integer num2 = this.osx7Pl0E;
            PpsBackRedirectConfig ppsBackRedirectConfig2 = this.aXYSYCVY;
            if (oZ7qYn(num2, ppsBackRedirectConfig2 != null ? ppsBackRedirectConfig2.getGoldCoin() : null)) {
                return EnumC1673AAnYcst.GOLD_COIN;
            }
        }
        return EnumC1673AAnYcst.NONE;
    }
}
