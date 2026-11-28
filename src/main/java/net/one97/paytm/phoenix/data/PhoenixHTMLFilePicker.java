package net.one97.paytm.phoenix.data;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/phoenix/data/PhoenixHTMLFilePicker;", "", "showOnlyCamera", "", "showOnlyGallery", "showCameraGallery", "showOnlyFileExplorer", "<init>", "(ZZZZ)V", "getShowOnlyCamera", "()Z", "setShowOnlyCamera", "(Z)V", "getShowOnlyGallery", "setShowOnlyGallery", "getShowCameraGallery", "setShowCameraGallery", "getShowOnlyFileExplorer", "setShowOnlyFileExplorer", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoenixHTMLFilePicker {
    public static final int $stable = 8;
    private boolean showCameraGallery;
    private boolean showOnlyCamera;
    private boolean showOnlyFileExplorer;
    private boolean showOnlyGallery;

    public PhoenixHTMLFilePicker() {
        this(false, false, false, false, 15, null);
    }

    public static /* synthetic */ PhoenixHTMLFilePicker copy$default(PhoenixHTMLFilePicker phoenixHTMLFilePicker, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = phoenixHTMLFilePicker.showOnlyCamera;
        }
        if ((i10 & 2) != 0) {
            z11 = phoenixHTMLFilePicker.showOnlyGallery;
        }
        if ((i10 & 4) != 0) {
            z12 = phoenixHTMLFilePicker.showCameraGallery;
        }
        if ((i10 & 8) != 0) {
            z13 = phoenixHTMLFilePicker.showOnlyFileExplorer;
        }
        return phoenixHTMLFilePicker.copy(z10, z11, z12, z13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowOnlyCamera() {
        return this.showOnlyCamera;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowOnlyGallery() {
        return this.showOnlyGallery;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowCameraGallery() {
        return this.showCameraGallery;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowOnlyFileExplorer() {
        return this.showOnlyFileExplorer;
    }

    public final PhoenixHTMLFilePicker copy(boolean showOnlyCamera, boolean showOnlyGallery, boolean showCameraGallery, boolean showOnlyFileExplorer) {
        return new PhoenixHTMLFilePicker(showOnlyCamera, showOnlyGallery, showCameraGallery, showOnlyFileExplorer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoenixHTMLFilePicker)) {
            return false;
        }
        PhoenixHTMLFilePicker phoenixHTMLFilePicker = (PhoenixHTMLFilePicker) other;
        return this.showOnlyCamera == phoenixHTMLFilePicker.showOnlyCamera && this.showOnlyGallery == phoenixHTMLFilePicker.showOnlyGallery && this.showCameraGallery == phoenixHTMLFilePicker.showCameraGallery && this.showOnlyFileExplorer == phoenixHTMLFilePicker.showOnlyFileExplorer;
    }

    public final boolean getShowCameraGallery() {
        return this.showCameraGallery;
    }

    public final boolean getShowOnlyCamera() {
        return this.showOnlyCamera;
    }

    public final boolean getShowOnlyFileExplorer() {
        return this.showOnlyFileExplorer;
    }

    public final boolean getShowOnlyGallery() {
        return this.showOnlyGallery;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.showOnlyCamera) * 31) + Boolean.hashCode(this.showOnlyGallery)) * 31) + Boolean.hashCode(this.showCameraGallery)) * 31) + Boolean.hashCode(this.showOnlyFileExplorer);
    }

    public final void setShowCameraGallery(boolean z10) {
        this.showCameraGallery = z10;
    }

    public final void setShowOnlyCamera(boolean z10) {
        this.showOnlyCamera = z10;
    }

    public final void setShowOnlyFileExplorer(boolean z10) {
        this.showOnlyFileExplorer = z10;
    }

    public final void setShowOnlyGallery(boolean z10) {
        this.showOnlyGallery = z10;
    }

    public String toString() {
        return "PhoenixHTMLFilePicker(showOnlyCamera=" + this.showOnlyCamera + ", showOnlyGallery=" + this.showOnlyGallery + ", showCameraGallery=" + this.showCameraGallery + ", showOnlyFileExplorer=" + this.showOnlyFileExplorer + ")";
    }

    public PhoenixHTMLFilePicker(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.showOnlyCamera = z10;
        this.showOnlyGallery = z11;
        this.showCameraGallery = z12;
        this.showOnlyFileExplorer = z13;
    }

    public /* synthetic */ PhoenixHTMLFilePicker(boolean z10, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13);
    }
}
