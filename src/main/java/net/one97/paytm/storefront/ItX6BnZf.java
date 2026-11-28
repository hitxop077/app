package net.one97.paytm.storefront;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.NetworkRetryPolicy;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.NetworkManagerUtil;
import net.one97.storefront.utils.ProgrammaticIconAdsHelper;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ItX6BnZf {
    public static final ItX6BnZf eszJ2B0a = new ItX6BnZf();
    public static final String aXYSYCVY = ItX6BnZf.class.getSimpleName();
    public static final QLaNltKD eLbhX59K = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ List njNibPNp;
        public final /* synthetic */ IVerticalCallbackListener vo5p9AUA;
        public final /* synthetic */ View zYD7SXW6;

        /* JADX INFO: renamed from: net.one97.paytm.storefront.ItX6BnZf$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2038MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ IVerticalCallbackListener<List<Item>> $callbackListener;
            final /* synthetic */ Context $context;
            final /* synthetic */ IJRPaytmDataModel $ijrPaytmDataModel;
            final /* synthetic */ List<? extends Item> $items;
            final /* synthetic */ View $originalView;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2038MY3jR(IJRPaytmDataModel iJRPaytmDataModel, IVerticalCallbackListener<List<Item>> iVerticalCallbackListener, List<? extends Item> list, Context context, View view, Continuation<? super C2038MY3jR> continuation) {
                super(2, continuation);
                this.$ijrPaytmDataModel = iJRPaytmDataModel;
                this.$callbackListener = iVerticalCallbackListener;
                this.$items = list;
                this.$context = context;
                this.$originalView = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2038MY3jR(this.$ijrPaytmDataModel, this.$callbackListener, this.$items, this.$context, this.$originalView, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C2038MY3jR c2038MY3jR;
                Exception exc;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                List mutableList = null;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
                        String rawResponse = ((StringResponseModel) this.$ijrPaytmDataModel).getRawResponse();
                        this.label = 1;
                        c2038MY3jR = this;
                        try {
                            obj = SFGsonUtils.getPojoFromJson$default(sFGsonUtils, rawResponse, ProgrammaticAdsData[].class, false, c2038MY3jR, 4, null);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            exc = e;
                            String unused = ItX6BnZf.aXYSYCVY;
                            exc.getMessage();
                        }
                    } catch (Exception e11) {
                        e = e11;
                        c2038MY3jR = this;
                        exc = e;
                        String unused2 = ItX6BnZf.aXYSYCVY;
                        exc.getMessage();
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        ResultKt.throwOnFailure(obj);
                        c2038MY3jR = this;
                    } catch (Exception e12) {
                        exc = e12;
                        c2038MY3jR = this;
                        String unused3 = ItX6BnZf.aXYSYCVY;
                        exc.getMessage();
                    }
                }
                ProgrammaticAdsData[] programmaticAdsDataArr = (ProgrammaticAdsData[]) obj;
                if (programmaticAdsDataArr != null) {
                    mutableList = ArraysKt.toMutableList(programmaticAdsDataArr);
                }
                List list = mutableList;
                if (list == null || list.isEmpty()) {
                    ItX6BnZf.eszJ2B0a.rjljd6i(c2038MY3jR.$items, c2038MY3jR.$callbackListener);
                } else {
                    c2038MY3jR.$callbackListener.onSuccess(ItX6BnZf.eszJ2B0a.qLLw0g(c2038MY3jR.$items, mutableList, c2038MY3jR.$context, c2038MY3jR.$originalView));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C2038MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(List list, IVerticalCallbackListener iVerticalCallbackListener, Context context, View view) {
            this.njNibPNp = list;
            this.vo5p9AUA = iVerticalCallbackListener;
            this.gmzPK = context;
            this.zYD7SXW6 = view;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            String unused = ItX6BnZf.aXYSYCVY;
            networkCustomError.getLocalizedMessage();
            ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
            itX6BnZf.rjljd6i(this.njNibPNp, this.vo5p9AUA);
            Context context = this.gmzPK;
            View view = this.zYD7SXW6;
            String str = "ads_failure_" + Integer.valueOf(networkCustomError.getStatusCode());
            NetworkResponse networkResponse = networkCustomError.networkResponse;
            ItX6BnZf.dUI84(itX6BnZf, context, view, "ads_adaptor_response_status", "ads_adaptor_response_failure", str, Long.valueOf(networkResponse != null ? networkResponse.networkTimeMs : 0L), null, 64, null);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            String rawResponse;
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            String unused = ItX6BnZf.aXYSYCVY;
            Objects.toString(ijrPaytmDataModel);
            try {
                if (!(ijrPaytmDataModel instanceof StringResponseModel) || (rawResponse = ((StringResponseModel) ijrPaytmDataModel).getRawResponse()) == null || rawResponse.length() == 0) {
                    ItX6BnZf.eszJ2B0a.rjljd6i(this.njNibPNp, this.vo5p9AUA);
                } else {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(ItX6BnZf.eLbhX59K, null, null, new C2038MY3jR(ijrPaytmDataModel, this.vo5p9AUA, this.njNibPNp, this.gmzPK, this.zYD7SXW6, null), 3, null);
                }
                ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
                Context context = this.gmzPK;
                View view = this.zYD7SXW6;
                NetworkResponse networkResponse = ijrPaytmDataModel.getNetworkResponse();
                ItX6BnZf.dUI84(itX6BnZf, context, view, "ads_adaptor_response_status", "ads_adaptor_response_success", null, Long.valueOf(networkResponse != null ? networkResponse.networkTimeMs : 0L), null, 80, null);
            } catch (Exception e10) {
                String unused2 = ItX6BnZf.aXYSYCVY;
                e10.getLocalizedMessage();
                ItX6BnZf.eszJ2B0a.rjljd6i(this.njNibPNp, this.vo5p9AUA);
            }
        }
    }

    public static /* synthetic */ void dUI84(ItX6BnZf itX6BnZf, Context context, View view, String str, String str2, String str3, Long l10, Integer num, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            l10 = 0L;
        }
        if ((i10 & 64) != 0) {
            num = null;
        }
        itX6BnZf.osx7Pl0E(context, view, str, str2, str3, l10, num);
    }

    public static final void oZ7qYn(List items, IVerticalCallbackListener callbackListener, Context context, View view) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(callbackListener, "callbackListener");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        items.size();
        if (items.isEmpty()) {
            callbackListener.onError(new SFVerticalErrorModel(null, null, null, null, 15, null));
            return;
        }
        List list = items;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((Item) it2.next()).getFetchProgrammatic()) {
                    try {
                        SFJsonObject meta = view.getMeta();
                        try {
                            if (meta == null) {
                                eszJ2B0a.rjljd6i(items, callbackListener);
                                return;
                            }
                            Object obj = meta.get("ads_url");
                            int iDoubleValue = 200;
                            if (meta.containsKey("programmatic_timeout")) {
                                Object obj2 = meta.get("programmatic_timeout");
                                if (obj2 instanceof Double) {
                                    iDoubleValue = (int) ((Number) obj2).doubleValue();
                                }
                            }
                            int i10 = iDoubleValue;
                            if (!(obj instanceof String)) {
                                eszJ2B0a.rjljd6i(items, callbackListener);
                                return;
                            } else {
                                Objects.toString(obj);
                                eszJ2B0a.zPJpxWz(context, (String) obj, items, callbackListener, view, i10);
                                return;
                            }
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                    }
                    eszJ2B0a.rjljd6i(items, callbackListener);
                    return;
                }
            }
        }
        callbackListener.onSuccess(CollectionsKt.toMutableList((Collection) items));
    }

    public final List ivfTYNl(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Item item = (Item) it2.next();
            HashMap<Object, Object> stateMap = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.CONFIG_STATUS, "failed");
            arrayList.add(item);
        }
        return arrayList;
    }

    public final void osx7Pl0E(Context context, View view, String str, String str2, String str3, Long l10, Integer num) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_action", str);
        map.put("event_label2", str2);
        map.put("event_label3", "programmatic_source");
        map.put("event_label4", "response_" + l10 + "_ms");
        if (str3 != null) {
            map.put("event_label5", str3);
        }
        String verticalName = view.getVerticalName();
        if (verticalName != null) {
            map.put("vertical_name", verticalName);
        }
        String parentPos = view.getParentPos();
        if (parentPos != null) {
            map.put("view_pos", parentPos);
        }
        Long id2 = view.getId();
        if (id2 != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        String gaKey = view.getGaKey();
        if (gaKey != null) {
            map.put("screenName", gaKey);
        }
        if (num != null) {
            map.put("item_pos", Integer.valueOf(num.intValue()));
        }
        map.put("event_category", "sf_ads_sdk");
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, context);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0094 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0025, B:9:0x002b, B:14:0x0037, B:17:0x003f, B:19:0x0048, B:21:0x004e, B:23:0x0057, B:25:0x005d, B:30:0x0067, B:31:0x006a, B:33:0x0070, B:35:0x007a, B:40:0x0084, B:42:0x0090, B:65:0x00f0, B:68:0x00fd, B:71:0x0104, B:73:0x010a, B:75:0x0110, B:78:0x011a, B:80:0x0123, B:83:0x012b, B:87:0x013d, B:89:0x016a, B:90:0x0175, B:92:0x017b, B:94:0x0184, B:100:0x0190, B:101:0x0194, B:103:0x019a, B:108:0x01a7, B:109:0x01b3, B:111:0x01b9, B:112:0x01c4, B:114:0x01ca, B:116:0x01d3, B:122:0x01df, B:123:0x01e3, B:125:0x01e9, B:129:0x01f5, B:130:0x0201, B:132:0x0221, B:43:0x0094, B:45:0x009d, B:46:0x00a1, B:48:0x00ab, B:50:0x00b1, B:52:0x00c7, B:54:0x00cf, B:56:0x00d7, B:60:0x00e1, B:62:0x00e7, B:64:0x00ed), top: B:136:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x009d A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0025, B:9:0x002b, B:14:0x0037, B:17:0x003f, B:19:0x0048, B:21:0x004e, B:23:0x0057, B:25:0x005d, B:30:0x0067, B:31:0x006a, B:33:0x0070, B:35:0x007a, B:40:0x0084, B:42:0x0090, B:65:0x00f0, B:68:0x00fd, B:71:0x0104, B:73:0x010a, B:75:0x0110, B:78:0x011a, B:80:0x0123, B:83:0x012b, B:87:0x013d, B:89:0x016a, B:90:0x0175, B:92:0x017b, B:94:0x0184, B:100:0x0190, B:101:0x0194, B:103:0x019a, B:108:0x01a7, B:109:0x01b3, B:111:0x01b9, B:112:0x01c4, B:114:0x01ca, B:116:0x01d3, B:122:0x01df, B:123:0x01e3, B:125:0x01e9, B:129:0x01f5, B:130:0x0201, B:132:0x0221, B:43:0x0094, B:45:0x009d, B:46:0x00a1, B:48:0x00ab, B:50:0x00b1, B:52:0x00c7, B:54:0x00cf, B:56:0x00d7, B:60:0x00e1, B:62:0x00e7, B:64:0x00ed), top: B:136:0x0004 }] */
    public final void q1ORKN(Item item, ProgrammaticAdsData programmaticAdsData, Context context, View view) {
        String string;
        String string2;
        AdContent adContent;
        String string3;
        String redirectionUrl;
        try {
            String adType = programmaticAdsData.getAdType();
            if (adType != null) {
                item.setAdType(adType);
                HashMap<Object, Object> stateMap = item.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                stateMap.put(SFConstants.NO_INTERCEPT_URLS, programmaticAdsData.getNoInterceptUrls());
                if (StringsKt.equals(adType, "image", true)) {
                    AdContent adContent2 = programmaticAdsData.getAdContent();
                    String imageUrl = adContent2 != null ? adContent2.getImageUrl() : null;
                    if (imageUrl != null && imageUrl.length() != 0) {
                        ProgrammaticIconAdsHelper.snapshotRenderedIconUrlBeforeBridgeMerge(item);
                        AdContent adContent3 = programmaticAdsData.getAdContent();
                        item.setmImageUrl(adContent3 != null ? adContent3.getImageUrl() : null);
                        AdContent adContent4 = programmaticAdsData.getAdContent();
                        if (adContent4 != null && (redirectionUrl = adContent4.getRedirectionUrl()) != null) {
                            if (StringsKt.isBlank(redirectionUrl)) {
                                redirectionUrl = null;
                            }
                            if (redirectionUrl != null) {
                                item.setUrl(redirectionUrl);
                            }
                        }
                        String advertiserName = programmaticAdsData.getAdvertiserName();
                        if (advertiserName == null || (string3 = StringsKt.trim((CharSequence) advertiserName).toString()) == null) {
                            item.getSlotPosition();
                            adContent = programmaticAdsData.getAdContent();
                            if (adContent != null) {
                                adContent.getImageUrl();
                            }
                        } else {
                            if (string3.length() <= 0) {
                                string3 = null;
                            }
                            if (string3 != null) {
                                item.setmName(string3);
                                item.getSlotPosition();
                                AdContent adContent5 = programmaticAdsData.getAdContent();
                                if (adContent5 != null) {
                                    adContent5.getImageUrl();
                                }
                            } else {
                                item.getSlotPosition();
                                adContent = programmaticAdsData.getAdContent();
                                if (adContent != null) {
                                    adContent.getImageUrl();
                                }
                            }
                        }
                    }
                    Integer slotPosition = programmaticAdsData.getSlotPosition();
                    dUI84(this, context, view, "ads_adaptor_response_slot_dist", "ad_skip_item_image_empty", null, null, Integer.valueOf(slotPosition != null ? slotPosition.intValue() : -1), 48, null);
                    item.getmId();
                    ProgrammaticIconAdsHelper.onImageBridgeMergeEmpty(item);
                    return;
                }
                if (!StringsKt.equals(adType, SFConstants.ADS_TYPE_JS, true) && !StringsKt.equals(adType, "html", true) && !StringsKt.equals(adType, "iframe", true)) {
                    return;
                }
                AdContent adContent6 = programmaticAdsData.getAdContent();
                item.setIframe(adContent6 != null ? adContent6.getAdData() : null);
                Item item2 = new Item();
                Integer id2 = programmaticAdsData.getId();
                String str = "";
                if (id2 == null || (string = id2.toString()) == null) {
                    string = "";
                }
                AdContent adContent7 = programmaticAdsData.getAdContent();
                String redirectionUrl2 = adContent7 != null ? adContent7.getRedirectionUrl() : null;
                item2.setmId(string);
                String adsSelectionId = programmaticAdsData.getAdsSelectionId();
                if (adsSelectionId == null) {
                    adsSelectionId = "";
                }
                item2.setAdsSelectionId(adsSelectionId);
                Double cost = programmaticAdsData.getCost();
                if (cost == null || (string2 = cost.toString()) == null) {
                    string2 = "0";
                }
                item2.setCost(string2);
                item2.setUrlType(programmaticAdsData.getUrlType());
                String adSource = programmaticAdsData.getAdSource();
                if (adSource != null) {
                    str = adSource;
                }
                item2.setmSource(str);
                item2.setBannerId(string);
                item2.setUrl(redirectionUrl2);
                item2.setSeourl(redirectionUrl2);
                item2.setEventLabel5GA(programmaticAdsData.getDspData());
                SFJsonObject sFJsonObject = new SFJsonObject();
                item2.setMdisplaymetadata(sFJsonObject);
                SFJsonObject sFJsonObject2 = new SFJsonObject();
                sFJsonObject.put("metadata", sFJsonObject2);
                List<String> impressionTrackers = programmaticAdsData.getImpressionTrackers();
                if (impressionTrackers != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : impressionTrackers) {
                        String str2 = (String) obj;
                        if (!(str2 == null || StringsKt.isBlank(str2))) {
                            arrayList.add(obj);
                        }
                    }
                    List listTake = CollectionsKt.take(arrayList, 7);
                    if (listTake != null) {
                        if (listTake.isEmpty()) {
                            listTake = null;
                        }
                        if (listTake != null) {
                            sFJsonObject2.put(SFConstants.IMPRESSION_TRACKERS, new ArrayList(listTake));
                        }
                    }
                }
                List<String> clickTrackers = programmaticAdsData.getClickTrackers();
                if (clickTrackers != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : clickTrackers) {
                        String str3 = (String) obj2;
                        if (!(str3 == null || StringsKt.isBlank(str3))) {
                            arrayList2.add(obj2);
                        }
                    }
                    List listTake2 = CollectionsKt.take(arrayList2, 7);
                    if (listTake2 != null) {
                        List list = listTake2.isEmpty() ? null : listTake2;
                        if (list != null) {
                            sFJsonObject2.put(SFConstants.CLICK_TRACKERS, new ArrayList(list));
                        }
                    }
                }
                HashMap<Object, Object> stateMap2 = item.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
                stateMap2.put(SFConstants.PROGRAMMATIC_ADS_DATA, item2);
                Objects.toString(item.getMdisplaymetadata());
                Objects.toString(item2.getMdisplaymetadata());
                if (StringsKt.equals(adType, "image", true)) {
                    ProgrammaticIconAdsHelper.onImageBridgeMergeComplete(item);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final List qLLw0g(List list, List list2, Context context, View view) {
        list.size();
        list2.size();
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.addAll(list);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                ((Item) obj).getSlotPosition();
                arrayList2.add(obj);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            for (Object obj2 : arrayList2) {
                linkedHashMap.put(Integer.valueOf(((Item) obj2).getSlotPosition()), obj2);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ProgrammaticAdsData programmaticAdsData = (ProgrammaticAdsData) it2.next();
                Integer slotPosition = programmaticAdsData.getSlotPosition();
                int iIntValue = slotPosition != null ? slotPosition.intValue() : -1;
                if (iIntValue < 0) {
                    dUI84(eszJ2B0a, context, view, "ads_adaptor_response_slot_dist", "ad_skip_no_slot_pos", null, null, Integer.valueOf(iIntValue), 48, null);
                } else if (!linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                    Item item = (Item) linkedHashMap.get(Integer.valueOf(iIntValue));
                    if (item != null) {
                        HashMap<Object, Object> stateMap = item.getStateMap();
                        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                        stateMap.put(SFConstants.CONFIG_STATUS, "success");
                        if (item.getFetchProgrammatic()) {
                            ItX6BnZf itX6BnZf = eszJ2B0a;
                            itX6BnZf.q1ORKN(item, programmaticAdsData, context, view);
                            dUI84(itX6BnZf, context, view, "ads_adaptor_response_slot_dist", "ad_added_in_sf_item_list", null, null, Integer.valueOf(iIntValue), 48, null);
                            linkedHashSet.add(Integer.valueOf(iIntValue));
                        } else {
                            dUI84(eszJ2B0a, context, view, "ads_adaptor_response_slot_dist", "ad_skip_item_not_marked", null, null, Integer.valueOf(iIntValue), 48, null);
                        }
                    } else {
                        dUI84(eszJ2B0a, context, view, "ads_adaptor_response_slot_dist", "ad_skip_slot_not_found_in_sf", null, null, Integer.valueOf(iIntValue), 48, null);
                    }
                }
            }
        } catch (Exception e10) {
            e10.getLocalizedMessage();
            arrayList.clear();
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<out net.one97.storefront.modal.sfcommon.Item>");
            arrayList.addAll(ivfTYNl(TypeIntrinsics.asMutableList(list)));
        }
        arrayList.size();
        return arrayList;
    }

    public final void rjljd6i(List list, IVerticalCallbackListener iVerticalCallbackListener) {
        iVerticalCallbackListener.onSuccess(ivfTYNl(list));
    }

    public final void zPJpxWz(Context context, String str, List list, IVerticalCallbackListener iVerticalCallbackListener, View view, int i10) {
        CJRCommonNetworkCallBuilder paytmCommonApiListener = NetworkManagerUtil.getNetworkBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("/").setModel(new StringResponseModel()).setRetryPolicy(new NetworkRetryPolicy(i10, i10, i10, 1, 1.0f)).setPaytmCommonApiListener(new MY3jR(list, iVerticalCallbackListener, context, view));
        if (!p497q7.LNd998w.dhljW(context)) {
            rjljd6i(list, iVerticalCallbackListener);
            return;
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = paytmCommonApiListener.build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }
}
