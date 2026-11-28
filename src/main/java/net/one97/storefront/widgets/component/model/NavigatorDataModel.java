package net.one97.storefront.widgets.component.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/widgets/component/model/NavigatorDataModel;", "", "request", "", "groupList", "", "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(ILjava/util/List;)V", "getRequest", "()I", "getGroupList", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NavigatorDataModel {
    public static final int $stable = 8;
    private final List<View> groupList;
    private final int request;

    /* JADX WARN: Multi-variable type inference failed */
    public NavigatorDataModel(int i10, List<? extends View> list) {
        this.request = i10;
        this.groupList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigatorDataModel copy$default(NavigatorDataModel navigatorDataModel, int i10, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = navigatorDataModel.request;
        }
        if ((i11 & 2) != 0) {
            list = navigatorDataModel.groupList;
        }
        return navigatorDataModel.copy(i10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRequest() {
        return this.request;
    }

    public final List<View> component2() {
        return this.groupList;
    }

    public final NavigatorDataModel copy(int request, List<? extends View> groupList) {
        return new NavigatorDataModel(request, groupList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigatorDataModel)) {
            return false;
        }
        NavigatorDataModel navigatorDataModel = (NavigatorDataModel) other;
        return this.request == navigatorDataModel.request && Intrinsics.areEqual(this.groupList, navigatorDataModel.groupList);
    }

    public final List<View> getGroupList() {
        return this.groupList;
    }

    public final int getRequest() {
        return this.request;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.request) * 31;
        List<View> list = this.groupList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "NavigatorDataModel(request=" + this.request + ", groupList=" + this.groupList + ")";
    }

    public /* synthetic */ NavigatorDataModel(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : list);
    }
}
