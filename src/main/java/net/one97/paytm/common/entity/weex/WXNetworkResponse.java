package net.one97.paytm.common.entity.weex;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class WXNetworkResponse {
    public final Object data;
    public final Map<String, String> headers;
    public final int status;

    public WXNetworkResponse(int i10, Object obj, Map<String, String> map) {
        this.status = i10;
        this.data = obj;
        this.headers = map;
    }

    public WXNetworkResponse(int i10, Object obj) {
        this(i10, obj, null);
    }
}
