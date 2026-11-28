package net.one97.storefront.client;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/storefront/client/SFEventPriority;", "", "<init>", "()V", "HIGH", "", "MEDIUM", "LOW", "URGENT", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFEventPriority {
    public static final int $stable = 0;
    public static final int HIGH = 10;
    public static final SFEventPriority INSTANCE = new SFEventPriority();
    public static final int LOW = -10;
    public static final int MEDIUM = 0;
    public static final int URGENT = 100;

    private SFEventPriority() {
    }
}
