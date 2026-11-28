package net.one97.storefront.room;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u0000 \u00032\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/storefront/room/ISfEventPriority;", "", "SFEventPriority", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ISfEventPriority {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int HIGH_PRIORITY_CACHE = 1;
    public static final int NORMAL_PRIORITY_CACHE = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lnet/one97/storefront/room/ISfEventPriority$Companion;", "", "<init>", "()V", "NORMAL_PRIORITY_CACHE", "", "HIGH_PRIORITY_CACHE", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int HIGH_PRIORITY_CACHE = 1;
        public static final int NORMAL_PRIORITY_CACHE = 0;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lnet/one97/storefront/room/ISfEventPriority$SFEventPriority;", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public @interface SFEventPriority {
    }
}
