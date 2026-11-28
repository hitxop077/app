package net.one97.paytm.notification;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.paytm.notification.fcm.PaytmNotificationService;
import com.paytm.notification.models.PushMessage;
import com.paytm.taskpilot.JQAVH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFGsonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $interval_arr;
        final /* synthetic */ Item $item;
        final /* synthetic */ String $verticalName;
        final /* synthetic */ String $viewId;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmNotificationService.AAnYcst {
            @Override // com.paytm.notification.fcm.PaytmNotificationService.AAnYcst
            public boolean eszJ2B0a(PushMessage pushMessage, int i10) {
                Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
                return false;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Item item, String str, String str2, String str3, Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$item = item;
            this.$viewId = str;
            this.$interval_arr = str2;
            this.$verticalName = str3;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$item, this.$viewId, this.$interval_arr, this.$verticalName, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
            String json = new Gson().toJson(n1vNRFSd.eLbhX59K(this.$item, this.$viewId, this.$interval_arr, this.$verticalName));
            CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
            companion.eLbhX59K().qLLw0g();
            Intrinsics.checkNotNull(json);
            Bundle bundleAXYSYCVY = n1vNRFSd.aXYSYCVY(json, this.$item);
            if (companion.eLbhX59K().qLLw0g()) {
                PaytmNotificationService.INSTANCE.eszJ2B0a(this.$context, new RemoteMessage(bundleAXYSYCVY), new MY3jR());
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("flowName", "drop_notification");
            jsonObject.addProperty("customMessage", "showNotifications");
            jsonObject.addProperty("customMessage1", Boxing.boxBoolean(companion.eLbhX59K().qLLw0g()));
            n1vNRFSd.zDWsfFRp(jsonObject.toString(), SDKConstants.EventType.LocalError);
            n1vNRFSd.ivfTYNl("drop_notif", "drop_config_sent", this.$item.getmId(), this.$viewId, this.$item.getCtCampaignId(), this.$interval_arr, this.$verticalName, this.$item.getmName(), this.$item.getmTitle());
            net.one97.paytm.local.notification.AAnYcst.eszJ2B0a.ivfTYNl();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $expire_count;
        final /* synthetic */ String $intervalCommaSeprated;
        final /* synthetic */ ArrayList<Long> $intervalList;
        final /* synthetic */ ArrayList<Item> $itemList;
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, ArrayList<Long> arrayList, int i10, ArrayList<Item> arrayList2, View view, String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$intervalList = arrayList;
            this.$expire_count = i10;
            this.$itemList = arrayList2;
            this.$view = view;
            this.$intervalCommaSeprated = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.$intervalList, this.$expire_count, this.$itemList, this.$view, this.$intervalCommaSeprated, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
            Context context = this.$context;
            ArrayList<Long> arrayList = this.$intervalList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (Long l10 : arrayList) {
                arrayList2.add(Boxing.boxLong(l10 != null ? l10.longValue() : 0L));
            }
            n1vNRFSd.osx7Pl0E(context, CollectionsKt.toLongArray(arrayList2), this.$expire_count, this.$itemList, this.$view, this.$intervalCommaSeprated);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Bundle aXYSYCVY(String jsonString, Item item) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(item, "item");
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("url", "paytmmp://homepage_primary");
        jSONObject5.put("is_home_local_push", true);
        jSONObject5.put("homePulseData", jsonString);
        jSONObject2.put("push_id", System.currentTimeMillis() + item.getmId());
        jSONObject.put("context", jSONObject2);
        jSONObject3.put("type", "push");
        jSONObject3.put("title", item.getmName());
        jSONObject3.put(ScanNPayPaymentsConstants.BODY, item.getmTitle());
        jSONObject4.put("content", jSONObject3);
        jSONObject4.put("extra", jSONObject5);
        jSONObject.put("notification", jSONObject4);
        bundle.putString("provider", "paytm");
        bundle.putString("payload", jSONObject.toString());
        return bundle;
    }

    public final void dUI84(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getItems() != null && !view.getItems().isEmpty() && view.getPropertiesMap() != null && !view.getPropertiesMap().isEmpty() && view.getPropertiesMap().getLongArray("intervals_mins") != null) {
            ArrayList<Long> longArray = view.getPropertiesMap().getLongArray("intervals_mins");
            Intrinsics.checkNotNull(longArray, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Long>");
            if (!longArray.isEmpty() && view.getPropertiesMap().getInt("expire_count") != 0) {
                ArrayList<Long> longArray2 = view.getPropertiesMap().getLongArray("intervals_mins");
                String strJoinToString$default = longArray2 != null ? CollectionsKt.joinToString$default(longArray2, ",", null, null, 0, null, null, 62, null) : null;
                List<Item> items = view.getItems();
                int i10 = view.getPropertiesMap().getInt("expire_count");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                items.size();
                Objects.toString(longArray2);
                ivfTYNl("drop_notif", "drop_config_received", view.mItems.get(0).getmId(), view.getId().toString(), items.get(0).getCtCampaignId(), strJoinToString$default, view.getVerticalName(), "", "");
                for (int i11 = 0; i11 < i10; i11++) {
                    Item item = new Item();
                    int size = i11 % items.size();
                    item.setmName(items.get(size).getmName());
                    item.setmTitle(items.get(size).getmTitle());
                    item.setmId(items.get(size).getmId());
                    item.setmUrl(items.get(size).getMUrl());
                    item.setCtCampaignId(items.get(size).getCtCampaignId());
                    arrayList.add(item);
                    if (i11 < (longArray2 != null ? longArray2.size() : 0)) {
                        arrayList2.add(longArray2 != null ? longArray2.get(i11) : null);
                    } else {
                        arrayList2.add(longArray2 != null ? (Long) CollectionsKt.last((List) longArray2) : null);
                    }
                }
                if (arrayList2.size() <= 0 || i10 <= 0 || !CJRJarvisApplication.INSTANCE.eLbhX59K().qLLw0g()) {
                    return;
                }
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(context, arrayList2, i10, arrayList, view, strJoinToString$default, null), 3, null);
                return;
            }
        }
        eszJ2B0a();
    }

    public final HashMap eLbhX59K(Item item, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(item, "item");
        HashMap map = new HashMap();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("screenName", "/");
        map.put("event_category", "drop_notif");
        map.put("event_action", "drop_config_click");
        if (str != null) {
            map.put("view_id", str);
        }
        String str4 = item.getmId();
        if (str4 != null) {
            map.put("item_id", str4);
        }
        if (str3 != null) {
            map.put("vertical_name", str3);
        }
        String ctCampaignId = item.getCtCampaignId();
        if (ctCampaignId != null) {
            map.put("event_label", ctCampaignId);
        }
        if (str2 != null) {
            map.put("event_label2", str2);
        }
        String str5 = item.getmName();
        if (str5 != null) {
            map.put("event_label3", str5);
        }
        String str6 = item.getmTitle();
        if (str6 != null) {
            map.put("event_label4", str6);
        }
        return map;
    }

    public final void eszJ2B0a() {
        JQAVH.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY()).ivfTYNl(p376m7.MY3jR.HOME_DROP_NOTIFICATION);
    }

    public final void ivfTYNl(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        HashMap map = new HashMap();
        Context context = SFArtifact.getInstance().getContext();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("screenName", "/");
        if (str != null) {
            map.put("event_category", str);
        }
        if (str2 != null) {
            map.put("event_action", str2);
        }
        if (str4 != null) {
            map.put("view_id", str4);
        }
        if (str3 != null) {
            map.put("item_id", str3);
        }
        if (str7 != null) {
            map.put("vertical_name", str7);
        }
        if (str5 != null) {
            map.put("event_label", str5);
        }
        if (str6 != null) {
            map.put("event_label2", str6);
        }
        if (str8 != null) {
            map.put("event_label3", str8);
        }
        if (str9 != null) {
            map.put("event_label4", str9);
        }
        net.one97.paytm.gtm.LNd998w.xtDvlagA("custom_event", map, context, 0, false);
    }

    public final void oZ7qYn(Context context, Item item, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(item, str, str2, str3, context, null), 3, null);
    }

    public final void osx7Pl0E(Context context, long[] intervals, int i10, ArrayList items, View view, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intervals, "intervals");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(view, "view");
        androidx.work.XbU7b xbU7bEszJ2B0a = new androidx.work.XbU7b.MY3jR().rjljd6i("currentIndex", 0).rjljd6i("expire_count", i10).rjljd6i("count", 1).q1ORKN("view_id", view.getId().toString()).q1ORKN("interval_array", str).q1ORKN("items", new Gson().toJson(items)).q1ORKN("vertical_name", view.getVerticalName()).qLLw0g("intervals", intervals).eszJ2B0a();
        long j10 = intervals[1 % intervals.length];
        long j11 = intervals[0];
        p437o7.MY3jR.C2138MY3jR c2138MY3jRAXYSYCVY = xbU7bEszJ2B0a != null ? new p437o7.MY3jR.C2138MY3jR(HomeInAppNotificationWorker.class).rJCQt16(xbU7bEszJ2B0a).mTWLV(intervals[0], TimeUnit.MINUTES).eszJ2B0a("InAppNotification_Event").aXYSYCVY() : null;
        Objects.toString(c2138MY3jRAXYSYCVY);
        ivfTYNl("drop_notif", "drop_config_set", ((Item) items.get(0)).getmId(), view.getId().toString(), ((Item) items.get(0)).getCtCampaignId(), str, view.getVerticalName(), "", "");
        if (c2138MY3jRAXYSYCVY != null) {
            JQAVH.eszJ2B0a.eszJ2B0a(context).osx7Pl0E(p376m7.MY3jR.HOME_DROP_NOTIFICATION, p345l7.MY3jR.REPLACE, c2138MY3jRAXYSYCVY);
        }
    }

    public final void zDWsfFRp(String str, String str2) {
        try {
            net.one97.paytm.storefront.RFQ3AA8.eszJ2B0a((PI2oT3rO.N1vNRFSd) SFGsonUtils.INSTANCE.getPojo(str, PI2oT3rO.N1vNRFSd.class, true), str2);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
