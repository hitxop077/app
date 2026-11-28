package net.one97.storefront.repositories.showmore;

import Ac.HicDZW;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.client.internal.SFContainerCacheManager;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.NetworkManagerUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ShowMoreUtils;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\bH\u0082@¢\u0006\u0004\b\t\u0010\nJZ\u0010\u0013\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnet/one97/storefront/repositories/showmore/ShowMoreNetworkDataSource;", "Lnet/one97/storefront/repositories/showmore/BaseShowMoreDataSource;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getHeaders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "headers", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/storefront/network/Resource;", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "liveData", "Lcom/paytm/network/CJRCommonNetworkCall;", "kotlin.jvm.PlatformType", "hitApi", "(Ljava/lang/String;Ljava/util/HashMap;Landroidx/lifecycle/AfGFIA;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/ZKBAd;", "getHomeResponse", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShowMoreNetworkDataSource extends BaseShowMoreDataSource {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: net.one97.storefront.repositories.showmore.ShowMoreNetworkDataSource$getHeaders$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/HashMap;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.repositories.showmore.ShowMoreNetworkDataSource$getHeaders$2", f = "ShowMoreNetworkDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super HashMap<String, String>>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShowMoreNetworkDataSource.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HashMap map = new HashMap();
            ShowMoreNetworkDataSource showMoreNetworkDataSource = ShowMoreNetworkDataSource.this;
            String strGOqrBax = LNd998w.gOqrBax(showMoreNetworkDataSource.getContext());
            String sSOToken = SFArtifact.getInstance().getCommunicationListener().getSSOToken(showMoreNetworkDataSource.getContext());
            if (!TextUtils.isEmpty(strGOqrBax) && LNd998w.iQPti(showMoreNetworkDataSource.getContext())) {
                map.put("user_id", strGOqrBax);
            }
            if (!TextUtils.isEmpty(sSOToken)) {
                map.put("sso_token", sSOToken);
            }
            map.put("Content-Type", "application/json");
            return map;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super HashMap<String, String>> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.repositories.showmore.ShowMoreNetworkDataSource$getHomeResponse$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.repositories.showmore.ShowMoreNetworkDataSource", f = "ShowMoreNetworkDataSource.kt", i = {0, 1}, l = {38, 38}, m = "getHomeResponse", n = {"liveData", "liveData"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShowMoreNetworkDataSource.this.getHomeResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.repositories.showmore.ShowMoreNetworkDataSource$hitApi$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/network/CJRCommonNetworkCall;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/network/CJRCommonNetworkCall;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.repositories.showmore.ShowMoreNetworkDataSource$hitApi$2", f = "ShowMoreNetworkDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27612 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super CJRCommonNetworkCall>, Object> {
        final /* synthetic */ HashMap<String, String> $headers;
        final /* synthetic */ AfGFIA $liveData;
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ ShowMoreNetworkDataSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27612(String str, ShowMoreNetworkDataSource showMoreNetworkDataSource, HashMap<String, String> map, AfGFIA afGFIA, Continuation<? super C27612> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = showMoreNetworkDataSource;
            this.$headers = map;
            this.$liveData = afGFIA;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27612(this.$url, this.this$0, this.$headers, this.$liveData, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v18 */
        /* JADX WARN: Type inference failed for: r15v2 */
        /* JADX WARN: Type inference failed for: r15v3, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r15v4, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final RequestType requestType = RequestType.REFRESH;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String str = this.$url;
            ?? ValidateAndModifyUrlForHttp3$default = str != null ? SFUtils.validateAndModifyUrlForHttp3$default(SFUtils.INSTANCE, str, null, null, null, 14, null) : 0;
            objectRef.element = ValidateAndModifyUrlForHttp3$default;
            objectRef.element = UrlUtils.appendUserStage(ValidateAndModifyUrlForHttp3$default, this.this$0.getContext());
            CJRCommonNetworkCallBuilder forceReceiveUiThread = NetworkManagerUtil.getNetworkBuilder().setContext(this.this$0.getContext()).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(this.this$0.getContext().getClass().getSimpleName()).setUrl((String) objectRef.element).setRequestHeaders(this.$headers).setModel(new StringResponseModel()).setForceReceiveUiThread(false);
            final String str2 = this.$url;
            final AfGFIA afGFIA = this.$liveData;
            final ShowMoreNetworkDataSource showMoreNetworkDataSource = this.this$0;
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = forceReceiveUiThread.setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.storefront.repositories.showmore.ShowMoreNetworkDataSource$hitApi$2$networkCallBuilder$1
                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void handleErrorCode(int p10, IJRPaytmDataModel response, NetworkCustomError p11) {
                    ShowMoreUtils.INSTANCE.d("Got show more error with url -> " + str2, true);
                    afGFIA.postValue(showMoreNetworkDataSource.handleErrorResponse$storefront_release(requestType, p11));
                }

                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void onApiSuccess(IJRPaytmDataModel response) {
                    ShowMoreUtils showMoreUtils = ShowMoreUtils.INSTANCE;
                    showMoreUtils.d("Got showmore onsuccess with url -> " + str2, true);
                    if (response instanceof StringResponseModel) {
                        HomeResponse parsedResponse = HomeUtils.INSTANCE.getParsedResponse(response);
                        if (parsedResponse != null) {
                            showMoreUtils.d("Got showmore parsing successs with url -> " + str2, true);
                            afGFIA.postValue(showMoreNetworkDataSource.handleSuccessResponse$storefront_release(requestType, parsedResponse));
                            new SFContainerCacheManager().writeStoreFrontCacheResponse(showMoreNetworkDataSource.getContext(), parsedResponse, objectRef.element);
                            return;
                        }
                        showMoreUtils.d("Got showmore parsing error with url -> " + str2, true);
                        AfGFIA afGFIA2 = afGFIA;
                        ShowMoreNetworkDataSource showMoreNetworkDataSource2 = showMoreNetworkDataSource;
                        afGFIA2.postValue(showMoreNetworkDataSource2.handleErrorResponse$storefront_release(requestType, showMoreNetworkDataSource2.constructCustomError$storefront_release(NetworkCustomError.ErrorType.ParsingError, 5000)));
                    }
                }
            }).build();
            String str3 = this.$url;
            cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
            ShowMoreUtils.INSTANCE.d("Hitting ShowMore api with url -> " + str3, true);
            cJRCommonNetworkCallBuild.performNetworkRequest();
            try {
                String queryParameter = Uri.parse((String) objectRef.element).getQueryParameter(SFConstants.USER_STAGE);
                if (queryParameter != null) {
                    GaHandler.getInstance().sendUserStageSentEvent(GAUtil.EVENT_ACTION_USER_STAGE_SENT, queryParameter);
                    return cJRCommonNetworkCallBuild;
                }
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
            }
            return cJRCommonNetworkCallBuild;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super CJRCommonNetworkCall> continuation) {
            return ((C27612) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowMoreNetworkDataSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getHeaders(Continuation<? super HashMap<String, String>> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object hitApi(String str, HashMap<String, String> map, AfGFIA afGFIA, Continuation<? super CJRCommonNetworkCall> continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.eszJ2B0a(), new C27612(str, this, map, afGFIA, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // net.one97.storefront.repositories.showmore.IShowMoreDataSource
    public Object getHomeResponse(String str, Continuation<? super ZKBAd> continuation) {
        AnonymousClass1 anonymousClass1;
        AfGFIA afGFIA;
        ShowMoreNetworkDataSource showMoreNetworkDataSource;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AfGFIA afGFIA2 = new AfGFIA();
            anonymousClass1.L$0 = afGFIA2;
            anonymousClass1.L$1 = this;
            anonymousClass1.L$2 = str;
            anonymousClass1.label = 1;
            Object headers = getHeaders(anonymousClass1);
            if (headers != coroutine_suspended) {
                afGFIA = afGFIA2;
                obj = headers;
                showMoreNetworkDataSource = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AfGFIA afGFIA3 = (AfGFIA) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            return afGFIA3;
        }
        str = (String) anonymousClass1.L$2;
        showMoreNetworkDataSource = (ShowMoreNetworkDataSource) anonymousClass1.L$1;
        afGFIA = (AfGFIA) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        anonymousClass1.L$0 = afGFIA;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 2;
        return showMoreNetworkDataSource.hitApi(str, (HashMap) obj, afGFIA, anonymousClass1) == coroutine_suspended ? coroutine_suspended : afGFIA;
    }
}
