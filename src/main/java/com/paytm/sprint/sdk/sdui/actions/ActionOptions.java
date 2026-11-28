package com.paytm.sprint.sdk.sdui.actions;

import Cb.FjjWA4N;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ2\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0019R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010,\u0012\u0004\b.\u0010+\u001a\u0004\b-\u0010\u001bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010/\u0012\u0004\b1\u0010+\u001a\u0004\b0\u0010\u001d¨\u00064"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;", "", "", "animated", "Lcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions;", "android", "Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions;", "ios", "<init>", "(ZLcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions;Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions;)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(IZLcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions;Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Z", "component2", "()Lcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions;", "component3", "()Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions;", "copy", "(ZLcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions;Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions;)Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getAnimated", "getAnimated$annotations", "()V", "Lcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions;", "getAndroid", "getAndroid$annotations", "Lcom/paytm/sprint/sdk/sdui/actions/IosActionOptions;", "getIos", "getIos$annotations", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ActionOptions {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AndroidActionOptions android;
    private final boolean animated;
    private final IosActionOptions ios;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/ActionOptions;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return ActionOptions$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ActionOptions() {
        this(false, (AndroidActionOptions) null, (IosActionOptions) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ActionOptions copy$default(ActionOptions actionOptions, boolean z10, AndroidActionOptions androidActionOptions, IosActionOptions iosActionOptions, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = actionOptions.animated;
        }
        if ((i10 & 2) != 0) {
            androidActionOptions = actionOptions.android;
        }
        if ((i10 & 4) != 0) {
            iosActionOptions = actionOptions.ios;
        }
        return actionOptions.copy(z10, androidActionOptions, iosActionOptions);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(ActionOptions self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        if (output.rtsRj(serialDesc, 0) || !self.animated) {
            output.nyeBEo(serialDesc, 0, self.animated);
        }
        if (output.rtsRj(serialDesc, 1) || self.android != null) {
            output.uTIfLNK0(serialDesc, 1, AndroidActionOptions$$serializer.INSTANCE, self.android);
        }
        if (!output.rtsRj(serialDesc, 2) && self.ios == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 2, IosActionOptions$$serializer.INSTANCE, self.ios);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAnimated() {
        return this.animated;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AndroidActionOptions getAndroid() {
        return this.android;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IosActionOptions getIos() {
        return this.ios;
    }

    public final ActionOptions copy(boolean animated, AndroidActionOptions android2, IosActionOptions ios) {
        return new ActionOptions(animated, android2, ios);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionOptions)) {
            return false;
        }
        ActionOptions actionOptions = (ActionOptions) other;
        return this.animated == actionOptions.animated && Intrinsics.areEqual(this.android, actionOptions.android) && Intrinsics.areEqual(this.ios, actionOptions.ios);
    }

    public final AndroidActionOptions getAndroid() {
        return this.android;
    }

    public final boolean getAnimated() {
        return this.animated;
    }

    public final IosActionOptions getIos() {
        return this.ios;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.animated) * 31;
        AndroidActionOptions androidActionOptions = this.android;
        int iHashCode2 = (iHashCode + (androidActionOptions == null ? 0 : androidActionOptions.hashCode())) * 31;
        IosActionOptions iosActionOptions = this.ios;
        return iHashCode2 + (iosActionOptions != null ? iosActionOptions.hashCode() : 0);
    }

    public String toString() {
        return "ActionOptions(animated=" + this.animated + ", android=" + this.android + ", ios=" + this.ios + ")";
    }

    public /* synthetic */ ActionOptions(int i10, boolean z10, AndroidActionOptions androidActionOptions, IosActionOptions iosActionOptions, FjjWA4N fjjWA4N) {
        this.animated = (i10 & 1) == 0 ? true : z10;
        if ((i10 & 2) == 0) {
            this.android = null;
        } else {
            this.android = androidActionOptions;
        }
        if ((i10 & 4) == 0) {
            this.ios = null;
        } else {
            this.ios = iosActionOptions;
        }
    }

    public ActionOptions(boolean z10, AndroidActionOptions androidActionOptions, IosActionOptions iosActionOptions) {
        this.animated = z10;
        this.android = androidActionOptions;
        this.ios = iosActionOptions;
    }

    public /* synthetic */ ActionOptions(boolean z10, AndroidActionOptions androidActionOptions, IosActionOptions iosActionOptions, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? null : androidActionOptions, (i10 & 4) != 0 ? null : iosActionOptions);
    }

    public static /* synthetic */ void getAndroid$annotations() {
    }

    public static /* synthetic */ void getAnimated$annotations() {
    }

    public static /* synthetic */ void getIos$annotations() {
    }
}
