package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/DefaultLayoutParser;", "Lcom/paytm/sprint/sdk/sdui/dependencies/LayoutParser;", "<init>", "()V", "createLayoutComponent", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "jsonString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultLayoutParser implements com.paytm.sprint.sdk.sdui.dependencies.LayoutParser {
    public static final int $stable = 0;
    public static final DefaultLayoutParser INSTANCE = new DefaultLayoutParser();

    private DefaultLayoutParser() {
    }

    @Override // com.paytm.sprint.sdk.sdui.dependencies.LayoutParser
    public LayoutComponent createLayoutComponent(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        return LayoutParser.INSTANCE.createLayoutComponent(jsonString);
    }
}
