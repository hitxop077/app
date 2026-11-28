package com.paytm.sprint.sdk.sdui.engine;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/StaticRowKeys;", "", CJRConstants.KEY_KEYS, "", "", "<init>", "(Ljava/util/List;)V", "getKeys", "()Ljava/util/List;", "setKeys", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class StaticRowKeys {
    private List<String> keys;

    public StaticRowKeys() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final List<String> getKeys() {
        return this.keys;
    }

    public final void setKeys(List<String> list) {
        this.keys = list;
    }

    public StaticRowKeys(List<String> list) {
        this.keys = list;
    }

    public /* synthetic */ StaticRowKeys(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list);
    }
}
