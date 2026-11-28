package net.one97.storefront.view.customviews.bonusextension;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDefaults;", "", "<init>", "()V", "EXT_DAYS", "", "EXT_COUNT", "EXT_BEFORE_EXP_HRS", "EXT_DETAILS", "", "", "getEXT_DETAILS", "()Ljava/util/List;", "MILLIS_PER_DAY", "", "MILLIS_PER_HOUR", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BonusExtensionDefaults {
    public static final int EXT_BEFORE_EXP_HRS = 24;
    public static final int EXT_COUNT = 7;
    public static final int EXT_DAYS = 7;
    public static final long MILLIS_PER_DAY = 86400000;
    public static final long MILLIS_PER_HOUR = 3600000;
    public static final BonusExtensionDefaults INSTANCE = new BonusExtensionDefaults();
    private static final List<String> EXT_DETAILS = CollectionsKt.listOf("Bonus time added for you!");
    public static final int $stable = 8;

    private BonusExtensionDefaults() {
    }

    public final List<String> getEXT_DETAILS() {
        return EXT_DETAILS;
    }
}
