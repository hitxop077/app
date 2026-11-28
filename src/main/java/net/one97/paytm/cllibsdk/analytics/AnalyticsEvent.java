package net.one97.paytm.cllibsdk.analytics;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0001J\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0005R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/cllibsdk/analytics/AnalyticsEvent;", "", "<init>", "()V", "eventName", "", "(Ljava/lang/String;)V", Item.CTA_URL_TYPE_MAP, "", "labelList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getLabelList", "()Ljava/util/ArrayList;", "setLabelList", "(Ljava/util/ArrayList;)V", "addEvent", "", "key", "value", "getEventsMap", "", "isEventsAvailable", "", "getEventName", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnalyticsEvent {
    private String eventName;
    private ArrayList<String> labelList;
    private Map<String, Object> map;

    private AnalyticsEvent() {
    }

    public final void addEvent(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, Object> map = this.map;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Item.CTA_URL_TYPE_MAP);
            map = null;
        }
        map.put(key, value);
    }

    public final String getEventName() {
        String str = this.eventName;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventName");
        return null;
    }

    public final Map<String, Object> getEventsMap() {
        Map<String, Object> map = this.map;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException(Item.CTA_URL_TYPE_MAP);
        return null;
    }

    public final ArrayList<String> getLabelList() {
        return this.labelList;
    }

    public final boolean isEventsAvailable() {
        return !getEventsMap().isEmpty();
    }

    public final void setLabelList(ArrayList<String> arrayList) {
        this.labelList = arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnalyticsEvent(String eventName) {
        this();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.map = new ConcurrentHashMap();
    }
}
