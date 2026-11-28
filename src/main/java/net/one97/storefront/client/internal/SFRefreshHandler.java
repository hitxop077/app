package net.one97.storefront.client.internal;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.HighOperationClassModelV2;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.network.SFDataCallbackListener;
import net.one97.storefront.network.Status;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFCacheManager;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JM\u0010\u001d\u001a\u00020\f2\"\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017`\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\f2\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u00172\b\u0010&\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010*\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lnet/one97/storefront/client/internal/SFRefreshHandler;", "", "Lnet/one97/storefront/client/internal/SFContainerImpl;", "container", "<init>", "(Lnet/one97/storefront/client/internal/SFContainerImpl;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "localRefreshPayload", "(Lnet/one97/storefront/modal/sfcommon/Item;)Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "Lnet/one97/storefront/client/SFDataObserver;", "dataObserver", "", "checkForAttachedObserver", "(Lnet/one97/storefront/client/SFDataObserver;)V", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "scope", "(Lkotlinx/coroutines/QLaNltKD;)Lkotlinx/coroutines/QLaNltKD;", "", "isPaytmDarkEnabled", "()Z", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", SFAsyncDataSourceManager.DESTINATION_HEADER, Item.KEY_TAG, "Lnet/one97/storefront/utils/RecoUtils;", "recoUtils", "refreshStorefront", "(Ljava/util/HashMap;Ljava/lang/String;Lnet/one97/storefront/utils/RecoUtils;Lkotlinx/coroutines/QLaNltKD;)V", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/View;", "Lkotlin/collections/ArrayList;", "oldResponse", "copyViewsAndStateFromDifferAdapter", "(Ljava/util/ArrayList;)V", SFConstants.PAGE_ID, "data", "refreshSfLocalWidget", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/storefront/client/internal/SFContainerImpl;", "REFRESH_TAG", "Ljava/lang/String;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFRefreshHandler {
    public static final int $stable = 8;
    private final String REFRESH_TAG;
    private final SFContainerImpl container;

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFRefreshHandler$refreshStorefront$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFRefreshHandler$refreshStorefront$1", f = "SFRefreshHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ HashMap<String, String> $header;
        final /* synthetic */ RecoUtils $recoUtils;
        final /* synthetic */ String $tag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, HashMap<String, String> map, RecoUtils recoUtils, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$tag = str;
            this.$header = map;
            this.$recoUtils = recoUtils;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFRefreshHandler.this.new AnonymousClass1(this.$tag, this.$header, this.$recoUtils, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v5, types: [T, java.lang.Object, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFContainerModel sfInitiateModel = SFRefreshHandler.this.container.getSfInitiateModel();
            final SFRefreshHandler sFRefreshHandler = SFRefreshHandler.this;
            String str = this.$tag;
            HashMap<String, String> map = this.$header;
            final RecoUtils recoUtils = this.$recoUtils;
            sFRefreshHandler.container.setAPIHitInProgress$storefront_release(true);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String verticalSFUrl = sfInitiateModel.getVerticalSFUrl();
            String storefrontUIType = sFRefreshHandler.container.getStorefrontUIType();
            if (storefrontUIType == null) {
                storefrontUIType = "v1";
            }
            objectRef.element = UrlUtils.appendDarkThemeInUrl(verticalSFUrl, storefrontUIType, sFRefreshHandler.isPaytmDarkEnabled());
            String str2 = sFRefreshHandler.REFRESH_TAG;
            if (!StringUtils.isEmpty(str)) {
                str2 = str2 + "," + str;
            }
            ?? element = UrlUtils.appendQueryParameter((String) objectRef.element, Item.KEY_TAG, str2, false);
            objectRef.element = element;
            SFUtils sFUtils = SFUtils.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            SFUtils.getStoreFrontReponse$default(sFUtils, element, map, sfInitiateModel.getVerticalId(), new SFDataCallbackListener() { // from class: net.one97.storefront.client.internal.SFRefreshHandler$refreshStorefront$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, 1, null);
                }

                private final boolean isValidItems(View newView, RecoUtils recoUtils2) {
                    if (!ViewHolderFactory.isReminderFamilyType(newView.getType())) {
                        return true;
                    }
                    List<Item> items = newView.getItems();
                    Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                    ArrayList filteredItemList$default = RecoUtils.getFilteredItemList$default(recoUtils2, (ArrayList) items, false, 2, null);
                    return !(filteredItemList$default == null || filteredItemList$default.isEmpty()) || SFCacheUtils.INSTANCE.isCacheItemAvailable(newView.getStorefrontId());
                }

                @Override // net.one97.storefront.network.SFDataCallbackListener
                public void onFailure(int errorCode, IJRPaytmDataModel dataModel, NetworkCustomError networkCustomError) {
                    SFContainerImpl.constructResponse$storefront_release$default(sFRefreshHandler.container, null, networkCustomError, Status.FAIL, RequestType.RELOAD, 1, null);
                }

                @Override // net.one97.storefront.network.SFDataCallbackListener
                public void onSuccess(Pair<? extends HomeResponse, SanitizedResponseModel> data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    sFRefreshHandler.container.logD$storefront_release("Got response after Refresh url = " + ((Object) objectRef.element));
                    try {
                        sFRefreshHandler.container.getReminderHandler().handleCTReminders(data.getFirst());
                        handleFilteredResponse(data.getFirst(), recoUtils, data.getSecond().getRvWidgets());
                    } catch (Exception e10) {
                        LogUtils.printStackTrace(e10);
                    }
                }

                /* JADX WARN: Code duplicated, block: B:105:0x0243 A[LOOP:3: B:51:0x0126->B:105:0x0243, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:151:0x0240 A[EDGE_INSN: B:151:0x0240->B:104:0x0240 BREAK  A[LOOP:3: B:51:0x0126->B:105:0x0243], SYNTHETIC] */
                private final void handleFilteredResponse(HomeResponse newHomeResponse, RecoUtils recoUtils2, List<? extends View> newList) {
                    String str3;
                    View view;
                    ArrayList<View> arrayList;
                    View view2;
                    HashMap map2;
                    int i10;
                    ArrayList arrayList2;
                    String str4;
                    List<Item> items;
                    int size;
                    List<? extends View> list = newList;
                    SanitizedResponseModel previousSanitizeModel$storefront_release = sFRefreshHandler.container.getPreviousSanitizeModel$storefront_release();
                    List<? extends View> list2 = list;
                    if (list2 == null || list2.isEmpty()) {
                        sFRefreshHandler.container.logD$storefront_release(cGjUweLtXwkulA.GjARZgyuuXh);
                        return;
                    }
                    if (previousSanitizeModel$storefront_release != null) {
                        SFRefreshHandler sFRefreshHandler2 = sFRefreshHandler;
                        List<View> rvWidgets = previousSanitizeModel$storefront_release.getRvWidgets();
                        Intrinsics.checkNotNull(rvWidgets, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.View>");
                        ArrayList<View> arrayList3 = (ArrayList) rvWidgets;
                        HashMap map3 = new HashMap();
                        HashMap map4 = new HashMap();
                        ArrayList arrayList4 = new ArrayList();
                        Iterator<View> it2 = arrayList3.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (true) {
                            str3 = "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>";
                            view = null;
                            if (!it2.hasNext()) {
                                break;
                            }
                            View next = it2.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            View view3 = next;
                            if (view3 != null && ViewHolderFactory.isReminderFamilyType(view3.getType())) {
                                List<Item> items2 = view3.getItems();
                                Intrinsics.checkNotNull(items2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                                ArrayList filteredItemList$default = RecoUtils.getFilteredItemList$default(recoUtils2, (ArrayList) items2, false, 2, null);
                                if (filteredItemList$default == null || filteredItemList$default.isEmpty()) {
                                    arrayList4.add(view3);
                                }
                            }
                            if (view3 != null && (Intrinsics.areEqual(ViewHolderFactory.JOURNEY_WIDGET, view3.getType()) || Intrinsics.areEqual(ViewHolderFactory.TYPE_JOURNEY_WIDGET_V2, view3.getType()))) {
                                HashMap<Object, Object> stateMap = view3.getStateMap();
                                SFAsyncDataSourceManager.Status status = SFAsyncDataSourceManager.Status.FAILURE;
                                if (stateMap.getOrDefault(SFConstants.CONFIG_RESPONSE_STATUS, status) == status) {
                                    view3.setExternalState(View.ExternalProcessingState.NONE);
                                    view3.setRequireExternalItems(true);
                                    view3.getStateMap().put(SFConstants.SHOW_SHIMMER, Boolean.TRUE);
                                }
                            }
                        }
                        int i11 = 2;
                        if (!arrayList4.isEmpty() && (size = arrayList4.size() - 1) >= 0) {
                            while (true) {
                                int i12 = size - 1;
                                View view4 = (View) arrayList4.get(size);
                                if (arrayList3.contains(view4)) {
                                    arrayList3.remove(view4);
                                }
                                if (i12 < 0) {
                                    break;
                                } else {
                                    size = i12;
                                }
                            }
                        }
                        int i13 = 0;
                        for (View view5 : arrayList3) {
                            int i14 = i13 + 1;
                            if (view5 != null) {
                                map3.put(view5, Integer.valueOf(i13));
                                Long id2 = view5.getId();
                                if (id2 != null) {
                                    map4.put(Long.valueOf(id2.longValue()), view5);
                                }
                            }
                            i13 = i14;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size2 = list2.size() - 1;
                        if (size2 >= 0) {
                            View view6 = null;
                            while (true) {
                                int i15 = size2 - 1;
                                View view7 = list.get(size2);
                                Integer num = (Integer) map3.get(view7);
                                if (num != null) {
                                    View viewRemove = (num.intValue() < 0 || arrayList3.size() <= num.intValue()) ? view : arrayList3.remove(num.intValue());
                                    ArrayList<View> subViews = view7.getSubViews();
                                    int size3 = subViews != null ? subViews.size() : -1;
                                    List<Item> items3 = view7.getItems();
                                    if ((items3 == null || items3.isEmpty()) && size3 <= 0) {
                                        int i16 = i11;
                                        map2 = map3;
                                        i10 = i16;
                                        arrayList2 = arrayList5;
                                        str4 = str3;
                                        if (SFUtils.isValidWidget$default(SFUtils.INSTANCE, CollectionsKt.mutableListOf(view7), map4, previousSanitizeModel$storefront_release, newHomeResponse, false, 16, null)) {
                                        }
                                    } else {
                                        int i17 = i11;
                                        map2 = map3;
                                        i10 = i17;
                                        arrayList2 = arrayList5;
                                        str4 = str3;
                                    }
                                    if (isValidItems(view7, recoUtils2)) {
                                        if (viewRemove != null) {
                                            view7.setExternalState(viewRemove.getExternalState());
                                            LogUtils.d("SFRefresh", "handleFilteredResponse :: setting external state to new view");
                                        }
                                        arrayList3.add(num.intValue(), view7);
                                    }
                                } else {
                                    int i18 = i11;
                                    map2 = map3;
                                    i10 = i18;
                                    arrayList2 = arrayList5;
                                    str4 = str3;
                                    if (ViewHolderFactory.isReminderFamilyType(view7.getType())) {
                                        List<Item> items4 = view7.getItems();
                                        if (items4 != null && !items4.isEmpty()) {
                                            List<Item> items5 = view7.getItems();
                                            Intrinsics.checkNotNull(items5, str4);
                                            ArrayList filteredItemList$default2 = RecoUtils.getFilteredItemList$default(recoUtils2, (ArrayList) items5, false, i10, null);
                                            if (filteredItemList$default2 != null && !filteredItemList$default2.isEmpty()) {
                                                arrayList = arrayList2;
                                                arrayList.add(view7);
                                            }
                                        }
                                    } else {
                                        arrayList = arrayList2;
                                        if (ViewHolderFactory.TYPE_URGENT_COMMS.equals(view7.getType()) && (items = view7.getItems()) != null && !items.isEmpty()) {
                                            List<Item> items6 = view7.getItems();
                                            Intrinsics.checkNotNull(items6, str4);
                                            ArrayList filteredItemList$default3 = RecoUtils.getFilteredItemList$default(recoUtils2, (ArrayList) items6, false, i10, null);
                                            if (filteredItemList$default3 != null && !filteredItemList$default3.isEmpty()) {
                                                view6 = view7;
                                            }
                                        }
                                    }
                                    if (i15 < 0) {
                                        break;
                                    }
                                    HashMap map5 = map2;
                                    i11 = i10;
                                    map3 = map5;
                                    str3 = str4;
                                    arrayList5 = arrayList;
                                    size2 = i15;
                                    view = null;
                                    list = newList;
                                }
                                arrayList = arrayList2;
                                if (i15 < 0) {
                                    break;
                                    break;
                                }
                                HashMap map6 = map2;
                                i11 = i10;
                                map3 = map6;
                                str3 = str4;
                                arrayList5 = arrayList;
                                size2 = i15;
                                view = null;
                                list = newList;
                            }
                            view2 = view6;
                        } else {
                            arrayList = arrayList5;
                            view2 = null;
                        }
                        for (View view8 : arrayList) {
                            arrayList3.add((view8.getProperties() == null || view8.getProperties().getReminderPosition() <= 0) ? 0 : view8.getProperties().getReminderPosition() + (-1) > arrayList3.size() ? arrayList3.size() : view8.getProperties().getReminderPosition() - 1, view8);
                        }
                        if (view2 != null) {
                            arrayList3.add((view2.getProperties() == null || view2.getProperties().getReminderPosition() <= 0) ? 0 : view2.getProperties().getReminderPosition() + (-1) > arrayList3.size() ? arrayList3.size() : view2.getProperties().getReminderPosition() - 1, view2);
                        }
                        arrayList3.size();
                        sFRefreshHandler2.copyViewsAndStateFromDifferAdapter(arrayList3);
                        sFRefreshHandler2.container.constructResponse$storefront_release(previousSanitizeModel$storefront_release, null, Status.SUCCESS, RequestType.RELOAD);
                    }
                    sFRefreshHandler.container.setAPIHitInProgress$storefront_release(false);
                }
            }, sfInitiateModel.getVerticalName(), sfInitiateModel.getClientType(), null, sFRefreshHandler.container.getPreviousSanitizeModel$storefront_release(), true, recoUtils, null, sFRefreshHandler.container.getVerticalRequestModel$storefront_release(), 1088, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SFRefreshHandler(SFContainerImpl container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
        this.REFRESH_TAG = SFContainerImpl.REFRESH_TAG;
    }

    private final void checkForAttachedObserver(SFDataObserver dataObserver) {
        if (dataObserver == null) {
            this.container.logD$storefront_release("Observer not attached for sanitization callback");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPaytmDarkEnabled() {
        return this.container.get$isDarkMode() && this.container.isHomeExperimentEnabled() && SFArtifact.getInstance().getCommunicationListener().isDarkThemeEnabled(SFArtifact.getInstance().getContext());
    }

    private final SFJsonObject localRefreshPayload(Item item) {
        SFJsonObject sFJsonObject = new SFJsonObject();
        String uniqueId = item.getUniqueId();
        if (uniqueId == null) {
            uniqueId = "";
        }
        sFJsonObject.put("unique_id", uniqueId);
        String str = item.getmSource();
        if (str == null) {
            str = "";
        }
        sFJsonObject.put("source", str);
        String dataType = item.getDataType();
        sFJsonObject.put("data_type", dataType != null ? dataType : "");
        return sFJsonObject;
    }

    private final QLaNltKD scope(QLaNltKD coroutineScope) {
        return coroutineScope == null ? this.container.getDefaultCoroutineScope() : coroutineScope;
    }

    public final void copyViewsAndStateFromDifferAdapter(ArrayList<View> oldResponse) {
        SFRVHybridAdapter<?> rvadapter;
        List<Object> currentList;
        boolean z10;
        String parentId;
        Intrinsics.checkNotNullParameter(oldResponse, "oldResponse");
        SFLifeCycleDataModel sFLifeCycleDataModel = this.container.getLifecycleModel$storefront_release().get();
        if (sFLifeCycleDataModel == null || (rvadapter = sFLifeCycleDataModel.getRvadapter()) == null || (currentList = rvadapter.getCurrentList()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(oldResponse);
        HashMap map = new HashMap();
        for (Object obj : currentList) {
            if ((obj instanceof View) && (parentId = ((View) obj).getParentId()) != null) {
                ArrayList arrayList2 = (ArrayList) map.getOrDefault(parentId, new ArrayList());
                arrayList2.add(obj);
                map.put(parentId, arrayList2);
            }
        }
        map.size();
        map.toString();
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            View view = (View) it2.next();
            Object externalConfig = view.getExternalConfig();
            View.ExternalProcessingState externalState = view.getExternalState();
            List<Item> list = view.mItems;
            view.getParentId();
            view.getId();
            view.toString();
            Objects.toString(externalConfig);
            Objects.toString(externalState);
            Objects.toString(list);
            Object externalConfig2 = view.getExternalConfig();
            if (externalConfig2 != null && (externalConfig2 instanceof Map) && "api_config".equals(((Map) externalConfig2).get(SFConstants.EXTERNAL_DATA_SOURCE_TYPE)) && view.getExternalState() == View.ExternalProcessingState.PROCESSED) {
                view.getId();
                ArrayList arrayList3 = (ArrayList) map.get(view.getId().toString());
                if (arrayList3 != null) {
                    int iIndexOf = oldResponse.indexOf(view);
                    if (iIndexOf != -1) {
                        oldResponse.remove(iIndexOf);
                        oldResponse.addAll(iIndexOf, arrayList3);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    arrayList3.size();
                } else {
                    z10 = false;
                }
                if (!z10) {
                    List<Item> items = view.getItems();
                    if (items != null && items.size() == 0) {
                        view.getId();
                        oldResponse.remove(view);
                    }
                }
            }
        }
        oldResponse.size();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00f8  */
    @ExcludeFromJacocoGeneratedReport
    public final void refreshSfLocalWidget(String pageId, String data) {
        SFRVHybridAdapter<?> rvadapter;
        String string;
        String lowerCase;
        List<String> itemUniqueIds;
        LogUtils.d("anupama", "in container refreshSfLocalWidget");
        HighOperationClassModelV2 highOperationClassModelV2 = (HighOperationClassModelV2) SFGsonUtils.getPojo$default(SFGsonUtils.INSTANCE, data, HighOperationClassModelV2.class, false, 4, null);
        List listFilterNotNull = CollectionsKt.filterNotNull(new ArrayList(SFCacheManager.INSTANCE.getSfCacheDataList()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            SFCacheItem sFCacheItem = (SFCacheItem) obj;
            if (highOperationClassModelV2 != null && (itemUniqueIds = highOperationClassModelV2.getItemUniqueIds()) != null && itemUniqueIds.contains(sFCacheItem.getUniqueId())) {
                arrayList.add(obj);
            }
        }
        LogUtils.d("anupama", "in container refreshSfLocalWidget matchingCacheItems size " + arrayList.size());
        ArrayList<SFCacheItem> arrayList2 = new ArrayList<>();
        ArrayList<Item> arrayList3 = new ArrayList();
        Iterator it2 = CollectionsKt.reversed(arrayList).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            SFCacheItem sFCacheItem2 = (SFCacheItem) it2.next();
            if (SFCacheOperation.DELETE.equals(highOperationClassModelV2 != null ? Integer.valueOf(highOperationClassModelV2.getOperation()) : null)) {
                arrayList2.add(sFCacheItem2);
            } else {
                arrayList3.add(sFCacheItem2.getItem());
            }
            this.container.getReminderHandler().handleItem(pageId, highOperationClassModelV2, sFCacheItem2);
        }
        if (SFCacheOperation.DELETE.equals(highOperationClassModelV2 != null ? Integer.valueOf(highOperationClassModelV2.getOperation()) : null)) {
            SFCacheManager.INSTANCE.setSfCacheDataList(arrayList2);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Item item : arrayList3) {
            String dataType = item.getDataType();
            if (dataType != null) {
                lowerCase = dataType.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "UNKNOWN";
                }
            } else {
                lowerCase = "UNKNOWN";
            }
            if (linkedHashMap.containsKey(lowerCase)) {
                List list = (List) linkedHashMap.get(lowerCase);
                if (list != null) {
                    list.add(item);
                }
            } else if (!"UNKNOWN".equals(lowerCase)) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(item);
                linkedHashMap.put(lowerCase, arrayList4);
            }
        }
        if (linkedHashMap.isEmpty()) {
            LogUtils.d("SFContainerImpl", "No items with data type found for widgets");
            return;
        }
        LogUtils.d("SFContainerImpl", "dataTypeItemMap for local refresh : " + linkedHashMap);
        SFLifeCycleDataModel sFLifeCycleDataModel = this.container.getLifecycleModel$storefront_release().get();
        if (sFLifeCycleDataModel == null || (rvadapter = sFLifeCycleDataModel.getRvadapter()) == null) {
            return;
        }
        int i10 = 0;
        for (Object obj2 : CollectionsKt.toMutableList((Collection) rvadapter.getModelList())) {
            int i11 = i10 + 1;
            if ((obj2 instanceof View ? (View) obj2 : null) != null) {
                View view = (View) obj2;
                SFJsonObject propertiesMap = view.getPropertiesMap();
                if (propertiesMap == null || (string = propertiesMap.getString("refresh_on_reminder")) == null) {
                    string = "";
                }
                String str = string;
                if (!StringUtils.isEmpty(str)) {
                    List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                    Iterator it3 = listSplit$default.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(StringsKt.trim((CharSequence) it3.next()).toString());
                    }
                    ArrayList arrayList6 = new ArrayList();
                    LogUtils.d("SFContainerImpl", "Widget " + view.getmViewTag() + " will be refreshed for data types : " + arrayList5);
                    Iterator it4 = arrayList5.iterator();
                    while (it4.hasNext()) {
                        String lowerCase2 = ((String) it4.next()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        List list2 = (List) linkedHashMap.get(lowerCase2);
                        if (list2 != null) {
                            Iterator it5 = list2.iterator();
                            while (it5.hasNext()) {
                                arrayList6.add(localRefreshPayload((Item) it5.next()));
                            }
                        }
                    }
                    if (arrayList6.isEmpty()) {
                        LogUtils.d("SFContainerImpl", "No items to refresh for viewTag " + view.getmViewTag());
                    } else {
                        String string2 = arrayList6.toString();
                        LogUtils.d("SFContainerImpl", "refreshing local widget for viewTag " + view.getmViewTag() + " with metaData " + string2);
                        SFLifeCycleDataModel sFLifeCycleDataModel2 = this.container.getLifecycleModel$storefront_release().get();
                        if (sFLifeCycleDataModel2 != null) {
                            this.container.updateViewStateAndReload$storefront_release(sFLifeCycleDataModel2, view, string2, i10);
                        }
                    }
                }
            }
            i10 = i11;
        }
    }

    public final void refreshStorefront(HashMap<String, String> header, String tag, RecoUtils recoUtils, QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(recoUtils, "recoUtils");
        SFContainerImpl sFContainerImpl = this.container;
        sFContainerImpl.logD$storefront_release("refreshStorefront called " + sFContainerImpl.getIsAPIHitInProgress() + " tag=" + tag + " refreshableEnabled=" + this.container.getIsRefreshableApiEnabled());
        if (this.container.getIsRefreshableApiEnabled()) {
            if (this.container.getIsAPIHitInProgress()) {
                return;
            }
            checkForAttachedObserver(this.container.getDataObserver());
            kotlinx.coroutines.Lx1jI.zDWsfFRp(scope(coroutineScope), null, null, new AnonymousClass1(tag, header, recoUtils, null), 3, null);
            return;
        }
        this.container.logD$storefront_release("Reload blocked: refreshable API disabled by client, tag=" + tag);
    }
}
