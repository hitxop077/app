package C1;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;

/* JADX INFO: loaded from: classes8.dex */
public enum HicDZW {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    UNSPECIFIED("unspecified"),
    LOADED("loaded"),
    BEGIN_TO_RENDER("beginToRender"),
    ONE_PIXEL("onePixel"),
    VIEWABLE("viewable"),
    AUDIBLE("audible"),
    OTHER(StateTabSnapshotBuilder.GROUP_OTHER);

    private final String impressionType;

    HicDZW(String str) {
        this.impressionType = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.impressionType;
    }
}
