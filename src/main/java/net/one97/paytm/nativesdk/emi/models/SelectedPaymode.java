package net.one97.paytm.nativesdk.emi.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.orflow.promo.view.ViewType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/models/SelectedPaymode;", "", "viewType", "Lnet/one97/paytm/nativesdk/orflow/promo/view/ViewType;", "selectedSavedCard", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "<init>", "(Lnet/one97/paytm/nativesdk/orflow/promo/view/ViewType;Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;)V", "getViewType", "()Lnet/one97/paytm/nativesdk/orflow/promo/view/ViewType;", "getSelectedSavedCard", "()Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelectedPaymode {
    public static final int $stable = 8;
    private final SavedInstruments selectedSavedCard;
    private final ViewType viewType;

    public SelectedPaymode(ViewType viewType, SavedInstruments savedInstruments) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.viewType = viewType;
        this.selectedSavedCard = savedInstruments;
    }

    public static /* synthetic */ SelectedPaymode copy$default(SelectedPaymode selectedPaymode, ViewType viewType, SavedInstruments savedInstruments, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            viewType = selectedPaymode.viewType;
        }
        if ((i10 & 2) != 0) {
            savedInstruments = selectedPaymode.selectedSavedCard;
        }
        return selectedPaymode.copy(viewType, savedInstruments);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ViewType getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SavedInstruments getSelectedSavedCard() {
        return this.selectedSavedCard;
    }

    public final SelectedPaymode copy(ViewType viewType, SavedInstruments selectedSavedCard) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return new SelectedPaymode(viewType, selectedSavedCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedPaymode)) {
            return false;
        }
        SelectedPaymode selectedPaymode = (SelectedPaymode) other;
        return Intrinsics.areEqual(this.viewType, selectedPaymode.viewType) && Intrinsics.areEqual(this.selectedSavedCard, selectedPaymode.selectedSavedCard);
    }

    public final SavedInstruments getSelectedSavedCard() {
        return this.selectedSavedCard;
    }

    public final ViewType getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        int iHashCode = this.viewType.hashCode() * 31;
        SavedInstruments savedInstruments = this.selectedSavedCard;
        return iHashCode + (savedInstruments == null ? 0 : savedInstruments.hashCode());
    }

    public String toString() {
        return "SelectedPaymode(viewType=" + this.viewType + ", selectedSavedCard=" + this.selectedSavedCard + ")";
    }
}
