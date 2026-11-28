package com.paytm.notification.data.net;

import android.content.Context;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.models.request.DeviceDetails;
import com.paytm.notification.models.request.Messaging;
import com.paytm.notification.models.request.TokenRegisterRequest;
import com.paytm.notification.models.request.User;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import p466p6.ApiResponse;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements com.paytm.notification.data.net.MY3jR {
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: com.paytm.notification.data.net.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1175AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C1175AAnYcst(Continuation<? super C1175AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.zDWsfFRp(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eLbhX59K(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eszJ2B0a(null, null, null, null, null, null, this);
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.paytm.notification.data.net.MY3jR
    public Object eLbhX59K(String str, String str2, String str3, Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            com.paytm.paicommon.network.MY3jR mY3jR2 = com.paytm.paicommon.network.MY3jR.eszJ2B0a;
            Context context = this.eszJ2B0a;
            LNd998w.MY3jR mY3jR3 = LNd998w.MY3jR.PUSH_SIGNAL;
            mY3jR.label = 1;
            Object objZDWsfFRp = mY3jR2.zDWsfFRp(context, null, "/v1/config", "GET", str, str2, str3, false, HashMap.class, mY3jR3, false, false, false, (8192 & 8192) != 0 ? null : null, mY3jR);
            if (objZDWsfFRp == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objZDWsfFRp;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (ApiResponse) obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.paytm.notification.data.net.MY3jR
    public Object eszJ2B0a(TokenRegisterRequest tokenRegisterRequest, String str, String str2, String str3, String str4, String str5, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        String str6;
        Object objZDWsfFRp;
        String str7;
        TokenRegisterRequest tokenRegisterRequest2 = tokenRegisterRequest;
        String str8 = str2;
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
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            String strZPJpxWz = com.paytm.notification.utils.LNd998w.eszJ2B0a.zPJpxWz(tokenRegisterRequest2);
            p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
            Messaging messaging = tokenRegisterRequest2.getMessaging();
            String strZDWsfFRp = mY3jRELbhX59K.zDWsfFRp(messaging != null ? messaging.getFcmToken() : null);
            DeviceDetails deviceDetails = tokenRegisterRequest2.getDeviceDetails();
            String identifier = deviceDetails != null ? deviceDetails.getIdentifier() : null;
            LNd998w.MY3jR mY3jR = LNd998w.MY3jR.PUSH_SIGNAL;
            rfq3aa8.L$0 = tokenRegisterRequest2;
            rfq3aa8.L$1 = str8;
            rfq3aa8.L$2 = strZDWsfFRp;
            rfq3aa8.L$3 = identifier;
            rfq3aa8.label = 1;
            RFQ3AA8 rfq3aa9 = rfq3aa8;
            str6 = strZDWsfFRp;
            String str9 = identifier;
            objZDWsfFRp = com.paytm.paicommon.network.MY3jR.eszJ2B0a.zDWsfFRp(this.eszJ2B0a, strZPJpxWz, "/v1/api/devices/" + str8, "PUT", str, str4, str5, false, HashMap.class, mY3jR, false, false, false, (8192 & 8192) != 0 ? null : null, rfq3aa9);
            if (objZDWsfFRp == coroutine_suspended) {
                return coroutine_suspended;
            }
            str7 = str9;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str10 = (String) rfq3aa8.L$3;
            String str11 = (String) rfq3aa8.L$2;
            String str12 = (String) rfq3aa8.L$1;
            TokenRegisterRequest tokenRegisterRequest3 = (TokenRegisterRequest) rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
            str7 = str10;
            tokenRegisterRequest2 = tokenRegisterRequest3;
            str6 = str11;
            str8 = str12;
            objZDWsfFRp = obj;
        }
        ApiResponse apiResponse = (ApiResponse) objZDWsfFRp;
        p070c6.MY3jR mY3jRELbhX59K2 = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        User user = tokenRegisterRequest2.getUser();
        mY3jRELbhX59K2.eszJ2B0a("updateToken(): channelId: " + str8 + " user: " + (user != null ? user.getId() : null) + " deviceId: " + str7 + " token: " + str6 + " responseCode: " + (apiResponse != null ? apiResponse.getResponseCode() : null));
        return apiResponse;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.paytm.notification.data.net.MY3jR
    public Object zDWsfFRp(TokenRegisterRequest tokenRegisterRequest, String str, String str2, String str3, String str4, Continuation continuation) {
        C1175AAnYcst c1175AAnYcst;
        String str5;
        Object objZDWsfFRp;
        String str6;
        TokenRegisterRequest tokenRegisterRequest2 = tokenRegisterRequest;
        if (continuation instanceof C1175AAnYcst) {
            c1175AAnYcst = (C1175AAnYcst) continuation;
            int i10 = c1175AAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1175AAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                c1175AAnYcst = new C1175AAnYcst(continuation);
            }
        } else {
            c1175AAnYcst = new C1175AAnYcst(continuation);
        }
        Object obj = c1175AAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1175AAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            String strZPJpxWz = com.paytm.notification.utils.LNd998w.eszJ2B0a.zPJpxWz(tokenRegisterRequest2);
            p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
            Messaging messaging = tokenRegisterRequest2.getMessaging();
            String strZDWsfFRp = mY3jRELbhX59K.zDWsfFRp(messaging != null ? messaging.getFcmToken() : null);
            DeviceDetails deviceDetails = tokenRegisterRequest2.getDeviceDetails();
            String identifier = deviceDetails != null ? deviceDetails.getIdentifier() : null;
            com.paytm.paicommon.network.MY3jR mY3jR = com.paytm.paicommon.network.MY3jR.eszJ2B0a;
            Context context = this.eszJ2B0a;
            LNd998w.MY3jR mY3jR2 = LNd998w.MY3jR.PUSH_SIGNAL;
            c1175AAnYcst.L$0 = tokenRegisterRequest2;
            c1175AAnYcst.L$1 = strZDWsfFRp;
            c1175AAnYcst.L$2 = identifier;
            c1175AAnYcst.label = 1;
            String str7 = identifier;
            C1175AAnYcst c1175AAnYcst2 = c1175AAnYcst;
            str5 = strZDWsfFRp;
            objZDWsfFRp = mY3jR.zDWsfFRp(context, strZPJpxWz, "/v1/api/devices", "POST", str, str3, str4, false, HashMap.class, mY3jR2, false, false, false, (8192 & 8192) != 0 ? null : null, c1175AAnYcst2);
            if (objZDWsfFRp == coroutine_suspended) {
                return coroutine_suspended;
            }
            str6 = str7;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str8 = (String) c1175AAnYcst.L$2;
            String str9 = (String) c1175AAnYcst.L$1;
            TokenRegisterRequest tokenRegisterRequest3 = (TokenRegisterRequest) c1175AAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            str6 = str8;
            tokenRegisterRequest2 = tokenRegisterRequest3;
            str5 = str9;
            objZDWsfFRp = obj;
        }
        ApiResponse apiResponse = (ApiResponse) objZDWsfFRp;
        p070c6.MY3jR mY3jRELbhX59K2 = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        User user = tokenRegisterRequest2.getUser();
        mY3jRELbhX59K2.eszJ2B0a("pushFcmToken(): user: " + (user != null ? user.getId() : null) + " deviceId: " + str6 + " token: " + str5 + " responseCode: " + (apiResponse != null ? apiResponse.getResponseCode() : null));
        return apiResponse;
    }
}
