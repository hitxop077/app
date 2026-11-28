package net.one97.paytm.passbook.uthlisting.data.repo;

import Hg.PaymentHistoryResponse;
import android.content.Context;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.network.model.NetworkCustomError;
import dagger.hilt.android.EntryPointAccessors;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.utility.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HicDZW implements GU39Hcg {
    public net.one97.paytm.passbook.uthlisting.data.source.MY3jR aXYSYCVY;
    public net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8 eLbhX59K;
    public Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HicDZW.this.oZ7qYn(null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HicDZW.this.qLLw0g(null, null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function1 {
        final /* synthetic */ String $apiUrl;
        final /* synthetic */ String $fromUpdatedDate;
        final /* synthetic */ String $openSource;
        final /* synthetic */ boolean $statusDiffRequired;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, boolean z10, String str3, Continuation<? super MY3jR> continuation) {
            super(1, continuation);
            this.$openSource = str;
            this.$fromUpdatedDate = str2;
            this.$statusDiffRequired = z10;
            this.$apiUrl = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HicDZW.this.new MY3jR(this.$openSource, this.$fromUpdatedDate, this.$statusDiffRequired, this.$apiUrl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
            HicDZW hicDZW = HicDZW.this;
            String str = this.$openSource;
            String str2 = this.$fromUpdatedDate;
            boolean z10 = this.$statusDiffRequired;
            String str3 = this.$apiUrl;
            this.label = 1;
            Object objUTIfLNK0 = hicDZW.uTIfLNK0(str, str2, z10, str3, this);
            return objUTIfLNK0 == coroutine_suspended ? coroutine_suspended : objUTIfLNK0;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Lx1jI> continuation) {
            return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HicDZW.this.uTIfLNK0(null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HicDZW.this.rjljd6i(null, null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HicDZW.this.uYRSwDm(null, false, null, this);
        }
    }

    public HicDZW() {
        net.one97.paytm.passbook.uthlisting.data.repo.RFQ3AA8 rfq3aa8 = (net.one97.paytm.passbook.uthlisting.data.repo.RFQ3AA8) EntryPointAccessors.fromApplication(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), net.one97.paytm.passbook.uthlisting.data.repo.RFQ3AA8.class);
        this.eszJ2B0a = rfq3aa8.getAppContext();
        this.aXYSYCVY = rfq3aa8.getLocalDataSource();
        this.eLbhX59K = rfq3aa8.getRemoteDataSource();
    }

    public final JsonObject dUI84(String str) {
        p477pi.HicDZW hicDZW = p477pi.HicDZW.eszJ2B0a;
        JsonObject jsonObjectOyaOvpOs = hicDZW.oyaOvpOs();
        if (jsonObjectOyaOvpOs == null) {
            return null;
        }
        if (!Intrinsics.areEqual(str, "-1")) {
            jsonObjectOyaOvpOs.addProperty("fromUpdatedDate", str);
        }
        jsonObjectOyaOvpOs.addProperty("invalidateVersion", Integer.valueOf(hicDZW.rJCQt16()));
        jsonObjectOyaOvpOs.addProperty("isCacheSyncComplete", String.valueOf(hicDZW.eImdmIyv()));
        return jsonObjectOyaOvpOs;
    }

    @Override // net.one97.paytm.passbook.uthlisting.data.repo.GU39Hcg
    public Object eszJ2B0a(String str, String str2, boolean z10, String str3, Continuation continuation) {
        return str.length() == 0 ? new Lx1jI.MY3jR(new net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.MY3jR(net.one97.paytm.passbook.uthlisting.data.repo.N1vNRFSd.EMPTY_OPEN_SOURCE)) : W7Cnq5.eszJ2B0a.aXYSYCVY(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new MY3jR(str, str2, z10, str3, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object oZ7qYn(String str, String str2, boolean z10, String str3, Continuation continuation) {
        AAnYcst aAnYcst;
        JsonObject jsonObjectDUI84;
        String str4;
        HicDZW hicDZW;
        boolean z11;
        NetworkCustomError networkCustomErrorAXYSYCVY;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        AAnYcst aAnYcst2 = aAnYcst;
        Object objEszJ2B0a = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            String strQ1ORKN = NUIvmoc.q1ORKN(this.eszJ2B0a);
            if (strQ1ORKN == null) {
                return new net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst(zPJpxWz(net.one97.paytm.passbook.uthlisting.data.repo.N1vNRFSd.EMPTY_SSO_TOKEN), false, null, 6, null);
            }
            jsonObjectDUI84 = dUI84(str2);
            if (jsonObjectDUI84 == null) {
                return new net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst(zPJpxWz(net.one97.paytm.passbook.uthlisting.data.repo.N1vNRFSd.EMPTY_DELTA_PARAMS), false, null, 6, null);
            }
            String strQ1ORKN2 = (str3 == null || str3.length() == 0) ? net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a.q1ORKN("updatesApi") : str3;
            net.one97.paytm.passbook.uthlisting.data.source.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
            String strUTIfLNK0 = NUIvmoc.uTIfLNK0(this.eszJ2B0a);
            if (strUTIfLNK0 == null) {
                strUTIfLNK0 = "";
            }
            aAnYcst2.L$0 = this;
            aAnYcst2.L$1 = str;
            aAnYcst2.L$2 = jsonObjectDUI84;
            aAnYcst2.Z$0 = z10;
            aAnYcst2.label = 1;
            objEszJ2B0a = rfq3aa8.eszJ2B0a(strQ1ORKN2, jsonObjectDUI84, strQ1ORKN, strUTIfLNK0, str, aAnYcst2);
            aAnYcst2 = aAnYcst2;
            if (objEszJ2B0a != coroutine_suspended) {
                str4 = str;
                hicDZW = this;
                z11 = z10;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEszJ2B0a);
            return objEszJ2B0a;
        }
        boolean z12 = aAnYcst2.Z$0;
        JsonObject jsonObject = (JsonObject) aAnYcst2.L$2;
        String str5 = (String) aAnYcst2.L$1;
        HicDZW hicDZW2 = (HicDZW) aAnYcst2.L$0;
        ResultKt.throwOnFailure(objEszJ2B0a);
        z11 = z12;
        hicDZW = hicDZW2;
        str4 = str5;
        jsonObjectDUI84 = jsonObject;
        p597th.AAnYcst aAnYcst3 = (p597th.AAnYcst) objEszJ2B0a;
        PaymentHistoryResponse paymentHistoryResponse = (PaymentHistoryResponse) aAnYcst3.eszJ2B0a();
        if (paymentHistoryResponse == null || aAnYcst3.eLbhX59K() != p597th.XbU7b.SUCCESS) {
            paymentHistoryResponse = null;
        }
        if (paymentHistoryResponse == null) {
            p597th.MY3jR mY3jRAXYSYCVY = aAnYcst3.aXYSYCVY();
            Integer numBoxInt = mY3jRAXYSYCVY != null ? Boxing.boxInt(mY3jRAXYSYCVY.eLbhX59K()) : null;
            p597th.MY3jR mY3jRAXYSYCVY2 = aAnYcst3.aXYSYCVY();
            return new net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst(new Lx1jI.MY3jR(new net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.AAnYcst(numBoxInt, null, (mY3jRAXYSYCVY2 == null || (networkCustomErrorAXYSYCVY = mY3jRAXYSYCVY2.aXYSYCVY()) == null) ? null : networkCustomErrorAXYSYCVY.getAlertMessage())), false, null, 6, null);
        }
        aAnYcst2.L$0 = null;
        aAnYcst2.L$1 = null;
        aAnYcst2.L$2 = null;
        aAnYcst2.label = 2;
        Object objRjljd6i = hicDZW.rjljd6i(paymentHistoryResponse, jsonObjectDUI84, z11, str4, aAnYcst2);
        return objRjljd6i == coroutine_suspended ? coroutine_suspended : objRjljd6i;
    }

    public final Object q1ORKN(PaymentHistoryResponse paymentHistoryResponse, Continuation continuation) {
        ArrayList<String> removedIds = paymentHistoryResponse.getRemovedIds();
        if (removedIds == null) {
            return Unit.INSTANCE;
        }
        if (removedIds.isEmpty()) {
            return Unit.INSTANCE;
        }
        Object objQ1ORKN = this.aXYSYCVY.q1ORKN(removedIds, continuation);
        return objQ1ORKN == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ1ORKN : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:24:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00ba -> B:19:0x00c4). Please report as a decompilation issue!!! */
    public final Object qLLw0g(p263ii.LNd998w lNd998w, String str, String str2, boolean z10, String str3, Continuation continuation) {
        LNd998w lNd998w2;
        HicDZW hicDZW;
        String str4;
        ArrayList arrayList;
        LNd998w lNd998w3;
        HicDZW hicDZW2;
        ArrayList arrayList2;
        Lx1jI.AAnYcst aAnYcst;
        ArrayList arrayList3;
        p263ii.LNd998w lNd998w4;
        String str5;
        String str6;
        boolean z11;
        String str7;
        Object objOZ7qYn;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        p263ii.LNd998w lNd998w5;
        HicDZW hicDZW3;
        Lx1jI.AAnYcst aAnYcst2;
        Lx1jI.AAnYcst aAnYcstAXYSYCVY;
        if (continuation instanceof LNd998w) {
            lNd998w2 = (LNd998w) continuation;
            int i10 = lNd998w2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w2.label = i10 - Integer.MIN_VALUE;
                hicDZW = this;
            } else {
                hicDZW = this;
                lNd998w2 = hicDZW.new LNd998w(continuation);
            }
        } else {
            hicDZW = this;
            lNd998w2 = hicDZW.new LNd998w(continuation);
        }
        Object obj = lNd998w2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            str4 = str3;
            arrayList = new ArrayList();
            lNd998w3 = lNd998w2;
            hicDZW2 = hicDZW;
            arrayList2 = new ArrayList();
            aAnYcst = null;
            arrayList3 = new ArrayList();
            lNd998w4 = lNd998w;
            str5 = str;
            str6 = str2;
            z11 = z10;
            lNd998w4.osx7Pl0E(lNd998w4.aXYSYCVY() + 1);
            lNd998w3.L$0 = hicDZW2;
            lNd998w3.L$1 = lNd998w4;
            lNd998w3.L$2 = str5;
            lNd998w3.L$3 = str4;
            lNd998w3.L$4 = arrayList;
            lNd998w3.L$5 = arrayList2;
            lNd998w3.L$6 = arrayList3;
            lNd998w3.L$7 = aAnYcst;
            lNd998w3.Z$0 = z11;
            lNd998w3.label = 1;
            str7 = str5;
            objOZ7qYn = hicDZW2.oZ7qYn(str7, str6, z11, str4, lNd998w3);
            if (objOZ7qYn == coroutine_suspended) {
                return coroutine_suspended;
            }
            arrayList4 = arrayList3;
            arrayList5 = arrayList2;
            arrayList6 = arrayList;
            lNd998w5 = lNd998w4;
            obj = objOZ7qYn;
            str5 = str7;
            hicDZW3 = hicDZW2;
            aAnYcst2 = aAnYcst;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z12 = lNd998w2.Z$0;
            Lx1jI.AAnYcst aAnYcst3 = (Lx1jI.AAnYcst) lNd998w2.L$7;
            ArrayList arrayList7 = (ArrayList) lNd998w2.L$6;
            ArrayList arrayList8 = (ArrayList) lNd998w2.L$5;
            ArrayList arrayList9 = (ArrayList) lNd998w2.L$4;
            String str8 = (String) lNd998w2.L$3;
            String str9 = (String) lNd998w2.L$2;
            lNd998w5 = (p263ii.LNd998w) lNd998w2.L$1;
            HicDZW hicDZW4 = (HicDZW) lNd998w2.L$0;
            ResultKt.throwOnFailure(obj);
            z11 = z12;
            hicDZW3 = hicDZW4;
            aAnYcst2 = aAnYcst3;
            arrayList4 = arrayList7;
            arrayList5 = arrayList8;
            arrayList6 = arrayList9;
            str4 = str8;
            lNd998w3 = lNd998w2;
            str5 = str9;
        }
        net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst aAnYcst4 = (net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst) obj;
        Lx1jI lx1jIELbhX59K = aAnYcst4.eLbhX59K();
        if (!(lx1jIELbhX59K instanceof Lx1jI.AAnYcst)) {
            aAnYcstAXYSYCVY = aAnYcst2 != null ? Lx1jI.AAnYcst.aXYSYCVY(aAnYcst2, arrayList6, false, arrayList5, arrayList4, 2, null) : null;
            if (aAnYcstAXYSYCVY != null) {
                return lx1jIELbhX59K;
            }
            lNd998w5.dUI84("failed");
            return aAnYcstAXYSYCVY;
        }
        arrayList2 = arrayList5;
        arrayList3 = arrayList4;
        Lx1jI.AAnYcst aAnYcst5 = (Lx1jI.AAnYcst) lx1jIELbhX59K;
        if (aAnYcst5.osx7Pl0E()) {
            return lx1jIELbhX59K;
        }
        CollectionsKt.addAll(arrayList6, aAnYcst5.ivfTYNl());
        CollectionsKt.addAll(arrayList2, aAnYcst5.eLbhX59K());
        CollectionsKt.addAll(arrayList3, aAnYcst5.zDWsfFRp());
        String strAXYSYCVY = aAnYcst4.aXYSYCVY();
        if (aAnYcst4.eszJ2B0a() || strAXYSYCVY == null || strAXYSYCVY.length() == 0) {
            return Lx1jI.AAnYcst.aXYSYCVY(aAnYcst5, arrayList6, false, arrayList2, arrayList3, 2, null);
        }
        hicDZW2 = hicDZW3;
        str6 = strAXYSYCVY;
        aAnYcst = aAnYcst5;
        lNd998w4 = lNd998w5;
        arrayList = arrayList6;
        lNd998w4.osx7Pl0E(lNd998w4.aXYSYCVY() + 1);
        lNd998w3.L$0 = hicDZW2;
        lNd998w3.L$1 = lNd998w4;
        lNd998w3.L$2 = str5;
        lNd998w3.L$3 = str4;
        lNd998w3.L$4 = arrayList;
        lNd998w3.L$5 = arrayList2;
        lNd998w3.L$6 = arrayList3;
        lNd998w3.L$7 = aAnYcst;
        lNd998w3.Z$0 = z11;
        lNd998w3.label = 1;
        str7 = str5;
        objOZ7qYn = hicDZW2.oZ7qYn(str7, str6, z11, str4, lNd998w3);
        if (objOZ7qYn == coroutine_suspended) {
            return coroutine_suspended;
        }
        arrayList4 = arrayList3;
        arrayList5 = arrayList2;
        arrayList6 = arrayList;
        lNd998w5 = lNd998w4;
        obj = objOZ7qYn;
        str5 = str7;
        hicDZW3 = hicDZW2;
        aAnYcst2 = aAnYcst;
        net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst aAnYcst6 = (net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst) obj;
        Lx1jI lx1jIELbhX59K2 = aAnYcst6.eLbhX59K();
        if (!(lx1jIELbhX59K2 instanceof Lx1jI.AAnYcst)) {
            if (aAnYcst2 != null) {
            }
            if (aAnYcstAXYSYCVY != null) {
                return lx1jIELbhX59K2;
            }
            lNd998w5.dUI84("failed");
            return aAnYcstAXYSYCVY;
        }
        arrayList2 = arrayList5;
        arrayList3 = arrayList4;
        Lx1jI.AAnYcst aAnYcst7 = (Lx1jI.AAnYcst) lx1jIELbhX59K2;
        if (aAnYcst7.osx7Pl0E()) {
            return lx1jIELbhX59K2;
        }
        CollectionsKt.addAll(arrayList6, aAnYcst7.ivfTYNl());
        CollectionsKt.addAll(arrayList2, aAnYcst7.eLbhX59K());
        CollectionsKt.addAll(arrayList3, aAnYcst7.zDWsfFRp());
        String strAXYSYCVY2 = aAnYcst6.aXYSYCVY();
        if (aAnYcst6.eszJ2B0a()) {
        }
        return Lx1jI.AAnYcst.aXYSYCVY(aAnYcst7, arrayList6, false, arrayList2, arrayList3, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x010c  */
    /* JADX WARN: Code duplicated, block: B:44:0x011b  */
    /* JADX WARN: Code duplicated, block: B:45:0x011e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0121  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object rjljd6i(PaymentHistoryResponse paymentHistoryResponse, JsonObject jsonObject, boolean z10, String str, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        PaymentHistoryResponse paymentHistoryResponse2;
        boolean z11;
        String str2;
        HicDZW hicDZW;
        p263ii.N1vNRFSd n1vNRFSd;
        JsonObject jsonObject2;
        Context context;
        String responseCode;
        PaymentHistoryResponse paymentHistoryResponse3;
        JsonElement paginationParams;
        JsonObject jsonObject3;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objUYRSwDm = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 != 0) {
            if (i11 == 1) {
                boolean z12 = rfq3aa8.Z$0;
                context = (Context) rfq3aa8.L$5;
                n1vNRFSd = (p263ii.N1vNRFSd) rfq3aa8.L$4;
                String str3 = (String) rfq3aa8.L$3;
                jsonObject2 = (JsonObject) rfq3aa8.L$2;
                PaymentHistoryResponse paymentHistoryResponse4 = (PaymentHistoryResponse) rfq3aa8.L$1;
                HicDZW hicDZW2 = (HicDZW) rfq3aa8.L$0;
                ResultKt.throwOnFailure(objUYRSwDm);
                z11 = z12;
                hicDZW = hicDZW2;
                str2 = str3;
                paymentHistoryResponse2 = paymentHistoryResponse4;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                paymentHistoryResponse3 = (PaymentHistoryResponse) rfq3aa8.L$0;
                ResultKt.throwOnFailure(objUYRSwDm);
            }
            Lx1jI lx1jI = (Lx1jI) objUYRSwDm;
            boolean zAXYSYCVY = JQAVH.aXYSYCVY(paymentHistoryResponse3);
            paginationParams = paymentHistoryResponse3.getPaginationParams();
            if (paginationParams instanceof JsonObject) {
                jsonObject3 = (JsonObject) paginationParams;
            } else {
                jsonObject3 = null;
            }
            return new net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst(lx1jI, zAXYSYCVY, jsonObject3 != null ? NUIvmoc.rJCQt16(jsonObject3, "fromUpdatedDate") : null);
        }
        ResultKt.throwOnFailure(objUYRSwDm);
        String status = paymentHistoryResponse.getStatus();
        if (status != null && status.length() != 0 && StringsKt.equals(paymentHistoryResponse.getStatus(), "Failure", true) && (responseCode = paymentHistoryResponse.getResponseCode()) != null && responseCode.length() != 0) {
            return new net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst(new Lx1jI.MY3jR(new net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.AAnYcst(Boxing.boxInt(200), paymentHistoryResponse.getResponseCode(), paymentHistoryResponse.getMessage())), false, null, 6, null);
        }
        if (Intrinsics.areEqual(paymentHistoryResponse.getInvalidateStoredData(), Boxing.boxBoolean(true))) {
            n1vNRFSd = p263ii.N1vNRFSd.eszJ2B0a;
            Context context2 = this.eszJ2B0a;
            net.one97.paytm.passbook.uthlisting.data.source.MY3jR mY3jR = this.aXYSYCVY;
            rfq3aa8.L$0 = this;
            paymentHistoryResponse2 = paymentHistoryResponse;
            rfq3aa8.L$1 = paymentHistoryResponse2;
            jsonObject2 = jsonObject;
            rfq3aa8.L$2 = jsonObject2;
            str2 = str;
            rfq3aa8.L$3 = str2;
            rfq3aa8.L$4 = n1vNRFSd;
            rfq3aa8.L$5 = context2;
            z11 = z10;
            rfq3aa8.Z$0 = z11;
            rfq3aa8.label = 1;
            Object objELbhX59K = mY3jR.eLbhX59K(rfq3aa8);
            if (objELbhX59K != coroutine_suspended) {
                context = context2;
                objUYRSwDm = objELbhX59K;
                hicDZW = this;
            }
        } else {
            paymentHistoryResponse2 = paymentHistoryResponse;
            z11 = z10;
            str2 = str;
            hicDZW = this;
            rfq3aa8.L$0 = paymentHistoryResponse2;
            rfq3aa8.L$1 = null;
            rfq3aa8.L$2 = null;
            rfq3aa8.L$3 = null;
            rfq3aa8.L$4 = null;
            rfq3aa8.L$5 = null;
            rfq3aa8.label = 2;
            objUYRSwDm = hicDZW.uYRSwDm(paymentHistoryResponse2, z11, str2, rfq3aa8);
            if (objUYRSwDm != coroutine_suspended) {
                paymentHistoryResponse3 = paymentHistoryResponse2;
                Lx1jI lx1jI2 = (Lx1jI) objUYRSwDm;
                boolean zAXYSYCVY2 = JQAVH.aXYSYCVY(paymentHistoryResponse3);
                paginationParams = paymentHistoryResponse3.getPaginationParams();
                if (paginationParams instanceof JsonObject) {
                    jsonObject3 = (JsonObject) paginationParams;
                } else {
                    jsonObject3 = null;
                }
                return new net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst(lx1jI2, zAXYSYCVY2, jsonObject3 != null ? NUIvmoc.rJCQt16(jsonObject3, "fromUpdatedDate") : null);
            }
        }
        return coroutine_suspended;
        n1vNRFSd.aXYSYCVY(context, (Long) objUYRSwDm, NUIvmoc.rJCQt16(jsonObject2, "fromUpdatedDate"), str2);
        rfq3aa8.L$0 = paymentHistoryResponse2;
        rfq3aa8.L$1 = null;
        rfq3aa8.L$2 = null;
        rfq3aa8.L$3 = null;
        rfq3aa8.L$4 = null;
        rfq3aa8.L$5 = null;
        rfq3aa8.label = 2;
        objUYRSwDm = hicDZW.uYRSwDm(paymentHistoryResponse2, z11, str2, rfq3aa8);
        if (objUYRSwDm != coroutine_suspended) {
            paymentHistoryResponse3 = paymentHistoryResponse2;
            Lx1jI lx1jI3 = (Lx1jI) objUYRSwDm;
            boolean zAXYSYCVY3 = JQAVH.aXYSYCVY(paymentHistoryResponse3);
            paginationParams = paymentHistoryResponse3.getPaginationParams();
            if (paginationParams instanceof JsonObject) {
                jsonObject3 = (JsonObject) paginationParams;
            } else {
                jsonObject3 = null;
            }
            return new net.one97.paytm.passbook.uthlisting.data.repo.AAnYcst(lx1jI3, zAXYSYCVY3, jsonObject3 != null ? NUIvmoc.rJCQt16(jsonObject3, "fromUpdatedDate") : null);
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object uTIfLNK0(String str, String str2, boolean z10, String str3, Continuation continuation) throws Throwable {
        N1vNRFSd n1vNRFSd;
        Throwable th2;
        HicDZW hicDZW;
        p263ii.LNd998w lNd998w;
        p263ii.LNd998w lNd998w2;
        CancellationException cancellationException;
        p263ii.LNd998w lNd998w3;
        HicDZW hicDZW2;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        N1vNRFSd n1vNRFSd2 = n1vNRFSd;
        Object objQLLw0g = n1vNRFSd2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objQLLw0g);
                p263ii.LNd998w lNd998wIvfTYNl = p263ii.N1vNRFSd.eszJ2B0a.ivfTYNl(this.eszJ2B0a, str);
                try {
                    n1vNRFSd2.L$0 = this;
                    n1vNRFSd2.L$1 = lNd998wIvfTYNl;
                    n1vNRFSd2.label = 1;
                    lNd998w2 = lNd998wIvfTYNl;
                    try {
                        objQLLw0g = qLLw0g(lNd998w2, str, str2, z10, str3, n1vNRFSd2);
                        if (objQLLw0g == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        hicDZW2 = this;
                        lNd998w3 = lNd998w2;
                    } catch (CancellationException e10) {
                        e = e10;
                        cancellationException = e;
                        lNd998w3 = lNd998w2;
                        lNd998w3.dUI84("cancelled");
                        throw cancellationException;
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        hicDZW = this;
                        lNd998w = lNd998w2;
                        p263ii.N1vNRFSd.eszJ2B0a.eszJ2B0a(hicDZW.eszJ2B0a, lNd998w);
                        throw th2;
                    }
                } catch (CancellationException e11) {
                    e = e11;
                    lNd998w2 = lNd998wIvfTYNl;
                } catch (Throwable th4) {
                    th = th4;
                    lNd998w2 = lNd998wIvfTYNl;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lNd998w3 = (p263ii.LNd998w) n1vNRFSd2.L$1;
                hicDZW2 = (HicDZW) n1vNRFSd2.L$0;
                try {
                    ResultKt.throwOnFailure(objQLLw0g);
                } catch (CancellationException e12) {
                    cancellationException = e12;
                    lNd998w3.dUI84("cancelled");
                    throw cancellationException;
                }
            }
            Lx1jI lx1jI = (Lx1jI) objQLLw0g;
            if (lx1jI instanceof Lx1jI.MY3jR) {
                lNd998w3.dUI84("failed");
            }
            p263ii.N1vNRFSd.eszJ2B0a.eszJ2B0a(hicDZW2.eszJ2B0a, lNd998w3);
            return lx1jI;
        } catch (Throwable th5) {
            th2 = th5;
            lNd998w = str;
            hicDZW = str2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x016d  */
    /* JADX WARN: Code duplicated, block: B:40:0x019b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x019b -> B:41:0x01a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object uYRSwDm(Hg.PaymentHistoryResponse r26, boolean r27, java.lang.String r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instruction units count: 1141
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.uthlisting.data.repo.HicDZW.uYRSwDm(Hg.JmXmcSi, boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Lx1jI.MY3jR zPJpxWz(net.one97.paytm.passbook.uthlisting.data.repo.N1vNRFSd n1vNRFSd) {
        return new Lx1jI.MY3jR(new net.one97.paytm.passbook.uthlisting.data.repo.LNd998w.MY3jR(n1vNRFSd));
    }
}
