package net.one97.storefront.modal.sfcommon;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Accessibility implements Serializable {

    @SerializedName("hnt")
    private String accessibilityHint;

    @SerializedName("lbl")
    private String accessibilityLabel;

    public String getAccessibilityHint() {
        return this.accessibilityHint;
    }

    public String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public void setAccessibilityHint(String str) {
        this.accessibilityHint = str;
    }

    public void setAccessibilityLabel(String str) {
        this.accessibilityLabel = str;
    }
}
