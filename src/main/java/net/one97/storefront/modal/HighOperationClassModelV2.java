package net.one97.storefront.modal;

import com.google.gson.Gson;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u0004\u0018\u00010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/modal/HighOperationClassModelV2;", "", "operation", "", "itemUniqueIds", "", "", "<init>", "(ILjava/util/List;)V", "getOperation", "()I", "getItemUniqueIds", "()Ljava/util/List;", "toJson", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HighOperationClassModelV2 {
    public static final int $stable = 8;
    private final List<String> itemUniqueIds;
    private final int operation;

    public HighOperationClassModelV2(int i10, List<String> itemUniqueIds) {
        Intrinsics.checkNotNullParameter(itemUniqueIds, "itemUniqueIds");
        this.operation = i10;
        this.itemUniqueIds = itemUniqueIds;
    }

    public final List<String> getItemUniqueIds() {
        return this.itemUniqueIds;
    }

    public final int getOperation() {
        return this.operation;
    }

    public final String toJson() {
        return new Gson().toJson(this, HighOperationClassModelV2.class);
    }
}
