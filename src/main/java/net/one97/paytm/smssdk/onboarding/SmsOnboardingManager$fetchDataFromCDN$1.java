package net.one97.paytm.smssdk.onboarding;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import p482pn.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SmsOnboardingManager$fetchDataFromCDN$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmsOnboardingManager$fetchDataFromCDN$1(Context context, Continuation<? super SmsOnboardingManager$fetchDataFromCDN$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SmsOnboardingManager$fetchDataFromCDN$1 smsOnboardingManager$fetchDataFromCDN$1 = new SmsOnboardingManager$fetchDataFromCDN$1(this.$context, continuation);
        smsOnboardingManager$fetchDataFromCDN$1.L$0 = obj;
        return smsOnboardingManager$fetchDataFromCDN$1;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.HashMap] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            final JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new HashMap();
            CJRCommonNetworkCall cJRCommonNetworkCallDUI84 = net.one97.paytm.smssdk.MY3jR.eszJ2B0a.dUI84(this.$context, new PaytmCommonApiListener() { // from class: net.one97.paytm.smssdk.onboarding.SmsOnboardingManager$fetchDataFromCDN$1.1
                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void handleErrorCode(int i11, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                    jmXmcSi.eLbhX59K(objectRef.element);
                }

                /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                    if (iJRPaytmDataModel instanceof VVpVRy) {
                        objectRef.element = new Gson().fromJson(((VVpVRy) iJRPaytmDataModel).getSenderIfscMapList().toString(), new TypeToken<HashMap<String, String>>() { // from class: net.one97.paytm.smssdk.onboarding.SmsOnboardingManager$fetchDataFromCDN$1$1$onApiSuccess$1
                        }.getType());
                        jmXmcSi.eLbhX59K(objectRef.element);
                        T t10 = objectRef.element;
                        System.currentTimeMillis();
                        Objects.toString(t10);
                    }
                }
            });
            if (cJRCommonNetworkCallDUI84 != null) {
                cJRCommonNetworkCallDUI84.performNetworkRequest();
            }
            this.label = 1;
            if (O5Z56VT6.eLbhX59K(jmXmcSi, null, this, 1, null) == coroutine_suspended) {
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
    public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
        return ((SmsOnboardingManager$fetchDataFromCDN$1) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
