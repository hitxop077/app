package com.paytm.notification.schedulers.tasks;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.models.JOB_RESULT;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.models.callback.ConfigReadyCallback;
import com.paytm.notification.models.callback.TokenUpdateCallback;
import com.paytm.notification.models.request.DeviceDetails;
import com.paytm.notification.models.request.TokenRegisterRequest;
import com.paytm.paicommon.JmXmcSi;
import java.net.MalformedURLException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.QLaNltKD;
import p282j6.Bv3FS;
import p466p6.ApiResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static boolean eLbhX59K;
    public static boolean zDWsfFRp;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final long aXYSYCVY = TimeUnit.DAYS.toMillis(2);
    public static final p349lb.MY3jR ivfTYNl = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);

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
            return N1vNRFSd.this.osx7Pl0E(null, null, null, null, false, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w implements ConfigReadyCallback {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ Z5.LNd998w eLbhX59K;
        public final /* synthetic */ Context eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $isConfigReady;
            final /* synthetic */ Z5.LNd998w $pushConfigRepo;
            final /* synthetic */ String $updateToken;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(boolean z10, Context context, String str, Z5.LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$isConfigReady = z10;
                this.$context = context;
                this.$updateToken = str;
                this.$pushConfigRepo = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$isConfigReady, this.$context, this.$updateToken, this.$pushConfigRepo, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$isConfigReady) {
                        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
                        Context context = this.$context;
                        String str = this.$updateToken;
                        Z5.LNd998w lNd998w = this.$pushConfigRepo;
                        this.label = 1;
                        obj = n1vNRFSd.dUI84(context, str, lNd998w, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        GU39Hcg.aXYSYCVY.uYRSwDm().dUI84().zDWsfFRp();
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                JOB_RESULT job_result = (JOB_RESULT) obj;
                if (job_result == JOB_RESULT.RETRY) {
                    GU39Hcg.aXYSYCVY.uYRSwDm().dUI84().zDWsfFRp();
                } else if (job_result == JOB_RESULT.SUCCESS) {
                    com.paytm.notification.utils.LNd998w.eszJ2B0a.aXYSYCVY(this.$updateToken, "syncFcmWithBackendServer");
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w(Context context, String str, Z5.LNd998w lNd998w) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = str;
            this.eLbhX59K = lNd998w;
        }

        @Override // com.paytm.notification.models.callback.ConfigReadyCallback
        public void onConfigReady(boolean z10) {
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, JmXmcSi.eszJ2B0a.eLbhX59K(), null, new MY3jR(z10, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, null), 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.ivfTYNl(null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.notification.schedulers.tasks.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1178N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C1178N1vNRFSd(Continuation<? super C1178N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.zPJpxWz(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.dUI84(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.qLLw0g(null, null, null, null, null, false, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ String $updateToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$updateToken = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$updateToken, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                TokenUpdateCallback tokenUpdateCallbackMTWLV = GU39Hcg.aXYSYCVY.mTWLV();
                if (tokenUpdateCallbackMTWLV != null) {
                    tokenUpdateCallbackMTWLV.onTokenUpdate(this.$updateToken);
                }
                com.paytm.notification.utils.LNd998w.eszJ2B0a.aXYSYCVY(this.$updateToken, "updateFCMToken");
            } catch (Exception e10) {
                Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object dUI84(Context context, String str, Z5.LNd998w lNd998w, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        int i10;
        PaytmNotificationConfig paytmNotificationConfig;
        Z5.LNd998w lNd998w2;
        String strOyaOvpOs;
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
        Object obj = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = rfq3aa9.label;
        try {
            try {
                if (i12 == 0) {
                    ResultKt.throwOnFailure(obj);
                    PaytmNotificationConfig config = lNd998w.getConfig();
                    int i13 = lNd998w.oyaOvpOs() == null ? 1 : 0;
                    if (config.getServerEndPoints() == null) {
                        GU39Hcg.aXYSYCVY.d3penA(new LNd998w(context, str, lNd998w));
                        return JOB_RESULT.DO_NOT_RETRY;
                    }
                    DeviceDetails deviceDetailsAXYSYCVY = p100d6.MY3jR.eszJ2B0a.aXYSYCVY(context, config);
                    boolean zHandleLogin = config.handleLogin();
                    rfq3aa9.L$0 = lNd998w;
                    rfq3aa9.L$1 = config;
                    rfq3aa9.I$0 = i13;
                    rfq3aa9.label = 1;
                    Object objIvfTYNl = ivfTYNl(str, config, lNd998w, deviceDetailsAXYSYCVY, zHandleLogin, rfq3aa9);
                    if (objIvfTYNl == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    int i14 = i13;
                    obj = objIvfTYNl;
                    i10 = i14;
                    paytmNotificationConfig = config;
                    lNd998w2 = lNd998w;
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = rfq3aa9.I$0;
                    paytmNotificationConfig = (PaytmNotificationConfig) rfq3aa9.L$1;
                    lNd998w2 = (Z5.LNd998w) rfq3aa9.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue) {
                    if (paytmNotificationConfig.getCustomerId() != null) {
                        lNd998w2.eImdmIyv(true, true);
                    } else {
                        lNd998w2.eImdmIyv(false, true);
                    }
                    if (i10 != 0 && lNd998w2.oyaOvpOs() != null && (strOyaOvpOs = lNd998w2.oyaOvpOs()) != null) {
                        GU39Hcg.aXYSYCVY.gA0EO(strOyaOvpOs);
                    }
                    GU39Hcg.aXYSYCVY.fk0tr(zBooleanValue);
                    return JOB_RESULT.SUCCESS;
                }
            } catch (p344l6.MY3jR e10) {
                Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("[DoNotRetry] SyncFCMToken error: " + e10.getMessage(), new Object[0]);
                return JOB_RESULT.DO_NOT_RETRY;
            }
        } catch (Exception e11) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e11);
        }
        return JOB_RESULT.RETRY;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x023d  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ae  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01d4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v5 */
    public final Object ivfTYNl(String str, PaytmNotificationConfig paytmNotificationConfig, Z5.LNd998w lNd998w, DeviceDetails deviceDetails, boolean z10, Continuation continuation) throws p344l6.MY3jR {
        MY3jR mY3jR;
        String strValueOf;
        boolean z11;
        N1vNRFSd n1vNRFSd;
        String str2;
        PaytmNotificationConfig paytmNotificationConfig2;
        Z5.LNd998w lNd998w2;
        DeviceDetails deviceDetails2;
        boolean z12;
        int i10;
        DeviceDetails deviceDetails3;
        PaytmNotificationConfig paytmNotificationConfig3;
        String str3;
        ApiResponse apiResponse;
        String errorMessage;
        ApiResponse apiResponse2;
        Integer responseCode;
        Z5.LNd998w lNd998w3 = lNd998w;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i11 = mY3jR.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i11 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        MY3jR mY3jR2 = mY3jR;
        Object objQLLw0g = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = mY3jR2.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(objQLLw0g);
                String serverEndPoints = paytmNotificationConfig.getServerEndPoints();
                String strIvfTYNl = lNd998w3.ivfTYNl();
                String clientName = lNd998w3.getConfig().getClientName();
                if (strIvfTYNl == null) {
                    throw new p344l6.MY3jR("App secret not found");
                }
                String strOyaOvpOs = lNd998w3.oyaOvpOs();
                if (strOyaOvpOs == null) {
                    if (eLbhX59K) {
                        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).aXYSYCVY("Trying to register another token even though it was already registered. customerId: " + paytmNotificationConfig.getCustomerId() + " DeviceDetails: " + deviceDetails, new Object[0]);
                    }
                    String strValueOf2 = String.valueOf(serverEndPoints);
                    String strValueOf3 = String.valueOf(clientName);
                    mY3jR2.L$0 = this;
                    mY3jR2.L$1 = paytmNotificationConfig;
                    mY3jR2.L$2 = lNd998w3;
                    mY3jR2.L$3 = deviceDetails;
                    mY3jR2.L$4 = strOyaOvpOs;
                    mY3jR2.label = 1;
                    i10 = 0;
                    objQLLw0g = osx7Pl0E(strValueOf2, lNd998w3, strIvfTYNl, strValueOf3, z10, str, paytmNotificationConfig, deviceDetails, mY3jR2);
                    deviceDetails3 = deviceDetails;
                    paytmNotificationConfig3 = paytmNotificationConfig;
                    if (objQLLw0g != coroutine_suspended) {
                        str3 = strOyaOvpOs;
                        apiResponse = (ApiResponse) objQLLw0g;
                        if (apiResponse != null) {
                        }
                        if (apiResponse != null) {
                            errorMessage = apiResponse.getErrorMessage();
                            if (apiResponse.getResponse() != null) {
                                errorMessage = errorMessage + ": " + new Gson().toJson(apiResponse.getResponse());
                            }
                        } else {
                            errorMessage = "response is null";
                        }
                        throw new p344l6.MY3jR(errorMessage);
                    }
                } else {
                    String strValueOf4 = String.valueOf(serverEndPoints);
                    String strValueOf5 = String.valueOf(clientName);
                    Boolean isCompressionEnabled = paytmNotificationConfig.getIsCompressionEnabled();
                    mY3jR2.L$0 = this;
                    mY3jR2.L$1 = str;
                    mY3jR2.L$2 = paytmNotificationConfig;
                    mY3jR2.L$3 = lNd998w3;
                    mY3jR2.L$4 = deviceDetails;
                    mY3jR2.Z$0 = z10;
                    mY3jR2.label = 2;
                    z11 = true;
                    objQLLw0g = qLLw0g(strValueOf4, strOyaOvpOs, lNd998w3, strIvfTYNl, strValueOf5, z10, str, paytmNotificationConfig, deviceDetails, isCompressionEnabled, mY3jR2);
                    if (objQLLw0g != coroutine_suspended) {
                        n1vNRFSd = this;
                        str2 = str;
                        paytmNotificationConfig2 = paytmNotificationConfig;
                        lNd998w2 = lNd998w;
                        deviceDetails2 = deviceDetails;
                        z12 = z10;
                        apiResponse2 = (ApiResponse) objQLLw0g;
                        if (apiResponse2 != null) {
                            throw new p344l6.MY3jR();
                        }
                        if (Intrinsics.areEqual(apiResponse2.getIsSuccess(), Boxing.boxBoolean(r5))) {
                        }
                        if (Intrinsics.areEqual(apiResponse2.getIsSuccess(), Boxing.boxBoolean(r5))) {
                            return Boxing.boxBoolean(false);
                        }
                        return Boxing.boxBoolean(z11);
                    }
                }
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objQLLw0g);
                    return objQLLw0g;
                }
                boolean z13 = mY3jR2.Z$0;
                DeviceDetails deviceDetails4 = (DeviceDetails) mY3jR2.L$4;
                Z5.LNd998w lNd998w4 = (Z5.LNd998w) mY3jR2.L$3;
                PaytmNotificationConfig paytmNotificationConfig4 = (PaytmNotificationConfig) mY3jR2.L$2;
                String str4 = (String) mY3jR2.L$1;
                N1vNRFSd n1vNRFSd2 = (N1vNRFSd) mY3jR2.L$0;
                ResultKt.throwOnFailure(objQLLw0g);
                paytmNotificationConfig2 = paytmNotificationConfig4;
                z11 = true;
                lNd998w2 = lNd998w4;
                str2 = str4;
                deviceDetails2 = deviceDetails4;
                n1vNRFSd = n1vNRFSd2;
                z12 = z13;
                apiResponse2 = (ApiResponse) objQLLw0g;
                if (apiResponse2 != null) {
                    throw new p344l6.MY3jR();
                }
                if (Intrinsics.areEqual(apiResponse2.getIsSuccess(), Boxing.boxBoolean(r5)) || !Intrinsics.areEqual(apiResponse2.getIsDoNotRetry(), Boxing.boxBoolean(z11))) {
                    if (Intrinsics.areEqual(apiResponse2.getIsSuccess(), Boxing.boxBoolean(r5))) {
                        return Boxing.boxBoolean(false);
                    }
                    return Boxing.boxBoolean(z11);
                }
                strValueOf = "";
                if (apiResponse2.getResponse() != null) {
                    if (!zDWsfFRp && (responseCode = apiResponse2.getResponseCode()) != null && responseCode.intValue() == 400) {
                        zDWsfFRp = z11;
                        lNd998w2.osx7Pl0E(null);
                        mY3jR2.L$0 = "";
                        mY3jR2.L$1 = null;
                        mY3jR2.L$2 = null;
                        mY3jR2.L$3 = null;
                        mY3jR2.L$4 = null;
                        mY3jR2.label = 3;
                        Object objIvfTYNl = n1vNRFSd.ivfTYNl(str2, paytmNotificationConfig2, lNd998w2, deviceDetails2, z12, mY3jR2);
                        return objIvfTYNl == coroutine_suspended ? coroutine_suspended : objIvfTYNl;
                    }
                    strValueOf = String.valueOf(apiResponse2.getResponse());
                }
                throw new p344l6.MY3jR(strValueOf);
            }
            str3 = (String) mY3jR2.L$4;
            DeviceDetails deviceDetails5 = (DeviceDetails) mY3jR2.L$3;
            Z5.LNd998w lNd998w5 = (Z5.LNd998w) mY3jR2.L$2;
            PaytmNotificationConfig paytmNotificationConfig5 = (PaytmNotificationConfig) mY3jR2.L$1;
            ResultKt.throwOnFailure(objQLLw0g);
            deviceDetails3 = deviceDetails5;
            lNd998w3 = lNd998w5;
            i10 = 0;
            paytmNotificationConfig3 = paytmNotificationConfig5;
            apiResponse = (ApiResponse) objQLLw0g;
            if (apiResponse != null || (Intrinsics.areEqual(apiResponse.getIsSuccess(), Boxing.boxBoolean(i10)) && Intrinsics.areEqual(apiResponse.getIsDoNotRetry(), Boxing.boxBoolean(true)))) {
                if (apiResponse != null) {
                    errorMessage = apiResponse.getErrorMessage();
                    if (apiResponse.getResponse() != null) {
                        errorMessage = errorMessage + ": " + new Gson().toJson(apiResponse.getResponse());
                    }
                } else {
                    errorMessage = "response is null";
                }
                throw new p344l6.MY3jR(errorMessage);
            }
            if (Intrinsics.areEqual(apiResponse.getIsSuccess(), Boxing.boxBoolean(i10))) {
                return Boxing.boxBoolean(i10);
            }
            try {
                Map map = (Map) apiResponse.getResponse();
                str3 = map != null ? (String) map.get("devicePushIdentifier") : null;
            } catch (Exception e10) {
                e10.getMessage();
            }
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            p6.LNd998w.MY3jR mY3jR3 = p6.LNd998w.MY3jR.PUSH_SIGNAL;
            bv3FS.zDWsfFRp(mY3jR3).eszJ2B0a("DevicePushIdentifier: " + str3, new Object[i10]);
            if (str3 == null || str3.length() == 0) {
                bv3FS.zDWsfFRp(mY3jR3).aXYSYCVY("Even though response was successful channelId was not returned from the server. customerId: " + paytmNotificationConfig3.getCustomerId() + "  DeviceDetails: " + deviceDetails3 + " responseCode: " + apiResponse.getResponseCode() + " response: " + apiResponse.getResponse(), new Object[i10]);
            }
            eLbhX59K = true;
            lNd998w3.osx7Pl0E(str3);
            GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K().aXYSYCVY(str3);
            z11 = true;
            return Boxing.boxBoolean(z11);
        } catch (Exception e11) {
            e11.getMessage();
            strValueOf = i12;
        }
    }

    public final Object oZ7qYn(Context context, Continuation continuation) {
        Z5.LNd998w lNd998wIvfTYNl = GU39Hcg.aXYSYCVY.uYRSwDm().ivfTYNl();
        String strDUI84 = lNd998wIvfTYNl.dUI84();
        if (strDUI84 == null) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).uTIfLNK0("syncLogin failed: fcmToken is null. Device might be offline.", new Object[0]);
            return JOB_RESULT.RETRY;
        }
        if (!lNd998wIvfTYNl.n84TFkA9()) {
            return zPJpxWz(context, strDUI84, lNd998wIvfTYNl, continuation);
        }
        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("syncLogin already synced. Cancelling the work", new Object[0]);
        return JOB_RESULT.SUCCESS;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object osx7Pl0E(String str, Z5.LNd998w lNd998w, String str2, String str3, boolean z10, String str4, PaytmNotificationConfig paytmNotificationConfig, DeviceDetails deviceDetails, Continuation continuation) throws p344l6.MY3jR {
        AAnYcst aAnYcst;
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
        Object obj = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            TokenRegisterRequest tokenRegisterRequestAXYSYCVY = p100d6.N1vNRFSd.aXYSYCVY(p100d6.N1vNRFSd.eszJ2B0a, str4, paytmNotificationConfig, deviceDetails, z10, null, false, 32, null);
            aAnYcst2.label = 1;
            Object objZDWsfFRp = lNd998w.zDWsfFRp(tokenRegisterRequestAXYSYCVY, str, null, str2, str3, aAnYcst2);
            return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
        } catch (MalformedURLException e10) {
            throw new p344l6.MY3jR(e10.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object qLLw0g(String str, String str2, Z5.LNd998w lNd998w, String str3, String str4, boolean z10, String str5, PaytmNotificationConfig paytmNotificationConfig, DeviceDetails deviceDetails, Boolean bool, Continuation continuation) throws p344l6.MY3jR {
        W7Cnq5 w7Cnq5;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        W7Cnq5 w7Cnq6 = w7Cnq5;
        Object obj = w7Cnq6.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq6.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            TokenRegisterRequest tokenRegisterRequestEszJ2B0a = p100d6.N1vNRFSd.eszJ2B0a.eszJ2B0a(str5, paytmNotificationConfig, deviceDetails, z10, bool, true);
            w7Cnq6.label = 1;
            Object objBsO5Vo = lNd998w.bsO5Vo(tokenRegisterRequestEszJ2B0a, str, str2, null, str3, str4, w7Cnq6);
            return objBsO5Vo == coroutine_suspended ? coroutine_suspended : objBsO5Vo;
        } catch (MalformedURLException e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("Job sync event status unsuccessful", new Object[0]);
            throw new p344l6.MY3jR(e10.getMessage());
        }
    }

    public final Object rjljd6i(Context context, Continuation continuation) {
        Z5.LNd998w lNd998wIvfTYNl = GU39Hcg.aXYSYCVY.uYRSwDm().ivfTYNl();
        String strDUI84 = lNd998wIvfTYNl.dUI84();
        boolean zOZ7qYn = lNd998wIvfTYNl.oZ7qYn();
        if (strDUI84 == null) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).uTIfLNK0("syncLogout failed: fcmToken is null. Device might be offline.", new Object[0]);
            return JOB_RESULT.RETRY;
        }
        if (!zOZ7qYn) {
            return zPJpxWz(context, strDUI84, lNd998wIvfTYNl, continuation);
        }
        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("syncLogout already synced. Cancelling the work", new Object[0]);
        return JOB_RESULT.SUCCESS;
    }

    public final boolean zDWsfFRp(Z5.LNd998w lNd998w) {
        if (lNd998w.dUI84() == null) {
            return false;
        }
        if (lNd998w.oZ7qYn()) {
            return (lNd998w.n84TFkA9() || lNd998w.getConfig().getCustomerId() == null) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f4 A[Catch: all -> 0x00bc, TRY_ENTER, TryCatch #1 {all -> 0x00bc, blocks: (B:36:0x009f, B:38:0x00ae, B:45:0x00c3, B:48:0x00cb, B:50:0x00d5, B:52:0x00dd, B:58:0x00f4, B:60:0x00fe, B:62:0x0104, B:69:0x011f, B:75:0x0138, B:78:0x013e, B:80:0x0158, B:82:0x0162, B:83:0x0172, B:84:0x019b), top: B:93:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:68:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x011f A[Catch: all -> 0x00bc, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00bc, blocks: (B:36:0x009f, B:38:0x00ae, B:45:0x00c3, B:48:0x00cb, B:50:0x00d5, B:52:0x00dd, B:58:0x00f4, B:60:0x00fe, B:62:0x0104, B:69:0x011f, B:75:0x0138, B:78:0x013e, B:80:0x0158, B:82:0x0162, B:83:0x0172, B:84:0x019b), top: B:93:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0133  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138 A[Catch: all -> 0x00bc, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00bc, blocks: (B:36:0x009f, B:38:0x00ae, B:45:0x00c3, B:48:0x00cb, B:50:0x00d5, B:52:0x00dd, B:58:0x00f4, B:60:0x00fe, B:62:0x0104, B:69:0x011f, B:75:0x0138, B:78:0x013e, B:80:0x0158, B:82:0x0162, B:83:0x0172, B:84:0x019b), top: B:93:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.paytm.notification.schedulers.tasks.N1vNRFSd] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r0v24, types: [com.paytm.notification.schedulers.tasks.N1vNRFSd] */
    /* JADX WARN: Type inference failed for: r0v27, types: [com.paytm.notification.schedulers.tasks.N1vNRFSd] */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.paytm.notification.schedulers.tasks.N1vNRFSd] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.paytm.notification.schedulers.tasks.N1vNRFSd$N1vNRFSd, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r1v4, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r1v5, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r1v6, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r1v7, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r4v7 */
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
    public final Object zPJpxWz(Context context, String str, Z5.LNd998w lNd998w, Continuation continuation) throws Throwable {
        ?? c1178N1vNRFSd;
        String str2;
        Z5.LNd998w lNd998w2;
        Context context2;
        ?? r10;
        Throwable th2;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r14;
        if (continuation instanceof C1178N1vNRFSd) {
            C1178N1vNRFSd c1178N1vNRFSd2 = (C1178N1vNRFSd) continuation;
            int i10 = c1178N1vNRFSd2.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1178N1vNRFSd2.label = i10 - Integer.MIN_VALUE;
                c1178N1vNRFSd = c1178N1vNRFSd2;
            } else {
                c1178N1vNRFSd = new C1178N1vNRFSd(continuation);
            }
        } else {
            c1178N1vNRFSd = new C1178N1vNRFSd(continuation);
        }
        Object objDUI84 = c1178N1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1178N1vNRFSd.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                ?? r15 = ivfTYNl;
                c1178N1vNRFSd.L$0 = context;
                str2 = str;
                c1178N1vNRFSd.L$1 = str2;
                lNd998w2 = lNd998w;
                c1178N1vNRFSd.L$2 = lNd998w2;
                c1178N1vNRFSd.L$3 = r15;
                c1178N1vNRFSd.label = 1;
                if (r15.osx7Pl0E(null, c1178N1vNRFSd) != coroutine_suspended) {
                    context2 = context;
                    r10 = r15;
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                try {
                    if (i11 == 2) {
                        p349lb.MY3jR mY3jR = (p349lb.MY3jR) c1178N1vNRFSd.L$0;
                        ResultKt.throwOnFailure(objDUI84);
                        r11 = mY3jR;
                        r11.dUI84(null);
                        return objDUI84;
                    }
                    if (i11 == 3) {
                        p349lb.MY3jR mY3jR2 = (p349lb.MY3jR) c1178N1vNRFSd.L$0;
                        ResultKt.throwOnFailure(objDUI84);
                        r14 = mY3jR2;
                        r14.dUI84(null);
                        return objDUI84;
                    }
                    if (i11 == 4) {
                        p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) c1178N1vNRFSd.L$0;
                        ResultKt.throwOnFailure(objDUI84);
                        r13 = mY3jR3;
                        r13.dUI84(null);
                        return objDUI84;
                    }
                    if (i11 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p349lb.MY3jR mY3jR4 = (p349lb.MY3jR) c1178N1vNRFSd.L$0;
                    ResultKt.throwOnFailure(objDUI84);
                    r12 = mY3jR4;
                    r12.dUI84(null);
                    return objDUI84;
                } catch (Throwable th3) {
                    th2 = th3;
                    c1178N1vNRFSd.dUI84(null);
                    throw th2;
                }
            }
            p349lb.MY3jR mY3jR5 = (p349lb.MY3jR) c1178N1vNRFSd.L$3;
            Z5.LNd998w lNd998w3 = (Z5.LNd998w) c1178N1vNRFSd.L$2;
            String str3 = (String) c1178N1vNRFSd.L$1;
            context2 = (Context) c1178N1vNRFSd.L$0;
            ResultKt.throwOnFailure(objDUI84);
            lNd998w2 = lNd998w3;
            str2 = str3;
            r10 = mY3jR5;
            String strDUI84 = lNd998w2.dUI84();
            long jUTIfLNK0 = lNd998w2.uTIfLNK0();
            boolean z10 = jUTIfLNK0 != -1 && System.currentTimeMillis() - jUTIfLNK0 > aXYSYCVY;
            if (strDUI84 == null || !Intrinsics.areEqual(strDUI84, str2)) {
                Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, JmXmcSi.eszJ2B0a.eLbhX59K(), null, new XbU7b(str2, null), 2, null);
                if (strDUI84 != null) {
                    long jSMxPLer = lNd998w2.sMxPLer();
                    if (jSMxPLer <= 0) {
                        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).uTIfLNK0("(Not an Error) New Updated FCM token generated. Time diff: (unknown)", new Object[0]);
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis() - jSMxPLer;
                        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).uTIfLNK0("(Not an Error) New Updated FCM token generated. Time diff: " + com.paytm.notification.utils.LNd998w.eszJ2B0a.qLLw0g(jCurrentTimeMillis), new Object[0]);
                    }
                }
                lNd998w2.zPJpxWz(str2);
                Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("New token generated : " + str2, new Object[0]);
                ?? r16 = eszJ2B0a;
                c1178N1vNRFSd.L$0 = r10;
                c1178N1vNRFSd.L$1 = null;
                c1178N1vNRFSd.L$2 = null;
                c1178N1vNRFSd.L$3 = null;
                c1178N1vNRFSd.label = 2;
                objDUI84 = r16.dUI84(context2, str2, lNd998w2, c1178N1vNRFSd);
                if (objDUI84 != coroutine_suspended) {
                    r11 = r10;
                    r11.dUI84(null);
                    return objDUI84;
                }
            } else if (lNd998w2.getConfig().handleLogin()) {
                ?? r17 = eszJ2B0a;
                if (r17.zDWsfFRp(lNd998w2)) {
                    c1178N1vNRFSd.L$0 = r10;
                    c1178N1vNRFSd.L$1 = null;
                    c1178N1vNRFSd.L$2 = null;
                    c1178N1vNRFSd.L$3 = null;
                    c1178N1vNRFSd.label = 3;
                    objDUI84 = r17.dUI84(context2, str2, lNd998w2, c1178N1vNRFSd);
                    if (objDUI84 != coroutine_suspended) {
                        r14 = r10;
                        r14.dUI84(null);
                        return objDUI84;
                    }
                } else if (lNd998w2.getConfig().handleLogin() && !lNd998w2.oZ7qYn()) {
                    ?? r18 = eszJ2B0a;
                    c1178N1vNRFSd.L$0 = r10;
                    c1178N1vNRFSd.L$1 = null;
                    c1178N1vNRFSd.L$2 = null;
                    c1178N1vNRFSd.L$3 = null;
                    c1178N1vNRFSd.label = 4;
                    objDUI84 = r18.dUI84(context2, str2, lNd998w2, c1178N1vNRFSd);
                    if (objDUI84 != coroutine_suspended) {
                        r13 = r10;
                        r13.dUI84(null);
                        return objDUI84;
                    }
                } else {
                    if (!z10) {
                        JOB_RESULT job_result = JOB_RESULT.SUCCESS;
                        r10.dUI84(null);
                        return job_result;
                    }
                    ?? r19 = eszJ2B0a;
                    c1178N1vNRFSd.L$0 = r10;
                    c1178N1vNRFSd.L$1 = null;
                    c1178N1vNRFSd.L$2 = null;
                    c1178N1vNRFSd.L$3 = null;
                    c1178N1vNRFSd.label = 5;
                    objDUI84 = r19.dUI84(context2, str2, lNd998w2, c1178N1vNRFSd);
                    if (objDUI84 != coroutine_suspended) {
                        r12 = r10;
                        r12.dUI84(null);
                        return objDUI84;
                    }
                }
            } else if (lNd998w2.getConfig().handleLogin()) {
                if (!z10) {
                    JOB_RESULT job_result2 = JOB_RESULT.SUCCESS;
                    r10.dUI84(null);
                    return job_result2;
                }
                ?? r110 = eszJ2B0a;
                c1178N1vNRFSd.L$0 = r10;
                c1178N1vNRFSd.L$1 = null;
                c1178N1vNRFSd.L$2 = null;
                c1178N1vNRFSd.L$3 = null;
                c1178N1vNRFSd.label = 5;
                objDUI84 = r110.dUI84(context2, str2, lNd998w2, c1178N1vNRFSd);
                if (objDUI84 != coroutine_suspended) {
                    r12 = r10;
                    r12.dUI84(null);
                    return objDUI84;
                }
            } else {
                if (!z10) {
                    JOB_RESULT job_result3 = JOB_RESULT.SUCCESS;
                    r10.dUI84(null);
                    return job_result3;
                }
                ?? r111 = eszJ2B0a;
                c1178N1vNRFSd.L$0 = r10;
                c1178N1vNRFSd.L$1 = null;
                c1178N1vNRFSd.L$2 = null;
                c1178N1vNRFSd.L$3 = null;
                c1178N1vNRFSd.label = 5;
                objDUI84 = r111.dUI84(context2, str2, lNd998w2, c1178N1vNRFSd);
                if (objDUI84 != coroutine_suspended) {
                    r12 = r10;
                    r12.dUI84(null);
                    return objDUI84;
                }
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            th2 = th4;
            c1178N1vNRFSd = r10;
            c1178N1vNRFSd.dUI84(null);
            throw th2;
        }
    }
}
