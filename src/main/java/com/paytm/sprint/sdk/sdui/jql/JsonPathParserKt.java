package com.paytm.sprint.sdk.sdui.jql;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\f\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"isAllowedKeyChar", "", "", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class JsonPathParserKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAllowedKeyChar(char c10) {
        return Character.isLetterOrDigit(c10) || c10 == '_' || c10 == '-';
    }
}
