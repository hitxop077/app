package com.aa.cryptography.viewmodel;

import android.util.Pair;
import com.aa.crypto.dto.SerializedKeyPair;
import com.aa.cryptography.Data;
import com.aa.cryptography.FiRequestIP;
import com.aa.cryptography.FiRequestOutput;
import com.google.gson.Gson;
import com.paytm.network.HttpStatusCodes;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Ljava/util/ArrayList;", "Lcom/aa/cryptography/Data;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/ArrayList;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel$fetchCall$fetchCallResponse$1", f = "CryptographyViewModel.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
public final class CryptographyViewModel$fetchCall$fetchCallResponse$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super ArrayList<Data>>, Object> {
    final /* synthetic */ String $consentId;
    final /* synthetic */ Ref.IntRef $countFetchCall1;
    final /* synthetic */ long $delay;
    final /* synthetic */ FiRequestOutput $fiRequestOutput;
    final /* synthetic */ Gson $gson;
    final /* synthetic */ QChIE25g $handler;
    final /* synthetic */ HashMap<String, String> $header;
    final /* synthetic */ boolean $is200;
    final /* synthetic */ Ref.BooleanRef $is2001;
    final /* synthetic */ ArrayList<Data> $listData;
    final /* synthetic */ Pair<FiRequestIP, SerializedKeyPair> $pair;
    final /* synthetic */ String $transactionId;
    int label;
    final /* synthetic */ CryptographyViewModel this$0;

    /* JADX INFO: renamed from: com.aa.cryptography.viewmodel.CryptographyViewModel$fetchCall$fetchCallResponse$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Ljava/util/ArrayList;", "Lcom/aa/cryptography/Data;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/ArrayList;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel$fetchCall$fetchCallResponse$1$1", f = "CryptographyViewModel.kt", i = {}, l = {238, 249, HttpStatusCodes.STATUS_CODE_TEMPORARY_REDIRECT, 309}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super ArrayList<Data>>, Object> {
        final /* synthetic */ String $consentId;
        final /* synthetic */ Ref.IntRef $countFetchCall1;
        final /* synthetic */ long $delay;
        final /* synthetic */ FiRequestOutput $fiRequestOutput;
        final /* synthetic */ Gson $gson;
        final /* synthetic */ QChIE25g $handler;
        final /* synthetic */ HashMap<String, String> $header;
        final /* synthetic */ boolean $is200;
        final /* synthetic */ Ref.BooleanRef $is2001;
        final /* synthetic */ ArrayList<Data> $listData;
        final /* synthetic */ Pair<FiRequestIP, SerializedKeyPair> $pair;
        final /* synthetic */ String $transactionId;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ CryptographyViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.IntRef intRef, CryptographyViewModel cryptographyViewModel, FiRequestOutput fiRequestOutput, HashMap<String, String> map, Ref.BooleanRef booleanRef, long j10, QChIE25g qChIE25g, String str, boolean z10, Gson gson, Pair<FiRequestIP, SerializedKeyPair> pair, ArrayList<Data> arrayList, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$countFetchCall1 = intRef;
            this.this$0 = cryptographyViewModel;
            this.$fiRequestOutput = fiRequestOutput;
            this.$header = map;
            this.$is2001 = booleanRef;
            this.$delay = j10;
            this.$handler = qChIE25g;
            this.$consentId = str;
            this.$is200 = z10;
            this.$gson = gson;
            this.$pair = pair;
            this.$listData = arrayList;
            this.$transactionId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$countFetchCall1, this.this$0, this.$fiRequestOutput, this.$header, this.$is2001, this.$delay, this.$handler, this.$consentId, this.$is200, this.$gson, this.$pair, this.$listData, this.$transactionId, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:37:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:44:0x010a  */
        /* JADX WARN: Code duplicated, block: B:45:0x010f  */
        /* JADX WARN: Code duplicated, block: B:49:0x014b A[Catch: Exception -> 0x0161, TryCatch #2 {Exception -> 0x0161, blocks: (B:47:0x012c, B:49:0x014b, B:51:0x0151, B:53:0x0157, B:59:0x0166), top: B:86:0x012c }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0164  */
        /* JADX WARN: Code duplicated, block: B:71:0x01ba  */
        /* JADX WARN: Code duplicated, block: B:76:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:89:0x00dd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x00c7 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x01f6, code lost:
        
            if (r0.fetchCall(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r27) == r12) goto L78;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
                Method dump skipped, instruction units count: 508
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aa.cryptography.viewmodel.CryptographyViewModel$fetchCall$fetchCallResponse$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ArrayList<Data>> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CryptographyViewModel$fetchCall$fetchCallResponse$1(Ref.IntRef intRef, CryptographyViewModel cryptographyViewModel, FiRequestOutput fiRequestOutput, HashMap<String, String> map, Ref.BooleanRef booleanRef, long j10, QChIE25g qChIE25g, String str, boolean z10, Gson gson, Pair<FiRequestIP, SerializedKeyPair> pair, ArrayList<Data> arrayList, String str2, Continuation<? super CryptographyViewModel$fetchCall$fetchCallResponse$1> continuation) {
        super(2, continuation);
        this.$countFetchCall1 = intRef;
        this.this$0 = cryptographyViewModel;
        this.$fiRequestOutput = fiRequestOutput;
        this.$header = map;
        this.$is2001 = booleanRef;
        this.$delay = j10;
        this.$handler = qChIE25g;
        this.$consentId = str;
        this.$is200 = z10;
        this.$gson = gson;
        this.$pair = pair;
        this.$listData = arrayList;
        this.$transactionId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CryptographyViewModel$fetchCall$fetchCallResponse$1(this.$countFetchCall1, this.this$0, this.$fiRequestOutput, this.$header, this.$is2001, this.$delay, this.$handler, this.$consentId, this.$is200, this.$gson, this.$pair, this.$listData, this.$transactionId, continuation);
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
        UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$countFetchCall1, this.this$0, this.$fiRequestOutput, this.$header, this.$is2001, this.$delay, this.$handler, this.$consentId, this.$is200, this.$gson, this.$pair, this.$listData, this.$transactionId, null);
        this.label = 1;
        Object objDUI84 = HicDZW.dUI84(ujGBKKwAXYSYCVY, anonymousClass1, this);
        return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ArrayList<Data>> continuation) {
        return ((CryptographyViewModel$fetchCall$fetchCallResponse$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
