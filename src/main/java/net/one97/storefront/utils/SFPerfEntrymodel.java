package net.one97.storefront.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lnet/one97/storefront/utils/SFPerfEntrymodel;", "", "mainVHCount", "", "childVHCount", "secondaryChildVHCount", "<init>", "(III)V", "getMainVHCount", "()I", "getChildVHCount", "getSecondaryChildVHCount", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPerfEntrymodel {
    public static final int $stable = 0;
    private final int childVHCount;
    private final int mainVHCount;
    private final int secondaryChildVHCount;

    public SFPerfEntrymodel(int i10, int i11, int i12) {
        this.mainVHCount = i10;
        this.childVHCount = i11;
        this.secondaryChildVHCount = i12;
    }

    public final int getChildVHCount() {
        return this.childVHCount;
    }

    public final int getMainVHCount() {
        return this.mainVHCount;
    }

    public final int getSecondaryChildVHCount() {
        return this.secondaryChildVHCount;
    }

    public /* synthetic */ SFPerfEntrymodel(int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, (i13 & 4) != 0 ? 0 : i12);
    }
}
