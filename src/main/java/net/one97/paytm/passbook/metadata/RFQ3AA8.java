package net.one97.paytm.passbook.metadata;

import Ac.HicDZW;
import Jg.UTHMetaInfo;
import Jg.UthSearchFilterMetaDataModel;
import android.content.ContextWrapper;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH;
import net.one97.paytm.passbook.utility.NUIvmoc;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static UthSearchFilterMetaDataModel aXYSYCVY;
    public static UthSearchFilterMetaDataModel eLbhX59K;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final int ivfTYNl = 8;
    public static boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.mTWLV(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $customerID;
        final /* synthetic */ JQAVH $fetchUTHMetadataUseCase;
        final /* synthetic */ boolean $isFilter;
        final /* synthetic */ boolean $isSearch;
        final /* synthetic */ boolean $refreshData;
        final /* synthetic */ boolean $requiredProcessedData;
        final /* synthetic */ Function1<UthSearchFilterMetaDataModel, Unit> $responseNotNull;
        final /* synthetic */ Function0<Unit> $responseNull;
        final /* synthetic */ String $safeSSOToken;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(boolean z10, Function1<? super UthSearchFilterMetaDataModel, Unit> function1, JQAVH jqavh, boolean z11, boolean z12, String str, String str2, Function0<Unit> function0, boolean z13, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$requiredProcessedData = z10;
            this.$responseNotNull = function1;
            this.$fetchUTHMetadataUseCase = jqavh;
            this.$isSearch = z11;
            this.$isFilter = z12;
            this.$safeSSOToken = str;
            this.$customerID = str2;
            this.$responseNull = function0;
            this.$refreshData = z13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$requiredProcessedData, this.$responseNotNull, this.$fetchUTHMetadataUseCase, this.$isSearch, this.$isFilter, this.$safeSSOToken, this.$customerID, this.$responseNull, this.$refreshData, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MY3jR mY3jR;
            Function1<UthSearchFilterMetaDataModel, Unit> function1;
            Function0<Unit> function0;
            UthSearchFilterMetaDataModel bv3FS;
            UthSearchFilterMetaDataModel bv3FSClone;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$requiredProcessedData && RFQ3AA8.eLbhX59K != null) {
                    UthSearchFilterMetaDataModel bv3FS2 = RFQ3AA8.eLbhX59K;
                    if (bv3FS2 == null) {
                        return null;
                    }
                    this.$responseNotNull.invoke(bv3FS2);
                    return bv3FS2;
                }
                UthSearchFilterMetaDataModel bv3FS3 = RFQ3AA8.aXYSYCVY;
                if (bv3FS3 != null && (bv3FSClone = bv3FS3.clone()) != null) {
                    this.$responseNotNull.invoke(bv3FSClone);
                    return bv3FSClone;
                }
                JQAVH jqavh = this.$fetchUTHMetadataUseCase;
                boolean z10 = this.$isSearch;
                boolean z11 = this.$isFilter;
                String str = this.$safeSSOToken;
                String str2 = this.$customerID;
                Function1<UthSearchFilterMetaDataModel, Unit> function2 = this.$responseNotNull;
                Function0<Unit> function3 = this.$responseNull;
                boolean z12 = this.$refreshData;
                UthSearchFilterMetaDataModel bv3FSUYRSwDm = RFQ3AA8.eszJ2B0a.uYRSwDm();
                UthSearchFilterMetaDataModel bv3FSClone2 = bv3FSUYRSwDm != null ? bv3FSUYRSwDm.clone() : null;
                if (bv3FSClone2 != null) {
                    function2.invoke(bv3FSClone2);
                    if (!z12) {
                        return bv3FSClone2;
                    }
                }
                this.L$0 = function2;
                this.L$1 = function3;
                this.L$2 = bv3FSClone2;
                this.label = 1;
                mY3jR = this;
                Object objAXYSYCVY = jqavh.aXYSYCVY(z10, z11, str, str2, mY3jR);
                if (objAXYSYCVY != coroutine_suspended) {
                    function1 = function2;
                    obj = objAXYSYCVY;
                    function0 = function3;
                    bv3FS = bv3FSClone2;
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                UthSearchFilterMetaDataModel bv3FS4 = (UthSearchFilterMetaDataModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                return bv3FS4;
            }
            bv3FS = (UthSearchFilterMetaDataModel) this.L$2;
            function0 = (Function0) this.L$1;
            function1 = (Function1) this.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = this;
            UthSearchFilterMetaDataModel bv3FS5 = (UthSearchFilterMetaDataModel) obj;
            if ((bv3FS5 != null ? bv3FS5.getRoutingInfo() : null) != null) {
                if ((bv3FS5 != null ? bv3FS5.getMetaInfo() : null) != null) {
                    function1.invoke(bv3FS5);
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                    mY3jR.L$0 = bv3FS5;
                    mY3jR.L$1 = null;
                    mY3jR.L$2 = null;
                    mY3jR.label = 2;
                    return rfq3aa8.n84TFkA9(bv3FS5, this) == coroutine_suspended ? coroutine_suspended : bv3FS5;
                }
            }
            if (bv3FS != null) {
                return bv3FS;
            }
            function0.invoke();
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super UthSearchFilterMetaDataModel> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.metadata.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1747RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ UthSearchFilterMetaDataModel $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1747RFQ3AA8(UthSearchFilterMetaDataModel bv3FS, Continuation<? super C1747RFQ3AA8> continuation) {
            super(2, continuation);
            this.$response = bv3FS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1747RFQ3AA8(this.$response, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            RFQ3AA8.aXYSYCVY = this.$response.clone();
            RFQ3AA8.eszJ2B0a.bsO5Vo(this.$response);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1747RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit jAM6dcNA() {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object qLLw0g(RFQ3AA8 rfq3aa8, Function1 function1, Function0 function0, UjGBKKw ujGBKKw, JQAVH jqavh, boolean z10, boolean z11, String str, String str2, boolean z12, boolean z13, Continuation continuation, int i10, Object obj) {
        if ((i10 & 256) != 0) {
            z12 = false;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z13 = false;
        }
        return rfq3aa8.zPJpxWz(function1, function0, ujGBKKw, jqavh, z10, z11, str, str2, z12, z13, continuation);
    }

    public static final Unit rJCQt16(UthSearchFilterMetaDataModel it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public final void bsO5Vo(UthSearchFilterMetaDataModel bv3FS) {
        if (bv3FS != null) {
            try {
                String json = new Gson().toJson(bv3FS);
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(new ContextWrapper(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).getDir("uthDir", 0), "uthSearchFilterMetaData1.json")));
                bufferedWriter.write(json);
                bufferedWriter.close();
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object mTWLV(JQAVH jqavh, Continuation continuation) {
        AAnYcst aAnYcst;
        RFQ3AA8 rfq3aa8;
        UTHMetaInfo metaInfo;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
                rfq3aa8 = this;
            } else {
                rfq3aa8 = this;
                aAnYcst = rfq3aa8.new AAnYcst(continuation);
            }
        } else {
            rfq3aa8 = this;
            aAnYcst = rfq3aa8.new AAnYcst(continuation);
        }
        AAnYcst aAnYcst2 = aAnYcst;
        Object objQLLw0g = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objQLLw0g);
            UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
            String strUTIfLNK0 = NUIvmoc.uTIfLNK0(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext());
            String str = strUTIfLNK0 == null ? "" : strUTIfLNK0;
            String strQ1ORKN = NUIvmoc.q1ORKN(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext());
            String str2 = strQ1ORKN == null ? "" : strQ1ORKN;
            Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.metadata.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RFQ3AA8.rJCQt16((UthSearchFilterMetaDataModel) obj);
                }
            };
            Function0 function0 = new Function0() { // from class: net.one97.paytm.passbook.metadata.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RFQ3AA8.jAM6dcNA();
                }
            };
            aAnYcst2.label = 1;
            objQLLw0g = qLLw0g(rfq3aa8, function1, function0, ujGBKKwAXYSYCVY, jqavh, false, false, str2, str, false, false, aAnYcst2, 768, null);
            if (objQLLw0g == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQLLw0g);
        }
        UthSearchFilterMetaDataModel bv3FS = (UthSearchFilterMetaDataModel) objQLLw0g;
        if (bv3FS == null || (metaInfo = bv3FS.getMetaInfo()) == null) {
            return null;
        }
        return metaInfo.getFromDateForUserTagsSummaryInMillis();
    }

    public final Object n84TFkA9(UthSearchFilterMetaDataModel bv3FS, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), new C1747RFQ3AA8(bv3FS, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void oyaOvpOs(UthSearchFilterMetaDataModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
        eLbhX59K = response.clone();
        zDWsfFRp = true;
    }

    public final String q1ORKN(String key) {
        HashMap<String, String> apiUrlsInfo;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        UthSearchFilterMetaDataModel bv3FS = aXYSYCVY;
        if (bv3FS == null || (apiUrlsInfo = bv3FS.getApiUrlsInfo()) == null || (str = apiUrlsInfo.get(key)) == null || str.length() <= 0 || StringsKt.equals(str, SFMiYa.ORDER_SUMMARY_STATUS_NULL, true)) {
            return null;
        }
        return str;
    }

    public final synchronized boolean rjljd6i() {
        boolean zDelete;
        zDelete = false;
        try {
            aXYSYCVY = null;
            eLbhX59K = null;
            zDWsfFRp = false;
            File file = new File(new ContextWrapper(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).getDir("uthDir", 0), "uthSearchFilterMetaData.json");
            zDelete = file.exists() ? file.delete() : true;
        } catch (Exception e10) {
            HicDZW.aXYSYCVY(6, "CLEAR_METADATA_RESPONSE", e10.getMessage());
        }
        return zDelete;
    }

    public final boolean rtsRj() {
        return zDWsfFRp;
    }

    public final String uTIfLNK0(int i10) {
        HashMap<String, String> txnTypeToAccountLabelMap;
        UthSearchFilterMetaDataModel bv3FS = aXYSYCVY;
        if (bv3FS == null || (txnTypeToAccountLabelMap = bv3FS.getTxnTypeToAccountLabelMap()) == null) {
            return null;
        }
        return txnTypeToAccountLabelMap.get(String.valueOf(i10));
    }

    public final UthSearchFilterMetaDataModel uYRSwDm() {
        try {
            File file = new File(new ContextWrapper(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).getDir("uthDir", 0), "uthSearchFilterMetaData1.json");
            if (file.exists()) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    UthSearchFilterMetaDataModel bv3FS = (UthSearchFilterMetaDataModel) new Gson().fromJson(text, UthSearchFilterMetaDataModel.class);
                    if (bv3FS != null) {
                        return bv3FS;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedReader, th2);
                        throw th3;
                    }
                }
            }
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
        return null;
    }

    public final String yxejkub(String key) {
        HashMap<String, String> routingInfo;
        Intrinsics.checkNotNullParameter(key, "key");
        UthSearchFilterMetaDataModel bv3FS = aXYSYCVY;
        if (bv3FS == null || (routingInfo = bv3FS.getRoutingInfo()) == null) {
            return null;
        }
        return routingInfo.get(key);
    }

    public final Object zPJpxWz(Function1 function1, Function0 function0, UjGBKKw ujGBKKw, JQAVH jqavh, boolean z10, boolean z11, String str, String str2, boolean z12, boolean z13, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, new MY3jR(z12, function1, jqavh, z10, z11, str, str2, function0, z13, null), continuation);
    }
}
