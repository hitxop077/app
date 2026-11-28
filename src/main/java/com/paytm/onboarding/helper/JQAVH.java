package com.paytm.onboarding.helper;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.H8UuVVi;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH implements Lx1jI {
    public final String eszJ2B0a = "OnboardingScreen";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $activityContext;
        final /* synthetic */ HashMap<String, String> $headerMap;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ JQAVH this$0;

        /* JADX INFO: renamed from: com.paytm.onboarding.helper.JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1181MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ JmXmcSi njNibPNp;

            public C1181MY3jR(JmXmcSi jmXmcSi) {
                this.njNibPNp = jmXmcSi;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                kotlinx.coroutines.channels.Lx1jI.rjljd6i(this.njNibPNp.eLbhX59K(new VVpVRy(null, false)));
                H8UuVVi.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                try {
                    if (iJRPaytmDataModel instanceof StringResponseModel) {
                        kotlinx.coroutines.channels.Lx1jI.rjljd6i(this.njNibPNp.eLbhX59K(new VVpVRy((HomeResponse) new Gson().fromJson(((StringResponseModel) iJRPaytmDataModel).getRawResponse(), HomeResponse.class), true)));
                        H8UuVVi.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, String str, HashMap<String, String> map, JQAVH jqavh, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$activityContext = context;
            this.$url = str;
            this.$headerMap = map;
            this.this$0 = jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$activityContext, this.$url, this.$headerMap, this.this$0, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                new CJRCommonNetworkCallBuilder().setContext(this.$activityContext).setUrl(this.$url).setRequestHeaders(this.$headerMap).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setModel(new StringResponseModel()).setScreenName(this.this$0.eszJ2B0a).setPaytmCommonApiListener(new C1181MY3jR(jmXmcSi)).build().performNetworkRequest();
                Function0 function0 = new Function0() { // from class: com.paytm.onboarding.helper.HicDZW
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.paytm.onboarding.helper.Lx1jI
    public kotlinx.coroutines.flow.HicDZW eszJ2B0a(Context activityContext, String url, HashMap map) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(url, "url");
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(activityContext, url, map, this, null));
    }
}
