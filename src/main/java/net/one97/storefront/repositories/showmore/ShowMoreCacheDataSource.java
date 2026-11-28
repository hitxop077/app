package net.one97.storefront.repositories.showmore;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.model.NetworkCustomError;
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
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.client.internal.SFContainerCacheManager;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.network.Resource;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ&\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f0\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/repositories/showmore/ShowMoreCacheDataSource;", "Lnet/one97/storefront/repositories/showmore/BaseShowMoreDataSource;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "url", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "getNetworkCacheData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/storefront/network/Resource;", "getHomeResponse", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShowMoreCacheDataSource extends BaseShowMoreDataSource {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: net.one97.storefront.repositories.showmore.ShowMoreCacheDataSource$getHomeResponse$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.repositories.showmore.ShowMoreCacheDataSource", f = "ShowMoreCacheDataSource.kt", i = {0, 0, 0}, l = {24}, m = "getHomeResponse", n = {"liveData", "reqType", "$this$getHomeResponse_u24lambda_u240"}, s = {"L$0", "L$1", "L$2"})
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
            return ShowMoreCacheDataSource.this.getHomeResponse(null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.repositories.showmore.ShowMoreCacheDataSource$getNetworkCacheData$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lnet/one97/storefront/view/viewmodel/HomeResponse;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.repositories.showmore.ShowMoreCacheDataSource$getNetworkCacheData$2", f = "ShowMoreCacheDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super HomeResponse>, Object> {
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ ShowMoreCacheDataSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, ShowMoreCacheDataSource showMoreCacheDataSource, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = showMoreCacheDataSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$url, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (TextUtils.isEmpty(this.$url)) {
                return null;
            }
            return new SFContainerCacheManager().getStoreFrontCacheResponse(this.this$0.getContext(), this.$url);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super HomeResponse> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowMoreCacheDataSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getNetworkCacheData(String str, Continuation<? super HomeResponse> continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AnonymousClass2(str, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // net.one97.storefront.repositories.showmore.IShowMoreDataSource
    public Object getHomeResponse(String str, Continuation<? super ZKBAd> continuation) {
        AnonymousClass1 anonymousClass1;
        RequestType requestType;
        AfGFIA afGFIA;
        HomeResponse homeResponse;
        ShowMoreCacheDataSource showMoreCacheDataSource;
        RequestType requestType2;
        Resource<HomeResponse> resourceHandleErrorResponse$storefront_release;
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
            requestType = RequestType.NETWORKCACHE;
            if (str != null) {
                anonymousClass1.L$0 = afGFIA2;
                anonymousClass1.L$1 = requestType;
                anonymousClass1.L$2 = this;
                anonymousClass1.label = 1;
                Object networkCacheData = getNetworkCacheData(str, anonymousClass1);
                if (networkCacheData == coroutine_suspended) {
                    return coroutine_suspended;
                }
                afGFIA = afGFIA2;
                requestType2 = requestType;
                obj = networkCacheData;
                showMoreCacheDataSource = this;
            } else {
                afGFIA = afGFIA2;
                homeResponse = null;
                showMoreCacheDataSource = this;
            }
            if (homeResponse != null) {
                resourceHandleErrorResponse$storefront_release = showMoreCacheDataSource.handleSuccessResponse$storefront_release(requestType, homeResponse);
            } else {
                resourceHandleErrorResponse$storefront_release = showMoreCacheDataSource.handleErrorResponse$storefront_release(requestType, showMoreCacheDataSource.constructCustomError$storefront_release(NetworkCustomError.ErrorType.InvalidArgumentError, 5001));
            }
            afGFIA.postValue(resourceHandleErrorResponse$storefront_release);
            return afGFIA;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        showMoreCacheDataSource = (ShowMoreCacheDataSource) anonymousClass1.L$2;
        requestType2 = (RequestType) anonymousClass1.L$1;
        afGFIA = (AfGFIA) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        homeResponse = (HomeResponse) obj;
        requestType = requestType2;
        if (homeResponse != null) {
            resourceHandleErrorResponse$storefront_release = showMoreCacheDataSource.handleSuccessResponse$storefront_release(requestType, homeResponse);
        } else {
            resourceHandleErrorResponse$storefront_release = showMoreCacheDataSource.handleErrorResponse$storefront_release(requestType, showMoreCacheDataSource.constructCustomError$storefront_release(NetworkCustomError.ErrorType.InvalidArgumentError, 5001));
        }
        afGFIA.postValue(resourceHandleErrorResponse$storefront_release);
        return afGFIA;
    }
}
