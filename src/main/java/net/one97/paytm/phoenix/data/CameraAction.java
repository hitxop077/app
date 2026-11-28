package net.one97.paytm.phoenix.data;

import android.net.Uri;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/phoenix/data/CameraAction;", "", "<init>", "()V", "UserPressBackOnCapture", "UserPressBackOnPreview", "ImageCaptureSuccess", "UserPressSubmit", "UserPressCancel", "UserPressRetake", "UserPressToggle", "Lnet/one97/paytm/phoenix/data/CameraAction$ImageCaptureSuccess;", "Lnet/one97/paytm/phoenix/data/CameraAction$UserPressBackOnCapture;", "Lnet/one97/paytm/phoenix/data/CameraAction$UserPressBackOnPreview;", "Lnet/one97/paytm/phoenix/data/CameraAction$UserPressCancel;", "Lnet/one97/paytm/phoenix/data/CameraAction$UserPressRetake;", "Lnet/one97/paytm/phoenix/data/CameraAction$UserPressSubmit;", "Lnet/one97/paytm/phoenix/data/CameraAction$UserPressToggle;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CameraAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/phoenix/data/CameraAction$ImageCaptureSuccess;", "Lnet/one97/paytm/phoenix/data/CameraAction;", "previewImageUri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getPreviewImageUri", "()Landroid/net/Uri;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ImageCaptureSuccess extends CameraAction {
        public static final int $stable = 8;
        private final Uri previewImageUri;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageCaptureSuccess(Uri previewImageUri) {
            super(null);
            Intrinsics.checkNotNullParameter(previewImageUri, "previewImageUri");
            this.previewImageUri = previewImageUri;
        }

        public static /* synthetic */ ImageCaptureSuccess copy$default(ImageCaptureSuccess imageCaptureSuccess, Uri uri, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                uri = imageCaptureSuccess.previewImageUri;
            }
            return imageCaptureSuccess.copy(uri);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Uri getPreviewImageUri() {
            return this.previewImageUri;
        }

        public final ImageCaptureSuccess copy(Uri previewImageUri) {
            Intrinsics.checkNotNullParameter(previewImageUri, "previewImageUri");
            return new ImageCaptureSuccess(previewImageUri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImageCaptureSuccess) && Intrinsics.areEqual(this.previewImageUri, ((ImageCaptureSuccess) other).previewImageUri);
        }

        public final Uri getPreviewImageUri() {
            return this.previewImageUri;
        }

        public int hashCode() {
            return this.previewImageUri.hashCode();
        }

        public String toString() {
            return "ImageCaptureSuccess(previewImageUri=" + this.previewImageUri + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/phoenix/data/CameraAction$UserPressBackOnCapture;", "Lnet/one97/paytm/phoenix/data/CameraAction;", "<init>", "()V", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserPressBackOnCapture extends CameraAction {
        public static final int $stable = 0;
        public static final UserPressBackOnCapture INSTANCE = new UserPressBackOnCapture();

        private UserPressBackOnCapture() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/phoenix/data/CameraAction$UserPressBackOnPreview;", "Lnet/one97/paytm/phoenix/data/CameraAction;", "<init>", "()V", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserPressBackOnPreview extends CameraAction {
        public static final int $stable = 0;
        public static final UserPressBackOnPreview INSTANCE = new UserPressBackOnPreview();

        private UserPressBackOnPreview() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/phoenix/data/CameraAction$UserPressCancel;", "Lnet/one97/paytm/phoenix/data/CameraAction;", "<init>", "()V", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserPressCancel extends CameraAction {
        public static final int $stable = 0;
        public static final UserPressCancel INSTANCE = new UserPressCancel();

        private UserPressCancel() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/phoenix/data/CameraAction$UserPressRetake;", "Lnet/one97/paytm/phoenix/data/CameraAction;", "<init>", "()V", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserPressRetake extends CameraAction {
        public static final int $stable = 0;
        public static final UserPressRetake INSTANCE = new UserPressRetake();

        private UserPressRetake() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/phoenix/data/CameraAction$UserPressSubmit;", "Lnet/one97/paytm/phoenix/data/CameraAction;", "<init>", "()V", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserPressSubmit extends CameraAction {
        public static final int $stable = 0;
        public static final UserPressSubmit INSTANCE = new UserPressSubmit();

        private UserPressSubmit() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/phoenix/data/CameraAction$UserPressToggle;", "Lnet/one97/paytm/phoenix/data/CameraAction;", "<init>", "()V", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserPressToggle extends CameraAction {
        public static final int $stable = 0;
        public static final UserPressToggle INSTANCE = new UserPressToggle();

        private UserPressToggle() {
            super(null);
        }
    }

    public /* synthetic */ CameraAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CameraAction() {
    }
}
