package net.one97.paytm.passbook.uthlisting.data.repo;

import Jg.UthSearchFilterMetaDataModel;
import Mg.H8UuVVi;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.network.ApiRequestPriority;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.passbook.beans.uth.MonthlyTagSpend;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.passbook.uthlisting.data.model.CacheDeleteConfig;
import net.one97.paytm.passbook.uthlisting.spendbar.model.MonthlySpendBar;
import net.one97.paytm.passbook.uthlisting.spendbar.model.SpendCategoryEntry;
import net.one97.paytm.passbook.utility.Q5YIo;
import net.one97.paytm.passbook.utility.RNKsLmd;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR implements p325ki.MY3jR {
    public final net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8 aXYSYCVY;
    public final net.one97.paytm.passbook.uthlisting.data.source.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $customerId;
        final /* synthetic */ JSONObject $responseBody;
        final /* synthetic */ String $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(JSONObject jSONObject, String str, String str2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$responseBody = jSONObject;
            this.$token = str;
            this.$customerId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new AAnYcst(this.$responseBody, this.$token, this.$customerId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8 rfq3aa8 = MY3jR.this.aXYSYCVY;
            JSONObject jSONObject = this.$responseBody;
            String str = this.$token;
            String str2 = this.$customerId;
            this.label = 1;
            Object objAXYSYCVY = rfq3aa8.aXYSYCVY(jSONObject, str, str2, this);
            return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $params;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(JsonObject jsonObject, MY3jR mY3jR, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$params = jsonObject;
            this.this$0 = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = new GU39Hcg(this.$params, this.this$0, continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
        
            if (r7 == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0065, code lost:
        
            if (r7 == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L68
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.QLaNltKD r1 = (kotlinx.coroutines.QLaNltKD) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L50
            L22:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.QLaNltKD r7 = (kotlinx.coroutines.QLaNltKD) r7
                com.google.gson.JsonObject r1 = r6.$params
                if (r1 == 0) goto L56
                net.one97.paytm.passbook.uthlisting.data.repo.MY3jR r4 = r6.this$0
                net.one97.paytm.passbook.uthlisting.data.source.MY3jR r4 = net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.q1ORKN(r4)
                java.lang.String r5 = "upiIdentifier"
                java.lang.String r1 = net.one97.paytm.passbook.utility.NUIvmoc.rJCQt16(r1, r5)
                kotlin.Pair r1 = kotlin.TuplesKt.to(r5, r1)
                kotlin.Pair[] r1 = new kotlin.Pair[]{r1}
                java.util.HashMap r1 = kotlin.collections.MapsKt.hashMapOf(r1)
                r6.L$0 = r7
                r6.label = r3
                java.lang.Object r7 = r4.mTWLV(r1, r3, r6)
                if (r7 != r0) goto L50
                goto L67
            L50:
                java.util.List r7 = (java.util.List) r7
                if (r7 != 0) goto L55
                goto L56
            L55:
                return r7
            L56:
                net.one97.paytm.passbook.uthlisting.data.repo.MY3jR r7 = r6.this$0
                net.one97.paytm.passbook.uthlisting.data.source.MY3jR r7 = net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.q1ORKN(r7)
                r1 = 0
                r6.L$0 = r1
                r6.label = r2
                java.lang.Object r7 = r7.zDWsfFRp(r6)
                if (r7 != r0) goto L68
            L67:
                return r0
            L68:
                java.util.List r7 = (java.util.List) r7
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<ROakya>> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ Pair<Long, Long> $dateRange;
        final /* synthetic */ boolean $isRetryAble;
        final /* synthetic */ boolean $isSpendAnalyticsRevampV2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(Pair<Long, Long> pair, boolean z10, boolean z11, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$dateRange = pair;
            this.$isSpendAnalyticsRevampV2 = z10;
            this.$isRetryAble = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new HicDZW(this.$dateRange, this.$isSpendAnalyticsRevampV2, this.$isRetryAble, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x00b1, code lost:
        
            if (r15 == r0) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d6, code lost:
        
            if (r15 == r0) goto L45;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 248
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.HicDZW.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super H8UuVVi> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.passbook.uthlisting.data.source.MY3jR mY3jR = MY3jR.this.eszJ2B0a;
            this.label = 1;
            Object objEszJ2B0a = mY3jR.eszJ2B0a(this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ ApiRequestPriority $apiPriority;
        final /* synthetic */ String $customerId;
        final /* synthetic */ String $listingUrl;
        final /* synthetic */ String $passbookOpenSource;
        final /* synthetic */ JsonObject $responseBody;
        final /* synthetic */ String $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(JsonObject jsonObject, String str, String str2, String str3, String str4, ApiRequestPriority apiRequestPriority, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$responseBody = jsonObject;
            this.$token = str;
            this.$listingUrl = str2;
            this.$customerId = str3;
            this.$passbookOpenSource = str4;
            this.$apiPriority = apiRequestPriority;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new LNd998w(this.$responseBody, this.$token, this.$listingUrl, this.$customerId, this.$passbookOpenSource, this.$apiPriority, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8 rfq3aa8 = MY3jR.this.aXYSYCVY;
            JsonObject jsonObject = this.$responseBody;
            String str = this.$token;
            String str2 = this.$listingUrl;
            String str3 = this.$customerId;
            String str4 = this.$passbookOpenSource;
            ApiRequestPriority apiRequestPriority = this.$apiPriority;
            this.label = 1;
            Object objELbhX59K = rfq3aa8.eLbhX59K(jsonObject, str, str2, str3, str4, apiRequestPriority, this);
            return objELbhX59K == coroutine_suspended ? coroutine_suspended : objELbhX59K;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.oyaOvpOs(this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthlisting.data.repo.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1783MY3jR extends SuspendLambda implements Function2 {
        int I$0;
        long J$0;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.uthlisting.data.repo.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1784MY3jR extends SuspendLambda implements Function1 {
            final /* synthetic */ CacheDeleteConfig $config;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1784MY3jR(MY3jR mY3jR, CacheDeleteConfig cacheDeleteConfig, Continuation<? super C1784MY3jR> continuation) {
                super(1, continuation);
                this.this$0 = mY3jR;
                this.$config = cacheDeleteConfig;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C1784MY3jR(this.this$0, this.$config, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
            
                if (r5.oyaOvpOs(r4) == r0) goto L17;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r4.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L4d
                L12:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L1a:
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L3a
                L1e:
                    kotlin.ResultKt.throwOnFailure(r5)
                    net.one97.paytm.passbook.uthlisting.data.repo.MY3jR r5 = r4.this$0
                    net.one97.paytm.passbook.uthlisting.data.source.MY3jR r5 = net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.q1ORKN(r5)
                    net.one97.paytm.passbook.uthlisting.data.model.CacheDeleteConfig r1 = r4.$config
                    gi.AAnYcst r1 = r1.getCount()
                    int r1 = r1.getMin()
                    r4.label = r3
                    java.lang.Object r5 = r5.qLLw0g(r1, r4)
                    if (r5 != r0) goto L3a
                    goto L4c
                L3a:
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r5 = r5.intValue()
                    if (r5 <= 0) goto L4d
                    net.one97.paytm.passbook.uthlisting.data.repo.MY3jR r5 = r4.this$0
                    r4.label = r2
                    java.lang.Object r5 = net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.mTWLV(r5, r4)
                    if (r5 != r0) goto L4d
                L4c:
                    return r0
                L4d:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.C1783MY3jR.C1784MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C1784MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C1783MY3jR(Continuation<? super C1783MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new C1783MY3jR(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x00e4, code lost:
        
            if (r5.uYRSwDm(r6, r10) == r0) goto L49;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 279
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.data.repo.MY3jR.C1783MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1783MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ UthSearchFilterMetaDataModel $dataModel;
        final /* synthetic */ int $limit;
        final /* synthetic */ String $minDateForCC;
        final /* synthetic */ int $offset;
        final /* synthetic */ JsonObject $params;
        final /* synthetic */ boolean $transformUpiIdsEnabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(JsonObject jsonObject, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, String str, boolean z10, int i10, int i11, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$params = jsonObject;
            this.$dataModel = uthSearchFilterMetaDataModel;
            this.$minDateForCC = str;
            this.$transformUpiIdsEnabled = z10;
            this.$limit = i10;
            this.$offset = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new N1vNRFSd(this.$params, this.$dataModel, this.$minDateForCC, this.$transformUpiIdsEnabled, this.$limit, this.$offset, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            HashMap mapRJCQt16 = MY3jR.this.rJCQt16(this.$params, this.$dataModel);
            long jJAM6dcNA = MY3jR.this.jAM6dcNA(mapRJCQt16, this.$minDateForCC);
            net.one97.paytm.passbook.uthlisting.data.source.MY3jR mY3jR = MY3jR.this.eszJ2B0a;
            boolean z10 = this.$transformUpiIdsEnabled;
            int i11 = this.$limit;
            int i12 = this.$offset;
            this.label = 1;
            Object objUTIfLNK0 = mY3jR.uTIfLNK0(mapRJCQt16, z10, i11, i12, jJAM6dcNA, this);
            return objUTIfLNK0 == coroutine_suspended ? coroutine_suspended : objUTIfLNK0;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<ROakya>> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $customerId;
        final /* synthetic */ String $listingUrl;
        final /* synthetic */ JsonObject $paginationParams;
        final /* synthetic */ String $passbookOpenSource;
        final /* synthetic */ HashMap<String, String> $searchFilterParam;
        final /* synthetic */ String $token;
        final /* synthetic */ String $txnCategory;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(JsonObject jsonObject, String str, HashMap<String, String> map, String str2, String str3, String str4, String str5, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$paginationParams = jsonObject;
            this.$txnCategory = str;
            this.$searchFilterParam = map;
            this.$token = str2;
            this.$customerId = str3;
            this.$listingUrl = str4;
            this.$passbookOpenSource = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new RFQ3AA8(this.$paginationParams, this.$txnCategory, this.$searchFilterParam, this.$token, this.$customerId, this.$listingUrl, this.$passbookOpenSource, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8 rfq3aa8 = MY3jR.this.aXYSYCVY;
            JsonObject jsonObject = this.$paginationParams;
            String str = this.$txnCategory;
            HashMap<String, String> map = this.$searchFilterParam;
            String str2 = this.$token;
            String str3 = this.$customerId;
            String str4 = this.$listingUrl;
            String str5 = this.$passbookOpenSource;
            this.label = 1;
            Object objZDWsfFRp = rfq3aa8.zDWsfFRp(jsonObject, str, map, str2, str3, str4, str5, this);
            return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p597th.AAnYcst> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Pair<Long, Long> $dateRange;
        final /* synthetic */ boolean $excludeInvestmentTag;
        final /* synthetic */ boolean $isEnabled;
        final /* synthetic */ boolean $isLatestMonth;
        final /* synthetic */ String $othersLabel;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(boolean z10, boolean z11, Pair<Long, Long> pair, MY3jR mY3jR, String str, boolean z12, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$isEnabled = z10;
            this.$isLatestMonth = z11;
            this.$dateRange = pair;
            this.this$0 = mY3jR;
            this.$othersLabel = str;
            this.$excludeInvestmentTag = z12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$isEnabled, this.$isLatestMonth, this.$dateRange, this.this$0, this.$othersLabel, this.$excludeInvestmentTag, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0081  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            W7Cnq5 w7Cnq5;
            SpendCategoryEntry spendCategoryEntry;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$isEnabled || !this.$isLatestMonth) {
                    return null;
                }
                Pair<Long, Long> pair = this.$dateRange;
                long jLongValue = pair.component1().longValue();
                long jLongValue2 = pair.component2().longValue();
                net.one97.paytm.passbook.uthlisting.data.source.MY3jR mY3jR = this.this$0.eszJ2B0a;
                this.label = 1;
                w7Cnq5 = this;
                obj = mY3jR.dUI84(jLongValue, jLongValue2, w7Cnq5);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                w7Cnq5 = this;
            }
            boolean z10 = w7Cnq5.$excludeInvestmentTag;
            ArrayList arrayList = new ArrayList();
            for (MonthlyTagSpend monthlyTagSpend : (Iterable) obj) {
                String tag = monthlyTagSpend.getTag();
                if (tag == null) {
                    spendCategoryEntry = null;
                } else {
                    if (StringsKt.isBlank(tag)) {
                        tag = null;
                    }
                    if (tag == null || (z10 && net.one97.paytm.passbook.consolidatedtags.domain.usecase.N1vNRFSd.eszJ2B0a.zDWsfFRp(tag))) {
                        spendCategoryEntry = null;
                    } else {
                        Double totalAmount = monthlyTagSpend.getTotalAmount();
                        double dDoubleValue = totalAmount != null ? totalAmount.doubleValue() : 0.0d;
                        if (dDoubleValue <= 0.0d) {
                            spendCategoryEntry = null;
                        } else {
                            spendCategoryEntry = new SpendCategoryEntry(tag, dDoubleValue);
                        }
                    }
                }
                if (spendCategoryEntry != null) {
                    arrayList.add(spendCategoryEntry);
                }
            }
            return p356li.MY3jR.eszJ2B0a.eszJ2B0a(arrayList, true, true, w7Cnq5.$othersLabel);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super MonthlySpendBar> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ UthSearchFilterMetaDataModel $dataModel;
        final /* synthetic */ String $minDateForCC;
        final /* synthetic */ JsonObject $params;
        final /* synthetic */ boolean $transformUpiIdsEnabled;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(JsonObject jsonObject, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, String str, boolean z10, CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$params = jsonObject;
            this.$dataModel = uthSearchFilterMetaDataModel;
            this.$minDateForCC = str;
            this.$transformUpiIdsEnabled = z10;
            this.$verticalId = verticalId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new XbU7b(this.$params, this.$dataModel, this.$minDateForCC, this.$transformUpiIdsEnabled, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            HashMap mapRJCQt16 = MY3jR.this.rJCQt16(this.$params, this.$dataModel);
            long jJAM6dcNA = MY3jR.this.jAM6dcNA(mapRJCQt16, this.$minDateForCC);
            net.one97.paytm.passbook.uthlisting.data.source.MY3jR mY3jR = MY3jR.this.eszJ2B0a;
            boolean z10 = this.$transformUpiIdsEnabled;
            CJRCommonNetworkCall.VerticalId verticalId = this.$verticalId;
            this.label = 1;
            Object objJAM6dcNA = mY3jR.jAM6dcNA(mapRJCQt16, z10, jJAM6dcNA, verticalId, this);
            return objJAM6dcNA == coroutine_suspended ? coroutine_suspended : objJAM6dcNA;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(net.one97.paytm.passbook.uthlisting.data.source.MY3jR localDataSource, net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8 remoteDateSource) {
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(remoteDateSource, "remoteDateSource");
        this.eszJ2B0a = localDataSource;
        this.aXYSYCVY = remoteDateSource;
    }

    @Override // p325ki.MY3jR
    public Object aXYSYCVY(JSONObject jSONObject, String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new AAnYcst(jSONObject, str, str2, null), continuation);
    }

    @Override // p325ki.MY3jR
    public Object dUI84(JsonObject jsonObject, boolean z10, int i10, int i11, String str, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new N1vNRFSd(jsonObject, uthSearchFilterMetaDataModel, str, z10, i10, i11, null), continuation);
    }

    @Override // p325ki.MY3jR
    public Object eLbhX59K(JsonObject jsonObject, String str, String str2, String str3, String str4, ApiRequestPriority apiRequestPriority, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new LNd998w(jsonObject, str, str2, str3, str4, apiRequestPriority, null), continuation);
    }

    @Override // p325ki.MY3jR
    public Object eszJ2B0a(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new JQAVH(null), continuation);
    }

    @Override // p325ki.MY3jR
    public Object ivfTYNl(Pair pair, boolean z10, boolean z11, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new HicDZW(pair, z11, z10, null), continuation);
    }

    public final long jAM6dcNA(HashMap map, String str) {
        Long longOrNull;
        String str2 = (String) map.get("paymentSystem");
        if (str2 == null || !StringsKt.contains$default((CharSequence) str2, (CharSequence) "upi_credit_card", false, 2, (Object) null) || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    @Override // p325ki.MY3jR
    public Object oZ7qYn(JsonObject jsonObject, boolean z10, String str, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, CJRCommonNetworkCall.VerticalId verticalId, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new XbU7b(jsonObject, uthSearchFilterMetaDataModel, str, z10, verticalId, null), continuation);
    }

    @Override // p325ki.MY3jR
    public Object osx7Pl0E(JsonObject jsonObject, boolean z10, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new GU39Hcg(jsonObject, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oyaOvpOs(Continuation continuation) {
        Lx1jI lx1jI;
        if (continuation instanceof Lx1jI) {
            lx1jI = (Lx1jI) continuation;
            int i10 = lx1jI.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lx1jI.label = i10 - Integer.MIN_VALUE;
            } else {
                lx1jI = new Lx1jI(continuation);
            }
        } else {
            lx1jI = new Lx1jI(continuation);
        }
        Object objOZ7qYn = lx1jI.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lx1jI.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOZ7qYn);
            net.one97.paytm.passbook.uthlisting.data.source.MY3jR mY3jR = this.eszJ2B0a;
            lx1jI.label = 1;
            objOZ7qYn = mY3jR.oZ7qYn(lx1jI);
            if (objOZ7qYn == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objOZ7qYn);
        }
        ROakya rOakya = (ROakya) objOZ7qYn;
        if (rOakya != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("transactionDateEpoch", String.valueOf(rOakya.d3penA()));
            jsonObject.addProperty(TxnTagBottomSheetV3.STREAM_SOURCE, rOakya.fk0tr());
            jsonObject.addProperty("txnId", rOakya.jdF33N());
            jsonObject.addProperty(CJRConstants.PAGE_NO, Boxing.boxInt(2));
            jsonObject.toString();
            p477pi.HicDZW.eszJ2B0a.sgXstV(jsonObject, null);
        }
        return Unit.INSTANCE;
    }

    public final HashMap rJCQt16(JsonObject jsonObject, UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel) {
        JsonElement jsonElement;
        HashMap map = new HashMap();
        if (jsonObject != null && (jsonElement = jsonObject.get("filterIdentifier")) != null && !jsonElement.isJsonNull()) {
            map.put("filterIdentifier", jsonElement.toString());
        }
        return new HashMap(map);
    }

    @Override // p325ki.MY3jR
    public Object rjljd6i(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new C1783MY3jR(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void rtsRj(Q5YIo.AAnYcst aAnYcst, String str, String str2) {
        RNKsLmd.eszJ2B0a.rxiMtKDl(new Q5YIo.MY3jR("UTH_Cache_Removal", aAnYcst.name(), str, str2, null, null, null, 112, null));
    }

    @Override // p325ki.MY3jR
    public Object zDWsfFRp(JsonObject jsonObject, String str, HashMap map, String str2, String str3, String str4, String str5, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new RFQ3AA8(jsonObject, str, map, str2, str3, str4, str5, null), continuation);
    }

    @Override // p325ki.MY3jR
    public Object zPJpxWz(Pair pair, boolean z10, boolean z11, String str, boolean z12, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new W7Cnq5(z10, z11, pair, this, str, z12, null), continuation);
    }
}
