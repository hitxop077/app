package net.one97.storefront.client;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.SFJsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnet/one97/storefront/client/SFInitEventModel;", "", "priority", "", "isEncrypted", "", "dataMap", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "<init>", "(IZLnet/one97/storefront/modal/sfcommon/SFJsonObject;)V", "getPriority", "()I", "()Z", "getDataMap", "()Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFInitEventModel {
    public static final int $stable = 0;
    private final SFJsonObject dataMap;
    private final boolean isEncrypted;
    private final int priority;

    public SFInitEventModel() {
        this(0, false, null, 7, null);
    }

    public final SFJsonObject getDataMap() {
        return this.dataMap;
    }

    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: isEncrypted, reason: from getter */
    public final boolean getIsEncrypted() {
        return this.isEncrypted;
    }

    public SFInitEventModel(int i10, boolean z10, SFJsonObject dataMap) {
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        this.priority = i10;
        this.isEncrypted = z10;
        this.dataMap = dataMap;
    }

    public /* synthetic */ SFInitEventModel(int i10, boolean z10, SFJsonObject sFJsonObject, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? new SFJsonObject() : sFJsonObject);
    }
}
