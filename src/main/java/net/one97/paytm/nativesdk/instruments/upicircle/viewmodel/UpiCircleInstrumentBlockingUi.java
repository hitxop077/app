package net.one97.paytm.nativesdk.instruments.upicircle.viewmodel;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentBlockingUi;", "", "selectionDisabled", "", "supplementaryMessage", "", "supplementaryType", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getSelectionDisabled", "()Z", "getSupplementaryMessage", "()Ljava/lang/String;", "getSupplementaryType", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiCircleInstrumentBlockingUi {
    public static final int $stable = 0;
    private final boolean selectionDisabled;
    private final String supplementaryMessage;
    private final String supplementaryType;

    public UpiCircleInstrumentBlockingUi(boolean z10, String str, String str2) {
        this.selectionDisabled = z10;
        this.supplementaryMessage = str;
        this.supplementaryType = str2;
    }

    public static /* synthetic */ UpiCircleInstrumentBlockingUi copy$default(UpiCircleInstrumentBlockingUi upiCircleInstrumentBlockingUi, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = upiCircleInstrumentBlockingUi.selectionDisabled;
        }
        if ((i10 & 2) != 0) {
            str = upiCircleInstrumentBlockingUi.supplementaryMessage;
        }
        if ((i10 & 4) != 0) {
            str2 = upiCircleInstrumentBlockingUi.supplementaryType;
        }
        return upiCircleInstrumentBlockingUi.copy(z10, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSelectionDisabled() {
        return this.selectionDisabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSupplementaryMessage() {
        return this.supplementaryMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSupplementaryType() {
        return this.supplementaryType;
    }

    public final UpiCircleInstrumentBlockingUi copy(boolean selectionDisabled, String supplementaryMessage, String supplementaryType) {
        return new UpiCircleInstrumentBlockingUi(selectionDisabled, supplementaryMessage, supplementaryType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiCircleInstrumentBlockingUi)) {
            return false;
        }
        UpiCircleInstrumentBlockingUi upiCircleInstrumentBlockingUi = (UpiCircleInstrumentBlockingUi) other;
        return this.selectionDisabled == upiCircleInstrumentBlockingUi.selectionDisabled && Intrinsics.areEqual(this.supplementaryMessage, upiCircleInstrumentBlockingUi.supplementaryMessage) && Intrinsics.areEqual(this.supplementaryType, upiCircleInstrumentBlockingUi.supplementaryType);
    }

    public final boolean getSelectionDisabled() {
        return this.selectionDisabled;
    }

    public final String getSupplementaryMessage() {
        return this.supplementaryMessage;
    }

    public final String getSupplementaryType() {
        return this.supplementaryType;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.selectionDisabled) * 31;
        String str = this.supplementaryMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.supplementaryType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "UpiCircleInstrumentBlockingUi(selectionDisabled=" + this.selectionDisabled + ", supplementaryMessage=" + this.supplementaryMessage + ", supplementaryType=" + this.supplementaryType + ")";
    }
}
