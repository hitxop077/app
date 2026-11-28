package net.one97.paytm.flyout.viewmodel;

import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0016\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutChildViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/flyout/repository/MY3jR;", "repository", "<init>", "(Lnet/one97/paytm/flyout/repository/MY3jR;)V", "Lnet/one97/storefront/client/SFContainer;", "sfManagerService", "", "q621agW", "(Lnet/one97/storefront/client/SFContainer;)V", "", "url", "wsnPLH", "(Ljava/lang/String;Lnet/one97/storefront/client/SFContainer;)V", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "response", "i8UtiT", "(Ljava/lang/String;Lnet/one97/storefront/view/viewmodel/HomeResponse;)V", "mdZSo", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "pRC4y", "(Lnet/one97/storefront/modal/sfcommon/View;)Lnet/one97/storefront/modal/sfcommon/View;", "ueK9oLv", "(Lnet/one97/storefront/client/SFContainer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "njNibPNp", "Lnet/one97/paytm/flyout/repository/MY3jR;", "n40GqHTQ", "()Lnet/one97/paytm/flyout/repository/MY3jR;", "vo5p9AUA", "Ljava/lang/String;", "vY04b", "()Ljava/lang/String;", "setStorefrontUiType", "(Ljava/lang/String;)V", "storefrontUiType", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeftFlyoutChildViewModel extends Q5YIo {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.flyout.repository.MY3jR repository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String storefrontUiType;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AbstractCoroutineContextElement implements QChIE25g {
        public AAnYcst(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getMessage();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ SFContainer $sfManagerService;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(SFContainer sFContainer, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$sfManagerService = sFContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$sfManagerService, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFContainer.DefaultImpls.getStoreFrontReponse$default(this.$sfManagerService, null, (QLaNltKD) this.L$0, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ SFContainer $sfManagerService;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(SFContainer sFContainer, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$sfManagerService = sFContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LeftFlyoutChildViewModel.this.new MY3jR(this.$sfManagerService, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LeftFlyoutChildViewModel leftFlyoutChildViewModel = LeftFlyoutChildViewModel.this;
                SFContainer sFContainer = this.$sfManagerService;
                this.label = 1;
                if (leftFlyoutChildViewModel.ueK9oLv(sFContainer, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ SFContainer $sfManagerService;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, SFContainer sFContainer, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$sfManagerService = sFContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LeftFlyoutChildViewModel.this.new RFQ3AA8(this.$url, this.$sfManagerService, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.flyout.repository.MY3jR repository = LeftFlyoutChildViewModel.this.getRepository();
                String str = this.$url;
                SFContainer sFContainer = this.$sfManagerService;
                String storefrontUiType = LeftFlyoutChildViewModel.this.getStorefrontUiType();
                this.label = 1;
                if (repository.zDWsfFRp(str, sFContainer, storefrontUiType, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LeftFlyoutChildViewModel(net.one97.paytm.flyout.repository.MY3jR repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.storefrontUiType = "v2";
    }

    public final void i8UtiT(String url, HomeResponse response) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.repository.osx7Pl0E(url, response, this.storefrontUiType);
    }

    public final void mdZSo(SFContainer sfManagerService) {
        Intrinsics.checkNotNullParameter(sfManagerService, "sfManagerService");
        SFContainer.DefaultImpls.refreshStorefront$default(sfManagerService, null, "refreshable", null, null, 13, null);
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final net.one97.paytm.flyout.repository.MY3jR getRepository() {
        return this.repository;
    }

    public final View pRC4y(View view) {
        View view2 = new View();
        if ((view != null ? view.getmViewItems() : null) != null && view.getmViewItems().size() > 0) {
            ArrayList arrayList = new ArrayList();
            int size = view.getmViewItems().size();
            for (int i10 = 0; i10 < size; i10++) {
                Item item = view.getmViewItems().get(i10);
                Intrinsics.checkNotNullExpressionValue(item, "get(...)");
                Item item2 = item;
                item2.setParentType(view.getViewItemsType());
                arrayList.add(item2);
            }
            view2.mItems = arrayList;
            view2.setType(view.getViewItemsType());
            view2.setId(view.getViewItemViewId());
            view2.setAdRequestId(view.getAdRequestId());
            Properties properties = new Properties(new SFJsonObject());
            properties.setCustomType("security_shield");
            view2.setProperties(properties);
            String storefrontUiType = view.getStorefrontUiType();
            if (storefrontUiType == null) {
                storefrontUiType = "v1";
            }
            view2.setStorefrontUiType(storefrontUiType);
        }
        return view2;
    }

    public final void q621agW(SFContainer sfManagerService) {
        Intrinsics.checkNotNullParameter(sfManagerService, "sfManagerService");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(sfManagerService, null), 3, null);
    }

    public final Object ueK9oLv(SFContainer sFContainer, Continuation continuation) {
        Object objDUI84 = HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eszJ2B0a(), new LNd998w(sFContainer, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public final void wsnPLH(String url, SFContainer sfManagerService) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sfManagerService, "sfManagerService");
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), new AAnYcst(QChIE25g.mK94T), null, new RFQ3AA8(url, sfManagerService, null), 2, null);
    }
}
