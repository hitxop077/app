package net.one97.storefront.client.internal.jankstats;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/client/internal/jankstats/VHDetailModel;", "", "dataType", "", "position", "className", "", "itemViewType", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;I)V", "getDataType", "()I", "getPosition", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getClassName", "()Ljava/lang/String;", "getItemViewType", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VHDetailModel {
    public static final int $stable = 0;
    public static final int DATA_TYPE_BIND = 1;
    public static final int DATA_TYPE_CREATE = 0;
    private final String className;
    private final int dataType;
    private final int itemViewType;
    private final Integer position;

    public VHDetailModel(int i10, Integer num, String className, int i11) {
        Intrinsics.checkNotNullParameter(className, "className");
        this.dataType = i10;
        this.position = num;
        this.className = className;
        this.itemViewType = i11;
    }

    public final String getClassName() {
        return this.className;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final int getItemViewType() {
        return this.itemViewType;
    }

    public final Integer getPosition() {
        return this.position;
    }
}
