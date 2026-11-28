package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/paytm/sprint/sdk/AndroidSprintPresentationHooks;", "Lcom/paytm/sprint/sdk/SprintPresentationHooks;", "sprintFragmentFactory", "Lcom/paytm/sprint/sdk/SprintAndroidFragmentFactory;", "sprintActivityFactory", "Lcom/paytm/sprint/sdk/SprintAndroidActivityFactory;", "sprintBottomSheetFactory", "Lcom/paytm/sprint/sdk/SprintAndroidBottomSheetFactory;", "sprintDialogFactory", "Lcom/paytm/sprint/sdk/SprintAndroidDialogFactory;", "<init>", "(Lcom/paytm/sprint/sdk/SprintAndroidFragmentFactory;Lcom/paytm/sprint/sdk/SprintAndroidActivityFactory;Lcom/paytm/sprint/sdk/SprintAndroidBottomSheetFactory;Lcom/paytm/sprint/sdk/SprintAndroidDialogFactory;)V", "getSprintFragmentFactory", "()Lcom/paytm/sprint/sdk/SprintAndroidFragmentFactory;", "getSprintActivityFactory", "()Lcom/paytm/sprint/sdk/SprintAndroidActivityFactory;", "getSprintBottomSheetFactory", "()Lcom/paytm/sprint/sdk/SprintAndroidBottomSheetFactory;", "getSprintDialogFactory", "()Lcom/paytm/sprint/sdk/SprintAndroidDialogFactory;", "isEmpty", "", "isEmpty$sprint_sdk_release", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AndroidSprintPresentationHooks implements SprintPresentationHooks {
    public static final int $stable = 0;
    private final SprintAndroidActivityFactory sprintActivityFactory;
    private final SprintAndroidBottomSheetFactory sprintBottomSheetFactory;
    private final SprintAndroidDialogFactory sprintDialogFactory;
    private final SprintAndroidFragmentFactory sprintFragmentFactory;

    public AndroidSprintPresentationHooks() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ AndroidSprintPresentationHooks copy$default(AndroidSprintPresentationHooks androidSprintPresentationHooks, SprintAndroidFragmentFactory sprintAndroidFragmentFactory, SprintAndroidActivityFactory sprintAndroidActivityFactory, SprintAndroidBottomSheetFactory sprintAndroidBottomSheetFactory, SprintAndroidDialogFactory sprintAndroidDialogFactory, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sprintAndroidFragmentFactory = androidSprintPresentationHooks.sprintFragmentFactory;
        }
        if ((i10 & 2) != 0) {
            sprintAndroidActivityFactory = androidSprintPresentationHooks.sprintActivityFactory;
        }
        if ((i10 & 4) != 0) {
            sprintAndroidBottomSheetFactory = androidSprintPresentationHooks.sprintBottomSheetFactory;
        }
        if ((i10 & 8) != 0) {
            sprintAndroidDialogFactory = androidSprintPresentationHooks.sprintDialogFactory;
        }
        return androidSprintPresentationHooks.copy(sprintAndroidFragmentFactory, sprintAndroidActivityFactory, sprintAndroidBottomSheetFactory, sprintAndroidDialogFactory);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SprintAndroidFragmentFactory getSprintFragmentFactory() {
        return this.sprintFragmentFactory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SprintAndroidActivityFactory getSprintActivityFactory() {
        return this.sprintActivityFactory;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SprintAndroidBottomSheetFactory getSprintBottomSheetFactory() {
        return this.sprintBottomSheetFactory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SprintAndroidDialogFactory getSprintDialogFactory() {
        return this.sprintDialogFactory;
    }

    public final AndroidSprintPresentationHooks copy(SprintAndroidFragmentFactory sprintFragmentFactory, SprintAndroidActivityFactory sprintActivityFactory, SprintAndroidBottomSheetFactory sprintBottomSheetFactory, SprintAndroidDialogFactory sprintDialogFactory) {
        return new AndroidSprintPresentationHooks(sprintFragmentFactory, sprintActivityFactory, sprintBottomSheetFactory, sprintDialogFactory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidSprintPresentationHooks)) {
            return false;
        }
        AndroidSprintPresentationHooks androidSprintPresentationHooks = (AndroidSprintPresentationHooks) other;
        return Intrinsics.areEqual(this.sprintFragmentFactory, androidSprintPresentationHooks.sprintFragmentFactory) && Intrinsics.areEqual(this.sprintActivityFactory, androidSprintPresentationHooks.sprintActivityFactory) && Intrinsics.areEqual(this.sprintBottomSheetFactory, androidSprintPresentationHooks.sprintBottomSheetFactory) && Intrinsics.areEqual(this.sprintDialogFactory, androidSprintPresentationHooks.sprintDialogFactory);
    }

    public final SprintAndroidActivityFactory getSprintActivityFactory() {
        return this.sprintActivityFactory;
    }

    public final SprintAndroidBottomSheetFactory getSprintBottomSheetFactory() {
        return this.sprintBottomSheetFactory;
    }

    public final SprintAndroidDialogFactory getSprintDialogFactory() {
        return this.sprintDialogFactory;
    }

    public final SprintAndroidFragmentFactory getSprintFragmentFactory() {
        return this.sprintFragmentFactory;
    }

    public int hashCode() {
        SprintAndroidFragmentFactory sprintAndroidFragmentFactory = this.sprintFragmentFactory;
        int iHashCode = (sprintAndroidFragmentFactory == null ? 0 : sprintAndroidFragmentFactory.hashCode()) * 31;
        SprintAndroidActivityFactory sprintAndroidActivityFactory = this.sprintActivityFactory;
        int iHashCode2 = (iHashCode + (sprintAndroidActivityFactory == null ? 0 : sprintAndroidActivityFactory.hashCode())) * 31;
        SprintAndroidBottomSheetFactory sprintAndroidBottomSheetFactory = this.sprintBottomSheetFactory;
        int iHashCode3 = (iHashCode2 + (sprintAndroidBottomSheetFactory == null ? 0 : sprintAndroidBottomSheetFactory.hashCode())) * 31;
        SprintAndroidDialogFactory sprintAndroidDialogFactory = this.sprintDialogFactory;
        return iHashCode3 + (sprintAndroidDialogFactory != null ? sprintAndroidDialogFactory.hashCode() : 0);
    }

    public final boolean isEmpty$sprint_sdk_release() {
        return this.sprintFragmentFactory == null && this.sprintActivityFactory == null && this.sprintBottomSheetFactory == null && this.sprintDialogFactory == null;
    }

    public String toString() {
        return "AndroidSprintPresentationHooks(sprintFragmentFactory=" + this.sprintFragmentFactory + ", sprintActivityFactory=" + this.sprintActivityFactory + ", sprintBottomSheetFactory=" + this.sprintBottomSheetFactory + ", sprintDialogFactory=" + this.sprintDialogFactory + ")";
    }

    public AndroidSprintPresentationHooks(SprintAndroidFragmentFactory sprintAndroidFragmentFactory, SprintAndroidActivityFactory sprintAndroidActivityFactory, SprintAndroidBottomSheetFactory sprintAndroidBottomSheetFactory, SprintAndroidDialogFactory sprintAndroidDialogFactory) {
        this.sprintFragmentFactory = sprintAndroidFragmentFactory;
        this.sprintActivityFactory = sprintAndroidActivityFactory;
        this.sprintBottomSheetFactory = sprintAndroidBottomSheetFactory;
        this.sprintDialogFactory = sprintAndroidDialogFactory;
    }

    public /* synthetic */ AndroidSprintPresentationHooks(SprintAndroidFragmentFactory sprintAndroidFragmentFactory, SprintAndroidActivityFactory sprintAndroidActivityFactory, SprintAndroidBottomSheetFactory sprintAndroidBottomSheetFactory, SprintAndroidDialogFactory sprintAndroidDialogFactory, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : sprintAndroidFragmentFactory, (i10 & 2) != 0 ? null : sprintAndroidActivityFactory, (i10 & 4) != 0 ? null : sprintAndroidBottomSheetFactory, (i10 & 8) != 0 ? null : sprintAndroidDialogFactory);
    }
}
