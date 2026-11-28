package net.one97.paytm.pluginupi.setmpin.usecases;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.paytm.network.utils.CJRNetworkConstants;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.network.JQAVH;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.npci.upi.security.services.CLRemoteResultReceiver;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class UpiPluginChangePinUseCase$getChangeMpinCredential$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $token;
    final /* synthetic */ ItX6BnZf $userUpiDetails;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ UpiPluginChangePinUseCase this$0;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Pair<Bundle, N1vNRFSd> $result;
        final /* synthetic */ String $txnId;
        final /* synthetic */ ItX6BnZf $userUpiDetails;
        int label;
        final /* synthetic */ UpiPluginChangePinUseCase this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Pair<Bundle, ? extends N1vNRFSd> pair, UpiPluginChangePinUseCase upiPluginChangePinUseCase, String str, ItX6BnZf itX6BnZf, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$result = pair;
            this.this$0 = upiPluginChangePinUseCase;
            this.$txnId = str;
            this.$userUpiDetails = itX6BnZf;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$result, this.this$0, this.$txnId, this.$userUpiDetails, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x004a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UpiPluginChangePinUseCase upiPluginChangePinUseCase;
            N1vNRFSd second;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Bundle first = this.$result.getFirst();
                if (first != null) {
                    UpiPluginChangePinUseCase upiPluginChangePinUseCase2 = this.this$0;
                    String str = this.$txnId;
                    ItX6BnZf itX6BnZf = this.$userUpiDetails;
                    Intrinsics.checkNotNull(str);
                    this.label = 1;
                    obj = upiPluginChangePinUseCase2.zPJpxWz(first, str, itX6BnZf, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Pair<Bundle, N1vNRFSd> pair = this.$result;
                upiPluginChangePinUseCase = this.this$0;
                second = pair.getSecond();
                if (second == null) {
                    second = upiPluginChangePinUseCase.osx7Pl0E;
                }
                return new JQAVH.MY3jR(second, null, 2, null);
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            JQAVH jqavh = (JQAVH) obj;
            if (jqavh != null) {
                return jqavh;
            }
            Pair<Bundle, N1vNRFSd> pair2 = this.$result;
            upiPluginChangePinUseCase = this.this$0;
            second = pair2.getSecond();
            if (second == null) {
                second = upiPluginChangePinUseCase.osx7Pl0E;
            }
            return new JQAVH.MY3jR(second, null, 2, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super JQAVH> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpiPluginChangePinUseCase$getChangeMpinCredential$2(UpiPluginChangePinUseCase upiPluginChangePinUseCase, ItX6BnZf itX6BnZf, String str, Continuation<? super UpiPluginChangePinUseCase$getChangeMpinCredential$2> continuation) {
        super(2, continuation);
        this.this$0 = upiPluginChangePinUseCase;
        this.$userUpiDetails = itX6BnZf;
        this.$token = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpiPluginChangePinUseCase$getChangeMpinCredential$2(this.this$0, this.$userUpiDetails, this.$token, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final String strFIz14cTt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            strFIz14cTt = ZTkvew3.fIz14cTt();
            final UpiPluginChangePinUseCase upiPluginChangePinUseCase = this.this$0;
            final ItX6BnZf itX6BnZf = this.$userUpiDetails;
            final String str = this.$token;
            this.L$0 = strFIz14cTt;
            this.L$1 = upiPluginChangePinUseCase;
            this.L$2 = itX6BnZf;
            this.L$3 = str;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            try {
                O0DWnU.eszJ2B0a("ChangePinTag", "getProfileCredential");
                O0DWnU.eszJ2B0a("UPI_OB", "-- New CL AOTP  CHECK-- ");
                W7Cnq5.rJCQt16(upiPluginChangePinUseCase.eszJ2B0a, new W7Cnq5.XbU7b() { // from class: net.one97.paytm.pluginupi.setmpin.usecases.UpiPluginChangePinUseCase$getChangeMpinCredential$2$result$1$1
                    @Override // rk.W7Cnq5.XbU7b
                    public void onServiceConnected() {
                        UpiBankPspDetail pspLinkedAccount;
                        UpiBankPspDetail pspLinkedAccount2;
                        net.one97.paytm.pluginupi.common.network.W7Cnq5 w7Cnq5 = net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a;
                        Context context = upiPluginChangePinUseCase.eszJ2B0a;
                        UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
                        String vpa = (selectedBankAccount == null || (pspLinkedAccount2 = selectedBankAccount.getPspLinkedAccount()) == null) ? null : pspLinkedAccount2.getVpa();
                        Intrinsics.checkNotNull(vpa);
                        UpiSinglePspBankAccount selectedBankAccount2 = itX6BnZf.getSelectedBankAccount();
                        String vpa2 = (selectedBankAccount2 == null || (pspLinkedAccount = selectedBankAccount2.getPspLinkedAccount()) == null) ? null : pspLinkedAccount.getVpa();
                        Intrinsics.checkNotNull(vpa2);
                        UpiSinglePspBankAccount selectedBankAccount3 = itX6BnZf.getSelectedBankAccount();
                        Intrinsics.checkNotNull(selectedBankAccount3);
                        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(strFIz14cTt);
                        UpiSinglePspBankAccount selectedBankAccount4 = itX6BnZf.getSelectedBankAccount();
                        String bank = selectedBankAccount4 != null ? selectedBankAccount4.getBank() : null;
                        Boolean isFromMerchantSDK = itX6BnZf.getIsFromMerchantSDK();
                        boolean zBooleanValue = isFromMerchantSDK != null ? isFromMerchantSDK.booleanValue() : false;
                        String str2 = str;
                        UpiSinglePspBankAccount selectedBankAccount5 = itX6BnZf.getSelectedBankAccount();
                        String name = selectedBankAccount5 != null ? selectedBankAccount5.getName() : null;
                        NUIvmoc nUIvmoc = NUIvmoc.ChangeMpin;
                        final Handler handler = new Handler();
                        final Continuation continuation = safeContinuation;
                        w7Cnq5.rJCQt16(context, CJRNetworkConstants.LOCATION_DEFAULT_VALUE, vpa, vpa2, selectedBankAccount3, arrayListArrayListOf, bank, null, true, zBooleanValue, str2, name, 1, nUIvmoc, new CLRemoteResultReceiver(new ResultReceiver(handler) { // from class: net.one97.paytm.pluginupi.setmpin.usecases.UpiPluginChangePinUseCase$getChangeMpinCredential$2$result$1$1$onServiceConnected$1
                            @Override // android.os.ResultReceiver
                            public void onReceiveResult(int resultCode, Bundle resultData) {
                                Intrinsics.checkNotNullParameter(resultData, "resultData");
                                super.onReceiveResult(resultCode, resultData);
                                O0DWnU.eszJ2B0a("ChangePinTag", "getProfileCredential resultCode: " + resultCode);
                                Continuation continuation2 = continuation;
                                Result.Companion companion = Result.INSTANCE;
                                continuation2.resumeWith(Result.m429constructorimpl(new Pair(resultData, null)));
                            }
                        }));
                    }

                    @Override // rk.W7Cnq5.XbU7b
                    public void onServiceDisconnected() {
                    }
                });
            } catch (Exception e10) {
                O0DWnU.eszJ2B0a("ChangePinTag", "getProfileCredential Exception");
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                N1vNRFSd n1vNRFSd = new N1vNRFSd(message);
                Result.Companion companion = Result.INSTANCE;
                safeContinuation.resumeWith(Result.m429constructorimpl(new Pair(null, n1vNRFSd)));
            }
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj != coroutine_suspended) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        String str2 = (String) this.L$0;
        ResultKt.throwOnFailure(obj);
        strFIz14cTt = str2;
        Pair pair = (Pair) obj;
        UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
        MY3jR mY3jR = new MY3jR(pair, this.this$0, strFIz14cTt, this.$userUpiDetails, null);
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.label = 2;
        Object objDUI84 = HicDZW.dUI84(ujGBKKwAXYSYCVY, mY3jR, this);
        return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super JQAVH> continuation) {
        return ((UpiPluginChangePinUseCase$getChangeMpinCredential$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
