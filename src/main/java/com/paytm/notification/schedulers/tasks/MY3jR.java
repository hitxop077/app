package com.paytm.notification.schedulers.tasks;

import com.google.gson.Gson;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.schedulers.jobs.FetchConfigJob;
import com.paytm.paicommon.HicDZW;
import java.net.MalformedURLException;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;
import p466p6.ApiResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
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
            return MY3jR.this.ivfTYNl(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.notification.schedulers.tasks.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1177MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C1177MY3jR(Continuation<? super C1177MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eLbhX59K(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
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
            return MY3jR.this.dUI84(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object dUI84(Continuation continuation) throws p344l6.MY3jR {
        RFQ3AA8 rfq3aa8;
        MY3jR mY3jR;
        Z5.LNd998w lNd998w;
        String errorMessage;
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
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object objIvfTYNl = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa9.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objIvfTYNl);
                GU39Hcg.MY3jR mY3jR2 = GU39Hcg.aXYSYCVY;
                if (mY3jR2.eImdmIyv()) {
                    Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Disabled state!!!! Canceling job", new Object[0]);
                    return Boxing.boxBoolean(false);
                }
                Z5.LNd998w lNd998wIvfTYNl = mY3jR2.uYRSwDm().ivfTYNl();
                String configEndPoints = lNd998wIvfTYNl.getConfig().getConfigEndPoints();
                if (configEndPoints == null) {
                    throw new p344l6.MY3jR("configEndPoints not found");
                }
                String strIvfTYNl = lNd998wIvfTYNl.ivfTYNl();
                if (strIvfTYNl == null) {
                    throw new p344l6.MY3jR("App secret not found");
                }
                String clientName = lNd998wIvfTYNl.getConfig().getClientName();
                if (clientName == null) {
                    throw new p344l6.MY3jR("clientName not found");
                }
                rfq3aa9.L$0 = this;
                rfq3aa9.L$1 = lNd998wIvfTYNl;
                rfq3aa9.label = 1;
                objIvfTYNl = ivfTYNl(configEndPoints, strIvfTYNl, clientName, lNd998wIvfTYNl, rfq3aa9);
                if (objIvfTYNl == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mY3jR = this;
                lNd998w = lNd998wIvfTYNl;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lNd998w = (Z5.LNd998w) rfq3aa9.L$1;
                mY3jR = (MY3jR) rfq3aa9.L$0;
                ResultKt.throwOnFailure(objIvfTYNl);
            }
            ApiResponse apiResponse = (ApiResponse) objIvfTYNl;
            if (apiResponse != null && (!Intrinsics.areEqual(apiResponse.getIsSuccess(), Boxing.boxBoolean(false)) || !Intrinsics.areEqual(apiResponse.getIsDoNotRetry(), Boxing.boxBoolean(true)))) {
                if (Intrinsics.areEqual(apiResponse.getIsSuccess(), Boxing.boxBoolean(false))) {
                    return Boxing.boxBoolean(false);
                }
                if (apiResponse.getResponse() == null || !(apiResponse.getResponse() instanceof HashMap)) {
                    Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).aXYSYCVY("FetchConfigTask::performTask() Unexpected result from server. isResponseNull? " + (apiResponse.getResponse() == null) + " or response is not HashMap<*, *>", new Object[0]);
                } else {
                    Object response = apiResponse.getResponse();
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                    lNd998w.qLLw0g(mY3jR.osx7Pl0E((HashMap) response));
                    PaytmNotificationConfig config = lNd998w.getConfig();
                    HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
                    p6.RFQ3AA8.MY3jR mY3jRGA0EO = new p6.RFQ3AA8.MY3jR().gA0EO(config.getEventBatchEndPoint());
                    Integer eventBatchFrequency = config.getEventBatchFrequency();
                    aAnYcst.fIz14cTt(mY3jRGA0EO.ceTXybVl(Boxing.boxInt(eventBatchFrequency != null ? eventBatchFrequency.intValue() : 180)).oZ7qYn(), p6.LNd998w.MY3jR.PUSH_SIGNAL);
                }
                return Boxing.boxBoolean(true);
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
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            return Boxing.boxBoolean(false);
        } catch (p344l6.MY3jR e11) {
            throw new p344l6.MY3jR(e11.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(p190g6.MY3jR mY3jR, Continuation continuation) {
        C1177MY3jR c1177MY3jR;
        boolean zBooleanValue;
        if (continuation instanceof C1177MY3jR) {
            c1177MY3jR = (C1177MY3jR) continuation;
            int i10 = c1177MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1177MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1177MY3jR = new C1177MY3jR(continuation);
            }
        } else {
            c1177MY3jR = new C1177MY3jR(continuation);
        }
        Object objDUI84 = c1177MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1177MY3jR.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                mY3jR.aXYSYCVY(FetchConfigJob.INSTANCE.eszJ2B0a());
                c1177MY3jR.L$0 = mY3jR;
                c1177MY3jR.label = 1;
                objDUI84 = dUI84(c1177MY3jR);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR = (p190g6.MY3jR) c1177MY3jR.L$0;
                ResultKt.throwOnFailure(objDUI84);
            }
            zBooleanValue = ((Boolean) objDUI84).booleanValue();
        } catch (p344l6.MY3jR e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("[DoNotRetry] FetchConfig error: " + e10.getMessage(), new Object[0]);
            zBooleanValue = false;
        }
        GU39Hcg.aXYSYCVY.z3luKc(zBooleanValue);
        if (!zBooleanValue) {
            mY3jR.eLbhX59K();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ivfTYNl(String str, String str2, String str3, Z5.LNd998w lNd998w, Continuation continuation) throws p344l6.MY3jR {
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
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            aAnYcst.label = 1;
            Object objELbhX59K = lNd998w.eLbhX59K(str, str2, str3, aAnYcst);
            return objELbhX59K == coroutine_suspended ? coroutine_suspended : objELbhX59K;
        } catch (MalformedURLException e10) {
            throw new p344l6.MY3jR(e10.getMessage());
        }
    }

    public final PaytmNotificationConfig osx7Pl0E(HashMap configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        PaytmNotificationConfig paytmNotificationConfigBuild = new PaytmNotificationConfig.Builder().build();
        paytmNotificationConfigBuild.setServerEndPoints$paytmnotification_paytmRelease((String) configMap.get("androidPushRegistryEndPoint"));
        paytmNotificationConfigBuild.setEventBatchEndPoint$paytmnotification_paytmRelease((String) configMap.get("androidEventEndPoint"));
        paytmNotificationConfigBuild.setFlashEndPoint$paytmnotification_paytmRelease((String) configMap.get("androidFlashEndPoint"));
        String str = (String) configMap.get("androidSignalBatchFrequency");
        paytmNotificationConfigBuild.setEventBatchFrequency$paytmnotification_paytmRelease(str != null ? Integer.valueOf(Integer.parseInt(str)) : 0);
        String str2 = (String) configMap.get("androidEventBatchSize");
        paytmNotificationConfigBuild.setEventBatchSize$paytmnotification_paytmRelease(str2 != null ? Integer.valueOf(Integer.parseInt(str2)) : 0);
        String str3 = (String) configMap.get("androidIsFlashEnabled");
        paytmNotificationConfigBuild.setFlashEnabled$paytmnotification_paytmRelease(str3 != null ? Boolean.valueOf(Boolean.parseBoolean(str3)) : Boolean.TRUE);
        String str4 = (String) configMap.get("androidIsPushEnabled");
        paytmNotificationConfigBuild.setPushEnabled$paytmnotification_paytmRelease(str4 != null ? Boolean.valueOf(Boolean.parseBoolean(str4)) : Boolean.TRUE);
        paytmNotificationConfigBuild.setBankPushEndPoint$paytmnotification_paytmRelease((String) configMap.get("bankPushEventEndPoint"));
        String str5 = (String) configMap.get("bankPushEnabled");
        paytmNotificationConfigBuild.setBankPushEnabled$paytmnotification_paytmRelease(str5 != null ? Boolean.valueOf(Boolean.parseBoolean(str5)) : Boolean.FALSE);
        paytmNotificationConfigBuild.setStickyPushEnable$paytmnotification_paytmRelease((String) configMap.get("stickyPushEnable"));
        String str6 = (String) configMap.get("isCompressionEnabled");
        paytmNotificationConfigBuild.setCompressionEnabled$paytmnotification_paytmRelease(str6 != null ? Boolean.valueOf(Boolean.parseBoolean(str6)) : Boolean.FALSE);
        paytmNotificationConfigBuild.setServerEndPointFull$paytmnotification_paytmRelease((String) configMap.get("serverEndPointFull"));
        return paytmNotificationConfigBuild;
    }

    public final Object zDWsfFRp(Continuation continuation) {
        return dUI84(continuation);
    }
}
