package net.one97.paytm.home.threePWebView.repository;

import Id.DealResponse;
import android.content.Context;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.common.entity.shopping.CJRLifafa;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.utils.SFGsonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final ItX6BnZf aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a = "DealRepository";
    public final String ivfTYNl;
    public final CWlPQz9u oZ7qYn;
    public final String osx7Pl0E;
    public final QLaNltKD qLLw0g;
    public final ItX6BnZf rjljd6i;
    public final String zDWsfFRp;
    public final CWlPQz9u zPJpxWz;

    /* JADX INFO: renamed from: net.one97.paytm.home.threePWebView.repository.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1631MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Function1 vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.home.threePWebView.repository.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1632MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1<Boolean, Unit> $callback;
            final /* synthetic */ IJRPaytmDataModel $response;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C1632MY3jR(IJRPaytmDataModel iJRPaytmDataModel, MY3jR mY3jR, Function1<? super Boolean, Unit> function1, Continuation<? super C1632MY3jR> continuation) {
                super(2, continuation);
                this.$response = iJRPaytmDataModel;
                this.this$0 = mY3jR;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1632MY3jR(this.$response, this.this$0, this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C1632MY3jR c1632MY3jR;
                Exception exc;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
                        String rawResponse = ((StringResponseModel) this.$response).getRawResponse();
                        this.label = 1;
                        c1632MY3jR = this;
                        try {
                            obj = SFGsonUtils.getPojoFromJson$default(sFGsonUtils, rawResponse, DealResponse.class, false, c1632MY3jR, 4, null);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            exc = e;
                            String unused = c1632MY3jR.this$0.eszJ2B0a;
                            exc.getMessage();
                            c1632MY3jR.this$0.rjljd6i.setValue(exc.getMessage());
                            c1632MY3jR.$callback.invoke(Boxing.boxBoolean(false));
                        }
                    } catch (Exception e11) {
                        e = e11;
                        c1632MY3jR = this;
                        exc = e;
                        String unused2 = c1632MY3jR.this$0.eszJ2B0a;
                        exc.getMessage();
                        c1632MY3jR.this$0.rjljd6i.setValue(exc.getMessage());
                        c1632MY3jR.$callback.invoke(Boxing.boxBoolean(false));
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        ResultKt.throwOnFailure(obj);
                        c1632MY3jR = this;
                    } catch (Exception e12) {
                        exc = e12;
                        c1632MY3jR = this;
                        String unused3 = c1632MY3jR.this$0.eszJ2B0a;
                        exc.getMessage();
                        c1632MY3jR.this$0.rjljd6i.setValue(exc.getMessage());
                        c1632MY3jR.$callback.invoke(Boxing.boxBoolean(false));
                    }
                }
                c1632MY3jR.this$0.aXYSYCVY.setValue((DealResponse) obj);
                c1632MY3jR.$callback.invoke(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1632MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C1631MY3jR(Function1 function1) {
            this.vo5p9AUA = function1;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String unused = MY3jR.this.eszJ2B0a;
            if (networkCustomError != null) {
                networkCustomError.getMessage();
            }
            MY3jR.this.rjljd6i.setValue(networkCustomError != null ? networkCustomError.getMessage() : null);
            this.vo5p9AUA.invoke(Boolean.FALSE);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            try {
                if (iJRPaytmDataModel instanceof StringResponseModel) {
                    Lx1jI.zDWsfFRp(MY3jR.this.qLLw0g, null, null, new C1632MY3jR(iJRPaytmDataModel, MY3jR.this, this.vo5p9AUA, null), 3, null);
                }
            } catch (Exception e10) {
                String unused = MY3jR.this.eszJ2B0a;
                e10.getMessage();
                MY3jR.this.rjljd6i.setValue(e10.getMessage());
                this.vo5p9AUA.invoke(Boolean.FALSE);
            }
        }
    }

    public MY3jR() {
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(null);
        this.aXYSYCVY = itX6BnZfEszJ2B0a;
        this.eLbhX59K = "voucher_detail_api";
        this.zDWsfFRp = "https://paytm.com/api/voucher-disc/v1/voucherdetail";
        this.ivfTYNl = "id";
        this.osx7Pl0E = "type";
        this.dUI84 = CJRLifafa.LIFAFA_TYPE_DEAL;
        this.oZ7qYn = itX6BnZfEszJ2B0a;
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(null);
        this.rjljd6i = itX6BnZfEszJ2B0a2;
        this.zPJpxWz = itX6BnZfEszJ2B0a2;
        this.qLLw0g = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
    }

    public final CWlPQz9u osx7Pl0E() {
        return this.oZ7qYn;
    }

    public final void ivfTYNl(String str, String str2, String str3, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(this.eLbhX59K, this.zDWsfFRp);
        Context context = SFArtifact.getInstance().getContext();
        if (context == null) {
            callback.invoke(Boolean.FALSE);
            return;
        }
        HashMap map = new HashMap();
        String str4 = lLImZ.YNn;
        if (str2 == null) {
            str2 = str4;
        }
        map.put("sso_token", str2);
        map.put(lkIInf.IkLOJcjzZfWd, "application/json");
        HashMap map2 = new HashMap();
        String str5 = this.ivfTYNl;
        if (str == null) {
            str = str4;
        }
        map2.put(str5, str);
        map2.put(this.osx7Pl0E, this.dUI84);
        map.toString();
        map2.toString();
        CJRCommonNetworkCallBuilder userFacing = new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setType(CJRCommonNetworkCall.MethodType.GET).setRequestHeaders(map).setRequestQueryParamsMap(map2).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT);
        if (str3 == null) {
            str3 = "/";
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = userFacing.setScreenName(str3).setUrl(strKHUok5hr).setRetryCount(3).enableRetryCount(true).setModel(new StringResponseModel()).setPaytmCommonApiListener(new C1631MY3jR(callback)).build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }
}
