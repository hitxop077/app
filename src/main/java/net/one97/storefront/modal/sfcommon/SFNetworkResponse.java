package net.one97.storefront.modal.sfcommon;

import com.android.volley.VolleyError;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SFNetworkResponse implements Serializable {
    private VolleyError error;

    public SFNetworkResponse() {
    }

    public VolleyError getError() {
        return this.error;
    }

    public boolean isSuccess() {
        return this.error == null;
    }

    public void setError(VolleyError volleyError) {
        this.error = volleyError;
    }

    public SFNetworkResponse(VolleyError volleyError) {
        this.error = volleyError;
    }
}
