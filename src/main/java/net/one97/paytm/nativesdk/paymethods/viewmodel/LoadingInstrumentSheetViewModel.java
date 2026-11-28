package net.one97.paytm.nativesdk.paymethods.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.FetchOptionsRequest;
import net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.APIReqtGenerator;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.MerchantDetails;
import net.one97.paytm.nativesdk.common.model.UpiCombinationResponse;
import net.one97.paytm.nativesdk.common.model.fetchMerchantConfigInfo.MerchantStaticConfig;
import net.one97.paytm.nativesdk.common.model.fetchMerchantConfigInfo.MerchantStaticConfigInfo;
import net.one97.paytm.nativesdk.common.model.fetchMerchantInfo.Body;
import net.one97.paytm.nativesdk.common.model.fetchMerchantInfo.MerchantInfo;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaFetch;
import net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.listeners.FetchMerchantConfigListener;
import net.one97.paytm.nativesdk.paymethods.listeners.FetchPayInstrumentsListener;
import net.one97.paytm.nativesdk.trace.NativeSdkLoadTimeTrace;
import net.one97.paytm.scannpay.BR;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0002J\u0016\u0010\u0015\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017H\u0004J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u0012H\u0004J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017H\u0014J\"\u0010$\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017H\u0002J\u000e\u0010%\u001a\u00020\u0001H\u0086@¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020\u0001H\u0086@¢\u0006\u0002\u0010&R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0005¨\u0006("}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/viewmodel/LoadingInstrumentSheetViewModel;", "", "_context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "listener", "Lnet/one97/paytm/nativesdk/paymethods/listeners/FetchPayInstrumentsListener;", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/paymethods/listeners/FetchPayInstrumentsListener;)V", "fetchMerchantConfigListener", "Lnet/one97/paytm/nativesdk/paymethods/listeners/FetchMerchantConfigListener;", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/paymethods/listeners/FetchMerchantConfigListener;)V", "mFetchPayInstrumentsListener", "context", "getContext", "()Landroid/content/Context;", "setContext", "mapMerchantSSO", "", "fetchMerchantStaticConfig", "onMerchantConfigResponse", "callCombinationForUpi", "continuation", "Lkotlin/coroutines/Continuation;", "callFetchPayAndVpa", "executeRequest", "request", "Lcom/paytm/network/CJRCommonNetworkCall;", "getMappingRequest", "startTime", "", "sendNetworkErrorCallback", "sendErrorMessageCallback", "errorMessage", "", "callFetchPayAPI", "callMTForUpiProfile", "callCombinationForUpiAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callFetchPayAndVpaAsync", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LoadingInstrumentSheetViewModel {
    public static final int $stable = 8;
    private Context context;
    private FetchPayInstrumentsListener mFetchPayInstrumentsListener;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$callCombinationForUpiAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$callCombinationForUpiAsync$2", f = "LoadingInstrumentSheetViewModel.kt", i = {}, l = {478}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Object>, Object> {
        Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoadingInstrumentSheetViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super Object> continuation) {
            return invoke2(qLaNltKD, (Continuation<Object>) continuation);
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
            LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel = LoadingInstrumentSheetViewModel.this;
            this.L$0 = loadingInstrumentSheetViewModel;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            loadingInstrumentSheetViewModel.callCombinationForUpi(safeContinuation);
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$callFetchPayAndVpaAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$callFetchPayAndVpaAsync$2", f = "LoadingInstrumentSheetViewModel.kt", i = {}, l = {484}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26852 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Object>, Object> {
        Object L$0;
        int label;

        public C26852(Continuation<? super C26852> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoadingInstrumentSheetViewModel.this.new C26852(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(QLaNltKD qLaNltKD, Continuation<? super Object> continuation) {
            return invoke2(qLaNltKD, (Continuation<Object>) continuation);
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
            LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel = LoadingInstrumentSheetViewModel.this;
            this.L$0 = loadingInstrumentSheetViewModel;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            loadingInstrumentSheetViewModel.callFetchPayAPI(safeContinuation);
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((C26852) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$onMerchantConfigResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$onMerchantConfigResponse$1", f = "LoadingInstrumentSheetViewModel.kt", i = {}, l = {BR.viewModel, 141}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26901 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ FetchMerchantConfigListener $listener;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$onMerchantConfigResponse$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$onMerchantConfigResponse$1$1", f = "LoadingInstrumentSheetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C16961 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ FetchMerchantConfigListener $listener;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C16961(FetchMerchantConfigListener fetchMerchantConfigListener, Continuation<? super C16961> continuation) {
                super(2, continuation);
                this.$listener = fetchMerchantConfigListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C16961(this.$listener, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                UpiUtils.setLiteAndUpiProfile(DirectPaymentBL.getInstance().getUpiProfile(), true);
                this.$listener.onResponseReceived();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C16961) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26901(FetchMerchantConfigListener fetchMerchantConfigListener, Continuation<? super C26901> continuation) {
            super(2, continuation);
            this.$listener = fetchMerchantConfigListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoadingInstrumentSheetViewModel.this.new C26901(this.$listener, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L47
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L32
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper r6 = net.one97.paytm.nativesdk.Utils.UpiPostpaidEligibilityHelper.INSTANCE
                net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel r1 = net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel.this
                android.content.Context r1 = r1.getContext()
                r5.label = r3
                java.lang.Object r6 = r6.fetchPostpaidEligibilityAsync(r1, r5)
                if (r6 != r0) goto L32
                goto L46
            L32:
                kotlinx.coroutines.MNBnd r6 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$onMerchantConfigResponse$1$1 r1 = new net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$onMerchantConfigResponse$1$1
                net.one97.paytm.nativesdk.paymethods.listeners.FetchMerchantConfigListener r3 = r5.$listener
                r4 = 0
                r1.<init>(r3, r4)
                r5.label = r2
                java.lang.Object r6 = kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5)
                if (r6 != r0) goto L47
            L46:
                return r0
            L47:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel.C26901.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C26901) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LoadingInstrumentSheetViewModel(Context context) {
        this.context = context;
        fetchMerchantStaticConfig(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callCombinationForUpi(final Continuation<Object> continuation) {
        if (!MerchantBL.getMerchantInstance().isFetchUpiProfile() || !GTMLoader.getBoolean(SDKConstants.KEY_ENABLE_TPAP_FLOW, false)) {
            continuation.resumeWith(Result.m429constructorimpl("resumed"));
            return;
        }
        MerchantBL.getMerchantInstance().setTpapUpiFlow(true);
        NativeSDKRepository.INSTANCE.getInstance().fetchUpiViaCombination(new NativeSDKRepository.Callback<UpiCombinationResponse>() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel.callCombinationForUpi.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, UpiCombinationResponse errorInfo) {
                NetworkResponse networkResponse;
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "combination_UPI_profile_fetch", "N", String.valueOf((error == null || (networkResponse = error.networkResponse) == null) ? null : Integer.valueOf(networkResponse.statusCode)), null, null, null, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
                LoadingInstrumentSheetViewModel.this.callMTForUpiProfile(null, continuation);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(UpiCombinationResponse response) {
                if (response == null || response.getStatus() == null || !StringsKt.equals(response.getStatus(), "SUCCESS", true)) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "combination_UPI_profile_fetch", "N", response != null ? response.getRespCode() : null, null, null, null, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
                    LoadingInstrumentSheetViewModel.this.callMTForUpiProfile(null, continuation);
                    return;
                }
                UpiUtils.parseUpiProfile(response);
                if (UpiPostpaidEligibilityHelper.hasPostpaidInUpiProfile()) {
                    Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new LoadingInstrumentSheetViewModel$callCombinationForUpi$1$onResponse$1(LoadingInstrumentSheetViewModel.this, continuation, response, null), 3, null);
                } else {
                    continuation.resumeWith(Result.m429constructorimpl(response));
                }
            }
        }, MerchantBL.getMerchantInstance().getMid() + "_" + MerchantBL.getMerchantInstance().getOrderId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void callFetchPayAPI$lambda$0(LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel, Continuation continuation, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        loadingInstrumentSheetViewModel.sendNetworkErrorCallback();
        if (continuation != null) {
            continuation.resumeWith(Result.m429constructorimpl("resumed"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callMTForUpiProfile(final FetchMerchantConfigListener listener, final Continuation<Object> continuation) {
        MerchantBL.getMerchantInstance().setTpapUpiFlow(true);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        PaytmSDK.getUpiCallBackListener().fetchNewUpiProfile((Activity) this.context, new UpiPushCallbackListener.UpiProfileListener() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel.callMTForUpiProfile.1
            @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.UpiProfileListener
            public void onError() {
                FetchMerchantConfigListener fetchMerchantConfigListener = listener;
                if (fetchMerchantConfigListener != null) {
                    fetchMerchantConfigListener.onResponseReceived();
                }
                Continuation<Object> continuation2 = continuation;
                if (continuation2 != null) {
                    continuation2.resumeWith(Result.m429constructorimpl("resumed"));
                }
            }

            @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.UpiProfileListener
            public void onSuccess(UpiProfile upiProfile) {
                Intrinsics.checkNotNullParameter(upiProfile, "upiProfile");
                NativeSdkLoadTimeTrace.INSTANCE.sendTimeTakenEvent(NativeSdkLoadTimeTrace.UPI_PROFILE_RESPONSE, System.currentTimeMillis() - jCurrentTimeMillis);
                DirectPaymentBL.getInstance().setUpiProfile(upiProfile);
                UpiUtils.setLiteAndUpiProfile(upiProfile, true);
                FetchMerchantConfigListener fetchMerchantConfigListener = listener;
                if (fetchMerchantConfigListener != null) {
                    fetchMerchantConfigListener.onResponseReceived();
                }
                Continuation<Object> continuation2 = continuation;
                if (continuation2 != null) {
                    continuation2.resumeWith(Result.m429constructorimpl("resumed"));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeRequest(final CJRCommonNetworkCall request) {
        Context context = this.context;
        if (context == null) {
            return;
        }
        if (NetworkUrlUtils.isNetworkAvailable(context)) {
            request.performNetworkRequest();
            return;
        }
        Context context2 = this.context;
        Intrinsics.checkNotNull(context2);
        String string = context2.getResources().getString(R.string.pg_no_connection);
        Context context3 = this.context;
        Intrinsics.checkNotNull(context3);
        DialogUtility.showTwoButtonDialogNew(context2, string, context3.getResources().getString(R.string.pg_no_internet), SFMiYa.RETRY, "Exit", new SetOnAlertButtonListeners() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel.executeRequest.1
            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
            public void onNegativeClicked() {
                if (PaytmSDK.getCallbackListener() != null) {
                    PaytmSDK.getCallbackListener().networkError();
                }
                Context context4 = LoadingInstrumentSheetViewModel.this.getContext();
                Intrinsics.checkNotNull(context4);
                aedbszp.MY3jR.aXYSYCVY(context4.getApplicationContext()).zDWsfFRp(new Intent("kill"));
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
            public void onPositiveClicked() {
                LoadingInstrumentSheetViewModel.this.executeRequest(request);
            }
        });
    }

    private final void fetchMerchantStaticConfig(final FetchMerchantConfigListener listener) {
        if (MerchantBL.getMerchantInstance().getMid() == null || !NetworkUrlUtils.isNetworkAvailable(this.context) || (MerchantBL.getMerchantInstance().isAOAOnusFlow() && GTMLoader.getBoolean(SDKConstants.PG_KEY_DISABLE_MERCHANT_CONFIG_AOAONUS, true))) {
            onMerchantConfigResponse(listener);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        NativeSDKRepository companion = NativeSDKRepository.INSTANCE.getInstance();
        String mid = MerchantBL.getMerchantInstance().getMid();
        Intrinsics.checkNotNullExpressionValue(mid, "getMid(...)");
        companion.getMerchantConfigResponse(mid, new NativeSDKRepository.Callback<MerchantStaticConfigInfo>() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel.fetchMerchantStaticConfig.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, MerchantStaticConfigInfo errorInfo) {
                this.onMerchantConfigResponse(listener);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(MerchantStaticConfigInfo response) {
                MerchantStaticConfig merchantStaticConfig;
                if ((response != null ? response.getBody() : null) != null && (merchantStaticConfig = response.getBody().getMerchantStaticConfig()) != null) {
                    MerchantBL.getMerchantInstance().setMerchantConfig(merchantStaticConfig.getPreference());
                    MerchantBL.getMerchantInstance().setMerchantConfig(merchantStaticConfig.getStaticConfig());
                    MerchantBL.getMerchantInstance().setMerchantConfig(merchantStaticConfig.getFf4jFlag());
                }
                NativeSdkLoadTimeTrace.INSTANCE.sendTimeTakenEvent(NativeSdkLoadTimeTrace.MERCHANT_CONFIG_API_ONRESPONSE, System.currentTimeMillis() - jCurrentTimeMillis);
                this.onMerchantConfigResponse(listener);
            }
        });
    }

    private final CJRCommonNetworkCall getMappingRequest(final long startTime) {
        String mapingRequest = NativeSdkGtmLoader.getMapingRequest(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getParentOrderId());
        String strCreateJsonForMerchantMapping = APIReqtGenerator.createJsonForMerchantMapping(MerchantBL.getMerchantInstance().getParentOrderId(), MerchantBL.getMerchantInstance().getMid());
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "fetch_merchant_info_api_fired", null, null, null, null, null, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
        NativeSDKRepository companion = NativeSDKRepository.INSTANCE.getInstance();
        Intrinsics.checkNotNull(mapingRequest);
        Intrinsics.checkNotNull(strCreateJsonForMerchantMapping);
        return companion.fetchMerchantInfoApi(mapingRequest, strCreateJsonForMerchantMapping, new MerchantInfo(null, null, 3, null), new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel.getMappingRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                NetworkResponse networkResponse;
                LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel = LoadingInstrumentSheetViewModel.this;
                Context context = loadingInstrumentSheetViewModel.getContext();
                Intrinsics.checkNotNull(context);
                String string = context.getResources().getString(R.string.pg_merchant_info_error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                loadingInstrumentSheetViewModel.sendErrorMessageCallback(string);
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch Merchant Info"));
                    Intrinsics.checkNotNull(error);
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error.getLocalizedMessage()));
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "fetch_merchant_info_api_error", String.valueOf((error == null || (networkResponse = error.networkResponse) == null) ? null : Integer.valueOf(networkResponse.statusCode)), error != null ? error.getMessage() : null, null, null, null, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                if (response instanceof MerchantInfo) {
                    Body body = ((MerchantInfo) response).getBody();
                    if (body != null) {
                        if (body.getResultInfo() != null && body.getResultInfo().getResultStatus() != null && StringsKt.equals(body.getResultInfo().getResultStatus(), "F", true)) {
                            LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel = LoadingInstrumentSheetViewModel.this;
                            String resultMsg = body.getResultInfo().getResultMsg();
                            Intrinsics.checkNotNullExpressionValue(resultMsg, "getResultMsg(...)");
                            loadingInstrumentSheetViewModel.sendErrorMessageCallback(resultMsg);
                            if (SDKUtility.isAppInvokeFlow()) {
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch Merchant Info"));
                                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, body.getResultInfo().getResultMsg()));
                            }
                            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "fetch_merchant_info_api_error", body.getResultInfo().getResultCode(), body.getResultInfo().getResultMsg(), null, null, null, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
                            return;
                        }
                        if (MerchantBL.getMerchantInstance().getAOAMerchant() || (body.getAppInvokeAllowed() != null && body.getAppInvokeAllowed().booleanValue())) {
                            MerchantBL.getMerchantInstance().setCallbackUrl(body.getCallbackUrl());
                            MerchantBL.getMerchantInstance().setMerchantInfoResp(body.getMerchantInfoResp());
                            MerchantBL.getMerchantInstance().setMcc(body.getMccCode());
                            DirectPaymentBL.getInstance().setSubsCriptionFlow(Intrinsics.areEqual(body.isSubscription(), Boolean.TRUE));
                            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1(LoadingInstrumentSheetViewModel.this, null), 3, null);
                            NativeSdkLoadTimeTrace.INSTANCE.sendTimeTakenEvent(NativeSdkLoadTimeTrace.MERCHANT_INFO_API_ONRESPONSE, System.currentTimeMillis() - startTime);
                            return;
                        }
                    }
                    LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel2 = LoadingInstrumentSheetViewModel.this;
                    Context context = loadingInstrumentSheetViewModel2.getContext();
                    Intrinsics.checkNotNull(context);
                    String string = context.getResources().getString(R.string.pg_invoke_error_message);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    loadingInstrumentSheetViewModel2.sendErrorMessageCallback(string);
                    if (SDKUtility.isAppInvokeFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch Merchant Info"));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, "App Invoke not allowed"));
                    }
                }
            }
        });
    }

    private final void mapMerchantSSO() {
        executeRequest(getMappingRequest(System.currentTimeMillis()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMerchantConfigResponse(FetchMerchantConfigListener listener) {
        net.one97.paytm.nativesdk.common.model.Body body;
        MerchantDetails merchantDetails;
        if (listener == null) {
            mapMerchantSSO();
            return;
        }
        if (!PaymentModeUtils.isUpiIntentEnabled() || !MerchantBL.getMerchantInstance().isFetchUpiProfile()) {
            listener.onResponseReceived();
            return;
        }
        MerchantBL merchantInstance = MerchantBL.getMerchantInstance();
        CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
        merchantInstance.setMcc((cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (merchantDetails = body.getMerchantDetails()) == null) ? null : merchantDetails.getMcc());
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse().getUpiCombinationResponse() == null) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", "combination_UPI_profile_fetch", "N", "", null, null, null, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().isSubsCriptionFlow() ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME));
            callMTForUpiProfile(listener, null);
            return;
        }
        MerchantBL.getMerchantInstance().setTpapUpiFlow(true);
        UpiUtils.parseUpiProfile(DirectPaymentBL.getInstance().getCjPayMethodResponse().getUpiCombinationResponse());
        if (UpiPostpaidEligibilityHelper.hasPostpaidInUpiProfile()) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C26901(listener, null), 3, null);
        } else {
            UpiUtils.setLiteAndUpiProfile(DirectPaymentBL.getInstance().getUpiProfile(), true);
            listener.onResponseReceived();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendErrorMessageCallback(String errorMessage) {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onTransactionCancel(errorMessage);
        }
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
            return;
        }
        Intent intent = new Intent("kill");
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        Context context2 = this.context;
        Intrinsics.checkNotNull(context2);
        aedbszp.MY3jR.aXYSYCVY(context2.getApplicationContext()).zDWsfFRp(intent);
    }

    public final Object callCombinationForUpiAsync(Continuation<Object> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AnonymousClass2(null), continuation);
    }

    public void callFetchPayAPI(final Continuation<Object> continuation) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.LNd998w
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    LoadingInstrumentSheetViewModel.callFetchPayAPI$lambda$0(this.njNibPNp, continuation, dialogInterface, i10);
                }
            });
            return;
        }
        if (TextUtils.isEmpty(MerchantBL.getMerchantInstance().getMid()) || TextUtils.isEmpty(MerchantBL.getMerchantInstance().getOrderId()) || TextUtils.isEmpty(MerchantBL.getMerchantInstance().getToken())) {
            sendNetworkErrorCallback();
            if (continuation != null) {
                continuation.resumeWith(Result.m429constructorimpl("resumed"));
                return;
            }
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        FetchOptionsRequest fetchOptionsRequest = new FetchOptionsRequest(this.context, MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), MerchantBL.getMerchantInstance().getToken(), new FetchPayOptionsListener() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$callFetchPayAPI$fetchOptionsRequest$1
            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onPaymentOptionsError() {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch Pay Options"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, "Failed to communicate with Server"));
                }
                Context context = this.this$0.getContext();
                Context context2 = this.this$0.getContext();
                Intrinsics.checkNotNull(context2);
                String string = context2.getResources().getString(R.string.pg_alert);
                Context context3 = this.this$0.getContext();
                Intrinsics.checkNotNull(context3);
                String string2 = context3.getResources().getString(R.string.pg_server_communication_failed);
                Context context4 = this.this$0.getContext();
                Intrinsics.checkNotNull(context4);
                String string3 = context4.getResources().getString(R.string.pg_network_retry_yes);
                Context context5 = this.this$0.getContext();
                Intrinsics.checkNotNull(context5);
                String string4 = context5.getResources().getString(R.string.pg_native_exit);
                final LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel = this.this$0;
                final Continuation<Object> continuation2 = continuation;
                DialogUtility.showTwoButtonDialogNew(context, string, string2, string3, string4, new SetOnAlertButtonListeners() { // from class: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$callFetchPayAPI$fetchOptionsRequest$1$onPaymentOptionsError$1
                    @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
                    public void onNegativeClicked() {
                        if (PaytmSDK.getCallbackListener() != null) {
                            PaytmSDK.getCallbackListener().networkError();
                        }
                        Context context6 = loadingInstrumentSheetViewModel.getContext();
                        Intrinsics.checkNotNull(context6);
                        aedbszp.MY3jR.aXYSYCVY(context6.getApplicationContext()).zDWsfFRp(new Intent("kill"));
                        Continuation<Object> continuation3 = continuation2;
                        if (continuation3 != null) {
                            continuation3.resumeWith(Result.m429constructorimpl("resumed"));
                        }
                    }

                    @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
                    public void onPositiveClicked() {
                        loadingInstrumentSheetViewModel.callFetchPayAndVpa(continuation2);
                    }
                });
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onPaymentOptionsReceived(CJPayMethodResponse cjPayMethodResponse) {
                Intrinsics.checkNotNullParameter(cjPayMethodResponse, "cjPayMethodResponse");
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onRequestEnd(CJPayMethodResponse cjPayMethodResponse, VpaFetch vpaFetch) {
                PaytmSDK.setResponse(cjPayMethodResponse, vpaFetch);
                NativeSdkLoadTimeTrace.INSTANCE.sendTimeTakenEvent(NativeSdkLoadTimeTrace.PAYMENT_OPTIONS_API_ONRESPONSE, System.currentTimeMillis() - jCurrentTimeMillis);
                Continuation<Object> continuation2 = continuation;
                if (continuation2 != null) {
                    continuation2.resumeWith(Result.m429constructorimpl("resumed"));
                }
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onVpaReceived(VpaFetch vpaFetch) {
                Intrinsics.checkNotNullParameter(vpaFetch, "vpaFetch");
            }

            @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
            public void onRequestStart() {
            }
        });
        fetchOptionsRequest.setApplyPaymentOffer(true);
        fetchOptionsRequest.setFetchAllPaymentOffers(true);
        fetchOptionsRequest.executeRequest();
    }

    public final void callFetchPayAndVpa(Continuation<Object> continuation) {
        callFetchPayAPI(continuation);
    }

    public final Object callFetchPayAndVpaAsync(Continuation<Object> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new C26852(null), continuation);
    }

    public final Context getContext() {
        return this.context;
    }

    public final void sendNetworkErrorCallback() {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().networkError();
        }
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
            return;
        }
        Intent intent = new Intent("kill");
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        Context context2 = this.context;
        Intrinsics.checkNotNull(context2);
        aedbszp.MY3jR.aXYSYCVY(context2.getApplicationContext()).zDWsfFRp(intent);
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public LoadingInstrumentSheetViewModel(Context context, FetchPayInstrumentsListener fetchPayInstrumentsListener) {
        this.mFetchPayInstrumentsListener = fetchPayInstrumentsListener;
        this.context = context;
        fetchMerchantStaticConfig(null);
    }

    public LoadingInstrumentSheetViewModel(Context context, FetchMerchantConfigListener fetchMerchantConfigListener) {
        this.context = context;
        fetchMerchantStaticConfig(fetchMerchantConfigListener);
    }
}
