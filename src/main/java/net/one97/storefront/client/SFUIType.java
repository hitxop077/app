package net.one97.storefront.client;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Lnet/one97/storefront/client/SFUIType;", "", "uiType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getUiType", "()Ljava/lang/String;", "UI_TYPE_V1", "UI_TYPE_V2", "UI_TYPE_DARK", "getSFUiType", "storefrontUIType", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SFUIType {
    UI_TYPE_V1("v1"),
    UI_TYPE_V2("v2"),
    UI_TYPE_DARK("v2");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String uiType;

    SFUIType(String str) {
        this.uiType = str;
    }

    public static EnumEntries<SFUIType> getEntries() {
        return $ENTRIES;
    }

    public final SFUIType getSFUiType(String storefrontUIType) {
        Intrinsics.checkNotNullParameter(storefrontUIType, "storefrontUIType");
        if (Intrinsics.areEqual(storefrontUIType, "v2")) {
            return UI_TYPE_V2;
        }
        return Intrinsics.areEqual(storefrontUIType, SFConstants.UI_TYPE_DARK) ? UI_TYPE_V2 : UI_TYPE_V1;
    }

    public final String getUiType() {
        return this.uiType;
    }
}
