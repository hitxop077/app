package net.one97.storefront.view.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.EY5bX;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewDataSource;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.network.Resource;
import net.one97.storefront.network.Status;
import net.one97.storefront.repositories.showmore.IShowMoreRepository;
import net.one97.storefront.utils.RecentsManager;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R*\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R)\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000201000\n0/8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\"\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<\"\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lnet/one97/storefront/view/viewmodel/SFBrowseCategoryVM;", "Landroidx/lifecycle/AndroidViewModel;", "Lnet/one97/storefront/utils/RecentsManager;", "recentManager", "Lnet/one97/storefront/repositories/showmore/IShowMoreRepository;", "repository", "Landroid/app/Application;", "application", "<init>", "(Lnet/one97/storefront/utils/RecentsManager;Lnet/one97/storefront/repositories/showmore/IShowMoreRepository;Landroid/app/Application;)V", "Lnet/one97/storefront/network/Resource;", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "response", "", "handleResponse", "(Lnet/one97/storefront/network/Resource;)V", "renderMoreScreen", "()V", "handleSuccessResponse", "handleErrorResponse", "Lnet/one97/storefront/client/SFContainer;", "sfManager", "setSFContainer", "(Lnet/one97/storefront/client/SFContainer;)V", "getSFContainer", "()Lnet/one97/storefront/client/SFContainer;", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "data", "Lnet/one97/storefront/network/RequestType;", "requestType", "postSuccessfulResponse", "(Lnet/one97/storefront/modal/SanitizedResponseModel;Lnet/one97/storefront/network/RequestType;)V", "setPromoNameAndContainerInstanceId", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "hitAPI", "Lnet/one97/storefront/utils/RecentsManager;", "Lnet/one97/storefront/repositories/showmore/IShowMoreRepository;", "", "value", SFConstants.KEY_CATEGORY_SHOW_MORE_URL, "Ljava/lang/String;", "getShowMoreUrl", "()Ljava/lang/String;", "setShowMoreUrl", "(Ljava/lang/String;)V", "sfContainer", "Lnet/one97/storefront/client/SFContainer;", "Landroidx/lifecycle/EY5bX;", "", "Lnet/one97/storefront/modal/sfcommon/View;", "responseLiveData", "Landroidx/lifecycle/EY5bX;", "getResponseLiveData", "()Landroidx/lifecycle/EY5bX;", "Landroidx/lifecycle/ZKBAd;", "homeResponseLiveData", "Landroidx/lifecycle/ZKBAd;", "", "isFromCache", "Z", "()Z", "setFromCache", "(Z)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFBrowseCategoryVM extends AndroidViewModel {
    public static final int $stable = 8;
    private ZKBAd homeResponseLiveData;
    private boolean isFromCache;
    private final RecentsManager recentManager;
    private final IShowMoreRepository repository;
    private final EY5bX responseLiveData;
    private SFContainer sfContainer;
    private String showMoreUrl;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewmodel.SFBrowseCategoryVM$hitAPI$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewmodel.SFBrowseCategoryVM$hitAPI$1", f = "SFBrowseCategoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFBrowseCategoryVM.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFContainer sFContainer = SFBrowseCategoryVM.this.getSFContainer();
            if (sFContainer != null) {
                SFContainer.DefaultImpls.getStoreFrontReponse$default(sFContainer, null, null, 3, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.viewmodel.SFBrowseCategoryVM$renderMoreScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewmodel.SFBrowseCategoryVM$renderMoreScreen$1", f = "SFBrowseCategoryVM.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28151 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C28151(Continuation<? super C28151> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SFBrowseCategoryVM sFBrowseCategoryVM, Resource resource) {
            Intrinsics.checkNotNull(resource);
            sFBrowseCategoryVM.handleResponse(resource);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFBrowseCategoryVM.this.new C28151(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SFBrowseCategoryVM sFBrowseCategoryVM;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFBrowseCategoryVM sFBrowseCategoryVM2 = SFBrowseCategoryVM.this;
                IShowMoreRepository iShowMoreRepository = sFBrowseCategoryVM2.repository;
                String showMoreUrl = SFBrowseCategoryVM.this.getShowMoreUrl();
                this.L$0 = sFBrowseCategoryVM2;
                this.label = 1;
                Object showMoreCacheResponse = iShowMoreRepository.getShowMoreCacheResponse(showMoreUrl, this);
                if (showMoreCacheResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sFBrowseCategoryVM = sFBrowseCategoryVM2;
                obj = showMoreCacheResponse;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sFBrowseCategoryVM = (SFBrowseCategoryVM) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            sFBrowseCategoryVM.homeResponseLiveData = (ZKBAd) obj;
            EY5bX responseLiveData = SFBrowseCategoryVM.this.getResponseLiveData();
            Intrinsics.checkNotNull(responseLiveData, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<net.one97.storefront.network.Resource<kotlin.collections.List<net.one97.storefront.modal.sfcommon.View>>>");
            ZKBAd zKBAd = SFBrowseCategoryVM.this.homeResponseLiveData;
            final SFBrowseCategoryVM sFBrowseCategoryVM3 = SFBrowseCategoryVM.this;
            responseLiveData.addSource(zKBAd, new SFBrowseCategoryVM$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.storefront.view.viewmodel.W7Cnq5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SFBrowseCategoryVM.C28151.invokeSuspend$lambda$0(sFBrowseCategoryVM3, (Resource) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C28151) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFBrowseCategoryVM(RecentsManager recentManager, IShowMoreRepository repository, Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(recentManager, "recentManager");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(application, "application");
        this.recentManager = recentManager;
        this.repository = repository;
        this.showMoreUrl = "";
        this.responseLiveData = new EY5bX();
        this.homeResponseLiveData = new AfGFIA();
    }

    private final void handleErrorResponse(Resource<HomeResponse> response) {
        this.responseLiveData.setValue(new Resource.Builder().status(Status.FAIL).requestType(response.getRequestType()).error(response.getError()).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleResponse(Resource<HomeResponse> response) {
        Objects.toString(response.getStatus());
        if (response.getStatus() == Status.SUCCESS) {
            handleSuccessResponse(response);
        } else if (response.getStatus() == Status.FAIL && response.getRequestType() == RequestType.NETWORKCACHE) {
            handleErrorResponse(response);
        }
        if (response.getRequestType() == RequestType.NETWORKCACHE) {
            hitAPI();
        }
    }

    private final void handleSuccessResponse(Resource<HomeResponse> response) {
        HomeResponse data = response.getData();
        SFContainer sFContainer = getSFContainer();
        if (sFContainer != null) {
            SFContainer.DefaultImpls.getSanitizedResponse$default(sFContainer, data, response.getRequestType() == RequestType.NETWORKCACHE, null, 4, null);
        }
    }

    private final void renderMoreScreen() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new C28151(null), 3, null);
    }

    public final EY5bX getResponseLiveData() {
        return this.responseLiveData;
    }

    public final SFContainer getSFContainer() {
        SFContainer sFContainer = this.sfContainer;
        if (sFContainer == null) {
            return null;
        }
        if (sFContainer != null) {
            return sFContainer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sfContainer");
        return null;
    }

    public final String getShowMoreUrl() {
        return this.showMoreUrl;
    }

    public final void hitAPI() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: isFromCache, reason: from getter */
    public final boolean getIsFromCache() {
        return this.isFromCache;
    }

    public final void postSuccessfulResponse(SanitizedResponseModel data, RequestType requestType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.responseLiveData.setValue(new Resource.Builder().requestType(requestType).status(Status.SUCCESS).body(data.getRvWidgets()).build());
    }

    public final void setFromCache(boolean z10) {
        this.isFromCache = z10;
    }

    public final void setPromoNameAndContainerInstanceId(SanitizedResponseModel data) {
        List<View> rvWidgets;
        String containerInstanceId;
        ViewDataSource viewDataSource;
        if (data == null || (rvWidgets = data.getRvWidgets()) == null) {
            return;
        }
        for (View view : rvWidgets) {
            if (!Intrinsics.areEqual(view.getType(), ViewHolderFactory.LAYOUT_RECENTS)) {
                List<Item> items = view.getItems();
                if (items == null) {
                    items = new ArrayList<>();
                }
                for (Item item : items) {
                    item.setParentId(view.getId().toString(), view.getId());
                    item.setPromoName(SFConstants.SMART_ICON_LIST_MORE);
                    List<ViewDataSource> dataSources = view.getDataSources();
                    if (dataSources == null || (viewDataSource = (ViewDataSource) CollectionsKt.getOrNull(dataSources, 0)) == null || (containerInstanceId = viewDataSource.getContainerInstanceId()) == null) {
                        containerInstanceId = "";
                    }
                    item.setContainerinstatnceid(containerInstanceId);
                }
            }
        }
    }

    public final void setSFContainer(SFContainer sfManager) {
        Intrinsics.checkNotNullParameter(sfManager, "sfManager");
        this.sfContainer = sfManager;
    }

    public final void setShowMoreUrl(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.showMoreUrl = value;
        renderMoreScreen();
    }
}
