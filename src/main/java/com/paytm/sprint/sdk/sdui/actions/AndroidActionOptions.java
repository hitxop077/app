package com.paytm.sprint.sdk.sdui.actions;

import Cb.FjjWA4N;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0015¨\u0006&"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions;", "", "", "finishActivity", "<init>", "(Z)V", "", "seen0", "LCb/FjjWA4N;", "serializationConstructorMarker", "(IZLCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "write$Self$sprint_sdk_release", "(Lcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions;LBb/LNd998w;LAb/XbU7b;)V", "write$Self", "component1", "()Z", "copy", "(Z)Lcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getFinishActivity", "getFinishActivity$annotations", "()V", "Companion", "$serializer", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AndroidActionOptions {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean finishActivity;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/AndroidActionOptions;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return AndroidActionOptions$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AndroidActionOptions() {
        this(false, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ AndroidActionOptions copy$default(AndroidActionOptions androidActionOptions, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = androidActionOptions.finishActivity;
        }
        return androidActionOptions.copy(z10);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$sprint_sdk_release(AndroidActionOptions self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        if (output.rtsRj(serialDesc, 0) || self.finishActivity) {
            output.nyeBEo(serialDesc, 0, self.finishActivity);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFinishActivity() {
        return this.finishActivity;
    }

    public final AndroidActionOptions copy(boolean finishActivity) {
        return new AndroidActionOptions(finishActivity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AndroidActionOptions) && this.finishActivity == ((AndroidActionOptions) other).finishActivity;
    }

    public final boolean getFinishActivity() {
        return this.finishActivity;
    }

    public int hashCode() {
        return Boolean.hashCode(this.finishActivity);
    }

    public String toString() {
        return "AndroidActionOptions(finishActivity=" + this.finishActivity + ")";
    }

    public /* synthetic */ AndroidActionOptions(int i10, boolean z10, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.finishActivity = false;
        } else {
            this.finishActivity = z10;
        }
    }

    public AndroidActionOptions(boolean z10) {
        this.finishActivity = z10;
    }

    public /* synthetic */ AndroidActionOptions(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    public static /* synthetic */ void getFinishActivity$annotations() {
    }
}
