package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.sdui.engine.DataProviderConfig;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/RefreshPolicy;", "", "<init>", "(Ljava/lang/String;I)V", p497q7.SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY, "BG_REFRESH", "DEFERRED", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum RefreshPolicy {
    DEFAULT,
    BG_REFRESH,
    DEFERRED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/RefreshPolicy$Companion;", "", "<init>", "()V", "fromString", "Lcom/paytm/sprint/sdk/RefreshPolicy;", "value", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RefreshPolicy fromString(String value) {
            String lowerCase;
            String string;
            if (value == null || (string = StringsKt.trim((CharSequence) value).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (Intrinsics.areEqual(lowerCase, "bgrefresh")) {
                return RefreshPolicy.BG_REFRESH;
            }
            return Intrinsics.areEqual(lowerCase, DataProviderConfig.RENDER_MODE_DEFERRED) ? RefreshPolicy.DEFERRED : RefreshPolicy.DEFAULT;
        }

        private Companion() {
        }
    }

    public static EnumEntries<RefreshPolicy> getEntries() {
        return $ENTRIES;
    }
}
