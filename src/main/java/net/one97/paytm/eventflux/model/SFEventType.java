package net.one97.paytm.eventflux.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\n\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\t\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType;", "", "type", "", "<init>", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "SF_WIDGET_REFRESH", "SF_REMINDER_REMOVE_ITEM", "SF_UNKNOWN_ACTION", "SF_ONSTART_CART_UPDATE", "SF_ONFAILED_CART_UPDATE", "SF_ONSUCCESS_CART_UPDATE", "SF_ACTION_UPDATE_CLP", "SF_WIDGET_LOCAL_REFRESH", "SF_REMOVE_URGENT_COMMS", "Companion", "Lnet/one97/paytm/eventflux/model/SFEventType$SF_ACTION_UPDATE_CLP;", "Lnet/one97/paytm/eventflux/model/SFEventType$SF_ONFAILED_CART_UPDATE;", "Lnet/one97/paytm/eventflux/model/SFEventType$SF_ONSTART_CART_UPDATE;", "Lnet/one97/paytm/eventflux/model/SFEventType$SF_ONSUCCESS_CART_UPDATE;", "Lnet/one97/paytm/eventflux/model/SFEventType$SF_REMINDER_REMOVE_ITEM;", "Lnet/one97/paytm/eventflux/model/SFEventType$SF_REMOVE_URGENT_COMMS;", "Lnet/one97/paytm/eventflux/model/SFEventType$SF_UNKNOWN_ACTION;", "Lnet/one97/paytm/eventflux/model/SFEventType$SF_WIDGET_LOCAL_REFRESH;", "Lnet/one97/paytm/eventflux/model/SFEventType$SF_WIDGET_REFRESH;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SFEventType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<SFEventType> eventTypeList = CollectionsKt.listOf((Object[]) new SFEventType[]{SF_WIDGET_REFRESH.INSTANCE, SF_REMINDER_REMOVE_ITEM.INSTANCE});
    private final String type;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0007J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType$Companion;", "", "<init>", "()V", "eventTypeList", "", "Lnet/one97/paytm/eventflux/model/SFEventType;", "getSFEventTypeFromString", "eventType", "", "getEnumFromString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final SFEventType getEnumFromString(String eventType) {
            if (eventType == null) {
                return SF_UNKNOWN_ACTION.INSTANCE;
            }
            switch (eventType.hashCode()) {
                case -1173365384:
                    if (eventType.equals("SF_WIDGET_LOCAL_REFRESH")) {
                        return SF_WIDGET_LOCAL_REFRESH.INSTANCE;
                    }
                    break;
                case -1073110228:
                    if (eventType.equals("SF_WIDGET_REFRESH")) {
                        return SF_WIDGET_REFRESH.INSTANCE;
                    }
                    break;
                case -260025288:
                    if (eventType.equals("SF_REMOVE_URGENT_COMMS")) {
                        return SF_REMOVE_URGENT_COMMS.INSTANCE;
                    }
                    break;
                case 1869953037:
                    if (eventType.equals("SF_REMINDER_REMOVE_ITEM")) {
                        return SF_REMINDER_REMOVE_ITEM.INSTANCE;
                    }
                    break;
            }
            return SF_UNKNOWN_ACTION.INSTANCE;
        }

        public final SFEventType getSFEventTypeFromString(String eventType) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            for (SFEventType sFEventType : SFEventType.eventTypeList) {
                if (Intrinsics.areEqual(sFEventType.getType(), eventType)) {
                    return sFEventType;
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType$SF_ACTION_UPDATE_CLP;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SF_ACTION_UPDATE_CLP extends SFEventType {
        public static final SF_ACTION_UPDATE_CLP INSTANCE = new SF_ACTION_UPDATE_CLP();

        private SF_ACTION_UPDATE_CLP() {
            super("SF_ACTION_UPDATE_CLP", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType$SF_ONFAILED_CART_UPDATE;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SF_ONFAILED_CART_UPDATE extends SFEventType {
        public static final SF_ONFAILED_CART_UPDATE INSTANCE = new SF_ONFAILED_CART_UPDATE();

        private SF_ONFAILED_CART_UPDATE() {
            super("SF_ONFAILED_CART_UPDATE", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType$SF_ONSTART_CART_UPDATE;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SF_ONSTART_CART_UPDATE extends SFEventType {
        public static final SF_ONSTART_CART_UPDATE INSTANCE = new SF_ONSTART_CART_UPDATE();

        private SF_ONSTART_CART_UPDATE() {
            super("SF_ONSTART_CART_UPDATE", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType$SF_ONSUCCESS_CART_UPDATE;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SF_ONSUCCESS_CART_UPDATE extends SFEventType {
        public static final SF_ONSUCCESS_CART_UPDATE INSTANCE = new SF_ONSUCCESS_CART_UPDATE();

        private SF_ONSUCCESS_CART_UPDATE() {
            super("SF_ONSUCCESS_CART_UPDATE", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType$SF_REMINDER_REMOVE_ITEM;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SF_REMINDER_REMOVE_ITEM extends SFEventType {
        public static final SF_REMINDER_REMOVE_ITEM INSTANCE = new SF_REMINDER_REMOVE_ITEM();

        private SF_REMINDER_REMOVE_ITEM() {
            super("SF_REMINDER_REMOVE_ITEM", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType$SF_REMOVE_URGENT_COMMS;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SF_REMOVE_URGENT_COMMS extends SFEventType {
        public static final SF_REMOVE_URGENT_COMMS INSTANCE = new SF_REMOVE_URGENT_COMMS();

        private SF_REMOVE_URGENT_COMMS() {
            super("SF_REMOVE_URGENT_COMMS", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType$SF_UNKNOWN_ACTION;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SF_UNKNOWN_ACTION extends SFEventType {
        public static final SF_UNKNOWN_ACTION INSTANCE = new SF_UNKNOWN_ACTION();

        private SF_UNKNOWN_ACTION() {
            super("SF_UNKNOWN_ACTION", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType$SF_WIDGET_LOCAL_REFRESH;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SF_WIDGET_LOCAL_REFRESH extends SFEventType {
        public static final SF_WIDGET_LOCAL_REFRESH INSTANCE = new SF_WIDGET_LOCAL_REFRESH();

        private SF_WIDGET_LOCAL_REFRESH() {
            super("SF_WIDGET_LOCAL_REFRESH", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/eventflux/model/SFEventType$SF_WIDGET_REFRESH;", "Lnet/one97/paytm/eventflux/model/SFEventType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SF_WIDGET_REFRESH extends SFEventType {
        public static final SF_WIDGET_REFRESH INSTANCE = new SF_WIDGET_REFRESH();

        private SF_WIDGET_REFRESH() {
            super("SF_WIDGET_REFRESH", null);
        }
    }

    public /* synthetic */ SFEventType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getType() {
        return this.type;
    }

    private SFEventType(String str) {
        this.type = str;
    }
}
