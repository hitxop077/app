package net.one97.paytm.nativesdk.instruments.upicircle.viewmodel;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentUiState;", "", "title", "", "availableLimit", "avatarUrl", "blocking", "Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentBlockingUi;", "isRowSelected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentBlockingUi;Z)V", "getTitle", "()Ljava/lang/String;", "getAvailableLimit", "getAvatarUrl", "getBlocking", "()Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleInstrumentBlockingUi;", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiCircleInstrumentUiState {
    public static final int $stable = 0;
    private final String availableLimit;
    private final String avatarUrl;
    private final UpiCircleInstrumentBlockingUi blocking;
    private final boolean isRowSelected;
    private final String title;

    public UpiCircleInstrumentUiState(String title, String availableLimit, String str, UpiCircleInstrumentBlockingUi blocking, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(availableLimit, "availableLimit");
        Intrinsics.checkNotNullParameter(blocking, "blocking");
        this.title = title;
        this.availableLimit = availableLimit;
        this.avatarUrl = str;
        this.blocking = blocking;
        this.isRowSelected = z10;
    }

    public static /* synthetic */ UpiCircleInstrumentUiState copy$default(UpiCircleInstrumentUiState upiCircleInstrumentUiState, String str, String str2, String str3, UpiCircleInstrumentBlockingUi upiCircleInstrumentBlockingUi, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiCircleInstrumentUiState.title;
        }
        if ((i10 & 2) != 0) {
            str2 = upiCircleInstrumentUiState.availableLimit;
        }
        if ((i10 & 4) != 0) {
            str3 = upiCircleInstrumentUiState.avatarUrl;
        }
        if ((i10 & 8) != 0) {
            upiCircleInstrumentBlockingUi = upiCircleInstrumentUiState.blocking;
        }
        if ((i10 & 16) != 0) {
            z10 = upiCircleInstrumentUiState.isRowSelected;
        }
        boolean z11 = z10;
        String str4 = str3;
        return upiCircleInstrumentUiState.copy(str, str2, str4, upiCircleInstrumentBlockingUi, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvailableLimit() {
        return this.availableLimit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UpiCircleInstrumentBlockingUi getBlocking() {
        return this.blocking;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsRowSelected() {
        return this.isRowSelected;
    }

    public final UpiCircleInstrumentUiState copy(String title, String availableLimit, String avatarUrl, UpiCircleInstrumentBlockingUi blocking, boolean isRowSelected) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(availableLimit, "availableLimit");
        Intrinsics.checkNotNullParameter(blocking, "blocking");
        return new UpiCircleInstrumentUiState(title, availableLimit, avatarUrl, blocking, isRowSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiCircleInstrumentUiState)) {
            return false;
        }
        UpiCircleInstrumentUiState upiCircleInstrumentUiState = (UpiCircleInstrumentUiState) other;
        return Intrinsics.areEqual(this.title, upiCircleInstrumentUiState.title) && Intrinsics.areEqual(this.availableLimit, upiCircleInstrumentUiState.availableLimit) && Intrinsics.areEqual(this.avatarUrl, upiCircleInstrumentUiState.avatarUrl) && Intrinsics.areEqual(this.blocking, upiCircleInstrumentUiState.blocking) && this.isRowSelected == upiCircleInstrumentUiState.isRowSelected;
    }

    public final String getAvailableLimit() {
        return this.availableLimit;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final UpiCircleInstrumentBlockingUi getBlocking() {
        return this.blocking;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.availableLimit.hashCode()) * 31;
        String str = this.avatarUrl;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.blocking.hashCode()) * 31) + Boolean.hashCode(this.isRowSelected);
    }

    public final boolean isRowSelected() {
        return this.isRowSelected;
    }

    public String toString() {
        return "UpiCircleInstrumentUiState(title=" + this.title + ", availableLimit=" + this.availableLimit + ", avatarUrl=" + this.avatarUrl + ", blocking=" + this.blocking + ", isRowSelected=" + this.isRowSelected + ")";
    }
}
