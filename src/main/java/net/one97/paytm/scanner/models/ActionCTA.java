package net.one97.paytm.scanner.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/scanner/models/ActionCTA;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "title", "", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "", "<init>", "(Ljava/lang/String;I)V", "getTitle", "()Ljava/lang/String;", "getIcon", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ActionCTA implements IJRDataModel {
    private final int icon;
    private final String title;

    public ActionCTA(String title, int i10) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.icon = i10;
    }

    public static /* synthetic */ ActionCTA copy$default(ActionCTA actionCTA, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = actionCTA.title;
        }
        if ((i11 & 2) != 0) {
            i10 = actionCTA.icon;
        }
        return actionCTA.copy(str, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    public final ActionCTA copy(String title, int icon) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new ActionCTA(title, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionCTA)) {
            return false;
        }
        ActionCTA actionCTA = (ActionCTA) other;
        return Intrinsics.areEqual(this.title, actionCTA.title) && this.icon == actionCTA.icon;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + Integer.hashCode(this.icon);
    }

    public String toString() {
        return "ActionCTA(title=" + this.title + ", icon=" + this.icon + ")";
    }
}
