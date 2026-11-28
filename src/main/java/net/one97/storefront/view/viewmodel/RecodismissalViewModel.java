package net.one97.storefront.view.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import easypay.manager.Constants;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.reco.DismissRecoAction;
import net.one97.storefront.modal.reco.RecoDismissModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.repositories.RecoDismissalRepository;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.RecoUtilsKt;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ValidateViewResponse;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0006*\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000fJ\u001d\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u0019j\b\u0012\u0004\u0012\u00020\u0010`\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R5\u0010-\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014 ,*\t\u0018\u00010&¢\u0006\u0002\b+0&¢\u0006\u0002\b+0*0)8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010(R5\u00102\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014 ,*\t\u0018\u00010\f¢\u0006\u0002\b+0\f¢\u0006\u0002\b+0*0)8\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00120%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010(R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u00120%8\u0006¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b6\u00107R\u001c\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010(R\u001f\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%8\u0006¢\u0006\f\n\u0004\b9\u0010(\u001a\u0004\b:\u00107¨\u0006;"}, d2 = {"Lnet/one97/storefront/view/viewmodel/RecodismissalViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "url", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "", "fireDeeplink", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "dismissReco", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "Lnet/one97/storefront/modal/reco/DismissRecoAction;", "it", "", "pos", "onDismissActionClicked", "(Lnet/one97/storefront/modal/reco/DismissRecoAction;ILnet/one97/storefront/modal/sfcommon/Item;)V", "apiUrl", "(Lnet/one97/storefront/modal/reco/DismissRecoAction;)Ljava/lang/String;", "setCurrentItem", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getDismissActions", "()Ljava/util/ArrayList;", "Lnet/one97/storefront/repositories/RecoDismissalRepository;", "recoDismissalRepository", "Lnet/one97/storefront/repositories/RecoDismissalRepository;", "currentItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "", "dismissActionList", "Ljava/util/List;", "Landroidx/lifecycle/AfGFIA;", "", "_closeBottomSheet", "Landroidx/lifecycle/AfGFIA;", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/storefront/view/viewmodel/Event;", "Lkotlin/jvm/JvmSuppressWildcards;", "kotlin.jvm.PlatformType", "closeBottomSheet", "Landroidx/lifecycle/ZKBAd;", "getCloseBottomSheet", "()Landroidx/lifecycle/ZKBAd;", "_fireDeepLink", "fireDeepLink", "getFireDeepLink", "_loadingPosition", "loadingPosition", "getLoadingPosition", "()Landroidx/lifecycle/AfGFIA;", "_apiResult", "apiResult", "getApiResult", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecodismissalViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final AfGFIA _apiResult;
    private final AfGFIA _closeBottomSheet;
    private final AfGFIA _fireDeepLink;
    private final AfGFIA _loadingPosition;
    private final AfGFIA apiResult;
    private final ZKBAd closeBottomSheet;
    private Item currentItem;
    private List<DismissRecoAction> dismissActionList;
    private final ZKBAd fireDeepLink;
    private final AfGFIA loadingPosition;
    private RecoDismissalRepository recoDismissalRepository;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewmodel.RecodismissalViewModel$dismissReco$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewmodel.RecodismissalViewModel$dismissReco$1", f = "RecodismissalViewModel.kt", i = {}, l = {Constants.ACTION_UID_VIEWER}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ SFCacheItem $sfCacheItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SFCacheItem sFCacheItem, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sfCacheItem = sFCacheItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$sfCacheItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                SFCacheOperation sFCacheOperation = SFCacheOperation.DELETE;
                SFCacheItem sFCacheItem = this.$sfCacheItem;
                this.label = 1;
                if (companion.update(sFCacheOperation, sFCacheItem, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecodismissalViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.recoDismissalRepository = new RecoDismissalRepository(application);
        AfGFIA afGFIA = new AfGFIA();
        this._closeBottomSheet = afGFIA;
        this.closeBottomSheet = EventKt.event(afGFIA);
        AfGFIA afGFIA2 = new AfGFIA();
        this._fireDeepLink = afGFIA2;
        this.fireDeepLink = EventKt.event(afGFIA2);
        AfGFIA afGFIA3 = new AfGFIA(-1);
        this._loadingPosition = afGFIA3;
        this.loadingPosition = afGFIA3;
        AfGFIA afGFIA4 = new AfGFIA();
        this._apiResult = afGFIA4;
        this.apiResult = afGFIA4;
    }

    private final void fireDeeplink(String url, String urlType) {
        Item item = new Item();
        item.setUrl(url);
        item.setUrlType(urlType);
        this._fireDeepLink.setValue(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDismissActionClicked$lambda$2$lambda$0(RecodismissalViewModel recodismissalViewModel, DismissRecoAction dismissRecoAction) {
        Item item = recodismissalViewModel.currentItem;
        if (item == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentItem");
            item = null;
        }
        recodismissalViewModel.dismissReco(item);
        AfGFIA afGFIA = recodismissalViewModel._apiResult;
        Boolean bool = Boolean.TRUE;
        afGFIA.postValue(bool);
        recodismissalViewModel._loadingPosition.postValue(-1);
        if (!StringUtils.isEmpty(dismissRecoAction.getUrl()) && !StringUtils.isEmpty(dismissRecoAction.getUrltype())) {
            String url = dismissRecoAction.getUrl();
            Intrinsics.checkNotNull(url);
            String urltype = dismissRecoAction.getUrltype();
            Intrinsics.checkNotNull(urltype);
            recodismissalViewModel.fireDeeplink(url, urltype);
        }
        recodismissalViewModel._closeBottomSheet.setValue(bool);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDismissActionClicked$lambda$2$lambda$1(RecodismissalViewModel recodismissalViewModel, DismissRecoAction dismissRecoAction, int i10, Item item, String str) {
        recodismissalViewModel._apiResult.postValue(Boolean.FALSE);
        recodismissalViewModel._loadingPosition.postValue(-1);
        RecoUtils.INSTANCE.fireCustomActionEvent(SFConstants.MENU_OPTION_API_FAILED, dismissRecoAction.getLabel(), String.valueOf(i10), item, str);
        return Unit.INSTANCE;
    }

    public final String apiUrl(DismissRecoAction dismissRecoAction) {
        Intrinsics.checkNotNullParameter(dismissRecoAction, "<this>");
        if (StringUtils.isEmpty(dismissRecoAction.getApi())) {
            return null;
        }
        return dismissRecoAction.getApi();
    }

    public final AfGFIA getApiResult() {
        return this.apiResult;
    }

    public final ZKBAd getCloseBottomSheet() {
        return this.closeBottomSheet;
    }

    public final ArrayList<DismissRecoAction> getDismissActions() {
        List<DismissRecoAction> list = this.dismissActionList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissActionList");
            list = null;
        }
        ArrayList<DismissRecoAction> arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList<>() : arrayList;
    }

    public final ZKBAd getFireDeepLink() {
        return this.fireDeepLink;
    }

    public final AfGFIA getLoadingPosition() {
        return this.loadingPosition;
    }

    public final void onDismissActionClicked(final DismissRecoAction it2, final int pos, final Item item) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Intrinsics.checkNotNullParameter(item, "item");
        this._loadingPosition.setValue(Integer.valueOf(pos));
        Item item2 = null;
        this._apiResult.setValue(null);
        RecoUtils.Companion.fireCustomActionEvent$default(RecoUtils.INSTANCE, SFConstants.MENU_OPTION_CLICKED, it2.getLabel(), String.valueOf(pos), item, null, 16, null);
        final String strApiUrl = apiUrl(it2);
        if (strApiUrl != null) {
            this.recoDismissalRepository.dismissRecoApi(strApiUrl, new Function0() { // from class: net.one97.storefront.view.viewmodel.N1vNRFSd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RecodismissalViewModel.onDismissActionClicked$lambda$2$lambda$0(this.njNibPNp, it2);
                }
            }, new Function0() { // from class: net.one97.storefront.view.viewmodel.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RecodismissalViewModel.onDismissActionClicked$lambda$2$lambda$1(this.njNibPNp, it2, pos, item, strApiUrl);
                }
            });
            return;
        }
        Item item3 = this.currentItem;
        if (item3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentItem");
        } else {
            item2 = item3;
        }
        dismissReco(item2);
        if (!StringUtils.isEmpty(it2.getUrl()) && !StringUtils.isEmpty(it2.getUrltype())) {
            String url = it2.getUrl();
            Intrinsics.checkNotNull(url);
            String urltype = it2.getUrltype();
            Intrinsics.checkNotNull(urltype);
            fireDeeplink(url, urltype);
        }
        this._closeBottomSheet.setValue(Boolean.TRUE);
    }

    public final void setCurrentItem(Item item) {
        Item item2;
        Intrinsics.checkNotNullParameter(item, "item");
        this.currentItem = item;
        this.dismissActionList = new ArrayList();
        RecoUtils.Companion companion = RecoUtils.INSTANCE;
        Item item3 = this.currentItem;
        if (item3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentItem");
            item2 = null;
        } else {
            item2 = item3;
        }
        RecoUtils.Companion.fireCustomActionEvent$default(companion, SFConstants.DISMISS_ACTION_SHEET_OPENDED, null, null, item2, null, 16, null);
        Item item4 = this.currentItem;
        if (item4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentItem");
            item4 = null;
        }
        if (item4.getDismissActions() != null) {
            Item item5 = this.currentItem;
            if (item5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentItem");
                item5 = null;
            }
            List<DismissRecoAction> dismissActions = item5.getDismissActions();
            Intrinsics.checkNotNullExpressionValue(dismissActions, "getDismissActions(...)");
            if (dismissActions.isEmpty()) {
                return;
            }
            Item item6 = this.currentItem;
            if (item6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentItem");
                item6 = null;
            }
            for (DismissRecoAction dismissRecoAction : item6.getDismissActions()) {
                List<DismissRecoAction> list = this.dismissActionList;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dismissActionList");
                    list = null;
                }
                Intrinsics.checkNotNull(dismissRecoAction);
                list.add(dismissRecoAction);
                List<DismissRecoAction> list2 = this.dismissActionList;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dismissActionList");
                    list2 = null;
                }
                if (list2.size() == 4) {
                    return;
                }
            }
        }
    }

    private final void dismissReco(Item item) {
        String str;
        if (!Intrinsics.areEqual(item.getmReason(), cGjUweLtXwkulA.yZqSTnckdb)) {
            String strUniqueId = RecoUtilsKt.uniqueId(item);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long RECO_DISMISSAL_RANGE = SFConstants.RECO_DISMISSAL_RANGE;
            Intrinsics.checkNotNullExpressionValue(RECO_DISMISSAL_RANGE, "RECO_DISMISSAL_RANGE");
            ValidateViewResponse.addToRecoList(new RecoDismissModel(strUniqueId, jCurrentTimeMillis + RECO_DISMISSAL_RANGE.longValue()));
            return;
        }
        String strUniqueId2 = RecoUtilsKt.uniqueId(item);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Long CACHE_ITEM_DISMISSAL_RANGE = SFConstants.CACHE_ITEM_DISMISSAL_RANGE;
        Intrinsics.checkNotNullExpressionValue(CACHE_ITEM_DISMISSAL_RANGE, "CACHE_ITEM_DISMISSAL_RANGE");
        ValidateViewResponse.addToRecoList(new RecoDismissModel(strUniqueId2, jCurrentTimeMillis2 + CACHE_ITEM_DISMISSAL_RANGE.longValue()));
        Object obj = item.getStateMap().get(SFConstants.ORIGINAL_PAGE_ID);
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AnonymousClass1(new SFCacheItem(item, str, 0), null), 3, null);
    }
}
