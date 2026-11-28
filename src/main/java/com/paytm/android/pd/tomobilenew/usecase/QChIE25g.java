package com.paytm.android.pd.tomobilenew.usecase;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.S104V;
import org.json.JSONObject;
import p524r4.SuggestionExperiment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class QChIE25g implements UjGBKKw {
    public static final MY3jR q1ORKN = new MY3jR(null);
    public static final int uTIfLNK0 = 8;
    public final H3.MY3jR aXYSYCVY;
    public final com.paytm.android.pd.tomobilenew.repo.N1vNRFSd dUI84;
    public final com.paytm.android.pd.common.manager.utility.MY3jR eLbhX59K;
    public final O3.RFQ3AA8 eszJ2B0a;
    public final W7Cnq5 ivfTYNl;
    public final com.paytm.android.pd.tomobilenew.repo.AAnYcst oZ7qYn;
    public final Db8eU7XV osx7Pl0E;
    public IDClkQ0 qLLw0g;
    public final kotlinx.coroutines.UjGBKKw rjljd6i;
    public final G3.MY3jR zDWsfFRp;
    public final kotlinx.coroutines.QLaNltKD zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QChIE25g.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QChIE25g qChIE25g = QChIE25g.this;
                this.label = 1;
                if (qChIE25g.eLbhX59K(this) == coroutine_suspended) {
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
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QChIE25g.this.eLbhX59K(this);
        }
    }

    public QChIE25g(O3.RFQ3AA8 communicator, H3.MY3jR configStore, com.paytm.android.pd.common.manager.utility.MY3jR utility, G3.MY3jR analytics, W7Cnq5 getApplicableSuggestionExperiment, Db8eU7XV suggestionProvider, com.paytm.android.pd.tomobilenew.repo.N1vNRFSd suggestionCacheRepo, com.paytm.android.pd.tomobilenew.repo.AAnYcst suggestionCacheHawkEye, kotlinx.coroutines.UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(getApplicableSuggestionExperiment, "getApplicableSuggestionExperiment");
        Intrinsics.checkNotNullParameter(suggestionProvider, "suggestionProvider");
        Intrinsics.checkNotNullParameter(suggestionCacheRepo, "suggestionCacheRepo");
        Intrinsics.checkNotNullParameter(suggestionCacheHawkEye, "suggestionCacheHawkEye");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = communicator;
        this.aXYSYCVY = configStore;
        this.eLbhX59K = utility;
        this.zDWsfFRp = analytics;
        this.ivfTYNl = getApplicableSuggestionExperiment;
        this.osx7Pl0E = suggestionProvider;
        this.dUI84 = suggestionCacheRepo;
        this.oZ7qYn = suggestionCacheHawkEye;
        this.rjljd6i = ioDispatcher;
        this.zPJpxWz = kotlinx.coroutines.YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(ioDispatcher));
    }

    public final void aXYSYCVY(String str, String str2, long j10, int i10) {
        if (this.aXYSYCVY.uYRSwDm()) {
            this.zDWsfFRp.ivfTYNl(new G3.XbU7b(G3.RFQ3AA8.KEY_TO_MOBILE_SUGGESTION_WITHOUT_TABS.getValue(), G3.LNd998w.TO_MOBILE_SUGGESTION_CACHE.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), "fav_refresh", str, null, "refresh_pin_unpin", null, new JSONObject().put("mode", "background").put("result", str2).toString(), String.valueOf(j10), null, String.valueOf(i10), 1184, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x013c A[Catch: CancellationException -> 0x0053, Exception -> 0x0148, TryCatch #6 {Exception -> 0x0148, blocks: (B:52:0x0124, B:53:0x0136, B:55:0x013c, B:57:0x0144, B:60:0x014d, B:61:0x0158), top: B:97:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0144 A[Catch: CancellationException -> 0x0053, Exception -> 0x0148, TryCatch #6 {Exception -> 0x0148, blocks: (B:52:0x0124, B:53:0x0136, B:55:0x013c, B:57:0x0144, B:60:0x014d, B:61:0x0158), top: B:97:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x017d  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bf A[Catch: Exception -> 0x01ef, CancellationException -> 0x01f4, TryCatch #11 {CancellationException -> 0x01f4, Exception -> 0x01ef, blocks: (B:65:0x0182, B:67:0x01bf, B:74:0x01fa, B:76:0x0200), top: B:103:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01fa A[Catch: Exception -> 0x01ef, CancellationException -> 0x01f4, TryCatch #11 {CancellationException -> 0x01f4, Exception -> 0x01ef, blocks: (B:65:0x0182, B:67:0x01bf, B:74:0x01fa, B:76:0x0200), top: B:103:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x01bf, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0078: MOVE (r6 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:121), block:B:28:0x0078 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v6, types: [long] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [long] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v7, types: [long] */
    public final Object eLbhX59K(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        long j10;
        QChIE25g qChIE25g;
        QChIE25g qChIE25g2;
        long j11;
        QChIE25g qChIE25g3;
        String str;
        SuggestionExperiment suggestionExperiment;
        List arrayList;
        SuggestionExperiment suggestionExperiment2;
        ?? r13;
        QChIE25g qChIE25g4;
        long j12;
        ?? r14;
        List list;
        long j13;
        String str2;
        String experimentID;
        int i10;
        long jCurrentTimeMillis;
        SuggestionExperiment suggestionExperiment3;
        Db8eU7XV db8eU7XV;
        String value;
        long j14;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i11 = rfq3aa8.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i11 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object objEszJ2B0a = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = rfq3aa9.label;
        ?? r10 = 1;
        try {
            try {
                try {
                    if (i12 == 0) {
                        ResultKt.throwOnFailure(objEszJ2B0a);
                        if (this.aXYSYCVY.fk0tr().isCacheDisabled()) {
                            com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: skipped, cache disabled by GTM");
                            return Unit.INSTANCE;
                        }
                        String strK1RnCK1W = this.eszJ2B0a.k1RnCK1W();
                        if (strK1RnCK1W == null) {
                            com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: skipped, no logged-in user");
                            return Unit.INSTANCE;
                        }
                        long jELbhX59K = this.dUI84.eLbhX59K();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: start gen=" + jELbhX59K + " (favourite changed)");
                        try {
                            W7Cnq5 w7Cnq5 = this.ivfTYNl;
                            rfq3aa9.L$0 = this;
                            rfq3aa9.L$1 = strK1RnCK1W;
                            rfq3aa9.J$0 = jELbhX59K;
                            rfq3aa9.J$1 = jCurrentTimeMillis2;
                            rfq3aa9.label = 1;
                            str = strK1RnCK1W;
                            objEszJ2B0a = W7Cnq5.MY3jR.eszJ2B0a(w7Cnq5, str, null, rfq3aa9, 2, null);
                            if (objEszJ2B0a != coroutine_suspended) {
                                qChIE25g3 = this;
                                j10 = jELbhX59K;
                                j11 = jCurrentTimeMillis2;
                            }
                            return coroutine_suspended;
                        } catch (CancellationException e10) {
                            e = e10;
                            j10 = jELbhX59K;
                            com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: cancelled gen=" + j10);
                            throw e;
                        } catch (Exception e11) {
                            e = e11;
                            qChIE25g2 = this;
                            j10 = jELbhX59K;
                            r14 = jCurrentTimeMillis2;
                            r10 = r14;
                            com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: FAILED gen=" + j10 + " " + e.getClass().getSimpleName());
                            com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst = qChIE25g2.oZ7qYn;
                            ?? CurrentTimeMillis = System.currentTimeMillis() - r10;
                            aAnYcst.eszJ2B0a("build_failed gen=" + j10 + " via=fav_background buildMs=" + ((long) CurrentTimeMillis) + " error=" + e.getClass().getSimpleName());
                            qChIE25g2.aXYSYCVY(null, "build_failed", System.currentTimeMillis() - r10, 0);
                            return Unit.INSTANCE;
                        }
                    }
                    try {
                        if (i12 != 1) {
                            if (i12 == 2) {
                                long j15 = rfq3aa9.J$1;
                                j10 = rfq3aa9.J$0;
                                SuggestionExperiment suggestionExperiment4 = (SuggestionExperiment) rfq3aa9.L$2;
                                String str3 = (String) rfq3aa9.L$1;
                                QChIE25g qChIE25g5 = (QChIE25g) rfq3aa9.L$0;
                                ResultKt.throwOnFailure(objEszJ2B0a);
                                j11 = j15;
                                str = str3;
                                qChIE25g3 = qChIE25g5;
                                suggestionExperiment = suggestionExperiment4;
                                try {
                                    Iterable iterable = (Iterable) objEszJ2B0a;
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                                    i10 = 0;
                                    for (Object obj : iterable) {
                                        int i13 = i10 + 1;
                                        if (i10 < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        arrayList.add(com.paytm.android.pd.tomobilenew.repo.JQAVH.eLbhX59K((p524r4.HicDZW) obj, i13));
                                        i10 = i13;
                                    }
                                    jCurrentTimeMillis = System.currentTimeMillis() - j11;
                                    com.paytm.android.pd.tomobilenew.repo.N1vNRFSd n1vNRFSd = qChIE25g3.dUI84;
                                    boolean zRjljd6i = qChIE25g3.eLbhX59K.rjljd6i();
                                    rfq3aa9.L$0 = qChIE25g3;
                                    rfq3aa9.L$1 = suggestionExperiment;
                                    rfq3aa9.L$2 = arrayList;
                                    rfq3aa9.J$0 = j10;
                                    rfq3aa9.J$1 = j11;
                                    rfq3aa9.J$2 = jCurrentTimeMillis;
                                    rfq3aa9.label = 3;
                                    objEszJ2B0a = n1vNRFSd.eszJ2B0a(str, suggestionExperiment, zRjljd6i, j10, arrayList, rfq3aa9);
                                    if (objEszJ2B0a != coroutine_suspended) {
                                        suggestionExperiment2 = suggestionExperiment;
                                        j12 = jCurrentTimeMillis;
                                        qChIE25g4 = qChIE25g3;
                                        r13 = j11;
                                    }
                                    return coroutine_suspended;
                                } catch (Exception e12) {
                                    e = e12;
                                    r10 = j11;
                                    qChIE25g2 = qChIE25g3;
                                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: FAILED gen=" + j10 + " " + e.getClass().getSimpleName());
                                    com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst2 = qChIE25g2.oZ7qYn;
                                    ?? CurrentTimeMillis2 = System.currentTimeMillis() - r10;
                                    aAnYcst2.eszJ2B0a("build_failed gen=" + j10 + " via=fav_background buildMs=" + ((long) CurrentTimeMillis2) + " error=" + e.getClass().getSimpleName());
                                    qChIE25g2.aXYSYCVY(null, "build_failed", System.currentTimeMillis() - r10, 0);
                                }
                            } else {
                                if (i12 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                long j16 = rfq3aa9.J$2;
                                r10 = rfq3aa9.J$1;
                                j10 = rfq3aa9.J$0;
                                arrayList = (List) rfq3aa9.L$2;
                                suggestionExperiment2 = (SuggestionExperiment) rfq3aa9.L$1;
                                qChIE25g2 = (QChIE25g) rfq3aa9.L$0;
                                try {
                                    ResultKt.throwOnFailure(objEszJ2B0a);
                                    r13 = r10;
                                    qChIE25g4 = qChIE25g2;
                                    j12 = j16;
                                } catch (Exception e13) {
                                    e = e13;
                                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: FAILED gen=" + j10 + " " + e.getClass().getSimpleName());
                                    com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst3 = qChIE25g2.oZ7qYn;
                                    ?? CurrentTimeMillis3 = System.currentTimeMillis() - r10;
                                    aAnYcst3.eszJ2B0a("build_failed gen=" + j10 + " via=fav_background buildMs=" + ((long) CurrentTimeMillis3) + " error=" + e.getClass().getSimpleName());
                                    qChIE25g2.aXYSYCVY(null, "build_failed", System.currentTimeMillis() - r10, 0);
                                }
                            }
                            list = arrayList;
                            j13 = j10;
                            try {
                                str2 = (String) objEszJ2B0a;
                                com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: done gen=" + j13 + " in " + j12 + "ms items=" + list.size() + " result=" + str2);
                                if (Intrinsics.areEqual(str2, "saved")) {
                                    qChIE25g4.oZ7qYn.eszJ2B0a("saved gen=" + j13 + " items=" + list.size() + " buildMs=" + j12 + " via=fav_background");
                                }
                                if (suggestionExperiment2 != null) {
                                    experimentID = suggestionExperiment2.getExperimentID();
                                } else {
                                    experimentID = null;
                                }
                                qChIE25g4.aXYSYCVY(experimentID, str2, j12, list.size());
                            } catch (CancellationException e14) {
                                e = e14;
                                j10 = j13;
                                com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: cancelled gen=" + j10);
                                throw e;
                            } catch (Exception e15) {
                                e = e15;
                                qChIE25g2 = qChIE25g4;
                                j10 = j13;
                                r14 = r13;
                                r10 = r14;
                                com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: FAILED gen=" + j10 + " " + e.getClass().getSimpleName());
                                com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst4 = qChIE25g2.oZ7qYn;
                                ?? CurrentTimeMillis4 = System.currentTimeMillis() - r10;
                                aAnYcst4.eszJ2B0a("build_failed gen=" + j10 + " via=fav_background buildMs=" + ((long) CurrentTimeMillis4) + " error=" + e.getClass().getSimpleName());
                                qChIE25g2.aXYSYCVY(null, "build_failed", System.currentTimeMillis() - r10, 0);
                            }
                            return Unit.INSTANCE;
                        }
                        long j17 = rfq3aa9.J$1;
                        j10 = rfq3aa9.J$0;
                        String str4 = (String) rfq3aa9.L$1;
                        QChIE25g qChIE25g6 = (QChIE25g) rfq3aa9.L$0;
                        ResultKt.throwOnFailure(objEszJ2B0a);
                        j11 = j17;
                        qChIE25g3 = qChIE25g6;
                        str = str4;
                    } catch (Exception e16) {
                        e = e16;
                        qChIE25g2 = qChIE25g;
                    }
                    objEszJ2B0a = Db8eU7XV.MY3jR.eszJ2B0a(db8eU7XV, str, "refresh_suggestion_favourite_background", value, suggestionExperiment3, null, rfq3aa9, 16, null);
                    rfq3aa9 = rfq3aa9;
                    if (objEszJ2B0a != coroutine_suspended) {
                        suggestionExperiment = suggestionExperiment3;
                        j10 = j14;
                        j11 = j11;
                        Iterable iterable2 = (Iterable) objEszJ2B0a;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                        i10 = 0;
                        while (r0.hasNext()) {
                            int i14 = i10 + 1;
                            if (i10 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            arrayList.add(com.paytm.android.pd.tomobilenew.repo.JQAVH.eLbhX59K((p524r4.HicDZW) obj, i14));
                            i10 = i14;
                        }
                        jCurrentTimeMillis = System.currentTimeMillis() - j11;
                        com.paytm.android.pd.tomobilenew.repo.N1vNRFSd n1vNRFSd2 = qChIE25g3.dUI84;
                        boolean zRjljd6i2 = qChIE25g3.eLbhX59K.rjljd6i();
                        rfq3aa9.L$0 = qChIE25g3;
                        rfq3aa9.L$1 = suggestionExperiment;
                        rfq3aa9.L$2 = arrayList;
                        rfq3aa9.J$0 = j10;
                        rfq3aa9.J$1 = j11;
                        rfq3aa9.J$2 = jCurrentTimeMillis;
                        rfq3aa9.label = 3;
                        objEszJ2B0a = n1vNRFSd2.eszJ2B0a(str, suggestionExperiment, zRjljd6i2, j10, arrayList, rfq3aa9);
                        if (objEszJ2B0a != coroutine_suspended) {
                            suggestionExperiment2 = suggestionExperiment;
                            j12 = jCurrentTimeMillis;
                            qChIE25g4 = qChIE25g3;
                            r13 = j11;
                            list = arrayList;
                            j13 = j10;
                            str2 = (String) objEszJ2B0a;
                            com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: done gen=" + j13 + " in " + j12 + "ms items=" + list.size() + " result=" + str2);
                            if (Intrinsics.areEqual(str2, "saved")) {
                                qChIE25g4.oZ7qYn.eszJ2B0a("saved gen=" + j13 + " items=" + list.size() + " buildMs=" + j12 + " via=fav_background");
                            }
                            if (suggestionExperiment2 != null) {
                                experimentID = suggestionExperiment2.getExperimentID();
                            } else {
                                experimentID = null;
                            }
                            qChIE25g4.aXYSYCVY(experimentID, str2, j12, list.size());
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                } catch (CancellationException e17) {
                    e = e17;
                    j10 = j14;
                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: cancelled gen=" + j10);
                    throw e;
                } catch (Exception e18) {
                    e = e18;
                    r10 = j11;
                    qChIE25g2 = qChIE25g3;
                    j10 = j14;
                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: FAILED gen=" + j10 + " " + e.getClass().getSimpleName());
                    com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst5 = qChIE25g2.oZ7qYn;
                    ?? CurrentTimeMillis5 = System.currentTimeMillis() - r10;
                    aAnYcst5.eszJ2B0a("build_failed gen=" + j10 + " via=fav_background buildMs=" + ((long) CurrentTimeMillis5) + " error=" + e.getClass().getSimpleName());
                    qChIE25g2.aXYSYCVY(null, "build_failed", System.currentTimeMillis() - r10, 0);
                }
                suggestionExperiment3 = (SuggestionExperiment) objEszJ2B0a;
                db8eU7XV = qChIE25g3.osx7Pl0E;
                value = G3.RFQ3AA8.KEY_TO_MOBILE_SUGGESTION_WITHOUT_TABS.getValue();
                rfq3aa9.L$0 = qChIE25g3;
                rfq3aa9.L$1 = str;
                rfq3aa9.L$2 = suggestionExperiment3;
                rfq3aa9.J$0 = j10;
                rfq3aa9.J$1 = j11;
                rfq3aa9.label = 2;
                j14 = j10;
            } catch (CancellationException e19) {
                e = e19;
            } catch (Exception e20) {
                e = e20;
                r10 = j11;
                qChIE25g2 = qChIE25g3;
                com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: FAILED gen=" + j10 + " " + e.getClass().getSimpleName());
                com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst6 = qChIE25g2.oZ7qYn;
                ?? CurrentTimeMillis6 = System.currentTimeMillis() - r10;
                aAnYcst6.eszJ2B0a("build_failed gen=" + j10 + " via=fav_background buildMs=" + ((long) CurrentTimeMillis6) + " error=" + e.getClass().getSimpleName());
                qChIE25g2.aXYSYCVY(null, "build_failed", System.currentTimeMillis() - r10, 0);
                return Unit.INSTANCE;
            }
        } catch (CancellationException e21) {
            e = e21;
        }
    }

    @Override // com.paytm.android.pd.tomobilenew.usecase.UjGBKKw
    public synchronized void invoke() {
        try {
            if (this.eszJ2B0a.aXYSYCVY("tmSuggestionCache")) {
                IDClkQ0 iDClkQ0 = this.qLLw0g;
                if (iDClkQ0 != null && iDClkQ0.isActive()) {
                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("bg-refresh: cancelling the running rebuild, a newer favourite change arrived");
                }
                IDClkQ0 iDClkQ1 = this.qLLw0g;
                if (iDClkQ1 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
                }
                this.qLLw0g = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.zPJpxWz, null, null, new AAnYcst(null), 3, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
