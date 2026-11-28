package net.one97.storefront.modal;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/modal/AnimationDataModel;", "", "isAnimationInProgress", "", "rightAnimationCount", "", "firstTimeAnimation", "<init>", "(ZIZ)V", "()Z", "setAnimationInProgress", "(Z)V", "getRightAnimationCount", "()I", "setRightAnimationCount", "(I)V", "getFirstTimeAnimation", "setFirstTimeAnimation", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnimationDataModel {
    public static final int $stable = 8;
    private boolean firstTimeAnimation;
    private boolean isAnimationInProgress;
    private int rightAnimationCount;

    public AnimationDataModel(boolean z10, int i10, boolean z11) {
        this.isAnimationInProgress = z10;
        this.rightAnimationCount = i10;
        this.firstTimeAnimation = z11;
    }

    public static /* synthetic */ AnimationDataModel copy$default(AnimationDataModel animationDataModel, boolean z10, int i10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = animationDataModel.isAnimationInProgress;
        }
        if ((i11 & 2) != 0) {
            i10 = animationDataModel.rightAnimationCount;
        }
        if ((i11 & 4) != 0) {
            z11 = animationDataModel.firstTimeAnimation;
        }
        return animationDataModel.copy(z10, i10, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAnimationInProgress() {
        return this.isAnimationInProgress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRightAnimationCount() {
        return this.rightAnimationCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFirstTimeAnimation() {
        return this.firstTimeAnimation;
    }

    public final AnimationDataModel copy(boolean isAnimationInProgress, int rightAnimationCount, boolean firstTimeAnimation) {
        return new AnimationDataModel(isAnimationInProgress, rightAnimationCount, firstTimeAnimation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimationDataModel)) {
            return false;
        }
        AnimationDataModel animationDataModel = (AnimationDataModel) other;
        return this.isAnimationInProgress == animationDataModel.isAnimationInProgress && this.rightAnimationCount == animationDataModel.rightAnimationCount && this.firstTimeAnimation == animationDataModel.firstTimeAnimation;
    }

    public final boolean getFirstTimeAnimation() {
        return this.firstTimeAnimation;
    }

    public final int getRightAnimationCount() {
        return this.rightAnimationCount;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isAnimationInProgress) * 31) + Integer.hashCode(this.rightAnimationCount)) * 31) + Boolean.hashCode(this.firstTimeAnimation);
    }

    public final boolean isAnimationInProgress() {
        return this.isAnimationInProgress;
    }

    public final void setAnimationInProgress(boolean z10) {
        this.isAnimationInProgress = z10;
    }

    public final void setFirstTimeAnimation(boolean z10) {
        this.firstTimeAnimation = z10;
    }

    public final void setRightAnimationCount(int i10) {
        this.rightAnimationCount = i10;
    }

    public String toString() {
        return "AnimationDataModel(isAnimationInProgress=" + this.isAnimationInProgress + ", rightAnimationCount=" + this.rightAnimationCount + ", firstTimeAnimation=" + this.firstTimeAnimation + ")";
    }
}
