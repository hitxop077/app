package net.one97.storefront.client.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.HighOperationClassModelV2;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFCacheManager;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPaytmTrace;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\"\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J2\u0010\u0011\u001a\u00020\u00072\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\r\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/client/internal/SFReminderHandler;", "", "container", "Lnet/one97/storefront/client/internal/SFContainerImpl;", "<init>", "(Lnet/one97/storefront/client/internal/SFContainerImpl;)V", "handleCTReminders", "", "mainHomeResponse", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "handleItem", SFConstants.PAGE_ID, "", "dataModel", "Lnet/one97/storefront/modal/HighOperationClassModelV2;", "sfCacheItem", "Lnet/one97/storefront/modal/SFCacheItem;", "handleLocalRemindersForSecondaryConfig", "rv", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "localReminderWidgets", "", "Lnet/one97/storefront/modal/sfcommon/View;", "handleEXTypeForConfig", "", "localConfig", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFReminderHandler {
    public static final int $stable = 8;
    private final SFContainerImpl container;

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFReminderHandler$handleCTReminders$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFReminderHandler$handleCTReminders$1", f = "SFReminderHandler.kt", i = {0, 1}, l = {46, 50}, m = "invokeSuspend", n = {"hr", "hr"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ HomeResponse $mainHomeResponse;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HomeResponse homeResponse, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mainHomeResponse = homeResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$mainHomeResponse, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x005b  */
        /* JADX WARN: Code duplicated, block: B:30:0x0079  */
        /* JADX WARN: Code duplicated, block: B:48:0x0089 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:56:0x0073 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:61:0x00e8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:62:0x0063 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:65:0x0055 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0069 -> B:28:0x0073). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:9:0x0017
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 235
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.client.internal.SFReminderHandler.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SFReminderHandler(SFContainerImpl container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
    }

    public final void handleCTReminders(HomeResponse mainHomeResponse) {
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AnonymousClass1(mainHomeResponse, null), 3, null);
        } catch (Exception e10) {
            LogUtils.e("SFContainerImpl", "Error in inserting CT items in DB", e10);
        }
    }

    public final boolean handleEXTypeForConfig(SFJsonObject localConfig, SFCacheItem dataModel) {
        Map mapEmptyMap;
        List listSplit$default;
        Item item;
        Intrinsics.checkNotNullParameter(localConfig, "localConfig");
        String dataType = (dataModel == null || (item = dataModel.getItem()) == null) ? null : item.getDataType();
        String string = localConfig.getString(SFConstants.EX_TYPE);
        if (string == null || (listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            List list = listSplit$default;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String lowerCase = StringsKt.trim((CharSequence) it2.next()).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList.add(lowerCase);
            }
            mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
            for (Object obj : arrayList) {
                mapEmptyMap.put(obj, Boolean.TRUE);
            }
        }
        if (dataType != null && !mapEmptyMap.isEmpty() && !mapEmptyMap.isEmpty()) {
            String lowerCase2 = dataType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (mapEmptyMap.containsKey(lowerCase2)) {
                Objects.toString(mapEmptyMap.keySet());
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0336  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.util.ArrayList] */
    public final void handleItem(String pageId, HighOperationClassModelV2 dataModel, SFCacheItem sfCacheItem) {
        SFRVHybridAdapter<?> rvadapter;
        int i10;
        List<Item> items;
        List<Item> items2;
        boolean z10;
        List<Page> page;
        Iterator<Page> it2;
        boolean z11;
        SFJsonObject propertiesMap;
        Properties properties;
        HighOperationClassModelV2 highOperationClassModelV2 = dataModel;
        SFCacheItem sfCacheItem2 = sfCacheItem;
        Intrinsics.checkNotNullParameter(sfCacheItem2, "sfCacheItem");
        LogUtils.d("anupama", "in container handleItem ");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList arrayList3 = new ArrayList();
        Objects.toString(highOperationClassModelV2);
        SFLifeCycleDataModel sFLifeCycleDataModel = this.container.getLifecycleModel$storefront_release().get();
        if (sFLifeCycleDataModel != null && (rvadapter = sFLifeCycleDataModel.getRvadapter()) != null) {
            HomeResponse previousHomeResponse = this.container.getPreviousHomeResponse();
            if (Intrinsics.areEqual(String.valueOf(previousHomeResponse != null ? previousHomeResponse.getPageId() : null), pageId) || pageId == null || StringsKt.isBlank(pageId)) {
                HomeResponse previousHomeResponse2 = this.container.getPreviousHomeResponse();
                boolean z12 = true;
                z12 = true;
                z12 = true;
                int i11 = 0;
                if (previousHomeResponse2 != null && (page = previousHomeResponse2.getPage()) != null) {
                    Iterator<Page> it3 = page.iterator();
                    while (it3.hasNext()) {
                        Page next = it3.next();
                        List<View> views = next.getViews();
                        if (views != null) {
                            if (((views.isEmpty() ? 1 : 0) ^ (z12 ? 1 : 0)) == z12) {
                                RecoUtils.Companion companion = RecoUtils.INSTANCE;
                                List<View> views2 = next.getViews();
                                Intrinsics.checkNotNullExpressionValue(views2, "getViews(...)");
                                if (companion.isConfigSupported$storefront_release((View) CollectionsKt.getOrNull(views2, i11))) {
                                    View view = next.getViews().get(i11);
                                    Intrinsics.checkNotNullExpressionValue(view, "get(...)");
                                    if (companion.isLocalReminderConfig(view)) {
                                        View view2 = next.getViews().get(i11);
                                        if (view2 != null) {
                                            String storefrontUIType = this.container.getStorefrontUIType();
                                            if (storefrontUIType == null) {
                                                storefrontUIType = "v1";
                                            }
                                            view2.setStorefrontUiType(storefrontUIType);
                                        }
                                        SFAsyncDataSourceManager sFAsyncDataSourceManager = SFAsyncDataSourceManager.INSTANCE;
                                        Object externalConfig = next.getViews().get(i11).getExternalConfig();
                                        z11 = z12 ? 1 : 0;
                                        Intrinsics.checkNotNullExpressionValue(externalConfig, "getExternalConfig(...)");
                                        if (handleEXTypeForConfig(sFAsyncDataSourceManager.toSFJsonObject(externalConfig), sfCacheItem2)) {
                                            String type = next.getViews().get(i11).getType();
                                            Long id2 = next.getViews().get(i11).getId();
                                            Object externalConfig2 = next.getViews().get(i11).getExternalConfig();
                                            View view3 = next.getViews().get(i11);
                                            StringBuilder sb2 = new StringBuilder();
                                            it2 = it3;
                                            sb2.append("Reminder widget found, type : ");
                                            sb2.append(type);
                                            sb2.append(", id : ");
                                            sb2.append(id2);
                                            sb2.append(", externalConfig : ");
                                            sb2.append(externalConfig2);
                                            sb2.append(", EX_TYPE ALLOWED ");
                                            sb2.append(view3);
                                            LogUtils.d("SFCacheManager", sb2.toString());
                                            if (view2 == null || (properties = view2.getProperties()) == null) {
                                                arrayList2.add(Integer.valueOf(z11 ? 1 : 0));
                                            } else {
                                                int reminderPosition = properties.getReminderPosition();
                                                if (reminderPosition > 0) {
                                                    int size = reminderPosition - 1;
                                                    if (size > rvadapter.getModelList().size()) {
                                                        size = rvadapter.getModelList().size();
                                                    }
                                                    arrayList2.add(Integer.valueOf(size));
                                                }
                                            }
                                            Intrinsics.checkNotNull(view2);
                                            arrayList.add(view2);
                                            z12 = z11;
                                            it3 = it2;
                                            i11 = 0;
                                        } else {
                                            z12 = z11 ? 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        it2 = it3;
                        z11 = z12 ? 1 : 0;
                        List<View> views3 = next.getViews();
                        View view4 = views3 != null ? (View) CollectionsKt.getOrNull(views3, 0) : null;
                        SFJsonObject jsonObject = (view4 == null || (propertiesMap = view4.getPropertiesMap()) == null) ? null : propertiesMap.getJsonObject("config");
                        if (jsonObject != null) {
                            if (StringsKt.equals(SFConstants.SF_REMINDER, jsonObject.getString("method"), z11) && StringsKt.equals(SFAsyncDataSourceManager.SF_CACHE_MANAGER, jsonObject.getString(SFConstants.EXTERNAL_DATA_SOURCE_TYPE), z11) && handleEXTypeForConfig(jsonObject, sfCacheItem2)) {
                                arrayList3.add(view4);
                            }
                            z12 = z11 ? 1 : 0;
                        } else {
                            z12 = z11;
                        }
                        it3 = it2;
                        i11 = 0;
                    }
                }
                boolean z13 = z12;
                Intrinsics.checkNotNull(highOperationClassModelV2);
                handleLocalRemindersForSecondaryConfig(rvadapter, highOperationClassModelV2, arrayList3, sfCacheItem2);
                if (arrayList.size() != 0) {
                    arrayList.toString();
                    List mutableList = CollectionsKt.toMutableList((Collection) rvadapter.getModelList());
                    Intrinsics.checkNotNull(mutableList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any>");
                    Iterator it4 = ((ArrayList) mutableList).iterator();
                    byte b10 = 0;
                    while (it4.hasNext()) {
                        if (!(it4.next() instanceof View)) {
                            b10 = z13 ? 1 : 0;
                        }
                    }
                    if (b10 != 0) {
                        return;
                    }
                    LogUtils.d("SFCacheManager", "Going to update reminder widgets in RV will be looping " + arrayList);
                    List mutableList2 = CollectionsKt.toMutableList((Collection) rvadapter.getModelList());
                    Intrinsics.checkNotNull(mutableList2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.View>");
                    objectRef.element = (ArrayList) mutableList2;
                    int i12 = 0;
                    for (Object obj : arrayList) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        View view5 = (View) obj;
                        LogUtils.d("SFCacheManager", "Running loop for " + view5.getType() + " at index " + i12);
                        view5.setRequireExternalItems(false);
                        Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = -1;
                        Iterator it5 = ((Iterable) objectRef.element).iterator();
                        int i14 = 0;
                        while (it5.hasNext()) {
                            int i15 = i14 + 1;
                            if (Intrinsics.areEqual(view5.getId(), ((View) it5.next()).getId())) {
                                intRef.element = i14;
                                break;
                            }
                            i14 = i15;
                        }
                        int i16 = intRef.element;
                        boolean z14 = (i16 == -1 || view5 == ((ArrayList) objectRef.element).get(i16)) ? false : true;
                        view5.getId();
                        View view6 = (View) CollectionsKt.getOrNull((List) objectRef.element, intRef.element);
                        if (view6 != null) {
                            view6.getId();
                        }
                        if (highOperationClassModelV2 == null || highOperationClassModelV2.getOperation() != SFConstants.UPDATE_CACHE_ITEM) {
                            boolean z15 = z14;
                            i10 = 0;
                            if (highOperationClassModelV2 != null && highOperationClassModelV2.getOperation() == SFConstants.DELETE_CACHE_ITEM) {
                                ListIterator<Item> listIterator = view5.getItems().listIterator();
                                while (listIterator.hasNext()) {
                                    int iNextIndex = listIterator.nextIndex();
                                    if (Intrinsics.areEqual(listIterator.next().getUniqueId(), sfCacheItem.getItem().getUniqueId())) {
                                        view5.getItems().remove(iNextIndex);
                                        if (!z15 || iNextIndex < 0 || (items = ((View) ((ArrayList) objectRef.element).get(intRef.element)).getItems()) == null || items.isEmpty() || ((View) ((ArrayList) objectRef.element).get(intRef.element)).getItems().size() <= iNextIndex) {
                                            break;
                                            break;
                                            break;
                                            break;
                                            break;
                                        }
                                        ((View) ((ArrayList) objectRef.element).get(intRef.element)).getItems().remove(iNextIndex);
                                        break;
                                    }
                                }
                            }
                        } else {
                            int i17 = -1;
                            int i18 = 0;
                            for (Object obj2 : new ArrayList(view5.getItems())) {
                                int i19 = i18 + 1;
                                if (i18 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Item item = (Item) obj2;
                                if (item == null) {
                                    z10 = z14;
                                } else if ((sfCacheItem2 != null ? sfCacheItem2.getItem() : null) != null) {
                                    z10 = z14;
                                    if (Intrinsics.areEqual(item.getUniqueId(), sfCacheItem2.getItem().getUniqueId())) {
                                        i17 = i18;
                                    }
                                } else {
                                    z10 = z14;
                                }
                                sfCacheItem2 = sfCacheItem;
                                i18 = i19;
                                z14 = z10;
                            }
                            boolean z16 = z14;
                            Item itemDeepCopyItem$storefront_release = SFCacheManager.INSTANCE.deepCopyItem$storefront_release(sfCacheItem.getItem());
                            if (itemDeepCopyItem$storefront_release == null) {
                                itemDeepCopyItem$storefront_release = sfCacheItem.getItem();
                            }
                            if (i17 != -1) {
                                view5.getItems().remove(i17);
                                view5.getItems().add(0, itemDeepCopyItem$storefront_release);
                                if (!z16 || i17 < 0 || (items2 = ((View) ((ArrayList) objectRef.element).get(intRef.element)).getItems()) == null || items2.isEmpty() || ((View) ((ArrayList) objectRef.element).get(intRef.element)).getItems().size() <= i17) {
                                    i10 = 0;
                                } else {
                                    ((View) ((ArrayList) objectRef.element).get(intRef.element)).getItems().remove(i17);
                                    i10 = 0;
                                    ((View) ((ArrayList) objectRef.element).get(intRef.element)).getItems().add(0, itemDeepCopyItem$storefront_release);
                                }
                            } else {
                                i10 = 0;
                                view5.getItems().add(0, itemDeepCopyItem$storefront_release);
                                if (z16) {
                                    ((View) ((ArrayList) objectRef.element).get(intRef.element)).getItems().add(0, itemDeepCopyItem$storefront_release);
                                }
                                view5.getItems().size();
                                view5.getType();
                            }
                        }
                        view5.getItems().size();
                        if (!((Collection) objectRef.element).isEmpty()) {
                            if (intRef.element == -1) {
                                Integer num = (Integer) CollectionsKt.getOrNull(arrayList2, i12);
                                if ((num != null ? num.intValue() : -1) >= 0) {
                                    view5.getType();
                                    view5.getId();
                                    view5.getItems().size();
                                    ((ArrayList) objectRef.element).size();
                                    ArrayList arrayList4 = (ArrayList) objectRef.element;
                                    Integer num2 = (Integer) CollectionsKt.getOrNull(arrayList2, i12);
                                    arrayList4.add(num2 != null ? num2.intValue() : i10, view5);
                                    view5.getType();
                                    ((ArrayList) objectRef.element).indexOf(view5);
                                    ((ArrayList) objectRef.element).size();
                                }
                            }
                            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.container.getDefaultCoroutineScope(), Q5YIo.eLbhX59K(), null, new SFReminderHandler$handleItem$1$3$2(view5, sfCacheItem, intRef, rvadapter, objectRef, highOperationClassModelV2, null), 2, null);
                        }
                        highOperationClassModelV2 = dataModel;
                        sfCacheItem2 = sfCacheItem;
                        i12 = i13;
                    }
                }
            }
        }
        SFPaytmTrace.INSTANCE.stopHighPriorityItemTrace();
    }

    public final void handleLocalRemindersForSecondaryConfig(SFRVHybridAdapter<?> rv, HighOperationClassModelV2 dataModel, List<View> localReminderWidgets, SFCacheItem sfCacheItem) {
        Item item;
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        Intrinsics.checkNotNullParameter(localReminderWidgets, "localReminderWidgets");
        if (localReminderWidgets.isEmpty()) {
            return;
        }
        localReminderWidgets.size();
        if (sfCacheItem == null || (item = sfCacheItem.getItem()) == null) {
            item = null;
        } else {
            Item itemDeepCopyItem$storefront_release = SFCacheManager.INSTANCE.deepCopyItem$storefront_release(item);
            if (itemDeepCopyItem$storefront_release != null) {
                item = itemDeepCopyItem$storefront_release;
            }
        }
        if (item != null) {
            item.getUniqueId();
            for (View view : localReminderWidgets) {
                Intrinsics.checkNotNullExpressionValue(view, "next(...)");
                View view2 = view;
                List<Item> items = view2.getItems();
                if (items != null && !items.isEmpty()) {
                    Iterator<T> it2 = items.iterator();
                    int i10 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i10 = -1;
                            break;
                        }
                        int i11 = i10 + 1;
                        Item item2 = (Item) it2.next();
                        if (item2 != null && Intrinsics.areEqual(item2.getUniqueId(), item.getUniqueId())) {
                            break;
                        } else {
                            i10 = i11;
                        }
                    }
                    boolean z10 = dataModel.getOperation() == SFConstants.DELETE_CACHE_ITEM;
                    if (i10 != -1) {
                        if (z10) {
                            items.remove(i10);
                        } else {
                            LogUtils.d("SFCacheManager", "UPDATE_ITEM for secondary config tempPos : " + i10);
                            items.remove(i10);
                            items.add(0, item);
                        }
                    } else if (!z10) {
                        items.add(0, item);
                    }
                    int iIndexOf = rv.getModelList().indexOf(view2);
                    if (iIndexOf != -1) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new SFReminderHandler$handleLocalRemindersForSecondaryConfig$1$1(iIndexOf, rv, null), 3, null);
                    }
                }
            }
        }
    }
}
