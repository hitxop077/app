package net.one97.paytm.nativesdk.arrowpopupmenu;

import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0015\u001a\u00020\u0011J\u0013\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/nativesdk/arrowpopupmenu/ActionItem;", "", "actionId", "", "title", "", "<init>", "(ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getActionId", "()I", "setActionId", "(I)V", "isSelected", "", "()Z", "setSelected", "(Z)V", "haveTitle", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "o", "hashCode", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionItem {
    public static final int $stable = 8;
    private int actionId;
    private boolean isSelected;
    private String title;

    public ActionItem(int i10, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.actionId = i10;
        this.title = title;
    }

    public boolean equals(Object o10) {
        if (this == o10) {
            return true;
        }
        return o10 != null && Intrinsics.areEqual(ActionItem.class, o10.getClass()) && this.actionId == ((ActionItem) o10).actionId;
    }

    public final int getActionId() {
        return this.actionId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.actionId;
    }

    public final boolean haveTitle() {
        return !TextUtils.isEmpty(this.title);
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setActionId(int i10) {
        this.actionId = i10;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
