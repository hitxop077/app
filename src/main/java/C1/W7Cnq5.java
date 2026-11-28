package C1;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;

/* JADX INFO: loaded from: classes8.dex */
public enum W7Cnq5 {
    CTV("ctv"),
    MOBILE("mobile"),
    OTHER(StateTabSnapshotBuilder.GROUP_OTHER);

    private final String deviceCategory;

    W7Cnq5(String str) {
        this.deviceCategory = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.deviceCategory;
    }
}
